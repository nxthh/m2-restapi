package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.CategoryIconUpdateRequest;
import kh.edu.istad.restapi.dto.CategoryResponse;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> filterCategory(String name, Sort.Direction direction);

    CategoryResponse updateIconById(Integer id, CategoryIconUpdateRequest categoryIconUpdateRequest);
}
