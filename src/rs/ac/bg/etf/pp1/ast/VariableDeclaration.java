// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class VariableDeclaration implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private String varName;
    private OptArrBrack OptArrBrack;

    public VariableDeclaration (String varName, OptArrBrack OptArrBrack) {
        this.varName=varName;
        this.OptArrBrack=OptArrBrack;
        if(OptArrBrack!=null) OptArrBrack.setParent(this);
    }

    public String getVarName() {
        return varName;
    }

    public void setVarName(String varName) {
        this.varName=varName;
    }

    public OptArrBrack getOptArrBrack() {
        return OptArrBrack;
    }

    public void setOptArrBrack(OptArrBrack OptArrBrack) {
        this.OptArrBrack=OptArrBrack;
    }

    public SyntaxNode getParent() {
        return parent;
    }

    public void setParent(SyntaxNode parent) {
        this.parent=parent;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line=line;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(OptArrBrack!=null) OptArrBrack.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(OptArrBrack!=null) OptArrBrack.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(OptArrBrack!=null) OptArrBrack.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("VariableDeclaration(\n");

        buffer.append(" "+tab+varName);
        buffer.append("\n");

        if(OptArrBrack!=null)
            buffer.append(OptArrBrack.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [VariableDeclaration]");
        return buffer.toString();
    }
}
