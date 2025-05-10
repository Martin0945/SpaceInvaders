module semestralniprojekt.macham29.spaceinvaders.spaceinvaders{
    requires javafx.controls;
    requires jdk.compiler;
    requires com.fasterxml.jackson.databind;
    requires java.logging;
    exports semestralniprojekt.macham29.spaceinvaders.spaceinvaders;
    opens semestralniprojekt.macham29.spaceinvaders.spaceinvaders to com.fasterxml.jackson.databind;
    exports semestralniprojekt.macham29.spaceinvaders.spaceinvaders.UI;
    opens semestralniprojekt.macham29.spaceinvaders.spaceinvaders.UI to com.fasterxml.jackson.databind;
    exports semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enemies;
    opens semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enemies to com.fasterxml.jackson.databind;
    exports semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player;
    opens semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player to com.fasterxml.jackson.databind;
    exports semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates;
    opens semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates to com.fasterxml.jackson.databind;
    exports semestralniprojekt.macham29.spaceinvaders.spaceinvaders.configs;
    opens semestralniprojekt.macham29.spaceinvaders.spaceinvaders.configs to com.fasterxml.jackson.databind;

}