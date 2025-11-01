package com.tnsif.fooddeliverysystem.entities;



import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<FoodItem, Integer> items; // FoodItem -> quantity

    public Cart() {
        this.items = new HashMap<>();
    }

    public void addItem(FoodItem foodItem, int quantity) {
        if (foodItem == null || quantity <= 0) return;
        items.put(foodItem, items.getOrDefault(foodItem, 0) + quantity);
    }

    public void removeItem(FoodItem foodItem) {
        if (foodItem == null) return;
        items.remove(foodItem);
    }

    public Map<FoodItem, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public double getTotalCost() {
        double total = 0;
        for (Map.Entry<FoodItem, Integer> e : items.entrySet()) {
            total += e.getKey().getPrice() * e.getValue();
        }
        return total;
    }

    public void clear() {
        items.clear();
    }

    @Override
    public String toString() {
        if (items.isEmpty()) return "Cart is empty";
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<FoodItem, Integer> e : items.entrySet()) {
            sb.append("Food Item: ").append(e.getKey().getName())
              .append(", Quantity: ").append(e.getValue())
              .append(", Cost: Rs. ").append(e.getKey().getPrice() * e.getValue())
              .append("\n");
        }
        sb.append("Total Cost: Rs. ").append(getTotalCost());
        return sb.toString();
    }
}
