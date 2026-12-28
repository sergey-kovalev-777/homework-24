package org.skypro.skyshop.service;

import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class SearchService {

    private final StorageService storageService;

    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }

    public List<SearchResult> search(String pattern) {
        String patternLower = pattern.toLowerCase(Locale.ROOT);
        return storageService.getAllSearchables().stream()
                .filter(searchable -> searchable.getStringContent()
                        .toLowerCase(Locale.ROOT)
                        .contains(patternLower))
                .map(SearchResult::fromSearchable)
                .collect(Collectors.toList());
    }
}
