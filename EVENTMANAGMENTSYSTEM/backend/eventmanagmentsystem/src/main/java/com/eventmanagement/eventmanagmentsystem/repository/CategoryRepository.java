package com.eventmanagement.eventmanagmentsystem.repository;
import com.eventmanagement.eventmanagmentsystem.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoryRepository extends JpaRepository<Category, Long> {}
