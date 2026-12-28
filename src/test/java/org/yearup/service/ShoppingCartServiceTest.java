package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.repository.ShoppingCartRepository;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ShoppingCartServiceTest
{
    @Test
    void cartShowsProductsAndTotals()
    {
        ShoppingCartRepository repository = mock(ShoppingCartRepository.class);
        ProductService products = mock(ProductService.class);
        ShoppingCartService service = new ShoppingCartService(repository, products);
        CartItem row = new CartItem();
        row.setUserId(1);
        row.setProductId(3);
        row.setQuantity(2);
        Product product = new Product(3, "Headphones", new BigDecimal("99.99"), 1,
                "Headphones", "Black", 10, false, "headphones.jpg");
        when(repository.findByUserId(1)).thenReturn(List.of(row));
        when(products.getById(3)).thenReturn(product);
        ShoppingCart cart = service.getByUserId(1);
        assertEquals(2, cart.getItems().get(3).getQuantity());
        assertEquals(new BigDecimal("199.98"), cart.getTotal());

        service.clearCart(1);
        verify(repository).deleteByUserId(1);
    }
}
