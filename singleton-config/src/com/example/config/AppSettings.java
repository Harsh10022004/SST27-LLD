package com.example.config;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class AppSettings implements Serializable {
    private static AppSettings instance;
    private final Properties props = new Properties();

    private AppSettings() {
        if (instance != null) {
            throw new RuntimeException("Already created");
        }
    }

    public static AppSettings getInstance() {
        if (instance == null) {
            synchronized (AppSettings.class) {
                if (instance == null) {
                    instance = new AppSettings();
                }
            }
        }
        return instance;
    }

    public synchronized void loadFromFile(Path file) {
        try (InputStream in = Files.newInputStream(file)) {
            props.load(in);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public synchronized String get(String key) {
        return props.getProperty(key);
    }

    private Object readResolve() throws ObjectStreamException {
        return getInstance();
    }
}
