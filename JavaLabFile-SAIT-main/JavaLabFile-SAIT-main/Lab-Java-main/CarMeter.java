import java.util.Scanner;

class Car {
    int speed;
    int fuelLevel;

    void setDetails(int s, int f) {
        speed = s;
        fuelLevel = f;
    }

    void displayStatus() {
        System.out.println("Speed = " + speed + " km/h");
        System.out.println("Fuel Level = " + fuelLevel + " litres");
    }
}

public class CarDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Car car = new Car();

        System.out.print("Enter Speed: ");
        int speed = sc.nextInt();

        System.out.print("Enter Fuel Level: ");
        int fuel = sc.nextInt();

        car.setDetails(speed, fuel);
        car.displayStatus();

        sc.close();
    }
}