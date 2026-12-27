package dev.brainsellium;

import meteordevelopment.meteorclient.gui.GuiThemes;
import meteordevelopment.meteorclient.gui.themes.meteor.MeteorGuiTheme;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;

public class BrainTheme extends Module {
    public BrainTheme() {
        super(Brainsellium.CATEGORY, "brain-theme", "Neon purple and cyan menu. Reopen the menu after enabling.");
    }

    @Override
    public void onActivate() {
        if (GuiThemes.get() instanceof MeteorGuiTheme theme) {
            theme.accentColor.set(new SettingColor(180, 60, 255));
            theme.checkboxColor.set(new SettingColor(0, 230, 255));
            theme.moduleBackground.set(new SettingColor(55, 20, 90));
            theme.titleTextColor.set(new SettingColor(0, 240, 255));
        }
    }
}
