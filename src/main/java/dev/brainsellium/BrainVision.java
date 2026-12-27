package dev.brainsellium;

import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;

public class BrainVision extends Module {
    private static final String[] NAMES = { "esp", "storage-esp", "tracers", "fullbright", "stash-finder" };

    public BrainVision() {
        super(Brainsellium.CATEGORY, "brain-vision", "Turns on the ESP, visual and base finding modules at once.");
    }

    @Override
    public void onActivate() {
        for (String name : NAMES) {
            Module module = Modules.get().get(name);
            if (module != null) module.enable();
        }
    }
}
