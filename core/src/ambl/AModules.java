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
import ambl.mlogdevtools.MdtIntegration;

public final class AModules {
    public static ALibs libs = new ALibs();
    public static AExts exts = new AExts();

    public static AConfig config = new AConfig();
    public static AData data = new AData();

    public static APals pals = new APals();

    public static ALangs langs = new ALangs();
    public static ACompiler mainCompiler = new ACompiler();
    public static ADecompiler mainDecompiler = new ADecompiler();

    public static ALibEditorDialog libEditor = new ALibEditorDialog();

    public static MdtIntegration mdtIntegration = new MdtIntegration();

    public static boolean libsEnabled = true;
    public static boolean palsEnabled = true;
    public static boolean configEnabled = true;
    public static boolean extsEnabled = true;

    private AModules() {}
}