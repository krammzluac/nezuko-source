package q;

import c0.s2;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements s2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final y0 f7316s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i7.c f7317t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i7.c f7318u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ w0 f7319v;

    public v0(w0 w0Var, y0 y0Var, i7.c cVar, i7.c cVar2) {
        v4.d.m(cVar, "transitionSpec");
        this.f7319v = w0Var;
        this.f7316s = y0Var;
        this.f7317t = cVar;
        this.f7318u = cVar2;
    }

    public final void a(x0 x0Var) {
        v4.d.m(x0Var, "segment");
        Object objInvoke = this.f7318u.invoke(x0Var.f7326b);
        boolean zD = this.f7319v.f7323d.d();
        y0 y0Var = this.f7316s;
        if (zD) {
            y0Var.d(this.f7318u.invoke(x0Var.f7325a), objInvoke, (z) this.f7317t.invoke(x0Var));
        } else {
            y0Var.e(objInvoke, (z) this.f7317t.invoke(x0Var));
        }
    }

    @Override // c0.s2
    public final Object getValue() {
        a(this.f7319v.f7323d.c());
        return this.f7316s.z.getValue();
    }
}
