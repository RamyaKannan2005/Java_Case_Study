package com.tnsif.fooddeliverysystem.services;


import com.tnsif.fooddeliverysystem.entities.*;
import java.util.ArrayList;
import java.util.List;


public class DataStore {
    public static List<Restaurant> restaurants = new ArrayList<>();
    public static List<Customer> customers = new ArrayList<>();
    public static List<DeliveryPerson> deliveryPersons = new ArrayList<>();
    public static List<Order> orders = new ArrayList<>();

    public static int nextFoodId = 1;
    public static int nextOrderId = 1;
}
