// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class ForStatement extends Statement {

    private ForStatementBeginning ForStatementBeginning;
    private OptDesignatorStatement OptDesignatorStatement;
    private SemiBeforeOptCondition SemiBeforeOptCondition;
    private OptCondition OptCondition;
    private SemiBeforeOptDesignatorStatement SemiBeforeOptDesignatorStatement;
    private OptDesignatorStatement OptDesignatorStatement1;
    private RparenBeforeStatement RparenBeforeStatement;
    private Statement Statement;

    public ForStatement (ForStatementBeginning ForStatementBeginning, OptDesignatorStatement OptDesignatorStatement, SemiBeforeOptCondition SemiBeforeOptCondition, OptCondition OptCondition, SemiBeforeOptDesignatorStatement SemiBeforeOptDesignatorStatement, OptDesignatorStatement OptDesignatorStatement1, RparenBeforeStatement RparenBeforeStatement, Statement Statement) {
        this.ForStatementBeginning=ForStatementBeginning;
        if(ForStatementBeginning!=null) ForStatementBeginning.setParent(this);
        this.OptDesignatorStatement=OptDesignatorStatement;
        if(OptDesignatorStatement!=null) OptDesignatorStatement.setParent(this);
        this.SemiBeforeOptCondition=SemiBeforeOptCondition;
        if(SemiBeforeOptCondition!=null) SemiBeforeOptCondition.setParent(this);
        this.OptCondition=OptCondition;
        if(OptCondition!=null) OptCondition.setParent(this);
        this.SemiBeforeOptDesignatorStatement=SemiBeforeOptDesignatorStatement;
        if(SemiBeforeOptDesignatorStatement!=null) SemiBeforeOptDesignatorStatement.setParent(this);
        this.OptDesignatorStatement1=OptDesignatorStatement1;
        if(OptDesignatorStatement1!=null) OptDesignatorStatement1.setParent(this);
        this.RparenBeforeStatement=RparenBeforeStatement;
        if(RparenBeforeStatement!=null) RparenBeforeStatement.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public ForStatementBeginning getForStatementBeginning() {
        return ForStatementBeginning;
    }

    public void setForStatementBeginning(ForStatementBeginning ForStatementBeginning) {
        this.ForStatementBeginning=ForStatementBeginning;
    }

    public OptDesignatorStatement getOptDesignatorStatement() {
        return OptDesignatorStatement;
    }

    public void setOptDesignatorStatement(OptDesignatorStatement OptDesignatorStatement) {
        this.OptDesignatorStatement=OptDesignatorStatement;
    }

    public SemiBeforeOptCondition getSemiBeforeOptCondition() {
        return SemiBeforeOptCondition;
    }

    public void setSemiBeforeOptCondition(SemiBeforeOptCondition SemiBeforeOptCondition) {
        this.SemiBeforeOptCondition=SemiBeforeOptCondition;
    }

    public OptCondition getOptCondition() {
        return OptCondition;
    }

    public void setOptCondition(OptCondition OptCondition) {
        this.OptCondition=OptCondition;
    }

    public SemiBeforeOptDesignatorStatement getSemiBeforeOptDesignatorStatement() {
        return SemiBeforeOptDesignatorStatement;
    }

    public void setSemiBeforeOptDesignatorStatement(SemiBeforeOptDesignatorStatement SemiBeforeOptDesignatorStatement) {
        this.SemiBeforeOptDesignatorStatement=SemiBeforeOptDesignatorStatement;
    }

    public OptDesignatorStatement getOptDesignatorStatement1() {
        return OptDesignatorStatement1;
    }

    public void setOptDesignatorStatement1(OptDesignatorStatement OptDesignatorStatement1) {
        this.OptDesignatorStatement1=OptDesignatorStatement1;
    }

    public RparenBeforeStatement getRparenBeforeStatement() {
        return RparenBeforeStatement;
    }

    public void setRparenBeforeStatement(RparenBeforeStatement RparenBeforeStatement) {
        this.RparenBeforeStatement=RparenBeforeStatement;
    }

    public Statement getStatement() {
        return Statement;
    }

    public void setStatement(Statement Statement) {
        this.Statement=Statement;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ForStatementBeginning!=null) ForStatementBeginning.accept(visitor);
        if(OptDesignatorStatement!=null) OptDesignatorStatement.accept(visitor);
        if(SemiBeforeOptCondition!=null) SemiBeforeOptCondition.accept(visitor);
        if(OptCondition!=null) OptCondition.accept(visitor);
        if(SemiBeforeOptDesignatorStatement!=null) SemiBeforeOptDesignatorStatement.accept(visitor);
        if(OptDesignatorStatement1!=null) OptDesignatorStatement1.accept(visitor);
        if(RparenBeforeStatement!=null) RparenBeforeStatement.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ForStatementBeginning!=null) ForStatementBeginning.traverseTopDown(visitor);
        if(OptDesignatorStatement!=null) OptDesignatorStatement.traverseTopDown(visitor);
        if(SemiBeforeOptCondition!=null) SemiBeforeOptCondition.traverseTopDown(visitor);
        if(OptCondition!=null) OptCondition.traverseTopDown(visitor);
        if(SemiBeforeOptDesignatorStatement!=null) SemiBeforeOptDesignatorStatement.traverseTopDown(visitor);
        if(OptDesignatorStatement1!=null) OptDesignatorStatement1.traverseTopDown(visitor);
        if(RparenBeforeStatement!=null) RparenBeforeStatement.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ForStatementBeginning!=null) ForStatementBeginning.traverseBottomUp(visitor);
        if(OptDesignatorStatement!=null) OptDesignatorStatement.traverseBottomUp(visitor);
        if(SemiBeforeOptCondition!=null) SemiBeforeOptCondition.traverseBottomUp(visitor);
        if(OptCondition!=null) OptCondition.traverseBottomUp(visitor);
        if(SemiBeforeOptDesignatorStatement!=null) SemiBeforeOptDesignatorStatement.traverseBottomUp(visitor);
        if(OptDesignatorStatement1!=null) OptDesignatorStatement1.traverseBottomUp(visitor);
        if(RparenBeforeStatement!=null) RparenBeforeStatement.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ForStatement(\n");

        if(ForStatementBeginning!=null)
            buffer.append(ForStatementBeginning.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(OptDesignatorStatement!=null)
            buffer.append(OptDesignatorStatement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(SemiBeforeOptCondition!=null)
            buffer.append(SemiBeforeOptCondition.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(OptCondition!=null)
            buffer.append(OptCondition.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(SemiBeforeOptDesignatorStatement!=null)
            buffer.append(SemiBeforeOptDesignatorStatement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(OptDesignatorStatement1!=null)
            buffer.append(OptDesignatorStatement1.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(RparenBeforeStatement!=null)
            buffer.append(RparenBeforeStatement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ForStatement]");
        return buffer.toString();
    }
}
