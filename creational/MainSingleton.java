package creational;

// Singleton class
class Logger {
    private static Logger instance;
    private Logger() {} // private constructor

    public static Logger getInstance() {
        if (instance == null) instance = new Logger();
        return instance;
    }

    public void log(String msg) {
        System.out.println("LOG: " + msg);
    }
}

// Main
public class MainSingleton {
    public static void main(String[] args) {
        Logger log1 = Logger.getInstance();
        Logger log2 = Logger.getInstance();

        log1.log("Application started");
        log2.log("Another message");
        System.out.println("Same object? " + (log1 == log2));
    }
}

