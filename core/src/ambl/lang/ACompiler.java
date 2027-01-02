package ambl.lang;

import arc.struct.*;
import arc.func.Cons;

import ambl.AssembleMod;

public class ACompiler {
    private StringBuilder compiled = new StringBuilder();
    private int srclen;
    private char cc;
    private int i;

    public ACompiler() {}

    public String compile(String src) {
        compiled.setLength(0);
        srclen = src.length();
        i = 0;
        while(i <= srclen) {
            cc = src.charAt(i);
            switch(cc) {
                case '"' -> {
                    while(true) {
                        if(++i >= srclen) throw new AssembleCompilerException();
                        cc = src.charAt(i);
                        switch(cc) {
                            case '\n' -> {
                                throw new AssembleCompilerException();
                            }
                            case '\\' -> {
                                if(++i >= srclen) throw new AssembleCompilerException();
                                cc = src.charAt(i);
                                switch(cc) {
                                    case '\\' -> {}
                                    case 'n' -> {}
                                    case '"' -> {}
                                    case 'u' -> {
                                        if(++i >= srclen) throw new AssembleCompilerException();
                                        cc = src.charAt(i);
                                        if(Character.digit(cc, 16) < 0) throw new AssembleCompilerException();
                                        if(++i >= srclen) throw new AssembleCompilerException();
                                        cc = src.charAt(i);
                                        if(Character.digit(cc, 16) < 0) throw new AssembleCompilerException();
                                        if(++i >= srclen) throw new AssembleCompilerException();
                                        cc = src.charAt(i);
                                        if(Character.digit(cc, 16) < 0) throw new AssembleCompilerException();
                                        if(++i >= srclen) throw new AssembleCompilerException();
                                        cc = src.charAt(i);
                                        if(Character.digit(cc, 16) < 0) throw new AssembleCompilerException();
                                    }
                                    default -> {
                                        throw new AssembleCompilerException();
                                    }
                                }
                            }
                            case '\\' -> {
                                if(++i >= srclen) throw new AssembleCompilerException();
                                cc = src.charAt(i);
                                switch(cc) {
                                    case '\\' -> {}
                                    case 'n' -> {}
                                    case '"' -> {}
                                    case 'u' -> {
                                        if(++i >= srclen) throw new AssembleCompilerException();
                                        cc = src.charAt(i);
                                        if(Character.digit(cc, 16) < 0) throw new AssembleCompilerException();
                                        if(++i >= srclen) throw new AssembleCompilerException();
                                        cc = src.charAt(i);
                                        if(Character.digit(cc, 16) < 0) throw new AssembleCompilerException();
                                        if(++i >= srclen) throw new AssembleCompilerException();
                                        cc = src.charAt(i);
                                        if(Character.digit(cc, 16) < 0) throw new AssembleCompilerException();
                                        if(++i >= srclen) throw new AssembleCompilerException();
                                        cc = src.charAt(i);
                                        if(Character.digit(cc, 16) < 0) throw new AssembleCompilerException();
                                    }
                                    default -> {
                                        throw new AssembleCompilerException();
                                    }
                                }
                            }
                            case '"' -> break;
                        }
                    }
                    if(++i >= srclen) throw new AssembleCompilerException(); // because the statement didnt end
                    cc = src.charAt(i);
                }
                case '\'' -> {
                    if(++i >= srclen) throw new AssembleCompilerException();
                    cc = src.charAt(i);
                    switch(cc) {
                        case '\n' -> {
                            throw new AssembleCompilerException();
                        }
                        case '\\' -> {
                            if(++i >= srclen) throw new AssembleCompilerException();
                            cc = src.charAt(i);
                            switch(cc) {
                                case '\\' -> {}
                                case 'n' -> {}
                                case '"' -> {}
                                case 'u' -> {
                                    if(++i >= srclen) throw new AssembleCompilerException();
                                    cc = src.charAt(i);
                                    if(Character.digit(cc, 16) < 0) throw new AssembleCompilerException();
                                    if(++i >= srclen) throw new AssembleCompilerException();
                                    cc = src.charAt(i);
                                    if(Character.digit(cc, 16) < 0) throw new AssembleCompilerException();
                                    if(++i >= srclen) throw new AssembleCompilerException();
                                    cc = src.charAt(i);
                                    if(Character.digit(cc, 16) < 0) throw new AssembleCompilerException();
                                    if(++i >= srclen) throw new AssembleCompilerException();
                                    cc = src.charAt(i);
                                    if(Character.digit(cc, 16) < 0) throw new AssembleCompilerException();
                                }
                                default -> {
                                    throw new AssembleCompilerException();
                                }
                            }
                        }
                        case '\'' -> {
                            throw new AssembleCompilerException();
                        }
                    }
                }
            }
        }

        // TODO

        compiled.setLength(0);

        return compiled.toString();
    }

    public static class AssembleCompilerException extends RuntimeException {
        public AssembleCompilerException(String m) {
            super(m);
        }

        public AssembleCompilerException(String m, Throwable c) {
            super(m, c);
        }

        public AssembleCompilerException() {
            super("placeholder");
        }
    }
}