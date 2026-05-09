package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.Stack;

import rs.ac.bg.etf.pp1.ast.MoreSwitchCases;
import rs.ac.bg.etf.pp1.ast.SwitchStatement;
import rs.ac.bg.etf.pp1.ast.SwitchStatementBeginning;
import rs.ac.bg.etf.pp1.ast.VisitorAdaptor;

public class SwitchCasesVisitor extends VisitorAdaptor {
	
	Stack<ArrayList<Integer>> caseConstants = new Stack<>();
	ArrayList<Integer> currentCaseConstants = null;
	
	@Override
	public void visit(SwitchStatementBeginning SwitchStatementBeginning) {
		caseConstants.push(new ArrayList<>());
	}

	@Override
	public void visit(MoreSwitchCases MoreSwitchCases) {
		caseConstants.peek().add(MoreSwitchCases.getSwitchCaseNumberConstant().getNumberConstant().getNum());
	}
	
	@Override
	public void visit(SwitchStatement SwitchStatement) {
		currentCaseConstants = caseConstants.pop();
	}
}
