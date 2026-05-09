// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class SingleEnumInstance extends EnumInstances {

    private EnumInstance EnumInstance;

    public SingleEnumInstance (EnumInstance EnumInstance) {
        this.EnumInstance=EnumInstance;
        if(EnumInstance!=null) EnumInstance.setParent(this);
    }

    public EnumInstance getEnumInstance() {
        return EnumInstance;
    }

    public void setEnumInstance(EnumInstance EnumInstance) {
        this.EnumInstance=EnumInstance;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(EnumInstance!=null) EnumInstance.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumInstance!=null) EnumInstance.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumInstance!=null) EnumInstance.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("SingleEnumInstance(\n");

        if(EnumInstance!=null)
            buffer.append(EnumInstance.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [SingleEnumInstance]");
        return buffer.toString();
    }
}
