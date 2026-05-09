// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class ConstantNumberConstant extends Constant {

    private NumberConstant NumberConstant;

    public ConstantNumberConstant (NumberConstant NumberConstant) {
        this.NumberConstant=NumberConstant;
        if(NumberConstant!=null) NumberConstant.setParent(this);
    }

    public NumberConstant getNumberConstant() {
        return NumberConstant;
    }

    public void setNumberConstant(NumberConstant NumberConstant) {
        this.NumberConstant=NumberConstant;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(NumberConstant!=null) NumberConstant.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(NumberConstant!=null) NumberConstant.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(NumberConstant!=null) NumberConstant.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConstantNumberConstant(\n");

        if(NumberConstant!=null)
            buffer.append(NumberConstant.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConstantNumberConstant]");
        return buffer.toString();
    }
}
