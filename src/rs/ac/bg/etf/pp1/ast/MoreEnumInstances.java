// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class MoreEnumInstances extends EnumInstances {

    private EnumInstances EnumInstances;
    private EnumInstance EnumInstance;

    public MoreEnumInstances (EnumInstances EnumInstances, EnumInstance EnumInstance) {
        this.EnumInstances=EnumInstances;
        if(EnumInstances!=null) EnumInstances.setParent(this);
        this.EnumInstance=EnumInstance;
        if(EnumInstance!=null) EnumInstance.setParent(this);
    }

    public EnumInstances getEnumInstances() {
        return EnumInstances;
    }

    public void setEnumInstances(EnumInstances EnumInstances) {
        this.EnumInstances=EnumInstances;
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
        if(EnumInstances!=null) EnumInstances.accept(visitor);
        if(EnumInstance!=null) EnumInstance.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumInstances!=null) EnumInstances.traverseTopDown(visitor);
        if(EnumInstance!=null) EnumInstance.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumInstances!=null) EnumInstances.traverseBottomUp(visitor);
        if(EnumInstance!=null) EnumInstance.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MoreEnumInstances(\n");

        if(EnumInstances!=null)
            buffer.append(EnumInstances.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EnumInstance!=null)
            buffer.append(EnumInstance.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MoreEnumInstances]");
        return buffer.toString();
    }
}
