package com.example.SpringIngredient.repository;

import com.example.SpringIngredient.entity.dish;
import com.example.SpringIngredient.entity.ingredient;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DishDAO {

    private final JdbcTemplate jdbcTemplate;

    public DishDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // 🔍 Trouver par ID
    public dish findById(int id) {
        dish dish = jdbcTemplate.queryForObject(
                "SELECT * FROM dish WHERE id = ?",
                (rs, rowNum) -> {
                    dish d = new dish();
                    d.setId(rs.getInt("id"));
                    d.setName(rs.getString("name"));
                    d.setPrice(rs.getDouble("price"));
                    return d;
                },
                id
        );

        // récupérer ingrédients
        List<ingredient> ingredients = jdbcTemplate.query(
                "SELECT * FROM ingredient WHERE dish_id = ?",
                (rs, rowNum) -> {
                    ingredient i = new ingredient();
                    i.setId(rs.getInt("id"));
                    i.setName(rs.getString("name"));
                    i.setPrice(rs.getDouble("price"));
                    i.setDishId(rs.getInt("dish_id"));
                    return i;
                },
                id
        );

        dish.setIngredients(ingredients);

        return dish;
    }

    // 🔍 Vérifier si nom existe
    public boolean existsByName(String name) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM dish WHERE LOWER(name) = LOWER(?)",
                Integer.class,
                name
        );
        return count != null && count > 0;
    }

    // 🔍 Filtrer (remplace ton @Query JPA)
    public List<dish> filterDishes(Double priceUnder, Double priceOver, String name) {

        String sql = "SELECT * FROM dish WHERE 1=1";

        if (priceUnder != null) {
            sql += " AND price < " + priceUnder;
        }
        if (priceOver != null) {
            sql += " AND price > " + priceOver;
        }
        if (name != null) {
            sql += " AND LOWER(name) LIKE LOWER('%" + name + "%')";
        }

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            dish d = new dish();
            d.setId(rs.getInt("id"));
            d.setName(rs.getString("name"));
            d.setPrice(rs.getDouble("price"));
            return d;
        });
    }

    public List<dish> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM dish",
                (rs, rowNum) -> {
                    dish d = new dish();
                    d.setId(rs.getInt("id"));
                    d.setName(rs.getString("name"));
                    d.setPrice(rs.getDouble("price"));
                    return d;
                }
        );
    }

    public dish save(dish dish) {
        jdbcTemplate.update(
                "INSERT INTO dish(name, dish_type, price) VALUES (?, ?, ?)",
                dish.getName(),
                dish.getDishType().name(),
                dish.getPrice()
        );

        return dish;
    }


}
