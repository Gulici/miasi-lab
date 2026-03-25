// Generated from /home/kcz/studia/miasi/antrl4_lab_maven/src/main/java/pwr/kcz/miasi/grammar/lab03.g4 by ANTLR 4.13.2
package pwr.kcz.miasi.grammar;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link lab03Parser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface lab03Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link lab03Parser#prog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProg(lab03Parser.ProgContext ctx);
	/**
	 * Visit a parse tree produced by {@link lab03Parser#func_def}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunc_def(lab03Parser.Func_defContext ctx);
	/**
	 * Visit a parse tree produced by {@link lab03Parser#func_call}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunc_call(lab03Parser.Func_callContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expr_stat}
	 * labeled alternative in {@link lab03Parser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr_stat(lab03Parser.Expr_statContext ctx);
	/**
	 * Visit a parse tree produced by the {@code if_stat}
	 * labeled alternative in {@link lab03Parser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIf_stat(lab03Parser.If_statContext ctx);
	/**
	 * Visit a parse tree produced by the {@code print_stat}
	 * labeled alternative in {@link lab03Parser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrint_stat(lab03Parser.Print_statContext ctx);
	/**
	 * Visit a parse tree produced by the {@code decl_stat}
	 * labeled alternative in {@link lab03Parser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecl_stat(lab03Parser.Decl_statContext ctx);
	/**
	 * Visit a parse tree produced by the {@code block_single}
	 * labeled alternative in {@link lab03Parser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock_single(lab03Parser.Block_singleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code block_real}
	 * labeled alternative in {@link lab03Parser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock_real(lab03Parser.Block_realContext ctx);
	/**
	 * Visit a parse tree produced by the {@code int_tok}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInt_tok(lab03Parser.Int_tokContext ctx);
	/**
	 * Visit a parse tree produced by the {@code id_tok}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitId_tok(lab03Parser.Id_tokContext ctx);
	/**
	 * Visit a parse tree produced by the {@code pars}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPars(lab03Parser.ParsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code fun_call_expr}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFun_call_expr(lab03Parser.Fun_call_exprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code binOp}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBinOp(lab03Parser.BinOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code assign}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssign(lab03Parser.AssignContext ctx);
}