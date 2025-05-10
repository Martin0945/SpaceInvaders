package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.configs;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ConfigLoader {
    public static GameConfig load(String fileName) {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream is = new FileInputStream("data/config.json")) {
            return mapper.readValue(is, GameConfig.class);
        }
    catch (IOException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException("Cannot load config");
        }
    }
}

