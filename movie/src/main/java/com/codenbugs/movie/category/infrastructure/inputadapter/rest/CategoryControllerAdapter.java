package com.codenbugs.movie.category.infrastructure.inputadapter.rest;

import com.codenbugs.movie.category.application.ports.input.ListAllCategoriesInputPort;
import com.codenbugs.movie.category.infrastructure.inputadapter.dto.CategoryResponseDto;
import com.codenbugs.movie.category.infrastructure.inputadapter.mapper.CategoryRestMapper;
import com.codenbugs.movie.common.infrastructure.annotation.WebAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("v1/categories")
@WebAdapter
@RequiredArgsConstructor
public class CategoryControllerAdapter {

    private final CategoryRestMapper restMapper;
    private final ListAllCategoriesInputPort listAllCategoriesInputPort;

    @GetMapping
    @Transactional(readOnly = true)
    public ResponseEntity<List<CategoryResponseDto>> findAllCategories() {
        List<CategoryResponseDto> categories = listAllCategoriesInputPort.findAll()
                .stream()
                .map(restMapper::responseDto)
                .toList();

        return ResponseEntity.ok(categories);
    }
}
