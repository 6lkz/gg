package dev.unstable.combattrainer;

public final class ScenarioRunner {
    private ScenarioRunner() {}

    /**
     * Emits a synthetic event sequence only. It does not read player targets,
     * change inventory slots, send packets, or invoke attack methods.
     */
    public static void runLungeSwapSimulation() {
        String scenario = "lunge_swap_simulation";
        EventLogger.log(scenario, "SCENARIO_STARTED", 0, "Synthetic scenario; no game actions executed");
        EventLogger.log(scenario, "LUNGE_INPUT_OBSERVED", 0, "Simulated input marker");
        EventLogger.log(scenario, "HOTBAR_SWITCH_REQUEST_MARKER", 42, "Synthetic spear-to-mace switch marker");
        EventLogger.log(scenario, "ATTACK_INPUT_REQUEST_MARKER", 61, "Synthetic attack-input marker");
        EventLogger.log(scenario, "SCENARIO_FINISHED", 62, "Sequence complete; no attack or slot change occurred");
    }

    /**
     * Emits a synthetic target-acquisition and weapon-selection sequence only.
     * It does not inspect the crosshair or interact with entities or inventory.
     */
    public static void runAutoMaceSimulation() {
        String scenario = "auto_mace_simulation";
        EventLogger.log(scenario, "SCENARIO_STARTED", 0, "Synthetic scenario; no game actions executed");
        EventLogger.log(scenario, "TARGET_ACQUIRED_MARKER", 0, "Simulated player-hitbox acquisition marker");
        EventLogger.log(scenario, "HOTBAR_SWITCH_REQUEST_MARKER", 17, "Synthetic spear-to-mace switch marker");
        EventLogger.log(scenario, "ATTACK_INPUT_REQUEST_MARKER", 34, "Synthetic attack-input marker");
        EventLogger.log(scenario, "SCENARIO_FINISHED", 35, "Sequence complete; no target was read or attacked");
    }
}
