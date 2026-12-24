package g1;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends r0 {
    public final w F;
    public final /* synthetic */ c0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, d.g0 g0Var, w wVar) {
        super(c0Var, g0Var);
        v4.d.m(g0Var, "scope");
        this.G = c0Var;
        this.F = wVar;
    }

    @Override // g1.q0
    public final int O(e1.a aVar) {
        v4.d.m(aVar, "alignmentLine");
        int iC = h.c(this, aVar);
        this.E.put(aVar, Integer.valueOf(iC));
        return iC;
    }

    @Override // e1.u
    public final e1.i0 a(long j5) {
        N(j5);
        c1 c1Var = this.G.z;
        v4.d.j(c1Var);
        r0 r0Var = c1Var.I;
        v4.d.j(r0Var);
        r0Var.a(j5);
        r0Var.U().a();
        r0Var.U().b();
        n0.m mVar = ((e) this.F).C;
        v4.d.k(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.IntermediateLayoutModifier");
        a2.a.w(mVar);
        throw null;
    }
}
