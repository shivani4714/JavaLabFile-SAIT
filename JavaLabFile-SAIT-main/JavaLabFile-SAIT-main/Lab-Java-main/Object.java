class Fan {
    int speed;
    boolean isOn;

    void displayStatus() {
        System.out.println("Speed: " + speed);
        System.out.println("Fan is On: " + isOn);
    }
}

public class FanDemo {
    public static void main(String[] args) {

        Fan fan1 = new Fan();
        fan1.speed = 3;
        fan1.isOn = true;

        Fan fan2 = new Fan();
        fan2.speed = 0;
        fan2.isOn = false;

        System.out.println("Fan 1 Status:");
        fan1.displayStatus();

        System.out.println();

        System.out.println("Fan 2 Status:");
        fan2.displayStatus();
    }
}