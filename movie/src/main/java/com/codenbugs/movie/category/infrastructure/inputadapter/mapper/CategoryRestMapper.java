package com.codenbugs.movie.category.infrastructure.inputadapter.mapper;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
import com.codenbugs.movie.category.infrastructure.inputadapter.dto.CategoryResponseDto;
import org.springframework.stereotype.Component;

@Component
public class CategoryRestMapper {

    public CategoryResponseDto responseDto(CategoryDomainEntity domain){
        if(domain == null){
            return null;
        }

        return CategoryResponseDto.builder()
                .name(domain.getName())
                .id(domain.getId())
                .build();
    }
}
