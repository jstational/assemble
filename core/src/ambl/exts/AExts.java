package ambl.exts;

import arc.struct.Seq;
import arc.struct.ObjectMap;
import arc.files.Fi;

import ambl.data.AData;

public class AExts {
    public Seq<AExt> exts;

    public AExts() {}

    public static class AExt {
        private String name;
        private boolean enabled;

        public AExt() {}
    }
}