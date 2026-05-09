// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class SingleConstant extends Constants {

    private ConstantAssignment ConstantAssignment;

    public SingleConstant (ConstantAssignment ConstantAssignment) {
        this.ConstantAssignment=ConstantAssignment;
        if(ConstantAssignment!=null) ConstantAssignment.setParent(this);
    }

    public ConstantAssignment getConstantAssignment() {
        return ConstantAssignment;
    }

    public void setConstantAssignment(ConstantAssignment ConstantAssignment) {
        this.ConstantAssignment=ConstantAssignment;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConstantAssignment!=null) ConstantAssignment.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConstantAssignment!=null) ConstantAssignment.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConstantAssignment!=null) ConstantAssignment.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("SingleConstant(\n");

        if(ConstantAssignment!=null)
            buffer.append(ConstantAssignment.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [SingleConstant]");
        return buffer.toString();
    }
}
