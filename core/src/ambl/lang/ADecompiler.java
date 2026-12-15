package ambl.lang;

public class ADecompiler {
    private final String src;
    private final int srclen;

    public ADecompiler(String src) {
        this.src = src;
        this.srclen = src.length();
    }

    public String decompile() {
        return "";
    }
}
