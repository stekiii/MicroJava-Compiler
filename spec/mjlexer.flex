package rs.ac.bg.etf.pp1;

import java_cup.runtime.Symbol;

%%

%{

	// ukljucivanje informacije o poziciji tokena
	private Symbol new_symbol(int type) {
		return new Symbol(type, yyline+1, yycolumn);
	}
	
	// ukljucivanje informacije o poziciji tokena
	private Symbol new_symbol(int type, Object value) {
		return new Symbol(type, yyline+1, yycolumn, value);
	}

%}

%cup
%line
%column

%xstate COMMENT

%eofval{
	return new_symbol(sym.EOF);
%eofval}

%%

" " 	{ }
"\b" 	{ }
"\t" 	{ }
"\r\n" 	{ }
"\r \n" 	{ } /* za slucaj da treba, inace izbrisi */
"\n"	{ }
"\f" 	{ }

/* KLJUCNE RECI */
"program"   { return new_symbol(sym.PROG, yytext()); }
"print" 	{ return new_symbol(sym.PRINT, yytext()); }
"return" 	{ return new_symbol(sym.RETURN, yytext()); }
"void" 		{ return new_symbol(sym.VOID, yytext()); }

"break"		{ return new_symbol(sym.BREAK, yytext()); }
"enum"		{ return new_symbol(sym.ENUM, yytext()); }
"else"		{ return new_symbol(sym.ELSE, yytext()); }
"const"		{ return new_symbol(sym.CONST, yytext()); }
"if"		{ return new_symbol(sym.IF, yytext()); }
"new"		{ return new_symbol(sym.NEW, yytext()); }
"read"		{ return new_symbol(sym.READ, yytext()); }
"continue"	{ return new_symbol(sym.CONTINUE, yytext()); }
"for"		{ return new_symbol(sym.FOR, yytext()); }
"length"	{ return new_symbol(sym.LENGTH, yytext()); }
"switch"	{ return new_symbol(sym.SWITCH, yytext()); }
"case"		{ return new_symbol(sym.CASE, yytext()); }
"final"		{ return new_symbol(sym.FINAL, yytext()); }
"while"		{ return new_symbol(sym.WHILE, yytext()); }


/* OPERATORI */
<YYINITIAL> "+" 		{ return new_symbol(sym.PLUS, yytext()); }
"=" 		{ return new_symbol(sym.ASSIGN, yytext()); }
";" 		{ return new_symbol(sym.SEMI, yytext()); }
"," 		{ return new_symbol(sym.COMMA, yytext()); }
"(" 		{ return new_symbol(sym.LPAREN, yytext()); }
")" 		{ return new_symbol(sym.RPAREN, yytext()); }
"{" 		{ return new_symbol(sym.LBRACE, yytext()); }
"}"			{ return new_symbol(sym.RBRACE, yytext()); }

"-"			{ return new_symbol(sym.MINUS, yytext()); }
"*"			{ return new_symbol(sym.MUL, yytext()); }
"/"			{ return new_symbol(sym.DIV, yytext()); }
"%"			{ return new_symbol(sym.MOD, yytext()); }
"=="		{ return new_symbol(sym.EQUAL, yytext()); }
"!="		{ return new_symbol(sym.INEQUAL, yytext()); }
">"			{ return new_symbol(sym.GT, yytext()); }
">="		{ return new_symbol(sym.GTE, yytext()); }
"<"			{ return new_symbol(sym.LT, yytext()); }
"<="		{ return new_symbol(sym.LTE, yytext()); }
"&&"		{ return new_symbol(sym.AND, yytext()); }
"||"		{ return new_symbol(sym.OR, yytext()); }
"++"		{ return new_symbol(sym.INC, yytext()); }
"--"		{ return new_symbol(sym.DEC, yytext()); }
":"			{ return new_symbol(sym.COLON, yytext()); }
"."			{ return new_symbol(sym.DOT, yytext()); }
"["			{ return new_symbol(sym.LSQBRAC, yytext()); }
"]"			{ return new_symbol(sym.RSQBRAC, yytext()); }
"?"			{ return new_symbol(sym.QUESTION, yytext()); }
"#"			{ return new_symbol(sym.HASH, yytext()); }
"^"			{ return new_symbol(sym.CARET, yytext()); }


/* KOMENTARI */
<YYINITIAL> "//"	{ yybegin(COMMENT); }
<COMMENT> .			{ yybegin(COMMENT); }
<COMMENT> "\r\n"	{ yybegin(YYINITIAL); }


/* KONSTANTE */
[0-9]+  { return new_symbol(sym.NUMBER, new Integer (yytext())); }
\'.\'	{ return new_symbol(sym.CHAR, new Character (yytext().charAt(1))); }
("true"|"false")	{ return new_symbol(sym.BOOL, new Integer (yytext().equals("true") ? "1" : "0")); }

/* IDENTIFIKATORI */
[a-zA-Z][a-zA-Z0-9_]* 	{return new_symbol (sym.IDENT, yytext()); }

/* . { System.err.println("Leksicka greska ("+yytext()+") u liniji "+(yyline+1)+". Pozicija prvog znaka: "+(yycolumn-1)+"!"); } */
/* dodaj ovde dole sve pocetne simbole, i proveri dal radi npr { ili ? */
([^ \b\t\r\n\f0-9a-zA-Z=;,(){}+\-*/%!><:.\[\]?]|"&&"|"||")* { System.err.println("Leksicka greska ("+yytext()+") u liniji "+(yyline+1)+". Pozicija prvog znaka: "+(yycolumn-1)+"!"); }  /* inic je bila samo . kao regex */






