package ambl.libs;

import arc.struct.Seq;

public class ALibs {
    protected Seq<ALib> libs;

    public ALibs() {}

    public static class ALib {
        private String name;
        private boolean enabled;

        public ALib() {}
    }
}