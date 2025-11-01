package com.tnsif.fooddeliverysystem.entities;


import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private int id;
    private String name;
    private List<FoodItem> menu;

    public Restaurant(int id, String name) {
        this.id = id;
        this.name = name;
        this.menu = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<FoodItem> getMenu() {
        return menu;
    }

    public void addFoodItem(FoodItem item) {
        menu.add(item);
    }

    public boolean removeFoodItemById(int foodId) {
        return menu.removeIf(fi -> fi.getId() == foodId);
    }

    public FoodItem findFoodById(int foodId) {
        for (FoodItem f : menu) {
            if (f.getId() == foodId) return f;
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Restaurant ID: ").append(id).append(", Name: ").append(name).append("\n");
        for (FoodItem f : menu) {
            sb.append(" - Food Item ID: ").append(f.getId())
              .append(", Name: ").append(f.getName())
              .append(", Price: Rs. ").append(f.getPrice()).append("\n");
        }
        return sb.toString();
    }
}
