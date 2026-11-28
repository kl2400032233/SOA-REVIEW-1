package com.klu.springmvc.controller;

import com.klu.springmvc.dto.SpecialDishRequest;
import com.klu.springmvc.model.SpecialDish;
import com.klu.springmvc.service.SpecialDishService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/kitchen")
public class KitchenController {
    private final SpecialDishService service;
    public KitchenController(SpecialDishService service) { this.service = service; }

    @GetMapping("/special-dish/today")
    public SpecialDish getTodaySpecialDish() { return service.getToday(); }

    @GetMapping("/special-dish/date/{date}")
    public SpecialDish getSpecialDishByDate(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.getByDate(date);
    }

    @GetMapping("/special-dish")
    public List<SpecialDish> getAllSpecialDishes() { return service.getAll(); }

    @PostMapping("/special-dish")
    public ResponseEntity<SpecialDish> create(@Valid @RequestBody SpecialDishRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/special-dish/{id}")
    public SpecialDish update(@PathVariable Long id, @Valid @RequestBody SpecialDishRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/special-dish/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
