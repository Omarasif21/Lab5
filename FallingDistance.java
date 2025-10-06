/**
 * Falling Distance table 
 *
 * Tels the user for how many seconds to compute and prints a table of
 * time (in seconds) and distance (in meters) using the formula
 *     d = 0.5 * g * t^2
 *  and uses a value-returning method getDistance().
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-10-5
 */
import java.util.Scanner;

public class FallingDistance {

    public static final double ACCELERATION = 9.8;

    public static void main(String[] args) {
        int secs;

        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter how many seconds to compute: ");
        secs = sc.nextInt();

        System.out.println();
        System.out.println("Time(secs)  Distance(m)");
        System.out.println("=========  ===========");

        for (int t = 1; t <= secs; t++) {
            double d = getDistance(t);
            System.out.printf("%9d  %11.1f%n", t, d);
        }

        sc.close();
    }

    /**
     * calculates a falling distance at a given second
     * uses: distance = 0.5 * ACCELERATION * seconds^2
     *
     * @param seconds a whole number of seconds since the drop (t >= 1)
     * @return distance in meters after the given number of seconds
     */
    public static double getDistance(int seconds) {
        return 0.5 * ACCELERATION * Math.pow(seconds, 2);
    }
}
