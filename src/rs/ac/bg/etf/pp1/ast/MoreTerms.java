// generated with ast extension for cup
// version 0.8
// 17/1/2026 14:16:26


package rs.ac.bg.etf.pp1.ast;

public class MoreTerms extends Term {

    private Term Term;
    private Mulop Mulop;
    private UnaryFactor UnaryFactor;

    public MoreTerms (Term Term, Mulop Mulop, UnaryFactor UnaryFactor) {
        this.Term=Term;
        if(Term!=null) Term.setParent(this);
        this.Mulop=Mulop;
        if(Mulop!=null) Mulop.setParent(this);
        this.UnaryFactor=UnaryFactor;
        if(UnaryFactor!=null) UnaryFactor.setParent(this);
    }

    public Term getTerm() {
        return Term;
    }

    public void setTerm(Term Term) {
        this.Term=Term;
    }

    public Mulop getMulop() {
        return Mulop;
    }

    public void setMulop(Mulop Mulop) {
        this.Mulop=Mulop;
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
        if(Term!=null) Term.accept(visitor);
        if(Mulop!=null) Mulop.accept(visitor);
        if(UnaryFactor!=null) UnaryFactor.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Term!=null) Term.traverseTopDown(visitor);
        if(Mulop!=null) Mulop.traverseTopDown(visitor);
        if(UnaryFactor!=null) UnaryFactor.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Term!=null) Term.traverseBottomUp(visitor);
        if(Mulop!=null) Mulop.traverseBottomUp(visitor);
        if(UnaryFactor!=null) UnaryFactor.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MoreTerms(\n");

        if(Term!=null)
            buffer.append(Term.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Mulop!=null)
            buffer.append(Mulop.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(UnaryFactor!=null)
            buffer.append(UnaryFactor.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MoreTerms]");
        return buffer.toString();
    }
}
