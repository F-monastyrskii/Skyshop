package org.skypro.skyshop.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @Test
    @DisplayName("проверка поиска в случае отсутствия объектов в StorageService")
    void search_shouldReturnEmptyList_whenNoItemsInStorage() {
        when(storageService.getSearchableItems()).thenReturn(List.of());
        List<SearchResult> result = searchService.search("яблоко");
        assertTrue(result.isEmpty());
    }
    @Test
    @DisplayName("проверка поиска в случае, если объекты в StorageService есть, но нет подходящего")
    void search_shouldReturnMatchingItems() {
        Searchable mock1 = mock(Searchable.class);
        when(mock1.getSearchTerm()).thenReturn("яблоко");

        Searchable mock2 = mock(Searchable.class);
        when(mock2.getSearchTerm()).thenReturn("сок");

        when(storageService.getSearchableItems()).thenReturn(List.of(mock1, mock2));

        List<SearchResult> result = searchService.search("яблоко");
        assertEquals(1, result.size());
    }
    @Test
    @DisplayName("проверка поиска когда есть подходящий объект в StorageService")
    void search_shouldHandleMultipleMatches() {
        Article article1 = new Article("Польза яблок", "Текст", UUID.randomUUID());
        Article article2 = new Article("Вред яблок", "Текст", UUID.randomUUID());

        when(storageService.getSearchableItems()).thenReturn(List.of(article1, article2));

        List<SearchResult> result = searchService.search("яблок");
        assertEquals(2, result.size());
    }
}
