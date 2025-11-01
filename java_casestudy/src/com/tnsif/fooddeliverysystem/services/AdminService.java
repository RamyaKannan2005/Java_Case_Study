package com.tnsif.fooddeliverysystem.services;



import com.tnsif.fooddeliverysystem.entities.*;
import java.util.List;


public class AdminService {

    
    public static void addRestaurant(int id, String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("Restaurant name cannot be empty!");
            return;
        }
        for (Restaurant r : DataStore.restaurants) {
            if (r.getId() == id) {
                System.out.println("❌ Restaurant ID already exists!");
                return;
            }
        }
        DataStore.restaurants.add(new Restaurant(id, name));
        System.out.println("✅ Restaurant added successfully!");
    }

   
    public static boolean addFoodItemToRestaurant(int restaurantId, String name, double price) {
        if (name == null || name.isBlank() || price <= 0) {
            System.out.println("❌ Invalid food item details.");
            return false;
        }
        Restaurant r = findRestaurantById(restaurantId);
        if (r == null) {
            System.out.println("❌ Restaurant not found!");
            return false;
        }
        FoodItem fi = new FoodItem(DataStore.nextFoodId++, name, price);
        r.addFoodItem(fi);
        System.out.println("✅ Food item added successfully to " + r.getName());
        return true;
    }

    
    public static boolean removeFoodItemFromRestaurant(int restaurantId, int foodItemId) {
        Restaurant r = findRestaurantById(restaurantId);
        if (r == null) {
            System.out.println("❌ Restaurant not found!");
            return false;
        }
        boolean removed = r.removeFoodItemById(foodItemId);
        if (removed)
            System.out.println("✅ Food item removed successfully.");
        else
            System.out.println("❌ Food item not found in this restaurant.");
        return removed;
    }

    
    public static Restaurant findRestaurantById(int id) {
        for (Restaurant r : DataStore.restaurants) {
            if (r.getId() == id) return r;
        }
        return null;
    }

   
    public static void viewRestaurantsAndMenus() {
        if (DataStore.restaurants.isEmpty()) {
            System.out.println("⚠️ No restaurants added yet.");
            return;
        }
        for (Restaurant r : DataStore.restaurants) {
            System.out.println(r);
        }
    }

    
    public static void viewOrders() {
        if (DataStore.orders.isEmpty()) {
            System.out.println("⚠️ No orders available.");
            return;
        }
        for (Order o : DataStore.orders) {
            System.out.println(o);
        }
    }

    
    public static void addDeliveryPerson(int id, String name, long contactNo) {
        for (DeliveryPerson d : DataStore.deliveryPersons) {
            if (d.getDeliveryPersonId() == id) {
                System.out.println("❌ Delivery person ID already exists!");
                return;
            }
        }
        DataStore.deliveryPersons.add(new DeliveryPerson(id, name, contactNo));
        System.out.println("✅ Delivery person added successfully!");
    }

   
    public static DeliveryPerson findDeliveryPersonById(int id) {
        for (DeliveryPerson d : DataStore.deliveryPersons) {
            if (d.getDeliveryPersonId() == id) return d;
        }
        return null;
    }

    
    public static boolean assignDeliveryPersonToOrder(int orderId, int deliveryPersonId) {
        Order o = findOrderById(orderId);
        DeliveryPerson d = findDeliveryPersonById(deliveryPersonId);
        if (o == null) {
            System.out.println("❌ Order not found!");
            return false;
        }
        if (d == null) {
            System.out.println("❌ Delivery person not found!");
            return false;
        }
        o.setDeliveryPerson(d);
        o.setStatus("Assigned");
        System.out.println("✅ Delivery person assigned to order successfully!");
        return true;
    }

   
    public static Order findOrderById(int orderId) {
        for (Order o : DataStore.orders) {
            if (o.getOrderId() == orderId) return o;
        }
        return null;
    }

   
    public static void addCustomer(Customer c) {
        if (findCustomerById(c.getUserId()) != null) {
            System.out.println("❌ Customer already exists!");
            return;
        }
        DataStore.customers.add(c);
    }

   
    public static Customer findCustomerById(int id) {
        for (Customer c : DataStore.customers) {
            if (c.getUserId() == id) return c;
        }
        return null;
    }

    public static int createOrderFromCart(int customerId, String deliveryAddress) {
        Customer c = findCustomerById(customerId);
        if (c == null) {
            System.out.println("❌ Customer not found!");
            return -1;
        }
        Cart cart = c.getCart();
        if (cart.getItems().isEmpty()) {
            System.out.println("⚠️ Cart is empty. Cannot place order.");
            return -1;
        }
        Order o = new Order(DataStore.nextOrderId++, c);
        for (var entry : cart.getItems().entrySet()) {
            o.addItem(entry.getKey(), entry.getValue());
        }
        o.setDeliveryAddress(deliveryAddress == null ? "Not specified" : deliveryAddress);
        o.setStatus("Placed");
        DataStore.orders.add(o);
        cart.clear();
        System.out.println("✅ Order placed successfully! Order ID: " + o.getOrderId());
        return o.getOrderId();
    }
}
