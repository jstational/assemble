package ambl.ext;

import arc.struct.Seq;
import arc.struct.ObjectMap;

public class AExts {
    public Seq<AExt> exts;

    public AExts() {}

    public static class AExt {
        private String name;
        private boolean enabled;

        public AExt() {}
    }
}