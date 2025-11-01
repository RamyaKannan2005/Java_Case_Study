package com.tnsif.fooddeliverysystem.services;



import com.tnsif.fooddeliverysystem.entities.*;


public class CustomerService {

    
    public static boolean createCustomer(int userId, String username, long contactNo) {
        if (username == null || username.isBlank()) {
            System.out.println("❌ Username cannot be empty.");
            return false;
        }
        if (contactNo <= 0) {
            System.out.println("❌ Invalid contact number.");
            return false;
        }

        if (AdminService.findCustomerById(userId) != null) {
            System.out.println("⚠️ Customer already exists with ID: " + userId);
            return false;
        }

        Customer c = new Customer(userId, username, contactNo);
        AdminService.addCustomer(c);
        System.out.println("✅ Customer created successfully!");
        return true;
    }

    
    public static void viewAllFoodItems() {
        System.out.println("\n📜 Available Restaurants and Menus:");
        AdminService.viewRestaurantsAndMenus();
    }

    public static boolean addFoodToCart(int customerId, int restaurantId, int foodItemId, int quantity) {
        if (quantity <= 0) {
            System.out.println("❌ Quantity must be greater than zero.");
            return false;
        }

        Customer c = AdminService.findCustomerById(customerId);
        if (c == null) {
            System.out.println("❌ Customer not found!");
            return false;
        }

        Restaurant r = AdminService.findRestaurantById(restaurantId);
        if (r == null) {
            System.out.println("❌ Restaurant not found!");
            return false;
        }

        FoodItem fi = r.findFoodById(foodItemId);
        if (fi == null) {
            System.out.println("❌ Food item not found in the restaurant!");
            return false;
        }

        c.getCart().addItem(fi, quantity);
        System.out.println("✅ " + quantity + " × " + fi.getName() + " added to your cart!");
        return true;
    }

    
    public static void viewCart(int customerId) {
        Customer c = AdminService.findCustomerById(customerId);
        if (c == null) {
            System.out.println("❌ Customer not found!");
            return;
        }
        System.out.println("\n🛒 Your Cart:");
        System.out.println(c.getCart());
    }

    
    public static int placeOrder(int customerId, String deliveryAddress) {
        int orderId = AdminService.createOrderFromCart(customerId, deliveryAddress);
        if (orderId == -1) {
            System.out.println("❌ Order placement failed. Please check your cart or details.");
        } else {
            System.out.println("✅ Order placed successfully! Order ID: " + orderId);
        }
        return orderId;
    }

   
    public static void viewOrdersForCustomer(int customerId) {
        boolean found = false;
        System.out.println("\n📦 Your Orders:");
        for (Order o : DataStore.orders) {
            if (o.getCustomer().getUserId() == customerId) {
                System.out.println(o);
                found = true;
            }
        }
        if (!found) {
            System.out.println("⚠️ You have no orders yet.");
        }
    }
}
