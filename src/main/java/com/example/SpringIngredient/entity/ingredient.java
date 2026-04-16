package com.example.SpringIngredient.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ingredient {

    private Integer id;
    private String name;
    private Double price;
    private categoryEnum category;

    // relation simple (juste id)
    private Integer dishId;
}