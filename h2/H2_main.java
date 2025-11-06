package h2;

public class H2_main {

    public static void main(String[] args) {

        
        int jahr = 2023; 
        
        boolean schalt;
        
        System.out.println("--- Schaltjahr-Prüfung ---");
        System.out.println("Zu prüfendes Jahr: " + jahr);
        System.out.println("--------------------------\n");

        
        
        
        if ( (jahr % 400 == 0) || (jahr % 4 == 0 && jahr % 100 != 0) ) {
            schalt = true;
        } else {
            schalt = false;
        }
        
        
        
        System.out.println("Ergebnis:");
        System.out.println("Ist Schaltjahr (schalt): " + schalt);
        
        if (schalt) {
            System.out.println("Das Jahr " + jahr + " ist ein Schaltjahr! Ein Extra-Tag für alle!");
        } else {
            System.out.println("Das Jahr " + jahr + " ist kein Schaltjahr.");
        }
    }
}