package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.configs;

import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LogConfig {
    public static void configureLogging(boolean enableLogging) {
        Logger rootLogger = Logger.getLogger("");

        for (var handler : rootLogger.getHandlers()) {
            rootLogger.removeHandler(handler);
        }

        ConsoleHandler handler = new ConsoleHandler();

        if (enableLogging) {
            rootLogger.setLevel(Level.INFO);
            handler.setLevel(Level.INFO);
        } else {
            rootLogger.setLevel(Level.OFF);
            handler.setLevel(Level.OFF);
        }

        Logger jdkLogger = Logger.getLogger("javax.management");
        jdkLogger.setLevel(Level.OFF);

        Logger rmiLogger = Logger.getLogger("sun.rmi");
        rmiLogger.setLevel(Level.OFF);

        Logger javaLogger = Logger.getLogger("java.rmi");
        javaLogger.setLevel(Level.OFF);


        rootLogger.addHandler(handler);
    }
}


