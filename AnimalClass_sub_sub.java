class Animal {
    String name;
    int age;
    Animal(String n, int a) {
        name = n;   // instance variable = parameter
        age = a;
    }

    void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age + " years");
    }
}
class Dog extends Animal {
    Dog(String n, int a) {
        super(n, a);
    }

    void bark() {
        System.out.println(name + " Bhau_Bhau");
    }
}
class Cat extends Animal {
    Cat(String n, int a) {
        super(n, a);
    }

    void meow() {
        System.out.println(name + " MeowMeow");
    }
}

public class AnimalClass_sub_sub {
    public static void main(String[] args) {
        Dog dog = new Dog("Rocky", 5);
        dog.displayInfo();
        dog.bark();

        System.out.println(" ");

        Cat cat = new Cat("Fiona", 3);
        cat.displayInfo();
        cat.meow();
    }
}
