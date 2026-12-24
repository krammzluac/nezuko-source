package g1;

import androidx.compose.ui.platform.AndroidComposeView;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends e1.i0 implements e1.u, b {
    public float A;
    public u.i0 C;
    public final d0.h E;
    public boolean F;
    public final /* synthetic */ p0 G;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4559w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4560x;
    public i7.c z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f4561y = w1.g.f9609b;
    public boolean B = true;
    public final j0 D = new j0(this, 0);

    public o0(p0 p0Var) {
        this.G = p0Var;
        d0.h hVar = new d0.h();
        hVar.f3807s = new e1.u[16];
        hVar.f3809u = 0;
        this.E = hVar;
        this.F = true;
    }

    @Override // g1.b
    public final v B() {
        return this.G.f4563a.P.f4608b;
    }

    @Override // g1.b
    public final void C() {
        this.G.f4563a.H(false);
    }

    @Override // g1.b
    public final void F(i7.c cVar) {
        List listI = this.G.f4563a.i();
        int size = listI.size();
        for (int i9 = 0; i9 < size; i9++) {
            cVar.invoke(((i0) listI.get(i9)).Q.f4573k);
        }
    }

    @Override // e1.i0
    public final int I() {
        return this.G.a().I();
    }

    @Override // e1.i0
    public final int J() {
        return this.G.a().J();
    }

    @Override // e1.i0
    public final void K(long j5, float f9, i7.c cVar) {
        long j9 = this.f4561y;
        int i9 = w1.g.f9610c;
        if (j5 != j9) {
            O();
        }
        p0 p0Var = this.G;
        if (p0.b(p0Var.f4563a)) {
            e1.g0 g0Var = e1.h0.f4103a;
            m0 m0Var = p0Var.f4574l;
            v4.d.j(m0Var);
            e1.h0.a(g0Var, m0Var, (int) (j5 >> 32), (int) (4294967295L & j5));
        }
        p0Var.f4564b = 3;
        P(j5, f9, cVar);
        p0Var.f4564b = 5;
    }

    public final void O() {
        p0 p0Var = this.G;
        if (p0Var.f4572j > 0) {
            List listI = p0Var.f4563a.i();
            int size = listI.size();
            for (int i9 = 0; i9 < size; i9++) {
                i0 i0Var = (i0) listI.get(i9);
                p0 p0Var2 = i0Var.Q;
                if (p0Var2.f4571i && !p0Var2.f4566d) {
                    i0Var.G(false);
                }
                p0Var2.f4573k.O();
            }
        }
    }

    public final void P(long j5, float f9, i7.c cVar) {
        this.f4561y = j5;
        this.A = f9;
        this.z = cVar;
        this.f4560x = true;
        this.D.f4472g = false;
        p0 p0Var = this.G;
        if (p0Var.f4571i) {
            p0Var.f4571i = false;
            p0Var.c(p0Var.f4572j - 1);
        }
        l1 snapshotObserver = h.s(p0Var.f4563a).getSnapshotObserver();
        i0 i0Var = p0Var.f4563a;
        n0 n0Var = new n0(cVar, p0Var, j5, f9);
        snapshotObserver.getClass();
        v4.d.m(i0Var, "node");
        snapshotObserver.a(i0Var, snapshotObserver.f4548e, n0Var);
    }

    public final boolean Q(long j5) {
        p0 p0Var = this.G;
        j1 j1VarS = h.s(p0Var.f4563a);
        i0 i0Var = p0Var.f4563a;
        i0 i0VarK = i0Var.k();
        boolean z = true;
        i0Var.O = i0Var.O || (i0VarK != null && i0VarK.O);
        if (!i0Var.Q.f4565c && w1.a.b(this.f4111v, j5)) {
            v4.d.m(i0Var, "layoutNode");
            ((AndroidComposeView) j1VarS).U.d(i0Var);
            i0Var.K();
            return false;
        }
        this.D.f4471f = false;
        F(g.C);
        this.f4559w = true;
        long j9 = p0Var.a().f4110u;
        N(j5);
        if (p0Var.f4564b != 5) {
            throw new IllegalStateException("layout state is not idle before measure starts".toString());
        }
        p0Var.f4564b = 1;
        p0Var.f4565c = false;
        l1 snapshotObserver = h.s(i0Var).getSnapshotObserver();
        l0 l0Var = new l0(p0Var, j5, 2);
        snapshotObserver.getClass();
        snapshotObserver.a(i0Var, snapshotObserver.f4546c, l0Var);
        if (p0Var.f4564b == 1) {
            p0Var.f4566d = true;
            p0Var.f4567e = true;
            p0Var.f4564b = 5;
        }
        if (w1.h.a(p0Var.a().f4110u, j9) && p0Var.a().f4108s == this.f4108s && p0Var.a().f4109t == this.f4109t) {
            z = false;
        }
        M(q4.a.e(p0Var.a().f4108s, p0Var.a().f4109t));
        return z;
    }

    @Override // e1.u
    public final e1.i0 a(long j5) {
        p0 p0Var = this.G;
        i0 i0Var = p0Var.f4563a;
        if (i0Var.f4512b0 == 3) {
            i0Var.c();
        }
        i0 i0Var2 = p0Var.f4563a;
        int i9 = 1;
        if (p0.b(i0Var2)) {
            this.f4559w = true;
            N(j5);
            i0Var2.getClass();
            i0Var2.f4511a0 = 3;
            m0 m0Var = p0Var.f4574l;
            v4.d.j(m0Var);
            m0Var.a(j5);
        }
        i0 i0VarK = i0Var2.k();
        if (i0VarK != null) {
            int i10 = i0Var2.Z;
            p0 p0Var2 = i0VarK.Q;
            if (i10 != 3 && !i0Var2.O) {
                throw new IllegalStateException(("measure() may not be called multiple times on the same Measurable. Current state " + a2.a.F(i0Var2.Z) + ". Parent state " + a2.a.E(p0Var2.f4564b) + '.').toString());
            }
            int iE = q.i.e(p0Var2.f4564b);
            if (iE != 0) {
                i9 = 2;
                if (iE != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(a2.a.E(p0Var2.f4564b)));
                }
            }
            i0Var2.Z = i9;
        } else {
            i0Var2.Z = 3;
        }
        Q(j5);
        return this;
    }

    @Override // g1.b
    public final b b() {
        p0 p0Var;
        i0 i0VarK = this.G.f4563a.k();
        if (i0VarK == null || (p0Var = i0VarK.Q) == null) {
            return null;
        }
        return p0Var.f4573k;
    }

    @Override // g1.b
    public final j0 c() {
        return this.D;
    }

    @Override // g1.b
    public final void h() {
        d0.h hVarM;
        int i9;
        j0 j0Var = this.D;
        j0Var.h();
        p0 p0Var = this.G;
        boolean z = p0Var.f4566d;
        i0 i0Var = p0Var.f4563a;
        if (z && (i9 = (hVarM = i0Var.m()).f3809u) > 0) {
            Object[] objArr = hVarM.f3807s;
            int i10 = 0;
            do {
                i0 i0Var2 = (i0) objArr[i10];
                if (i0Var2.Q.f4565c && i0Var2.Z == 1 && i0.C(i0Var2)) {
                    i0Var.H(false);
                }
                i10++;
            } while (i10 < i9);
        }
        if (p0Var.f4567e || (!B().f4580x && p0Var.f4566d)) {
            p0Var.f4566d = false;
            int i11 = p0Var.f4564b;
            p0Var.f4564b = 3;
            l1 snapshotObserver = h.s(i0Var).getSnapshotObserver();
            v.o oVar = new v.o(p0Var, this, i0Var, 3);
            snapshotObserver.getClass();
            snapshotObserver.a(i0Var, snapshotObserver.f4547d, oVar);
            p0Var.f4564b = i11;
            if (B().f4580x && p0Var.f4571i) {
                requestLayout();
            }
            p0Var.f4567e = false;
        }
        if (j0Var.f4469d) {
            j0Var.f4470e = true;
        }
        if (j0Var.f4467b && j0Var.e()) {
            j0Var.g();
        }
    }

    @Override // g1.b
    public final boolean j() {
        return this.G.f4563a.K;
    }

    @Override // e1.u
    public final Object n() {
        return this.C;
    }

    @Override // g1.b
    public final void requestLayout() {
        this.G.f4563a.G(false);
    }
}
