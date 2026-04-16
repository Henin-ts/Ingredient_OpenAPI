package com.example.SpringIngredient.repository;

import com.example.SpringIngredient.entity.ingredient;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class IngredientDAO {

    private final JdbcTemplate jdbcTemplate;

    public IngredientDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<ingredient> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM ingredient",
                (rs, rowNum) -> {
                    ingredient i = new ingredient();
                    i.setId(rs.getInt("id"));
                    i.setName(rs.getString("name"));
                    i.setPrice(rs.getDouble("price"));
                    i.setDishId(rs.getInt("dish_id"));
                    return i;
                }
        );
    }
    public ingredient findById(Integer id) {
        return jdbcTemplate.queryForObject(
                "SELECT * FROM ingredient WHERE id = ?",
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
    }
}