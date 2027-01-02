package ambl;

import arc.scene.ui.*;
import arc.struct.Seq;
import arc.scene.style.*;
import arc.Core;
import arc.files.Fi;
import arc.util.Log;
import arc.Events;

import mindustry.Vars;
import mindustry.ui.dialogs.*;
import mindustry.mod.Mods;
import mindustry.game.EventType;
import mindustry.mod.Mod;

import ambl.logic.ADialog;

public final class AssembleMod extends Mod {
    public static final int version = getVersion();
    private static final Seq<String> incompatibleMods = Seq.with("LogicSugar");

    private static int getVersion() {
        try {
            Mods.LoadedMod mod = Vars.mods.getMod("ambl_logic");
            if(mod == null) {
                Log.err("Vars.mods.getMod(\"ambl_logic\") returned null, that shouldnt happen! assemble version has defaulted to -1");
                return -1;
            }
            return Integer.parseInt(mod.meta.version);
        } catch(Exception e) {
            Log.err(e);
            Log.err("Failed to get assemble version, version has defaulted to -1");
            return -1;
        }
    }

    @Override
    public void init() {
        Events.on(() -> AModules.onClientLoad.run(), EventType.ClientLoadEvent.class);

        if(Vars.headless) {
            Log.err("Assemble wont initialize, currently on a headless device");
            return;
        }

        for(String curmod : incompatibleMods) if(Vars.mods.getMod(curmod) != null) {
            Log.err("Assemble wont initialize, incompatible mods are active. See list of incompatible mods in settings");
            AModules.libsEnabled = false;
            AModules.palsEnabled = false;
            AModules.configEnabled = false;
            AModules.extsEnabled = false;
            return;
        }

        Vars.ui.logic = new ADialog();

        Events.on(() -> AModules.onClientLoadIfAssembleCanInit.run(), EventType.ClientLoadEvent.class);
    }
}