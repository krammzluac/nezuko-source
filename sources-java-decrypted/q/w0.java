package q;

import c0.v2;

/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1 f7320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0.m1 f7322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f7323d;

    public w0(c1 c1Var, g1 g1Var, String str) {
        v4.d.m(g1Var, "typeConverter");
        v4.d.m(str, "label");
        this.f7323d = c1Var;
        this.f7320a = g1Var;
        this.f7321b = str;
        this.f7322c = c0.e0.z(null, v2.f2645a);
    }

    public final v0 a(i7.c cVar, i7.c cVar2) {
        v4.d.m(cVar, "transitionSpec");
        c0.m1 m1Var = this.f7322c;
        v0 v0Var = (v0) m1Var.getValue();
        c1 c1Var = this.f7323d;
        if (v0Var == null) {
            Object objInvoke = cVar2.invoke(c1Var.b());
            Object objInvoke2 = cVar2.invoke(c1Var.b());
            g1 g1Var = this.f7320a;
            v4.d.m(g1Var, "<this>");
            v0Var = new v0(this, new y0(c1Var, objInvoke, i8.d.O((q) g1Var.f7187a.invoke(objInvoke2)), this.f7320a, this.f7321b), cVar, cVar2);
            m1Var.a(v0Var);
            y0 y0Var = v0Var.f7316s;
            v4.d.m(y0Var, "animation");
            c1Var.f7144h.add(y0Var);
        }
        v0Var.f7318u = cVar2;
        v0Var.f7317t = cVar;
        v0Var.a(c1Var.c());
        return v0Var;
    }
}
