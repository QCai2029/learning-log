public class dog {
    String name;
    int age;
    public dog(String name, int age) {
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
        dog myDog = new dog("Kiwi", 3);
        myDog.introduce();

        dog anotherDog = new dog("Buddy", 5);
        anotherDog.introduce();
    }

}
