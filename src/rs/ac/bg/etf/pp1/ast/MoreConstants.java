// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class MoreConstants extends Constants {

    private Constants Constants;
    private ConstantAssignment ConstantAssignment;

    public MoreConstants (Constants Constants, ConstantAssignment ConstantAssignment) {
        this.Constants=Constants;
        if(Constants!=null) Constants.setParent(this);
        this.ConstantAssignment=ConstantAssignment;
        if(ConstantAssignment!=null) ConstantAssignment.setParent(this);
    }

    public Constants getConstants() {
        return Constants;
    }

    public void setConstants(Constants Constants) {
        this.Constants=Constants;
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
        if(Constants!=null) Constants.accept(visitor);
        if(ConstantAssignment!=null) ConstantAssignment.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Constants!=null) Constants.traverseTopDown(visitor);
        if(ConstantAssignment!=null) ConstantAssignment.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Constants!=null) Constants.traverseBottomUp(visitor);
        if(ConstantAssignment!=null) ConstantAssignment.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MoreConstants(\n");

        if(Constants!=null)
            buffer.append(Constants.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConstantAssignment!=null)
            buffer.append(ConstantAssignment.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MoreConstants]");
        return buffer.toString();
    }
}
