package rs.ac.bg.etf.pp1;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStream;

import org.apache.log4j.Logger;
import org.apache.log4j.xml.DOMConfigurator;

import java_cup.runtime.Symbol;
import rs.ac.bg.etf.pp1.util.Log4JUtils;
import rs.ac.bg.etf.pp1.ast.Program;

import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;

public class Compiler {
	
	static {
		DOMConfigurator.configure(Log4JUtils.instance().findLoggerConfigFile());
		Log4JUtils.instance().prepareLogFile(Logger.getRootLogger());
	}
	
	public static void tsdump() {
		Tab.dump();
	}
	
	public static void main(String[] args) throws Exception {
		Logger log = Logger.getLogger(MJParserTest.class);
		
		File sourceCode = new File(args[0]);
		
		try (BufferedReader br = new BufferedReader(new FileReader(sourceCode))) {
			Yylex lexer = new Yylex(br);
			MJParser p = new MJParser(lexer);
	        Symbol s = p.parse();  //pocetak parsiranja
	        Program prog = (Program)(s.value);
	        
			log.info("Syntax tree:\n");
			log.info(prog.toString(" "));
	        
			
			
			Tab.init(); // izmenjen ispis
			
			Struct boolType = new Struct(Struct.Bool);
			Obj boolObj = Tab.insert(Obj.Type, "bool", boolType);
			boolObj.setAdr(-1);
			boolObj.setLevel(-1);
			
			Struct enumType = new Struct(Struct.Enum);
			Obj enumObj = Tab.insert(Obj.Type, "enum", enumType);
			enumObj.setAdr(-1);
			enumObj.setLevel(-1);
			
			SemanticAnalyzer semanticAnalyzer = new SemanticAnalyzer();
			
			prog.traverseBottomUp(semanticAnalyzer);
			
			tsdump();			
			
	        if (p.errorDetected || !semanticAnalyzer.passed()) {
	        	log.error("Parsiranje NIJE uspesno zavrseno!");
	        }
	        else {
	        	log.info("Parsiranje uspesno zavrseno!");
	        	
	        	File generatedCode = new File("test/program.obj");
	        	
	        	if(generatedCode.exists())
	        		generatedCode.delete();
	        	
	        	CodeGenerator codeGenerator = new CodeGenerator();
	        	prog.traverseBottomUp(codeGenerator);
	        	Code.dataSize = semanticAnalyzer.numOfGlobalVariables;
	        	Code.mainPc = codeGenerator.getMainAddr();
	        	Code.write(new FileOutputStream(generatedCode));
	        	
	        	log.info("Generisanje koda uspesno zavrseno!");
	        }
		}
	}
}
