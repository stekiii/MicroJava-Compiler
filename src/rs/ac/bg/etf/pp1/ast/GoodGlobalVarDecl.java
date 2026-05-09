// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class GoodGlobalVarDecl extends GlobalVarDecl {

    private OptFinal OptFinal;
    private Type Type;
    private GlobalVariableDeclaration GlobalVariableDeclaration;
    private GlobalVariables GlobalVariables;

    public GoodGlobalVarDecl (OptFinal OptFinal, Type Type, GlobalVariableDeclaration GlobalVariableDeclaration, GlobalVariables GlobalVariables) {
        this.OptFinal=OptFinal;
        if(OptFinal!=null) OptFinal.setParent(this);
        this.Type=Type;
        if(Type!=null) Type.setParent(this);
        this.GlobalVariableDeclaration=GlobalVariableDeclaration;
        if(GlobalVariableDeclaration!=null) GlobalVariableDeclaration.setParent(this);
        this.GlobalVariables=GlobalVariables;
        if(GlobalVariables!=null) GlobalVariables.setParent(this);
    }

    public OptFinal getOptFinal() {
        return OptFinal;
    }

    public void setOptFinal(OptFinal OptFinal) {
        this.OptFinal=OptFinal;
    }

    public Type getType() {
        return Type;
    }

    public void setType(Type Type) {
        this.Type=Type;
    }

    public GlobalVariableDeclaration getGlobalVariableDeclaration() {
        return GlobalVariableDeclaration;
    }

    public void setGlobalVariableDeclaration(GlobalVariableDeclaration GlobalVariableDeclaration) {
        this.GlobalVariableDeclaration=GlobalVariableDeclaration;
    }

    public GlobalVariables getGlobalVariables() {
        return GlobalVariables;
    }

    public void setGlobalVariables(GlobalVariables GlobalVariables) {
        this.GlobalVariables=GlobalVariables;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(OptFinal!=null) OptFinal.accept(visitor);
        if(Type!=null) Type.accept(visitor);
        if(GlobalVariableDeclaration!=null) GlobalVariableDeclaration.accept(visitor);
        if(GlobalVariables!=null) GlobalVariables.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(OptFinal!=null) OptFinal.traverseTopDown(visitor);
        if(Type!=null) Type.traverseTopDown(visitor);
        if(GlobalVariableDeclaration!=null) GlobalVariableDeclaration.traverseTopDown(visitor);
        if(GlobalVariables!=null) GlobalVariables.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(OptFinal!=null) OptFinal.traverseBottomUp(visitor);
        if(Type!=null) Type.traverseBottomUp(visitor);
        if(GlobalVariableDeclaration!=null) GlobalVariableDeclaration.traverseBottomUp(visitor);
        if(GlobalVariables!=null) GlobalVariables.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("GoodGlobalVarDecl(\n");

        if(OptFinal!=null)
            buffer.append(OptFinal.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Type!=null)
            buffer.append(Type.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(GlobalVariableDeclaration!=null)
            buffer.append(GlobalVariableDeclaration.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(GlobalVariables!=null)
            buffer.append(GlobalVariables.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [GoodGlobalVarDecl]");
        return buffer.toString();
    }
}
