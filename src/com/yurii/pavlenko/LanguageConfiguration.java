package com.yurii.pavlenko;

/**
 * Handles global application settings derived from system environment.
 */
public class LanguageConfiguration {
    // Constant is declared but not initialized here
    public static final String APPLICATION_DEFAULT_LANGUAGE;

    // Static initialization block for complex logic
    static {
        String sysLang = System.getenv("APP_LANG");

        if (sysLang != null) {
            APPLICATION_DEFAULT_LANGUAGE = sysLang;
        } else {
            APPLICATION_DEFAULT_LANGUAGE = "en";
        }
    }
}