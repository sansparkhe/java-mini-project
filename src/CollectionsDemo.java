import java.util.HashSet;
import java.util.HashMap;

public class CollectionsDemo {
    public static void main(String[] args) {
        // Demonstrating HashSet
        System.out.println("HashSet Demo:");
        HashSet<String> cities = new HashSet<>();
        
        // Adding elements to HashSet
        cities.add("New York");
        cities.add("Los Angeles");
        cities.add("Chicago");
        cities.add("Houston");
        cities.add("Phoenix");
        
        // Adding a duplicate element
        cities.add("New York"); // Will not be added

        // Iterating over HashSet
        for (String city : cities) {
            System.out.println(city);
        }

        System.out.println("\nHashMap Demo:");
        // Demonstrating HashMap
        HashMap<String, Integer> cityPopulation = new HashMap<>();
        
        // Adding key-value pairs to HashMap
        cityPopulation.put("New York", 8175133);
        cityPopulation.put("Los Angeles", 3792621);
        cityPopulation.put("Chicago", 2695598);
        cityPopulation.put("Houston", 2129784);
        cityPopulation.put("Phoenix", 1445632);

        // Adding a duplicate key with a different value
        cityPopulation.put("New York", 8253210); // Updates the value for "New York"

        // Iterating over HashMap
        for (String city : cityPopulation.keySet()) {
            System.out.println(city + " has a population of " + cityPopulation.get(city));
        }
    }
}
