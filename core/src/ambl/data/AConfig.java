package ambl.data;

import java.io.IOException;

import arc.files.Fi;
import arc.util.serialization.*;
import arc.util.ArcRuntimeException;
import arc.struct.ObjectMap;
import arc.util.Timer;
import arc.util.Log;

import ambl.AModules;

public class AConfig {
    protected ObjectMap<String, String> config = new ObjectMap<>();
    protected Timer.Task currentTask;

    public AConfig() {}

    public Fi file() {
        return AData.config;
    }

    public void addConfig(String name, String val) {
        if(!AModules.config) return;
        currentTask.cancel();
        config.put(name, val);
        currentTask = Timer.schedule(() -> save());
    }

    public void removeConfig(String name) {
        if(!AModules.config) return;
        currentTask.cancel();
        config.remove(name);
        currentTask = Timer.schedule(() -> save());
    }

    protected void save() {
        try {
            // TODO
        } catch(IOException err) {
            Log.err("Failed to save assemble settings, run ambl.data.AData.fixConfigPath() to attempt fixing");
            Log.err(err);
            AModules.config = false;
        }
    }
}