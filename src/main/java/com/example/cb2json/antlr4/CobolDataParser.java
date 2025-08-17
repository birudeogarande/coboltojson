package com.example.cb2json.antlr4;// Generated from CobolData.g4 by ANTLR 4.13.1

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.atn.ATNDeserializer;
import org.antlr.v4.runtime.atn.ParserATNSimulator;
import org.antlr.v4.runtime.atn.PredictionContextCache;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.tree.ParseTreeListener;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.List;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class CobolDataParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, LEVEL_01=19, LEVEL_02_49=20, LEVEL_88=21, DISPLAY=22, COMP=23, 
		COMP_3=24, COMP_5=25, INTEGER=26, THROUGH_THRU=27, FIGURATIVE_CONSTANT=28, 
		PICTURE=29, NUMERIC_LITERAL=30, NON_NUMERIC_LITERAL=31, IDENTIFIER=32, 
		WS=33, COMMENT_LINE=34;
	public static final int
		RULE_cobolProgram = 0, RULE_dataDivision = 1, RULE_workingStorageSection = 2, 
		RULE_fileSection = 3, RULE_linkageSection = 4, RULE_fileDescriptionEntry = 5, 
		RULE_recordDescriptionEntry = 6, RULE_level_number = 7, RULE_pictureClause = 8, 
		RULE_usageClause = 9, RULE_occursClause = 10, RULE_redefinesClause = 11, 
		RULE_identifier = 12, RULE_level88Entry = 13, RULE_literal = 14, RULE_valueClause = 15, 
		RULE_literalsList = 16, RULE_dataDescriptionEntry = 17;
	private static String[] makeRuleNames() {
		return new String[] {
			"cobolProgram", "dataDivision", "workingStorageSection", "fileSection", 
			"linkageSection", "fileDescriptionEntry", "recordDescriptionEntry", "level_number", 
			"pictureClause", "usageClause", "occursClause", "redefinesClause", "identifier", 
			"level88Entry", "literal", "valueClause", "literalsList", "dataDescriptionEntry"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'DATA'", "'DIVISION'", "'.'", "'WORKING-STORAGE'", "'SECTION'", 
			"'FILE'", "'LINKAGE'", "'PIC'", "'IS'", "'USAGE'", "'OCCURS'", "'TO'", 
			"'DEPENDING'", "'ON'", "'TIMES'", "'REDEFINES'", "'VALUE'", "'ARE'", 
			"'01'", null, "'88'", "'DISPLAY'", "'COMP'", "'COMP-3'", "'COMP-5'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, "LEVEL_01", "LEVEL_02_49", 
			"LEVEL_88", "DISPLAY", "COMP", "COMP_3", "COMP_5", "INTEGER", "THROUGH_THRU", 
			"FIGURATIVE_CONSTANT", "PICTURE", "NUMERIC_LITERAL", "NON_NUMERIC_LITERAL", 
			"IDENTIFIER", "WS", "COMMENT_LINE"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "CobolData.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public CobolDataParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CobolProgramContext extends ParserRuleContext {
		public DataDivisionContext dataDivision() {
			return getRuleContext(DataDivisionContext.class,0);
		}
		public TerminalNode EOF() { return getToken(CobolDataParser.EOF, 0); }
		public CobolProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cobolProgram; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterCobolProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitCobolProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitCobolProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CobolProgramContext cobolProgram() throws RecognitionException {
		CobolProgramContext _localctx = new CobolProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_cobolProgram);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(36);
			dataDivision();
			setState(37);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DataDivisionContext extends ParserRuleContext {
		public List<WorkingStorageSectionContext> workingStorageSection() {
			return getRuleContexts(WorkingStorageSectionContext.class);
		}
		public WorkingStorageSectionContext workingStorageSection(int i) {
			return getRuleContext(WorkingStorageSectionContext.class,i);
		}
		public List<FileSectionContext> fileSection() {
			return getRuleContexts(FileSectionContext.class);
		}
		public FileSectionContext fileSection(int i) {
			return getRuleContext(FileSectionContext.class,i);
		}
		public List<LinkageSectionContext> linkageSection() {
			return getRuleContexts(LinkageSectionContext.class);
		}
		public LinkageSectionContext linkageSection(int i) {
			return getRuleContext(LinkageSectionContext.class,i);
		}
		public DataDivisionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dataDivision; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterDataDivision(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitDataDivision(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitDataDivision(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DataDivisionContext dataDivision() throws RecognitionException {
		DataDivisionContext _localctx = new DataDivisionContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_dataDivision);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(39);
			match(T__0);
			setState(40);
			match(T__1);
			setState(41);
			match(T__2);
			setState(47);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 208L) != 0)) {
				{
				setState(45);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T__3:
					{
					setState(42);
					workingStorageSection();
					}
					break;
				case T__5:
					{
					setState(43);
					fileSection();
					}
					break;
				case T__6:
					{
					setState(44);
					linkageSection();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(49);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WorkingStorageSectionContext extends ParserRuleContext {
		public List<DataDescriptionEntryContext> dataDescriptionEntry() {
			return getRuleContexts(DataDescriptionEntryContext.class);
		}
		public DataDescriptionEntryContext dataDescriptionEntry(int i) {
			return getRuleContext(DataDescriptionEntryContext.class,i);
		}
		public WorkingStorageSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_workingStorageSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterWorkingStorageSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitWorkingStorageSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitWorkingStorageSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WorkingStorageSectionContext workingStorageSection() throws RecognitionException {
		WorkingStorageSectionContext _localctx = new WorkingStorageSectionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_workingStorageSection);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(50);
			match(T__3);
			setState(51);
			match(T__4);
			setState(52);
			match(T__2);
			setState(54); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(53);
				dataDescriptionEntry();
				}
				}
				setState(56); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 3670016L) != 0) );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FileSectionContext extends ParserRuleContext {
		public List<FileDescriptionEntryContext> fileDescriptionEntry() {
			return getRuleContexts(FileDescriptionEntryContext.class);
		}
		public FileDescriptionEntryContext fileDescriptionEntry(int i) {
			return getRuleContext(FileDescriptionEntryContext.class,i);
		}
		public FileSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fileSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterFileSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitFileSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitFileSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FileSectionContext fileSection() throws RecognitionException {
		FileSectionContext _localctx = new FileSectionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_fileSection);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(58);
			match(T__5);
			setState(59);
			match(T__4);
			setState(60);
			match(T__2);
			setState(64);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==LEVEL_01 || _la==LEVEL_02_49) {
				{
				{
				setState(61);
				fileDescriptionEntry();
				}
				}
				setState(66);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LinkageSectionContext extends ParserRuleContext {
		public List<DataDescriptionEntryContext> dataDescriptionEntry() {
			return getRuleContexts(DataDescriptionEntryContext.class);
		}
		public DataDescriptionEntryContext dataDescriptionEntry(int i) {
			return getRuleContext(DataDescriptionEntryContext.class,i);
		}
		public LinkageSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_linkageSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterLinkageSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitLinkageSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitLinkageSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LinkageSectionContext linkageSection() throws RecognitionException {
		LinkageSectionContext _localctx = new LinkageSectionContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_linkageSection);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(67);
			match(T__6);
			setState(68);
			match(T__4);
			setState(69);
			match(T__2);
			setState(71); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(70);
				dataDescriptionEntry();
				}
				}
				setState(73); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 3670016L) != 0) );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FileDescriptionEntryContext extends ParserRuleContext {
		public Level_numberContext level_number() {
			return getRuleContext(Level_numberContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public List<RecordDescriptionEntryContext> recordDescriptionEntry() {
			return getRuleContexts(RecordDescriptionEntryContext.class);
		}
		public RecordDescriptionEntryContext recordDescriptionEntry(int i) {
			return getRuleContext(RecordDescriptionEntryContext.class,i);
		}
		public FileDescriptionEntryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fileDescriptionEntry; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterFileDescriptionEntry(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitFileDescriptionEntry(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitFileDescriptionEntry(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FileDescriptionEntryContext fileDescriptionEntry() throws RecognitionException {
		FileDescriptionEntryContext _localctx = new FileDescriptionEntryContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_fileDescriptionEntry);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(75);
			level_number();
			setState(76);
			identifier();
			setState(77);
			match(T__2);
			setState(81);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,5,_ctx);
			while ( _alt!=2 && _alt!= ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(78);
					recordDescriptionEntry();
					}
					} 
				}
				setState(83);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,5,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RecordDescriptionEntryContext extends ParserRuleContext {
		public Level_numberContext level_number() {
			return getRuleContext(Level_numberContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public List<DataDescriptionEntryContext> dataDescriptionEntry() {
			return getRuleContexts(DataDescriptionEntryContext.class);
		}
		public DataDescriptionEntryContext dataDescriptionEntry(int i) {
			return getRuleContext(DataDescriptionEntryContext.class,i);
		}
		public RecordDescriptionEntryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_recordDescriptionEntry; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterRecordDescriptionEntry(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitRecordDescriptionEntry(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitRecordDescriptionEntry(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RecordDescriptionEntryContext recordDescriptionEntry() throws RecognitionException {
		RecordDescriptionEntryContext _localctx = new RecordDescriptionEntryContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_recordDescriptionEntry);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(84);
			level_number();
			setState(85);
			identifier();
			setState(86);
			match(T__2);
			setState(90);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			while ( _alt!=2 && _alt!= ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(87);
					dataDescriptionEntry();
					}
					} 
				}
				setState(92);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Level_numberContext extends ParserRuleContext {
		public TerminalNode LEVEL_01() { return getToken(CobolDataParser.LEVEL_01, 0); }
		public TerminalNode LEVEL_02_49() { return getToken(CobolDataParser.LEVEL_02_49, 0); }
		public Level_numberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_level_number; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterLevel_number(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitLevel_number(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitLevel_number(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Level_numberContext level_number() throws RecognitionException {
		Level_numberContext _localctx = new Level_numberContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_level_number);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(93);
			_la = _input.LA(1);
			if ( !(_la==LEVEL_01 || _la==LEVEL_02_49) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PictureClauseContext extends ParserRuleContext {
		public TerminalNode PICTURE() { return getToken(CobolDataParser.PICTURE, 0); }
		public PictureClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pictureClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterPictureClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitPictureClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitPictureClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PictureClauseContext pictureClause() throws RecognitionException {
		PictureClauseContext _localctx = new PictureClauseContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_pictureClause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(95);
			match(T__7);
			setState(97);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__8) {
				{
				setState(96);
				match(T__8);
				}
			}

			setState(99);
			match(PICTURE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UsageClauseContext extends ParserRuleContext {
		public TerminalNode DISPLAY() { return getToken(CobolDataParser.DISPLAY, 0); }
		public TerminalNode COMP() { return getToken(CobolDataParser.COMP, 0); }
		public TerminalNode COMP_3() { return getToken(CobolDataParser.COMP_3, 0); }
		public TerminalNode COMP_5() { return getToken(CobolDataParser.COMP_5, 0); }
		public UsageClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_usageClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterUsageClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitUsageClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitUsageClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UsageClauseContext usageClause() throws RecognitionException {
		UsageClauseContext _localctx = new UsageClauseContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_usageClause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(101);
			match(T__9);
			setState(103);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__8) {
				{
				setState(102);
				match(T__8);
				}
			}

			setState(105);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 62914560L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OccursClauseContext extends ParserRuleContext {
		public List<TerminalNode> INTEGER() { return getTokens(CobolDataParser.INTEGER); }
		public TerminalNode INTEGER(int i) {
			return getToken(CobolDataParser.INTEGER, i);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public OccursClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_occursClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterOccursClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitOccursClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitOccursClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OccursClauseContext occursClause() throws RecognitionException {
		OccursClauseContext _localctx = new OccursClauseContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_occursClause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(107);
			match(T__10);
			setState(116);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==INTEGER) {
				{
				setState(108);
				match(INTEGER);
				setState(114);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__11) {
					{
					setState(109);
					match(T__11);
					setState(110);
					match(INTEGER);
					setState(111);
					match(T__12);
					setState(112);
					match(T__13);
					setState(113);
					identifier();
					}
				}

				}
			}

			setState(118);
			match(T__14);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RedefinesClauseContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(CobolDataParser.IDENTIFIER, 0); }
		public PictureClauseContext pictureClause() {
			return getRuleContext(PictureClauseContext.class,0);
		}
		public RedefinesClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_redefinesClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterRedefinesClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitRedefinesClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitRedefinesClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RedefinesClauseContext redefinesClause() throws RecognitionException {
		RedefinesClauseContext _localctx = new RedefinesClauseContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_redefinesClause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(120);
			match(T__15);
			setState(121);
			match(IDENTIFIER);
			setState(123);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__7) {
				{
				setState(122);
				pictureClause();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(CobolDataParser.IDENTIFIER, 0); }
		public IdentifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_identifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterIdentifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitIdentifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitIdentifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdentifierContext identifier() throws RecognitionException {
		IdentifierContext _localctx = new IdentifierContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_identifier);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(125);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Level88EntryContext extends ParserRuleContext {
		public TerminalNode LEVEL_88() { return getToken(CobolDataParser.LEVEL_88, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public List<LiteralsListContext> literalsList() {
			return getRuleContexts(LiteralsListContext.class);
		}
		public LiteralsListContext literalsList(int i) {
			return getRuleContext(LiteralsListContext.class,i);
		}
		public TerminalNode THROUGH_THRU() { return getToken(CobolDataParser.THROUGH_THRU, 0); }
		public Level88EntryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_level88Entry; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterLevel88Entry(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitLevel88Entry(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitLevel88Entry(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Level88EntryContext level88Entry() throws RecognitionException {
		Level88EntryContext _localctx = new Level88EntryContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_level88Entry);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(127);
			match(LEVEL_88);
			setState(128);
			identifier();
			setState(129);
			match(T__16);
			setState(131);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__8 || _la==T__17) {
				{
				setState(130);
				_la = _input.LA(1);
				if ( !(_la==T__8 || _la==T__17) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(133);
			literalsList();
			setState(136);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==THROUGH_THRU) {
				{
				setState(134);
				match(THROUGH_THRU);
				setState(135);
				literalsList();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LiteralContext extends ParserRuleContext {
		public TerminalNode NUMERIC_LITERAL() { return getToken(CobolDataParser.NUMERIC_LITERAL, 0); }
		public TerminalNode NON_NUMERIC_LITERAL() { return getToken(CobolDataParser.NON_NUMERIC_LITERAL, 0); }
		public TerminalNode FIGURATIVE_CONSTANT() { return getToken(CobolDataParser.FIGURATIVE_CONSTANT, 0); }
		public LiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralContext literal() throws RecognitionException {
		LiteralContext _localctx = new LiteralContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_literal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(138);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 3489660928L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValueClauseContext extends ParserRuleContext {
		public List<LiteralsListContext> literalsList() {
			return getRuleContexts(LiteralsListContext.class);
		}
		public LiteralsListContext literalsList(int i) {
			return getRuleContext(LiteralsListContext.class,i);
		}
		public TerminalNode THROUGH_THRU() { return getToken(CobolDataParser.THROUGH_THRU, 0); }
		public List<TerminalNode> WS() { return getTokens(CobolDataParser.WS); }
		public TerminalNode WS(int i) {
			return getToken(CobolDataParser.WS, i);
		}
		public ValueClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valueClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterValueClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitValueClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitValueClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueClauseContext valueClause() throws RecognitionException {
		ValueClauseContext _localctx = new ValueClauseContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_valueClause);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(140);
			match(T__16);
			setState(146);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WS) {
				{
				setState(142); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(141);
					match(WS);
					}
					}
					setState(144); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==WS );
				}
			}

			setState(164);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__8:
				{
				setState(148);
				match(T__8);
				setState(154);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==WS) {
					{
					setState(150); 
					_errHandler.sync(this);
					_la = _input.LA(1);
					do {
						{
						{
						setState(149);
						match(WS);
						}
						}
						setState(152); 
						_errHandler.sync(this);
						_la = _input.LA(1);
					} while ( _la==WS );
					}
				}

				}
				break;
			case T__17:
				{
				setState(156);
				match(T__17);
				setState(162);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==WS) {
					{
					setState(158); 
					_errHandler.sync(this);
					_la = _input.LA(1);
					do {
						{
						{
						setState(157);
						match(WS);
						}
						}
						setState(160); 
						_errHandler.sync(this);
						_la = _input.LA(1);
					} while ( _la==WS );
					}
				}

				}
				break;
			case FIGURATIVE_CONSTANT:
			case NUMERIC_LITERAL:
			case NON_NUMERIC_LITERAL:
				break;
			default:
				break;
			}
			setState(166);
			literalsList();
			setState(181);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,24,_ctx) ) {
			case 1:
				{
				setState(168); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(167);
					match(WS);
					}
					}
					setState(170); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==WS );
				setState(172);
				match(THROUGH_THRU);
				setState(178);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==WS) {
					{
					setState(174); 
					_errHandler.sync(this);
					_la = _input.LA(1);
					do {
						{
						{
						setState(173);
						match(WS);
						}
						}
						setState(176); 
						_errHandler.sync(this);
						_la = _input.LA(1);
					} while ( _la==WS );
					}
				}

				setState(180);
				literalsList();
				}
				break;
			}
			setState(188);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,26,_ctx) ) {
			case 1:
				{
				setState(184); 
				_errHandler.sync(this);
				_alt = 1;
				do {
					switch (_alt) {
					case 1:
						{
						{
						setState(183);
						match(WS);
						}
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					setState(186); 
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,25,_ctx);
				} while ( _alt!=2 && _alt!= ATN.INVALID_ALT_NUMBER );
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LiteralsListContext extends ParserRuleContext {
		public List<LiteralContext> literal() {
			return getRuleContexts(LiteralContext.class);
		}
		public LiteralContext literal(int i) {
			return getRuleContext(LiteralContext.class,i);
		}
		public List<TerminalNode> WS() { return getTokens(CobolDataParser.WS); }
		public TerminalNode WS(int i) {
			return getToken(CobolDataParser.WS, i);
		}
		public LiteralsListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literalsList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterLiteralsList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitLiteralsList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitLiteralsList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralsListContext literalsList() throws RecognitionException {
		LiteralsListContext _localctx = new LiteralsListContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_literalsList);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(190);
			literal();
			setState(199);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,28,_ctx);
			while ( _alt!=2 && _alt!= ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(192); 
					_errHandler.sync(this);
					_la = _input.LA(1);
					do {
						{
						{
						setState(191);
						match(WS);
						}
						}
						setState(194); 
						_errHandler.sync(this);
						_la = _input.LA(1);
					} while ( _la==WS );
					setState(196);
					literal();
					}
					} 
				}
				setState(201);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,28,_ctx);
			}
			setState(207);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,30,_ctx) ) {
			case 1:
				{
				setState(203); 
				_errHandler.sync(this);
				_alt = 1;
				do {
					switch (_alt) {
					case 1:
						{
						{
						setState(202);
						match(WS);
						}
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					setState(205); 
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,29,_ctx);
				} while ( _alt!=2 && _alt!= ATN.INVALID_ALT_NUMBER );
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DataDescriptionEntryContext extends ParserRuleContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode LEVEL_01() { return getToken(CobolDataParser.LEVEL_01, 0); }
		public TerminalNode LEVEL_02_49() { return getToken(CobolDataParser.LEVEL_02_49, 0); }
		public PictureClauseContext pictureClause() {
			return getRuleContext(PictureClauseContext.class,0);
		}
		public UsageClauseContext usageClause() {
			return getRuleContext(UsageClauseContext.class,0);
		}
		public OccursClauseContext occursClause() {
			return getRuleContext(OccursClauseContext.class,0);
		}
		public ValueClauseContext valueClause() {
			return getRuleContext(ValueClauseContext.class,0);
		}
		public RedefinesClauseContext redefinesClause() {
			return getRuleContext(RedefinesClauseContext.class,0);
		}
		public List<TerminalNode> WS() { return getTokens(CobolDataParser.WS); }
		public TerminalNode WS(int i) {
			return getToken(CobolDataParser.WS, i);
		}
		public Level88EntryContext level88Entry() {
			return getRuleContext(Level88EntryContext.class,0);
		}
		public DataDescriptionEntryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dataDescriptionEntry; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).enterDataDescriptionEntry(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CobolDataListener) ((CobolDataListener)listener).exitDataDescriptionEntry(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CobolDataVisitor) return ((CobolDataVisitor<? extends T>)visitor).visitDataDescriptionEntry(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DataDescriptionEntryContext dataDescriptionEntry() throws RecognitionException {
		DataDescriptionEntryContext _localctx = new DataDescriptionEntryContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_dataDescriptionEntry);
		int _la;
		try {
			setState(287);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LEVEL_01:
			case LEVEL_02_49:
				enterOuterAlt(_localctx, 1);
				{
				setState(209);
				_la = _input.LA(1);
				if ( !(_la==LEVEL_01 || _la==LEVEL_02_49) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(215);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==WS) {
					{
					setState(211); 
					_errHandler.sync(this);
					_la = _input.LA(1);
					do {
						{
						{
						setState(210);
						match(WS);
						}
						}
						setState(213); 
						_errHandler.sync(this);
						_la = _input.LA(1);
					} while ( _la==WS );
					}
				}

				setState(217);
				identifier();
				setState(223);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==WS) {
					{
					setState(219); 
					_errHandler.sync(this);
					_la = _input.LA(1);
					do {
						{
						{
						setState(218);
						match(WS);
						}
						}
						setState(221); 
						_errHandler.sync(this);
						_la = _input.LA(1);
					} while ( _la==WS );
					}
				}

				setState(233);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__7) {
					{
					setState(225);
					pictureClause();
					setState(231);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==WS) {
						{
						setState(227); 
						_errHandler.sync(this);
						_la = _input.LA(1);
						do {
							{
							{
							setState(226);
							match(WS);
							}
							}
							setState(229); 
							_errHandler.sync(this);
							_la = _input.LA(1);
						} while ( _la==WS );
						}
					}

					}
				}

				setState(243);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__9) {
					{
					setState(235);
					usageClause();
					setState(241);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==WS) {
						{
						setState(237); 
						_errHandler.sync(this);
						_la = _input.LA(1);
						do {
							{
							{
							setState(236);
							match(WS);
							}
							}
							setState(239); 
							_errHandler.sync(this);
							_la = _input.LA(1);
						} while ( _la==WS );
						}
					}

					}
				}

				setState(253);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__10) {
					{
					setState(245);
					occursClause();
					setState(251);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==WS) {
						{
						setState(247); 
						_errHandler.sync(this);
						_la = _input.LA(1);
						do {
							{
							{
							setState(246);
							match(WS);
							}
							}
							setState(249); 
							_errHandler.sync(this);
							_la = _input.LA(1);
						} while ( _la==WS );
						}
					}

					}
				}

				setState(263);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__16) {
					{
					setState(255);
					valueClause();
					setState(261);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==WS) {
						{
						setState(257); 
						_errHandler.sync(this);
						_la = _input.LA(1);
						do {
							{
							{
							setState(256);
							match(WS);
							}
							}
							setState(259); 
							_errHandler.sync(this);
							_la = _input.LA(1);
						} while ( _la==WS );
						}
					}

					}
				}

				setState(273);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__15) {
					{
					setState(265);
					redefinesClause();
					setState(271);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==WS) {
						{
						setState(267); 
						_errHandler.sync(this);
						_la = _input.LA(1);
						do {
							{
							{
							setState(266);
							match(WS);
							}
							}
							setState(269); 
							_errHandler.sync(this);
							_la = _input.LA(1);
						} while ( _la==WS );
						}
					}

					}
				}

				setState(275);
				match(T__2);
				}
				break;
			case LEVEL_88:
				enterOuterAlt(_localctx, 2);
				{
				setState(277);
				level88Entry();
				setState(283);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==WS) {
					{
					setState(279); 
					_errHandler.sync(this);
					_la = _input.LA(1);
					do {
						{
						{
						setState(278);
						match(WS);
						}
						}
						setState(281); 
						_errHandler.sync(this);
						_la = _input.LA(1);
					} while ( _la==WS );
					}
				}

				setState(285);
				match(T__2);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\"\u0122\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0005\u0001.\b\u0001\n\u0001\f\u00011\t\u0001\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0004\u00027\b\u0002\u000b\u0002"+
		"\f\u00028\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003"+
		"?\b\u0003\n\u0003\f\u0003B\t\u0003\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0004\u0004H\b\u0004\u000b\u0004\f\u0004I\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0005\u0005P\b\u0005\n\u0005\f\u0005S\t"+
		"\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006Y\b"+
		"\u0006\n\u0006\f\u0006\\\t\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001"+
		"\b\u0003\bb\b\b\u0001\b\u0001\b\u0001\t\u0001\t\u0003\th\b\t\u0001\t\u0001"+
		"\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003\ns\b"+
		"\n\u0003\nu\b\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0003"+
		"\u000b|\b\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001\r\u0003"+
		"\r\u0084\b\r\u0001\r\u0001\r\u0001\r\u0003\r\u0089\b\r\u0001\u000e\u0001"+
		"\u000e\u0001\u000f\u0001\u000f\u0004\u000f\u008f\b\u000f\u000b\u000f\f"+
		"\u000f\u0090\u0003\u000f\u0093\b\u000f\u0001\u000f\u0001\u000f\u0004\u000f"+
		"\u0097\b\u000f\u000b\u000f\f\u000f\u0098\u0003\u000f\u009b\b\u000f\u0001"+
		"\u000f\u0001\u000f\u0004\u000f\u009f\b\u000f\u000b\u000f\f\u000f\u00a0"+
		"\u0003\u000f\u00a3\b\u000f\u0003\u000f\u00a5\b\u000f\u0001\u000f\u0001"+
		"\u000f\u0004\u000f\u00a9\b\u000f\u000b\u000f\f\u000f\u00aa\u0001\u000f"+
		"\u0001\u000f\u0004\u000f\u00af\b\u000f\u000b\u000f\f\u000f\u00b0\u0003"+
		"\u000f\u00b3\b\u000f\u0001\u000f\u0003\u000f\u00b6\b\u000f\u0001\u000f"+
		"\u0004\u000f\u00b9\b\u000f\u000b\u000f\f\u000f\u00ba\u0003\u000f\u00bd"+
		"\b\u000f\u0001\u0010\u0001\u0010\u0004\u0010\u00c1\b\u0010\u000b\u0010"+
		"\f\u0010\u00c2\u0001\u0010\u0005\u0010\u00c6\b\u0010\n\u0010\f\u0010\u00c9"+
		"\t\u0010\u0001\u0010\u0004\u0010\u00cc\b\u0010\u000b\u0010\f\u0010\u00cd"+
		"\u0003\u0010\u00d0\b\u0010\u0001\u0011\u0001\u0011\u0004\u0011\u00d4\b"+
		"\u0011\u000b\u0011\f\u0011\u00d5\u0003\u0011\u00d8\b\u0011\u0001\u0011"+
		"\u0001\u0011\u0004\u0011\u00dc\b\u0011\u000b\u0011\f\u0011\u00dd\u0003"+
		"\u0011\u00e0\b\u0011\u0001\u0011\u0001\u0011\u0004\u0011\u00e4\b\u0011"+
		"\u000b\u0011\f\u0011\u00e5\u0003\u0011\u00e8\b\u0011\u0003\u0011\u00ea"+
		"\b\u0011\u0001\u0011\u0001\u0011\u0004\u0011\u00ee\b\u0011\u000b\u0011"+
		"\f\u0011\u00ef\u0003\u0011\u00f2\b\u0011\u0003\u0011\u00f4\b\u0011\u0001"+
		"\u0011\u0001\u0011\u0004\u0011\u00f8\b\u0011\u000b\u0011\f\u0011\u00f9"+
		"\u0003\u0011\u00fc\b\u0011\u0003\u0011\u00fe\b\u0011\u0001\u0011\u0001"+
		"\u0011\u0004\u0011\u0102\b\u0011\u000b\u0011\f\u0011\u0103\u0003\u0011"+
		"\u0106\b\u0011\u0003\u0011\u0108\b\u0011\u0001\u0011\u0001\u0011\u0004"+
		"\u0011\u010c\b\u0011\u000b\u0011\f\u0011\u010d\u0003\u0011\u0110\b\u0011"+
		"\u0003\u0011\u0112\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0004\u0011\u0118\b\u0011\u000b\u0011\f\u0011\u0119\u0003\u0011\u011c"+
		"\b\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u0120\b\u0011\u0001\u0011"+
		"\u0000\u0000\u0012\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014"+
		"\u0016\u0018\u001a\u001c\u001e \"\u0000\u0004\u0001\u0000\u0013\u0014"+
		"\u0001\u0000\u0016\u0019\u0002\u0000\t\t\u0012\u0012\u0002\u0000\u001c"+
		"\u001c\u001e\u001f\u0146\u0000$\u0001\u0000\u0000\u0000\u0002\'\u0001"+
		"\u0000\u0000\u0000\u00042\u0001\u0000\u0000\u0000\u0006:\u0001\u0000\u0000"+
		"\u0000\bC\u0001\u0000\u0000\u0000\nK\u0001\u0000\u0000\u0000\fT\u0001"+
		"\u0000\u0000\u0000\u000e]\u0001\u0000\u0000\u0000\u0010_\u0001\u0000\u0000"+
		"\u0000\u0012e\u0001\u0000\u0000\u0000\u0014k\u0001\u0000\u0000\u0000\u0016"+
		"x\u0001\u0000\u0000\u0000\u0018}\u0001\u0000\u0000\u0000\u001a\u007f\u0001"+
		"\u0000\u0000\u0000\u001c\u008a\u0001\u0000\u0000\u0000\u001e\u008c\u0001"+
		"\u0000\u0000\u0000 \u00be\u0001\u0000\u0000\u0000\"\u011f\u0001\u0000"+
		"\u0000\u0000$%\u0003\u0002\u0001\u0000%&\u0005\u0000\u0000\u0001&\u0001"+
		"\u0001\u0000\u0000\u0000\'(\u0005\u0001\u0000\u0000()\u0005\u0002\u0000"+
		"\u0000)/\u0005\u0003\u0000\u0000*.\u0003\u0004\u0002\u0000+.\u0003\u0006"+
		"\u0003\u0000,.\u0003\b\u0004\u0000-*\u0001\u0000\u0000\u0000-+\u0001\u0000"+
		"\u0000\u0000-,\u0001\u0000\u0000\u0000.1\u0001\u0000\u0000\u0000/-\u0001"+
		"\u0000\u0000\u0000/0\u0001\u0000\u0000\u00000\u0003\u0001\u0000\u0000"+
		"\u00001/\u0001\u0000\u0000\u000023\u0005\u0004\u0000\u000034\u0005\u0005"+
		"\u0000\u000046\u0005\u0003\u0000\u000057\u0003\"\u0011\u000065\u0001\u0000"+
		"\u0000\u000078\u0001\u0000\u0000\u000086\u0001\u0000\u0000\u000089\u0001"+
		"\u0000\u0000\u00009\u0005\u0001\u0000\u0000\u0000:;\u0005\u0006\u0000"+
		"\u0000;<\u0005\u0005\u0000\u0000<@\u0005\u0003\u0000\u0000=?\u0003\n\u0005"+
		"\u0000>=\u0001\u0000\u0000\u0000?B\u0001\u0000\u0000\u0000@>\u0001\u0000"+
		"\u0000\u0000@A\u0001\u0000\u0000\u0000A\u0007\u0001\u0000\u0000\u0000"+
		"B@\u0001\u0000\u0000\u0000CD\u0005\u0007\u0000\u0000DE\u0005\u0005\u0000"+
		"\u0000EG\u0005\u0003\u0000\u0000FH\u0003\"\u0011\u0000GF\u0001\u0000\u0000"+
		"\u0000HI\u0001\u0000\u0000\u0000IG\u0001\u0000\u0000\u0000IJ\u0001\u0000"+
		"\u0000\u0000J\t\u0001\u0000\u0000\u0000KL\u0003\u000e\u0007\u0000LM\u0003"+
		"\u0018\f\u0000MQ\u0005\u0003\u0000\u0000NP\u0003\f\u0006\u0000ON\u0001"+
		"\u0000\u0000\u0000PS\u0001\u0000\u0000\u0000QO\u0001\u0000\u0000\u0000"+
		"QR\u0001\u0000\u0000\u0000R\u000b\u0001\u0000\u0000\u0000SQ\u0001\u0000"+
		"\u0000\u0000TU\u0003\u000e\u0007\u0000UV\u0003\u0018\f\u0000VZ\u0005\u0003"+
		"\u0000\u0000WY\u0003\"\u0011\u0000XW\u0001\u0000\u0000\u0000Y\\\u0001"+
		"\u0000\u0000\u0000ZX\u0001\u0000\u0000\u0000Z[\u0001\u0000\u0000\u0000"+
		"[\r\u0001\u0000\u0000\u0000\\Z\u0001\u0000\u0000\u0000]^\u0007\u0000\u0000"+
		"\u0000^\u000f\u0001\u0000\u0000\u0000_a\u0005\b\u0000\u0000`b\u0005\t"+
		"\u0000\u0000a`\u0001\u0000\u0000\u0000ab\u0001\u0000\u0000\u0000bc\u0001"+
		"\u0000\u0000\u0000cd\u0005\u001d\u0000\u0000d\u0011\u0001\u0000\u0000"+
		"\u0000eg\u0005\n\u0000\u0000fh\u0005\t\u0000\u0000gf\u0001\u0000\u0000"+
		"\u0000gh\u0001\u0000\u0000\u0000hi\u0001\u0000\u0000\u0000ij\u0007\u0001"+
		"\u0000\u0000j\u0013\u0001\u0000\u0000\u0000kt\u0005\u000b\u0000\u0000"+
		"lr\u0005\u001a\u0000\u0000mn\u0005\f\u0000\u0000no\u0005\u001a\u0000\u0000"+
		"op\u0005\r\u0000\u0000pq\u0005\u000e\u0000\u0000qs\u0003\u0018\f\u0000"+
		"rm\u0001\u0000\u0000\u0000rs\u0001\u0000\u0000\u0000su\u0001\u0000\u0000"+
		"\u0000tl\u0001\u0000\u0000\u0000tu\u0001\u0000\u0000\u0000uv\u0001\u0000"+
		"\u0000\u0000vw\u0005\u000f\u0000\u0000w\u0015\u0001\u0000\u0000\u0000"+
		"xy\u0005\u0010\u0000\u0000y{\u0005 \u0000\u0000z|\u0003\u0010\b\u0000"+
		"{z\u0001\u0000\u0000\u0000{|\u0001\u0000\u0000\u0000|\u0017\u0001\u0000"+
		"\u0000\u0000}~\u0005 \u0000\u0000~\u0019\u0001\u0000\u0000\u0000\u007f"+
		"\u0080\u0005\u0015\u0000\u0000\u0080\u0081\u0003\u0018\f\u0000\u0081\u0083"+
		"\u0005\u0011\u0000\u0000\u0082\u0084\u0007\u0002\u0000\u0000\u0083\u0082"+
		"\u0001\u0000\u0000\u0000\u0083\u0084\u0001\u0000\u0000\u0000\u0084\u0085"+
		"\u0001\u0000\u0000\u0000\u0085\u0088\u0003 \u0010\u0000\u0086\u0087\u0005"+
		"\u001b\u0000\u0000\u0087\u0089\u0003 \u0010\u0000\u0088\u0086\u0001\u0000"+
		"\u0000\u0000\u0088\u0089\u0001\u0000\u0000\u0000\u0089\u001b\u0001\u0000"+
		"\u0000\u0000\u008a\u008b\u0007\u0003\u0000\u0000\u008b\u001d\u0001\u0000"+
		"\u0000\u0000\u008c\u0092\u0005\u0011\u0000\u0000\u008d\u008f\u0005!\u0000"+
		"\u0000\u008e\u008d\u0001\u0000\u0000\u0000\u008f\u0090\u0001\u0000\u0000"+
		"\u0000\u0090\u008e\u0001\u0000\u0000\u0000\u0090\u0091\u0001\u0000\u0000"+
		"\u0000\u0091\u0093\u0001\u0000\u0000\u0000\u0092\u008e\u0001\u0000\u0000"+
		"\u0000\u0092\u0093\u0001\u0000\u0000\u0000\u0093\u00a4\u0001\u0000\u0000"+
		"\u0000\u0094\u009a\u0005\t\u0000\u0000\u0095\u0097\u0005!\u0000\u0000"+
		"\u0096\u0095\u0001\u0000\u0000\u0000\u0097\u0098\u0001\u0000\u0000\u0000"+
		"\u0098\u0096\u0001\u0000\u0000\u0000\u0098\u0099\u0001\u0000\u0000\u0000"+
		"\u0099\u009b\u0001\u0000\u0000\u0000\u009a\u0096\u0001\u0000\u0000\u0000"+
		"\u009a\u009b\u0001\u0000\u0000\u0000\u009b\u00a5\u0001\u0000\u0000\u0000"+
		"\u009c\u00a2\u0005\u0012\u0000\u0000\u009d\u009f\u0005!\u0000\u0000\u009e"+
		"\u009d\u0001\u0000\u0000\u0000\u009f\u00a0\u0001\u0000\u0000\u0000\u00a0"+
		"\u009e\u0001\u0000\u0000\u0000\u00a0\u00a1\u0001\u0000\u0000\u0000\u00a1"+
		"\u00a3\u0001\u0000\u0000\u0000\u00a2\u009e\u0001\u0000\u0000\u0000\u00a2"+
		"\u00a3\u0001\u0000\u0000\u0000\u00a3\u00a5\u0001\u0000\u0000\u0000\u00a4"+
		"\u0094\u0001\u0000\u0000\u0000\u00a4\u009c\u0001\u0000\u0000\u0000\u00a4"+
		"\u00a5\u0001\u0000\u0000\u0000\u00a5\u00a6\u0001\u0000\u0000\u0000\u00a6"+
		"\u00b5\u0003 \u0010\u0000\u00a7\u00a9\u0005!\u0000\u0000\u00a8\u00a7\u0001"+
		"\u0000\u0000\u0000\u00a9\u00aa\u0001\u0000\u0000\u0000\u00aa\u00a8\u0001"+
		"\u0000\u0000\u0000\u00aa\u00ab\u0001\u0000\u0000\u0000\u00ab\u00ac\u0001"+
		"\u0000\u0000\u0000\u00ac\u00b2\u0005\u001b\u0000\u0000\u00ad\u00af\u0005"+
		"!\u0000\u0000\u00ae\u00ad\u0001\u0000\u0000\u0000\u00af\u00b0\u0001\u0000"+
		"\u0000\u0000\u00b0\u00ae\u0001\u0000\u0000\u0000\u00b0\u00b1\u0001\u0000"+
		"\u0000\u0000\u00b1\u00b3\u0001\u0000\u0000\u0000\u00b2\u00ae\u0001\u0000"+
		"\u0000\u0000\u00b2\u00b3\u0001\u0000\u0000\u0000\u00b3\u00b4\u0001\u0000"+
		"\u0000\u0000\u00b4\u00b6\u0003 \u0010\u0000\u00b5\u00a8\u0001\u0000\u0000"+
		"\u0000\u00b5\u00b6\u0001\u0000\u0000\u0000\u00b6\u00bc\u0001\u0000\u0000"+
		"\u0000\u00b7\u00b9\u0005!\u0000\u0000\u00b8\u00b7\u0001\u0000\u0000\u0000"+
		"\u00b9\u00ba\u0001\u0000\u0000\u0000\u00ba\u00b8\u0001\u0000\u0000\u0000"+
		"\u00ba\u00bb\u0001\u0000\u0000\u0000\u00bb\u00bd\u0001\u0000\u0000\u0000"+
		"\u00bc\u00b8\u0001\u0000\u0000\u0000\u00bc\u00bd\u0001\u0000\u0000\u0000"+
		"\u00bd\u001f\u0001\u0000\u0000\u0000\u00be\u00c7\u0003\u001c\u000e\u0000"+
		"\u00bf\u00c1\u0005!\u0000\u0000\u00c0\u00bf\u0001\u0000\u0000\u0000\u00c1"+
		"\u00c2\u0001\u0000\u0000\u0000\u00c2\u00c0\u0001\u0000\u0000\u0000\u00c2"+
		"\u00c3\u0001\u0000\u0000\u0000\u00c3\u00c4\u0001\u0000\u0000\u0000\u00c4"+
		"\u00c6\u0003\u001c\u000e\u0000\u00c5\u00c0\u0001\u0000\u0000\u0000\u00c6"+
		"\u00c9\u0001\u0000\u0000\u0000\u00c7\u00c5\u0001\u0000\u0000\u0000\u00c7"+
		"\u00c8\u0001\u0000\u0000\u0000\u00c8\u00cf\u0001\u0000\u0000\u0000\u00c9"+
		"\u00c7\u0001\u0000\u0000\u0000\u00ca\u00cc\u0005!\u0000\u0000\u00cb\u00ca"+
		"\u0001\u0000\u0000\u0000\u00cc\u00cd\u0001\u0000\u0000\u0000\u00cd\u00cb"+
		"\u0001\u0000\u0000\u0000\u00cd\u00ce\u0001\u0000\u0000\u0000\u00ce\u00d0"+
		"\u0001\u0000\u0000\u0000\u00cf\u00cb\u0001\u0000\u0000\u0000\u00cf\u00d0"+
		"\u0001\u0000\u0000\u0000\u00d0!\u0001\u0000\u0000\u0000\u00d1\u00d7\u0007"+
		"\u0000\u0000\u0000\u00d2\u00d4\u0005!\u0000\u0000\u00d3\u00d2\u0001\u0000"+
		"\u0000\u0000\u00d4\u00d5\u0001\u0000\u0000\u0000\u00d5\u00d3\u0001\u0000"+
		"\u0000\u0000\u00d5\u00d6\u0001\u0000\u0000\u0000\u00d6\u00d8\u0001\u0000"+
		"\u0000\u0000\u00d7\u00d3\u0001\u0000\u0000\u0000\u00d7\u00d8\u0001\u0000"+
		"\u0000\u0000\u00d8\u00d9\u0001\u0000\u0000\u0000\u00d9\u00df\u0003\u0018"+
		"\f\u0000\u00da\u00dc\u0005!\u0000\u0000\u00db\u00da\u0001\u0000\u0000"+
		"\u0000\u00dc\u00dd\u0001\u0000\u0000\u0000\u00dd\u00db\u0001\u0000\u0000"+
		"\u0000\u00dd\u00de\u0001\u0000\u0000\u0000\u00de\u00e0\u0001\u0000\u0000"+
		"\u0000\u00df\u00db\u0001\u0000\u0000\u0000\u00df\u00e0\u0001\u0000\u0000"+
		"\u0000\u00e0\u00e9\u0001\u0000\u0000\u0000\u00e1\u00e7\u0003\u0010\b\u0000"+
		"\u00e2\u00e4\u0005!\u0000\u0000\u00e3\u00e2\u0001\u0000\u0000\u0000\u00e4"+
		"\u00e5\u0001\u0000\u0000\u0000\u00e5\u00e3\u0001\u0000\u0000\u0000\u00e5"+
		"\u00e6\u0001\u0000\u0000\u0000\u00e6\u00e8\u0001\u0000\u0000\u0000\u00e7"+
		"\u00e3\u0001\u0000\u0000\u0000\u00e7\u00e8\u0001\u0000\u0000\u0000\u00e8"+
		"\u00ea\u0001\u0000\u0000\u0000\u00e9\u00e1\u0001\u0000\u0000\u0000\u00e9"+
		"\u00ea\u0001\u0000\u0000\u0000\u00ea\u00f3\u0001\u0000\u0000\u0000\u00eb"+
		"\u00f1\u0003\u0012\t\u0000\u00ec\u00ee\u0005!\u0000\u0000\u00ed\u00ec"+
		"\u0001\u0000\u0000\u0000\u00ee\u00ef\u0001\u0000\u0000\u0000\u00ef\u00ed"+
		"\u0001\u0000\u0000\u0000\u00ef\u00f0\u0001\u0000\u0000\u0000\u00f0\u00f2"+
		"\u0001\u0000\u0000\u0000\u00f1\u00ed\u0001\u0000\u0000\u0000\u00f1\u00f2"+
		"\u0001\u0000\u0000\u0000\u00f2\u00f4\u0001\u0000\u0000\u0000\u00f3\u00eb"+
		"\u0001\u0000\u0000\u0000\u00f3\u00f4\u0001\u0000\u0000\u0000\u00f4\u00fd"+
		"\u0001\u0000\u0000\u0000\u00f5\u00fb\u0003\u0014\n\u0000\u00f6\u00f8\u0005"+
		"!\u0000\u0000\u00f7\u00f6\u0001\u0000\u0000\u0000\u00f8\u00f9\u0001\u0000"+
		"\u0000\u0000\u00f9\u00f7\u0001\u0000\u0000\u0000\u00f9\u00fa\u0001\u0000"+
		"\u0000\u0000\u00fa\u00fc\u0001\u0000\u0000\u0000\u00fb\u00f7\u0001\u0000"+
		"\u0000\u0000\u00fb\u00fc\u0001\u0000\u0000\u0000\u00fc\u00fe\u0001\u0000"+
		"\u0000\u0000\u00fd\u00f5\u0001\u0000\u0000\u0000\u00fd\u00fe\u0001\u0000"+
		"\u0000\u0000\u00fe\u0107\u0001\u0000\u0000\u0000\u00ff\u0105\u0003\u001e"+
		"\u000f\u0000\u0100\u0102\u0005!\u0000\u0000\u0101\u0100\u0001\u0000\u0000"+
		"\u0000\u0102\u0103\u0001\u0000\u0000\u0000\u0103\u0101\u0001\u0000\u0000"+
		"\u0000\u0103\u0104\u0001\u0000\u0000\u0000\u0104\u0106\u0001\u0000\u0000"+
		"\u0000\u0105\u0101\u0001\u0000\u0000\u0000\u0105\u0106\u0001\u0000\u0000"+
		"\u0000\u0106\u0108\u0001\u0000\u0000\u0000\u0107\u00ff\u0001\u0000\u0000"+
		"\u0000\u0107\u0108\u0001\u0000\u0000\u0000\u0108\u0111\u0001\u0000\u0000"+
		"\u0000\u0109\u010f\u0003\u0016\u000b\u0000\u010a\u010c\u0005!\u0000\u0000"+
		"\u010b\u010a\u0001\u0000\u0000\u0000\u010c\u010d\u0001\u0000\u0000\u0000"+
		"\u010d\u010b\u0001\u0000\u0000\u0000\u010d\u010e\u0001\u0000\u0000\u0000"+
		"\u010e\u0110\u0001\u0000\u0000\u0000\u010f\u010b\u0001\u0000\u0000\u0000"+
		"\u010f\u0110\u0001\u0000\u0000\u0000\u0110\u0112\u0001\u0000\u0000\u0000"+
		"\u0111\u0109\u0001\u0000\u0000\u0000\u0111\u0112\u0001\u0000\u0000\u0000"+
		"\u0112\u0113\u0001\u0000\u0000\u0000\u0113\u0114\u0005\u0003\u0000\u0000"+
		"\u0114\u0120\u0001\u0000\u0000\u0000\u0115\u011b\u0003\u001a\r\u0000\u0116"+
		"\u0118\u0005!\u0000\u0000\u0117\u0116\u0001\u0000\u0000\u0000\u0118\u0119"+
		"\u0001\u0000\u0000\u0000\u0119\u0117\u0001\u0000\u0000\u0000\u0119\u011a"+
		"\u0001\u0000\u0000\u0000\u011a\u011c\u0001\u0000\u0000\u0000\u011b\u0117"+
		"\u0001\u0000\u0000\u0000\u011b\u011c\u0001\u0000\u0000\u0000\u011c\u011d"+
		"\u0001\u0000\u0000\u0000\u011d\u011e\u0005\u0003\u0000\u0000\u011e\u0120"+
		"\u0001\u0000\u0000\u0000\u011f\u00d1\u0001\u0000\u0000\u0000\u011f\u0115"+
		"\u0001\u0000\u0000\u0000\u0120#\u0001\u0000\u0000\u00005-/8@IQZagrt{\u0083"+
		"\u0088\u0090\u0092\u0098\u009a\u00a0\u00a2\u00a4\u00aa\u00b0\u00b2\u00b5"+
		"\u00ba\u00bc\u00c2\u00c7\u00cd\u00cf\u00d5\u00d7\u00dd\u00df\u00e5\u00e7"+
		"\u00e9\u00ef\u00f1\u00f3\u00f9\u00fb\u00fd\u0103\u0105\u0107\u010d\u010f"+
		"\u0111\u0119\u011b\u011f";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}