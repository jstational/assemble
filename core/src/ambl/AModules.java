package ambl;

import ambl.libs.ALibs;
import ambl.libs.ALibEditorDialog;
import ambl.data.AConfig;
import ambl.data.AData;
import ambl.lang.ALangs;
import ambl.lang.ADecompiler;
import ambl.lang.ACompiler;
import ambl.graphics.APals;
import ambl.graphics.APalEditorDialog;
import ambl.exts.AExts;
import ambl.exts.AExtEditorDialog;
// import ambl.mlogdevtools.MdtIntegration;

public final class AModules {
    public static Runnable onClientLoad = () -> {
        settings.addDefaultSettings();
        if(extsEnabled) settings.addExtSettings();
        if(palsEnabled) settings.addPalSettings();
        if(libsEnabled) settings.addLibSettings();
    }

    public static Runnable onClientLoadIfAssembleCanInit = () -> {
        Vars.ui.logic = new ADialog();
        AModules.settings.initAll();
    };

    public static ALibs libs = new ALibs();
    public static AExts exts = new AExts();

    public static AConfig config = new AConfig();
    public static AData data = new AData();
    public static ASettings settings = new ASettings();

    public static APals pals = new APals();

    public static ALangs langs = new ALangs();
    public static ACompiler mainCompiler = new ACompiler();
    public static ADecompiler mainDecompiler = new ADecompiler();

    public static ALibEditorDialog libEditor = new ALibEditorDialog(); // these will usually be false because some other mod decided to use "mindustry/assemble_persistent_data"
    public static AExtEditorDialog extEditor = new AExtEditorDialog();
    public static APalEditorDialog palEditor = new APalEditorDialog();

    // public static MdtIntegration mdtIntegration = new MdtIntegration();

    public static boolean libsEnabled = true;
    public static boolean palsEnabled = true;
    public static boolean configEnabled = true;
    public static boolean extsEnabled = true;

    private AModules() {}
}