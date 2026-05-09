package rs.ac.bg.etf.pp1;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Stack;

import javax.swing.text.Caret;

import org.apache.log4j.Logger;

import rs.etf.pp1.symboltable.Tab;

public class SemanticAnalyzer extends VisitorAdaptor {
	int numOfGlobalVariables;
	
	boolean errorDetected = false;
	Logger log = Logger.getLogger(getClass());
	
	Obj program = Tab.noObj;
	Struct enumerationType;
	Obj method = Tab.noObj;
	
	Obj currTypeObj = Tab.noObj;
		
	int value;
	Obj valueTypeObj = Tab.noObj;
	
	Obj intTypeObj = Tab.find("int");
	Obj charTypeObj = Tab.find("char");
	Obj boolTypeObj = Tab.find("bool");
	Obj[] cTypes = {intTypeObj, charTypeObj, boolTypeObj};
	List<Obj> constTypes = new ArrayList<>(Arrays.asList(cTypes));
	
	boolean mainDeclared = false;
	boolean returnExprStatement = false;
	
	List<Integer> enumValues;
	
	int forLoops = 0;
	int switchStatements = 0;
	
//	List<Struct> actualParamTypes = new ArrayList<>(); 
	Stack<List<Struct>> actualParamTypesStack = new Stack<>();
	
	private static enum ActualParamError{
		NoErr,
		DiffNumOfParams,
		DiffTypeOfParams;
	}
	
	Stack<List<Integer>> switchStatementCaseConstants = new Stack<>();
	
	private ActualParamError checkActualParams(Collection<Obj> FormalParams, List<Struct> ActualParamTypes) {
		int i = 0;
		
		for(Obj FormalParam : FormalParams) {
			if(FormalParam.getFpPos() != 1)
				continue;
			if(i >= ActualParamTypes.size())
				return ActualParamError.DiffNumOfParams;
			if(!ActualParamTypes.get(i++).assignableTo(FormalParam.getType()))
				return ActualParamError.DiffTypeOfParams;
		}
		
		if(i < ActualParamTypes.size())
			return ActualParamError.DiffNumOfParams;
		
		return ActualParamError.NoErr;
	}
	
	private String objToString(Obj obj) {
		return "; Obj(Kind = " + obj.getKind() + ", Type = " + obj.getType().getKind() + ", Adr = " + obj.getAdr() + ", Level = " + obj.getLevel() + ", FpPos = " + obj.getFpPos() + ")"; 
	}
	
	public void report_error(String message, SyntaxNode info) {
		errorDetected = true;
		StringBuilder msg = new StringBuilder(message);
		int line = (info == null) ? 0: info.getLine();
		if (line != 0)
			msg.append (" na liniji ").append(line);
		log.error(msg.toString());
	}

	public void report_info(String message, SyntaxNode info) {
		StringBuilder msg = new StringBuilder(message); 
		int line = (info == null) ? 0: info.getLine();
		if (line != 0)
			msg.append (" na liniji ").append(line);
		log.info(msg.toString());
	}
	
	public boolean passed() {
		return !errorDetected;
	}

	
	
	@Override
	public void visit(Program Program) {
		numOfGlobalVariables = Tab.currentScope().getnVars();
		
		if(!mainDeclared) {
			report_error("Main funkcija nije definisana!", Program);
			return;
		}
		
		Tab.chainLocalSymbols(program);
		Tab.closeScope();
	}
	
	@Override
	public void visit(ProgName ProgName) {
		Tab.chrObj.getLocalSymbols().forEach(param -> param.setFpPos(1));
		Tab.ordObj.getLocalSymbols().forEach(param -> param.setFpPos(1));
		Tab.lenObj.getLocalSymbols().forEach(param -> param.setFpPos(1));
		
		program = Tab.insert(Obj.Prog, ProgName.getPName(), Tab.noType);
		program.setAdr(-1);
		program.setLevel(-1);
		Tab.openScope();
	}
	
	@Override
	public void visit(Type Type) {
		Obj typeObj = Tab.find(Type.getTypeName());
		
		if (typeObj != Tab.noObj && typeObj.getKind() == Obj.Type)
			currTypeObj = typeObj;
		else {
			report_error("Tip podatka ne postoji: " + Type.getTypeName(), Type);
			currTypeObj = Tab.noObj;
		}
		
		Type.struct = currTypeObj.getType();
	}
	
	
	
	@Override
	public void visit(ConstantAssignment ConstantAssignment) {
		if(Tab.find(ConstantAssignment.getConstName()) != Tab.noObj)
			report_error("Podatak je ponovo deklarisan: " + ConstantAssignment.getConstName(), ConstantAssignment);
		else if (!constTypes.contains(currTypeObj))
			report_error("Nevalidan tip podatka : " + currTypeObj.getName() + ", za konstantu: " + ConstantAssignment.getConstName(), ConstantAssignment);
		else if (!valueTypeObj.getType().equals(currTypeObj.getType())) // assignableTo?, ali trazi se da bude ekvivalentan
			report_error("Nevalidan tip vrednosti : " + valueTypeObj.getName() + ", za konstantu: " + ConstantAssignment.getConstName(), ConstantAssignment);
		else {
			Obj constant = Tab.insert(Obj.Con, ConstantAssignment.getConstName(), currTypeObj.getType());
			constant.setAdr(value);
		}		
	}
	
	@Override
	public void visit(NumberConstant NumberConstant) {
		value = NumberConstant.getNum();
		valueTypeObj = intTypeObj;
	}
	
	@Override
	public void visit(CharConstant CharConstant) {
		value = CharConstant.getCh();
		valueTypeObj = charTypeObj;
	}
	
	@Override
	public void visit(BoolConstant BoolConstant) {
		value = BoolConstant.getBool();
		valueTypeObj = boolTypeObj;
	}
	
	private boolean isFinal = false;
	
	@Override
	public void visit(GoodGlobalVarDecl GoodGlobalVarDecl) {
		isFinal = false;
	}
	
	@Override
	public void visit(YesOptFinal YesOptFinal) {
		isFinal = true;
	}
	
	@Override
	public void visit(GoodGlobalVariableDeclaration GoodGlobalVariableDeclaration) {
		Obj arr;
		if(GoodGlobalVariableDeclaration.getOptArrBrack() instanceof YesArrBrack)
			if(Tab.find(GoodGlobalVariableDeclaration.getVarName()) != Tab.noObj)
				report_error("Podatak je ponovo deklarisan: " + GoodGlobalVariableDeclaration.getVarName(), GoodGlobalVariableDeclaration);
			else {
				arr = Tab.insert(Obj.Var, GoodGlobalVariableDeclaration.getVarName(), new Struct(Struct.Array, currTypeObj.getType()));
				if(isFinal)
					arr.setFpPos(1);
//				report_info(" " + arr.getAdr() + " " + arr.getFpPos() + " " + arr.getLevel(), GoodGlobalVariableDeclaration);
			}
		else {
			if(Tab.find(GoodGlobalVariableDeclaration.getVarName()) != Tab.noObj)
				report_error("Podatak je ponovo deklarisan: " + GoodGlobalVariableDeclaration.getVarName(), GoodGlobalVariableDeclaration);
			else
				Tab.insert(Obj.Var, GoodGlobalVariableDeclaration.getVarName(), currTypeObj.getType());	
		}
	}
	
	@Override
	public void visit(VariableDeclaration VariableDeclaration) {
		if(VariableDeclaration.getOptArrBrack() instanceof YesArrBrack)
			if(Tab.currentScope().findSymbol(VariableDeclaration.getVarName()) != null)
				report_error("Podatak je ponovo deklarisan: " + VariableDeclaration.getVarName(), VariableDeclaration);
			else
				Tab.insert(Obj.Var, VariableDeclaration.getVarName(), new Struct(Struct.Array, currTypeObj.getType()));
		else {
			if(Tab.currentScope().findSymbol(VariableDeclaration.getVarName()) != null)
				report_error("Podatak je ponovo deklarisan: " + VariableDeclaration.getVarName(), VariableDeclaration);
			else
				Tab.insert(Obj.Var, VariableDeclaration.getVarName(), currTypeObj.getType());	
		}
	}
	
	
	
	@Override
	public void visit(EnumDecl EnumDecl) {
		Tab.chainLocalSymbols(enumerationType);
		Tab.closeScope();
		
//		for(Obj val: enumerationType.getMembers())
//			report_info("Enum const:" + val.getAdr(), EnumDecl);
	}
	
	@Override
	public void visit(EnumName EnumName) {
		if(Tab.find(EnumName.getEnumName()) != Tab.noObj)
			report_error("Podatak je ponovo deklarisan: " + EnumName.getEnumName(), EnumName);
		else {
			enumerationType = new Struct(Struct.Enum);
			Tab.insert(Obj.Type, EnumName.getEnumName(), enumerationType);
			enumValues = new ArrayList<>();
			
			Tab.openScope();
		}
	}
	
	@Override
	public void visit(EnumInstance EnumInstance) {
		if(Tab.currentScope().findSymbol(EnumInstance.getInstName()) != null)
			report_error("Konstanta enumeracije sa istim nazivom je ponovo deklarisana: " + EnumInstance.getInstName(), EnumInstance);
		else {
			Obj instance = Tab.insert(Obj.Con, EnumInstance.getInstName(), Tab.intType);
			
			int val = -1;
			if(EnumInstance.getEnumAssignment() instanceof YesEnumAssignment) {				
				val = value;
				
				if(enumValues.contains(val)) {
					report_error("Konstanta enumeracije sa istom vrednoscu je vec deklarisana: " + EnumInstance.getInstName(), EnumInstance);
					return;
				}
			}
			else {
				int len = enumValues.size();
				
				if(len == 0)
					val = 0;
				else {
					val = enumValues.get(len - 1) + 1;
					
					while(enumValues.contains(val))
						++val;
				}
			}
			
			enumValues.add(val);
			instance.setAdr(val);
			instance.setLevel(2); // ovo je mozda suvisno?
		}
	}
	
	
	
	@Override
	public void visit(MethodDecl MethodDecl) {
//		Treba proveriti u vreme izvrsavanja, ne sada?
//		if(!returnExprStatement && !method.getType().equals(Tab.noType))
//			report_error("Funckija: " + method.getName() + " nema return naredbu!", MethodDecl);
		
		Tab.chainLocalSymbols(method);
		Tab.closeScope();
		
		method = Tab.noObj;
	}
	
	@Override
	public void visit(MethodName MethodName) {		
		if(MethodName.getMethName().equalsIgnoreCase("main")) {
			if(mainDeclared) {
				report_error("Funkcija main je vec deklarisana!", MethodName);
				return;
			}
			mainDeclared = true;
			
			if(!currTypeObj.getType().equals(Tab.noType)) {
				report_error("Tip main funkcije nije void! Definisan je tip: " + currTypeObj.getName(), MethodName);
				return;
			}
		}
		
		if(Tab.find(MethodName.getMethName()) != Tab.noObj)
			report_error("Funkcija je ponovo deklarisana: " + MethodName.getMethName(), MethodName);
		else {
			returnExprStatement = false;
			method = Tab.insert(Obj.Meth, MethodName.getMethName(), currTypeObj.getType().equals(Tab.noType) ? Tab.noType : currTypeObj.getType());
			Tab.openScope();
			
			// Za CodeGenerator
			MethodName.obj = method;
		}
	}
	
	@Override
	public void visit(VoidMethodType VoidMethodType) {
		currTypeObj = Tab.noObj;
	}
	
	
	
	@Override
	public void visit(GoodFormalParamDecl GoodFormalParamDecl) {
		if(GoodFormalParamDecl.getOptArrBrack() instanceof YesArrBrack)
			if(Tab.currentScope().findSymbol(GoodFormalParamDecl.getI2()) != null)
				report_error("Parametar je ponovo deklarisan: " + GoodFormalParamDecl.getI2(), GoodFormalParamDecl);
			else {
				Obj formalParam = Tab.insert(Obj.Var, GoodFormalParamDecl.getI2(), new Struct(Struct.Array, currTypeObj.getType()));
				formalParam.setFpPos(1);
				method.setLevel(method.getLevel() + 1);
			}
		else {
			if(Tab.currentScope().findSymbol(GoodFormalParamDecl.getI2()) != null)
				report_error("Parametar je ponovo deklarisan: " + GoodFormalParamDecl.getI2(), GoodFormalParamDecl);
			else {
				Obj formalParam = Tab.insert(Obj.Var, GoodFormalParamDecl.getI2(), currTypeObj.getType());
				formalParam.setFpPos(1);
				method.setLevel(method.getLevel() + 1);
			}
		}
	}
	
	@Override
	public void visit(YesFormPars YesFormPars) {
		if(method.getName().equalsIgnoreCase("main"))
			report_error("Definisana main funkcija sa argumentima!", YesFormPars);
	}
	
	
	
	
	
	
	
	
	
	@Override
	public void visit(IfStatement IfStatement) {
		if(!IfStatement.getIfCondition().struct.equals(boolTypeObj.getType()))
			report_error("Uslov if naredbe nije logickog tipa!", IfStatement);
	}
	
	@Override
	public void visit(GoodIfCondition GoodIfCondition) {
		GoodIfCondition.struct = GoodIfCondition.getCondition().struct;
	}
	
	@Override
	public void visit(BreakStatement BreakStatement) {
		if(forLoops <= 0 && switchStatements <= 0 && whileLoops <= 0)
			report_error("Koriscenje break naredbe izvan ciklusa ili visestrukog grananja!", BreakStatement);
	}
	
	@Override
	public void visit(ContinueStatement ContinueStatement) {
		if(forLoops <= 0 && whileLoops <= 0)
			report_error("Koriscenje continue naredbe izvan ciklusa!", ContinueStatement);
	}
	
	@Override
	public void visit(ReturnNoExpr ReturnNoExpr) {
		if(method == Tab.noObj)
			report_error("Return naredba pozvana van opsega funkcije!", ReturnNoExpr);
		else if(!method.getType().equals(Tab.noType))
			report_error("Funkcija " + method.getName() + " ne vraca vrednost!", ReturnNoExpr);
	}
	
	@Override
	public void visit(ReturnExpr ReturnExpr) {
		if(method == Tab.noObj)
			report_error("Return naredba pozvana van opsega funkcije!", ReturnExpr);
		else if(!ReturnExpr.getExpr().struct.equals(method.getType()))
			report_error("Funkcija " + method.getName() + " ima nevalidan tip u return naredbi.", ReturnExpr);
		
		returnExprStatement = true;
	}
	
	@Override
	public void visit(ReadStatement ReadStatement) {
		Obj designatorObj = ReadStatement.getDesignator().obj;
		
		if(designatorObj.getKind() != Obj.Var && designatorObj.getKind() != Obj.Elem)
			report_error("Nevalidan identifikator u naredbi inkrementiranja: " + designatorObj.getName(), ReadStatement);
		else if(!designatorObj.getType().equals(intTypeObj.getType()) && !designatorObj.getType().equals(charTypeObj.getType()) && !designatorObj.getType().equals(boolTypeObj.getType()))
			report_error("Tip promenljive u naredbi inkrementiranja nije validan: " + designatorObj.getName(), ReadStatement);
	}
	
	@Override
	public void visit(PrintStatement PrintStatement) {
		Struct exprType = PrintStatement.getPrintParams().struct;
		
		if(!exprType.equals(intTypeObj.getType()) && !exprType.equals(charTypeObj.getType()) && !exprType.equals(boolTypeObj.getType()) && exprType.getKind() != Struct.Array)
			report_error("Tip izraza u print naredbi nije validan!", PrintStatement);
	}
	
//	visit
	
	@Override
	public void visit(SinglePrintParam SinglePrintParam) {
		SinglePrintParam.struct = SinglePrintParam.getExpr().struct;
	}
	
	@Override
	public void visit(MorePrintParams MorePrintParams) {
		MorePrintParams.struct = MorePrintParams.getExpr().struct;
	}
	
	@Override
	public void visit(SwitchStatement SwitchStatement) {
		if(!SwitchStatement.getExpr().struct.equals(intTypeObj.getType()))
			report_error("Izraz u switch naredbi nije celobrojnog tipa!", SwitchStatement);
		
		switchStatementCaseConstants.pop();
		
		--switchStatements;
	}
	
	@Override
	public void visit(SwitchStatementBeginning SwitchStatementBeginning) {
		switchStatementCaseConstants.push(new ArrayList<>());
		
		++switchStatements;
	}
	
	@Override
	public void visit(MoreSwitchCases MoreSwitchCases) {
		if(switchStatementCaseConstants.peek().contains(MoreSwitchCases.getSwitchCaseNumberConstant().getNumberConstant().getNum()))
			report_error("Celobrojna konstanta je vec navedena u jednoj od grana switch naredbe: case: " + MoreSwitchCases.getSwitchCaseNumberConstant().getNumberConstant().getNum(), MoreSwitchCases);
		
		switchStatementCaseConstants.peek().add(MoreSwitchCases.getSwitchCaseNumberConstant().getNumberConstant().getNum());
	}
	
	@Override
	public void visit(ForStatement ForStatement) {
		if(!(ForStatement.getOptCondition() instanceof NoCondition) &&
				!ForStatement.getOptCondition().struct.equals(boolTypeObj.getType()))
			report_error("Uslov for naredbe nije logickog tipa!", ForStatement);
		--forLoops;
	}
	
	@Override
	public void visit(YesCondition YesCondition) {
		YesCondition.struct = YesCondition.getCondition().struct;
	}
	
	@Override
	public void visit(NoCondition NoCondition) { // moze se izbrisati, ali cisto za slucaj izmena da ne dodje do greske pri pristupu
		NoCondition.struct = Tab.noType;
	}
	
	@Override
	public void visit(ForStatementBeginning ForStatementBeginning) {
		++forLoops;
	}
	
	private int whileLoops = 0;
	
	@Override
	public void visit(WhileStatementBeginning WhileStatementBeginning) {
		++whileLoops;
	}
	
	@Override
	public void visit(WhileStatement WhileStatement) {
		if(!WhileStatement.getCondition().struct.equals(boolTypeObj.getType()))
			report_error("Uslov while naredbe nije logickog tipa!", WhileStatement);
		--whileLoops;
	}
	
	
	
	
	
	
	
	
	
	@Override
	public void visit(GoodDesignatorStatementAssignment GoodDesignatorStatementAssignment) {
		Obj designatorObj = GoodDesignatorStatementAssignment.getDesignator().obj;
		Struct exprType = GoodDesignatorStatementAssignment.getExpr().struct;
		
		{ // DETEKTOVANJE KORISCENJA SIMBOLA
			if(designatorObj != Tab.noObj) {
				boolean validType = exprType.assignableTo(designatorObj.getType()) || (exprType.equals(intTypeObj.getType()) && designatorObj.getType().getKind() == Struct.Enum);
				
				if(designatorObj.getKind() == Obj.Elem)
					report_info("Pristup elementu niza - " + designatorObj.getName() + objToString(designatorObj) + "; Validan tip: " + validType, GoodDesignatorStatementAssignment);
				else if(designatorObj.getFpPos() == 1)
					report_info("Formalni argument funkcije - " + designatorObj.getName() + objToString(designatorObj) + "; Validan tip: " + validType, GoodDesignatorStatementAssignment);
				else if(designatorObj.getKind() == Obj.Var && designatorObj.getLevel() == 0)
					report_info("Globalna promenljiva - " + designatorObj.getName() + objToString(designatorObj) + "; Validan tip: " + validType, GoodDesignatorStatementAssignment);
				else if(designatorObj.getKind() == Obj.Var && designatorObj.getLevel() != 0)
					report_info("Lokalna promenljiva - " + designatorObj.getName() + objToString(designatorObj) + "; Validan tip: " + validType, GoodDesignatorStatementAssignment);
			}
		}
		
		if(designatorObj.getKind() != Obj.Var && designatorObj.getKind() != Obj.Elem)
			report_error("Nevalidan identifikator u naredbi dodele: " + designatorObj.getName(), GoodDesignatorStatementAssignment);
		else if(!exprType.assignableTo(designatorObj.getType()) && !(exprType.equals(intTypeObj.getType()) && designatorObj.getType().getKind() == Struct.Enum)) // ZA DODELU CELOBROJNE VREDNOSTI ENUM PROMENLJIVOJ. DA ILI NE?
			report_error("Tip izraza u naredbi dodele nije validan: " + designatorObj.getName(), GoodDesignatorStatementAssignment);
	}
	
	@Override
	public void visit(FunctionCall FunctionCall) {
		Obj methodObj = FunctionCall.getFunctionCallDesignator().obj;
		
		{ // DETEKTOVANJE KORISCENJA SIMBOLA
			if(methodObj != Tab.noObj) {
				if(methodObj.getKind() == Obj.Meth)
					report_info("Poziv globalne funkcije - " + methodObj.getName() + objToString(methodObj), FunctionCall);
			}
		}
		
		if(methodObj.getKind() != Obj.Meth)
			report_error("Pozvana metoda nije deklarisana: " + methodObj.getName(), FunctionCall);
		else { 
			switch(checkActualParams(methodObj.getLocalSymbols(), actualParamTypesStack.peek())) {
				case DiffNumOfParams:
					report_error("Broj parametara u pozivu funkcije nije odgovarajuci: " + methodObj.getName(), FunctionCall);
					break;
				case DiffTypeOfParams:
					report_error("Tipovi parametara u pozivu funkcije nisu odgovarajuci: " + methodObj.getName(), FunctionCall);
					break;
				default:
					break;
			}
		}
		
		actualParamTypesStack.pop();
	}
	
	@Override
	public void visit(IncStatement IncStatement) {
		Obj designatorObj = IncStatement.getDesignator().obj;
		
		{ // DETEKTOVANJE KORISCENJA SIMBOLA
			if(designatorObj != Tab.noObj) {
				boolean validType = designatorObj.getType().equals(intTypeObj.getType());
				
				if(designatorObj.getKind() == Obj.Elem)
					report_info("Pristup elementu niza - " + designatorObj.getName() + objToString(designatorObj) + "; Validan tip: " + validType, IncStatement);
				else if(designatorObj.getFpPos() == 1)
					report_info("Formalni argument funkcije - " + designatorObj.getName() + objToString(designatorObj) + "; Validan tip: " + validType, IncStatement);
				else if(designatorObj.getKind() == Obj.Var && designatorObj.getLevel() == 0)
					report_info("Globalna promenljiva - " + designatorObj.getName() + objToString(designatorObj) + "; Validan tip: " + validType, IncStatement);
				else if(designatorObj.getKind() == Obj.Var && designatorObj.getLevel() != 0)
					report_info("Lokalna promenljiva - " + designatorObj.getName() + objToString(designatorObj) + "; Validan tip: " + validType, IncStatement);
			}
		}
		
		if(designatorObj.getKind() != Obj.Var && designatorObj.getKind() != Obj.Elem)
			report_error("Nevalidan identifikator u naredbi inkrementiranja: " + designatorObj.getName(), IncStatement);
		else if(!designatorObj.getType().equals(intTypeObj.getType()))
			report_error("Tip promenljive u naredbi inkrementiranja nije validan: " + designatorObj.getName(), IncStatement);
	}
	
	@Override
	public void visit(DecStatement DecStatement) {
		Obj designatorObj = DecStatement.getDesignator().obj;
		
		{ // DETEKTOVANJE KORISCENJA SIMBOLA
			if(designatorObj != Tab.noObj) {
				boolean validType = designatorObj.getType().equals(intTypeObj.getType());
				
				if(designatorObj.getKind() == Obj.Elem)
					report_info("Pristup elementu niza - " + designatorObj.getName() + objToString(designatorObj) + "; Validan tip: " + validType, DecStatement);
				else if(designatorObj.getFpPos() == 1)
					report_info("Formalni argument funkcije - " + designatorObj.getName() + objToString(designatorObj) + "; Validan tip: " + validType, DecStatement);
				else if(designatorObj.getKind() == Obj.Var && designatorObj.getLevel() == 0)
					report_info("Globalna promenljiva - " + designatorObj.getName() + objToString(designatorObj) + "; Validan tip: " + validType, DecStatement);
				else if(designatorObj.getKind() == Obj.Var && designatorObj.getLevel() != 0)
					report_info("Lokalna promenljiva - " + designatorObj.getName() + objToString(designatorObj) + "; Validan tip: " + validType, DecStatement);
			}
		}
		
		if(designatorObj.getKind() != Obj.Var && designatorObj.getKind() != Obj.Elem)
			report_error("Nevalidan identifikator u naredbi dekrementiranja: " + designatorObj.getName(), DecStatement);
		else if(!designatorObj.getType().equals(intTypeObj.getType()))
			report_error("Tip promenljive u naredbi dekrementiranja nije validan: " + designatorObj.getName(), DecStatement);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@Override
	public void visit(Condition Condition) {
		Condition.struct = Condition.getConditionHelper().struct;
	}
	
	@Override
	public void visit(MoreConditions MoreConditions) {
		if(!MoreConditions.getConditionHelper().struct.equals(MoreConditions.getCondTerm().struct) ||
				!MoreConditions.getConditionHelper().struct.equals(boolTypeObj.getType())) {
			report_error("Neodgovarajuci tipovi podataka u logickom izrazu!", MoreConditions);
			MoreConditions.struct = Tab.noType;
		}
		else
			MoreConditions.struct = MoreConditions.getConditionHelper().struct;
	}
	
	@Override
	public void visit(SingleCondition SingleCondition) {
		SingleCondition.struct = SingleCondition.getCondTerm().struct;
	}
	
	@Override
	public void visit(CondTerm CondTerm) {
		CondTerm.struct = CondTerm.getCondTermHelper().struct;
	}
	
	@Override
	public void visit(MoreCondTerms MoreCondTerms) {
		if(!MoreCondTerms.getCondTermHelper().struct.equals(MoreCondTerms.getCondFact().struct) ||
				!MoreCondTerms.getCondTermHelper().struct.equals(boolTypeObj.getType())) {
			report_error("Neodgovarajuci tipovi podataka u logickom izrazu!", MoreCondTerms);
			MoreCondTerms.struct = Tab.noType;
		}
		else
			MoreCondTerms.struct = MoreCondTerms.getCondTermHelper().struct;
	}
	
	@Override
	public void visit(SingleCondTerm SingleCondTerm) {
		SingleCondTerm.struct = SingleCondTerm.getCondFact().struct;
	}
	
	@Override
	public void visit(RelopCondFact RelopCondFact) {
		if(!RelopCondFact.getTermExpr().struct.compatibleWith(RelopCondFact.getTermExpr1().struct)) {
			report_error("Neodgovarajuci tipovi podataka u relacionom izrazu!", RelopCondFact);
			RelopCondFact.struct = Tab.noType;
		}
		else if((RelopCondFact.getTermExpr().struct.getKind() == Struct.Array ||
				RelopCondFact.getTermExpr1().struct.getKind() == Struct.Array) && !(
						RelopCondFact.getRelop() instanceof RelopEq || 
						RelopCondFact.getRelop() instanceof RelopInEq)) {
			report_error("Nedozvoljen relacioni operator u izrazu sa promenljivom tipa niz!", RelopCondFact);
			RelopCondFact.struct = Tab.noType;
		}
		else
			RelopCondFact.struct = boolTypeObj.getType();
	}
	
	@Override
	public void visit(SingleCondFact SingleCondFact) {
		SingleCondFact.struct = SingleCondFact.getTermExpr().struct;
	}
	
	
	
	
	
	@Override
	public void visit(TermOpExpr TermOpExpr) {
		TermOpExpr.struct = TermOpExpr.getTermExpr().struct;
	}
	
	@Override
	public void visit(ConditionExpr ConditionExpr) {
		if(!ConditionExpr.getCondition().struct.equals(boolTypeObj.getType())) {
			report_error("Uslov naredbe nije logickog tipa!", ConditionExpr);
			ConditionExpr.struct = Tab.noType;
		}
		else if(!ConditionExpr.getExpr().struct.equals(ConditionExpr.getExpr1().struct)){
			report_error("Moguci tipovi ternarnog izraza nisu isti!", ConditionExpr);
			ConditionExpr.struct = Tab.noType;
		}
		else
			ConditionExpr.struct = ConditionExpr.getExpr().struct;
	}	
	
	
	
	@Override
	public void visit(MoreExprs MoreExprs) {
		if(!MoreExprs.getTermExpr().struct.equals(MoreExprs.getTerm().struct) || !MoreExprs.getTerm().struct.equals(intTypeObj.getType())) {
			report_error("Neodgovarajuci tipovi u izrazu!", MoreExprs);
			MoreExprs.struct = Tab.noType;
		}
		else
			MoreExprs.struct = intTypeObj.getType();
	}
	
	@Override
	public void visit(SingleExpr SingleExpr) {
		SingleExpr.struct = SingleExpr.getTerm().struct;
	}
	
	
	
	@Override
	public void visit(MoreTerms MoreTerms) {
		if(!MoreTerms.getTerm().struct.equals(MoreTerms.getUnaryFactor().struct) || !MoreTerms.getTerm().struct.equals(intTypeObj.getType())) {
			report_error("Neodgovarajuci tipovi u izrazu!", MoreTerms);
			MoreTerms.struct = Tab.noType;
		}
		else
			MoreTerms.struct = intTypeObj.getType();
	}
	
	@Override
	public void visit(SingleTerm SingleTerm) {
		SingleTerm.struct = SingleTerm.getUnaryFactor().struct;
	}
	
	
	
	@Override
	public void visit(YesUnaryFactor YesUnaryFactor) {
		if (!YesUnaryFactor.getFactor().struct.equals(intTypeObj.getType())) {
			report_error("Unarna negacija nevalidne vrednosti!", YesUnaryFactor);
			YesUnaryFactor.struct = Tab.noType;
		}
		else
			YesUnaryFactor.struct = YesUnaryFactor.getFactor().struct;
	}
	
	@Override
	public void visit(NoUnaryFactor NoUnaryFactor) {
		NoUnaryFactor.struct = NoUnaryFactor.getFactor().struct;
	}
	
	
	
	
	
	@Override
	public void visit(ValueFactor ValueFactor) {
		Obj designatorObj = ValueFactor.getDesignator().obj;

		{ // DETEKTOVANJE KORISCENJA SIMBOLA
			if(designatorObj != Tab.noObj) {
				if(designatorObj.getKind() == Obj.Elem)
					report_info("Pristup elementu niza - " + designatorObj.getName() + objToString(designatorObj), ValueFactor);
				else if(designatorObj.getFpPos() == 1)
					report_info("Formalni argument funkcije - " + designatorObj.getName() + objToString(designatorObj), ValueFactor);
				else if(designatorObj.getKind() == Obj.Var && designatorObj.getLevel() == 0)
					report_info("Globalna promenljiva - " + designatorObj.getName() + objToString(designatorObj), ValueFactor);
				else if(designatorObj.getKind() == Obj.Var && designatorObj.getLevel() != 0)
					report_info("Lokalna promenljiva - " + designatorObj.getName() + objToString(designatorObj), ValueFactor);
			}
		}
		
		if(designatorObj.getType().getKind() == Struct.Enum)
			ValueFactor.struct = intTypeObj.getType();
		else
			ValueFactor.struct = designatorObj.getType();
	}
	
	@Override
	public void visit(MethodFactor MethodFactor) {
		Obj methodObj = MethodFactor.getFunctionCallDesignator().obj;
		
		{ // DETEKTOVANJE KORISCENJA SIMBOLA
			if(methodObj != Tab.noObj) {
				if(methodObj.getKind() == Obj.Meth)
					report_info("Poziv globalne funkcije - " + methodObj.getName() + objToString(methodObj), MethodFactor);
			}
		}
		
		if(methodObj.getKind() != Obj.Meth) {
			report_error("Pozvana metoda nije deklarisana: " + methodObj.getName(), MethodFactor);
			MethodFactor.struct = Tab.noType;
		}
		else {
			switch(checkActualParams(methodObj.getLocalSymbols(), actualParamTypesStack.peek())) {
				case DiffNumOfParams:
					report_error("Broj parametara u pozivu funkcije nije odgovarajuci: " + methodObj.getName(), MethodFactor);
					MethodFactor.struct = Tab.noType;
					break;
				case DiffTypeOfParams:
					report_error("Tipovi parametara u pozivu funkcije nisu odgovarajuci: " + methodObj.getName(), MethodFactor);
					MethodFactor.struct = Tab.noType;
					break;
				default:
					MethodFactor.struct = methodObj.getType();
					break;
			}
		}
		
		actualParamTypesStack.pop();
	}
	
	@Override
	public void visit(FunctionCallDesignator FunctionCallDesignator) {
		FunctionCallDesignator.obj = FunctionCallDesignator.getDesignator().obj;
		
		actualParamTypesStack.push(new ArrayList<>());
	}
	
	@Override
	public void visit(NumberFactor NumberFactor) {
		NumberFactor.struct = intTypeObj.getType();
	}
	
	@Override
	public void visit(CharFactor CharFactor) {
		CharFactor.struct = charTypeObj.getType();
	}
	
	@Override
	public void visit(BoolFactor BoolFactor) {
		BoolFactor.struct = boolTypeObj.getType();
	}
	
	@Override
	public void visit(NewFactor NewFactor) {
		if(!NewFactor.getExpr().struct.equals(intTypeObj.getType())) {
			report_error("Broj elemenata niza nije celobrojan tip!", NewFactor);
			NewFactor.struct = Tab.noType;
		}
		else
			NewFactor.struct = new Struct(Struct.Array, currTypeObj.getType());
	}
	
	@Override
	public void visit(ExprFactor ExprFactor) {
		ExprFactor.struct = ExprFactor.getExpr().struct;
	}
	
	
	
	@Override
	public void visit(MoreActualParams MoreActualParams) {
		actualParamTypesStack.peek().add(MoreActualParams.getExpr().struct);
	}
	
	@Override
	public void visit(SingleActualParam SingleActualParam) {
		actualParamTypesStack.peek().add(SingleActualParam.getExpr().struct);
	}
	
	
	
	@Override
	public void visit(SimpleDesignator SimpleDesignator) {
		Obj designatorObj = Tab.find(SimpleDesignator.getName());
		
		{ // DETEKTOVANJE KORISCENJA SIMBOLA
			if(designatorObj == Tab.noObj)
				report_info("Simbol ne postoji - " + SimpleDesignator.getName(), SimpleDesignator);
		}
		
		if(designatorObj == Tab.noObj) {
			report_error("Ime nije deklarisano: " + SimpleDesignator.getName(), SimpleDesignator);
			SimpleDesignator.obj = Tab.noObj;
		}
		else if(designatorObj.getKind() == Obj.Prog || designatorObj.getKind() == Obj.Type || designatorObj.getKind() == Obj.Elem || designatorObj.getKind() == Obj.Fld) {
			report_error("Nevalidni tip identifikatora: " + SimpleDesignator.getName(), SimpleDesignator);
			SimpleDesignator.obj = Tab.noObj;
		}
		else
			SimpleDesignator.obj = designatorObj;
	}
	
	private Obj isFieldInEnum(Collection<Obj> EnumFields, String Ident) {
		for (Obj field : EnumFields)
			if(field.getName().equals(Ident))
				return field;
				
		return Tab.noObj;
	}
	
	@Override
	public void visit(EnumInstanceDesignator EnumInstanceDesignator) {
		Obj designatorEnumObj = Tab.find(EnumInstanceDesignator.getI1());
		
		{ // DETEKTOVANJE KORISCENJA SIMBOLA
			Obj field = Tab.noObj;
			if(designatorEnumObj == Tab.noObj)
				report_info("Simbol ne postoji - " + EnumInstanceDesignator.getI1(), EnumInstanceDesignator);
			else {
				field = isFieldInEnum(designatorEnumObj.getType().getMembers(), EnumInstanceDesignator.getI2());
				if (field == Tab.noObj)
					report_info("Simbol ne postoji - " + EnumInstanceDesignator.getI2(), EnumInstanceDesignator);
				else
					report_info("Simbolicka konstanta - " + designatorEnumObj.getName() + "." + field.getName() + objToString(field), EnumInstanceDesignator);
			}
		}
		
		if(designatorEnumObj == Tab.noObj) {
			report_error("Ime nije deklarisano: " + EnumInstanceDesignator.getI1(), EnumInstanceDesignator);
			EnumInstanceDesignator.obj = Tab.noObj;
		}
		else if(designatorEnumObj.getKind() != Obj.Type || designatorEnumObj.getType().getKind() != Struct.Enum) {
			report_error("Nevalidni tip identifikatora: " + EnumInstanceDesignator.getI1(), EnumInstanceDesignator);
			EnumInstanceDesignator.obj = Tab.noObj;
		}
		else{
			Obj field = isFieldInEnum(designatorEnumObj.getType().getMembers(), EnumInstanceDesignator.getI2());
			
			if(field == Tab.noObj) {
				report_error("Ne postoji trazena enum konstanta: " + EnumInstanceDesignator.getI1() + "." + EnumInstanceDesignator.getI2(), EnumInstanceDesignator);
				EnumInstanceDesignator.obj = Tab.noObj;
			}
			else
				EnumInstanceDesignator.obj = field;
		}
	}
	
	@Override
	public void visit(LengthDesignator LengthDesignator) {
		Obj designatorArrObj = LengthDesignator.getArrayDesignatorNameLength().obj;
		
		if(designatorArrObj == Tab.noObj)
			LengthDesignator.obj = Tab.noObj;
		else
			LengthDesignator.obj = new Obj(Obj.Con, LengthDesignator.getArrayDesignatorNameLength().getI1() + "_length", Tab.intType);
//			LengthDesignator.obj = intTypeObj;
	}
	
	@Override
	public void visit(ArrayDesignatorNameLength ArrayDesignatorNameLength) {
		Obj designatorArrObj = Tab.find(ArrayDesignatorNameLength.getI1());
		
		if(designatorArrObj == Tab.noObj) {
			report_error("Ime nije deklarisano: " + ArrayDesignatorNameLength.getI1(), ArrayDesignatorNameLength);
			ArrayDesignatorNameLength.obj = Tab.noObj;
		}
		else if(designatorArrObj.getKind() != Obj.Var || designatorArrObj.getType().getKind() != Struct.Array) {
			report_error("Nevalidni tip identifikatora: " + ArrayDesignatorNameLength.getI1(), ArrayDesignatorNameLength);
			ArrayDesignatorNameLength.obj = Tab.noObj;
		}
		else
			ArrayDesignatorNameLength.obj = designatorArrObj;
	}
	
	@Override
	public void visit(ArrayDesignator ArrayDesignator) {
		Obj designatorArrObj = ArrayDesignator.getArrayDesignatorNameArray().obj;
		
		{ // DETEKTOVANJE KORISCENJA SIMBOLA
			if(designatorArrObj == Tab.noObj)
				report_info("Simbol ne postoji - " + ArrayDesignator.getArrayDesignatorNameArray().getI1(), ArrayDesignator);
		}
		
		if(designatorArrObj == Tab.noObj)
			ArrayDesignator.obj = Tab.noObj;
		else if(!ArrayDesignator.getExpr().struct.equals(intTypeObj.getType())) {
			report_error("Niz se indeksira neodgovarajucim tipom: " + ArrayDesignator.getArrayDesignatorNameArray().getI1(), ArrayDesignator);
			ArrayDesignator.obj = Tab.noObj;
		}
		else
			ArrayDesignator.obj = new Obj(Obj.Elem, "el_" + designatorArrObj.getName(), designatorArrObj.getType().getElemType());
	}
	
	@Override
	public void visit(ArrayDesignatorNameArray ArrayDesignatorNameArray) {
		Obj designatorArrObj = Tab.find(ArrayDesignatorNameArray.getI1());
		
		if(designatorArrObj == Tab.noObj) {
			report_error("Ime nije deklarisano: " + ArrayDesignatorNameArray.getI1(), ArrayDesignatorNameArray);
			ArrayDesignatorNameArray.obj = Tab.noObj;
		}
		else if(designatorArrObj.getKind() != Obj.Var || designatorArrObj.getType().getKind() != Struct.Array) {
			report_error("Nevalidni tip identifikatora: " + ArrayDesignatorNameArray.getI1(), ArrayDesignatorNameArray);
			ArrayDesignatorNameArray.obj = Tab.noObj;
		}
		else
			ArrayDesignatorNameArray.obj = designatorArrObj;
	}
	
	@Override
	public void visit(MaxArrElem MaxArrElem) {
		if(MaxArrElem.getDesignator().obj.getType().getKind() != Struct.Array || (!MaxArrElem.getDesignator().obj.getType().getElemType().equals(Tab.intType) && !MaxArrElem.getDesignator().obj.getType().getElemType().equals(Tab.charType))) {
			MaxArrElem.struct = Tab.noType;
			report_error("Operator # nad promenljivom koja nije niz: " + MaxArrElem.getDesignator().obj.getName(), MaxArrElem);
		}
		else
			MaxArrElem.struct = MaxArrElem.getDesignator().obj.getType().getElemType();
	}
	
	@Override
	public void visit(CaretStatement CaretStatement) {
		if(CaretStatement.getDesignator().obj.getType().getKind() != Struct.Array || !CaretStatement.getDesignator().obj.getType().getElemType().equals(Tab.intType))
			report_error("Operator ^ nad promenljivom koja nije niz, ili los tip niza: " + CaretStatement.getDesignator().obj.getName(), CaretStatement);
			
	}
	
	@Override
	public void visit(ForEachContent ForEachContent) {
		if(ForEachContent.getDesignator1().obj.getType().getKind() != Struct.Array || !ForEachContent.getDesignator().obj.getType().equals(ForEachContent.getDesignator1().obj.getType().getElemType()))
			report_error("Ne valja for each: " + ForEachContent.getDesignator1().obj.getName(), ForEachContent);
	}
}
