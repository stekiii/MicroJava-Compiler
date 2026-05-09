package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;

import rs.ac.bg.etf.pp1.ast.AddopMinus;
import rs.ac.bg.etf.pp1.ast.AddopPlus;
import rs.ac.bg.etf.pp1.ast.ArrayDesignatorNameArray;
import rs.ac.bg.etf.pp1.ast.ArrayDesignatorNameLength;
import rs.ac.bg.etf.pp1.ast.Assignop;
import rs.ac.bg.etf.pp1.ast.BoolFactor;
import rs.ac.bg.etf.pp1.ast.BreakStatement;
import rs.ac.bg.etf.pp1.ast.CaretStatement;
import rs.ac.bg.etf.pp1.ast.CharFactor;
import rs.ac.bg.etf.pp1.ast.CondTerm;
import rs.ac.bg.etf.pp1.ast.Condition;
import rs.ac.bg.etf.pp1.ast.ConditionExpr;
import rs.ac.bg.etf.pp1.ast.ConditionExprColon;
import rs.ac.bg.etf.pp1.ast.ContinueStatement;
import rs.ac.bg.etf.pp1.ast.DecStatement;
import rs.ac.bg.etf.pp1.ast.ElseStatementElseKeyword;
import rs.ac.bg.etf.pp1.ast.ForEach;
import rs.ac.bg.etf.pp1.ast.ForEachContent;
import rs.ac.bg.etf.pp1.ast.ForStatement;
import rs.ac.bg.etf.pp1.ast.ForStatementBeginning;
import rs.ac.bg.etf.pp1.ast.FunctionCall;
import rs.ac.bg.etf.pp1.ast.GoodDesignatorStatementAssignment;
import rs.ac.bg.etf.pp1.ast.IncStatement;
import rs.ac.bg.etf.pp1.ast.LbraceBeforeCases;
import rs.ac.bg.etf.pp1.ast.LengthDesignator;
import rs.ac.bg.etf.pp1.ast.MaxArrElem;
import rs.ac.bg.etf.pp1.ast.MethodDecl;
import rs.ac.bg.etf.pp1.ast.MethodFactor;
import rs.ac.bg.etf.pp1.ast.MethodName;
import rs.ac.bg.etf.pp1.ast.MoreExprs;
import rs.ac.bg.etf.pp1.ast.MorePrintParams;
import rs.ac.bg.etf.pp1.ast.MoreTerms;
import rs.ac.bg.etf.pp1.ast.MulopDiv;
import rs.ac.bg.etf.pp1.ast.MulopMod;
import rs.ac.bg.etf.pp1.ast.MulopMul;
import rs.ac.bg.etf.pp1.ast.NewFactor;
import rs.ac.bg.etf.pp1.ast.NoCondition;
import rs.ac.bg.etf.pp1.ast.NoElseStatement;
import rs.ac.bg.etf.pp1.ast.NumberFactor;
import rs.ac.bg.etf.pp1.ast.ProgName;
import rs.ac.bg.etf.pp1.ast.ReadStatement;
import rs.ac.bg.etf.pp1.ast.Relop;
import rs.ac.bg.etf.pp1.ast.RelopCondFact;
import rs.ac.bg.etf.pp1.ast.RelopEq;
import rs.ac.bg.etf.pp1.ast.RelopGt;
import rs.ac.bg.etf.pp1.ast.RelopGte;
import rs.ac.bg.etf.pp1.ast.RelopInEq;
import rs.ac.bg.etf.pp1.ast.RelopLt;
import rs.ac.bg.etf.pp1.ast.RelopLte;
import rs.ac.bg.etf.pp1.ast.ReturnExpr;
import rs.ac.bg.etf.pp1.ast.ReturnMethodType;
import rs.ac.bg.etf.pp1.ast.ReturnNoExpr;
import rs.ac.bg.etf.pp1.ast.RparenBeforeStatement;
import rs.ac.bg.etf.pp1.ast.SemiBeforeOptCondition;
import rs.ac.bg.etf.pp1.ast.SemiBeforeOptDesignatorStatement;
import rs.ac.bg.etf.pp1.ast.SingleCondFact;
import rs.ac.bg.etf.pp1.ast.SinglePrintParam;
import rs.ac.bg.etf.pp1.ast.SwitchCaseNumberConstant;
import rs.ac.bg.etf.pp1.ast.SwitchStatement;
import rs.ac.bg.etf.pp1.ast.SwitchStatementBeginning;
import rs.ac.bg.etf.pp1.ast.ValueFactor;
import rs.ac.bg.etf.pp1.ast.VisitorAdaptor;
import rs.ac.bg.etf.pp1.ast.WhileStatement;
import rs.ac.bg.etf.pp1.ast.WhileStatementBeginning;
import rs.ac.bg.etf.pp1.ast.YesElseStatement;
import rs.ac.bg.etf.pp1.ast.YesUnaryFactor;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class CodeGenerator extends VisitorAdaptor {

	private int mainPc = -1;
	
	public int getMainAddr() {
		return mainPc;
	}	
	
	private int getRelopCode(Relop relop) {
		if(relop instanceof RelopEq)
			return Code.eq;
		else if(relop instanceof RelopInEq)
			return Code.ne;
		else if(relop instanceof RelopGt)
			return Code.gt;
		else if(relop instanceof RelopGte)
			return Code.ge;
		else if(relop instanceof RelopLt)
			return Code.lt;
		else if(relop instanceof RelopLte)
			return Code.le;
		return -1;
	}
	
	@Override
	public void visit(ProgName ProgName) {
		Obj chrMeth = Tab.find("chr");
		Obj ordMeth = Tab.find("ord");
		Obj lenMeth = Tab.find("len");
		
		chrMeth.setAdr(Code.pc);
		ordMeth.setAdr(Code.pc);
		
		Code.put(Code.enter);
		Code.put(1);
		Code.put(1);
		Code.put(Code.load_n);
		Code.put(Code.exit);
		Code.put(Code.return_);
		
		
		lenMeth.setAdr(Code.pc);
		
		Code.put(Code.enter);
		Code.put(1);
		Code.put(1);
		Code.put(Code.load_n);
		Code.put(Code.arraylength);
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	
	
	
	@Override
	public void visit(MethodName MethodName) {
		MethodName.obj.setAdr(Code.pc);
		if(MethodName.obj.getName().equalsIgnoreCase("main"))
			this.mainPc = MethodName.obj.getAdr();
		Code.put(Code.enter);
		Code.put(MethodName.obj.getLevel());
		Code.put(MethodName.obj.getLocalSymbols().size());
	}
	
	@Override
	public void visit(MethodDecl MethodDecl) {
		if(MethodDecl.getMethodType() instanceof ReturnMethodType) {
			Code.put(Code.trap);
			Code.put(1);
		}
		else {
			Code.put(Code.exit);
			Code.put(Code.return_);
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	@Override
	public void visit(ReturnNoExpr ReturnNoExpr) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	@Override
	public void visit(ReturnExpr ReturnExpr) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	@Override
	public void visit(ReadStatement ReadStatement) {
		if(ReadStatement.getDesignator().obj.getType().equals(Tab.charType))
			Code.put(Code.bread);
		else
			Code.put(Code.read);
		Code.store(ReadStatement.getDesignator().obj);
	}
	
	@Override
	public void visit(MorePrintParams MorePrintParams) {
		Code.loadConst(MorePrintParams.getNumberConstant().getNum());
		if(MorePrintParams.struct.getKind() == Struct.Array) {
			// Na steku je adresa niza, i konstant koja je gore ucitana
			
			if(MorePrintParams.struct.getElemType().equals(Tab.charType)) {
				Code.put(Code.baload);
				Code.loadConst(0);
				Code.put(Code.bprint);
			}
			else {
				Code.put(Code.aload);
				Code.loadConst(0);
				Code.put(Code.print);
			}
		}
		else if(MorePrintParams.struct.equals(Tab.charType))
			Code.put(Code.bprint);
		else
			Code.put(Code.print);
	}
	
	@Override
	public void visit(SinglePrintParam SinglePrintParam) {
		
		
		if(SinglePrintParam.struct.getKind() == Struct.Array) {
			// Na steku je adresa niza
			
			Code.loadConst(0);
			
			int loopAdr = Code.pc;
			
			Code.put(Code.dup2);
			Code.put(Code.pop);
			Code.put(Code.arraylength);
			
			Code.put(Code.dup2);
			
			Code.putFalseJump(Code.lt, 0);
			int adr = Code.pc - 2;
			
			Code.put(Code.pop);
			Code.put(Code.dup2);
			
			if(SinglePrintParam.struct.getElemType().equals(Tab.charType)) {
				Code.put(Code.baload);
				Code.loadConst(0);
				Code.put(Code.bprint);
			}
			else {
				Code.put(Code.aload);
				Code.loadConst(0);
				Code.put(Code.print);
				
				Code.loadConst(32); // razmak, cisto onako
				Code.loadConst(0);
				Code.put(Code.bprint);
			}
			
			Code.loadConst(1);
			Code.put(Code.add);
			
			Code.putJump(loopAdr);
			
			Code.fixup(adr);
			
			Code.put(Code.pop);
			Code.put(Code.pop);
			Code.put(Code.pop);
		}
		else if(SinglePrintParam.struct.equals(Tab.charType)) {
			Code.loadConst(0);
			Code.put(Code.bprint);
		}
		else {
			Code.loadConst(0);
			Code.put(Code.print);
		}
			
	}
	
	
	
	
	@Override
	public void visit(GoodDesignatorStatementAssignment GoodDesignatorStatementAssignment) {
		if(GoodDesignatorStatementAssignment.getDesignator().obj.getKind() != Obj.Elem || isFinalArr == false)
			Code.store(GoodDesignatorStatementAssignment.getDesignator().obj);
		else {
			Code.put(Code.dup_x2);
			Code.put(Code.pop);
			Code.put(Code.dup_x2);
			Code.put(Code.dup2);
			Code.put(Code.pop);
			Code.put(Code.arraylength);
			Code.loadConst(2);
			Code.put(Code.div);
			Code.put(Code.add);
			Code.put(Code.dup2);
			if(GoodDesignatorStatementAssignment.getDesignator().obj.getType().equals(Tab.charType))
				Code.put(Code.baload);
			else
				Code.put(Code.aload);
			Code.loadConst(1);
			
			Code.putFalseJump(Code.eq, 0);
			int allowedWriteAdr = Code.pc - 2;
			
			Code.put(Code.trap);
			Code.put(2);
			
			Code.fixup(allowedWriteAdr);
			Code.put(Code.dup2);
			Code.loadConst(1);
			if(GoodDesignatorStatementAssignment.getDesignator().obj.getType().equals(Tab.charType))
				Code.put(Code.bastore);
			else
				Code.put(Code.astore);
			Code.put(Code.pop);
			Code.put(Code.dup_x2);
			Code.put(Code.pop);
			if(GoodDesignatorStatementAssignment.getDesignator().obj.getType().equals(Tab.charType))
				Code.put(Code.bastore);
			else
				Code.put(Code.astore);
		}
		
		isFinalArr = false;
	}
	
	@Override
	public void visit(FunctionCall FunctionCall) {
		int jumpOffs = FunctionCall.getFunctionCallDesignator().obj.getAdr() - Code.pc;
		
		Code.put(Code.call);
		Code.put2(jumpOffs);
		
		if(!FunctionCall.getFunctionCallDesignator().obj.getType().equals(Tab.noType))
			Code.put(Code.pop);
	}
	
	@Override
	public void visit(IncStatement IncStatement) {
		Obj des = IncStatement.getDesignator().obj;
		if(des.getKind() == Obj.Elem)
			Code.put(Code.dup2);
			
		Code.load(des);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.store(des);
	}
	
	@Override
	public void visit(DecStatement DecStatement) {
		Obj des = DecStatement.getDesignator().obj;
		if(des.getKind() == Obj.Elem)
			Code.put(Code.dup2);
			
		Code.load(des);
		Code.loadConst(1);
		Code.put(Code.sub);
		Code.store(des);
	}
	
	
	
	
	private Stack<Integer> afterElseAddressesForFixing = new Stack<>();
	private Stack<Integer> elseAddressesForFixing = new Stack<>();
	private ArrayList<Integer> thenAddressesForFixing = new ArrayList<>();
	private ArrayList<Integer> nextCondAddressesForFixing = new ArrayList<>();
		
	private int beforeStatementAddressForFixing = -1;
	private Stack<Integer> beforeDesignatorStatementAddresses = new Stack<>(); 
	private int beforeOptConditionAddress = -1;
	
	private Stack<HashMap<Integer, Integer>> caseAddressesForFixing = new Stack<>();
	private Stack<Integer> switchNoMatchAddressForFixing = new Stack<>();
	
	private Stack<Boolean> shouldContinuePopFromStack = new Stack<>();
	
	private Stack<Integer> continueJumpAddresses = new Stack<>();
	private Stack<ArrayList<Integer>> breakJumpAddressesForFixing = new Stack<>();
	

	private Stack<ArrayList<Integer>> newContinueJumpAddresses = new Stack<>();
	
	private Stack<Integer> afterConditionExprAddressesForFixing = new Stack<>();
	
	@Override
	public void visit(YesElseStatement YesElseStatement) {
		Code.fixup(afterElseAddressesForFixing.pop());
	}
	
	@Override
	public void visit(ElseStatementElseKeyword ElseStatementElseKeyword) {
		Code.putJump(0);
		afterElseAddressesForFixing.push(Code.pc - 2);
		
		Code.fixup(elseAddressesForFixing.pop());
	}
	
	@Override
	public void visit(NoElseStatement NoElseStatement) {
		Code.fixup(elseAddressesForFixing.pop());
	}
	
	
	
	
	@Override
	public void visit(SemiBeforeOptCondition SemiBeforeOptCondition) {
		beforeOptConditionAddress = Code.pc;
	}
	
	@Override
	public void visit(NoCondition NoCondition) {
		elseAddressesForFixing.push(-1);
	}
	
	@Override
	public void visit(SemiBeforeOptDesignatorStatement SemiBeforeOptDesignatorStatement) {
		Code.putJump(0);
		beforeStatementAddressForFixing = Code.pc - 2;
		
		beforeDesignatorStatementAddresses.push(Code.pc);
		continueJumpAddresses.push(Code.pc);
	}
	
	@Override
	public void visit(RparenBeforeStatement RparenBeforeStatement) {
		Code.putJump(beforeOptConditionAddress);
		
		Code.fixup(beforeStatementAddressForFixing);
	}
	
	@Override
	public void visit(ForStatementBeginning ForStatementBeginning) {
		breakJumpAddressesForFixing.push(new ArrayList<>());
//		newContinueJumpAddresses.push(new ArrayList<>());
		
		shouldContinuePopFromStack.push(false);
	}
	
	@Override
	public void visit(ForStatement ForStatement) {
//		for(int addr: newContinueJumpAddresses.peek())
//			Code.fixup(addr);
		
		Code.putJump(beforeDesignatorStatementAddresses.pop());
		
		int elseAddressForFixing = elseAddressesForFixing.pop();
		
		if(elseAddressForFixing != -1)
			Code.fixup(elseAddressForFixing);
		
		for(int addr: breakJumpAddressesForFixing.peek())
			Code.fixup(addr);
		
		continueJumpAddresses.pop();
//		newContinueJumpAddresses.pop();
		breakJumpAddressesForFixing.pop();
		
		shouldContinuePopFromStack.pop();
	}
	
	
	
	
	@Override
	public void visit(SwitchStatementBeginning SwitchStatementBeginning) {
		breakJumpAddressesForFixing.push(new ArrayList<>());
		caseAddressesForFixing.push(new HashMap<>());
		
		shouldContinuePopFromStack.push(true);
	}
	
	@Override
	public void visit(LbraceBeforeCases LbraceBeforeCases) {
		SwitchCasesVisitor visitor = new SwitchCasesVisitor();
		LbraceBeforeCases.getParent().traverseBottomUp(visitor);
		
		for(int caseConst: visitor.currentCaseConstants) {
			Code.put(Code.dup);
			Code.loadConst(caseConst);
			Code.putFalseJump(Code.ne, 0);
			
			caseAddressesForFixing.peek().put(caseConst, Code.pc - 2);
		}

		Code.putJump(0);
		switchNoMatchAddressForFixing.push(Code.pc - 2);
	}
	
	@Override
	public void visit(SwitchCaseNumberConstant SwitchCaseNumberConstant) {
		Code.fixup(caseAddressesForFixing.peek().get(SwitchCaseNumberConstant.getNumberConstant().getNum()));
	}
	
	@Override
	public void visit(SwitchStatement SwitchStatement) {
		for(int addr: breakJumpAddressesForFixing.peek())
			Code.fixup(addr);
		
		Code.fixup(switchNoMatchAddressForFixing.pop());
		
		Code.put(Code.pop);
		
		breakJumpAddressesForFixing.pop();
		caseAddressesForFixing.pop();
		
		shouldContinuePopFromStack.pop();
	}
	
	
	
	
	@Override
	public void visit(BreakStatement BreakStatement) {
		Code.putJump(0);
		
		breakJumpAddressesForFixing.peek().add(Code.pc - 2);
	}
	
	@Override
	public void visit(ContinueStatement ContinueStatement) {
		if(shouldContinuePopFromStack.peek())  
			Code.put(Code.pop);
		
		Code.putJump(continueJumpAddresses.peek());
//		Code.putJump(0);
//		newContinueJumpAddresses.peek().add(Code.pc - 2);
	}
	
	
	
	
	@Override
	public void visit(ConditionExpr ConditionExpr) {
		Code.fixup(afterConditionExprAddressesForFixing.pop());
	}
	
	@Override
	public void visit(ConditionExprColon ConditionExprColon) {
		Code.putJump(0);
		afterConditionExprAddressesForFixing.push(Code.pc - 2);
		
		Code.fixup(elseAddressesForFixing.pop());
	}
	
	
	
	
	@Override
	public void visit(Condition Condition) {
		Code.putJump(0);
		elseAddressesForFixing.push(Code.pc - 2);
		
		for(int addr: thenAddressesForFixing)
			Code.fixup(addr);
		
		thenAddressesForFixing.clear();
	}
	
	@Override
	public void visit(CondTerm CondTerm) {
		Code.putJump(0);
		thenAddressesForFixing.add(Code.pc - 2);
		
		for(int addr: nextCondAddressesForFixing)
			Code.fixup(addr);
		
		nextCondAddressesForFixing.clear();
	}
	
	@Override
	public void visit(RelopCondFact RelopCondFact) {				
		Code.putFalseJump(getRelopCode(RelopCondFact.getRelop()), 0);
		nextCondAddressesForFixing.add(Code.pc - 2);
	}
	
	@Override
	public void visit(SingleCondFact SingleCondFact) {
		Code.loadConst(0);
		Code.putFalseJump(Code.ne, 0);
		nextCondAddressesForFixing.add(Code.pc - 2);
	}
	
	
	
	@Override
	public void visit(MoreExprs MoreExprs) {
		if(MoreExprs.getAddop() instanceof AddopPlus)
			Code.put(Code.add);
		else if (MoreExprs.getAddop() instanceof AddopMinus)
			Code.put(Code.sub);
	}
		
	@Override
	public void visit(MoreTerms MoreTerms) {
		if(MoreTerms.getMulop() instanceof MulopMul)
			Code.put(Code.mul);
		else if (MoreTerms.getMulop() instanceof MulopDiv)
			Code.put(Code.div);
		else if (MoreTerms.getMulop() instanceof MulopMod)
			Code.put(Code.rem);
	}
	
	@Override
	public void visit(YesUnaryFactor YesUnaryFactor) {
		Code.put(Code.neg);
	}
	
	@Override
	public void visit(ValueFactor ValueFactor) {
		if (ValueFactor.getDesignator().obj != Tab.noObj)
			Code.load(ValueFactor.getDesignator().obj);
	}
	
	@Override
	public void visit(MethodFactor MethodFactor) {
		int jumpOffs = MethodFactor.getFunctionCallDesignator().obj.getAdr() - Code.pc;
		
		Code.put(Code.call);
		Code.put2(jumpOffs);
	}
	
	@Override
	public void visit(NumberFactor NumberFactor) {
		Code.loadConst(NumberFactor.getNumberConstant().getNum());
	}
	
	@Override
	public void visit(CharFactor CharFactor) {
		Code.loadConst(CharFactor.getCharConstant().getCh());
	}
	
	@Override
	public void visit(BoolFactor BoolFactor) {
		Code.loadConst(BoolFactor.getBoolConstant().getBool());
	}
	
	@Override
	public void visit(NewFactor NewFactor) {
		if(isFinalArr) { // ako je final niz imace 2x polja
			Code.loadConst(2);
			Code.put(Code.mul);
		}
		Code.put(Code.newarray);
		if(NewFactor.getType().struct.equals(Tab.charType))
			Code.put(0);
		else
			Code.put(1);
	}	
	
	
	
	
	@Override
	public void visit(LengthDesignator LengthDesignator) {
		// ako je Con, ne moze biti sa leve strane, a vrednost je samo na steku posle operacije
		// ne valja ovo ispravi.
//		LengthDesignator.obj = new Obj(Obj.Con, LengthDesignator.getArrayDesignatorNameLength().getI1() + "_length", Tab.intType);
		LengthDesignator.obj = Tab.noObj;
		Code.put(Code.arraylength);
		if(LengthDesignator.getArrayDesignatorNameLength().obj.getFpPos() == 1) {
			Code.loadConst(2);
			Code.put(Code.div);
		}
	}
	
	@Override
	public void visit(ArrayDesignatorNameLength ArrayDesignatorNameLength) {
		Code.load(ArrayDesignatorNameLength.obj);
	}
	
	@Override
	public void visit(ArrayDesignatorNameArray ArrayDesignatorNameArray) {
		Code.load(ArrayDesignatorNameArray.obj);
		
		if(ArrayDesignatorNameArray.obj.getFpPos() == 1)
			isFinalArr = true;
	}
	
	
	
	
	
	
	
	
	
	
	
	@Override
	public void visit(MaxArrElem MaxArrElem) {
		Code.load(MaxArrElem.getDesignator().obj);
		
		Code.put(Code.dup);
		Code.put(Code.arraylength);
		Code.loadConst(0);
		Code.put(Code.dup_x2);
		Code.put(Code.dup_x1); // bice na steku: 0 arrAdr 0 len 0, a posle ispitivanja skoka 0 arrAdr 0, cisto da bi format odgovarao ocekivanom posle ciklusa, ako ispadne da ima <= 0 elemenata niza
		Code.putFalseJump(Code.gt, 0);
		int noElemInArrAdr = Code.pc - 2;
		
		Code.put(Code.pop);
		Code.put(Code.dup_x1);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		
		if(MaxArrElem.struct.equals(Tab.charType))
			Code.put(Code.baload);
		else
			Code.put(Code.aload);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.loadConst(0);
		
		int loopAdr = Code.pc;
		
		Code.loadConst(1);
		Code.put(Code.add);
		
		Code.put(Code.dup2);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.arraylength);
		Code.putFalseJump(Code.lt, 0);
		int indexOutOfBoundsAdr = Code.pc - 2;
		
		Code.put(Code.dup_x2);
		Code.put(Code.dup2);
		if(MaxArrElem.struct.equals(Tab.charType))
			Code.put(Code.baload);
		else
			Code.put(Code.aload);
		Code.put(Code.dup_x2);
		Code.put(Code.pop);
		Code.put(Code.pop);
		Code.put(Code.dup_x2);
		Code.put(Code.pop);
		Code.put(Code.dup2);
		
		Code.putFalseJump(Code.ge, 0);
		int leftIsBiggerAdr = Code.pc - 2;
		
		Code.put(Code.pop);
		Code.putJump(0);
		int jumpAfter = Code.pc - 2;
		
		Code.fixup(leftIsBiggerAdr);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.pop);
		Code.fixup(jumpAfter);
		
		Code.put(Code.dup_x2);
		Code.put(Code.pop);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		
		Code.putJump(loopAdr);
		
		Code.fixup(noElemInArrAdr);
		Code.fixup(indexOutOfBoundsAdr);
		
		Code.put(Code.pop);
		Code.put(Code.pop);
		// Na steku ostaje samo max vrednost
	}
	
	private boolean isFinalArr = false;
	
	@Override
	public void visit(Assignop Assignop) {
		if(Assignop.getParent() instanceof GoodDesignatorStatementAssignment) {
			if(((GoodDesignatorStatementAssignment) Assignop.getParent()).getDesignator().obj.getFpPos() == 1)
				isFinalArr = true;
		}
	}
	
	@Override
	public void visit(CaretStatement CaretStatement) {
		// na steku nije nista
		
		Code.load(CaretStatement.getDesignator().obj);
		Code.loadConst(0);
		
		int loopAdr = Code.pc;
		Code.put(Code.dup2);
		Code.put(Code.pop);
		Code.put(Code.arraylength);
		Code.put(Code.dup2);
		
		Code.putFalseJump(Code.lt, 0);
		int endOfLoopAdr = Code.pc - 2;
		
		Code.put(Code.pop);
		Code.put(Code.dup2);
		Code.put(Code.dup2);
		Code.put(Code.aload);
		Code.loadConst(CaretStatement.getNumberConstant().getNum());
		Code.put(Code.mul);
		Code.put(Code.astore);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.putJump(loopAdr);
		
		Code.fixup(endOfLoopAdr);
		Code.put(Code.pop);
		Code.put(Code.pop);
		Code.put(Code.pop);
	}
	
	Stack<Integer> whileLoopAddresses = new Stack<>();
	
	@Override
	public void visit(WhileStatementBeginning WhileStatementBeginning) {
		breakJumpAddressesForFixing.push(new ArrayList<>());
		continueJumpAddresses.push(Code.pc);
		
		shouldContinuePopFromStack.push(false);
		
		whileLoopAddresses.push(Code.pc); //???
	}
	
	@Override
	public void visit(WhileStatement WhileStatement) {
		Code.putJump(whileLoopAddresses.pop());
		
		int elseAddressForFixing = elseAddressesForFixing.pop();
		
		if(elseAddressForFixing != -1)
			Code.fixup(elseAddressForFixing);
		
		for(int addr: breakJumpAddressesForFixing.peek())
			Code.fixup(addr);
		
		continueJumpAddresses.pop();
		breakJumpAddressesForFixing.pop();
		
		shouldContinuePopFromStack.pop();
	}
	
	Stack<Integer> forEachLoopAddresses = new Stack<>();
	Stack<Integer> forEachEndAddrStack = new Stack<>();
	
	@Override
	public void visit(ForEachContent ForEachContent) {
		shouldContinuePopFromStack.push(false);
		
		Code.load(ForEachContent.getDesignator1().obj); // arrAdr na steku
		Code.loadConst(-1);
		
		forEachLoopAddresses.push(Code.pc);
		continueJumpAddresses.push(Code.pc);
		
		Code.loadConst(1);
		Code.put(Code.add);
		
		Code.put(Code.dup2);
		Code.put(Code.pop);
		Code.put(Code.arraylength);
		Code.put(Code.dup2);
		
		Code.putFalseJump(Code.lt, 0);
		forEachEndAddrStack.push(Code.pc - 2);
		
		Code.put(Code.pop);
		Code.put(Code.dup2);
		if(ForEachContent.getDesignator1().obj.getType().getElemType().equals(Tab.charType))
			Code.put(Code.baload);
		else
			Code.put(Code.aload);
		Code.store(ForEachContent.getDesignator().obj);
	}
	
	@Override
	public void visit(ForEach ForEach) {
		Code.putJump(forEachLoopAddresses.pop());
		
		Code.fixup(forEachEndAddrStack.pop());
		
		
		Code.put(Code.pop);

		for(int addr: breakJumpAddressesForFixing.peek())
			Code.fixup(addr);
		Code.put(Code.pop);
		Code.put(Code.pop);
		
		continueJumpAddresses.pop();
		breakJumpAddressesForFixing.pop();
		
		shouldContinuePopFromStack.pop();
	}
}
