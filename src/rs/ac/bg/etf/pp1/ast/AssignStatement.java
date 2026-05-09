// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class AssignStatement extends DesignatorStatement {

    private DesignatorStatementAssignment DesignatorStatementAssignment;

    public AssignStatement (DesignatorStatementAssignment DesignatorStatementAssignment) {
        this.DesignatorStatementAssignment=DesignatorStatementAssignment;
        if(DesignatorStatementAssignment!=null) DesignatorStatementAssignment.setParent(this);
    }

    public DesignatorStatementAssignment getDesignatorStatementAssignment() {
        return DesignatorStatementAssignment;
    }

    public void setDesignatorStatementAssignment(DesignatorStatementAssignment DesignatorStatementAssignment) {
        this.DesignatorStatementAssignment=DesignatorStatementAssignment;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorStatementAssignment!=null) DesignatorStatementAssignment.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorStatementAssignment!=null) DesignatorStatementAssignment.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorStatementAssignment!=null) DesignatorStatementAssignment.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("AssignStatement(\n");

        if(DesignatorStatementAssignment!=null)
            buffer.append(DesignatorStatementAssignment.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [AssignStatement]");
        return buffer.toString();
    }
}
