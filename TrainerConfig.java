package dev.unstable.combattrainer;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class TrainerConfig {
    private static final Path CONFIG_PATH =
            FabricLoader.getInstance().getConfigDir().resolve("combat-trainer.properties");

    private static final Properties PROPERTIES = new Properties();

    private static boolean lungeEnabled = true;
    private static boolean autoMaceEnabled = true;

    private TrainerConfig() {}

    public static synchronized void load() {
        if (Files.exists(CONFIG_PATH)) {
            try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
                PROPERTIES.load(reader);
                lungeEnabled = Boolean.parseBoolean(PROPERTIES.getProperty("lunge.enabled", "true"));
                autoMaceEnabled = Boolean.parseBoolean(PROPERTIES.getProperty("automace.enabled", "true"));
            } catch (IOException exception) {
                System.err.println("[CombatTrainer] Could not read config: " + exception.getMessage());
            }
        }
        save();
    }

    public static synchronized void save() {
        PROPERTIES.setProperty("lunge.enabled", Boolean.toString(lungeEnabled));
        PROPERTIES.setProperty("automace.enabled", Boolean.toString(autoMaceEnabled));

        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                PROPERTIES.store(writer, "Combat Trainer settings");
            }
        } catch (IOException exception) {
            System.err.println("[CombatTrainer] Could not save config: " + exception.getMessage());
        }
    }

    public static synchronized boolean isLungeEnabled() {
        return lungeEnabled;
    }

    public static synchronized boolean isAutoMaceEnabled() {
        return autoMaceEnabled;
    }

    public static synchronized void setLungeEnabled(boolean enabled) {
        lungeEnabled = enabled;
        save();
    }

    public static synchronized void setAutoMaceEnabled(boolean enabled) {
        autoMaceEnabled = enabled;
        save();
    }
}
