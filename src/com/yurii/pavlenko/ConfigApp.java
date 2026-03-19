package com.yurii.pavlenko;

/**
 * Application entry point to verify the loaded configuration.
 */
public class ConfigApp {

    public static void main(String[] args) {
        // Accessing the static final field via the class name
        System.out.println("Language: " + LanguageConfiguration.APPLICATION_DEFAULT_LANGUAGE);
    }
}