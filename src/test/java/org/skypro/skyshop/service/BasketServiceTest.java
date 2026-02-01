package org.skypro.skyshop.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.exception.NoSuchProductException;
import org.skypro.skyshop.model.product.Product;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

public class BasketServiceTest {

    @Mock
    private ProductBasket basket;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private BasketService basketService;

    @Test
    @DisplayName("проверка добавления несуществующего продукта")
    void addProduct_WhenProductNotExist() {
        UUID rndUUID = UUID.randomUUID();
        when(storageService.getProductById(rndUUID))
                .thenReturn(Optional.empty());

        assertThrows(NoSuchProductException.class,
                () -> basketService.addProduct(rndUUID));
    }

    @Test
    @DisplayName("проверка добавления существующего продукта")
    void addProduct_WhenProductExistCallAddMethod() {
        UUID rndUUID = UUID.randomUUID();
        Product product = mock(Product.class);
        when(storageService.getProductById(rndUUID))
                .thenReturn(Optional.of(product));

        basketService.addProduct(rndUUID);

        verify(basket, times(1)).addProduct(rndUUID);

    }

    @Test
    @DisplayName("проверка пустой корзины")
    void getUserBasket_WhenBasketEmpty() {
        when(basket.getProductsInBasket()).thenReturn(Map.of());

        UserBasket result = basketService.getUserBasket();

        assertTrue(result.getItems().isEmpty());
        assertEquals(0.0, result.getTotalPrice());
    }

    @Test
    @DisplayName("проверка заполненной корзины")
    void getUserBasket_ReturnCorrectData() {
        UUID productIdOne = UUID.randomUUID();
        UUID productIdTwo = UUID.randomUUID();
        Product productOne = mock(Product.class);
        Product productTwo = mock(Product.class);
        when(productOne.getPrice()).thenReturn(200);
        when(productTwo.getPrice()).thenReturn(300);

        when(basket.getProductsInBasket())
                .thenReturn(Map.of(
                        productIdOne, 2,
                        productIdTwo, 1
                ));
        when(storageService.getProductById(productIdOne))
                .thenReturn(Optional.of(productOne));
        when(storageService.getProductById(productIdTwo))
                .thenReturn(Optional.of(productTwo));

        UserBasket result = basketService.getUserBasket();

        assertEquals(2, result.getItems().size());
        assertEquals(700, result.getTotalPrice());
    }
}
