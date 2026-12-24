package p;

import c0.s2;
import q.w0;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends i0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final w0 f6941s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final s2 f6942t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final s2 f6943u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final d0 f6944v;

    public l0(w0 w0Var, s2 s2Var, s2 s2Var2) {
        v4.d.m(w0Var, "lazyAnimation");
        v4.d.m(s2Var, "slideIn");
        v4.d.m(s2Var2, "slideOut");
        this.f6941s = w0Var;
        this.f6942t = s2Var;
        this.f6943u = s2Var2;
        this.f6944v = new d0(1, this);
    }

    @Override // e1.m
    public final e1.w b(e1.y yVar, e1.u uVar, long j5) {
        v4.d.m(yVar, "$this$measure");
        e1.i0 i0VarA = uVar.a(j5);
        long jE = q4.a.e(i0VarA.f4108s, i0VarA.f4109t);
        return yVar.f(i0VarA.f4108s, i0VarA.f4109t, z6.r.f11104s, new k0(this, i0VarA, jE));
    }
}
