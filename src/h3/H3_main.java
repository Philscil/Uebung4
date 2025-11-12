package h3;

public class H3_main {
    public static void main (String[] args) {
        float celsiusFloat = 14.2f;
        float fahrenheitFloat = 14.2f;
        double celsiusDouble = 14.2;
        double fahrenheitDouble = 10.5;

        fahrenheitFloat = (celsiusFloat * 9 / 5) + 32;
        System.out.println(fahrenheitFloat);

        fahrenheitDouble = (celsiusDouble * 9 / 5) + 32;
        System.out.println(fahrenheitDouble);
    }
}
