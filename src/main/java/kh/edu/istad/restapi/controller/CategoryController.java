package kh.edu.istad.restapi.controller;

import kh.edu.istad.restapi.dto.CategoryIconUpdateRequest;
import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/filter")
    public List<CategoryResponse> filterCategory(@RequestParam(required = false, defaultValue = "") String name, @RequestParam(required = false, defaultValue = "ASC") Sort.Direction direction) {
        return categoryService.filterCategory(name, direction);
    }

    @PatchMapping("/{id}/icon")
    public CategoryResponse updateIconById(@PathVariable Integer id, @RequestBody CategoryIconUpdateRequest categoryIconUpdateRequest) {
        return categoryService.updateIconById(id, categoryIconUpdateRequest);
    }
}
