package com.example.cb2json.antlr4;// Generated from CobolData.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link CobolDataParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface CobolDataVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#cobolProgram}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCobolProgram(CobolDataParser.CobolProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#dataDivision}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDataDivision(CobolDataParser.DataDivisionContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#workingStorageSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWorkingStorageSection(CobolDataParser.WorkingStorageSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#fileSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFileSection(CobolDataParser.FileSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#linkageSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLinkageSection(CobolDataParser.LinkageSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#fileDescriptionEntry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFileDescriptionEntry(CobolDataParser.FileDescriptionEntryContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#recordDescriptionEntry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRecordDescriptionEntry(CobolDataParser.RecordDescriptionEntryContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#level_number}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLevel_number(CobolDataParser.Level_numberContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#pictureClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPictureClause(CobolDataParser.PictureClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#usageClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUsageClause(CobolDataParser.UsageClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#occursClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOccursClause(CobolDataParser.OccursClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#redefinesClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRedefinesClause(CobolDataParser.RedefinesClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#identifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifier(CobolDataParser.IdentifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#level88Entry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLevel88Entry(CobolDataParser.Level88EntryContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(CobolDataParser.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#valueClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValueClause(CobolDataParser.ValueClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#literalsList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteralsList(CobolDataParser.LiteralsListContext ctx);
	/**
	 * Visit a parse tree produced by {@link CobolDataParser#dataDescriptionEntry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDataDescriptionEntry(CobolDataParser.DataDescriptionEntryContext ctx);
}