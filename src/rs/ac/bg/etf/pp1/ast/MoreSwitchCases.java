// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class MoreSwitchCases extends SwitchCases {

    private SwitchCases SwitchCases;
    private SwitchCaseNumberConstant SwitchCaseNumberConstant;
    private StatementList StatementList;

    public MoreSwitchCases (SwitchCases SwitchCases, SwitchCaseNumberConstant SwitchCaseNumberConstant, StatementList StatementList) {
        this.SwitchCases=SwitchCases;
        if(SwitchCases!=null) SwitchCases.setParent(this);
        this.SwitchCaseNumberConstant=SwitchCaseNumberConstant;
        if(SwitchCaseNumberConstant!=null) SwitchCaseNumberConstant.setParent(this);
        this.StatementList=StatementList;
        if(StatementList!=null) StatementList.setParent(this);
    }

    public SwitchCases getSwitchCases() {
        return SwitchCases;
    }

    public void setSwitchCases(SwitchCases SwitchCases) {
        this.SwitchCases=SwitchCases;
    }

    public SwitchCaseNumberConstant getSwitchCaseNumberConstant() {
        return SwitchCaseNumberConstant;
    }

    public void setSwitchCaseNumberConstant(SwitchCaseNumberConstant SwitchCaseNumberConstant) {
        this.SwitchCaseNumberConstant=SwitchCaseNumberConstant;
    }

    public StatementList getStatementList() {
        return StatementList;
    }

    public void setStatementList(StatementList StatementList) {
        this.StatementList=StatementList;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(SwitchCases!=null) SwitchCases.accept(visitor);
        if(SwitchCaseNumberConstant!=null) SwitchCaseNumberConstant.accept(visitor);
        if(StatementList!=null) StatementList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(SwitchCases!=null) SwitchCases.traverseTopDown(visitor);
        if(SwitchCaseNumberConstant!=null) SwitchCaseNumberConstant.traverseTopDown(visitor);
        if(StatementList!=null) StatementList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(SwitchCases!=null) SwitchCases.traverseBottomUp(visitor);
        if(SwitchCaseNumberConstant!=null) SwitchCaseNumberConstant.traverseBottomUp(visitor);
        if(StatementList!=null) StatementList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MoreSwitchCases(\n");

        if(SwitchCases!=null)
            buffer.append(SwitchCases.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(SwitchCaseNumberConstant!=null)
            buffer.append(SwitchCaseNumberConstant.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(StatementList!=null)
            buffer.append(StatementList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MoreSwitchCases]");
        return buffer.toString();
    }
}
