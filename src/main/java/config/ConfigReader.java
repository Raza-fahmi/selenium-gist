package config;

import io.github.cdimascio.dotenv.Dotenv;

public class ConfigReader {

    private static final Dotenv dotenv = Dotenv.load();

    public static String getUsername() {
        return dotenv.get("GITHUB_USERNAME");
    }

    public static String getPassword() {
        return dotenv.get("GITHUB_PASSWORD");
    }
}