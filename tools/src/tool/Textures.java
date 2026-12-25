package tool;

import java.io.File;

public class Textures {
    public static void run() {
        File core = new File("core/assets-processable/sprites/sprites1/assemble.png").getAbsoluteFile().getParentFile().getParentFile().getParentFile().getParentFile();
        DirectoryPacker packer = new DirectoryPacker(core.child("assets-processable/sprites"), core.child("core/assets/sprites"));
        packer.pack();
    }
}