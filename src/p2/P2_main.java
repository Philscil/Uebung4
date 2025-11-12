package p2;

public class P2_main {
    public static void main(String[] args) {
        int a = 3;
        int b = 5;
        int c = 6;

        int intresult;
        double x = 1.5;
        double y = 2.3;

        double doubleresult;

        intresult = c - a *3;
        // Wert: -3. Typ int.
        // Ja, denn es werden nur Typen int benutzt.

        intresult = c / b;
        // Wert: 5/6. Typ double
        // Nein, man kann keine double in integer Variablen speichern.

        intresult = a + b / c;
        // Wert: 4/3. Typ double
        // Nein, man kann keine double in integer Variablen speichern.

        doubleresult = c / b;
        // Wert: 5/6. Typ double
        // Ja, denn es kommt ein Typ double raus, welcher in einer Variable dieses Typs gespeichert wird
        
        doubleresult = c + a /b;
        // Wert: 6 3/5. Typ double
        // Ja, es kommt ein Double raus, welcher in einer Variable dieses Typs gespeichert werden darf.

        doubleresult = x + y * b;
        // Wert 12. Typ int
        // Nein, man kann keine int in double speichern.
    }
}
