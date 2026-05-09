// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class GoodGlobalVariables extends GlobalVariables {

    private GlobalVariables GlobalVariables;
    private GlobalVariableDeclaration GlobalVariableDeclaration;

    public GoodGlobalVariables (GlobalVariables GlobalVariables, GlobalVariableDeclaration GlobalVariableDeclaration) {
        this.GlobalVariables=GlobalVariables;
        if(GlobalVariables!=null) GlobalVariables.setParent(this);
        this.GlobalVariableDeclaration=GlobalVariableDeclaration;
        if(GlobalVariableDeclaration!=null) GlobalVariableDeclaration.setParent(this);
    }

    public GlobalVariables getGlobalVariables() {
        return GlobalVariables;
    }

    public void setGlobalVariables(GlobalVariables GlobalVariables) {
        this.GlobalVariables=GlobalVariables;
    }

    public GlobalVariableDeclaration getGlobalVariableDeclaration() {
        return GlobalVariableDeclaration;
    }

    public void setGlobalVariableDeclaration(GlobalVariableDeclaration GlobalVariableDeclaration) {
        this.GlobalVariableDeclaration=GlobalVariableDeclaration;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(GlobalVariables!=null) GlobalVariables.accept(visitor);
        if(GlobalVariableDeclaration!=null) GlobalVariableDeclaration.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(GlobalVariables!=null) GlobalVariables.traverseTopDown(visitor);
        if(GlobalVariableDeclaration!=null) GlobalVariableDeclaration.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(GlobalVariables!=null) GlobalVariables.traverseBottomUp(visitor);
        if(GlobalVariableDeclaration!=null) GlobalVariableDeclaration.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("GoodGlobalVariables(\n");

        if(GlobalVariables!=null)
            buffer.append(GlobalVariables.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(GlobalVariableDeclaration!=null)
            buffer.append(GlobalVariableDeclaration.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [GoodGlobalVariables]");
        return buffer.toString();
    }
}
