# Application Configuration: Static Initialization (JavaBasics_Task_258_V0.1)

## 📖 Description
Global constants often depend on the environment where the application is running. This project demonstrates how to use a **static initialization block** to calculate the value of a `public static final` field. By querying the system environment variable `APP_LANG`, the application dynamically chooses its default language at startup. This approach ensures that configuration remains immutable once set, while still being flexible enough to adapt to different system environments.

## 📋 Requirements Compliance
- **Static Final Constant**: Defined a global constant for the default application language.
- **Static Block Initialization**: Used a logic block to determine the constant's value at class load time.
- **Environment Integration**: Implemented `System.getenv()` to fetch external system settings.
- **Fallback Logic**: Provided a default value ("en") if the environment variable is missing.

## 🚀 Architectural Stack
- Java 8+ (Static Initializers, System Environment Variables, Final Constants)

## 🏗️ Implementation Details
- **LanguageConfiguration**: The core config class. It handles the discovery logic for system settings.
- **ConfigApp**: The entry point that reads the final resolved configuration.

## 📋 Expected result
If `APP_LANG` is not set:
```text
Language: en
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_258/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                  ├── LanguageConfiguration.java
    │                  └── ConfigApp.java
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class ConfigApp {

    public static void main(String[] args) {

        System.out.println("Language: " + LanguageConfiguration.APPLICATION_DEFAULT_LANGUAGE);
    }
}
```
```java
package com.yurii.pavlenko;

public class LanguageConfiguration {

    public static final String APPLICATION_DEFAULT_LANGUAGE;

    static {
        String sysLang = System.getenv("APP_LANG");

        if (sysLang != null) {
            APPLICATION_DEFAULT_LANGUAGE = sysLang;
        } else {
            APPLICATION_DEFAULT_LANGUAGE = "en";
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
