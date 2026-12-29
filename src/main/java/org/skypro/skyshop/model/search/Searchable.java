package org.skypro.skyshop.model.search;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.UUID;

public interface Searchable {

    UUID getId();

    String getSearchTerm();

    String getStringContent();

    String getContentType();

    @JsonIgnore
    default String getSearchTermName() {
        return getClass().getSimpleName();
    }
}
