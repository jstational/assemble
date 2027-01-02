package ambl.data;

import java.nio.file.Files;
import java.io.IOException;

import arc.files.Fi;
import arc.util.Log;

import mindustry.Vars;

import ambl.AModules;

public class AData {
    public Fi data;
    public Fi libs;
    public Fi pals;
    public Fi config;
    public Fi exts;

    protected boolean canFixDataPath = false;
    protected boolean canFixLibsPath = false;
    protected boolean canFixPalsPath = false;
    protected boolean canFixConfigPath = false;
    protected boolean canFixExtsPath = false;

    public AData() {
        boolean isNew = false;

        data = Vars.dataDirectory.child("assemble_persistent_data");
        libs = data.child("libraries");
        exts = data.child("extensions");
        pals = data.child("palettes");
        config = data.child("config.bin");

        if(!data.exists()) {
            data.mkdirs();
            isNew = true;
        } else if(!data.isDirectory()) {
            Log.err("Assemble data path is not a directory, run ambl.data.AData.fixDataPath() in your console to attempt fixing");
            canFixDataPath = true;
            AModules.libsEnabled = false;
            AModules.palsEnabled = false;
            AModules.configEnabled = false;
            AModules.extsEnabled = false;
            return;
        }
        if(isNew) {
            libs.mkdirs();
            pals.mkdirs();
            exts.mkdirs();
            config.mkdirs();
        } else {
            if(!libs.exists()) libs.mkdirs(); else if(!libs.isDirectory()) {
                Log.err("Assemble libraries path did not resolve to a directory, run ambl.data.AData.fixLibsPath() in your console to attempt fixing");
                AModules.libsEnabled = false;
            }
            if(!pals.exists()) pals.mkdirs(); else if(!pals.isDirectory()) {
                Log.err("Assemble palettes path did not resolve to a directory, run ambl.data.AData.fixPalsPath() in your console to attempt fixing");
                AModules.palsEnabled = false;
            }
            if(!exts.exists()) exts.mkdirs(); else if(!exts.isDirectory()) {
                Log.err("Assemble extensions path did not resolve to a directory, run ambl.data.AData.fixExtsPath() in your console to attempt fixing");
                AModules.extsEnabled = false;
            }
            if(!config.exists()) config.writeBytes(new byte[] {}); else if(Files.isRegularFile(config.file().toPath())) {
                Log.err("Assemble config path did not resolve to a file, run ambl.data.AData.fixConfigPath() in your console to attempt fixing");
                AModules.configEnabled = false;
            }
        }
    }

    public void clearAssembleData() {
        if(data.exists() || data.isDirectory()) data.emptyDirectory();
    }

    public void fixDataPath() {
        if(!canFixDataPath) return;
        try {
            Files.delete(data.file().toPath());
            libs.mkdirs();
            pals.mkdirs();
            config.mkdirs();
        } catch(IOException err) {
            Log.err(err);
        }
        canFixDataPath = false;
    }

    public void fixLibsPath() {
        if(!canFixLibsPath) return;
        try {
            Files.delete(libs.file().toPath());
            libs.mkdirs();
        } catch(IOException err) {
            Log.err(err);
        }
    }

    public void fixPalsPath() {
        if(!canFixPalsPath) return;
        try {
            Files.delete(pals.file().toPath());
            pals.mkdirs();
        } catch(IOException err) {
            Log.err(err);
        }
    }

    public void fixExtsPath() {
        if(!canFixExtsPath) return;
        try {
            Files.delete(exts.file().toPath());
            exts.mkdirs();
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