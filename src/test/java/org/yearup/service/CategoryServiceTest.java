package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CategoryServiceTest
{
    private final CategoryRepository repository = mock(CategoryRepository.class);
    private final CategoryService service = new CategoryService(repository);

    @Test
    void categoriesCanBeListedAndFound()
    {
        Category category = new Category(1, "Electronics", "Devices");
        when(repository.findAll()).thenReturn(List.of(category));
        when(repository.findById(1)).thenReturn(Optional.of(category));
        when(repository.findById(99)).thenReturn(Optional.empty());
        assertEquals(List.of(category), service.getAllCategories());
        assertSame(category, service.getById(1));
        assertNull(service.getById(99));
    }

    @Test
    void categoryCanBeCreatedUpdatedAndDeleted()
    {
        Category category = new Category(12, "Books", "Reading");
        when(repository.save(category)).thenReturn(category);
        assertEquals(0, service.create(category).getCategoryId());

        Category existing = new Category(7, "Books", "Reading");
        when(repository.findById(7)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);
        Category updated = service.update(7, new Category(99, "School", "Study materials"));
        assertEquals(7, updated.getCategoryId());
        assertEquals("School", updated.getName());
        assertEquals("Study materials", updated.getDescription());
        service.delete(7);
        verify(repository).deleteById(7);
    }
}
