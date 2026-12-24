package p;

import c0.j1;
import c0.s2;
import q.w0;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends i0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final w0 f6903s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final w0 f6904t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final s2 f6905u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final s2 f6906v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final s2 f6907w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public n0.d f6908x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d0 f6909y;

    public e0(w0 w0Var, w0 w0Var2, s2 s2Var, s2 s2Var2, j1 j1Var) {
        v4.d.m(w0Var, "sizeAnimation");
        v4.d.m(w0Var2, "offsetAnimation");
        v4.d.m(s2Var, "expand");
        v4.d.m(s2Var2, "shrink");
        v4.d.m(j1Var, "alignment");
        this.f6903s = w0Var;
        this.f6904t = w0Var2;
        this.f6905u = s2Var;
        this.f6906v = s2Var2;
        this.f6907w = j1Var;
        this.f6909y = new d0(0, this);
    }

    @Override // e1.m
    public final e1.w b(e1.y yVar, e1.u uVar, long j5) {
        long jA;
        v4.d.m(yVar, "$this$measure");
        e1.i0 i0VarA = uVar.a(j5);
        long jE = q4.a.e(i0VarA.f4108s, i0VarA.f4109t);
        long j9 = ((w1.h) this.f6903s.a(this.f6909y, new c0(this, jE, 0)).getValue()).f9612a;
        long j10 = ((w1.g) this.f6904t.a(u.f6981x, new c0(this, jE, 1)).getValue()).f9611a;
        n0.d dVar = this.f6908x;
        if (dVar != null) {
            jA = ((n0.g) dVar).a(jE, j9, w1.i.f9613s);
        } else {
            jA = w1.g.f9609b;
        }
        return yVar.f((int) (j9 >> 32), (int) (j9 & 4294967295L), z6.r.f11104s, new b0(i0VarA, jA, j10));
    }
}
