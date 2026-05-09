// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class PrintStatement extends Statement {

    private PrintParams PrintParams;

    public PrintStatement (PrintParams PrintParams) {
        this.PrintParams=PrintParams;
        if(PrintParams!=null) PrintParams.setParent(this);
    }

    public PrintParams getPrintParams() {
        return PrintParams;
    }

    public void setPrintParams(PrintParams PrintParams) {
        this.PrintParams=PrintParams;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(PrintParams!=null) PrintParams.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(PrintParams!=null) PrintParams.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(PrintParams!=null) PrintParams.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("PrintStatement(\n");

        if(PrintParams!=null)
            buffer.append(PrintParams.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [PrintStatement]");
        return buffer.toString();
    }
}
