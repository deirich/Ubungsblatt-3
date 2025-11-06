package h3;

public class H3_main {

    public static void main(String[] args) {
        
        
         int max = 5;
         int fix = 2;
         int wartend = 2;

        
        boolean istVoll = true; 
        
        System.out.println("--- Event-Management: Start-Situation ---");
        System.out.println("Maximale Plätze (max): " + max);
        System.out.println("Vergebene Plätze (fix): " + fix);
        System.out.println("Auf Warteliste (wartend): " + wartend);
        System.out.println("Initialer 'istVoll'-Status (irrelevant): " + istVoll);
        System.out.println("-----------------------------------------\n");
        

       
        int freiePlaetze = max - fix;
        
       
        if (freiePlaetze > 0 && wartend > 0) {
            
           
            
            int neueZuweisungen;
            
            if (freiePlaetze >= wartend) {
               
                neueZuweisungen = wartend;
            } else {
                
                neueZuweisungen = freiePlaetze;
            }
            
            
            fix = fix + neueZuweisungen;
            wartend = wartend - neueZuweisungen;
        }
        
        
        
        if (fix == max) {
            istVoll = true;
        } else {
            istVoll = false;
        }
        
        System.out.println("--- Event-Management: End-Situation ---");
        System.out.println("Vergebene Plätze (fix): " + fix);
        System.out.println("Auf Warteliste (wartend): " + wartend);
        System.out.println("Veranstaltung ist voll (istVoll): " + istVoll);
    }
}