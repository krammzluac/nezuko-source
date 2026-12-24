package g1;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f4563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4572j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o0 f4573k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public m0 f4574l;

    public p0(i0 i0Var) {
        v4.d.m(i0Var, "layoutNode");
        this.f4563a = i0Var;
        this.f4564b = 5;
        this.f4573k = new o0(this);
    }

    public static boolean b(i0 i0Var) {
        d.g0 g0Var = i0Var.H;
        return v4.d.c(g0Var != null ? (i0) g0Var.f3661t : null, i0Var);
    }

    public final c1 a() {
        return this.f4563a.P.f4609c;
    }

    public final void c(int i9) {
        int i10 = this.f4572j;
        this.f4572j = i9;
        if ((i10 == 0) != (i9 == 0)) {
            i0 i0VarK = this.f4563a.k();
            p0 p0Var = i0VarK != null ? i0VarK.Q : null;
            if (p0Var != null) {
                p0Var.c(i9 == 0 ? p0Var.f4572j - 1 : p0Var.f4572j + 1);
            }
        }
    }

    public final void d() {
        i0 i0VarK;
        o0 o0Var = this.f4573k;
        boolean z = o0Var.B;
        i0 i0Var = this.f4563a;
        if (z) {
            o0Var.B = false;
            u.i0 i0Var2 = o0Var.C;
            p0 p0Var = o0Var.G;
            boolean z8 = !v4.d.c(i0Var2, p0Var.a().n());
            o0Var.C = (u.i0) p0Var.a().n();
            if (z8 && (i0VarK = i0Var.k()) != null) {
                i0VarK.H(false);
            }
        }
        m0 m0Var = this.f4574l;
        if (m0Var == null || !m0Var.E) {
            return;
        }
        m0Var.E = false;
        Object obj = m0Var.F;
        p0 p0Var2 = m0Var.G;
        r0 r0Var = p0Var2.a().I;
        v4.d.j(r0Var);
        boolean z9 = !v4.d.c(obj, r0Var.f4584y.n());
        r0 r0Var2 = p0Var2.a().I;
        v4.d.j(r0Var2);
        m0Var.F = r0Var2.f4584y.n();
        if (z9) {
            if (b(i0Var)) {
                i0 i0VarK2 = i0Var.k();
                if (i0VarK2 != null) {
                    i0VarK2.H(false);
                    return;
                }
                return;
            }
            i0 i0VarK3 = i0Var.k();
            if (i0VarK3 != null) {
                i0VarK3.F(false);
            }
        }
    }
}
