import java.util.ArrayList;
import java.util.List;

public class Exercitiul3 {
    public static void main(String[] args) {
        // Cream o lista de vehicule (demonstrand upcasting)
        List<Vehicul> vehicule = new ArrayList<>();
        
        // Adaugam obiecte de tip Masina si Motocicleta in lista de Vehicul
        vehicule.add(new Masina("Dacia", "Logan", 2020, "Manuala", 5));
        vehicule.add(new Masina("Volkswagen", "Golf", 2022, "Automata", 5));
        vehicule.add(new Motocicleta("Honda", "CBR", 2021, 600, "Sport"));
        vehicule.add(new Motocicleta("Harley-Davidson", "Sportster", 2019, 1200, "Cruiser"));
        vehicule.add(new Camion("Volvo", "FH16", 2018, 25000, 3));
        
        // Demonstram polimorfismul prin apelarea metodei descriere() pentru fiecare vehicul
        System.out.println("===== DESCRIERE VEHICULE =====");
        for (Vehicul vehicul : vehicule) {
            // Metoda descriere() este apelata polimorfic, in functie de tipul real al obiectului
            System.out.println(vehicul.descriere());
            System.out.println("---------------------------");
        }
        
        // Demonstram verificarea tipului si downcasting
        System.out.println("\n===== DETALII SPECIFICE =====");
        for (Vehicul vehicul : vehicule) {
            if (vehicul instanceof Masina) {
                // Downcasting pentru a accesa metode specifice clasei Masina
                Masina masina = (Masina) vehicul;
                System.out.println("Masina " + masina.getMarca() + " " + masina.getModel() + 
                                  " are transmisie " + masina.getTipTransmisie() + 
                                  " si " + masina.getNumarLocuri() + " locuri.");
            } else if (vehicul instanceof Motocicleta) {
                // Downcasting pentru a accesa metode specifice clasei Motocicleta
                Motocicleta moto = (Motocicleta) vehicul;
                System.out.println("Motocicleta " + moto.getMarca() + " " + moto.getModel() + 
                                  " are capacitate de " + moto.getCapacitateCilindrica() + 
                                  " cc si este de tip " + moto.getTip() + ".");
            } else if (vehicul instanceof Camion) {
                // Downcasting pentru a accesa metode specifice clasei Camion
                Camion camion = (Camion) vehicul;
                System.out.println("Camionul " + camion.getMarca() + " " + camion.getModel() + 
                                  " are capacitate de incarcare de " + camion.getCapacitateIncarcare() + 
                                  " kg si " + camion.getNumarAxe() + " axe.");
            }
            System.out.println("---------------------------");
        }
    }
}

/**
 * Clasa abstracta Vehicul care defineste atributele si metodele comune
 * pentru toate tipurile de vehicule.
 */
abstract class Vehicul {
    private String marca;
    private String model;
    private int anFabricatie;
    
    /**
     * Constructor pentru clasa Vehicul
     * 
     * @param marca Marca vehiculului
     * @param model Modelul vehiculului
     * @param anFabricatie Anul de fabricatie al vehiculului
     */
    public Vehicul(String marca, String model, int anFabricatie) {
        this.marca = marca;
        this.model = model;
        this.anFabricatie = anFabricatie;
    }
    
    // Metoda abstracta ce trebuie implementata de toate clasele derivate
    public abstract String descriere();
    
    // Getteri pentru atributele clasei
    public String getMarca() {
        return marca;
    }
    
    public String getModel() {
        return model;
    }
    
    public int getAnFabricatie() {
        return anFabricatie;
    }
}

/**
 * Clasa Masina care extinde clasa Vehicul si adauga atribute specifice masinilor.
 */
class Masina extends Vehicul {
    private String tipTransmisie;
    private int numarLocuri;
    
    /**
     * Constructor pentru clasa Masina
     * 
     * @param marca Marca masinii
     * @param model Modelul masinii
     * @param anFabricatie Anul de fabricatie al masinii
     * @param tipTransmisie Tipul de transmisie (manuala, automata, etc.)
     * @param numarLocuri Numarul de locuri
     */
    public Masina(String marca, String model, int anFabricatie, String tipTransmisie, int numarLocuri) {
        super(marca, model, anFabricatie);
        this.tipTransmisie = tipTransmisie;
        this.numarLocuri = numarLocuri;
    }
    
    @Override
    public String descriere() {
        return "Masina: " + getMarca() + " " + getModel() + 
               "\nAn fabricatie: " + getAnFabricatie() + 
               "\nTransmisie: " + tipTransmisie + 
               "\nLocuri: " + numarLocuri;
    }
    
    // Getteri pentru atributele specifice clasei Masina
    public String getTipTransmisie() {
        return tipTransmisie;
    }
    
    public int getNumarLocuri() {
        return numarLocuri;
    }
}

/**
 * Clasa Motocicleta care extinde clasa Vehicul si adauga atribute specifice motocicletelor.
 */
class Motocicleta extends Vehicul {
    private int capacitateCilindrica;
    private String tip;
    
    /**
     * Constructor pentru clasa Motocicleta
     * 
     * @param marca Marca motocicletei
     * @param model Modelul motocicletei
     * @param anFabricatie Anul de fabricatie al motocicletei
     * @param capacitateCilindrica Capacitatea cilindrica in cc
     * @param tip Tipul motocicletei (sport, cruiser, etc.)
     */
    public Motocicleta(String marca, String model, int anFabricatie, int capacitateCilindrica, String tip) {
        super(marca, model, anFabricatie);
        this.capacitateCilindrica = capacitateCilindrica;
        this.tip = tip;
    }
    
    @Override
    public String descriere() {
        return "Motocicleta: " + getMarca() + " " + getModel() + 
               "\nAn fabricatie: " + getAnFabricatie() + 
               "\nCapacitate cilindrica: " + capacitateCilindrica + " cc" + 
               "\nTip: " + tip;
    }
    
    // Getteri pentru atributele specifice clasei Motocicleta
    public int getCapacitateCilindrica() {
        return capacitateCilindrica;
    }
    
    public String getTip() {
        return tip;
    }
}

/**
 * Clasa Camion care extinde clasa Vehicul si adauga atribute specifice camioanelor.
 */
class Camion extends Vehicul {
    private int capacitateIncarcare;
    private int numarAxe;
    
    /**
     * Constructor pentru clasa Camion
     * 
     * @param marca Marca camionului
     * @param model Modelul camionului
     * @param anFabricatie Anul de fabricatie al camionului
     * @param capacitateIncarcare Capacitatea de incarcare in kg
     * @param numarAxe Numarul de axe
     */
    public Camion(String marca, String model, int anFabricatie, int capacitateIncarcare, int numarAxe) {
        super(marca, model, anFabricatie);
        this.capacitateIncarcare = capacitateIncarcare;
        this.numarAxe = numarAxe;
    }
    
    @Override
    public String descriere() {
        return "Camion: " + getMarca() + " " + getModel() + 
               "\nAn fabricatie: " + getAnFabricatie() + 
               "\nCapacitate incarcare: " + capacitateIncarcare + " kg" + 
               "\nNumar axe: " + numarAxe;
    }
    
    // Getteri pentru atributele specifice clasei Camion
    public int getCapacitateIncarcare() {
        return capacitateIncarcare;
    }
    
    public int getNumarAxe() {
        return numarAxe;
    }
}