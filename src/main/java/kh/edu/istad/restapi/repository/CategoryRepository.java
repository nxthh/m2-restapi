package kh.edu.istad.restapi.repository;

import kh.edu.istad.restapi.model.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    @Transactional
    @Modifying
    @Query("UPDATE Category c SET c.icon = :icon WHERE c.id = :id")
    Category updateCategoryIcon(Integer id, String icon);

    @Query("SELECT c FROM Category c WHERE lower(c.name) LIKE %?#{[0].toLowerCase()}% ")
    List<Category> filterCategory(String name, Sort sort);

}
