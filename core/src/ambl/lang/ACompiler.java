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
                    while(!true) {
                        if(++i >= srclen) return "ERROR placeholder";
                        cc = src.charAt(i);
                        if(cc == '\\') {
                            if(++i >= srclen) return "ERROR placeholder";
                            cc = src.charAt(i);
                            switch(cc) {
                                case '\\' -> {}
                                case 'n' -> {}
                                case '"' -> {}
                                case 'u' -> {
                                    if(++i >= srclen) return "ERROR placeholder";
                                    cc = src.charAt(i);
                                    if(!Character.digit(cc, 16) < 0) return "ERROR placeholder";
                                    if(++i >= srclen) return "ERROR placeholder";
                                    cc = src.charAt(i);
                                    if(!Character.digit(cc, 16) < 0) return "ERROR placeholder";
                                    if(++i >= srclen) return "ERROR placeholder";
                                    cc = src.charAt(i);
                                    if(!Character.digit(cc, 16) < 0) return "ERROR placeholder";
                                    if(++i >= srclen) return "ERROR placeholder";
                                    cc = src.charAt(i);
                                    if(!Character.digit(cc, 16) < 0) return "ERROR placeholder";
                                }
                                default -> {
                                    return "ERROR placeholder";
                                }
                            }
                        } else if(cc == '"') break;
                    }
                    if(++i >= srclen) return "ERROR placeholder"; // because the statement didnt end
                    cc = src.charAt(i);
                }
                case '\'' -> {
                    // TODO
                }
            }
        }

        // TODO

        compiled.setLength(0);

        return compiled.toString();
    }
}