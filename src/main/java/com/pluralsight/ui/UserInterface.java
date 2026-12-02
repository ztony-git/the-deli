package com.pluralsight.ui;

import com.pluralsight.models.items.Chips;
import com.pluralsight.models.items.Drink;
import com.pluralsight.models.items.sandwich.BLT;
import com.pluralsight.models.items.sandwich.PhillyCheeseSteak;
import com.pluralsight.models.items.sandwich.Sandwich;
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
                    "2) Add BLT\n" +
                    "3) Add Philly Cheese Steak\n" +
                    "0) Cancel Order");
            in = scanner.nextLine();

            switch (in) {
                case "1" -> addCustomSandwich(scanner);
                case "2" -> order.addItem(new BLT());
                case "3" -> order.addItem(new PhillyCheeseSteak());
                case "0" -> { return; }
                default -> System.out.println("Invalid input");
            }
        } while (!in.equalsIgnoreCase("0"));
    }

    public static <T> String listItems(String listMessage, T[] list, boolean repeatable, Scanner scanner) {
        StringBuilder listing = new StringBuilder();
        listing.append("Select your ").append(listMessage);
        if (repeatable) {
            listing.append(" (empty line to go next)");
        }
        listing.append(":\n");

        for (int i = 1; i <= list.length; i++) {
            listing.append(i).append(". ").append(list[i - 1]).append("\n");
        }
        listing.delete(listing.length() - 1, listing.length());

        String in = "";

        do {
            try {
                System.out.println(listing);
                String chosen = scanner.nextLine();

                if (repeatable && chosen.isEmpty()) {
                    return "";
                } else if (chosen.isEmpty()) {
                    throw new IndexOutOfBoundsException("Empty index!");
                }

                in = String.valueOf(list[Integer.parseInt(chosen) - 1]);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        } while (in.isEmpty());

        return in;
    }

    public static void addCustomSandwich(Scanner scanner) {
        String[] breadTypes = {"White", "Wheat", "Rye", "Wrap"};
        String bread = listItems("Bread", breadTypes, false, scanner);
        System.out.println("Selected Bread: " + bread);

        Integer[] sizes = {4, 8, 12};
        Integer size = (Integer.parseInt(listItems("Sandwich Size", sizes, false, scanner)));
        System.out.println("Selected Size: " + size + "\"");

        List<Topping> toppings = new ArrayList<>();
        String input = "";

        String[] meatTypes = {"Steak", "Ham", "Salami", "Roast Beef", "Chicken", "Bacon"};
        do {
            input = listItems("Meat(s)", meatTypes, true, scanner);

            if (input.isEmpty()) {
                break;
            }

            System.out.println("Extra meat? (yes/no): ");

            toppings.add(new Meat(input, scanner.nextLine().equalsIgnoreCase("Yes")));
        } while (!input.isEmpty());

        String[] cheeseTypes = {"American", "Provolone", "Cheddar", "Swiss"};
        do {
            input = listItems("Cheese(s)", cheeseTypes, true, scanner);

            if (input.isEmpty()) {
                break;
            }

            System.out.println("Extra cheese? (yes/no): ");

            toppings.add(new Cheese(input, scanner.nextLine().equalsIgnoreCase("Yes")));
        } while (!input.isEmpty());

        String[] toppingTypes = {"Lettuce", "Peppers", "Onions", "Tomatoes", "Jalapeños", "Cucumbers", "Pickles", "Guacamole", "Mushrooms"};
        do {
            input = listItems("Topping(s)", toppingTypes, true, scanner);

            if (input.isEmpty()) {
                break;
            }

            toppings.add(new RegularTopping(input));
        } while (!input.isEmpty());

        String[] sauceTypes = {"Mayo", "Mustard", "Ketchup", "Italian", "Thousand Island", "Vinaigrette", "Ranch"};
        do {
            input = listItems("Sauce(s)", sauceTypes, true, scanner);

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

        String[] drinkTypes = {"Cola", "Lemonade", "Iced Tea", "Water"};
        String[] sizeTypes = {"Small", "Medium", "Large"};
        do {
            type = listItems("Drink(s)", drinkTypes, true, scanner);

            if (type.isEmpty()) {
                break;
            }

            String size = listItems("Size", sizeTypes, false, scanner);
            order.addItem(new Drink(type, size));
        } while (!type.isEmpty());
    }

    public static void addChips(Scanner scanner) {
        String type;

        String[] chipTypes = {"Classic", "BBQ", "Sour Cream", "Salt & Vinegar"};
        do {
            type = listItems("Chips", chipTypes, true, scanner);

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
        System.out.print(ReceiptUtil.makeReceipt(order));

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
