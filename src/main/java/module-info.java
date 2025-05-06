module semestralniprojekt.macham29.spaceinvaders.spaceinvaders{
    requires javafx.controls;
    requires jdk.compiler;
    requires com.fasterxml.jackson.databind;
    requires java.logging;
    exports semestralniprojekt.macham29.spaceinvaders.spaceinvaders;
    opens semestralniprojekt.macham29.spaceinvaders.spaceinvaders to com.fasterxml.jackson.databind;

}