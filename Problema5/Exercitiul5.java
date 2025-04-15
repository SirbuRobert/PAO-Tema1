import java.util.ArrayList;
import java.util.List;

public class Exercitiul5 {
    public static void main(String[] args) {
        // Cream o lista de autori pentru cartea originala
        List<String> autori = new ArrayList<>();
        autori.add("Mihai Eminescu");
        autori.add("Ion Creanga");
        
        // Cream o instanta a clasei Carte
        Carte carteOriginala = new Carte("Poezii alese", autori, 2020);
        
        System.out.println("===== CARTE ORIGINALA =====");
        // Demonstram supraincarcarea metodei afiseazaDetalii()
        System.out.println("Detalii complete:");
        carteOriginala.afiseazaDetalii();
        
        System.out.println("\nDetalii partiale:");
        carteOriginala.afiseazaDetalii(false);
        
        // Demonstram suprascrierea metodei toString()
        System.out.println("\nMetoda toString():");
        System.out.println(carteOriginala);
        
        // Demonstram constructorul de copiere (shallow copy)
        System.out.println("\n===== COPIE CU CONSTRUCTOR DE COPIERE (SHALLOW) =====");
        Carte carteCopieConstructor = new Carte(carteOriginala);
        System.out.println("Cartea copiata (constructor):");
        carteCopieConstructor.afiseazaDetalii();
        
        // Demonstram shallow copy cu metoda clone
        System.out.println("\n===== SHALLOW COPY CU METODA CLONE =====");
        Carte carteShallowCopy = carteOriginala.shallowCopy();
        System.out.println("Cartea copiata (shallow):");
        carteShallowCopy.afiseazaDetalii();
        
        // Demonstram deep copy cu metoda cloneDeep
        System.out.println("\n===== DEEP COPY CU METODA CLONE =====");
        Carte carteDeepCopy = carteOriginala.deepCopy();
        System.out.println("Cartea copiata (deep):");
        carteDeepCopy.afiseazaDetalii();
        
        // Demonstram diferenta intre shallow si deep copy
        System.out.println("\n===== DEMONSTRATIE DIFERENTA SHALLOW VS DEEP COPY =====");
        System.out.println("Modificam lista de autori in cartea originala...");
        autori.add("Tudor Arghezi");
        
        System.out.println("\nCartea originala dupa modificare:");
        carteOriginala.afiseazaDetalii();
        
        System.out.println("\nShallow copy dupa modificare (lista de autori a fost afectata):");
        carteShallowCopy.afiseazaDetalii();
        
        System.out.println("\nDeep copy dupa modificare (lista de autori NU a fost afectata):");
        carteDeepCopy.afiseazaDetalii();
    }
}

/**
 * Clasa Carte cu demonstrare de supraincarcare, suprascrierea si concepte de copiere
 */
class Carte {
    private String titlu;
    private List<String> autori; // Am folosit o lista de autori pentru a demonstra diferenta intre shallow si deep copy
    private int anAparitie;
    
    /**
     * Constructor pentru clasa Carte
     * 
     * @param titlu Titlul cartii
     * @param autori Lista de autori
     * @param anAparitie Anul aparitiei
     */
    public Carte(String titlu, List<String> autori, int anAparitie) {
        this.titlu = titlu;
        this.autori = autori;
        this.anAparitie = anAparitie;
    }
    
    /**
     * Constructor de copiere pentru clasa Carte
     * Acest constructor realizeaza o copie superficiala (shallow copy) a obiectului,
     * deoarece copiaza referinta catre lista de autori, nu creeaza o noua lista.
     * 
     * @param carte Cartea care va fi copiata
     */
    public Carte(Carte carte) {
        this.titlu = carte.titlu;
        this.autori = carte.autori; // Shallow copy - se copiaza doar referinta, nu si continutul
        this.anAparitie = carte.anAparitie;
    }
    
    /**
     * Metoda pentru afisarea detaliilor complete ale cartii (supraincarcare)
     */
    public void afiseazaDetalii() {
        System.out.println("Titlu: " + titlu);
        System.out.println("Autor(i): " + String.join(", ", autori));
        System.out.println("An aparitie: " + anAparitie);
    }
    
    /**
     * Metoda pentru afisarea detaliilor partiale sau complete ale cartii (supraincarcare)
     * 
     * @param complete Daca este true, afiseaza detalii complete; daca este false, afiseaza doar titlul si autorul
     */
    public void afiseazaDetalii(boolean complete) {
        if (complete) {
            afiseazaDetalii(); // Reutilizam prima metoda
        } else {
            System.out.println("Titlu: " + titlu);
            System.out.println("Autor(i): " + String.join(", ", autori));
        }
    }
    
    /**
     * Metoda toString() suprascrisa pentru afisarea unei reprezentari string a obiectului
     * 
     * @return O reprezentare string a obiectului Carte
     */
    @Override
    public String toString() {
        return "Carte{" +
               "titlu='" + titlu + "', " +
               "autori='" + String.join(", ", autori) + "', " +
               "anAparitie=" + anAparitie +
               "}";
    }
    
    /**
     * Metoda pentru crearea unei copii superficiale (shallow copy) a obiectului.
     * 
     * O copie superficiala copiaza valorile primitive si referintele catre obiecte,
     * dar nu creeaza copii noi ale obiectelor referite. Astfel, daca obiectul original
     * contine referinte la alte obiecte (cum ar fi lista de autori), copia si originalul
     * vor referi la ACELASI obiect. Modificarile facute in lista vor afecta atat originalul,
     * cat si copia.
     * 
     * @return O copie superficiala a cartii
     */
    public Carte shallowCopy() {
        return new Carte(this.titlu, this.autori, this.anAparitie);
    }
    
    /**
     * Metoda pentru crearea unei copii profunde (deep copy) a obiectului.
     * 
     * O copie profunda creeaza copii noi ale tuturor obiectelor referite. Astfel, daca obiectul
     * original contine referinte la alte obiecte (cum ar fi lista de autori), copia va avea
     * propria sa lista independenta. Modificarile facute in lista originala NU vor afecta copia,
     * si invers.
     * 
     * @return O copie profunda a cartii
     */
    public Carte deepCopy() {
        // Cream o noua lista pentru autori si copiem elementele
        List<String> autoriCopy = new ArrayList<>(this.autori);
        return new Carte(this.titlu, autoriCopy, this.anAparitie);
    }
    
    // Getteri si setteri
    public String getTitlu() {
        return titlu;
    }
    
    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }
    
    public List<String> getAutori() {
        return autori;
    }
    
    public void setAutori(List<String> autori) {
        this.autori = autori;
    }
    
    public int getAnAparitie() {
        return anAparitie;
    }
    
    public void setAnAparitie(int anAparitie) {
        this.anAparitie = anAparitie;
    }
}