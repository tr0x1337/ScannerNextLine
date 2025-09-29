package nextline;

import java.util.Scanner;

/*
Ovaj kod je namenjen iskljucivo da se nauci razlika izmedju
koriscenja nextLine() metode skenera u slucaju uzimanja vrednosti
tipova podataka
*/

public class NextLine {

    public static void main(String[] args) {
        
       Scanner s = new Scanner(System.in);
       
       // Primer kako stvari rade bez nextLine
        System.out.println("PRIMER BEZ nextLine");
        System.out.print("Unesi broj: ");
        int broj = s.nextInt(); // uzece samo broj
        System.out.print("Unesi ime: ");
        String ime = s.nextLine(); // ovo ce odmah pokupiti Enter (novi red)
        System.out.print("Ime: '" + ime + "'"); // prazan String
        
        // Primer sa nextLine()
        System.out.println("PRIMER SA nextLine");
        System.out.print("Unesi broj: ");
        broj = s.nextInt();
        s.nextLine(); // Cistimo buffer, pokupi Enter (novi red)
        System.out.print("Unesi ime: ");
        ime = s.nextLine();
        System.out.println("Ime '" + ime + "'");
    }
    
}
