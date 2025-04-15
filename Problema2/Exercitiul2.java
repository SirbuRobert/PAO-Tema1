import java.util.Arrays;
import java.util.Scanner;

/**
 * Clasa citeste de la utilizator o lista de cel putin 5 numere intregi separate prin spatiu,
 * stocheaza aceste numere intr-un array de tip int[], si demonstreaza utilizarea metodelor din
 * clasa Arrays pentru sortare si cautare.
 */
public class Exercitiul2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Solicitam utilizatorului sa introduca numerele
        System.out.println("Introduceti cel putin 5 numere intregi separate prin spatiu:");
        String input = scanner.nextLine();
        
        // Divizam string-ul in tokens separate prin spatiu
        String[] tokens = input.trim().split("\\s+");
        
        // Verificam daca avem cel putin 5 numere
        if (tokens.length < 5) {
            System.out.println("Eroare: Introduceti cel putin 5 numere intregi!");
            scanner.close();
            return;
        }
        
        // Cream un array de int pentru a stoca numerele
        int[] numere = new int[tokens.length];
        
        try {
            // Demonstram conversia intre tipuri folosind wrapper-uri
            for (int i = 0; i < tokens.length; i++) {
                // Convertim String la Integer (wrapper) apoi la int (primitiv)
                Integer wrapperNumar = Integer.valueOf(tokens[i]);
                numere[i] = wrapperNumar.intValue();
            }
            
            // Afisam array-ul initial
            System.out.println("Array-ul initial:");
            afisareArray(numere);
            
            // Salvam primul numar pentru a-l cauta mai tarziu
            int primulNumar = numere[0];
            
            // Sortam array-ul folosind Arrays.sort()
            Arrays.sort(numere);
            
            // Afisam array-ul sortat pentru a demonstra modificarea prin referinta
            System.out.println("\nArray-ul sortat:");
            afisareArray(numere);
            
            // Cautam primul numar introdus in array-ul sortat folosind Arrays.binarySearch()
            int pozitie = Arrays.binarySearch(numere, primulNumar);
            
            if (pozitie >= 0) {
                System.out.println("\nPrimul numar introdus (" + primulNumar + ") a fost gasit la pozitia " + pozitie + " in array-ul sortat.");
            } else {
                // Acest caz ar trebui sa nu se intample niciodata, deoarece cautam un element care exista in array
                System.out.println("\nPrimul numar introdus (" + primulNumar + ") nu a fost gasit in array-ul sortat.");
            }
            
            // Demonstram trecerea intre tipuri cu conversii explicite
            System.out.println("\nDemonstrarea conversiilor intre tipuri:");
            for (int i = 0; i < 3 && i < numere.length; i++) {
                int numarInt = numere[i];
                
                // int -> Integer (autoboxing)
                Integer numarInteger = numarInt;
                System.out.println("int -> Integer: " + numarInt + " -> " + numarInteger);
                
                // int -> double (widening primitive conversion)
                double numarDouble = numarInt;
                System.out.println("int -> double: " + numarInt + " -> " + numarDouble);
                
                // int -> Integer -> String
                String numarString = numarInteger.toString();
                System.out.println("int -> Integer -> String: " + numarInt + " -> " + numarString);
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Eroare: Toate valorile introduse trebuie sa fie numere intregi valide!");
        }
        
        scanner.close();
    }
    
    /**
     * Metoda pentru afisarea array-ului de numere intr-un format citibil
     * @param array Array-ul de numere care va fi afisat
     */
    private static void afisareArray(int[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }
}