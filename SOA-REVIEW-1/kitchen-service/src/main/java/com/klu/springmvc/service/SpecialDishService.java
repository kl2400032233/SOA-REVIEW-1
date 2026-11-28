package com.klu.springmvc.service;

import com.klu.springmvc.dto.SpecialDishRequest;
import com.klu.springmvc.model.SpecialDish;
import com.klu.springmvc.repository.SpecialDishRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class SpecialDishService {
    private final SpecialDishRepository repository;
    public SpecialDishService(SpecialDishRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    public SpecialDish getToday() { return getByDate(LocalDate.now()); }

    @Transactional(readOnly = true)
    public SpecialDish getByDate(LocalDate date) {
        return repository.findByDishDate(date).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No special dish found for " + date));
    }

    @Transactional(readOnly = true)
    public List<SpecialDish> getAll() { return repository.findAll(); }

    public SpecialDish create(SpecialDishRequest request) {
        LocalDate date = request.getDishDate() == null ? LocalDate.now() : request.getDishDate();
        if (repository.findByDishDate(date).isPresent()) throw new ResponseStatusException(HttpStatus.CONFLICT, "A special dish already exists for " + date);
        SpecialDish dish = new SpecialDish();
        apply(dish, request);
        dish.setDishDate(date);
        dish.setAvailable(request.getAvailable() == null || request.getAvailable());
        return repository.save(dish);
    }

    public SpecialDish update(Long id, SpecialDishRequest request) {
        SpecialDish dish = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Special dish not found: " + id));
        LocalDate date = request.getDishDate() == null ? dish.getDishDate() : request.getDishDate();
        repository.findByDishDate(date).filter(existing -> !existing.getId().equals(id)).ifPresent(existing -> {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A special dish already exists for " + date);
        });
        apply(dish, request);
        dish.setDishDate(date);
        if (request.getAvailable() != null) dish.setAvailable(request.getAvailable());
        return repository.save(dish);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Special dish not found: " + id);
        repository.deleteById(id);
    }

    private void apply(SpecialDish dish, SpecialDishRequest request) {
        dish.setDishName(request.getDishName());
        dish.setDescription(request.getDescription());
        dish.setPrice(request.getPrice());
        dish.setImageUrl(request.getImageUrl());
    }
}
