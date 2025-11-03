import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.service.BasketService;
import org.skypro.skyshop.service.StorageService;

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BasketServiceTest {

    @Mock
    private ProductBasket productBasket;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private BasketService basketService;

    // 1. Добавление несуществующего товара приводит к исключению
    @Test
    void addProductToBasket_WhenProductNotFound_ShouldThrowException() {
        UUID productId = UUID.randomUUID();
        when(storageService.getProductById(productId)).thenReturn(Optional.empty());

        // Выполнение & Проверка
        assertThrows(NoSuchProductException.class, () -> {
            basketService.addProductToBasket(productId);
        });

        verify(storageService).getProductById(productId);
        verifyNoInteractions(productBasket); // Корзина не должна вызываться
    }

    // 2. Добавление существующего товара вызывает метод addProduct
    @Test
    void addProductToBasket_WhenProductExists_ShouldAddToBasket() {
        // Подготовка
        UUID productId = UUID.randomUUID();
        Product product = mock(Product.class);
        when(storageService.getProductById(productId)).thenReturn(Optional.of(product));

        // Выполнение
        basketService.addProductToBasket(productId);

        // Проверка
        verify(storageService).getProductById(productId);
        verify(productBasket).addProduct(productId); // Проверяем что метод вызван
    }

    // 3. getUserBasket возвращает пустую корзину
    @Test
    void getUserBasket_WhenBasketEmpty_ShouldReturnEmptyBasket() {
        // Подготовка
        when(productBasket.getBasketItems()).thenReturn(Collections.emptyMap());

        // Выполнение
        UserBasket result = basketService.getUserBasket();

        // Проверка
        assertTrue(result.getItems().isEmpty());
        assertEquals(0, result.getTotal());
        verify(productBasket).getBasketItems();
        verifyNoInteractions(storageService); // StorageService не должен вызываться
    }

    // 4. getUserBasket возвращает корзину с товарами
    @Test
    void getUserBasket_WhenBasketHasItems_ShouldReturnFilledBasket() {
        // Подготовка
        UUID productId = UUID.randomUUID();
        Map<UUID, Integer> basketItems = Map.of(productId, 2);

        Product product = mock(Product.class);
        when(product.getProductPrice()).thenReturn(100);

        when(productBasket.getBasketItems()).thenReturn(basketItems);
        when(storageService.getProductById(productId)).thenReturn(Optional.of(product));

        // Выполнение
        UserBasket result = basketService.getUserBasket();

        // Проверка
        assertFalse(result.getItems().isEmpty());
        assertEquals(1, result.getItems().size());
        assertEquals(200, result.getTotal()); // 2 товара × 100 = 200

        verify(productBasket).getBasketItems();
        verify(storageService).getProductById(productId);
    }

    // 5. Дополнительный тест: несколько товаров в корзине
    @Test
    void getUserBasket_WhenMultipleItems_ShouldCalculateTotalCorrectly() {
        // Подготовка
        UUID product1Id = UUID.randomUUID();
        UUID product2Id = UUID.randomUUID();
        Map<UUID, Integer> basketItems = Map.of(
                product1Id, 2,
                product2Id, 3
        );

        Product product1 = mock(Product.class);
        Product product2 = mock(Product.class);
        when(product1.getProductPrice()).thenReturn(100);
        when(product2.getProductPrice()).thenReturn(50);

        when(productBasket.getBasketItems()).thenReturn(basketItems);
        when(storageService.getProductById(product1Id)).thenReturn(Optional.of(product1));
        when(storageService.getProductById(product2Id)).thenReturn(Optional.of(product2));

        UserBasket result = basketService.getUserBasket();

        assertEquals(2, result.getItems().size());
        assertEquals(350, result.getTotal()); // (2×100) + (3×50) = 350
    }
}