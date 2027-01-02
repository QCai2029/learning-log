import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.Map;
public class Dog {
    private String name;
    private int age;

    public Dog(String name, int age) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }

        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        this.age = age;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
        this.name = name;
    }

    public int yearsUntilSenior() {
        int seniorAge = 7;
        if (age >= seniorAge) {
            System.out.println(name + " is already a senior dog.");
            return 0;
        } else if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        else {
            return seniorAge - age;
        }
    }

    public void introduce() {
        System.out.println("Hi, I'm " + name + " and I am " + age + " years old.");
    }

    @Override
    public String toString() {
        return "Dog{name='" + name + "', age=" + age + "}";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        Dog dog = (Dog) other;
        return age == dog.age && name.equals(dog.name);
    }

    @Override
    public int hashCode() {
     return Objects.hash(name, age);
    }

    static void printAges(HashMap<String, Integer> ages) {
        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(entry.getKey() + " is " + entry.getValue() + " years old.");
        }
    
    }

    public static void main(String[] args) {
        Dog myDog = new Dog("Kiwi", 3);
        myDog.introduce();
        try {
            myDog.setAge(-1);
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
        myDog.introduce();
        myDog.setAge(4);
        myDog.introduce();

        Dog anotherDog = new Dog("Buddy", 5);
        anotherDog.introduce();
        
        Dog seniorDog = new Dog("Max", 8);
        System.out.println(seniorDog.yearsUntilSenior() + " years until senior.");
    
        ArrayList<Dog> dogList = new ArrayList<>();
        dogList.add(myDog);
        dogList.add(anotherDog);
        dogList.add(seniorDog);

        for (Dog dog : dogList) {
            if(dog==null) {
                System.out.println("empty dog entry.");
                continue;
            }
            dog.introduce();
            System.out.println(dog.getName() + " has " + dog.yearsUntilSenior() + " years until senior.");
        }

        System.out.println("All dogs: " + dogList);

        Dog oldest = null;
        int seniorCount = 0;    
        for (Dog dog : dogList) {
             if (dog == null)
                continue;
            if (dog.getAge() >= 7) {
                seniorCount++;
            }
            if (oldest == null || dog.getAge() > oldest.getAge()) {
                oldest = dog;
            }
        }
        System.out.println("Number of senior dogs: " + seniorCount);
        if (oldest != null) {
            System.out.println("Oldest dog: " + oldest.getName() + " (" + oldest.getAge() + ")");
        }

        Dog dog1 = new Dog("Charlie", 4);
        Dog dog2 = new Dog("Charlie", 4);   
        Dog dog3 = new Dog("Bella", 2);
        System.out.println("dog1 equals dog2: " + dog1.equals(dog2));
        System.out.println("dog1 equals dog3: " + dog1.equals(dog3));

        HashMap<String, Integer> ages = new HashMap<>();
        for (Dog dog : dogList) {
            if (dog == null) {
                continue;
            }
            ages.put(dog.getName(), dog.getAge());
        }
        System.out.println("Kiwi's age: " + ages.get("Kiwi"));
        System.out.println("Dinnerroll's age: " + ages.get("Dinnerroll")); // This will print null since Dinnerroll is not in the map

     for(Dog dog : dogList) {
            if (ages.containsKey(dog.getName())) {
                System.out.println(dog.getName() + " is " + dog.getAge() + " years old.");
            }else {
                System.out.println(dog.getName() + " is not in the age map.");
            }
            
        }

        HashSet<Dog> dogSet = new HashSet<>();
        dogSet.add(new Dog("Kiwi", 4));
        dogSet.add(new Dog("Buddy", 5));
        dogSet.add(new Dog("Kiwi", 4));  
        System.out.println(dogSet.size()); // Should print 3

        System.out.println(dogSet.contains(new Dog("Kiwi", 4))); // Should print true
        System.out.println(dogSet.contains(new Dog("Kiwi", 5)));

       /* for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(entry.getKey() + " is " + entry.getValue() + " years old.");
        }
        */
       printAges(ages);
     

    }
}
