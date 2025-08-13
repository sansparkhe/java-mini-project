// Class demonstrating encapsulation
class Person {
    // Private variables - encapsulated data
    private String name;
    private int age;

    // Constructor to initialize the person object
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Public getter method for name
    public String getName() {
        
        return name;
    }

    // Public setter method for name
    public void setName(String name) {
        this.name = name;
    }

    // Public getter method for age
    public int getAge() {
        return age;
    }

    // Public setter method for age
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Please enter a valid age.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Create a Person object
        Person person = new Person("John Doe", 25);

        // Accessing private data via public methods
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());

        // Modifying the encapsulated data
        person.setName("Jane Smith");
        person.setAge(30);

        // Displaying modified data
        System.out.println("Updated Name: " + person.getName());
        System.out.println("Updated Age: " + person.getAge());

        // Attempt to set an invalid age
        person.setAge(-5); // This will print an error message
    }
}
