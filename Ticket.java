/**
 * Class: CMSC203
 * Assignment: 6
 * Student: Arbaz Saghir
 * Description: Calculates and displays circus ticket prices.
 * Platform/compiler: Java 21
 */
public class Ticket {
    private double basePrice;
    private String dayOfWeek;
    private int age;
    private double seatMultiplier = 1.0;
    private double seatDiscount = 0.0;
    private double customerDiscount;

    /** Constructs an age-based ticket. */
    public Ticket(String dayOfWeek, double basePrice, int age) {
        this.dayOfWeek = dayOfWeek.toLowerCase();
        this.basePrice = basePrice;
        this.age = age;
        customerDiscount = age < 18 ? 0.10 : age >= 65 ? 0.05 : 0.0;
    }

    /** Constructs a ticket using the customer and seat choices from the menu. */
    public Ticket(DayOfWeek day, double basePrice, int customerType, int seatLocation) {
        this(day.name(), basePrice, customerType == 1 ? 10 : customerType == 2 ? 18 : customerType == 4 ? 65 : 30);
        customerDiscount = customerType == 1 || customerType == 2 ? 0.10 : customerType == 4 ? 0.05 : 0.0;
        seatMultiplier = seatLocation == 2 ? 2.0 : 1.0;
        seatDiscount = seatLocation == 3 ? 0.05 : 0.0;
    }

    /** Applies the combined percentage discounts to the seat-adjusted price. */
    public double calculatePrice() {
        double dayDiscount = DayOfWeek.valueOf(dayOfWeek.toUpperCase()).getDiscount();
        return basePrice * seatMultiplier * (1 - dayDiscount - customerDiscount - seatDiscount);
    }

    public void displayTicketDetails() {
        System.out.printf("Ticket Details: [Age: %d, Day: %s, Price: $%.2f]%n",
                age, dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), calculatePrice());
    }

    @Override
    public String toString() {
        return String.format("Ticket [Day: %s, Age: %d, Price: $%.2f]",
                dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), age, calculatePrice());
    }
}
