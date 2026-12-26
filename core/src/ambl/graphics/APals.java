package ambl.graphics;

import arc.graphics.*;
import arc.files.Fi;
import arc.util.serialization.*;

import ambl.data.AData;
import ambl.AssembleMod;

public class APals {
    private String desc, name, displayName;

    private APal pal;

    public APals() {}

    public Color getColorByName(String name) {
        if(name == null) return Color.black;
        if(AModules.palsEnabled) {
            return switch(name) {
                case "uiLighter" -> pal.uiLighter;
                case "uiLight" -> pal.uiLight;
                case "ui" -> pal.ui;
                case "uiDark" -> pal.uiDark;
                case "uiDarker" -> pal.uiDarker;

                case "modified" -> pal.modified;
                case "deleted" -> pal.deleted;
                case "added" -> pal.added;

                case "type" -> pal.type;
                case "callable" -> pal.callable;
                case "var" -> pal.var;
                case "comment" -> pal.comment;
                case "number" -> pal.number;
                case "string" -> pal.string;
                case "special" -> pal.special;

                case "depth1" -> pal.depth1;
                case "depth2" -> pal.depth2;
                case "depth3" -> pal.depth3;

                default -> Color.black;
            };
        } else return null;
    }

    public APal getPalette() {
        return pal;
    }

    public void savePalette(Fi file) {}

    public void loadPaletteFile(String name) {
        if(name == null) return;
        loadPalette(AData.palettes.child(name));
    }

    public void loadPalette(Fi file) {
        if(file == null || !file.exists() || file.isDirectory()) return;
        loadPalette(file.asFile().readString());
    }

    public void loadPalette(String pal) {
        if(pal == null) return;
        loadPalette(new JsonReader().parse(pal));
    }

    public void loadPalette(JsonValue json) {}

    public static class APal {
        public String desc, name, displayName;
        public Color
        uiLighter,
        uiLight,
        ui,
        uiDark,
        uiDarker,

        modified,
        deleted,
        added,

        type,
        callable,
        var,
        comment,
        number,
        string,
        special,

        depth1,
        depth2,
        depth3;

        public void savePalette(Fi file) {}
    }
}