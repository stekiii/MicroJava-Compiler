// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class SwitchStatement extends Statement {

    private SwitchStatementBeginning SwitchStatementBeginning;
    private Expr Expr;
    private LbraceBeforeCases LbraceBeforeCases;
    private SwitchCases SwitchCases;

    public SwitchStatement (SwitchStatementBeginning SwitchStatementBeginning, Expr Expr, LbraceBeforeCases LbraceBeforeCases, SwitchCases SwitchCases) {
        this.SwitchStatementBeginning=SwitchStatementBeginning;
        if(SwitchStatementBeginning!=null) SwitchStatementBeginning.setParent(this);
        this.Expr=Expr;
        if(Expr!=null) Expr.setParent(this);
        this.LbraceBeforeCases=LbraceBeforeCases;
        if(LbraceBeforeCases!=null) LbraceBeforeCases.setParent(this);
        this.SwitchCases=SwitchCases;
        if(SwitchCases!=null) SwitchCases.setParent(this);
    }

    public SwitchStatementBeginning getSwitchStatementBeginning() {
        return SwitchStatementBeginning;
    }

    public void setSwitchStatementBeginning(SwitchStatementBeginning SwitchStatementBeginning) {
        this.SwitchStatementBeginning=SwitchStatementBeginning;
    }

    public Expr getExpr() {
        return Expr;
    }

    public void setExpr(Expr Expr) {
        this.Expr=Expr;
    }

    public LbraceBeforeCases getLbraceBeforeCases() {
        return LbraceBeforeCases;
    }

    public void setLbraceBeforeCases(LbraceBeforeCases LbraceBeforeCases) {
        this.LbraceBeforeCases=LbraceBeforeCases;
    }

    public SwitchCases getSwitchCases() {
        return SwitchCases;
    }

    public void setSwitchCases(SwitchCases SwitchCases) {
        this.SwitchCases=SwitchCases;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(SwitchStatementBeginning!=null) SwitchStatementBeginning.accept(visitor);
        if(Expr!=null) Expr.accept(visitor);
        if(LbraceBeforeCases!=null) LbraceBeforeCases.accept(visitor);
        if(SwitchCases!=null) SwitchCases.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(SwitchStatementBeginning!=null) SwitchStatementBeginning.traverseTopDown(visitor);
        if(Expr!=null) Expr.traverseTopDown(visitor);
        if(LbraceBeforeCases!=null) LbraceBeforeCases.traverseTopDown(visitor);
        if(SwitchCases!=null) SwitchCases.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(SwitchStatementBeginning!=null) SwitchStatementBeginning.traverseBottomUp(visitor);
        if(Expr!=null) Expr.traverseBottomUp(visitor);
        if(LbraceBeforeCases!=null) LbraceBeforeCases.traverseBottomUp(visitor);
        if(SwitchCases!=null) SwitchCases.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("SwitchStatement(\n");

        if(SwitchStatementBeginning!=null)
            buffer.append(SwitchStatementBeginning.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Expr!=null)
            buffer.append(Expr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(LbraceBeforeCases!=null)
            buffer.append(LbraceBeforeCases.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(SwitchCases!=null)
            buffer.append(SwitchCases.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [SwitchStatement]");
        return buffer.toString();
    }
}
