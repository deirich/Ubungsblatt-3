package h1;

public class H1_main {

    public static void main(String[] args) {
        
        
        
        double guthaben = -100.0; 
        double monEingang = 200.0; 
        int rating = -2; 
        
       
        boolean warnhinweis;
        boolean negativ;
        
        
        int initialRating = rating; 
        
        
        double absGuthaben = Math.abs(guthaben);
        double absMonEingang = Math.abs(monEingang); 
        System.out.println("--- Kunden-Rating-Berechnung ---");
        System.out.println("Startwerte:");
        System.out.println("Guthaben: " + guthaben + "€");
        System.out.println("Monatlicher Eingang: " + monEingang + "€");
        System.out.println("Initial Rating: " + rating);
        System.out.println("--------------------------------\n");


      
            if (guthaben < 0) {
            negativ = true;
            if (absMonEingang >= absGuthaben) {
                rating = initialRating + 1;
            } else {
                rating = initialRating - 1;
            }
        } else if (guthaben == 0) {
            negativ = false;
            rating = initialRating + 2;
        } else {
            negativ = false;
            rating = initialRating + 3;
        }
                
        
        
        if (guthaben < 0 && absMonEingang < absGuthaben && rating < 0) {
            warnhinweis = true;
        } else {
            warnhinweis = false;
        }
        
        System.out.println("Ergebnisse:");
        System.out.println("Aktuelle Bewertung (rating): " + rating);
        System.out.println("Konto im Negativ-Bereich (negativ): " + negativ);
        System.out.println("Warnhinweis nötig (warnhinweis): " + warnhinweis);
        
    }
}