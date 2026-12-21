package ambl.graphics;

import arc.graphics.*;
import arc.files.Fi;
import arc.util.serialization.*;

import ambl.data.ADataManager;
import ambl.AssembleMod;

public final class APalManager {
    private static String desc, name, displayName;

    private static APal pal;

    public static void init() {}

    /**
     * @return The color in the loaded palette associated with this name, else black
     */
    public static Color getColorByName(String name) {
        if(name == null) return Color.black;
        if(AssembleMod.palettes) {
            return switch(name) {
                case "uiLighter" -> pal.uiLighter;
                case "uiLight" -> pal.uiLight;
                case "ui" -> pal.ui;
                case "uiDark" -> pal.uiDark;
                case "uiDarker" -> pal.uiDarker;
                case "uiDarkest" -> pal.uiDarkest;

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
            }
        }
        return switch(name) {
            case "uiLighter" -> Color.white;
            case "uiLight" -> Color.lightGray;
            case "ui" -> Color.gray;
            case "uiDark" -> Color.darkGray;
            case "uiDarker" -> Color.darkGray;
            case "uiDarkest" -> Color.black;

            case "modified" -> Color.blue;
            case "deleted" -> Color.red;
            case "added" -> Color.green;

            case "type" -> Color.yellow;
            case "callable" -> Color.magenta;
            case "var" -> Color.goldenrod;
            case "comment" -> Color.forest;
            case "number" -> Color.acid;
            case "string" -> Color.teal;

            case "depth1" -> Color.salmon;
            case "depth2" -> Color.purple;
            case "depth3" -> Color.maroon;

            default -> Color.black;
        }
    }

    public static APal getPalette() {
        return pal;
    }

    public static void savePalette(Fi file) {}

    public static void loadPaletteFile(String name) {
        if(name == null) return;
        loadPalette(ADataDirs.palettes.child(name));
    }

    public static void loadPalette(Fi file) {
        if(file == null || !file.exists() || file.isDirectory()) return;
        loadPaletteString(asFile.readString());
    }

    public static void loadPalette(String pal) {
        if(pal == null) return;
        loadPaletteJson(new JsonReader().parse(pal));
    }

    public static void loadPalette(JsonValue json) {}

    public static class APal {
        public String desc, name, displayName;
        public Color
        uiLightest,
        uiLighter,
        uiLight,
        ui,
        uiDark,
        uiDarker,
        uiDarkest,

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