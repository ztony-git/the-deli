package com.pluralsight.ui;

import com.pluralsight.models.items.Chips;
import com.pluralsight.models.items.Drink;
import com.pluralsight.models.items.Item;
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

    public static void display() {
        Scanner scanner = new Scanner(System.in);
        String in;

        do {
            separator();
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
            separator();
            System.out.println("""
                    1) Add Sandwich
                    2) Add Drink
                    3) Add Chips
                    4) Edit Order
                    5) Checkout
                    0) Cancel Order""");
            in = scanner.nextLine();

            switch (in) {
                case "1" -> addSandwichMenu(scanner);
                case "2" -> addDrink(scanner);
                case "3" -> addChips(scanner);
                case "4" -> editOrder(scanner);
                case "5" -> checkout(scanner);
                case "0" -> { return; }
                default -> System.out.println("Invalid input");
            }
        } while (!in.equalsIgnoreCase("0"));
    }

    public static void addSandwichMenu(Scanner scanner) {
        String in;

        do {
            separator();
            System.out.println("""
                    1) Add Custom Sandwich
                    2) Add BLT
                    3) Add Philly Cheese Steak
                    0) Cancel Order""");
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
        separator();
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
        separator();
        String type;

        do {
            type = listItems("Drink(s)", Drink.getDrinkOptions(), true, scanner);

            if (type.isEmpty()) {
                break;
            }

            String size = listItems("Size", Drink.getSizeOptions(), false, scanner);
            order.addItem(new Drink(type, size));
        } while (!type.isEmpty());
    }

    public static void addChips(Scanner scanner) {
        separator();
        String type;

        do {
            type = listItems("Chips", Chips.getOptions(), true, scanner);

            if (type.isEmpty()) {
                break;
            }

            order.addItem(new Chips(type));
        } while (!type.isEmpty());
    }

    public static void editOrder(Scanner scanner) {
        String in;

        do {
            separator();
            System.out.println("Choose item to edit: ");
            System.out.print(order.getDetails());
            System.out.println("0) Cancel Edit");
            in = scanner.nextLine();

            int index = Integer.parseInt(in) - 1;

            if (index == -1) {
                return;
            }

            Item chosenItem = order.getItem(index);
            if (chosenItem == null) {
                System.out.println("Invalid item or index");
            }

            editItemMenu(scanner, chosenItem, index);
//            if (chosenItem instanceof Sandwich) {
//                // editSandwich
//            } else if (chosenItem instanceof Drink) {
//                editDrinkMenu(scanner, (Drink) chosenItem, index); ;
//            } else if (chosenItem instanceof Chips) {
//                editChips(scanner, (Chips) chosenItem, index);
//            }
        } while (!in.equalsIgnoreCase(""));
    }

    public static void editItemMenu(Scanner scanner, Item chosenItem, int index) {
        String in;
        do {
            separator();
            System.out.println("Selected Item: ");
            System.out.println(chosenItem);
            System.out.println("""
                    1) Edit
                    2) Remove
                    0) Cancel Edit""");
            in = scanner.nextLine();

            switch (in) {
                case "1" -> {
                    if (chosenItem instanceof Sandwich) {
                        // editSandwich
                    } else if (chosenItem instanceof Drink) {
                        editDrink(scanner, (Drink) chosenItem, index);
                    } else if (chosenItem instanceof Chips) {
                        editChips(scanner, (Chips) chosenItem, index);
                    }
                }
                case "2" -> {
                    order.removeItem(index);
                    return;
                }
                case "0" -> {
                    System.out.println("Cancelled edit for " + chosenItem);
                    return;
                }
                default -> System.out.println("Invalid item or index");
            }
        } while (!in.equalsIgnoreCase("0"));
    }

    public static void editDrink(Scanner scanner, Drink drink, int index) {
        String in;
        do {
            separator();
            System.out.println("Choose option to edit for " + drink);
            System.out.println("""
                    1) Drink Type
                    2) Size
                    0) Cancel""");
            in = scanner.nextLine();

            switch (in) {
                case "1" -> {
                    String type = listItems("Drink(s)", Drink.getDrinkOptions(), false, scanner);
                    drink.setType(type);
                }
                case "2" -> {
                    String size = listItems("Size", Drink.getSizeOptions(), false, scanner);
                    drink.setSize(size);
                }
                case "0" -> {
                    System.out.println("Cancelled edit for " + drink);
                    return;
                }
            }
        } while (!in.equalsIgnoreCase("0"));
    }

    public static void editChips(Scanner scanner, Chips chips, int index) {
        String in;
        do {
            separator();
            System.out.println("Choose option to edit for " + chips);
            System.out.println("""
                    1) Chips Type
                    0) Cancel""");
            in = scanner.nextLine();

            switch (in) {
                case "1" -> {
                    String type = listItems("Chips", Chips.getOptions(), false, scanner);
                    chips.setType(type);
                }
                case "0" -> {
                    System.out.println("Cancelled edit for " + chips);
                    return;
                }
            }
        } while (!in.equalsIgnoreCase("0"));
    }

    public static void checkout(Scanner scanner) {
        separator();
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

    public static void separator() {
        System.out.println("------------------------------------------------------");
    }
}
