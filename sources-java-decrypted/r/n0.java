package r;

import c0.s2;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s2 f7674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s2 f7675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s2 f7676c;

    public n0(c0.j1 j1Var, c0.j1 j1Var2, c0.j1 j1Var3) {
        v4.d.m(j1Var, "isPressed");
        v4.d.m(j1Var2, "isHovered");
        v4.d.m(j1Var3, "isFocused");
        this.f7674a = j1Var;
        this.f7675b = j1Var2;
        this.f7676c = j1Var3;
    }

    @Override // r.o1
    public final void d(g1.k0 k0Var) {
        long jB;
        v4.d.m(k0Var, "<this>");
        k0Var.b();
        boolean zBooleanValue = ((Boolean) this.f7674a.getValue()).booleanValue();
        u0.c cVar = k0Var.f4532s;
        if (zBooleanValue) {
            jB = s0.r.b(s0.r.f8397b, 0.3f);
        } else if (!((Boolean) this.f7675b.getValue()).booleanValue() && !((Boolean) this.f7676c.getValue()).booleanValue()) {
            return;
        } else {
            jB = s0.r.b(s0.r.f8397b, 0.1f);
        }
        u0.f.e(k0Var, jB, cVar.d(), 122);
    }
}
