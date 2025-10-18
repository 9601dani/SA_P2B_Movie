package com.codenbugs.movie.category.domain.model;

import com.codenbugs.movie.common.application.domain.annotations.DomainEntity;
import lombok.Getter;

import java.util.UUID;

@DomainEntity
@Getter
public class CategoryDomainEntity {
    private UUID id;
    private String name;

    public CategoryDomainEntity(UUID id, String name) {
        this.id = id;
        this.name = name;
    }
}
