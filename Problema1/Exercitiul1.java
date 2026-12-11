/**
 * Aplicatia primeste din linia de comanda (args) cel putin trei argumente: 
 * doua numere intregi si unul real.
 */

 public class Exercitiul1 {
    public static void main(String[] args) {
        // Verificam daca avem cel putin 3 argumente
        if (args.length < 3) {
            System.out.println("Eroare: Introduceti cel putin trei numere (doua intregi si unul real).");
            System.out.println("Utilizare: java Exercitiul1 <int1> <int2> <double>");
            return;
        }

        try {
            // Parsam primele doua numere ca intregi folosind wrapper-ul Integer
            Integer num1 = Integer.parseInt(args[0]);
            Integer num2 = Integer.parseInt(args[1]);
            
            // Parsam al treilea numar ca double folosind wrapper-ul Double
            Double num3 = Double.parseDouble(args[2]);
            
            // Convertim wrapper-urile la primitive pentru calcule
            int primNum1 = num1.intValue();
            int primNum2 = num2.intValue();
            double primNum3 = num3.doubleValue();
            
            // Calculam suma
            double suma = primNum1 + primNum2 + primNum3;
            
            // Calculam media aritmetica
            double media;
            switch (args.length) {
                case 3:
                    media = suma / 3;
                    break;
                default:
                    // Daca sunt mai multe argumente, calculam media pentru toate
                    double sumaCompleta = suma;
                    int numarValide = 3;
                    for (int i = 3; i < args.length; i++) {
                        try {
                            sumaCompleta += Double.parseDouble(args[i]);
                            numarValide++;
                        } catch (NumberFormatException e) {
                            System.out.println("Avertisment: Argumentul " + (i+1) + " nu este un numar valid si a fost ignorat.");
                        }
                    }
                    media = sumaCompleta / numarValide;
            }
            
            // Calculam produsul
            double produs = (double) primNum1 * primNum2 * primNum3;
            
            // Afisam rezultatele
            System.out.println("Suma: " + suma + ", Media: " + media + ", Produsul: " + produs);
            
            // Demonstram utilizarea if-else pentru tratarea diviziunii cu zero
            // Doar al doilea numar este impartitor
            if (primNum2 != 0) {
                double rezultatImpartire = primNum1 / (double)primNum2;
                System.out.println("Rezultatul impartirii primului numar la al doilea: " + rezultatImpartire);
            } else {
                System.out.println("Impartirea nu poate fi realizata deoarece al doilea numar este 0.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Eroare: Argumentele trebuie sa fie numere valide.");
            System.out.println("Primele doua argumente trebuie sa fie numere intregi, iar al treilea trebuie sa fie un numar real.");
        } catch (Exception e) {
            System.out.println("Eroare neprevazuta: " + e.getMessage());
        }
    }
}