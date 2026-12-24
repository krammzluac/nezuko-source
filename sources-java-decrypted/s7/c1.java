package s7;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends h {
    public final g1 A;

    public c1(c7.e eVar, n nVar) {
        super(1, eVar);
        this.A = nVar;
    }

    @Override // s7.h
    public final Throwable o(g1 g1Var) {
        Throwable thC;
        Object objM = this.A.M();
        if (!(objM instanceof e1) || (thC = ((e1) objM).c()) == null) {
            return objM instanceof p ? ((p) objM).f8648a : g1Var.E();
        }
        return thC;
    }

    @Override // s7.h
    public final String y() {
        return "AwaitContinuation";
    }
}
