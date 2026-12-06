/**
 * Class: CMSC203
 * Assignment: 6
 * Student: Arbaz Saghir
 * Description: Manages the circus collections, sorting, searching and ticketing.
 * Platform/compiler: Java 21
 */
import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;
    private List<Ticket> tickets;

    /** Creates empty collections for all circus records. */
    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
        tickets = new ArrayList<>();
    }

    public void addAnimal(Animal animal) { animals.add(animal); }
    public List<Animal> getAnimals() { return animals; }
    public void addPerson(Person person) { persons.add(person); }
    public List<Person> getPersons() { return persons; }
    public void addBuilding(Building building) { buildings.add(building); }
    public List<Building> getBuildings() { return buildings; }
    public void addTicket(Ticket ticket) { tickets.add(ticket); }
    public List<Ticket> getTickets() { return tickets; }

    public void displayAllAnimals() {
        for (Animal animal : animals) {
            System.out.println(animal);
        }
    }

    public void displayAllPersons() {
        for (Person person : persons) {
            System.out.println(person);
        }
    }

    public void displayAllBuildings() {
        for (Building building : buildings) {
            System.out.println(building);
        }
    }

    public void displayAllTickets() {
        for (Ticket ticket : tickets) {
            ticket.displayTicketDetails();
        }
    }

    /** Selection sort in increasing age order. */
    public void sortAnimalsByAge() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int smallest = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getAge() < animals.get(smallest).getAge()) {
                    smallest = j;
                }
            }
            Animal temp = animals.get(i);
            animals.set(i, animals.get(smallest));
            animals.set(smallest, temp);
        }
    }

    /** Selection sort in alphabetical name order. */
    public void sortAnimalsByName() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int smallest = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getName().compareToIgnoreCase(animals.get(smallest).getName()) < 0) {
                    smallest = j;
                }
            }
            Animal temp = animals.get(i);
            animals.set(i, animals.get(smallest));
            animals.set(smallest, temp);
        }
    }

    /** Finds the first animal with a matching name. */
    public Animal searchAnimalByName(String name) {
        for (Animal animal : animals) {
            if (animal.getName().equalsIgnoreCase(name)) {
                System.out.println(animal);
                return animal;
            }
        }
        System.out.println("Animal not found.");
        return null;
    }

    public Ticket generateTicket(String dayOfWeek, double basePrice, int age) {
        Ticket ticket = new Ticket(dayOfWeek, basePrice, age);
        addTicket(ticket);
        return ticket;
    }
}
