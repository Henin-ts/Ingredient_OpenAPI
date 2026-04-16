package com.example.SpringIngredient.entity;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class dish {

    private Integer id;
    private String name;
    private dishTypeEnum dishType;
    private Double price;

    // relation logique (pas JPA)
    private List<ingredient> ingredients;
}