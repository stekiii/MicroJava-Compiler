// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class YesElseStatement extends ElseStatement {

    private ElseStatementElseKeyword ElseStatementElseKeyword;
    private Statement Statement;

    public YesElseStatement (ElseStatementElseKeyword ElseStatementElseKeyword, Statement Statement) {
        this.ElseStatementElseKeyword=ElseStatementElseKeyword;
        if(ElseStatementElseKeyword!=null) ElseStatementElseKeyword.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public ElseStatementElseKeyword getElseStatementElseKeyword() {
        return ElseStatementElseKeyword;
    }

    public void setElseStatementElseKeyword(ElseStatementElseKeyword ElseStatementElseKeyword) {
        this.ElseStatementElseKeyword=ElseStatementElseKeyword;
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
        if(ElseStatementElseKeyword!=null) ElseStatementElseKeyword.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ElseStatementElseKeyword!=null) ElseStatementElseKeyword.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ElseStatementElseKeyword!=null) ElseStatementElseKeyword.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("YesElseStatement(\n");

        if(ElseStatementElseKeyword!=null)
            buffer.append(ElseStatementElseKeyword.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [YesElseStatement]");
        return buffer.toString();
    }
}
