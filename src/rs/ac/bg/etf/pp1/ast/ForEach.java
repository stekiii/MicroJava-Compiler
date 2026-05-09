// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class ForEach extends Statement {

    private ForStatementBeginning ForStatementBeginning;
    private ForEachContent ForEachContent;
    private Statement Statement;

    public ForEach (ForStatementBeginning ForStatementBeginning, ForEachContent ForEachContent, Statement Statement) {
        this.ForStatementBeginning=ForStatementBeginning;
        if(ForStatementBeginning!=null) ForStatementBeginning.setParent(this);
        this.ForEachContent=ForEachContent;
        if(ForEachContent!=null) ForEachContent.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public ForStatementBeginning getForStatementBeginning() {
        return ForStatementBeginning;
    }

    public void setForStatementBeginning(ForStatementBeginning ForStatementBeginning) {
        this.ForStatementBeginning=ForStatementBeginning;
    }

    public ForEachContent getForEachContent() {
        return ForEachContent;
    }

    public void setForEachContent(ForEachContent ForEachContent) {
        this.ForEachContent=ForEachContent;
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
        if(ForEachContent!=null) ForEachContent.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ForStatementBeginning!=null) ForStatementBeginning.traverseTopDown(visitor);
        if(ForEachContent!=null) ForEachContent.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ForStatementBeginning!=null) ForStatementBeginning.traverseBottomUp(visitor);
        if(ForEachContent!=null) ForEachContent.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ForEach(\n");

        if(ForStatementBeginning!=null)
            buffer.append(ForStatementBeginning.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForEachContent!=null)
            buffer.append(ForEachContent.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ForEach]");
        return buffer.toString();
    }
}
