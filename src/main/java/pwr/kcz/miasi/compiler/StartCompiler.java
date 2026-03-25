package pwr.kcz.miasi.compiler;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.stringtemplate.v4.ST;
import org.stringtemplate.v4.STGroup;
import org.stringtemplate.v4.STGroupFile;
import pwr.kcz.miasi.grammar.compLexer;
import pwr.kcz.miasi.grammar.compParser;
import pwr.kcz.miasi.grammar.firstLexer;
import pwr.kcz.miasi.grammar.firstParser;

import java.io.FileWriter;
import java.io.IOException;

public class StartCompiler {
    public static void main(String[] args) {
        CharStream inp = null;

        try {
            inp = CharStreams.fromFileName("we.first");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
//        CharStream inp = CharStreams.fromString("1\n2+3+4","wejście");
        compLexer lex = new compLexer(inp);
        CommonTokenStream tokens = new CommonTokenStream(lex);
        compParser par = new compParser(tokens);

        ParseTree tree = par.prog();

        //st group
//        STGroup.trackCreationEvents = true;
        STGroup group = new STGroupFile("src/main/java/pwr/kcz/miasi/compiler/register.stg");

        EmitVisitor em = new EmitVisitor(group);

        ST res = em.visit(tree);

        System.out.println(res.render());
        try {
            var wr = new FileWriter("wy.asm");
            wr.write(res.render());
            wr.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
//        res.inspect();
    }
}
