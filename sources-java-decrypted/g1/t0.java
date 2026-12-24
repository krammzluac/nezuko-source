package g1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f4592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0.e1 f4593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f1 f4595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0.h f4596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d0.h f4598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w1.a f4599h;

    public t0(i0 i0Var) {
        v4.d.m(i0Var, "root");
        this.f4592a = i0Var;
        this.f4593b = new c0.e1(0);
        this.f4595d = new f1();
        d0.h hVar = new d0.h();
        hVar.f3807s = new i1[16];
        hVar.f3809u = 0;
        this.f4596e = hVar;
        this.f4597f = 1L;
        d0.h hVar2 = new d0.h();
        hVar2.f3807s = new s0[16];
        hVar2.f3809u = 0;
        this.f4598g = hVar2;
    }

    public static boolean e(i0 i0Var) {
        j0 j0Var;
        p0 p0Var = i0Var.Q;
        if (p0Var.f4569g) {
            if (i0Var.f4511a0 == 1) {
                return true;
            }
            m0 m0Var = p0Var.f4574l;
            if (m0Var != null && (j0Var = m0Var.B) != null && j0Var.e()) {
                return true;
            }
        }
        return false;
    }

    public final void a(boolean z) {
        f1 f1Var = this.f4595d;
        if (z) {
            f1Var.getClass();
            i0 i0Var = this.f4592a;
            v4.d.m(i0Var, "rootNode");
            d0.h hVar = f1Var.f4495a;
            hVar.g();
            hVar.b(i0Var);
            i0Var.W = true;
        }
        e1 e1Var = e1.f4494a;
        d0.h hVar2 = f1Var.f4495a;
        Object[] objArr = hVar2.f3807s;
        int i9 = hVar2.f3809u;
        v4.d.m(objArr, "<this>");
        Arrays.sort(objArr, 0, i9, e1Var);
        int i10 = hVar2.f3809u;
        if (i10 > 0) {
            int i11 = i10 - 1;
            Object[] objArr2 = hVar2.f3807s;
            do {
                i0 i0Var2 = (i0) objArr2[i11];
                if (i0Var2.W) {
                    f1.a(i0Var2);
                }
                i11--;
            } while (i11 >= 0);
        }
        hVar2.g();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public final boolean b(i0 i0Var, w1.a aVar) {
        boolean zQ;
        d.g0 g0Var = i0Var.H;
        if (g0Var == null) {
            return false;
        }
        p0 p0Var = i0Var.Q;
        if (aVar == null) {
            m0 m0Var = p0Var.f4574l;
            w1.a aVar2 = m0Var != null ? m0Var.f4553x : null;
            if (aVar2 == null || g0Var == null) {
                zQ = false;
            } else {
                v4.d.j(m0Var);
                zQ = m0Var.Q(aVar2.f9599a);
            }
        } else if (g0Var != null) {
            m0 m0Var2 = p0Var.f4574l;
            v4.d.j(m0Var2);
            zQ = m0Var2.Q(aVar.f9599a);
        } else {
            zQ = false;
        }
        i0 i0VarK = i0Var.k();
        if (zQ && i0VarK != null) {
            if (i0VarK.H == null) {
                n(i0VarK, false);
            } else {
                int i9 = i0Var.f4511a0;
                if (i9 == 1) {
                    l(i0VarK, false);
                } else if (i9 == 2) {
                    k(i0VarK, false);
                }
            }
        }
        return zQ;
    }

    public final boolean c(i0 i0Var, w1.a aVar) {
        boolean zB = aVar != null ? i0Var.B(aVar) : i0.C(i0Var);
        i0 i0VarK = i0Var.k();
        if (zB && i0VarK != null) {
            int i9 = i0Var.Z;
            if (i9 == 1) {
                n(i0VarK, false);
            } else if (i9 == 2) {
                m(i0VarK, false);
            }
        }
        return zB;
    }

    public final void d(i0 i0Var) {
        c0.e1 e1Var = this.f4593b;
        if (((r1) e1Var.f2470e).isEmpty()) {
            return;
        }
        if (!this.f4594c) {
            throw new IllegalStateException("Check failed.".toString());
        }
        p0 p0Var = i0Var.Q;
        if (!(!p0Var.f4565c)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        d0.h hVarM = i0Var.m();
        int i9 = hVarM.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVarM.f3807s;
            int i10 = 0;
            do {
                i0 i0Var2 = (i0) objArr[i10];
                if (i0Var2.Q.f4565c && e1Var.c(i0Var2)) {
                    i(i0Var2);
                }
                if (!i0Var2.Q.f4565c) {
                    d(i0Var2);
                }
                i10++;
            } while (i10 < i9);
        }
        if (p0Var.f4565c && e1Var.c(i0Var)) {
            i(i0Var);
        }
    }

    public final boolean f(r.j0 j0Var) {
        boolean z;
        c0.e1 e1Var = this.f4593b;
        i0 i0Var = this.f4592a;
        if (!i0Var.u()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!i0Var.K) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(!this.f4594c)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i9 = 0;
        if (this.f4599h != null) {
            this.f4594c = true;
            try {
                if (!((r1) e1Var.f2470e).isEmpty()) {
                    z = false;
                    while (!((r1) e1Var.f2470e).isEmpty()) {
                        i0 i0Var2 = (i0) ((r1) e1Var.f2470e).first();
                        v4.d.l(i0Var2, "node");
                        e1Var.c(i0Var2);
                        boolean zI = i(i0Var2);
                        if (i0Var2 == i0Var && zI) {
                            z = true;
                        }
                    }
                    if (j0Var != null) {
                        j0Var.invoke();
                    }
                } else {
                    z = false;
                }
                this.f4594c = false;
            } catch (Throwable th) {
                this.f4594c = false;
                throw th;
            }
        } else {
            z = false;
        }
        d0.h hVar = this.f4596e;
        int i10 = hVar.f3809u;
        if (i10 > 0) {
            Object[] objArr = hVar.f3807s;
            do {
                ((i1) objArr[i9]).a();
                i9++;
            } while (i9 < i10);
        }
        hVar.g();
        return z;
    }

    public final void g() {
        i0 i0Var = this.f4592a;
        if (!i0Var.u()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!i0Var.K) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(!this.f4594c)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (this.f4599h != null) {
            this.f4594c = true;
            try {
                h(i0Var);
            } finally {
                this.f4594c = false;
            }
        }
    }

    public final void h(i0 i0Var) {
        j(i0Var);
        d0.h hVarM = i0Var.m();
        int i9 = hVarM.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVarM.f3807s;
            int i10 = 0;
            do {
                i0 i0Var2 = (i0) objArr[i10];
                if (i0Var2.Z == 1 || i0Var2.Q.f4573k.D.e()) {
                    h(i0Var2);
                }
                i10++;
            } while (i10 < i9);
        }
        j(i0Var);
    }

    public final boolean i(i0 i0Var) {
        w1.a aVar;
        boolean zB;
        boolean zC;
        m0 m0Var;
        j0 j0Var;
        boolean z = i0Var.K;
        int i9 = 0;
        p0 p0Var = i0Var.Q;
        if (!z && ((!p0Var.f4565c || (i0Var.Z != 1 && !p0Var.f4573k.D.e())) && !v4.d.c(i0Var.v(), Boolean.TRUE) && !e(i0Var) && !p0Var.f4573k.D.e() && ((m0Var = p0Var.f4574l) == null || (j0Var = m0Var.B) == null || !j0Var.e()))) {
            return false;
        }
        boolean z8 = p0Var.f4568f;
        i0 i0Var2 = this.f4592a;
        if (z8 || p0Var.f4565c) {
            if (i0Var == i0Var2) {
                aVar = this.f4599h;
                v4.d.j(aVar);
            } else {
                aVar = null;
            }
            zB = p0Var.f4568f ? b(i0Var, aVar) : false;
            zC = c(i0Var, aVar);
        } else {
            zC = false;
            zB = false;
        }
        if ((zB || p0Var.f4569g) && v4.d.c(i0Var.v(), Boolean.TRUE)) {
            if (i0Var.f4512b0 == 3) {
                i0Var.d();
            }
            m0 m0Var2 = p0Var.f4574l;
            v4.d.j(m0Var2);
            if (!m0Var2.f4552w) {
                throw new IllegalStateException("Check failed.".toString());
            }
            m0Var2.K(m0Var2.f4554y, 0.0f, null);
        }
        if (p0Var.f4566d && i0Var.K) {
            o0 o0Var = p0Var.f4573k;
            if (i0Var == i0Var2) {
                if (i0Var.f4512b0 == 3) {
                    i0Var.d();
                }
                e1.g0 g0Var = e1.h0.f4103a;
                int iJ = o0Var.J();
                w1.i iVar = i0Var.I;
                i0 i0VarK = i0Var.k();
                v vVar = i0VarK != null ? i0VarK.P.f4608b : null;
                int i10 = e1.h0.f4105c;
                w1.i iVar2 = e1.h0.f4104b;
                e1.h0.f4105c = iJ;
                e1.h0.f4104b = iVar;
                boolean zG = e1.g0.g(vVar);
                e1.h0.c(g0Var, o0Var, 0, 0);
                if (vVar != null) {
                    vVar.f4580x = zG;
                }
                e1.h0.f4105c = i10;
                e1.h0.f4104b = iVar2;
            } else {
                if (i0Var.f4512b0 == 3) {
                    i0Var.d();
                }
                try {
                    i0Var.X = true;
                    if (!o0Var.f4560x) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    o0Var.P(o0Var.f4561y, o0Var.A, o0Var.z);
                    i0Var.X = false;
                } catch (Throwable th) {
                    i0Var.X = false;
                    throw th;
                }
            }
            this.f4595d.f4495a.b(i0Var);
            i0Var.W = true;
        }
        d0.h hVar = this.f4598g;
        if (hVar.k()) {
            int i11 = hVar.f3809u;
            if (i11 > 0) {
                Object[] objArr = hVar.f3807s;
                do {
                    s0 s0Var = (s0) objArr[i9];
                    if (s0Var.f4589a.u()) {
                        boolean z9 = s0Var.f4590b;
                        boolean z10 = s0Var.f4591c;
                        i0 i0Var3 = s0Var.f4589a;
                        if (z9) {
                            l(i0Var3, z10);
                        } else {
                            n(i0Var3, z10);
                        }
                    }
                    i9++;
                } while (i9 < i11);
            }
            hVar.g();
        }
        return zC;
    }

    public final void j(i0 i0Var) {
        w1.a aVar;
        p0 p0Var = i0Var.Q;
        if (p0Var.f4565c || p0Var.f4568f) {
            if (i0Var == this.f4592a) {
                aVar = this.f4599h;
                v4.d.j(aVar);
            } else {
                aVar = null;
            }
            if (i0Var.Q.f4568f) {
                b(i0Var, aVar);
            }
            c(i0Var, aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029  */
    /* JADX WARN: Code duplicated, block: B:19:0x002d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    public final boolean k(i0 i0Var, boolean z) {
        i0 i0VarK;
        v4.d.m(i0Var, "layoutNode");
        p0 p0Var = i0Var.Q;
        int iE = q.i.e(p0Var.f4564b);
        if (iE == 0) {
            if ((p0Var.f4568f && !p0Var.f4569g) || z) {
                p0Var.f4569g = true;
                p0Var.f4570h = true;
                p0Var.f4566d = true;
                p0Var.f4567e = true;
                if (v4.d.c(i0Var.v(), Boolean.TRUE) && (((i0VarK = i0Var.k()) == null || !i0VarK.Q.f4568f) && (i0VarK == null || !i0VarK.Q.f4569g))) {
                    this.f4593b.a(i0Var);
                }
                if (!this.f4594c) {
                    return true;
                }
            }
        } else if (iE != 1) {
            if (iE == 2) {
                if (p0Var.f4568f) {
                    p0Var.f4569g = true;
                    p0Var.f4570h = true;
                    p0Var.f4566d = true;
                    p0Var.f4567e = true;
                    if (v4.d.c(i0Var.v(), Boolean.TRUE)) {
                        this.f4593b.a(i0Var);
                    }
                    if (!this.f4594c) {
                        return true;
                    }
                } else {
                    p0Var.f4569g = true;
                    p0Var.f4570h = true;
                    p0Var.f4566d = true;
                    p0Var.f4567e = true;
                    if (v4.d.c(i0Var.v(), Boolean.TRUE)) {
                        this.f4593b.a(i0Var);
                    }
                    if (!this.f4594c) {
                        return true;
                    }
                }
            } else if (iE != 3) {
                if (iE != 4) {
                    throw new androidx.fragment.app.q();
                }
                if (p0Var.f4568f) {
                    p0Var.f4569g = true;
                    p0Var.f4570h = true;
                    p0Var.f4566d = true;
                    p0Var.f4567e = true;
                    if (v4.d.c(i0Var.v(), Boolean.TRUE)) {
                        this.f4593b.a(i0Var);
                    }
                    if (!this.f4594c) {
                        return true;
                    }
                } else {
                    p0Var.f4569g = true;
                    p0Var.f4570h = true;
                    p0Var.f4566d = true;
                    p0Var.f4567e = true;
                    if (v4.d.c(i0Var.v(), Boolean.TRUE)) {
                        this.f4593b.a(i0Var);
                    }
                    if (!this.f4594c) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    public final boolean l(i0 i0Var, boolean z) {
        i0 i0VarK;
        v4.d.m(i0Var, "layoutNode");
        if (i0Var.H == null) {
            throw new IllegalStateException("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadLayout".toString());
        }
        p0 p0Var = i0Var.Q;
        int iE = q.i.e(p0Var.f4564b);
        if (iE == 0) {
            this.f4598g.b(new s0(i0Var, true, z));
        } else if (iE != 1) {
            if (iE == 2 || iE == 3) {
                this.f4598g.b(new s0(i0Var, true, z));
            } else {
                if (iE != 4) {
                    throw new androidx.fragment.app.q();
                }
                if (!p0Var.f4568f || z) {
                    p0Var.f4568f = true;
                    p0Var.f4565c = true;
                    if ((v4.d.c(i0Var.v(), Boolean.TRUE) || e(i0Var)) && ((i0VarK = i0Var.k()) == null || !i0VarK.Q.f4568f)) {
                        this.f4593b.a(i0Var);
                    }
                    if (!this.f4594c) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean m(i0 i0Var, boolean z) {
        i0 i0VarK;
        v4.d.m(i0Var, "layoutNode");
        p0 p0Var = i0Var.Q;
        int iE = q.i.e(p0Var.f4564b);
        if (iE == 0 || iE == 1 || iE == 2 || iE == 3) {
            return false;
        }
        if (iE != 4) {
            throw new androidx.fragment.app.q();
        }
        if (!z && (p0Var.f4565c || p0Var.f4566d)) {
            return false;
        }
        p0Var.f4566d = true;
        p0Var.f4567e = true;
        if (i0Var.K && (((i0VarK = i0Var.k()) == null || !i0VarK.Q.f4566d) && (i0VarK == null || !i0VarK.Q.f4565c))) {
            this.f4593b.a(i0Var);
        }
        return !this.f4594c;
    }

    public final boolean n(i0 i0Var, boolean z) {
        i0 i0VarK;
        v4.d.m(i0Var, "layoutNode");
        p0 p0Var = i0Var.Q;
        int iE = q.i.e(p0Var.f4564b);
        if (iE == 0 || iE == 1) {
            return false;
        }
        if (iE == 2 || iE == 3) {
            this.f4598g.b(new s0(i0Var, false, z));
            return false;
        }
        if (iE != 4) {
            throw new androidx.fragment.app.q();
        }
        if (p0Var.f4565c && !z) {
            return false;
        }
        p0Var.f4565c = true;
        if ((i0Var.K || i0Var.Z == 1 || p0Var.f4573k.D.e()) && ((i0VarK = i0Var.k()) == null || !i0VarK.Q.f4565c)) {
            this.f4593b.a(i0Var);
        }
        return !this.f4594c;
    }

    public final void o(long j5) {
        w1.a aVar = this.f4599h;
        if (aVar != null && w1.a.b(aVar.f9599a, j5)) {
            return;
        }
        if (!(!this.f4594c)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.f4599h = new w1.a(j5);
        i0 i0Var = this.f4592a;
        i0Var.Q.f4565c = true;
        this.f4593b.a(i0Var);
    }
}
