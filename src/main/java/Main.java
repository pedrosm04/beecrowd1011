

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r, volume, pi = 3.14159;
        r = Double.parseDouble(sc.nextLine());
        volume = (4.0 / 3) * pi * (r * r * r);
        System.out.println("VOLUME = " + volume);
    }
}
