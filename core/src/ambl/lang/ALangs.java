package ambl.lang;

import arc.struct.IntSeq;

public class ALangs {
    public ALangs() {}

    public boolean isLogicSugar(String src) {
        return false;
    }

    public boolean isMlog(String src) {
        return false;
    }

    public boolean isAssertions(String src) {
        return false;
    }

    public boolean isAssemble(String src) {
        return src.startsWith("#ambl");
    }

    public enum langs {
        logicSugar, mlog, assertions, assemble;
    }
}