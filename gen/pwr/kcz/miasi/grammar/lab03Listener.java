// Generated from /home/kcz/studia/miasi/antrl4_lab_maven/src/main/java/pwr/kcz/miasi/grammar/lab03.g4 by ANTLR 4.13.2
package pwr.kcz.miasi.grammar;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link lab03Parser}.
 */
public interface lab03Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link lab03Parser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(lab03Parser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link lab03Parser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(lab03Parser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by {@link lab03Parser#func_def}.
	 * @param ctx the parse tree
	 */
	void enterFunc_def(lab03Parser.Func_defContext ctx);
	/**
	 * Exit a parse tree produced by {@link lab03Parser#func_def}.
	 * @param ctx the parse tree
	 */
	void exitFunc_def(lab03Parser.Func_defContext ctx);
	/**
	 * Enter a parse tree produced by {@link lab03Parser#func_call}.
	 * @param ctx the parse tree
	 */
	void enterFunc_call(lab03Parser.Func_callContext ctx);
	/**
	 * Exit a parse tree produced by {@link lab03Parser#func_call}.
	 * @param ctx the parse tree
	 */
	void exitFunc_call(lab03Parser.Func_callContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expr_stat}
	 * labeled alternative in {@link lab03Parser#stat}.
	 * @param ctx the parse tree
	 */
	void enterExpr_stat(lab03Parser.Expr_statContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expr_stat}
	 * labeled alternative in {@link lab03Parser#stat}.
	 * @param ctx the parse tree
	 */
	void exitExpr_stat(lab03Parser.Expr_statContext ctx);
	/**
	 * Enter a parse tree produced by the {@code if_stat}
	 * labeled alternative in {@link lab03Parser#stat}.
	 * @param ctx the parse tree
	 */
	void enterIf_stat(lab03Parser.If_statContext ctx);
	/**
	 * Exit a parse tree produced by the {@code if_stat}
	 * labeled alternative in {@link lab03Parser#stat}.
	 * @param ctx the parse tree
	 */
	void exitIf_stat(lab03Parser.If_statContext ctx);
	/**
	 * Enter a parse tree produced by the {@code print_stat}
	 * labeled alternative in {@link lab03Parser#stat}.
	 * @param ctx the parse tree
	 */
	void enterPrint_stat(lab03Parser.Print_statContext ctx);
	/**
	 * Exit a parse tree produced by the {@code print_stat}
	 * labeled alternative in {@link lab03Parser#stat}.
	 * @param ctx the parse tree
	 */
	void exitPrint_stat(lab03Parser.Print_statContext ctx);
	/**
	 * Enter a parse tree produced by the {@code decl_stat}
	 * labeled alternative in {@link lab03Parser#stat}.
	 * @param ctx the parse tree
	 */
	void enterDecl_stat(lab03Parser.Decl_statContext ctx);
	/**
	 * Exit a parse tree produced by the {@code decl_stat}
	 * labeled alternative in {@link lab03Parser#stat}.
	 * @param ctx the parse tree
	 */
	void exitDecl_stat(lab03Parser.Decl_statContext ctx);
	/**
	 * Enter a parse tree produced by the {@code block_single}
	 * labeled alternative in {@link lab03Parser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock_single(lab03Parser.Block_singleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code block_single}
	 * labeled alternative in {@link lab03Parser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock_single(lab03Parser.Block_singleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code block_real}
	 * labeled alternative in {@link lab03Parser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock_real(lab03Parser.Block_realContext ctx);
	/**
	 * Exit a parse tree produced by the {@code block_real}
	 * labeled alternative in {@link lab03Parser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock_real(lab03Parser.Block_realContext ctx);
	/**
	 * Enter a parse tree produced by the {@code int_tok}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterInt_tok(lab03Parser.Int_tokContext ctx);
	/**
	 * Exit a parse tree produced by the {@code int_tok}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitInt_tok(lab03Parser.Int_tokContext ctx);
	/**
	 * Enter a parse tree produced by the {@code id_tok}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterId_tok(lab03Parser.Id_tokContext ctx);
	/**
	 * Exit a parse tree produced by the {@code id_tok}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitId_tok(lab03Parser.Id_tokContext ctx);
	/**
	 * Enter a parse tree produced by the {@code pars}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterPars(lab03Parser.ParsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code pars}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitPars(lab03Parser.ParsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code fun_call_expr}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterFun_call_expr(lab03Parser.Fun_call_exprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code fun_call_expr}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitFun_call_expr(lab03Parser.Fun_call_exprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code binOp}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterBinOp(lab03Parser.BinOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code binOp}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitBinOp(lab03Parser.BinOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code assign}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterAssign(lab03Parser.AssignContext ctx);
	/**
	 * Exit a parse tree produced by the {@code assign}
	 * labeled alternative in {@link lab03Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitAssign(lab03Parser.AssignContext ctx);
}