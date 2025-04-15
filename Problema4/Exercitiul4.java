import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Exercitiul4 {
    public static void main(String[] args) {
        System.out.println("Demonstrarea pattern-ului Singleton pentru Logger:");
        
        // Obtinem instanta Logger prin metoda getInstance()
        Logger logger1 = Logger.getInstance();
        System.out.println("Prima referinta obtinuta: " + logger1);
        
        // Obtinem din nou instanta Logger - ar trebui sa fie aceeasi
        Logger logger2 = Logger.getInstance();
        System.out.println("A doua referinta obtinuta: " + logger2);
        
        // Verificam daca cele doua referinte indica aceeasi instanta
        System.out.println("Referintele indica aceeasi instanta: " + (logger1 == logger2));
        
        System.out.println("\nUtilizarea metodelor de logging:");
        
        // Utilizam metodele de logging din prima referinta
        logger1.logInfo("Aplicatia a fost pornita");
        logger1.logWarning("Memoria disponibila scazuta");
        
        // Utilizam metodele de logging din a doua referinta - 
        // demonstram ca este aceeasi instanta
        logger2.logInfo("Utilizator autentificat: admin");
        logger2.logError("Eroare la conectarea la baza de date");
        
        // Demonstram si metodele statice pentru logging
        System.out.println("\nUtilizarea metodelor statice de logging:");
        
        Logger.logInfoStatic("Mesaj de informare folosind metoda statica");
        Logger.logWarningStatic("Avertisment folosind metoda statica");
        Logger.logErrorStatic("Eroare folosind metoda statica");
        
        // Demonstram contorul de mesaje pentru a verifica ca toate mesajele
        // au fost procesate de aceeasi instanta
        System.out.println("\nNumarul total de mesaje procesate: " + logger1.getNumarMesaje());
    }
}

/**
 * Clasa Logger implementata ca Singleton
 * Aceasta clasa asigura existenta unei singure instante pentru gestionarea logurilor
 */
class Logger {
    // Instanta unica a clasei Logger (pattern Singleton)
    private static Logger instance;
    
    // Formatter pentru formatarea datei si orei
    private final DateTimeFormatter formatter;
    
    // Contor pentru numarul de mesaje procesate
    private int numarMesaje;
    
    /**
     * Constructor privat pentru a preveni instantierea directa din exterior
     */
    private Logger() {
        formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
        numarMesaje = 0;
    }
    
    /**
     * Metoda getInstance() pentru a obtine instanta unica a clasei Logger
     * Aceasta metoda implementeaza lazy initialization (instanta este creata
     * doar cand este nevoie prima data de ea)
     * 
     * @return Instanta unica a clasei Logger
     */
    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }
    
    /**
     * Metoda pentru logarea mesajelor de tip INFO
     * 
     * @param mesaj Mesajul care va fi logat
     */
    public void logInfo(String mesaj) {
        log("INFO", mesaj);
    }
    
    /**
     * Metoda pentru logarea mesajelor de tip WARNING
     * 
     * @param mesaj Mesajul care va fi logat
     */
    public void logWarning(String mesaj) {
        log("WARNING", mesaj);
    }
    
    /**
     * Metoda pentru logarea mesajelor de tip ERROR
     * 
     * @param mesaj Mesajul care va fi logat
     */
    public void logError(String mesaj) {
        log("ERROR", mesaj);
    }
    
    /**
     * Metoda privata pentru implementarea logicii comune de logare
     * 
     * @param tip Tipul mesajului (INFO, WARNING, ERROR)
     * @param mesaj Mesajul care va fi logat
     */
    private void log(String tip, String mesaj) {
        LocalDateTime acum = LocalDateTime.now();
        String timeStamp = acum.format(formatter);
        System.out.println("[" + timeStamp + "] " + tip + ": " + mesaj);
        numarMesaje++;
    }
    
    /**
     * Metoda statica pentru logarea mesajelor de tip INFO
     * 
     * @param mesaj Mesajul care va fi logat
     */
    public static void logInfoStatic(String mesaj) {
        getInstance().logInfo(mesaj);
    }
    
    /**
     * Metoda statica pentru logarea mesajelor de tip WARNING
     * 
     * @param mesaj Mesajul care va fi logat
     */
    public static void logWarningStatic(String mesaj) {
        getInstance().logWarning(mesaj);
    }
    
    /**
     * Metoda statica pentru logarea mesajelor de tip ERROR
     * 
     * @param mesaj Mesajul care va fi logat
     */
    public static void logErrorStatic(String mesaj) {
        getInstance().logError(mesaj);
    }
    
    /**
     * Getter pentru numarul de mesaje procesate
     * 
     * @return Numarul de mesaje procesate de logger
     */
    public int getNumarMesaje() {
        return numarMesaje;
    }
}