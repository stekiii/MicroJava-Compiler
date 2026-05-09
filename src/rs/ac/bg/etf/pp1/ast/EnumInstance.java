// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class EnumInstance implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private String instName;
    private EnumAssignment EnumAssignment;

    public EnumInstance (String instName, EnumAssignment EnumAssignment) {
        this.instName=instName;
        this.EnumAssignment=EnumAssignment;
        if(EnumAssignment!=null) EnumAssignment.setParent(this);
    }

    public String getInstName() {
        return instName;
    }

    public void setInstName(String instName) {
        this.instName=instName;
    }

    public EnumAssignment getEnumAssignment() {
        return EnumAssignment;
    }

    public void setEnumAssignment(EnumAssignment EnumAssignment) {
        this.EnumAssignment=EnumAssignment;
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
        if(EnumAssignment!=null) EnumAssignment.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumAssignment!=null) EnumAssignment.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumAssignment!=null) EnumAssignment.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumInstance(\n");

        buffer.append(" "+tab+instName);
        buffer.append("\n");

        if(EnumAssignment!=null)
            buffer.append(EnumAssignment.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumInstance]");
        return buffer.toString();
    }
}
