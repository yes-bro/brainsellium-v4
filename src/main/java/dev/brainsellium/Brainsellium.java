package dev.brainsellium;

import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;

public class Brainsellium extends MeteorAddon {
    public static final Category CATEGORY = new Category("brainsellium-V4");

    @Override
    public void onInitialize() {
        Modules.get().add(new BrainTheme());
        Modules.get().add(new BrainVision());
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(CATEGORY);
    }

    @Override
    public String getPackage() {
        return "dev.brainsellium";
    }
}
