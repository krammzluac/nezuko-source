package g1;

import android.content.Context;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.k2;
import androidx.compose.ui.platform.l2;
import androidx.compose.ui.platform.y1;
import com.google.android.gms.internal.measurement.r4;
import java.lang.ref.Reference;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class c1 extends q0 implements e1.u, e1.l, k1, i7.c {
    public static final s0.b0 R;
    public static final y S;
    public static final androidx.fragment.app.n0 T;
    public static final androidx.fragment.app.n0 U;
    public c1 A;
    public boolean B;
    public boolean C;
    public i7.c D;
    public w1.b E;
    public w1.i F;
    public float G;
    public e1.w H;
    public r0 I;
    public LinkedHashMap J;
    public long K;
    public float L;
    public r0.b M;
    public y N;
    public final r.j0 O;
    public boolean P;
    public g1 Q;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final i0 f4491y;
    public c1 z;

    static {
        s0.b0 b0Var = new s0.b0();
        b0Var.f8359s = 1.0f;
        b0Var.f8360t = 1.0f;
        b0Var.f8361u = 1.0f;
        long j5 = s0.u.f8409a;
        b0Var.f8365y = j5;
        b0Var.z = j5;
        b0Var.D = 8.0f;
        b0Var.E = s0.j0.f8386b;
        b0Var.F = s0.z.f8414a;
        b0Var.H = 0;
        int i9 = r0.f.f7803d;
        b0Var.I = new w1.c(1.0f, 1.0f);
        R = b0Var;
        S = new y();
        T = new androidx.fragment.app.n0(0);
        U = new androidx.fragment.app.n0(1);
    }

    public c1(i0 i0Var) {
        v4.d.m(i0Var, "layoutNode");
        this.f4491y = i0Var;
        this.E = i0Var.G;
        this.F = i0Var.I;
        this.G = 0.8f;
        this.K = w1.g.f9609b;
        this.O = new r.j0(14, this);
    }

    public final void A0(n nVar, z0 z0Var, long j5, s sVar, boolean z, boolean z8, float f9) {
        int i9;
        if (nVar == null) {
            o0(z0Var, j5, sVar, z, z8);
            return;
        }
        androidx.fragment.app.n0 n0Var = (androidx.fragment.app.n0) z0Var;
        switch (n0Var.f1419s) {
            case 0:
                n0.m mVar = ((e) ((n1) nVar)).C;
                v4.d.k(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
                break;
            default:
                break;
        }
        switch (n0Var.f1419s) {
            case 0:
                i9 = 16;
                break;
            default:
                i9 = 8;
                break;
        }
        A0(h.d(nVar, i9), z0Var, j5, sVar, z, z8, f9);
    }

    public final long B0(long j5) {
        g1 g1Var = this.Q;
        if (g1Var != null) {
            j5 = g1Var.i(false, j5);
        }
        long j9 = this.K;
        float fC = r0.c.c(j5);
        int i9 = w1.g.f9610c;
        return s7.z.f(fC + ((int) (j9 >> 32)), r0.c.d(j5) + ((int) (j9 & 4294967295L)));
    }

    public final void C0() {
        c1 c1Var;
        s0.b0 b0Var;
        g1 g1Var = this.Q;
        s0.b0 b0Var2 = R;
        i0 i0Var = this.f4491y;
        if (g1Var != null) {
            i7.c cVar = this.D;
            if (cVar == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            b0Var2.f8359s = 1.0f;
            b0Var2.f8360t = 1.0f;
            b0Var2.f8361u = 1.0f;
            b0Var2.f8362v = 0.0f;
            b0Var2.f8363w = 0.0f;
            b0Var2.f8364x = 0.0f;
            long j5 = s0.u.f8409a;
            b0Var2.f8365y = j5;
            b0Var2.z = j5;
            b0Var2.A = 0.0f;
            b0Var2.B = 0.0f;
            b0Var2.C = 0.0f;
            b0Var2.D = 8.0f;
            b0Var2.E = s0.j0.f8386b;
            b0Var2.F = s0.z.f8414a;
            b0Var2.G = false;
            b0Var2.H = 0;
            int i9 = r0.f.f7803d;
            w1.b bVar = i0Var.G;
            v4.d.m(bVar, "<set-?>");
            b0Var2.I = bVar;
            q4.a.G0(this.f4110u);
            h.s(i0Var).getSnapshotObserver().a(this, g.F, new r.j0(15, cVar));
            y yVar = this.N;
            if (yVar == null) {
                yVar = new y();
                this.N = yVar;
            }
            float f9 = b0Var2.f8359s;
            yVar.f4615a = f9;
            float f10 = b0Var2.f8360t;
            yVar.f4616b = f10;
            float f11 = b0Var2.f8362v;
            yVar.f4617c = f11;
            float f12 = b0Var2.f8363w;
            yVar.f4618d = f12;
            float f13 = b0Var2.A;
            yVar.f4619e = f13;
            float f14 = b0Var2.B;
            yVar.f4620f = f14;
            float f15 = b0Var2.C;
            yVar.f4621g = f15;
            float f16 = b0Var2.D;
            yVar.f4622h = f16;
            long j9 = b0Var2.E;
            yVar.f4623i = j9;
            g1Var.a(f9, f10, b0Var2.f8361u, f11, f12, b0Var2.f8364x, f13, f14, f15, f16, j9, b0Var2.F, b0Var2.G, b0Var2.f8365y, b0Var2.z, b0Var2.H, i0Var.I, i0Var.G);
            b0Var = b0Var2;
            c1Var = this;
            c1Var.C = b0Var.G;
        } else {
            c1Var = this;
            b0Var = b0Var2;
            if (c1Var.D != null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
        c1Var.G = b0Var.f8361u;
        j1 j1Var = i0Var.z;
        if (j1Var != null) {
            ((AndroidComposeView) j1Var).v(i0Var);
        }
    }

    public final boolean D0(long j5) {
        float fC = r0.c.c(j5);
        if (Float.isInfinite(fC) || Float.isNaN(fC)) {
            return false;
        }
        float fD = r0.c.d(j5);
        if (Float.isInfinite(fD) || Float.isNaN(fD)) {
            return false;
        }
        g1 g1Var = this.Q;
        return g1Var == null || !this.C || g1Var.j(j5);
    }

    @Override // e1.i0
    public void K(long j5, float f9, i7.c cVar) {
        t0(cVar, false);
        long j9 = this.K;
        int i9 = w1.g.f9610c;
        if (j9 != j5) {
            this.K = j5;
            i0 i0Var = this.f4491y;
            i0Var.Q.f4573k.O();
            g1 g1Var = this.Q;
            if (g1Var != null) {
                g1Var.e(j5);
            } else {
                c1 c1Var = this.A;
                if (c1Var != null) {
                    c1Var.p0();
                }
            }
            q0.X(this);
            j1 j1Var = i0Var.z;
            if (j1Var != null) {
                ((AndroidComposeView) j1Var).v(i0Var);
            }
        }
        this.L = f9;
    }

    @Override // g1.q0
    public final q0 Q() {
        return this.z;
    }

    @Override // g1.q0
    public final e1.l R() {
        return this;
    }

    @Override // g1.q0
    public final boolean S() {
        return this.H != null;
    }

    @Override // g1.q0
    public final i0 T() {
        return this.f4491y;
    }

    @Override // g1.q0
    public final e1.w U() {
        e1.w wVar = this.H;
        if (wVar != null) {
            return wVar;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier".toString());
    }

    @Override // g1.q0
    public final q0 V() {
        return this.A;
    }

    @Override // g1.q0
    public final long W() {
        return this.K;
    }

    @Override // g1.q0
    public final void Y() {
        K(this.K, this.L, this.D);
    }

    public final void Z(c1 c1Var, r0.b bVar, boolean z) {
        if (c1Var == this) {
            return;
        }
        c1 c1Var2 = this.A;
        if (c1Var2 != null) {
            c1Var2.Z(c1Var, bVar, z);
        }
        long j5 = this.K;
        int i9 = w1.g.f9610c;
        float f9 = (int) (j5 >> 32);
        bVar.f7779a -= f9;
        bVar.f7781c -= f9;
        float f10 = (int) (j5 & 4294967295L);
        bVar.f7780b -= f10;
        bVar.f7782d -= f10;
        g1 g1Var = this.Q;
        if (g1Var != null) {
            g1Var.g(bVar, true);
            if (this.C && z) {
                long j9 = this.f4110u;
                bVar.a(0.0f, 0.0f, (int) (j9 >> 32), (int) (j9 & 4294967295L));
            }
        }
    }

    public final long a0(c1 c1Var, long j5) {
        if (c1Var == this) {
            return j5;
        }
        c1 c1Var2 = this.A;
        return (c1Var2 == null || v4.d.c(c1Var, c1Var2)) ? i0(j5) : i0(c1Var2.a0(c1Var, j5));
    }

    public final long b0(long j5) {
        return s7.z.i(Math.max(0.0f, (r0.f.d(j5) - J()) / 2.0f), Math.max(0.0f, (r0.f.b(j5) - I()) / 2.0f));
    }

    public abstract r0 c0(d.g0 g0Var);

    public final float d0(long j5, long j9) {
        if (J() >= r0.f.d(j9) && I() >= r0.f.b(j9)) {
            return Float.POSITIVE_INFINITY;
        }
        long jB0 = b0(j9);
        float fD = r0.f.d(jB0);
        float fB = r0.f.b(jB0);
        float fC = r0.c.c(j5);
        float fMax = Math.max(0.0f, fC < 0.0f ? -fC : fC - J());
        float fD2 = r0.c.d(j5);
        long jF = s7.z.f(fMax, Math.max(0.0f, fD2 < 0.0f ? -fD2 : fD2 - I()));
        if ((fD > 0.0f || fB > 0.0f) && r0.c.c(jF) <= fD && r0.c.d(jF) <= fB) {
            return (r0.c.d(jF) * r0.c.d(jF)) + (r0.c.c(jF) * r0.c.c(jF));
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void e0(s0.p pVar) {
        v4.d.m(pVar, "canvas");
        g1 g1Var = this.Q;
        if (g1Var != null) {
            g1Var.d(pVar);
            return;
        }
        long j5 = this.K;
        int i9 = w1.g.f9610c;
        float f9 = (int) (j5 >> 32);
        float f10 = (int) (j5 & 4294967295L);
        pVar.o(f9, f10);
        g0(pVar);
        pVar.o(-f9, -f10);
    }

    public final void f0(s0.p pVar, s0.e eVar) {
        v4.d.m(pVar, "canvas");
        v4.d.m(eVar, "paint");
        long j5 = this.f4110u;
        pVar.c(new r0.d(0.5f, 0.5f, ((int) (j5 >> 32)) - 0.5f, ((int) (j5 & 4294967295L)) - 0.5f), eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [g1.k0] */
    /* JADX WARN: Type inference failed for: r9v0, types: [g1.o] */
    public final void g0(s0.p pVar) {
        boolean zK = h.k(4);
        n nVar = null;
        n0.n nVarL0 = l0();
        if (zK || (nVarL0 = nVarL0.f6642v) != null) {
            for (n0.n nVarM0 = m0(zK); nVarM0 != null && (nVarM0.f6641u & 4) != 0; nVarM0 = nVarM0.f6643w) {
                if ((nVarM0.f6640t & 4) != 0) {
                    nVar = (o) (nVarM0 instanceof o ? nVarM0 : null);
                    break;
                } else {
                    if (nVarM0 == nVarL0) {
                        break;
                    }
                }
            }
        }
        ?? r9 = nVar;
        if (r9 == 0) {
            x0(pVar);
            return;
        }
        i0 i0Var = this.f4491y;
        i0Var.getClass();
        h.s(i0Var).getSharedDrawScope().a(pVar, q4.a.G0(this.f4110u), this, r9);
    }

    @Override // w1.b
    public final float getDensity() {
        return this.f4491y.G.getDensity();
    }

    @Override // e1.y
    public final w1.i getLayoutDirection() {
        return this.f4491y.I;
    }

    public final c1 h0(c1 c1Var) {
        i0 i0Var = this.f4491y;
        i0 i0Var2 = c1Var.f4491y;
        if (i0Var2 == i0Var) {
            n0.n nVarL0 = c1Var.l0();
            n0.n nVar = l0().f6639s;
            if (!nVar.B) {
                throw new IllegalStateException("Check failed.".toString());
            }
            for (n0.n nVar2 = nVar.f6642v; nVar2 != null; nVar2 = nVar2.f6642v) {
                if ((nVar2.f6640t & 2) != 0 && nVar2 == nVarL0) {
                    return c1Var;
                }
            }
            return this;
        }
        i0 i0VarK = i0Var2;
        while (i0VarK.A > i0Var.A) {
            i0VarK = i0VarK.k();
            v4.d.j(i0VarK);
        }
        i0 i0VarK2 = i0Var;
        while (i0VarK2.A > i0VarK.A) {
            i0VarK2 = i0VarK2.k();
            v4.d.j(i0VarK2);
        }
        while (i0VarK != i0VarK2) {
            i0VarK = i0VarK.k();
            i0VarK2 = i0VarK2.k();
            if (i0VarK == null || i0VarK2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (i0VarK2 == i0Var) {
            return this;
        }
        return i0VarK == i0Var2 ? c1Var : i0VarK.P.f4608b;
    }

    public final long i0(long j5) {
        long j9 = this.K;
        float fC = r0.c.c(j5);
        int i9 = w1.g.f9610c;
        long jF = s7.z.f(fC - ((int) (j9 >> 32)), r0.c.d(j5) - ((int) (j9 & 4294967295L)));
        g1 g1Var = this.Q;
        return g1Var != null ? g1Var.i(true, jF) : jF;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        boolean z;
        s0.p pVar = (s0.p) obj;
        v4.d.m(pVar, "canvas");
        i0 i0Var = this.f4491y;
        if (i0Var.K) {
            h.s(i0Var).getSnapshotObserver().a(this, g.E, new r.x(this, 8, pVar));
            z = false;
        } else {
            z = true;
        }
        this.P = z;
        return y6.l.f10897a;
    }

    public final long j0() {
        return this.E.p(this.f4491y.J.e());
    }

    @Override // w1.b
    public final float k() {
        return this.f4491y.G.k();
    }

    public final c1 k0() {
        if (m()) {
            return this.f4491y.P.f4609c.A;
        }
        throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
    }

    public abstract n0.n l0();

    @Override // e1.l
    public final boolean m() {
        return !this.B && this.f4491y.u();
    }

    public final n0.n m0(boolean z) {
        n0.n nVarL0;
        x0 x0Var = this.f4491y.P;
        if (x0Var.f4609c == this) {
            return x0Var.f4611e;
        }
        if (z) {
            c1 c1Var = this.A;
            if (c1Var != null && (nVarL0 = c1Var.l0()) != null) {
                return nVarL0.f6643w;
            }
        } else {
            c1 c1Var2 = this.A;
            if (c1Var2 != null) {
                return c1Var2.l0();
            }
        }
        return null;
    }

    @Override // e1.u
    public final Object n() {
        n0.n nVarL0 = l0();
        i0 i0Var = this.f4491y;
        x0 x0Var = i0Var.P;
        if (!((x0Var.f4611e.f6641u & 64) != 0)) {
            return null;
        }
        w1.b bVar = i0Var.G;
        u.i0 i0Var2 = null;
        for (n0.n nVar = x0Var.f4610d; nVar != null; nVar = nVar.f6642v) {
            if (nVar != nVarL0 && (nVar.f6640t & 64) != 0 && (nVar instanceof m1)) {
                v4.d.m(bVar, "<this>");
                n0.m mVar = ((e) ((m1) nVar)).C;
                v4.d.k(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
                u.b0 b0Var = (u.b0) ((e1.e0) mVar);
                if (!(i0Var2 instanceof u.i0)) {
                    i0Var2 = null;
                }
                if (i0Var2 == null) {
                    i0Var2 = new u.i0();
                    i0Var2.f8878a = 0.0f;
                    i0Var2.f8879b = true;
                    i0Var2.f8880c = null;
                }
                i0Var2.f8878a = b0Var.f8842t;
                i0Var2.f8879b = b0Var.f8843u;
            }
        }
        return i0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0076  */
    /* JADX WARN: Code duplicated, block: B:72:0x0141  */
    public final void n0(z0 z0Var, long j5, s sVar, boolean z, boolean z8) {
        int i9;
        n0.n nVar;
        boolean z9;
        boolean z10;
        v4.d.m(z0Var, "hitTestSource");
        v4.d.m(sVar, "hitTestResult");
        switch (((androidx.fragment.app.n0) z0Var).f1419s) {
            case 0:
                i9 = 16;
                break;
            default:
                i9 = 8;
                break;
        }
        boolean zK = h.k(i9);
        n0.n nVarL0 = l0();
        if (!zK && (nVarL0 = nVarL0.f6642v) == null) {
            nVar = null;
        } else {
            n0.n nVarM0 = m0(zK);
            while (true) {
                if (nVarM0 != null && (nVarM0.f6641u & i9) != 0) {
                    if ((nVarM0.f6640t & i9) != 0) {
                        nVar = nVarM0;
                    } else if (nVarM0 != nVarL0) {
                        nVarM0 = nVarM0.f6643w;
                    }
                }
                nVar = null;
            }
        }
        if (!D0(j5)) {
            if (z) {
                float fD0 = d0(j5, j0());
                if (Float.isInfinite(fD0) || Float.isNaN(fD0)) {
                    return;
                }
                if (sVar.f4587u == v4.d.K(sVar)) {
                    z10 = true;
                } else {
                    long jA = h.a(fD0, false);
                    long jB = sVar.b();
                    boolean z11 = ((int) (jB & 4294967295L)) != 0;
                    if (z11 == (((int) (4294967295L & jA)) != 0) ? ((int) Math.signum(Float.intBitsToFloat((int) (jB >> 32)) - Float.intBitsToFloat((int) (jA >> 32)))) <= 0 : z11) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
                if (z10) {
                    boolean z12 = false;
                    if (nVar == null) {
                        o0(z0Var, j5, sVar, z, false);
                        return;
                    } else {
                        sVar.d(nVar, fD0, false, new b1(this, nVar, z0Var, j5, sVar, z, z12, fD0));
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (nVar == null) {
            o0(z0Var, j5, sVar, z, z8);
            return;
        }
        float fC = r0.c.c(j5);
        float fD = r0.c.d(j5);
        if (fC >= 0.0f && fD >= 0.0f && fC < J() && fD < I()) {
            sVar.d(nVar, -1.0f, z8, new a1(this, nVar, z0Var, j5, sVar, z, z8));
            return;
        }
        float fD1 = !z ? Float.POSITIVE_INFINITY : d0(j5, j0());
        if (!Float.isInfinite(fD1) && !Float.isNaN(fD1)) {
            if (sVar.f4587u == v4.d.K(sVar)) {
                z9 = true;
            } else {
                long jA2 = h.a(fD1, z8);
                long jB2 = sVar.b();
                boolean z13 = ((int) (jB2 & 4294967295L)) != 0;
                if (z13 == (((int) (4294967295L & jA2)) != 0) ? ((int) Math.signum(Float.intBitsToFloat((int) (jB2 >> 32)) - Float.intBitsToFloat((int) (jA2 >> 32)))) <= 0 : z13) {
                    z9 = false;
                } else {
                    z9 = true;
                }
            }
            if (z9) {
                sVar.d(nVar, fD1, z8, new b1(this, nVar, z0Var, j5, sVar, z, z8, fD1));
                return;
            }
        }
        A0(nVar, z0Var, j5, sVar, z, z8, fD1);
    }

    public void o0(z0 z0Var, long j5, s sVar, boolean z, boolean z8) {
        v4.d.m(z0Var, "hitTestSource");
        v4.d.m(sVar, "hitTestResult");
        c1 c1Var = this.z;
        if (c1Var != null) {
            c1Var.n0(z0Var, c1Var.i0(j5), sVar, z, z8);
        }
    }

    public final void p0() {
        g1 g1Var = this.Q;
        if (g1Var != null) {
            g1Var.invalidate();
            return;
        }
        c1 c1Var = this.A;
        if (c1Var != null) {
            c1Var.p0();
        }
    }

    @Override // g1.k1
    public final boolean q() {
        return this.Q != null && m();
    }

    public final boolean q0() {
        if (this.Q != null && this.G <= 0.0f) {
            return true;
        }
        c1 c1Var = this.A;
        if (c1Var != null) {
            return c1Var.q0();
        }
        return false;
    }

    public final long r0(e1.l lVar, long j5) {
        c1 c1Var;
        v4.d.m(lVar, "sourceCoordinates");
        e1.t tVar = lVar instanceof e1.t ? (e1.t) lVar : null;
        if (tVar == null || (c1Var = tVar.f4158s.f4584y) == null) {
            c1Var = (c1) lVar;
        }
        c1 c1VarH0 = h0(c1Var);
        while (c1Var != c1VarH0) {
            j5 = c1Var.B0(j5);
            c1Var = c1Var.A;
            v4.d.j(c1Var);
        }
        return a0(c1VarH0, j5);
    }

    public final long s0(long j5) {
        long jX = x(j5);
        AndroidComposeView androidComposeView = (AndroidComposeView) h.s(this.f4491y);
        androidComposeView.z();
        return s0.z.d(androidComposeView.f860b0, jX);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
    public final void t0(i7.c cVar, boolean z) {
        j1 j1Var;
        androidx.compose.ui.platform.k1 l2Var;
        i7.c cVar2 = this.D;
        i0 i0Var = this.f4491y;
        boolean z8 = (cVar2 == cVar && v4.d.c(this.E, i0Var.G) && this.F == i0Var.I && !z) ? false : true;
        this.D = cVar;
        this.E = i0Var.G;
        this.F = i0Var.I;
        boolean zM = m();
        Object obj = null;
        r.j0 j0Var = this.O;
        if (!zM || cVar == null) {
            g1 g1Var = this.Q;
            if (g1Var != null) {
                g1Var.c();
                i0Var.U = true;
                j0Var.invoke();
                if (m() && (j1Var = i0Var.z) != null) {
                    ((AndroidComposeView) j1Var).v(i0Var);
                }
            }
            this.Q = null;
            this.P = false;
            return;
        }
        if (this.Q != null) {
            if (z8) {
                C0();
                return;
            }
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) h.s(i0Var);
        v4.d.m(j0Var, "invalidateParentLayer");
        r4 r4Var = androidComposeView.f890y0;
        r4Var.d();
        while (((d0.h) r4Var.f3123t).k()) {
            d0.h hVar = (d0.h) r4Var.f3123t;
            Object obj2 = ((Reference) hVar.m(hVar.f3809u - 1)).get();
            if (obj2 != null) {
                obj = obj2;
                break;
            }
        }
        g1 k2Var = (g1) obj;
        if (k2Var != null) {
            k2Var.b(j0Var, this);
        } else if (androidComposeView.isHardwareAccelerated() && Build.VERSION.SDK_INT >= 23 && androidComposeView.f865g0) {
            try {
                k2Var = new y1(androidComposeView, this, j0Var);
            } catch (Throwable unused) {
                androidComposeView.f865g0 = false;
                if (androidComposeView.R == null) {
                    if (!k2.J) {
                        androidx.compose.ui.platform.n1.b(new View(androidComposeView.getContext()));
                    }
                    if (k2.K) {
                        Context context = androidComposeView.getContext();
                        v4.d.l(context, "context");
                        l2Var = new androidx.compose.ui.platform.k1(context);
                    } else {
                        Context context2 = androidComposeView.getContext();
                        v4.d.l(context2, "context");
                        l2Var = new l2(context2);
                    }
                    androidComposeView.R = l2Var;
                    androidComposeView.addView(l2Var);
                }
                androidx.compose.ui.platform.k1 k1Var = androidComposeView.R;
                v4.d.j(k1Var);
                k2Var = new k2(androidComposeView, k1Var, this, j0Var);
            }
        } else {
            if (androidComposeView.R == null) {
                if (!k2.J) {
                    androidx.compose.ui.platform.n1.b(new View(androidComposeView.getContext()));
                }
                if (k2.K) {
                    Context context3 = androidComposeView.getContext();
                    v4.d.l(context3, "context");
                    l2Var = new androidx.compose.ui.platform.k1(context3);
                } else {
                    Context context4 = androidComposeView.getContext();
                    v4.d.l(context4, "context");
                    l2Var = new l2(context4);
                }
                androidComposeView.R = l2Var;
                androidComposeView.addView(l2Var);
            }
            androidx.compose.ui.platform.k1 k1Var2 = androidComposeView.R;
            v4.d.j(k1Var2);
            k2Var = new k2(androidComposeView, k1Var2, this, j0Var);
        }
        k2Var.h(this.f4110u);
        k2Var.e(this.K);
        this.Q = k2Var;
        C0();
        i0Var.U = true;
        j0Var.invoke();
    }

    public void u0() {
        g1 g1Var = this.Q;
        if (g1Var != null) {
            g1Var.invalidate();
        }
    }

    @Override // e1.l
    public final long v() {
        return this.f4110u;
    }

    public final void v0() {
        n0.n nVarL0;
        n0.n nVarM0 = m0(h.k(128));
        if (nVarM0 == null || (nVarM0.f6639s.f6641u & 128) == 0) {
            return;
        }
        l0.i iVarG = l0.o.g((l0.i) l0.o.f6210a.s(), null, false);
        try {
            l0.i iVarI = iVarG.i();
            try {
                boolean zK = h.k(128);
                if (!zK) {
                    nVarL0 = l0().f6642v;
                    if (nVarL0 == null) {
                    }
                    iVarG.c();
                }
                nVarL0 = l0();
                for (n0.n nVarM1 = m0(zK); nVarM1 != null && (nVarM1.f6641u & 128) != 0; nVarM1 = nVarM1.f6643w) {
                    if ((nVarM1.f6640t & 128) != 0 && (nVarM1 instanceof z)) {
                        long j5 = this.f4110u;
                        n0.m mVar = ((e) ((z) nVarM1)).C;
                        if (mVar instanceof e1.c0) {
                            ((e1.c0) mVar).m(j5);
                        }
                    }
                    if (nVarM1 != nVarL0) {
                    }
                }
                iVarG.c();
            } finally {
                l0.i.o(iVarI);
            }
        } catch (Throwable th) {
            iVarG.c();
            throw th;
        }
    }

    @Override // e1.l
    public final r0.d w(e1.l lVar, boolean z) {
        c1 c1Var;
        v4.d.m(lVar, "sourceCoordinates");
        if (!m()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        if (!lVar.m()) {
            throw new IllegalStateException(("LayoutCoordinates " + lVar + " is not attached!").toString());
        }
        e1.t tVar = lVar instanceof e1.t ? (e1.t) lVar : null;
        if (tVar == null || (c1Var = tVar.f4158s.f4584y) == null) {
            c1Var = (c1) lVar;
        }
        c1 c1VarH0 = h0(c1Var);
        r0.b bVar = this.M;
        if (bVar == null) {
            bVar = new r0.b();
            bVar.f7779a = 0.0f;
            bVar.f7780b = 0.0f;
            bVar.f7781c = 0.0f;
            bVar.f7782d = 0.0f;
            this.M = bVar;
        }
        bVar.f7779a = 0.0f;
        bVar.f7780b = 0.0f;
        bVar.f7781c = (int) (lVar.v() >> 32);
        bVar.f7782d = (int) (lVar.v() & 4294967295L);
        while (c1Var != c1VarH0) {
            c1Var.y0(bVar, z, false);
            if (bVar.b()) {
                return r0.d.f7788e;
            }
            c1Var = c1Var.A;
            v4.d.j(c1Var);
        }
        Z(c1VarH0, bVar, z);
        return new r0.d(bVar.f7779a, bVar.f7780b, bVar.f7781c, bVar.f7782d);
    }

    public final void w0() {
        r0 r0Var = this.I;
        boolean zK = h.k(128);
        if (r0Var != null) {
            n0.n nVarL0 = l0();
            if (zK || (nVarL0 = nVarL0.f6642v) != null) {
                for (n0.n nVarM0 = m0(zK); nVarM0 != null && (nVarM0.f6641u & 128) != 0; nVarM0 = nVarM0.f6643w) {
                    if ((nVarM0.f6640t & 128) != 0 && (nVarM0 instanceof z)) {
                        v4.d.m(r0Var.C, "coordinates");
                    }
                    if (nVarM0 == nVarL0) {
                        break;
                    }
                }
            }
        }
        n0.n nVarL1 = l0();
        if (!zK && (nVarL1 = nVarL1.f6642v) == null) {
            return;
        }
        for (n0.n nVarM1 = m0(zK); nVarM1 != null && (nVarM1.f6641u & 128) != 0; nVarM1 = nVarM1.f6643w) {
            if ((nVarM1.f6640t & 128) != 0 && (nVarM1 instanceof z)) {
                ((e) ((z) nVarM1)).o(this);
            }
            if (nVarM1 == nVarL1) {
                return;
            }
        }
    }

    @Override // e1.l
    public final long x(long j5) {
        if (!m()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        for (c1 c1Var = this; c1Var != null; c1Var = c1Var.A) {
            j5 = c1Var.B0(j5);
        }
        return j5;
    }

    public abstract void x0(s0.p pVar);

    public final void y0(r0.b bVar, boolean z, boolean z8) {
        g1 g1Var = this.Q;
        if (g1Var != null) {
            if (this.C) {
                if (z8) {
                    long jJ0 = j0();
                    float fD = r0.f.d(jJ0) / 2.0f;
                    float fB = r0.f.b(jJ0) / 2.0f;
                    long j5 = this.f4110u;
                    bVar.a(-fD, -fB, ((int) (j5 >> 32)) + fD, ((int) (j5 & 4294967295L)) + fB);
                } else if (z) {
                    long j9 = this.f4110u;
                    bVar.a(0.0f, 0.0f, (int) (j9 >> 32), (int) (j9 & 4294967295L));
                }
                if (bVar.b()) {
                    return;
                }
            }
            g1Var.g(bVar, false);
        }
        long j10 = this.K;
        int i9 = w1.g.f9610c;
        float f9 = (int) (j10 >> 32);
        bVar.f7779a += f9;
        bVar.f7781c += f9;
        float f10 = (int) (j10 & 4294967295L);
        bVar.f7780b += f10;
        bVar.f7782d += f10;
    }

    public final void z0(e1.w wVar) {
        v4.d.m(wVar, "value");
        e1.w wVar2 = this.H;
        if (wVar != wVar2) {
            this.H = wVar;
            i0 i0Var = this.f4491y;
            if (wVar2 == null || wVar.a() != wVar2.a() || wVar.b() != wVar2.b()) {
                int iA = wVar.a();
                int iB = wVar.b();
                g1 g1Var = this.Q;
                if (g1Var != null) {
                    g1Var.h(q4.a.e(iA, iB));
                } else {
                    c1 c1Var = this.A;
                    if (c1Var != null) {
                        c1Var.p0();
                    }
                }
                j1 j1Var = i0Var.z;
                if (j1Var != null) {
                    ((AndroidComposeView) j1Var).v(i0Var);
                }
                M(q4.a.e(iA, iB));
                q4.a.G0(this.f4110u);
                R.getClass();
                boolean zK = h.k(4);
                n0.n nVarL0 = l0();
                if (zK || (nVarL0 = nVarL0.f6642v) != null) {
                    for (n0.n nVarM0 = m0(zK); nVarM0 != null && (nVarM0.f6641u & 4) != 0; nVarM0 = nVarM0.f6643w) {
                        if ((nVarM0.f6640t & 4) != 0 && (nVarM0 instanceof o)) {
                            ((o) nVarM0).i();
                        }
                        if (nVarM0 == nVarL0) {
                            break;
                        }
                    }
                }
            }
            LinkedHashMap linkedHashMap = this.J;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && !(!wVar.c().isEmpty())) || v4.d.c(wVar.c(), this.J)) {
                return;
            }
            i0Var.Q.f4573k.D.f();
            LinkedHashMap linkedHashMap2 = this.J;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.J = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(wVar.c());
        }
    }
}
