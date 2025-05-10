package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.configs;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;

public class HighscoreManager {
    private static final Logger logger = Logger.getLogger(HighscoreManager.class.getName());

    private final File highscoreFile = new File("data/highscore.txt");

    public List<Double> loadHighScores() {
        List<Double> scores = new ArrayList<>();
        if (!highscoreFile.exists()) {
            makeFile();
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(highscoreFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                scores.add(Double.parseDouble(line));
            }
        } catch (IOException e) {
            System.out.println("Could not load highscores: " + e.getMessage());
        }

        return scores;
    }

    private void saveHighScores(List<Double> scores) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(highscoreFile))) {
            for (double score : scores) {
                writer.write(score + "\n");
            }
        } catch (IOException e) {
            System.out.println("Could not save highscores: " + e.getMessage());
        }
    }

    public void updateHighScores(double playerScore) {
        logger.info("Updating highscores");
        List<Double> scores = loadHighScores();
        scores.add(playerScore);
        scores.sort(Collections.reverseOrder());
        if (scores.size() > 10) {
            scores = scores.subList(0, 10);
        }
        saveHighScores(scores);
    }


    public void makeFile(){
        if(highscoreFile.exists()){
            return;
        }

        try {
            highscoreFile.getParentFile().mkdirs();
            highscoreFile.createNewFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(highscoreFile))) {
                writer.write("1000\n900\n800\n700\n600\n500\n400\n300\n200\n100\n");
            }
        } catch (IOException e) {
            System.out.println("Could not create highscore file: " + e.getMessage());
        }
    }



}
