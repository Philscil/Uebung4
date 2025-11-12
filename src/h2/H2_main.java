package h2;

public class H2_main {
    public static void main (String[] args) {
        boolean x = true;
        boolean y = true;
        boolean a = true;
        boolean b = true;
        boolean c = true;

        int input = 10;

        if (input == 10 || input == 11) {
            x = true;
        } else {
            x = false;
        }

        if (input == 1 || input == 11) {
            y = true;
        } else {
            y = false;
        }

        if (x && y) {
            a = true;
        } else {
            a = false;
        }

        if (x || y) {
            b = true;
        } else {
            b = false;
        }

        if ((x && !y) || (!x || !y)) {
            c = true;
        } else {
            c = false;
        }

        System.out.println("Input: " + input);
        System.out.println("X: " + x);
        System.out.println("Y: " + y);
        System.out.println("A: " + a);
        System.out.println("B: " + b);
        System.out.println("C: " + c);
    }
}
