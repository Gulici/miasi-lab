package pwr.kcz.miasi.interpreter;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;
import pwr.kcz.miasi.SymbolTable.GlobalSymbols;
import pwr.kcz.miasi.SymbolTable.LocalSymbols;
import pwr.kcz.miasi.grammar.firstLexer;
import pwr.kcz.miasi.grammar.firstParser;

import java.io.IOException;

public class Start {
    public static void main(String[] args) {
        CharStream inp = null;
        try {
            inp = CharStreams.fromFileName("we.first");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
//        CharStream inp = CharStreams.fromString("1+2*3-(4+5)","wejście");
//        CharStream inp = CharStreams.fromStream(System.in);

        firstLexer lex = new firstLexer(inp);
        CommonTokenStream tokens = new CommonTokenStream(lex);
        firstParser par = new firstParser(tokens);

        ParseTree tree = par.prog();

        GlobalSymbols<Integer> globalSymbols = new GlobalSymbols<>();
        LocalSymbols<Integer> localSymbols = new LocalSymbols<>();

        CalculateVisitor v = new CalculateVisitor(inp,tokens, globalSymbols, localSymbols);
        Integer res = v.visit(tree);
//        System.out.printf("Wynik: %d\n", res);
    }
}
