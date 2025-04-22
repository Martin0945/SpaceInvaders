package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LogConfig {
    public static void configureLogging(boolean enableLogging) {
        Logger rootLogger = Logger.getLogger("");

        ConsoleHandler handler = new ConsoleHandler();

        if (enableLogging) {
            rootLogger.setLevel(Level.FINE);
            handler.setLevel(Level.FINE);
        } else {
            rootLogger.setLevel(Level.OFF);
            handler.setLevel(Level.OFF);
        }

        rootLogger.addHandler(handler);
    }
}


