package com.cpsx.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class ConfigManager {
    private static final Charset UTF8 = Charset.forName("UTF-8");

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final File file;
    private Settings settings = new Settings();

    public ConfigManager(File directory) {
        file = new File(directory, "cpsx.json");
    }

    public Settings get() { return settings; }

    public void load() {
        if (!file.exists()) {
            save();
            return;
        }
        try {
            String json = new String(Files.readAllBytes(file.toPath()), UTF8);
            Settings loaded = gson.fromJson(json, Settings.class);
            if (loaded == null) throw new IOException("empty config");
            loaded.sanitize();
            settings = loaded;
        } catch (Exception e) {
            System.err.println("[CPS X] Config unreadable, using defaults: " + e);
            try {
                Files.copy(file.toPath(), new File(file.getPath() + ".bak").toPath(),
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException backup) {
                System.err.println("[CPS X] Could not back up config: " + backup);
            }
            settings = new Settings();
            save();
        }
    }

    public void save() {
        try {
            File temp = new File(file.getPath() + ".tmp");
            Files.write(temp.toPath(), gson.toJson(settings).getBytes(UTF8));
            Files.move(temp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.err.println("[CPS X] Could not save config: " + e);
        }
    }

    public void reset() {
        settings = new Settings();
        save();
    }
}
