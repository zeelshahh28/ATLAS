package com.atlas.model;

import java.util.List;

public class SimulationResult {

    private List<Bank> defaultedBanks;
    private List<DefaultEvent> defaultEvents;
    private int totalDefaults;

    public SimulationResult(List<Bank> defaultedBanks,
                            List<DefaultEvent> defaultEvents) {
        this.defaultedBanks = defaultedBanks;
        this.defaultEvents = defaultEvents;
        this.totalDefaults = defaultedBanks.size();
    }

    public List<Bank> getDefaultedBanks() {
        return defaultedBanks;
    }

    public List<DefaultEvent> getDefaultEvents() {
        return defaultEvents;
    }

    public int getTotalDefaults() {
        return totalDefaults;
    }
}
