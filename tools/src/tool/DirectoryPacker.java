package tool;

import java.io.File;
import java.io.UncheckedIOException;
import java.io.IOException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// a standalone image packer which uses arc's .aatls format and my custom architecture
public class DirectoryPacker {
    private File rootDir;
    private File outputDir;

    private boolean silent;

    public DirectoryPacker(File rootDir, File outputDir) {
        if(rootDir == null) throw new NullPointerException("Provided root must not be null!");
        if(outputDir == null) throw new NullPointerException("Provided output must not be null!");
        if(!rootDir.isDirectory()) throw new IllegalArgumentException("Provided root must be a directory!");
        if(!outputDir.isDirectory()) throw new IllegalArgumentException("Provided output must be a directory!");
        this.rootDir = rootDir;
        this.outputDir = outputDir;
    }

    public void setSilent(boolean s) {
        silent = s;
    }

    public void pack() {
        {
            List<File> targets = new ArrayList<>();
            targets.clear();
            {
                File[] rootDirSubdirs = rootDir.listFiles();
                if(rootDirSubdirs == null) throw new UncheckedIOException(new IOException("Unable to list contents in directory: " + rootDir.getAbsolutePath()));
                targets.addAll(Arrays.asList(rootDirSubdirs));
            }
            if(!silent) {
                System.out.println("Found " + targets.size() + " entries in " + rootDir.getName());
                int b = targets.size();
                targets.removeIf(t -> !t.isDirectory());
                System.out.println("Excluded " + (b - targets.size()) + " non directories from packing");
            } else targets.removeIf(t -> !t.isDirectory());
        }
    }

    private static class Uimage {
        private String name;
        private int width, height;
    }
}