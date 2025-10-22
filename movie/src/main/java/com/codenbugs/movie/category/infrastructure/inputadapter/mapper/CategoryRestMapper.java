package com.codenbugs.movie.category.infrastructure.inputadapter.mapper;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
import com.codenbugs.movie.category.infrastructure.inputadapter.dto.CategoryRequestDto;
import com.codenbugs.movie.category.infrastructure.inputadapter.dto.CategoryResponseDto;
import org.springframework.stereotype.Component;

import java.util.UUID;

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

    public CategoryDomainEntity toDomainEntity(CategoryRequestDto request){
        if(request == null){
            return null;
        }
        return new CategoryDomainEntity(null, request.name());
    }

    public CategoryDomainEntity toDomainEntity(UUID id, CategoryRequestDto request){
        if(request == null){
            return null;
        }
        return new CategoryDomainEntity(id, request.name());
    }
}
