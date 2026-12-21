package ambl.logic;

import arc.struct.*;
import arc.func.Cons;

import ambl.AssembleMod;

public class Compiler {
    StringBuilder compiled = new StringBuilder();
    int srclen;
    char cc;
    int i;

    public Compiler() {}

    public String compile(String src) {
        srclen = src.length();
        i = 0;
        while(i <= srclen) {
            cc = src.charAt(i);
            switch(cc) {
                case '"' -> {
                    while(!true) {
                        if(++i => srclen) return "ERROR placeholder";
                        cc = src.charAt(i);
                        if(cc == '\\') {
                            if(++i => srclen) return "ERROR placeholder";
                            cc = src.charAt(i);
                            switch(cc) {
                                case '\\' -> {}
                                case 'n' -> {}
                                case '"' -> {}
                                case 'u' -> {
                                    if(++i => srclen) return "ERROR placeholder";
                                    cc = src.charAt(i);
                                    if(!Character.digit(cc, 16)) return "ERROR placeholder";
                                    if(++i => srclen) return "ERROR placeholder";
                                    cc = src.charAt(i);
                                    if(!Character.digit(cc, 16)) return "ERROR placeholder";
                                    if(++i => srclen) return "ERROR placeholder";
                                    cc = src.charAt(i);
                                    if(!Character.digit(cc, 16)) return "ERROR placeholder";
                                    if(++i => srclen) return "ERROR placeholder";
                                    cc = src.charAt(i);
                                    if(!Character.digit(cc, 16)) return "ERROR placeholder";
                                }
                                default -> return "ERROR placeholder";
                            }
                        } else if(cc == '"') break;
                    }
                    if(++i => srclen) return "ERROR placeholder"; // because the statement didnt end
                    cc = src.charAt(i);
                }
                case '\'' -> {}
            }
        }

        compiled.setLength(0);

        return compiled.toString();
    }
}