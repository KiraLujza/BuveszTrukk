
package main;

public class main {

    static String[] pakli = new String[22];
        
    public static void main(String[] args) {
        
        String[] szinek = {"P","T","Z","M" };
        String[] ertek = {"Ász", "Kiraly", " Fel", "X", "IX", "VIII", "VII", "VI", "V"};
        
        
    }
    
    public void Osszerak(String[] szinek, String[] ertek){
        
        int sz = 1;
        for (int i = 0; i < szinek.length-1; i++) {
            for (int j = 0; j < ertek.length-1; j++) {
                pakli[sz++] = szinek[i] + "_" + ertek[i];
            }
             
        }
        
        for (int i = 0; i < 3; i++) {
            pakli[sz++] = szinek[3] + "_" + ertek[i];
        }
        
        
    }
    
    public void Kirak(){
        for (int i = 0; i < pakli.length; i++) {
            System.out.println("%-7s".formatted(pakli[i]));
            if(i % 3 == 0){
                System.out.println("\n");
                        
            }
        }
        
    }
    
}
