package com.tnsif.fooddeliverysystem.application;

import com.tnsif.fooddeliverysystem.services.AdminService;
import com.tnsif.fooddeliverysystem.services.CustomerService;
import java.util.InputMismatchException;
import java.util.Scanner;


public class FoodDeliveryMain {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
       
        seedSampleData();

        
        showWelcomeScreen();

   
        while (true) {
            System.out.println();
            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║      🌐  MAIN MENU – CHOOSE ROLE     ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1️⃣  Admin Menu                     ║");
            System.out.println("║  2️⃣  Customer Menu                  ║");
            System.out.println("║  3️⃣  Exit Application               ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("👉 Enter your choice: ");

            int opt = readInt();
            switch (opt) {
                case 1 -> adminMenu();
                case 2 -> customerMenu();
                case 3 -> {
                    System.out.println("\n--------------------------------------");
                    System.out.println("👋 Thank you for using our system!");
                    System.out.println("💚 Have a great day!");
                    System.out.println("--------------------------------------");
                    return;
                }
                default -> System.out.println("⚠️ Invalid option. Please try again.");
            }
        }
    }

  
    private static void showWelcomeScreen() {
      
        System.out.println("         🍔 😄 HEY FOODIE! WELCOME TO...");
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║                                                        ║");
        System.out.println("║     🍕         ONLINE FOOD DELIVERY SYSTEM  🍟          ║   ");
        System.out.println("║                                                        ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  😋 Hungry? Don’t worry! Food is just a click away!    ║");
        System.out.println("║  🛵 We deliver happiness right to your doorstep!       ║");
        System.out.println("║  💚  Eat Well.  Live Better.  😄 Smile Always!         ║");
        System.out.println("║                                                        ║");
        System.out.println("║                                                        ║");
        System.out.println("║                                                        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println("🌟🌟🌟🌟🌟🌟🌟🌟🌟🌟🌟🌟🌟🌟🌟🌟🌟🌟🌟🌟");
        System.out.println();
        System.out.println("🎉 Let's get started! Your delicious journey begins here!");
        System.out.println();
    }

   
    private static void adminMenu() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║            👨‍💼 ADMIN DASHBOARD             ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║ 1️⃣  Add Restaurant                       ║");
            System.out.println("║ 2️⃣  Add Food Item to Restaurant          ║");
            System.out.println("║ 3️⃣  Remove Food Item from Restaurant     ║");
            System.out.println("║ 4️⃣  View Restaurants and Menus           ║");
            System.out.println("║ 5️⃣  View Orders                          ║");
            System.out.println("║ 6️⃣  Add Delivery Person                  ║");
            System.out.println("║ 7️⃣  Assign Delivery Person to Order      ║");
            System.out.println("║ 8️⃣  Back to Main Menu                    ║");
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.print("👉 Choose an option: ");
            int opt = readInt();

            try {
                switch (opt) {
                    case 1 -> {
                        System.out.print("Enter Restaurant ID: ");
                        int rid = readInt();
                        System.out.print("Enter Restaurant Name: ");
                        String name = sc.nextLine();
                        AdminService.addRestaurant(rid, name);
                    }
                    case 2 -> {
                        System.out.print("Enter Restaurant ID: ");
                        int rid = readInt();
                        System.out.print("Enter Food Item Name: ");
                        String fname = sc.nextLine();
                        System.out.print("Enter Food Item Price: ");
                        double price = readDouble();
                        AdminService.addFoodItemToRestaurant(rid, fname, price);
                    }
                    case 3 -> {
                        System.out.print("Enter Restaurant ID: ");
                        int rid = readInt();
                        System.out.print("Enter Food Item ID: ");
                        int fid = readInt();
                        AdminService.removeFoodItemFromRestaurant(rid, fid);
                    }
                    case 4 -> AdminService.viewRestaurantsAndMenus();
                    case 5 -> AdminService.viewOrders();
                    case 6 -> {
                        System.out.print("Enter Delivery Person ID: ");
                        int did = readInt();
                        System.out.print("Enter Delivery Person Name: ");
                        String dname = sc.nextLine();
                        System.out.print("Enter Contact No.: ");
                        long contact = readLong();
                        AdminService.addDeliveryPerson(did, dname, contact);
                    }
                    case 7 -> {
                        System.out.print("Enter Order ID: ");
                        int oid = readInt();
                        System.out.print("Enter Delivery Person ID: ");
                        int did = readInt();
                        AdminService.assignDeliveryPersonToOrder(oid, did);
                    }
                    case 8 -> {
                        System.out.println("↩️  Returning to Main Menu...");
                        return;
                    }
                    default -> System.out.println("⚠️ Invalid choice. Please select from 1-8.");
                }
            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
                sc.nextLine(); // clear scanner buffer
            }
        }
    }

    
    private static void customerMenu() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║            👩‍🍳 CUSTOMER DASHBOARD          ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║ 1️⃣  Add Customer                         ║");
            System.out.println("║ 2️⃣  View Food Items                      ║");
            System.out.println("║ 3️⃣  Add Food to Cart                     ║");
            System.out.println("║ 4️⃣  View Cart                            ║");
            System.out.println("║ 5️⃣  Place Order                          ║");
            System.out.println("║ 6️⃣  View Orders                          ║");
            System.out.println("║ 7️⃣  Back to Main Menu                    ║");
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.print("👉 Choose an option: ");
            int opt = readInt();

            try {
                switch (opt) {
                    case 1 -> {
                        System.out.print("Enter User ID: ");
                        int uid = readInt();
                        System.out.print("Enter Username: ");
                        String uname = sc.nextLine();
                        System.out.print("Enter Contact No.: ");
                        long contact = readLong();
                        CustomerService.createCustomer(uid, uname, contact);
                    }
                    case 2 -> CustomerService.viewAllFoodItems();
                    case 3 -> {
                        System.out.print("Enter Customer ID: ");
                        int cid = readInt();
                        System.out.print("Enter Restaurant ID: ");
                        int rid = readInt();
                        System.out.print("Enter Food Item ID: ");
                        int fid = readInt();
                        System.out.print("Enter Quantity: ");
                        int qty = readInt();
                        CustomerService.addFoodToCart(cid, rid, fid, qty);
                    }
                    case 4 -> {
                        System.out.print("Enter Customer ID: ");
                        int cid = readInt();
                        CustomerService.viewCart(cid);
                    }
                    case 5 -> {
                        System.out.print("Enter Customer ID: ");
                        int cid = readInt();
                        System.out.print("Enter Delivery Address (or press Enter for none): ");
                        String addr = sc.nextLine();
                        CustomerService.placeOrder(cid, addr);
                    }
                    case 6 -> {
                        System.out.print("Enter Customer ID: ");
                        int cid = readInt();
                        CustomerService.viewOrdersForCustomer(cid);
                    }
                    case 7 -> {
                        System.out.println("↩️  Returning to Main Menu...");
                        return;
                    }
                    default -> System.out.println("⚠️ Invalid option. Please select between 1 and 7.");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input! Please enter correct data type.");
                sc.nextLine(); // Clear invalid input
            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
        }
    }

  

    private static int readInt() {
        while (true) {
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                return v;
            } catch (NumberFormatException e) {
                System.out.print("⚠️  Please enter a valid integer: ");
            }
        }
    }

    private static long readLong() {
        while (true) {
            try {
                long v = Long.parseLong(sc.nextLine().trim());
                return v;
            } catch (NumberFormatException e) {
                System.out.print("⚠️  Please enter a valid number: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                double v = Double.parseDouble(sc.nextLine().trim());
                return v;
            } catch (NumberFormatException e) {
                System.out.print("⚠️  Please enter a valid decimal value: ");
            }
        }
    }

   
    private static void seedSampleData() {
        System.out.println("📦 Loading sample data...");
        AdminService.addRestaurant(101, "HariOmDhaba");
        AdminService.addRestaurant(102, "ExpressInn");

        AdminService.addFoodItemToRestaurant(101, "PanjabiThali", 340.0);
        AdminService.addFoodItemToRestaurant(101, "PavBhaji", 140.0);

        CustomerService.createCustomer(1001, "Alpana", 7720092235L);
        System.out.println("✅ Sample data loaded successfully!");
    }
}
