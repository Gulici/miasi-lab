package pwr.kcz.miasi.interpreter;

import pwr.kcz.miasi.SymbolTable.GlobalSymbols;
import pwr.kcz.miasi.SymbolTable.LocalSymbols;
import pwr.kcz.miasi.grammar.*;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.misc.Interval;

import java.util.*;

public class CalculateVisitor extends firstBaseVisitor<Integer> {
    private TokenStream tokStream = null;
    private CharStream input=null;
    private GlobalSymbols<Integer> globalSymbols = null;
    private LocalSymbols<Integer> localSymbols = null;

    private Map<String, firstParser.Func_defContext> functions = new HashMap<>();

    public CalculateVisitor(CharStream inp) {
        super();
        this.input = inp;
    }

    public CalculateVisitor(TokenStream tok) {
        super();
        this.tokStream = tok;
    }
    public CalculateVisitor(CharStream inp, TokenStream tok, GlobalSymbols<Integer> gs,
                            LocalSymbols<Integer> ls) {
        super();
        this.input = inp;
        this.tokStream = tok;
        this.globalSymbols = gs;
        this.localSymbols = ls;
    }
    private String getText(ParserRuleContext ctx) {
        int a = ctx.start.getStartIndex();
        int b = ctx.stop.getStopIndex();
        if(input==null) throw new RuntimeException("Input stream undefined");
        return input.getText(new Interval(a,b));
    }
    @Override
    public Integer visitIf_stat(firstParser.If_statContext ctx) {
        Integer result = 0;
        if (visit(ctx.cond)!=0) {
            result = visit(ctx.then);
        }
        else {
            if(ctx.else_ != null)
                result = visit(ctx.else_);
        }
        return result;
    }

    @Override
    public Integer visitPrint_stat(firstParser.Print_statContext ctx) {
        var st = ctx.expr();
        var result = visit(st);
        System.out.printf("|%s=%d|\n", st.getText(), result); //nie drukuje ukrytych ani pominiętych spacji
//        System.out.printf("|%s=%d|\n", getText(st),  result); //drukuje wszystkie spacje
//        System.out.printf("|%s=%d|\n", tokStream.getText(st),  result); //drukuje spacje z ukrytego kanału, ale nie ->skip
        return result;
    }

    @Override
    public Integer visitInt_tok(firstParser.Int_tokContext ctx) {
        return Integer.valueOf(ctx.INT().getText());
    }

    @Override
    public Integer visitId_tok(firstParser.Id_tokContext ctx) {
        Integer val = globalSymbols.getSymbol(ctx.ID().getText());
        if (val == null) {
            throw new RuntimeException("Invalid ID: " + ctx.ID().getText());
        }
        else return val;
    }

    @Override
    public Integer visitPars(firstParser.ParsContext ctx) {
        return visit(ctx.expr());
    }

    @Override
    public Integer visitBinOp(firstParser.BinOpContext ctx) {
        Integer result=0;
        switch (ctx.op.getType()) {
            case firstLexer.ADD:
                result = visit(ctx.l) + visit(ctx.r);
                break;
            case firstLexer.SUB:
                result = visit(ctx.l) - visit(ctx.r);
                break;
            case firstLexer.MUL:
                result = visit(ctx.l) * visit(ctx.r);
                break;
            case firstLexer.DIV:
                try {
                    result = visit(ctx.l) / visit(ctx.r);
                } catch (Exception e) {
                    System.err.println("Div by zero");
                    throw new ArithmeticException();
                }
        }
        return result;
    }



    @Override
    public Integer visitAssign(firstParser.AssignContext ctx) {
        String name = ctx.ID().getText();
        Integer value = visit(ctx.expr());

        if(!globalSymbols.hasSymbol(name)) {
            globalSymbols.newSymbol(name);
        }

        globalSymbols.setSymbol(name, value);

        return super.visitAssign(ctx);
    }

    @Override
    public Integer visitFunc_def(firstParser.Func_defContext ctx) {
        var name = ctx.name.getText();

        if (functions.containsKey(name)) {
            throw new RuntimeException("Function already defined: " + name);
        }

        functions.put(name, ctx);

        return 0;
    }

    @Override
    public Integer visitFun_call_expr(firstParser.Fun_call_exprContext ctx) {
        String name = ctx.func_call().name.getText();
        List<Integer> args = new ArrayList<>();
        for (var e : ctx.func_call().arg) {
            args.add(visit(e));
        }

        if (name.equals("random")) {
            return new Random().nextInt();
        }

        if (name.equals("print")) {
            System.out.println(args.get(0));
            return 0;
        }

        return callUserFunction(name, args);
    }

    private Integer callUserFunction(String name, List<Integer> args) {
        var func = functions.get(name);

        if (func == null) {
            throw new RuntimeException("Unknown function: " + name);
        }

        localSymbols.enterScope();

        localSymbols.leaveScope();

        return null;
    }
}
