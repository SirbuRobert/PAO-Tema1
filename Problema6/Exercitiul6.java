public class Exercitiul6 {
    public static void main(String[] args) {
        // Cream un obiect de tip Profesor
        Profesor profesor = new Profesor("Prof. Dr. Maria Popescu", "Informatica", "P12345");
        
        // Afisam detaliile profesorului
        System.out.println("===== DETALII PROFESOR =====");
        System.out.println("Nume: " + profesor.getNume());
        System.out.println("Specializare: " + profesor.getSpecializare());
        System.out.println("Cod identificare: " + profesor.getCodIdentificare());
        
        // Modificam atributele profesorului folosind setter-ele (cu exceptia atributului final)
        System.out.println("\n===== MODIFICARE ATRIBUTE PROFESOR =====");
        profesor.setNume("Prof. Dr. Ana Ionescu");
        profesor.setSpecializare("Algoritmi si Structuri de Date");
        System.out.println("Nume (dupa modificare): " + profesor.getNume());
        System.out.println("Specializare (dupa modificare): " + profesor.getSpecializare());
        
        // Nu putem modifica codul de identificare fiind final
        // profesor.setCodIdentificare("P67890"); // Aceasta linie ar genera eroare de compilare
        
        // Cream un array de nume de studenti
        String[] studenti = {"Ion Popescu", "Maria Ionescu", "Andrei Dumitrescu", "Elena Vasilescu", "Mihai Popa"};
        
        // Cream un obiect de tip Curs folosind profesorul si studentii
        Curs curs = new Curs("Programare Java", profesor, studenti);
        
        // Afisam detaliile cursului
        System.out.println("\n===== DETALII CURS =====");
        System.out.println("Denumire curs: " + curs.getDenumire());
        System.out.println("Profesor: " + curs.getProfesor().getNume() + " (Specializare: " + curs.getProfesor().getSpecializare() + ")");
        
        // Afisam lista studentilor
        System.out.println("\nStudenti inscrisi la curs:");
        String[] studentiCurs = curs.getStudenti();
        for (int i = 0; i < studentiCurs.length; i++) {
            System.out.println((i+1) + ". " + studentiCurs[i]);
        }
        
        // Demonstram modificarea starii obiectelor pastrand incapsularea
        System.out.println("\n===== MODIFICARE STARE OBIECTE =====");
        
        // Modificam numele unui student (demonstram agregarea)
        String[] nouaListaStudenti = curs.getStudenti();
        nouaListaStudenti[0] = "Alexandru Popescu"; // Modificam primul student
        curs.setStudenti(nouaListaStudenti);
        
        // Modificam denumirea cursului
        curs.setDenumire("Programare Avansata in Java");
        
        // Afisam starea actualizata a cursului
        System.out.println("\nStare actualizata a cursului:");
        System.out.println("Denumire curs (dupa modificare): " + curs.getDenumire());
        System.out.println("Primul student (dupa modificare): " + curs.getStudenti()[0]);
        
        // Demonstram relatia de compozitie (modificarea profesorului asociat cursului)
        System.out.println("\n===== DEMONSTRARE COMPOZITIE =====");
        
        // Obtinem o referinta catre profesorul asociat cursului
        Profesor profesorCurs = curs.getProfesor();
        profesorCurs.setSpecializare("Programare Orientata pe Obiecte");
        
        System.out.println("Specializarea profesorului a fost modificata prin referinta din curs.");
        System.out.println("Specializare profesor (dupa modificare): " + curs.getProfesor().getSpecializare());
        
        // Cream un nou curs pentru a demonstra ca un nou obiect Profesor este creat (compozitie)
        Curs cursNou = new Curs("Baze de Date", new Profesor("Prof. Dr. Ion Vasilescu", "SQL", "P67890"), studenti);
        System.out.println("\nProfesor curs initial: " + curs.getProfesor().getNume());
        System.out.println("Profesor curs nou: " + cursNou.getProfesor().getNume());
        System.out.println("Cele doua obiecte Profesor sunt diferite si exista doar in contextul cursurilor respective.");
    }
}

/**
 * Clasa Profesor cu atribute private si un atribut final pentru a ilustra imutabilitatea
 */
class Profesor {
    private String nume;
    private String specializare;
    private final String codIdentificare; // atribut final, nu poate fi modificat dupa initializare
    
    /**
     * Constructor pentru clasa Profesor
     * 
     * @param nume Numele profesorului
     * @param specializare Specializarea profesorului
     * @param codIdentificare Codul unic de identificare (imutabil)
     */
    public Profesor(String nume, String specializare, String codIdentificare) {
        this.nume = nume;
        this.specializare = specializare;
        this.codIdentificare = codIdentificare;
    }
    
    // Getter pentru nume
    public String getNume() {
        return nume;
    }
    
    // Setter pentru nume
    public void setNume(String nume) {
        this.nume = nume;
    }
    
    // Getter pentru specializare
    public String getSpecializare() {
        return specializare;
    }
    
    // Setter pentru specializare
    public void setSpecializare(String specializare) {
        this.specializare = specializare;
    }
    
    // Getter pentru codIdentificare (nu exista setter pentru ca este final)
    public String getCodIdentificare() {
        return codIdentificare;
    }
    
    // Metoda pentru afisarea detaliilor profesorului
    public void afiseazaDetalii() {
        System.out.println("Profesor: " + nume);
        System.out.println("Specializare: " + specializare);
        System.out.println("Cod identificare: " + codIdentificare);
    }
}

/**
 * Clasa Curs demonstreaza relatiile de compozitie (cu Profesor) si agregare (cu studentii)
 */
class Curs {
    private String denumire;
    private Profesor profesor; // Relatie de compozitie: profesorul exista doar in contextul cursului
    private String[] studenti; // Relatie de agregare: studentii exista independent de curs
    
    /**
     * Constructor pentru clasa Curs
     * 
     * @param denumire Denumirea cursului
     * @param profesor Obiectul de tip Profesor asociat cursului (compozitie)
     * @param studenti Array de nume de studenti inscrisi la curs (agregare)
     */
    public Curs(String denumire, Profesor profesor, String[] studenti) {
        this.denumire = denumire;
        this.profesor = profesor;
        
        // Copiem array-ul de studenti pentru a evita probleme de referinta
        this.studenti = new String[studenti.length];
        for (int i = 0; i < studenti.length; i++) {
            this.studenti[i] = studenti[i];
        }
    }
    
    // Getter pentru denumire
    public String getDenumire() {
        return denumire;
    }
    
    // Setter pentru denumire
    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }
    
    // Getter pentru profesor
    public Profesor getProfesor() {
        return profesor;
    }
    
    // Setter pentru profesor
    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }
    
    // Getter pentru studenti
    public String[] getStudenti() {
        // Returnam o copie a array-ului pentru a pastra incapsularea
        String[] copie = new String[studenti.length];
        for (int i = 0; i < studenti.length; i++) {
            copie[i] = studenti[i];
        }
        return copie;
    }
    
    // Setter pentru studenti
    public void setStudenti(String[] studenti) {
        // Copiem array-ul de studenti pentru a pastra incapsularea
        this.studenti = new String[studenti.length];
        for (int i = 0; i < studenti.length; i++) {
            this.studenti[i] = studenti[i];
        }
    }
    
    // Metoda pentru afisarea detaliilor cursului
    public void afiseazaDetalii() {
        System.out.println("Curs: " + denumire);
        System.out.println("Profesor: " + profesor.getNume() + " (Specializare: " + profesor.getSpecializare() + ")");
        System.out.println("Studenti inscrisi:");
        for (int i = 0; i < studenti.length; i++) {
            System.out.println((i+1) + ". " + studenti[i]);
        }
    }
}