import java.util.Scanner;

class SmartLight {
    int brightness;

    void setBrightness(int level) {
        brightness = level;
    }

    void displayStatus() {
        System.out.println("Brightness Level = " + brightness);
    }
}

public class SmartLightDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SmartLight light = new SmartLight();

        System.out.print("Enter Brightness Level (0-100): ");
        int level = sc.nextInt();

        light.setBrightness(level);
        light.displayStatus();

        sc.close();
    }
}