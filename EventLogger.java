package dev.unstable.combattrainer;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;

public final class EventLogger {
    private static final Path LOG_PATH = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("combat-trainer")
            .resolve("events.jsonl");

    private EventLogger() {}

    public static synchronized void log(
            String scenario,
            String event,
            long simulatedOffsetMillis,
            String detail
    ) {
        String line = "{"
                + "\"timestamp\":\"" + escape(Instant.now().toString()) + "\","
                + "\"scenario\":\"" + escape(scenario) + "\","
                + "\"event\":\"" + escape(event) + "\","
                + "\"simulatedOffsetMs\":" + simulatedOffsetMillis + ","
                + "\"detail\":\"" + escape(detail) + "\""
                + "}" + System.lineSeparator();

        try {
            Files.createDirectories(LOG_PATH.getParent());
            Files.writeString(
                    LOG_PATH,
                    line,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.WRITE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException exception) {
            System.err.println("[CombatTrainer] Failed to write event log: " + exception.getMessage());
        }
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}
