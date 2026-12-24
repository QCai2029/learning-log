public class Dog {
    private String name;
    private int age;
    public Dog(String name, int age) {
        this.name = name;
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age cannot be negative.");
        }
    }
    public void introduce() {
        System.out.println("Hi, I'm " + name + " and I am " + age + " years old.");
    }

    public static void main(String[] args) {
        Dog myDog = new Dog("Kiwi", 3);
        myDog.introduce();
        myDog.setAge(-1);
        myDog.introduce();
        myDog.setAge(4);
        myDog.introduce();

        Dog anotherDog = new Dog("Buddy", 5);
        anotherDog.introduce();
    }

}
