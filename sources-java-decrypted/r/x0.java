package r;

import c0.n2;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ s7.y f7754s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7755t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7756u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7757v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ t.m f7758w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ v.f f7759x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(s7.y yVar, c0.j1 j1Var, c0.j1 j1Var2, c0.j1 j1Var3, t.m mVar, v.f fVar) {
        super(1);
        this.f7754s = yVar;
        this.f7755t = j1Var;
        this.f7756u = j1Var2;
        this.f7757v = j1Var3;
        this.f7758w = mVar;
        this.f7759x = fVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        i7.e w0Var;
        q0.o oVar = (q0.o) obj;
        v4.d.m(oVar, "it");
        Boolean boolValueOf = Boolean.valueOf(((q0.p) oVar).a());
        n2 n2Var = (n2) this.f7755t;
        n2Var.a(boolValueOf);
        boolean zBooleanValue = ((Boolean) n2Var.getValue()).booleanValue();
        s7.y yVar = this.f7754s;
        t.m mVar = this.f7758w;
        c0.j1 j1Var = this.f7757v;
        c0.j1 j1Var2 = this.f7756u;
        if (zBooleanValue) {
            ((n2) j1Var2).a(null);
            w0Var = new v0(j1Var, mVar, this.f7759x, null);
        } else {
            n2 n2Var2 = (n2) j1Var2;
            a2.a.v(n2Var2.getValue());
            n2Var2.a(null);
            w0Var = new w0(mVar, j1Var, null);
        }
        j7.v.o(yVar, null, 0, w0Var, 3);
        return y6.l.f10897a;
    }
}
