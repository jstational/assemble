package ambl;

import ambl.libs.ALibs;
import ambl.libs.ALibEditorDialog;
import ambl.data.AConfig;
import ambl.data.AData;
import ambl.lang.ALangs;
import ambl.lang.AEncoding;
import ambl.lang.ACompiler;
import ambl.graphics.APals;
import ambl.graphics.APalEditorDialog;
import ambl.exts.AExts;
import ambl.exts.AExtEditorDialog;

public final class AModules {
    public static ALibs libs = new ALibs();
    public static AExts exts = new AExts();

    public static AConfig config = new AConfig();
    public static AData data = new AData();

    public static APals pal = new APals();

    public static ALangs langs = new ALangs();
    public static ACompiler mainCompiler = new ACompiler();
    public static AEncoding mainEncoding = new AEncoding();

    public static ALibEditorDialog libEditor = new ALibEditorDialog();

    public static boolean libraries = true;
    public static boolean palettes = true;
    public static boolean config = true;
    public static boolean extensions = true;

    private AModules() {}
}