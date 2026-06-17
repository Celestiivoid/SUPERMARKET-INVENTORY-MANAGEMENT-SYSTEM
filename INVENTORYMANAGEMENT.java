import java.util.Scanner;
import java.util.ArrayList;
public class INVENTORYMANAGEMENT {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> Product = new ArrayList<>();
    static ArrayList<Double> Price = new ArrayList<>();
    static ArrayList<Integer> Stock = new ArrayList<>(); 
    static String name = "CEO";
    static String pass = "CEO123"; 
    public static void main(String[] args) {

        while(!LOGIN()) {
            continue;
        }
        while(true) {
            System.out.println("=====SUPERMARKET-INVENTORY-MANAGEMENT=====");
            System.out.println("[1] Add Product");
            System.out.println("[2] View Products");
            System.out.println("[3] Search Product ");
            System.out.println("[4] Restock ");
            System.out.println("[5] Remove Product");
            System.out.println("[6] View Low Stock");
            System.out.println("[7] Sell Product");
            System.out.println("[8] Exit");

            System.out.println("Enter an option: ");
            int option;

            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(option < 1 || option >= 9) {
                System.out.println("Out of range!");
                continue;
            }

            switch(option) {
                case 1 -> ADD();
                case 2 -> VIEW();
                case 3 -> SEARCH();
                case 4 -> RESTOCK();
                case 5 -> REMOVE();
                case 6 -> LOWSTOCK();
                case 7 -> SELL();
                case 8 -> {
                    while(true) {
                        System.out.println("Do you want to exit? (Yes/No)");
                        String exit = scanner.nextLine();
                        if(exit.equalsIgnoreCase("Yes")) {
                            return;
                        }
                        else if(exit.equalsIgnoreCase("No")) {
                            break;
                        }
                        else {
                            System.out.println("Invalid input!");
                        }
                    }
                }
            }
        }
    }
    static boolean LOGIN() {
        System.out.println("=====SUPERMARKET-INVENTORY-MANAGEMENT-SYSTEM-LOGIN=====");

        System.out.println("USERNAME: ");
        String username = scanner.nextLine();

        if(username.isEmpty()) {
            System.out.println("Username field cannot be empty.");
            return false;
        }
        
        System.out.println("PASSWORD: ");
        String password = scanner.nextLine();

        if(password.isEmpty()) {
            System.out.println("Password field cannot be empty.");
            return false;
        }

        if(username.equals(name) && password.equals(pass)) {
            System.out.println("Login successful!");
            return true;
        }
        else {
            System.out.println("Invalid credentials!");
            return false;
        }

    }
    static void ADD() {
        while(true) {
            System.out.println("=====ADD-PRODUCT=====");
            System.out.println("Enter product name: ");
            String productN = scanner.nextLine();

            if(productN.isEmpty()) {
                System.out.println("Product name field cannot be empty.");
                continue;
            }

            System.out.println("Set price: ");
            Double productP;

            try {
                productP = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(productP <= 0) {
                System.out.println("Cannot input negative numbers for price.");
                continue;
            }

            System.out.println("Set stock: ");
            int productS;

            try {
                productS = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(productS <= 0) {
                System.out.println("Are you serious? lol, TRY AGAIN!! >:C");
                continue;
            }

            Product.add(productN);
            Price.add(productP);
            Stock.add(productS);
            System.out.println("Successfully added: " + productN + " to stock/s.");
            return;
        }
    }
    static void VIEW() {
        System.out.println("=====VIEW-PRODUCTS=====");

        if(Product.isEmpty()) {
            System.out.println("No stocks available.");
            return;
        }

        for(int i = 0; i < Product.size() && i < Price.size() && i < Stock.size(); i++) {
            System.out.println((i + 1) + "." + Product.get(i) + " | " + Price.get(i) + " | " + Stock.get(i));
        }
    }
    static void SEARCH() {
        while(true) {
            System.out.println("=====SEARCH-PRODUCT=====");

            if(Product.isEmpty()) {
                System.out.println("No products available to search.");
                return;
            }

            System.out.println("Search a product: ");
            String productSH = scanner.nextLine();
            for(int i = 0; i < Product.size() && i < Price.size() && i < Stock.size(); i++) {
                if(productSH.equalsIgnoreCase(Product.get(i))) {
                    System.out.println((i + 1) + "." + Product.get(i) + " | " + Price.get(i) + " | " + Stock.get(i));
                    return;
                }
            }
            System.out.println("Product unavailable.");
            return;
        }
    }
    static void RESTOCK() {
        while(true) {
            System.out.println("=====RESTOCK-PRODUCT/S=====");

            if(Product.isEmpty()) {
                System.out.println("No products available for restocking.");
                return;
            }

            for(int i = 0; i < Product.size() && i < Price.size() && i < Stock.size(); i++) {
                System.out.println((i + 1) + "." + Product.get(i) + " | " + Price.get(i) + " | " + Stock.get(i));
            }

            System.out.println("Select a product to restock: ");
            int restocking;

            try {
                restocking = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(restocking < 1 || restocking > Product.size()) {
                System.out.println("Out of range!");
                continue;
            }

            System.out.println("Enter amount to restock: ");
            int restockamt;

            try {
                restockamt = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(restockamt <= 0) {
                System.out.println("Cannot input negative numbers for restocks.");
                continue;
            }

            Stock.set(restocking - 1,restockamt += Stock.get(restocking - 1));
            System.out.println("Successfully restocked!");
            return;
        }
    }
    static void REMOVE() {
        while(true) {
            System.out.println("=====REMOVE-PRODUCT=====");

            if(Product.isEmpty()) {
                System.out.println("No products to remove.");
                return;
            }

            for(int i = 0; i < Product.size() && i < Price.size() && i < Stock.size(); i++) {
                System.out.println((i + 1) + "." + Product.get(i) + " | " + Price.get(i) + " | " + Stock.get(i));
            }

            System.out.println("Enter a product to remove: ");
            int removal;

            try {
                removal = Integer.parseInt(scanner.nextLine());
            } catch(NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(removal < 1 || removal > Product.size()) {
                System.out.println("Out of range!");
                continue;
            }

            Product.remove(removal - 1);
            Price.remove(removal - 1);
            Stock.remove(removal -1);
            System.out.println("Successfully removed!");
            return;
        }

    }
    static void LOWSTOCK() {
        System.out.println("=====LOW-STOCK-DETECTOR=====");

        if(Product.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for(int i = 0; i < Product.size() && i < Price.size() && i < Stock.size(); i++) {
            if(Stock.get(i) <= 5) {
                System.out.println((i + 1) + "." + Product.get(i) + " | " + Price.get(i) + " | " + Stock.get(i));
            }
        }
    }
    static void SELL() {
        while(true) {
            System.out.println("=====SELL-PRODUCT=====");
            
            if(Product.isEmpty()) {
                System.out.println("No product to sell");
                return;
            }

            for(int i = 0; i < Product.size() && i < Price.size() && i < Stock.size(); i++) {
                System.out.println((i + 1) + "." + Product.get(i) + " | " + Price.get(i) + " | " + Stock.get(i));
            }

            System.out.println("Enter a product to sell: ");
            int sell;

            try {
                sell = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e){
                System.out.println("Numbers only!");
                continue;
            }

            if(sell < 1 || sell > Product.size()) {
                System.out.println("Out of range!");
                continue;
            }

            System.out.println("Enter amount to sell: ");
            int amount;

            try {
                amount = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e){
                System.out.println("Numbers only!");
                continue;
            }

            if(amount <= 0) {
                System.out.println("Bro, are you daydreaming? lol");
                continue;
            }

            if(Stock.get(sell - 1) < amount) {
                System.out.println("Insufficient stock!");
                continue;
            } else {
                Stock.set(sell -1,Stock.get(sell -1) - amount);
                System.out.println("Successfully sold!");
                return;
            }

        }
    }
}