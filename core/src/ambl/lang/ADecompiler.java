package ambl.lang;

public class ADecompiler {
    private StringBuilder out = new StringBuilder();
    private int line;
    private String curline = "";

    public ADecompiler() {}

    public String decompile(String src) {
        out.setLength(0);
        return out.toString();
    }
}
