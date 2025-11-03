import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.search.SearchResult; // ← ПРАВИЛЬНЫЙ ИМПОРТ!
import org.skypro.skyshop.model.search.Searchable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @Test
    void search_WhenNoObjects_ShouldReturnEmptyList() {
        when(storageService.getAllSearchables()).thenReturn(Collections.emptyList());

        Collection<SearchResult> result = searchService.search("test");

        assertTrue(result.isEmpty());
        verify(storageService).getAllSearchables();
    }

    @Test
    void search_WhenNoMatchingObjects_ShouldReturnEmptyList() {
        Searchable product = mock(Searchable.class);
        when(product.searchName()).thenReturn("Яблоко");
        when(storageService.getAllSearchables()).thenReturn(List.of(product));

        Collection<SearchResult> result = searchService.search("Апельсин");

        assertTrue(result.isEmpty());
        verify(storageService).getAllSearchables();
    }

    @Test
    void search_WhenMatchingObjectExists_ShouldReturnResult() {
        Product product = mock(Product.class);
        when(product.searchName()).thenReturn("Молоко");
        when(product.contentType()).thenReturn("PRODUCT");
        when(product.getId()).thenReturn(UUID.randomUUID());

        when(storageService.getAllSearchables()).thenReturn(List.of(product));

        // Выполнение
        Collection<SearchResult> result = searchService.search("Молоко");

        // Проверка
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
    }

    @Test
    void search_ShouldBeCaseInsensitive() {
        Searchable product = mock(Product.class);
        when(product.searchName()).thenReturn("Молоко");
        when(product.contentType()).thenReturn("PRODUCT");
        when(product.getId()).thenReturn(UUID.randomUUID());

        when(storageService.getAllSearchables()).thenReturn(List.of(product));

        Collection<SearchResult> result = searchService.search("мОлОкО"); // разный регистр

        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
    }
}