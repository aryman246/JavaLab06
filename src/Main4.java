import java.util.Scanner;

// User defined exception for Hours
class HrsException extends Exception {
    public HrsException(String message) {
        super(message);
    }
}

// User defined exception for Minutes
class MinException extends Exception {
    public MinException(String message) {
        super(message);
    }
}

// User defined exception for Seconds
class SecException extends Exception {
    public SecException(String message) {
        super(message);
    }
}

class Time {
    int hours, minutes, seconds;

    public void getTime(int h, int m, int s)
            throws HrsException, MinException, SecException {

        if (h < 0 || h > 24) {
            throw new HrsException("hour is not in valid range (0-24)");
        }

        if (m < 0 || m > 60) {
            throw new MinException("minute is not in valid range (0-60)");
        }

        if (s < 0 || s > 60) {
            throw new SecException("second is not in valid range (0-60)");
        }

        hours = h;
        minutes = m;
        seconds = s;

        System.out.println("Correct Time -> " + hours + ":" + minutes + ":" + seconds);
    }
}

public class Main4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Time t = new Time();

        try {
            System.out.print("Enter hours: ");
            int h = sc.nextInt();

            System.out.print("Enter minutes: ");
            int m = sc.nextInt();

            System.out.print("Enter seconds: ");
            int s = sc.nextInt();

            t.getTime(h, m, s);

        } catch (HrsException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        } catch (MinException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        } catch (SecException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        }

        sc.close();
    }
}
