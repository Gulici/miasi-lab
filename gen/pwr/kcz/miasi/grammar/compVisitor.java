// Generated from /home/kcz/studia/miasi/antrl4_lab_maven/src/main/java/pwr/kcz/miasi/grammar/comp.g4 by ANTLR 4.13.2
package pwr.kcz.miasi.grammar;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link compParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface compVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link compParser#prog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProg(compParser.ProgContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expr_stat}
	 * labeled alternative in {@link compParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr_stat(compParser.Expr_statContext ctx);
	/**
	 * Visit a parse tree produced by the {@code if_stat}
	 * labeled alternative in {@link compParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIf_stat(compParser.If_statContext ctx);
	/**
	 * Visit a parse tree produced by the {@code print_stat}
	 * labeled alternative in {@link compParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrint_stat(compParser.Print_statContext ctx);
	/**
	 * Visit a parse tree produced by the {@code var_decl}
	 * labeled alternative in {@link compParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVar_decl(compParser.Var_declContext ctx);
	/**
	 * Visit a parse tree produced by the {@code block_single}
	 * labeled alternative in {@link compParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock_single(compParser.Block_singleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code block_real}
	 * labeled alternative in {@link compParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock_real(compParser.Block_realContext ctx);
	/**
	 * Visit a parse tree produced by the {@code int_tok}
	 * labeled alternative in {@link compParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInt_tok(compParser.Int_tokContext ctx);
	/**
	 * Visit a parse tree produced by the {@code id_tok}
	 * labeled alternative in {@link compParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitId_tok(compParser.Id_tokContext ctx);
	/**
	 * Visit a parse tree produced by the {@code pars}
	 * labeled alternative in {@link compParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPars(compParser.ParsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code binOp}
	 * labeled alternative in {@link compParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBinOp(compParser.BinOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code assign}
	 * labeled alternative in {@link compParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssign(compParser.AssignContext ctx);
}