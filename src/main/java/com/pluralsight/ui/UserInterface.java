package com.pluralsight.ui;

import com.pluralsight.models.items.Chips;
import com.pluralsight.models.items.Drink;
import com.pluralsight.models.items.Item;
import com.pluralsight.models.items.Sandwich;
import com.pluralsight.models.orders.Order;
import com.pluralsight.models.toppings.RegularTopping;
import com.pluralsight.models.toppings.Sauce;
import com.pluralsight.models.toppings.Topping;
import com.pluralsight.models.toppings.premium.Cheese;
import com.pluralsight.models.toppings.premium.Meat;
import com.pluralsight.services.ReceiptUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    public static final Order order = new Order();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String in;

        do {
            System.out.println("1) New Order\n" +
                    "0) Exit");
            in = scanner.nextLine();

            switch (in) {
                case "1" -> displayOrdersMenu(scanner);
                case "0" -> {
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid input");
            }
        } while(!in.equalsIgnoreCase("0"));
    }

    public static void displayOrdersMenu(Scanner scanner) {
        String in;

        do {
            System.out.println("1) Add Sandwich\n" +
                    "2) Add Drink\n" +
                    "3) Add Chips\n" +
                    "4) Checkout\n" +
                    "0) Cancel Order");
            in = scanner.nextLine();

            switch (in) {
                case "1" -> addSandwichMenu(scanner);
                case "2" -> addDrink(scanner);
                case "3" -> addChips(scanner);
                case "4" -> checkout(scanner);
                case "0" -> { return; }
                default -> System.out.println("Invalid input");
            }
        } while (!in.equalsIgnoreCase("0"));
    }

    public static void addSandwichMenu(Scanner scanner) {
        String in;

        do {
            System.out.println("1) Add Custom Sandwich\n" +
//                    "2) Add BLT\n" +
//                    "3) Add Philly Cheese Steak\n" +
                    "0) Cancel Order");
            in = scanner.nextLine();

            switch (in) {
                case "1" -> addSandwich(scanner);
                case "0" -> { return; }
                default -> System.out.println("Invalid input");
            }
        } while (!in.equalsIgnoreCase("0"));
    }

    // TODO: Users can only select available options
    public static void addSandwich(Scanner scanner) {
        System.out.println("Select your bread: ");
        String bread = scanner.nextLine();

        System.out.println("Select your size (4/8/12): ");
        int size = scanner.nextInt();
        scanner.nextLine();

        List<Topping> toppings = new ArrayList<>();

        String input;
        do {
            System.out.println("Select your meat(s), empty line to go next: ");
            input = scanner.nextLine();

            if (input.isEmpty()) {
                break;
            }

            System.out.println("Extra meat? (yes/no): ");

            toppings.add(new Meat(input, scanner.nextLine().equalsIgnoreCase("Yes")));
        } while (!input.isEmpty());

        do {
            System.out.println("Select your cheese(s), empty line to go next: ");
            input = scanner.nextLine();

            if (input.isEmpty()) {
                break;
            }

            System.out.println("Extra cheese? (yes/no): ");

            toppings.add(new Cheese(input, scanner.nextLine().equalsIgnoreCase("Yes")));
        } while (!input.isEmpty());

        do {
            System.out.println("Select your topping(s), empty line to go next: ");
            input = scanner.nextLine();

            if (input.isEmpty()) {
                break;
            }

            toppings.add(new RegularTopping(input));
        } while (!input.isEmpty());

        do {
            System.out.println("Select your sauce(s), empty line to go next: ");
            input = scanner.nextLine();

            if (input.isEmpty()) {
                break;
            }

            toppings.add(new Sauce(input));
        } while (!input.isEmpty());

        System.out.println("Would you like your sandwich toasted? (yes/no): ");
        boolean isToasted = scanner.nextLine().equalsIgnoreCase("Yes");

        order.addItem(new Sandwich(bread, size, isToasted, toppings));
    }

    public static void addDrink(Scanner scanner) {
        String type;

        do {
            System.out.println("Select your drink(s), empty line to go next: ");
            type = scanner.nextLine();

            if (type.isEmpty()) {
                break;
            }

            System.out.println("Select your size (small, medium, large): ");
            String size = scanner.nextLine();
            order.addItem(new Drink(type, size));
        } while (!type.isEmpty());
    }

    public static void addChips(Scanner scanner) {
        String type;

        do {
            System.out.println("Select your chips, empty line to go next: ");
            type = scanner.nextLine();

            if (type.isEmpty()) {
                break;
            }

            order.addItem(new Chips(type));
        } while (!type.isEmpty());
    }

    public static void checkout(Scanner scanner) {
        if (order.isEmpty()) {
            System.out.println("There is no order!");
            return;
        }
        System.out.print(order.getDetails());

        String input;
        do {

            System.out.println("1) Confirm\n" +
                    "0) Cancel");
            input = scanner.nextLine();
            switch (input) {
                case "1" -> {
                    System.out.println("Order Confirmed!");
                    ReceiptUtil.saveReceipt(order);
                }
                case "0" -> {
                    System.out.println("Order Cancelled!");
                    return;
                }
                default -> System.out.println("Invalid input");
            }
        } while (!input.equalsIgnoreCase("0"));
    }
}
