package com.codenbugs.movie.moviecategorie.domain.model;

import com.codenbugs.movie.common.application.domain.annotations.DomainEntity;
import lombok.Getter;

import java.util.UUID;

@DomainEntity
@Getter
public class MovieCategorieDomainEntity {
    private MovieCategorieId id;
}
