import java.util.ArrayList;
import java.util.List;

public class Exercitiul7 {
    public static void main(String[] args) {
        // Cream obiecte de tip Caine si Pisica
        Caine caine1 = new Caine("Rex", 3);
        Caine caine2 = new Caine("Max", 5);
        Pisica pisica1 = new Pisica("Mitu", 2);
        Pisica pisica2 = new Pisica("Luna", 4);
        
        // Upcasting - stocam obiectele in variabile de tip Animal
        System.out.println("===== DEMONSTRARE UPCASTING =====");
        Animal animal1 = caine1; // Upcasting implicit: Caine -> Animal
        Animal animal2 = caine2; // Upcasting implicit: Caine -> Animal
        Animal animal3 = pisica1; // Upcasting implicit: Pisica -> Animal
        Animal animal4 = pisica2; // Upcasting implicit: Pisica -> Animal
        
        // Apelam metoda sunet() pentru fiecare animal
        System.out.println("Sunetele animalelor folosind referinte de tip Animal:");
        animal1.sunet(); // Va apela implementarea din Caine
        animal2.sunet(); // Va apela implementarea din Caine
        animal3.sunet(); // Va apela implementarea din Pisica
        animal4.sunet(); // Va apela implementarea din Pisica
        
        // Cream o colectie de animale
        System.out.println("\n===== DEMONSTRARE VERIFICARE TIP CU INSTANCEOF =====");
        List<Animal> animale = new ArrayList<>();
        animale.add(animal1);
        animale.add(animal2);
        animale.add(animal3);
        animale.add(animal4);
        
        // Parcurgem colectia si verificam tipul real al fiecarui obiect folosind instanceof
        for (int i = 0; i < animale.size(); i++) {
            Animal animal = animale.get(i);
            System.out.println("\nAnimalul #" + (i+1) + ":");
            
            // Afisam informatii generale despre animal
            System.out.println("Nume: " + animal.getNume());
            System.out.println("Varsta: " + animal.getVarsta() + " ani");
            
            // Verificam tipul si facem downcasting pentru a apela metode specifice
            if (animal instanceof Caine) {
                System.out.println("Tipul: Caine");
                
                // Downcasting: Animal -> Caine
                Caine caine = (Caine) animal;
                caine.latra(); // Apelam metoda specifica clasei Caine
                caine.aduBatul(); // Apelam alta metoda specifica clasei Caine
                
            } else if (animal instanceof Pisica) {
                System.out.println("Tipul: Pisica");
                
                // Downcasting: Animal -> Pisica
                Pisica pisica = (Pisica) animal;
                pisica.miauna(); // Apelam metoda specifica clasei Pisica
                pisica.toarce(); // Apelam alta metoda specifica clasei Pisica
                
            } else {
                System.out.println("Tipul: Animal necunoscut");
            }
        }
        
        // Demonstram ca putem face downcasting si direct
        System.out.println("\n===== DEMONSTRARE DOWNCASTING DIRECT =====");
        
        // Downcasting direct: Animal -> Caine
        Caine caineRecuperat = (Caine) animal1;
        System.out.println("Am recuperat cainele: " + caineRecuperat.getNume());
        caineRecuperat.latra();
        
        // Downcasting direct: Animal -> Pisica
        Pisica pisicaRecuperata = (Pisica) animal3;
        System.out.println("Am recuperat pisica: " + pisicaRecuperata.getNume());
        pisicaRecuperata.miauna();
        
        // Demonstrare downcasting incorect (va genera ClassCastException)
        // Acest cod este comentat pentru a evita intreruperea programului
        /*
        System.out.println("\n===== DEMONSTRARE DOWNCASTING INCORECT =====");
        try {
            Pisica pisicaInvalida = (Pisica) animal1; // Incearca sa converteasca un Caine la Pisica
            pisicaInvalida.miauna(); // Aceasta linie nu se va executa niciodata
        } catch (ClassCastException e) {
            System.out.println("Eroare de conversie: " + e.getMessage());
            System.out.println("Nu putem converti un Caine la Pisica!");
        }
        */
    }
}

/**
 * Clasa de baza Animal
 */
class Animal {
    private String nume;
    private int varsta;
    
    /**
     * Constructor pentru clasa Animal
     * 
     * @param nume Numele animalului
     * @param varsta Varsta animalului in ani
     */
    public Animal(String nume, int varsta) {
        this.nume = nume;
        this.varsta = varsta;
    }
    
    /**
     * Metoda care defineste sunetul animalului
     * Aceasta metoda va fi suprascrisa in clasele derivate
     */
    public void sunet() {
        System.out.println("Animalul scoate un sunet");
    }
    
    // Getteri si setteri
    public String getNume() {
        return nume;
    }
    
    public void setNume(String nume) {
        this.nume = nume;
    }
    
    public int getVarsta() {
        return varsta;
    }
    
    public void setVarsta(int varsta) {
        this.varsta = varsta;
    }
}

/**
 * Clasa intermediara Mamifer care extinde Animal
 */
class Mamifer extends Animal {
    /**
     * Constructor pentru clasa Mamifer
     * 
     * @param nume Numele mamiferului
     * @param varsta Varsta mamiferului in ani
     */
    public Mamifer(String nume, int varsta) {
        super(nume, varsta);
    }
    
    /**
     * Metoda specifica clasei Mamifer
     */
    public void hraneste() {
        System.out.println(getNume() + " se hraneste cu lapte cand este pui");
    }
    
    @Override
    public void sunet() {
        System.out.println("Mamiferul scoate un sunet");
    }
}

/**
 * Clasa concreta Caine care extinde Mamifer
 */
class Caine extends Mamifer {
    /**
     * Constructor pentru clasa Caine
     * 
     * @param nume Numele cainelui
     * @param varsta Varsta cainelui in ani
     */
    public Caine(String nume, int varsta) {
        super(nume, varsta);
    }
    
    /**
     * Implementam metoda sunet() specifica pentru caine
     */
    @Override
    public void sunet() {
        System.out.println(getNume() + " latra: Ham! Ham!");
    }
    
    /**
     * Metoda specifica clasei Caine
     */
    public void latra() {
        System.out.println(getNume() + " latra foarte tare: HAM! HAM! HAM!");
    }
    
    /**
     * Alta metoda specifica clasei Caine
     */
    public void aduBatul() {
        System.out.println(getNume() + " aduce batul si da din coada");
    }
}

/**
 * Clasa concreta Pisica care extinde Mamifer
 */
class Pisica extends Mamifer {
    /**
     * Constructor pentru clasa Pisica
     * 
     * @param nume Numele pisicii
     * @param varsta Varsta pisicii in ani
     */
    public Pisica(String nume, int varsta) {
        super(nume, varsta);
    }
    
    /**
     * Implementam metoda sunet() specifica pentru pisica
     */
    @Override
    public void sunet() {
        System.out.println(getNume() + " miauna: Miau! Miau!");
    }
    
    /**
     * Metoda specifica clasei Pisica
     */
    public void miauna() {
        System.out.println(getNume() + " miauna foarte tare: MIAU! MIAU! MIAU!");
    }
    
    /**
     * Alta metoda specifica clasei Pisica
     */
    public void toarce() {
        System.out.println(getNume() + " toarce multumita: Prrrrr...");
    }
}