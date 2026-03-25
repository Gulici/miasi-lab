package pwr.kcz.miasi.compiler;

import org.antlr.v4.runtime.tree.TerminalNode;
import org.stringtemplate.v4.ST;
import org.stringtemplate.v4.STGroup;
import pwr.kcz.miasi.grammar.compBaseVisitor;
import pwr.kcz.miasi.grammar.compParser;
import pwr.kcz.miasi.grammar.firstParser;

public class EmitVisitor extends compBaseVisitor<ST> {
    private final STGroup stGroup;

    public EmitVisitor(STGroup group) {
        super();
        this.stGroup = group;
    }

    @Override
    protected ST defaultResult() {
        return stGroup.getInstanceOf("deflt");
    }

    @Override
    protected ST aggregateResult(ST aggregate, ST nextResult) {
        if(nextResult!=null)
            aggregate.add("elem",nextResult);
        return aggregate;
    }


    @Override
    public ST visitTerminal(TerminalNode node) {
        return new ST("Terminal node:<n>").add("n",node.getText());
    }

    @Override
    public ST visitInt_tok(compParser.Int_tokContext ctx) {
        ST st = stGroup.getInstanceOf("int");
        st.add("i",ctx.INT().getText());
        return st;
    }

    @Override
    public ST visitId_tok(compParser.Id_tokContext ctx) {
        ST st = stGroup.getInstanceOf("load");
        st.add("id",ctx.ID().getText());
        return st;
    }

    @Override
    public ST visitVar_decl(compParser.Var_declContext ctx) {
        ST st = stGroup.getInstanceOf("dek");
        st.add("n",ctx.ID().getText());
        return st;
    }

    @Override
    public ST visitAssign(compParser.AssignContext ctx) {
        ST st = stGroup.getInstanceOf("assign");
        st.add("id",ctx.ID().getText());
        st.add("expr", visit(ctx.expr()));
        return st;
    }

    @Override
    public ST visitBinOp(compParser.BinOpContext ctx) {
        String op = ctx.op.getText();
        ST st = switch (op) {
            case "+" -> stGroup.getInstanceOf("add");
            case "-" -> stGroup.getInstanceOf("sub");
            case "*" -> stGroup.getInstanceOf("mul");
            case "/" -> stGroup.getInstanceOf("div");
            default -> throw new RuntimeException("Unknown operator: " + op);
        };
        return st.add("p1", visit(ctx.l)).add("p2", visit(ctx.r));
    }
}
