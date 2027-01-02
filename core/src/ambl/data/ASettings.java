package ambl.data;

import mindustry.Vars;
import mindustry.ui.dialogs.SettingsDialog;

public class ASettings {
    protected SettingsDialog.SettingsTable table;

    public ASettings() {}

    public void addDefaultSettings() {
        Vars.ui.settings.addCategory("Assemble", "assemble", table -> {
            this.table = table;
        });
    }

    public void addExtSettings() {}
    public void addPalSettings() {}
    public void addLibSettings() {}
}