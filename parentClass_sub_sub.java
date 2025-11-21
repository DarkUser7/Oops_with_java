class Vehicle {
    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void displayInfo() {
        System.out.println("Brand: " + brand + ", Speed: " + speed);
    }
}
class Car extends Vehicle {
    Car(String brand, int speed) {
        super(brand, speed);
    }
}

class Bike extends Vehicle {
    Bike(String brand, int speed) {
        super(brand, speed);
    }
}
public class parentClass_sub_sub {
    public static void main(String[] args) {
        Car car = new Car("AstonMartin_Valkriye",293);
        car.displayInfo();
        System.out.println("             ");
        Bike bike = new Bike("Ducati_Panigale",179);
        bike.displayInfo();
    }
}

