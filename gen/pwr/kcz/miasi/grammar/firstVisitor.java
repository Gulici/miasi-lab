// Generated from /home/kcz/studia/miasi/antrl4_lab_maven/src/main/java/pwr/kcz/miasi/grammar/first.g4 by ANTLR 4.13.2
package pwr.kcz.miasi.grammar;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link firstParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface firstVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link firstParser#prog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProg(firstParser.ProgContext ctx);
	/**
	 * Visit a parse tree produced by {@link firstParser#func_def}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunc_def(firstParser.Func_defContext ctx);
	/**
	 * Visit a parse tree produced by {@link firstParser#func_call}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunc_call(firstParser.Func_callContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expr_stat}
	 * labeled alternative in {@link firstParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr_stat(firstParser.Expr_statContext ctx);
	/**
	 * Visit a parse tree produced by the {@code if_stat}
	 * labeled alternative in {@link firstParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIf_stat(firstParser.If_statContext ctx);
	/**
	 * Visit a parse tree produced by the {@code print_stat}
	 * labeled alternative in {@link firstParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrint_stat(firstParser.Print_statContext ctx);
	/**
	 * Visit a parse tree produced by the {@code decl_stat}
	 * labeled alternative in {@link firstParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecl_stat(firstParser.Decl_statContext ctx);
	/**
	 * Visit a parse tree produced by the {@code block_single}
	 * labeled alternative in {@link firstParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock_single(firstParser.Block_singleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code block_real}
	 * labeled alternative in {@link firstParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock_real(firstParser.Block_realContext ctx);
	/**
	 * Visit a parse tree produced by the {@code int_tok}
	 * labeled alternative in {@link firstParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInt_tok(firstParser.Int_tokContext ctx);
	/**
	 * Visit a parse tree produced by the {@code id_tok}
	 * labeled alternative in {@link firstParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitId_tok(firstParser.Id_tokContext ctx);
	/**
	 * Visit a parse tree produced by the {@code pars}
	 * labeled alternative in {@link firstParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPars(firstParser.ParsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code fun_call_expr}
	 * labeled alternative in {@link firstParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFun_call_expr(firstParser.Fun_call_exprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code binOp}
	 * labeled alternative in {@link firstParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBinOp(firstParser.BinOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code assign}
	 * labeled alternative in {@link firstParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssign(firstParser.AssignContext ctx);
}