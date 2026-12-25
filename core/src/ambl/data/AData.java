package ambl.data;

import java.nio.file.Files;
import java.io.IOException;

import arc.files.Fi;
import arc.util.Log;

import mindustry.Vars;

import ambl.graphics.APopupManager;
import ambl.AModules;

public class AData {
    public Fi dataDirectory;
    public Fi libraries;
    public Fi palettes;
    public Fi config;
    public Fi extensions;

    protected boolean canFixDataPath = false;
    protected boolean canFixLibsPath = false;
    protected boolean canFixPalsPath = false;
    protected boolean canFixConfigPath = false;
    protected boolean canFixExtsPath = false;

    public AData() {
        boolean isNew = false;

        dataDirectory = Vars.dataDirectory.child("assemble");
        libraries = dataDirectory.child("libraries");
        extensions = dataDirectory.chil("extensions");
        palettes = dataDirectory.child("palettes");
        config = dataDirectory.child("config.bin");

        if(!dataDirectory.exists()) {
            dataDirectory.mkdirs();
            isNew = true;
        } else if(!dataDirectory.isDirectory()) {
            Log.err("Assemble data path is not a directory, run ambl.data.AData.fixDataPath() in your console to attempt fixing");
            canFixDataPath = true;
            AModules.libraries = false;
            AModules.palettes = false;
            AModules.config = false;
            AModules.extensions = false;
            return;
        }
        if(isNew) {
            libraries.mkdirs();
            palettes.mkdirs();
            extensions.mkdirs();
            config.mkdirs();
        } else {
            if(!libraries.exists()) libraries.mkdirs(); else if(!libraries.isDirectory()) {
                Log.err("Assemble libraries path did not resolve to a directory, run ambl.data.AData.fixLibsPath() in your console to attempt fixing");
                AModules.libraries = false;
            }
            if(!palettes.exists()) palettes.mkdirs(); else if(!palettes.isDirectory()) {
                Log.err("Assemble palettes path did not resolve to a directory, run ambl.data.AData.fixPalsPath() in your console to attempt fixing");
                AModules.palettes = false;
            }
            if(!extensions.exists()) extensions.mkdirs(); else if(!extensions.isDirectory()) {
                Log.err("Assemble extensions path did not resolve to a directory, run ambl.data.AData.fixExtsPath() in your console to attempt fixing");
                AModules.extensions = false;
            }
            if(!config.exists()) config.writeBytes(new byte[] {}); else if(Files.isRegularFile(config.file().toPath())) {
                Log.err("Assemble config path did not resolve to a file, run ambl.data.AData.fixConfigPath() in your console to attempt fixing");
                AModules.config = false;
            }
        }
    }

    public Fi file() {
        return dataDirectory;
    }

    public void clearAssembleData() {
        if(dataDirectory.exists() || dataDirectory.isDirectory()) dataDirectory.emptyDirectory();
    }

    public void fixDataPath() {
        if(!canFixDataPath) return;
        try {
            Files.delete(dataDirectory.file().toPath());
            libraries.mkdirs();
            palettes.mkdirs();
            config.mkdirs();
        } catch(IOException err) {
            Log.err(err);
        }
        canFixDataPath = false;
    }

    public void fixLibsPath() {
        if(!canFixLibsPath) return;
        try {
            Files.delete(libraries.file().toPath());
            libraries.mkdirs();
        } catch(IOException err) {
            Log.err(err);
        }
    }

    public void fixPalsPath() {
        if(!canFixPalsPath) return;
        try {
            Files.delete(palettes.file().toPath());
            palettes.mkdirs();
        } catch(IOException err) {
            Log.err(err);
        }
    }

    public void fixExtsPath() {
        if(!canFixExtsPath) return;
        try {
            Files.delete(extensions.file().toPath());
            extensions.mkdirs();
        } catch(IOException err) {
            Log.err(err);
        }
    }

    public void fixConfigPath() {
        if(!canFixLibsPath) return;
        try {
            Files.delete(config.file().toPath());
            config.writeBytes(new byte[] {});
        } catch(IOException err) {
            Log.err(err);
        }
    }
}