import java.util.Arrays;
import java.util.Objects;

public class Exercitiul8 {
    public static void main(String[] args) {
        // Cream cativa studenti
        Student student1 = new Student("Ana Popescu", 20, 9.5);
        Student student2 = new Student("Ion Ionescu", 22, 8.7);
        Student student3 = new Student("Maria Dumitrescu", 21, 9.8);
        Student student4 = new Student("Mihai Vasilescu", 19, 7.9);
        Student student5 = new Student("Elena Georgescu", 20, 9.2);
        
        // Demonstram imutabilitatea clasei Student
        System.out.println("===== DEMONSTRARE CLASA IMUTABILA =====");
        System.out.println("Student1: " + student1);
        
        // Nu putem modifica student1 pentru ca toate atributele sunt finale
        // student1.setNume("Alt nume"); // Eroare de compilare
        
        // Pentru a "modifica" studentul, trebuie sa cream un nou obiect
        Student student1Modificat = new Student("Ana Maria Popescu", student1.getVarsta(), student1.getMedie());
        System.out.println("Student1 modificat (nou obiect): " + student1Modificat);
        System.out.println("Student1 original (neschimbat): " + student1);
        
        // Compararea studentilor folosind Comparable
        System.out.println("\n===== DEMONSTRARE COMPARABLE =====");
        if (student1.compareTo(student2) > 0) {
            System.out.println(student1.getNume() + " are media mai mare decat " + student2.getNume());
        } else {
            System.out.println(student2.getNume() + " are media mai mare decat " + student1.getNume());
        }
        
        if (student3.compareTo(student1) > 0) {
            System.out.println(student3.getNume() + " are media mai mare decat " + student1.getNume());
        } else {
            System.out.println(student1.getNume() + " are media mai mare decat " + student3.getNume());
        }
        
        // Testam equals si hashCode
        System.out.println("\n===== DEMONSTRARE EQUALS SI HASHCODE =====");
        Student studentCopie = new Student("Ana Popescu", 20, 9.5); // Aceleasi valori ca student1
        System.out.println("student1.equals(studentCopie): " + student1.equals(studentCopie));
        System.out.println("student1.hashCode() == studentCopie.hashCode(): " + (student1.hashCode() == studentCopie.hashCode()));
        System.out.println("student1.equals(student2): " + student1.equals(student2));
        
        // Cream un grup generic de studenti
        System.out.println("\n===== DEMONSTRARE CLASA GENERICA GRUP =====");
        Grup<Student> grupStudenti = new Grup<>(10); // Capacitate maxima 10 studenti
        
        // Adaugam studentii in grup
        grupStudenti.adaugaElement(student1);
        grupStudenti.adaugaElement(student2);
        grupStudenti.adaugaElement(student3);
        grupStudenti.adaugaElement(student4);
        grupStudenti.adaugaElement(student5);
        
        // Afisam studentii in ordine initiala
        System.out.println("Lista initiala de studenti:");
        for (int i = 0; i < grupStudenti.getNumarElemente(); i++) {
            System.out.println((i+1) + ". " + grupStudenti.getElement(i));
        }
        
        // Sortam studentii dupa medie
        grupStudenti.sorteazaElemente();
        
        // Afisam studentii sortati dupa medie (descrescator)
        System.out.println("\nLista de studenti sortata dupa medie (descrescator):");
        for (int i = 0; i < grupStudenti.getNumarElemente(); i++) {
            System.out.println((i+1) + ". " + grupStudenti.getElement(i).getNume() + " - Media: " + grupStudenti.getElement(i).getMedie());
        }
        
        // Cautam un student dupa nume
        System.out.println("\n===== DEMONSTRARE CAUTARE STUDENT =====");
        Student studentGasit = grupStudenti.cautaStudentDupaNume("Maria Dumitrescu");
        if (studentGasit != null) {
            System.out.println("Student gasit: " + studentGasit);
        } else {
            System.out.println("Studentul nu a fost gasit");
        }
        
        Student studentNegasit = grupStudenti.cautaStudentDupaNume("Nume Inexistent");
        if (studentNegasit != null) {
            System.out.println("Student gasit: " + studentNegasit);
        } else {
            System.out.println("Studentul 'Nume Inexistent' nu a fost gasit");
        }
        
        // Demonstram manipularea sirurilor - generam rapoarte
        System.out.println("\n===== DEMONSTRARE MANIPULARE SIRURI =====");
        
        // Raport folosind StringBuilder (eficient, nesincroninat)
        System.out.println("\nRaport generat cu StringBuilder (eficient pentru un singur fir de executie):");
        String raportStringBuilder = grupStudenti.genereazaRaportStringBuilder();
        System.out.println(raportStringBuilder);
        
        // Raport folosind StringBuffer (sincronizat, thread-safe)
        System.out.println("\nRaport generat cu StringBuffer (sincronizat, potrivit pentru medii multi-thread):");
        String raportStringBuffer = grupStudenti.genereazaRaportStringBuffer();
        System.out.println(raportStringBuffer);
        
        // Demonstram diferenta de performanta (desi neglijabila in acest exemplu)
        System.out.println("\n===== DEMONSTRARE PERFORMANTA STRING VS STRINGBUILDER VS STRINGBUFFER =====");
        demonstreazaPerformantaSiruri();
    }
    
    /**
     * Metoda care demonstreaza diferenta de performanta intre String, StringBuilder si StringBuffer
     */
    private static void demonstreazaPerformantaSiruri() {
        final int ITERATII = 100000;
        
        // Test cu String (concatenare ineficienta)
        long startString = System.currentTimeMillis();
        String resultString = "";
        for (int i = 0; i < ITERATII; i++) {
            resultString += "a";
        }
        // O operatie simpla pentru a utiliza variabila si a elimina avertismentul
        int lungimeString = resultString.length();
        long endString = System.currentTimeMillis();
        
        // Test cu StringBuilder (eficient, nesincroninat)
        long startStringBuilder = System.currentTimeMillis();
        StringBuilder resultStringBuilder = new StringBuilder();
        for (int i = 0; i < ITERATII; i++) {
            resultStringBuilder.append("a");
        }
        // Utilizam variabila pentru a elimina avertismentul
        int lungimeStringBuilder = resultStringBuilder.toString().length();
        long endStringBuilder = System.currentTimeMillis();
        
        // Test cu StringBuffer (sincronizat)
        long startStringBuffer = System.currentTimeMillis();
        StringBuffer resultStringBuffer = new StringBuffer();
        for (int i = 0; i < ITERATII; i++) {
            resultStringBuffer.append("a");
        }
        // Utilizam variabila pentru a elimina avertismentul
        int lungimeStringBuffer = resultStringBuffer.toString().length();
        long endStringBuffer = System.currentTimeMillis();
        
        // Afisam rezultatele
        System.out.println("Timp executie String: " + (endString - startString) + " ms");
        System.out.println("Timp executie StringBuilder: " + (endStringBuilder - startStringBuilder) + " ms");
        System.out.println("Timp executie StringBuffer: " + (endStringBuffer - startStringBuffer) + " ms");
        
        System.out.println("\nRecomandari pentru utilizarea claselor de manipulare siruri:");
        System.out.println("1. String: Pentru siruri simple, care nu necesita modificari frecvente.");
        System.out.println("2. StringBuilder: Pentru concatenari intensive intr-un singur fir de executie (thread).");
        System.out.println("3. StringBuffer: Pentru concatenari intr-un mediu multi-thread, unde sincronizarea este necesara.");
    }
}

/**
 * Clasa imutabila Student care implementeaza Comparable pentru sortare dupa medie
 */
final class Student implements Comparable<Student> {
    private final String nume;
    private final int varsta;
    private final double medie;
    
    /**
     * Constructor pentru clasa Student
     * 
     * @param nume Numele studentului
     * @param varsta Varsta studentului
     * @param medie Media studentului
     */
    public Student(String nume, int varsta, double medie) {
        this.nume = nume;
        this.varsta = varsta;
        this.medie = medie;
    }
    
    /**
     * Implementarea metodei compareTo din interfata Comparable
     * Sorteaza studentii dupa medie in ordine descrescatoare
     */
    @Override
    public int compareTo(Student other) {
        // Comparam mediile in ordine descrescatoare (de la mare la mic)
        return Double.compare(this.medie, other.medie) * -1; // Inmultim cu -1 pentru ordine descrescatoare
    }
    
    /**
     * Suprascriem metoda equals din Object
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Student other = (Student) obj;
        return varsta == other.varsta &&
               Double.compare(other.medie, medie) == 0 &&
               Objects.equals(nume, other.nume);
    }
    
    /**
     * Suprascriem metoda hashCode din Object
     */
    @Override
    public int hashCode() {
        return Objects.hash(nume, varsta, medie);
    }
    
    /**
     * Suprascriem metoda toString din Object
     */
    @Override
    public String toString() {
        return "Student{" +
               "nume='" + nume + "', " +
               "varsta=" + varsta + ", " +
               "medie=" + medie +
               "}";
    }
    
    // Getteri (nu avem setteri pentru ca clasa este imutabila)
    public String getNume() {
        return nume;
    }
    
    public int getVarsta() {
        return varsta;
    }
    
    public double getMedie() {
        return medie;
    }
}

/**
 * Clasa generica pentru gestionarea unui grup de elemente de tip T
 */
class Grup<T extends Comparable<? super T>> {
    private final Object[] elemente; // Folosim Object[] pentru a stoca elementele
    private int numarElemente;
    private final int capacitateMaxima;
    
    /**
     * Constructor pentru clasa Grup
     * 
     * @param capacitateMaxima Capacitatea maxima a grupului
     */
    public Grup(int capacitateMaxima) {
        this.capacitateMaxima = capacitateMaxima;
        this.elemente = new Object[capacitateMaxima];
        this.numarElemente = 0;
    }
    
    /**
     * Metoda pentru adaugarea unui element in grup
     * 
     * @param element Elementul care va fi adaugat
     * @return true daca elementul a fost adaugat cu succes, false daca grupul este plin
     */
    public boolean adaugaElement(T element) {
        if (numarElemente < capacitateMaxima) {
            elemente[numarElemente++] = element;
            return true;
        }
        return false;
    }
    
    /**
     * Metoda pentru obtinerea unui element din grup
     * 
     * @param index Indexul elementului
     * @return Elementul de la indexul specificat
     */
    @SuppressWarnings("unchecked")
    public T getElement(int index) {
        if (index >= 0 && index < numarElemente) {
            return (T) elemente[index];
        }
        return null;
    }
    
    /**
     * Metoda pentru sortarea elementelor din grup
     * Functioneaza doar daca elementele implementeaza Comparable
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void sorteazaElemente() {
        // Cream un array temporar de dimensiunea exacta a numarului de elemente
        T[] temp = (T[]) new Comparable[numarElemente];
        for (int i = 0; i < numarElemente; i++) {
            temp[i] = (T) elemente[i];
        }
        
        // Sortam array-ul temporar
        Arrays.sort(temp);
        
        // Copiem elementele inapoi in array-ul original
        for (int i = 0; i < numarElemente; i++) {
            elemente[i] = temp[i];
        }
    }
    
    /**
     * Metoda specifica pentru cautarea unui student dupa nume
     * 
     * @param nume Numele studentului cautat
     * @return Studentul gasit sau null daca nu exista
     */
    @SuppressWarnings("unchecked")
    public Student cautaStudentDupaNume(String nume) {
        for (int i = 0; i < numarElemente; i++) {
            if (elemente[i] instanceof Student && ((Student) elemente[i]).getNume().equals(nume)) {
                return (Student) elemente[i];
            }
        }
        return null;
    }
    
    /**
     * Media doar pentru elementele de tip Student; 0 daca nu exista niciunul
     */
    private double calculeazaMediaGenerala() {
        double sumaMedii = 0;
        int numarStudenti = 0;
        for (int i = 0; i < numarElemente; i++) {
            if (elemente[i] instanceof Student) {
                sumaMedii += ((Student) elemente[i]).getMedie();
                numarStudenti++;
            }
        }
        return numarStudenti == 0 ? 0 : sumaMedii / numarStudenti;
    }
    
    /**
     * Metoda pentru generarea unui raport detaliat folosind StringBuilder
     * Eficient pentru concatenari intr-un singur fir de executie
     * 
     * @return Raportul generat
     */
    public String genereazaRaportStringBuilder() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== RAPORT STUDENTI (StringBuilder) ===\n");
        sb.append("Numar total studenti: ").append(numarElemente).append("\n\n");
        
        sb.append("Lista studentilor:\n");
        for (int i = 0; i < numarElemente; i++) {
            if (elemente[i] instanceof Student) {
                Student s = (Student) elemente[i];
                sb.append(i+1).append(". ")
                  .append("Nume: ").append(s.getNume())
                  .append(", Varsta: ").append(s.getVarsta())
                  .append(", Medie: ").append(s.getMedie())
                  .append("\n");
            }
        }
        
        // Calculam media generala
        double mediaGenerala = calculeazaMediaGenerala();
        
        sb.append("\nMedia generala a grupului: ").append(String.format("%.2f", mediaGenerala));
        
        return sb.toString();
    }
    
    /**
     * Metoda pentru generarea unui raport detaliat folosind StringBuffer
     * Potrivit pentru medii multi-thread datorita sincronizarii
     * 
     * @return Raportul generat
     */
    public String genereazaRaportStringBuffer() {
        StringBuffer sb = new StringBuffer();
        sb.append("=== RAPORT STUDENTI (StringBuffer) ===\n");
        sb.append("Numar total studenti: ").append(numarElemente).append("\n\n");
        
        sb.append("Lista studentilor:\n");
        for (int i = 0; i < numarElemente; i++) {
            if (elemente[i] instanceof Student) {
                Student s = (Student) elemente[i];
                sb.append(i+1).append(". ")
                  .append("Nume: ").append(s.getNume())
                  .append(", Varsta: ").append(s.getVarsta())
                  .append(", Medie: ").append(s.getMedie())
                  .append("\n");
            }
        }
        
        // Calculam media generala
        double mediaGenerala = calculeazaMediaGenerala();
        
        sb.append("\nMedia generala a grupului: ").append(String.format("%.2f", mediaGenerala));
        
        return sb.toString();
    }
    
    /**
     * Metoda pentru obtinerea numarului de elemente din grup
     * 
     * @return Numarul de elemente
     */
    public int getNumarElemente() {
        return numarElemente;
    }
}