// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class SingleTerm extends Term {

    private UnaryFactor UnaryFactor;

    public SingleTerm (UnaryFactor UnaryFactor) {
        this.UnaryFactor=UnaryFactor;
        if(UnaryFactor!=null) UnaryFactor.setParent(this);
    }

    public UnaryFactor getUnaryFactor() {
        return UnaryFactor;
    }

    public void setUnaryFactor(UnaryFactor UnaryFactor) {
        this.UnaryFactor=UnaryFactor;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(UnaryFactor!=null) UnaryFactor.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(UnaryFactor!=null) UnaryFactor.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(UnaryFactor!=null) UnaryFactor.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("SingleTerm(\n");

        if(UnaryFactor!=null)
            buffer.append(UnaryFactor.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [SingleTerm]");
        return buffer.toString();
    }
}
