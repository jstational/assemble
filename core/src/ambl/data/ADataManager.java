package ambl.data;

import mindustry.*;

import arc.files.*;

import ambl.graphics.PopupManager;
import ambl.*;

public final class ADataManager {
    public static Fi dataDirectory, libraries, palettes, config;

    private ADataDirs() {}

    public static void init() {
        boolean isNew = false;

        dataDirectory = Vars.dataDirectory.child("assemble");
        libraries = dataDirectory.child("libs");
        palettes = dataDirectory.child("pals");
        config = dataDirectory.child("config");

        if(!dataDirectory.exists()) {
            dataDirectory.mkdirs();
            isNew = true;
        } else if(!dataDirectory.isDirectory()) {
            PopupManager.error("Assemble data directory was found as file", 1);
            AssembleMod.disabled = true;
            return;
        }
        if(isNew) {
            libraries.mkdirs();
            palettes.mkdirs();
            config.mkdirs();
        } else {
            if(!libraries.exists()) libraries.mkdirs() else if(!libraries.isDirectory()) {
                PopupManager.error("Libraries directory was found as file", 1);
                AssembleMod.libraries = false;
            }
            if(!palettes.exists()) libraries.mkdirs() else if(!libraries.isDirectory()) {
                PopupManager.error("Palettes directory was found as file", 1);
                AssembleMod.palettes = false;
            }
            if(!config.exists()) config.mkdirs() else if(config.isDirectory()) {
                PopupManager.error("Config file was found as directory", 1);
                AssembleMod.disabled = true;
                return;
            }
        }
    }

    public static void clearAssembleData() {
        if(dataDirectory.exists() || !dataDirectory.isDirectory()) dataDirectory.emptyDirectory();
    }
}