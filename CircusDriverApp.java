/**
 * Class: CMSC203
 * Assignment: 6
 * Student: Arbaz Saghir
 * Description: Runs the circus management menu.
 * Platform/compiler: Java 21
 */
import java.util.Scanner;

public class CircusDriverApp {
    public static void main(String[] args) {
        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                // Display menu
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");
              
                // Use validateInput method
                int choice = 0;
                boolean validInput = false;

                // Retry until valid input is received
                while (!validInput && scanner.hasNextLine()) {
                    try {
                        choice = validateInput(scanner);
                        validInput = true;
                    } catch (CustomInputMismatchException e) {
                        System.out.println(e.getMessage());
                        System.out.print("Choose an option: "); 
                    }
                }
   

                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;
                    case 2:
                        handleAddPerson(circus, scanner);
                        break;
                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;
                    case 4:
                        handleGenerateTicket(circus, scanner);
                        break;
                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("----------------------");
                        circus.displayAllAnimals();
                        break;
                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("----------------------");
                        circus.displayAllPersons();
                        break;
                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("------------------------");
                        circus.displayAllBuildings();
                        break;
                    case 8:
                        System.out.println("Sorting animals by age...");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;
                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;                       
                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        // Input is already read a line at a time.
                        String searchName = scanner.nextLine();
                        circus.searchAnimalByName(searchName);
                        break;
                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        System.out.println("Programmer: Arbaz Saghir");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
       
                } catch (Exception e) {
		            System.out.println("An unexpected error occurred: " + e.getMessage());
		            
                } 
            
        }

        scanner.close();
    }

    
    private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new CustomInputMismatchException("Please enter a whole number.");
        }
    }

    /** Reads an integer within the given range. */
    private static int readChoice(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = validateInput(scanner);
                if (value >= min && value <= max) return value;
                System.out.println("Invalid choice. Please try again.");
            } catch (CustomInputMismatchException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /** Reads a nonnegative decimal number. */
    private static double readPrice(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(value) && value >= 0) return value;
            } catch (NumberFormatException e) {
                // Retry invalid values.
            }
            System.out.println("Enter a valid nonnegative number.");
        }
    }

    private static String readText(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /** Creates the selected animal and adds it to the circus. */
    private static void handleAddAnimal(Circus circus, Scanner scanner) {
        System.out.println("1. Dog\n2. Horse\n3. Bird\n4. Lion");
        int type = readChoice(scanner, "Choose animal type: ", 1, 4);
        String name = readText(scanner, "Enter name: ");
        int age = readChoice(scanner, "Enter age: ", 0, Integer.MAX_VALUE);
        String species = readText(scanner, "Enter species: ");
        String color = readText(scanner, "Enter color: ");
        Animal animal;
        switch (type) {
            case 1: animal = new Dog(name, age, species, color); break;
            case 2: animal = new Horse(name, age, species, color); break;
            case 3: animal = new Bird(name, age, species, color); break;
            default: animal = new Lion(name, age, species, color);
        }
        circus.addAnimal(animal);
        animal.move();
        animal.makeSound();
        System.out.println("Animal added successfully.");
    }

    /** Creates a clerk or acrobatic performer. */
    private static void handleAddPerson(Circus circus, Scanner scanner) {
        System.out.println("1. Clerk\n2. Acrobatic");
        int type = readChoice(scanner, "Choose person type: ", 1, 2);
        String name = readText(scanner, "Enter name: ");
        int age = readChoice(scanner, "Enter age: ", 0, Integer.MAX_VALUE);
        int years = readChoice(scanner, "Enter years worked: ", 0, age);
        String job = readText(scanner, "Enter job: ");
        Person person = type == 1 ? new Clerk(name, age, years, job)
                : new Acrobatic(name, age, years, job);
        circus.addPerson(person);
        System.out.println("Person added successfully.");
    }

    /** Creates the selected building. */
    private static void handleAddBuilding(Circus circus, Scanner scanner) {
        System.out.println("1. Arena\n2. Ticketing Office");
        int type = readChoice(scanner, "Choose building type: ", 1, 2);
        String color = readText(scanner, "Enter color: ");
        double length = readPrice(scanner, "Enter length: ");
        double width = readPrice(scanner, "Enter width: ");
        Building building = type == 1 ? new Arena(color, length, width)
                : new TicketingOffice(color, length, width);
        circus.addBuilding(building);
        System.out.println("Building added successfully.");
    }

    private static void handleGenerateTicket(Circus circus, Scanner scanner) {
        double totalAmount = 0;
        double basePrice;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;

        basePrice = readPrice(scanner, "Enter ticket base price: ");

        ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {
            // Select day of the week
            System.out.println("\nSelect day of the week:");
            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];
                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }
            System.out.print("\nEnter your choice: ");
            int dayChoice = readChoice(scanner, "", 1, 7);

            if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
                System.out.println("Invalid choice. Please select a valid day.");
                continue;
            }

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            // Select customer type
            System.out.println("\nEnter customer type:");
            System.out.println("1. Child (10% discount)");
            System.out.println("2. Student (10% discount)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5% discount)");
            System.out.print("\nEnter your choice: ");
            int customerType = readChoice(scanner, "", 1, 4);

            double customerDiscount = 0.0;
            String customerTypeName = "";
            switch (customerType) {
                case 1:
                    customerDiscount = 0.10;
                    customerTypeName = "child";
                    break;
                case 2:
                    customerDiscount = 0.10;
                    customerTypeName = "student";
                    break;
                case 3:
                    customerTypeName = "adult";
                    break;
                case 4:
                    customerDiscount = 0.05;
                    customerTypeName = "senior";
                    break;
                default:
                    System.out.println("Invalid customer type. Please try again.");
                    continue;
            }

            // Select seat location
            System.out.println("\nSeat Location in the Arena:");
            System.out.println("1. Lower level");
            System.out.println("2. T-level (double ticket price)");
            System.out.println("3. Upper level (5% discount)");
            System.out.print("\nEnter your choice: ");
            int seatLocation = readChoice(scanner, "", 1, 3);

            double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
            double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;

            System.out.print("Enter number of tickets: ");
            int numberOfTickets = readChoice(scanner, "", 1, Integer.MAX_VALUE);

            // Calculate total and store each purchased ticket.
            Ticket ticket = new Ticket(selectedDay, basePrice, customerType, seatLocation);
            double batchTotal = ticket.calculatePrice() * numberOfTickets;
            for (int i = 0; i < numberOfTickets; i++) {
                circus.addTicket(new Ticket(selectedDay, basePrice, customerType, seatLocation));
            }
            totalAmount += batchTotal;
            ticketDetails.append(String.format("%d %s $%.2f (Day: %s",
                    numberOfTickets, customerTypeName, batchTotal, selectedDay));
            if (dayDiscount > 0) ticketDetails.append(String.format(", Day Discount: %.0f%%", dayDiscount * 100));
            if (customerDiscount > 0) ticketDetails.append(String.format(", Customer Type Discount: %.0f%%", customerDiscount * 100));
            if (seatMultiplier == 2) ticketDetails.append(", T-level: double price");
            if (seatDiscount > 0) ticketDetails.append(", Upper level discount: 5%");
            ticketDetails.append(")\n");

            // Ask user to add more tickets
            System.out.print("\nDo you want to add more tickets? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            while (!response.equals("y") && !response.equals("n")) {
                response = readText(scanner, "Enter y or n: ").toLowerCase();
            }
            addMoreTickets = response.equals("y");
        }

        // Display ticket calculation details
        System.out.println("\nTicket Calculation Details:");
        System.out.println("---------------------------");
        System.out.println(ticketDetails);

        // Display final total amount
        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("Enjoy the show!");
    }


   
}
