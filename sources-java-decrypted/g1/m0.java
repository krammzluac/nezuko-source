package g1;

import androidx.compose.ui.platform.AndroidComposeView;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends e1.i0 implements e1.u, b {
    public boolean A;
    public final d0.h C;
    public boolean D;
    public boolean E;
    public Object F;
    public final /* synthetic */ p0 G;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4552w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public w1.a f4553x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f4554y = w1.g.f9609b;
    public boolean z = true;
    public final j0 B = new j0(this, 1);

    public m0(p0 p0Var, d.g0 g0Var) {
        this.G = p0Var;
        d0.h hVar = new d0.h();
        hVar.f3807s = new e1.u[16];
        hVar.f3809u = 0;
        this.C = hVar;
        this.D = true;
        this.E = true;
        this.F = p0Var.f4573k.C;
    }

    @Override // g1.b
    public final v B() {
        return this.G.f4563a.P.f4608b;
    }

    @Override // g1.b
    public final void C() {
        this.G.f4563a.F(false);
    }

    @Override // g1.b
    public final void F(i7.c cVar) {
        List listI = this.G.f4563a.i();
        int size = listI.size();
        for (int i9 = 0; i9 < size; i9++) {
            m0 m0Var = ((i0) listI.get(i9)).Q.f4574l;
            v4.d.j(m0Var);
            cVar.invoke(m0Var);
        }
    }

    @Override // e1.i0
    public final int I() {
        r0 r0Var = this.G.a().I;
        v4.d.j(r0Var);
        return r0Var.I();
    }

    @Override // e1.i0
    public final int J() {
        r0 r0Var = this.G.a().I;
        v4.d.j(r0Var);
        return r0Var.J();
    }

    @Override // e1.i0
    public final void K(long j5, float f9, i7.c cVar) {
        p0 p0Var = this.G;
        p0Var.f4564b = 4;
        this.f4552w = true;
        long j9 = this.f4554y;
        int i9 = w1.g.f9610c;
        if (j5 != j9) {
            P();
        }
        int i10 = 0;
        this.B.f4472g = false;
        i0 i0Var = p0Var.f4563a;
        j1 j1VarS = h.s(i0Var);
        if (p0Var.f4571i) {
            p0Var.f4571i = false;
            p0Var.c(p0Var.f4572j - 1);
        }
        l1 snapshotObserver = j1VarS.getSnapshotObserver();
        l0 l0Var = new l0(p0Var, j5, i10);
        snapshotObserver.getClass();
        v4.d.m(i0Var, "node");
        snapshotObserver.a(i0Var, i0Var.H != null ? snapshotObserver.f4549f : snapshotObserver.f4548e, l0Var);
        this.f4554y = j5;
        p0Var.f4564b = 5;
    }

    public final void O() {
        int i9 = 0;
        this.z = false;
        d0.h hVarM = this.G.f4563a.m();
        int i10 = hVarM.f3809u;
        if (i10 > 0) {
            Object[] objArr = hVarM.f3807s;
            do {
                m0 m0Var = ((i0) objArr[i9]).Q.f4574l;
                v4.d.j(m0Var);
                m0Var.O();
                i9++;
            } while (i9 < i10);
        }
    }

    public final void P() {
        j1 j1Var;
        p0 p0Var = this.G;
        if (p0Var.f4572j > 0) {
            List listI = p0Var.f4563a.i();
            int size = listI.size();
            for (int i9 = 0; i9 < size; i9++) {
                i0 i0Var = (i0) listI.get(i9);
                p0 p0Var2 = i0Var.Q;
                if (p0Var2.f4571i && !p0Var2.f4566d && !i0Var.f4514s && (j1Var = i0Var.z) != null) {
                    ((AndroidComposeView) j1Var).x(i0Var, true, false);
                }
                m0 m0Var = p0Var2.f4574l;
                if (m0Var != null) {
                    m0Var.P();
                }
            }
        }
    }

    public final boolean Q(long j5) {
        w1.a aVar;
        p0 p0Var = this.G;
        i0 i0VarK = p0Var.f4563a.k();
        i0 i0Var = p0Var.f4563a;
        int i9 = 1;
        i0Var.O = i0Var.O || (i0VarK != null && i0VarK.O);
        if (!i0Var.Q.f4568f && (aVar = this.f4553x) != null && w1.a.b(aVar.f9599a, j5)) {
            return false;
        }
        this.f4553x = new w1.a(j5);
        this.B.f4471f = false;
        F(g.f4501y);
        r0 r0Var = p0Var.a().I;
        if (r0Var == null) {
            throw new IllegalStateException("Lookahead result from lookaheadRemeasure cannot be null".toString());
        }
        long jE = q4.a.e(r0Var.f4108s, r0Var.f4109t);
        p0Var.f4564b = 2;
        p0Var.f4568f = false;
        l1 snapshotObserver = h.s(i0Var).getSnapshotObserver();
        l0 l0Var = new l0(p0Var, j5, i9);
        snapshotObserver.getClass();
        snapshotObserver.a(i0Var, i0Var.H != null ? snapshotObserver.f4545b : snapshotObserver.f4546c, l0Var);
        p0Var.f4569g = true;
        p0Var.f4570h = true;
        if (p0.b(i0Var)) {
            p0Var.f4566d = true;
            p0Var.f4567e = true;
        } else {
            p0Var.f4565c = true;
        }
        p0Var.f4564b = 5;
        M(q4.a.e(r0Var.f4108s, r0Var.f4109t));
        return (((int) (jE >> 32)) == r0Var.f4108s && ((int) (4294967295L & jE)) == r0Var.f4109t) ? false : true;
    }

    public final void R() {
        d0.h hVarM = this.G.f4563a.m();
        int i9 = hVarM.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVarM.f3807s;
            int i10 = 0;
            do {
                i0 i0Var = (i0) objArr[i10];
                i0Var.getClass();
                i0.I(i0Var);
                m0 m0Var = i0Var.Q.f4574l;
                v4.d.j(m0Var);
                m0Var.R();
                i10++;
            } while (i10 < i9);
        }
    }

    @Override // e1.u
    public final e1.i0 a(long j5) {
        p0 p0Var = this.G;
        i0 i0Var = p0Var.f4563a;
        i0 i0VarK = i0Var.k();
        if (i0VarK != null) {
            int i9 = i0Var.f4511a0;
            p0 p0Var2 = i0VarK.Q;
            if (i9 != 3 && !i0Var.O) {
                throw new IllegalStateException(("measure() may not be called multiple times on the same Measurable. Current state " + a2.a.F(i0Var.f4511a0) + ". Parent state " + a2.a.E(p0Var2.f4564b) + '.').toString());
            }
            int iE = q.i.e(p0Var2.f4564b);
            int i10 = 1;
            if (iE != 0 && iE != 1) {
                i10 = 2;
                if (iE != 2 && iE != 3) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(a2.a.E(p0Var2.f4564b)));
                }
            }
            i0Var.f4511a0 = i10;
        } else {
            i0Var.f4511a0 = 3;
        }
        i0 i0Var2 = p0Var.f4563a;
        if (i0Var2.f4512b0 == 3) {
            i0Var2.c();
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
        return p0Var.f4574l;
    }

    @Override // g1.b
    public final j0 c() {
        return this.B;
    }

    @Override // g1.b
    public final void h() {
        d0.h hVarM;
        int i9;
        j0 j0Var = this.B;
        j0Var.h();
        p0 p0Var = this.G;
        boolean z = p0Var.f4569g;
        i0 i0Var = p0Var.f4563a;
        if (z && (i9 = (hVarM = i0Var.m()).f3809u) > 0) {
            Object[] objArr = hVarM.f3807s;
            int i10 = 0;
            do {
                i0 i0Var2 = (i0) objArr[i10];
                p0 p0Var2 = i0Var2.Q;
                if (p0Var2.f4568f && i0Var2.f4511a0 == 1) {
                    m0 m0Var = p0Var2.f4574l;
                    v4.d.j(m0Var);
                    w1.a aVar = this.f4553x;
                    v4.d.j(aVar);
                    if (m0Var.Q(aVar.f9599a)) {
                        i0Var.F(false);
                    }
                }
                i10++;
            } while (i10 < i9);
        }
        r0 r0Var = B().I;
        v4.d.j(r0Var);
        if (p0Var.f4570h || (!r0Var.f4580x && p0Var.f4569g)) {
            p0Var.f4569g = false;
            int i11 = p0Var.f4564b;
            p0Var.f4564b = 4;
            l1 snapshotObserver = h.s(i0Var).getSnapshotObserver();
            v.o oVar = new v.o(this, p0Var, r0Var, 2);
            snapshotObserver.getClass();
            v4.d.m(i0Var, "node");
            snapshotObserver.a(i0Var, i0Var.H != null ? snapshotObserver.f4550g : snapshotObserver.f4547d, oVar);
            p0Var.f4564b = i11;
            if (p0Var.f4571i && r0Var.f4580x) {
                requestLayout();
            }
            p0Var.f4570h = false;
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
        return this.z;
    }

    @Override // e1.u
    public final Object n() {
        return this.F;
    }

    @Override // g1.b
    public final void requestLayout() {
        j1 j1Var;
        i0 i0Var = this.G.f4563a;
        if (i0Var.f4514s || (j1Var = i0Var.z) == null) {
            return;
        }
        ((AndroidComposeView) j1Var).x(i0Var, true, false);
    }
}
