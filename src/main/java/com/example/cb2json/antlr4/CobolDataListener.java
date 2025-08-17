package com.example.cb2json.antlr4;// Generated from CobolData.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CobolDataParser}.
 */
public interface CobolDataListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#cobolProgram}.
	 * @param ctx the parse tree
	 */
	void enterCobolProgram(CobolDataParser.CobolProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#cobolProgram}.
	 * @param ctx the parse tree
	 */
	void exitCobolProgram(CobolDataParser.CobolProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#dataDivision}.
	 * @param ctx the parse tree
	 */
	void enterDataDivision(CobolDataParser.DataDivisionContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#dataDivision}.
	 * @param ctx the parse tree
	 */
	void exitDataDivision(CobolDataParser.DataDivisionContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#workingStorageSection}.
	 * @param ctx the parse tree
	 */
	void enterWorkingStorageSection(CobolDataParser.WorkingStorageSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#workingStorageSection}.
	 * @param ctx the parse tree
	 */
	void exitWorkingStorageSection(CobolDataParser.WorkingStorageSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#fileSection}.
	 * @param ctx the parse tree
	 */
	void enterFileSection(CobolDataParser.FileSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#fileSection}.
	 * @param ctx the parse tree
	 */
	void exitFileSection(CobolDataParser.FileSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#linkageSection}.
	 * @param ctx the parse tree
	 */
	void enterLinkageSection(CobolDataParser.LinkageSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#linkageSection}.
	 * @param ctx the parse tree
	 */
	void exitLinkageSection(CobolDataParser.LinkageSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#fileDescriptionEntry}.
	 * @param ctx the parse tree
	 */
	void enterFileDescriptionEntry(CobolDataParser.FileDescriptionEntryContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#fileDescriptionEntry}.
	 * @param ctx the parse tree
	 */
	void exitFileDescriptionEntry(CobolDataParser.FileDescriptionEntryContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#recordDescriptionEntry}.
	 * @param ctx the parse tree
	 */
	void enterRecordDescriptionEntry(CobolDataParser.RecordDescriptionEntryContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#recordDescriptionEntry}.
	 * @param ctx the parse tree
	 */
	void exitRecordDescriptionEntry(CobolDataParser.RecordDescriptionEntryContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#level_number}.
	 * @param ctx the parse tree
	 */
	void enterLevel_number(CobolDataParser.Level_numberContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#level_number}.
	 * @param ctx the parse tree
	 */
	void exitLevel_number(CobolDataParser.Level_numberContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#pictureClause}.
	 * @param ctx the parse tree
	 */
	void enterPictureClause(CobolDataParser.PictureClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#pictureClause}.
	 * @param ctx the parse tree
	 */
	void exitPictureClause(CobolDataParser.PictureClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#usageClause}.
	 * @param ctx the parse tree
	 */
	void enterUsageClause(CobolDataParser.UsageClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#usageClause}.
	 * @param ctx the parse tree
	 */
	void exitUsageClause(CobolDataParser.UsageClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#occursClause}.
	 * @param ctx the parse tree
	 */
	void enterOccursClause(CobolDataParser.OccursClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#occursClause}.
	 * @param ctx the parse tree
	 */
	void exitOccursClause(CobolDataParser.OccursClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#redefinesClause}.
	 * @param ctx the parse tree
	 */
	void enterRedefinesClause(CobolDataParser.RedefinesClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#redefinesClause}.
	 * @param ctx the parse tree
	 */
	void exitRedefinesClause(CobolDataParser.RedefinesClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#identifier}.
	 * @param ctx the parse tree
	 */
	void enterIdentifier(CobolDataParser.IdentifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#identifier}.
	 * @param ctx the parse tree
	 */
	void exitIdentifier(CobolDataParser.IdentifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#level88Entry}.
	 * @param ctx the parse tree
	 */
	void enterLevel88Entry(CobolDataParser.Level88EntryContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#level88Entry}.
	 * @param ctx the parse tree
	 */
	void exitLevel88Entry(CobolDataParser.Level88EntryContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(CobolDataParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(CobolDataParser.LiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#valueClause}.
	 * @param ctx the parse tree
	 */
	void enterValueClause(CobolDataParser.ValueClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#valueClause}.
	 * @param ctx the parse tree
	 */
	void exitValueClause(CobolDataParser.ValueClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#literalsList}.
	 * @param ctx the parse tree
	 */
	void enterLiteralsList(CobolDataParser.LiteralsListContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#literalsList}.
	 * @param ctx the parse tree
	 */
	void exitLiteralsList(CobolDataParser.LiteralsListContext ctx);
	/**
	 * Enter a parse tree produced by {@link CobolDataParser#dataDescriptionEntry}.
	 * @param ctx the parse tree
	 */
	void enterDataDescriptionEntry(CobolDataParser.DataDescriptionEntryContext ctx);
	/**
	 * Exit a parse tree produced by {@link CobolDataParser#dataDescriptionEntry}.
	 * @param ctx the parse tree
	 */
	void exitDataDescriptionEntry(CobolDataParser.DataDescriptionEntryContext ctx);
}