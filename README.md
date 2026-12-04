# The Deli
A console app that allows users to purchase items from a deli while accepting HTTP requests.
<!-- HOW TO USE THIS TEMPLATE
     Save it as README.md at the root of your project, next to pom.xml. Replace every comment like this one
     with your own text; comments do not show on GitHub, so what you leave untouched shows as an empty heading.
     Two sections are optional and say so: Class Diagram, and Data and configuration. When your project does not
     need one, delete the whole section, heading included. Every other section stays. -->

<!-- One sentence under the title: what the app is, for whom.
     Example: A console app that keeps a store's inventory in a csv file and lets a clerk search it. -->

## Description of the Project
This application allows users to purchase, edit, and checkout items from a deli. Users can seamlessly put in an order without having to wait or interact in a line. Users are also aware of what sandwiches, drinks, and chips are available at the deli. Users can also add and check their order online through HTTP requests.
<!-- Three to five sentences. What the application does, who uses it, what problem it solves.
     Write it for someone who has never seen the workbook: a recruiter, a classmate, you in six months. -->

## Class Diagram

<!-- OPTIONAL. Only when the project asks for one (Capstone 2 onward). Export the diagram as a PNG into the
     images folder and keep the line below. If your project has no class diagram, delete this whole section,
     heading included. -->

![Class Diagram](images/class-diagram-final.png)

## Features

<!-- One bullet per thing the app can do, in the order of your menu. Mark bonuses.
     For an API (Capstone 3), one line per endpoint instead: method, path, what it does.
     Be honest: list what works. If something is half done, say so under Future Work instead.
     Example:
     - Shows every product in the store
     - Searches products by name (bonus) -->

- Users can order sandwiches, drinks, and chips.
- Users can customize their order in case they need to change anything.
- Bonus: Users can order predetermined items.
- `/orders` getOrderDetails() - return Order raw details
- `/orders/sandwich` addSandwich() - Adds a sandwich to the order object
- `/orders/drink` addDrink() - Adds a drink to the order object
- `/orders/chips` addChips() - Adds chips to the order object

## User Stories

<!-- The stories you worked from, one per bullet, in the format you learned in Workbook 3b:
     As a [type of user], I want [some goal] so that [some reason].
     Same text as the cards on your GitHub project board. -->

- As a User, I want to interact with a menu, so that I can see what options are available in The Deli
- As a User, I want to customize my order, so that I can purchase the items that I want
- As a User, I want to get a receipt of my order, so that I can check what I bought and for how much anytime
- As a User, I want to be able to customize my sandwich, so that I can add my favorites and create a sandwich I like
- As a User, I want to be able to customize my drink and chips, so that I can put extras into my order or not order a sandwich
- As a Developer, I want a mixed package architecture, so that the project is organized
- As A User, I want to be able to edit my order, so that I if I change my mind I don't have to restart the whole process
- As A User, I want the items to be differentiated by color, so that I can easily discern what I am buying
- As A User, I want to be able to order without the CLI, so that I don't have to run and compile the program to order

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/Application.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'Application.main()'.

### Data and configuration

<!-- OPTIONAL. Anything the program needs that is not code: data files and where they must sit, files the
     program creates, a database script to run first, a settings file to edit (connection, port).
     If there is nothing, delete this subsection, heading included.
     Example:
     - `inventory.csv` sits at the project root, next to `pom.xml`. The program reads it at start.
     - `logs.txt` is created by the program at the project root on the first run. -->

- `receipts` folder in project root

## Technologies Used

- Java 17
- IntelliJ IDEA
- JUnit
- Spring Boot
- Spring Boot MVC
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo

<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->

![Main menu](images/menu.png)

![One feature in action](images/feature.png)

![One feature in action](images/feature2.png)

## A piece of code I am proud of

<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->

```java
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
```
A generic method that lists all available option and takes in user input to return their chosen option. This reduces any repeated code and adheres to the DRY principle.

## Future Work

<!-- What you would add or fix next, one bullet each. Unfinished bonuses belong here. -->

- Cleaner DTOs and services - original program was not designed with Spring Boot in mind. 
- Less reliance on Jackson auto deserialization
- Save orders to a MySQL database
- Use Enums instead of static lists for options
- More JUnit tests

## Resources

<!-- What helped you: the workbook, the week's hub pages, a tutorial, a documentation page. Real links. -->

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- ASCII Art Generator: <https://patorjk.com/software/taag/#p=display&f=Graffiti&t=Hello&x=none&v=4&h=4&w=80&we=false>
- Class Diagram Generator: <https://app.diagrams.net/>

## Author

<!-- Your name and, if you like, your GitHub profile link. For a team workshop, one line per person with what each one built. -->

- **Tony Zhang**

## Thanks

<!-- Optional. The people who helped: the instructor, a classmate who debugged with you, a mentor. -->

- Thank you to Raymond for his guidance