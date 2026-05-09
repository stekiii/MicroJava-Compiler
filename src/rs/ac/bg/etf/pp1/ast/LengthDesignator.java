// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class LengthDesignator extends Designator {

    private ArrayDesignatorNameLength ArrayDesignatorNameLength;

    public LengthDesignator (ArrayDesignatorNameLength ArrayDesignatorNameLength) {
        this.ArrayDesignatorNameLength=ArrayDesignatorNameLength;
        if(ArrayDesignatorNameLength!=null) ArrayDesignatorNameLength.setParent(this);
    }

    public ArrayDesignatorNameLength getArrayDesignatorNameLength() {
        return ArrayDesignatorNameLength;
    }

    public void setArrayDesignatorNameLength(ArrayDesignatorNameLength ArrayDesignatorNameLength) {
        this.ArrayDesignatorNameLength=ArrayDesignatorNameLength;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ArrayDesignatorNameLength!=null) ArrayDesignatorNameLength.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ArrayDesignatorNameLength!=null) ArrayDesignatorNameLength.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ArrayDesignatorNameLength!=null) ArrayDesignatorNameLength.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("LengthDesignator(\n");

        if(ArrayDesignatorNameLength!=null)
            buffer.append(ArrayDesignatorNameLength.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [LengthDesignator]");
        return buffer.toString();
    }
}
