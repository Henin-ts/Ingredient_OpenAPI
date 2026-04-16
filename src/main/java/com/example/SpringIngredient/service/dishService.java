package com.example.SpringIngredient.service;

import com.example.SpringIngredient.dto.DishRequest;
import com.example.SpringIngredient.entity.dish;
import com.example.SpringIngredient.entity.dishTypeEnum;
import com.example.SpringIngredient.repository.DishDAO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class dishService {

    private final DishDAO dishDAO;

    public dishService(DishDAO dishDAO) {
        this.dishDAO = dishDAO;
    }

    public List<dish> findAllDish() {
        return dishDAO.findAll();
    }

    public List<dish> createDishes(List<DishRequest> requests) {

        return requests.stream().map(req -> {

            if (dishDAO.existsByName(req.getName())) {
                throw new RuntimeException("Dish.name=" + req.getName() + " already exists");
            }

            dish dish = new dish();
            dish.setName(req.getName());
            dish.setDishType(dishTypeEnum.valueOf(req.getName())); // ⚠️ même logique que toi
            dish.setPrice(req.getPrice());

            return dishDAO.save(dish);

        }).toList();
    }

    public List<dish> getFilteredDishes(Double priceUnder, Double priceOver, String name) {
        return dishDAO.filterDishes(priceUnder, priceOver, name);
    }
}