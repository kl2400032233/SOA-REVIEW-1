package com.klu.springmvc.repository;

import com.klu.springmvc.model.SpecialDish;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.Optional;

public interface SpecialDishRepository extends JpaRepository<SpecialDish, Long> {
    Optional<SpecialDish> findByDishDate(LocalDate dishDate);
}
