// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class WhileStatement extends Statement {

    private WhileStatementBeginning WhileStatementBeginning;
    private Condition Condition;
    private Statement Statement;

    public WhileStatement (WhileStatementBeginning WhileStatementBeginning, Condition Condition, Statement Statement) {
        this.WhileStatementBeginning=WhileStatementBeginning;
        if(WhileStatementBeginning!=null) WhileStatementBeginning.setParent(this);
        this.Condition=Condition;
        if(Condition!=null) Condition.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public WhileStatementBeginning getWhileStatementBeginning() {
        return WhileStatementBeginning;
    }

    public void setWhileStatementBeginning(WhileStatementBeginning WhileStatementBeginning) {
        this.WhileStatementBeginning=WhileStatementBeginning;
    }

    public Condition getCondition() {
        return Condition;
    }

    public void setCondition(Condition Condition) {
        this.Condition=Condition;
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
        if(WhileStatementBeginning!=null) WhileStatementBeginning.accept(visitor);
        if(Condition!=null) Condition.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(WhileStatementBeginning!=null) WhileStatementBeginning.traverseTopDown(visitor);
        if(Condition!=null) Condition.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(WhileStatementBeginning!=null) WhileStatementBeginning.traverseBottomUp(visitor);
        if(Condition!=null) Condition.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("WhileStatement(\n");

        if(WhileStatementBeginning!=null)
            buffer.append(WhileStatementBeginning.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Condition!=null)
            buffer.append(Condition.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [WhileStatement]");
        return buffer.toString();
    }
}
