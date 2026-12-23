public class Dog {
    String name;
    int age;
    public Dog(String name, int age) {
        if(age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        this.name = name;
        this.age = age;
    }
    public void introduce() {
        System.out.println("Hi, I'm " + name + " and I am " + age + " years old.");
    }

    public static void main(String[] args) {
        Dog myDog = new Dog("Kiwi", 3);
        myDog.introduce();

        Dog anotherDog = new Dog("Buddy", 5);
        anotherDog.introduce();
    }

}
