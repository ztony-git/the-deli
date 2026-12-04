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
import com.pluralsight.services.OrderService;
import com.pluralsight.util.ColorUtil;
import com.pluralsight.util.ReceiptUtil;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Component
public class UserInterface {
    private final Order order;

    public UserInterface(OrderService orderService) {
        this.order = orderService.getOrder();
    }

    public void display() {
        // ascii art obtained from https://patorjk.com/software/taag/#p=display&f=Graffiti&t=Hello&x=none&v=4&h=4&w=80&we=false
        System.out.println(ColorUtil.gradientString("                                              \n" +
                "  ▄▄▄▄▄▄▄                 ▄▄▄▄▄▄        ▄▄    \n" +
                " █▀▀██▀▀▀▀ █▄            █▀██▀▀██        ██   \n" +
                "    ██     ██              ██   ██       ██ ▀▀\n" +
                "    ██     ████▄ ▄█▀█▄     ██   ██ ▄█▀█▄ ██ ██\n" +
                "    ██     ██ ██ ██▄█▀   ▄ ██   ██ ██▄█▀ ██ ██\n" +
                "    ▀██▄  ▄██ ██▄▀█▄▄▄   ▀██▀███▀ ▄▀█▄▄▄▄██▄██\n", new int[]{255, 125, 93}, new int[]{140, 30, 3}));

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

    public void displayOrdersMenu(Scanner scanner) {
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

    public void addSandwichMenu(Scanner scanner) {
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

    public <T> String listItems(String listMessage, T[] list, boolean repeatable, Scanner scanner) {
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

    public void addCustomSandwich(Scanner scanner) {
        separator();
        String bread = listItems("Bread", Sandwich.getBreadOptions(), false, scanner);
        System.out.println("Selected Bread: " + bread);

        Integer size = (Integer.parseInt(listItems("Sandwich Size", Sandwich.getSizeOptions(), false, scanner)));
        System.out.println("Selected Size: " + size + "\"");

        List<Topping> toppings = new ArrayList<>();
        String input = "";

        do {
            input = listItems("Meat(s)", Meat.getOptions(), true, scanner);

            if (input.isEmpty()) {
                break;
            }

            System.out.println("Extra meat? (yes/no): ");

            toppings.add(new Meat(input, scanner.nextLine().equalsIgnoreCase("Yes")));
        } while (!input.isEmpty());

        do {
            input = listItems("Cheese(s)", Cheese.getOptions(), true, scanner);

            if (input.isEmpty()) {
                break;
            }

            System.out.println("Extra cheese? (yes/no): ");

            toppings.add(new Cheese(input, scanner.nextLine().equalsIgnoreCase("Yes")));
        } while (!input.isEmpty());

        do {
            input = listItems("Topping(s)", RegularTopping.getOptions(), true, scanner);

            if (input.isEmpty()) {
                break;
            }

            toppings.add(new RegularTopping(input));
        } while (!input.isEmpty());

        do {
            input = listItems("Sauce(s)", Sauce.getOptions(), true, scanner);

            if (input.isEmpty()) {
                break;
            }

            toppings.add(new Sauce(input));
        } while (!input.isEmpty());

        System.out.println("Would you like your sandwich toasted? (yes/no): ");
        boolean isToasted = scanner.nextLine().equalsIgnoreCase("Yes");

        order.addItem(new Sandwich(bread, size, isToasted, toppings));
    }

    public void addDrink(Scanner scanner) {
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

    public void addChips(Scanner scanner) {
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

    public void editOrder(Scanner scanner) {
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
        } while (!in.equalsIgnoreCase(""));
    }

    public void editItemMenu(Scanner scanner, Item chosenItem, int index) {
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
                        editSandwich(scanner, (Sandwich) chosenItem);
                    } else if (chosenItem instanceof Drink) {
                        editDrink(scanner, (Drink) chosenItem);
                    } else if (chosenItem instanceof Chips) {
                        editChips(scanner, (Chips) chosenItem);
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

    public void editSandwich(Scanner scanner, Sandwich sandwich) {
        String in;
        do {
            separator();
            System.out.println("Choose option to edit for " + sandwich);
            System.out.println("""
                    1) Bread Type
                    2) Size
                    3) Toasted
                    4) Toppings
                    0) Cancel""");
            in = scanner.nextLine();

            switch (in) {
                case "1" -> {
                    String type = listItems("Bread Types", Sandwich.getBreadOptions(), false, scanner);
                    sandwich.setType(type);
                }
                case "2" -> {
                    int size = Integer.parseInt(listItems("Size", Sandwich.getSizeOptions(), false, scanner));
                    sandwich.setSize(size);
                }
                case "3" -> {
                    System.out.println("Would you like your sandwich toasted? (yes/no): ");
                    String toasted = scanner.nextLine();
                    sandwich.setToasted(toasted.equalsIgnoreCase("Yes"));
                }
                case "4" -> editSandwichToppings(scanner, sandwich);
                case "0" -> {
                    System.out.println("Cancelled edit for " + sandwich);
                    return;
                }
            }
        } while (!in.equalsIgnoreCase("0"));
    }

    public void editSandwichToppings(Scanner scanner, Sandwich sandwich) {
        String in;

        do {
            separator();
            System.out.println("Choose topping to edit: ");
            System.out.print(sandwich.toppingsToString());
            System.out.println("""
            A) Add Topping
            0) Cancel Edit""");
            in = scanner.nextLine();

            if (in.equalsIgnoreCase("A")) {
                addSandwichToppings(scanner, sandwich);
                break;
            }

            int index = Integer.parseInt(in) - 1;

            if (index == -1) {
                return;
            }

            Topping chosenTopping = sandwich.getTopping(index);
            if (chosenTopping == null) {
                System.out.println("Invalid item or index");
            }

            editTopping(scanner, sandwich, chosenTopping, index);
        } while (!in.equalsIgnoreCase(""));
    }

    public void editTopping(Scanner scanner, Sandwich sandwich, Topping topping, int index) {
        String in;
        do {
            separator();
            System.out.println("Selected Topping: ");
            System.out.println(topping);
            System.out.println("""
                    1) Edit
                    2) Remove
                    0) Cancel Edit""");
            in = scanner.nextLine();

            switch (in) {
                case "1" -> {
//                    String type = listItems(topping.getClass().getSimpleName(), topping.getOptionsFromObject(), false, scanner);
//                    topping.setType(type);
                    if (topping instanceof Meat) {
                        String type = listItems("Meats", Meat.getOptions(), false, scanner);
                        topping.setType(type);

                        System.out.println("Extra meat? (yes/no): ");
                        ((Meat) topping).setExtra(scanner.nextLine().equalsIgnoreCase("Yes"));
                    } else if (topping instanceof Cheese) {
                        String type = listItems("Cheeses", Cheese.getOptions(), false, scanner);
                        topping.setType(type);

                        System.out.println("Extra meat? (yes/no): ");
                        ((Cheese) topping).setExtra(scanner.nextLine().equalsIgnoreCase("Yes"));
                    } else if (topping instanceof RegularTopping) {
                        String type = listItems("Toppings", RegularTopping.getOptions(), false, scanner);
                        topping.setType(type);
                    } else if (topping instanceof Sauce) {
                        String type = listItems("Sauces", Sauce.getOptions(), false, scanner);
                        topping.setType(type);
                    }
                }
                case "2" -> {
                    sandwich.removeTopping(index);
                    return;
                }
                case "0" -> {
                    System.out.println("Cancelled edit for " + topping);
                    return;
                }
                default -> System.out.println("Invalid item or index");
            }
        } while (!in.equalsIgnoreCase("0"));
    }

    public void addSandwichToppings(Scanner scanner, Sandwich sandwich) {
        String in;
        do {
            separator();
            System.out.println("""
                    Select type of topping to insert:
                    1) Meat
                    2) Cheese
                    3) Regular Toppings
                    4) Sauce
                    0) Cancel""");

            in = scanner.nextLine();
            switch (in) {
                case "1" -> {
                    String meat = "";
                    do {
                        meat = listItems("Meat(s)", Meat.getOptions(), true, scanner);

                        if (meat.isEmpty()) {
                            break;
                        }

                        System.out.println("Extra meat? (yes/no): ");

                        sandwich.addTopping(new Meat(meat, scanner.nextLine().equalsIgnoreCase("Yes")));
                    } while (!meat.isEmpty());
                }
                case "2" -> {
                    String cheese = "";
                    do {
                        cheese = listItems("Cheese(s)", Cheese.getOptions(), true, scanner);

                        if (cheese.isEmpty()) {
                            break;
                        }

                        System.out.println("Extra cheese? (yes/no): ");

                        sandwich.addTopping(new Cheese(cheese, scanner.nextLine().equalsIgnoreCase("Yes")));
                    } while (!cheese.isEmpty());
                }
                case "3" -> {
                    String topping = "";
                    do {
                        topping = listItems("Topping(s)", RegularTopping.getOptions(), true, scanner);

                        if (topping.isEmpty()) {
                            break;
                        }

                        sandwich.addTopping(new RegularTopping(topping));
                    } while (!topping.isEmpty());
                }
                case "4" -> {
                    String sauce = "";
                    do {
                        sauce = listItems("Sauce(s)", Sauce.getOptions(), true, scanner);

                        if (sauce.isEmpty()) {
                            break;
                        }

                        sandwich.addTopping(new Sauce(sauce));
                    } while (!sauce.isEmpty());
                }
                case "0" -> {
                    System.out.println("Cancelled topping insert for " + sandwich);
                    return;
                }
                default -> System.out.println("Invalid type or index");
            }
        } while (!in.equalsIgnoreCase("0"));
    }

    public void editDrink(Scanner scanner, Drink drink) {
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

    public void editChips(Scanner scanner, Chips chips) {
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

    public void checkout(Scanner scanner) {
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

    public void separator() {
        System.out.println("------------------------------------------------------");
    }
}
