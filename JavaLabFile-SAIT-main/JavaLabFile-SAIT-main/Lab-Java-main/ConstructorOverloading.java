import java.util.Scanner;

public class BoxVolume {

    static int volume(int side) {
        return side * side * side;
    }

    static int volume(int length, int breadth, int height) {
        return length * breadth * height;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side of cube: ");
        int side = sc.nextInt();
        System.out.println("Volume of Cube = " + volume(side));

        System.out.print("Enter length, breadth and height of cuboid: ");
        int l = sc.nextInt();
        int b = sc.nextInt();
        int h = sc.nextInt();
        System.out.println("Volume of Cuboid = " + volume(l, b, h));

        sc.close();
    }
}