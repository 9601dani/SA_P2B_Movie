package com.codenbugs.movie.category.infrastructure.inputadapter.rest;

import com.codenbugs.movie.category.application.ports.input.*;
import com.codenbugs.movie.category.application.usecase.create.CreateCategoryDto;
import com.codenbugs.movie.category.application.usecase.update.UpdateCategoryDto;
import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
import com.codenbugs.movie.category.infrastructure.inputadapter.dto.CategoryRequestDto;
import com.codenbugs.movie.category.infrastructure.inputadapter.dto.CategoryResponseDto;
import com.codenbugs.movie.category.infrastructure.inputadapter.mapper.CategoryRestMapper;
import com.codenbugs.movie.common.infrastructure.annotation.WebAdapter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/categories")
@WebAdapter
@RequiredArgsConstructor
public class CategoryControllerAdapter {

    private final CategoryRestMapper restMapper;
    private final ListAllCategoriesInputPort listAllCategoriesInputPort;
    private final UpdateCategoryInputPort updateCategoryInputPort;
    private final CreateCategoryInputPort createCategoryInputPort;
    private final DeleteCategoryInputPort deleteCategoryInputPort;
    private final GetCategoryByIdInputPort getCategoryByIdInputPort;

    @GetMapping
    @Transactional(readOnly = true)
    public ResponseEntity<List<CategoryResponseDto>> findAllCategories() {
        List<CategoryResponseDto> categories = listAllCategoriesInputPort.findAll()
                .stream()
                .map(restMapper::responseDto)
                .toList();

        return ResponseEntity.ok(categories);
    }

    @PostMapping
    @Transactional
    public ResponseEntity<CategoryResponseDto> create(@RequestBody @Valid CategoryRequestDto requestDto) {
        CreateCategoryDto createDto = requestDto.toDomain();
        CategoryDomainEntity categoryCreated = createCategoryInputPort.create(createDto);
        CategoryResponseDto response = restMapper.responseDto(categoryCreated);
        return ResponseEntity.created(URI.create("/v1/categories/" + response.id())).body(response);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<CategoryResponseDto> update(
            @PathVariable UUID id,
            @RequestBody @Valid CategoryRequestDto requestDto
    ) {
        UpdateCategoryDto updateDto = requestDto.toUpdateDomain();
        CategoryDomainEntity updated = updateCategoryInputPort.update(id, updateDto); // Usa ID y DTO
        return ResponseEntity.ok(restMapper.responseDto(updated));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        deleteCategoryInputPort.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public ResponseEntity<CategoryResponseDto> getById(@PathVariable UUID id) {
        CategoryDomainEntity category = getCategoryByIdInputPort.findById(id);
        if (category == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(restMapper.responseDto(category));
    }
}
