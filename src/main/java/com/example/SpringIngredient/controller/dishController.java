package com.example.SpringIngredient.controller;
import com.example.SpringIngredient.dto.DishRequest;
import com.example.SpringIngredient.entity.dish;
import com.example.SpringIngredient.service.dishService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dishes")
public class dishController {

    private final dishService dishService;

    public dishController(dishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping
    public List<dish> findAllDish() {
        return dishService.findAllDish();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody List<DishRequest> requests) {

        try {
            return ResponseEntity.status(201)
                    .body(dishService.createDishes(requests));

        } catch (RuntimeException e) {

            if (e.getMessage().contains("already exists")) {
                return ResponseEntity.badRequest().body(e.getMessage());
            }

            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

    @GetMapping("/filter")
    public List<dish> getDishes(
            @RequestParam(required = false) Double priceUnder,
            @RequestParam(required = false) Double priceOver,
            @RequestParam(required = false) String name
    ) {
        return dishService.getFilteredDishes(priceUnder, priceOver, name);
    }
}