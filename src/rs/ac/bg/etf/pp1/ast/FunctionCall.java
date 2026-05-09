// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class FunctionCall extends DesignatorStatement {

    private FunctionCallDesignator FunctionCallDesignator;
    private ActualPars ActualPars;

    public FunctionCall (FunctionCallDesignator FunctionCallDesignator, ActualPars ActualPars) {
        this.FunctionCallDesignator=FunctionCallDesignator;
        if(FunctionCallDesignator!=null) FunctionCallDesignator.setParent(this);
        this.ActualPars=ActualPars;
        if(ActualPars!=null) ActualPars.setParent(this);
    }

    public FunctionCallDesignator getFunctionCallDesignator() {
        return FunctionCallDesignator;
    }

    public void setFunctionCallDesignator(FunctionCallDesignator FunctionCallDesignator) {
        this.FunctionCallDesignator=FunctionCallDesignator;
    }

    public ActualPars getActualPars() {
        return ActualPars;
    }

    public void setActualPars(ActualPars ActualPars) {
        this.ActualPars=ActualPars;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(FunctionCallDesignator!=null) FunctionCallDesignator.accept(visitor);
        if(ActualPars!=null) ActualPars.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(FunctionCallDesignator!=null) FunctionCallDesignator.traverseTopDown(visitor);
        if(ActualPars!=null) ActualPars.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(FunctionCallDesignator!=null) FunctionCallDesignator.traverseBottomUp(visitor);
        if(ActualPars!=null) ActualPars.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("FunctionCall(\n");

        if(FunctionCallDesignator!=null)
            buffer.append(FunctionCallDesignator.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ActualPars!=null)
            buffer.append(ActualPars.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [FunctionCall]");
        return buffer.toString();
    }
}
