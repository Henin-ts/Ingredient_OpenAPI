package com.example.SpringIngredient.controller;
import com.example.SpringIngredient.entity.ingredient;
import com.example.SpringIngredient.service.IngredientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ingredients")
public class ingredientController {

    private final IngredientService ingredientService;

    public ingredientController(IngredientService ingredientService) {
        this.ingredientService = ingredientService;
    }

    @GetMapping
    public List<ingredient> findAll() {
        return ingredientService.findAllIngredients();
    }

    @GetMapping("/{id}")
    public ingredient findById(@PathVariable Integer id) {
        return ingredientService.findIngredientById(id);
    }

    @GetMapping("/{id}/stock")
    public ResponseEntity<?> getIngredientStock(
            @PathVariable Integer id,
            @RequestParam(required = false) String at,
            @RequestParam(required = false) String unit) {

        if (at == null || unit == null) {
            return ResponseEntity.badRequest()
                    .body("Missing query parameters `at` or `unit`");
        }

        ingredient ingredient = ingredientService.findIngredientById(id);

        double stockValue = 100;

        Map<String, Object> response = new HashMap<>();
        response.put("unit", unit);
        response.put("value", stockValue);

        return ResponseEntity.ok(response);
    }
}