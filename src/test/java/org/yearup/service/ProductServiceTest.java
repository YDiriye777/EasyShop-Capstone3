package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest
{
    private final ProductRepository repository = mock(ProductRepository.class);
    private final ProductService service = new ProductService(repository);

    private final Product phone = new Product(1, "Phone", new BigDecimal("50.00"), 1,
            "Phone", "Black", 10, false, "phone.jpg");
    private final Product headphones = new Product(2, "Headphones", new BigDecimal("75.00"), 1,
            "Headphones", "Black", 20, true, "headphones.jpg");
    private final Product shirt = new Product(3, "Shirt", new BigDecimal("25.00"), 2,
            "Shirt", "White", 30, false, "shirt.jpg");

    @Test
    void searchIncludesNonFeaturedProducts()
    {
        when(repository.findAll()).thenReturn(List.of(phone, headphones, shirt));
        assertEquals(List.of(phone, headphones, shirt), service.search(null, null, null, null));
        assertEquals(List.of(phone, headphones), service.search(null, new BigDecimal("50"), null, "black"));
        assertEquals(List.of(shirt), service.search(null, null, new BigDecimal("25"), null));
    }

    @Test
    void searchCombinesFiltersAndIncludesPriceBoundaries()
    {
        when(repository.findByCategoryId(1)).thenReturn(List.of(phone, headphones));
        assertEquals(List.of(phone, headphones),
                service.search(1, new BigDecimal("50"), new BigDecimal("75"), "BLACK"));
        assertEquals(List.of(phone),
                service.search(1, null, new BigDecimal("50"), null));
        assertTrue(service.search(1, null, null, "White").isEmpty());
    }

    @Test
    void updateCopiesStockAndOtherFields()
    {
        Product edited = new Product(99, "Updated phone", new BigDecimal("60.00"), 2,
                "New description", "Gray", 45, true, "new.jpg");
        when(repository.findById(1)).thenReturn(Optional.of(phone));
        when(repository.save(phone)).thenReturn(phone);

        Product saved = service.update(1, edited);
        assertEquals(1, saved.getProductId());
        assertEquals(45, saved.getStock());
        assertEquals(edited.getName(), saved.getName());
        assertEquals(edited.getPrice(), saved.getPrice());
        assertEquals(edited.getCategoryId(), saved.getCategoryId());
        assertEquals(edited.getDescription(), saved.getDescription());
        assertEquals(edited.getSubCategory(), saved.getSubCategory());
        assertEquals(edited.isFeatured(), saved.isFeatured());
        assertEquals(edited.getImageUrl(), saved.getImageUrl());
        verify(repository).save(phone);
    }
}
