package ambl.lang;

public class Decompiler {
    private final String src;
    private final int srclen;

    public Decompiler(String src) {
        this.src = src;
        this.srclen = src.length();
    }

    public String decompile() {
        return "";
    }
}
