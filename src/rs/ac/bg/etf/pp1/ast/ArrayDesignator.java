// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class ArrayDesignator extends Designator {

    private ArrayDesignatorNameArray ArrayDesignatorNameArray;
    private Expr Expr;

    public ArrayDesignator (ArrayDesignatorNameArray ArrayDesignatorNameArray, Expr Expr) {
        this.ArrayDesignatorNameArray=ArrayDesignatorNameArray;
        if(ArrayDesignatorNameArray!=null) ArrayDesignatorNameArray.setParent(this);
        this.Expr=Expr;
        if(Expr!=null) Expr.setParent(this);
    }

    public ArrayDesignatorNameArray getArrayDesignatorNameArray() {
        return ArrayDesignatorNameArray;
    }

    public void setArrayDesignatorNameArray(ArrayDesignatorNameArray ArrayDesignatorNameArray) {
        this.ArrayDesignatorNameArray=ArrayDesignatorNameArray;
    }

    public Expr getExpr() {
        return Expr;
    }

    public void setExpr(Expr Expr) {
        this.Expr=Expr;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ArrayDesignatorNameArray!=null) ArrayDesignatorNameArray.accept(visitor);
        if(Expr!=null) Expr.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ArrayDesignatorNameArray!=null) ArrayDesignatorNameArray.traverseTopDown(visitor);
        if(Expr!=null) Expr.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ArrayDesignatorNameArray!=null) ArrayDesignatorNameArray.traverseBottomUp(visitor);
        if(Expr!=null) Expr.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ArrayDesignator(\n");

        if(ArrayDesignatorNameArray!=null)
            buffer.append(ArrayDesignatorNameArray.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Expr!=null)
            buffer.append(Expr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ArrayDesignator]");
        return buffer.toString();
    }
}
