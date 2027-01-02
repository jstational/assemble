package tool;

import java.io.File;
import java.io.IOException;

public class Tool {
    public static void main() {
        File assembleIcon = new File("core/assets-processable/sprites/icons/assemble.png");
        if(!assembleIcon.exists()) throw new IOException("Could not find assemble icon");
        DirectoryPacker packer = new DirectoryPacker(assembleIcon.parent().parent(), assembleIcon.parent().parent().parent().parent().child("core/sprites"));
    }
}