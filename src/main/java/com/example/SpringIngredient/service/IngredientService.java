package com.example.SpringIngredient.service;

import com.example.SpringIngredient.entity.ingredient;
import com.example.SpringIngredient.repository.IngredientDAO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredientService {

    private final IngredientDAO ingredientDAO;

    public IngredientService(IngredientDAO ingredientDAO) {
        this.ingredientDAO = ingredientDAO;
    }

    public List<ingredient> findAllIngredients() {
        return ingredientDAO.findAll();
    }

    public ingredient findIngredientById(Integer id) {
        return ingredientDAO.findById(id);
    }
}