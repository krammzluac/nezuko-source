package g1;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends c1 {
    public static final s0.e X;
    public a0 V;
    public w W;

    static {
        s0.e eVarD = androidx.compose.ui.graphics.a.d();
        eVarD.c(s0.r.f8400e);
        Paint paint = eVarD.f8372a;
        v4.d.m(paint, "<this>");
        paint.setStrokeWidth(1.0f);
        eVarD.g(1);
        X = eVarD;
    }

    @Override // g1.c1, e1.i0
    public final void K(long j5, float f9, i7.c cVar) {
        super.K(j5, f9, cVar);
        if (this.f4579w) {
            return;
        }
        w0();
        int i9 = (int) (this.f4110u >> 32);
        w1.i iVar = this.f4491y.I;
        int i10 = e1.h0.f4105c;
        w1.i iVar2 = e1.h0.f4104b;
        e1.h0.f4105c = i9;
        e1.h0.f4104b = iVar;
        boolean zG = e1.g0.g(this);
        U().d();
        this.f4580x = zG;
        e1.h0.f4105c = i10;
        e1.h0.f4104b = iVar2;
    }

    @Override // g1.q0
    public final int O(e1.a aVar) {
        v4.d.m(aVar, "alignmentLine");
        r0 r0Var = this.I;
        if (r0Var == null) {
            return h.c(this, aVar);
        }
        Integer num = (Integer) r0Var.E.get(aVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // e1.u
    public final e1.i0 a(long j5) {
        N(j5);
        a0 a0Var = this.V;
        c1 c1Var = this.z;
        v4.d.j(c1Var);
        z0(a0Var.b(this, c1Var, j5));
        g1 g1Var = this.Q;
        if (g1Var != null) {
            g1Var.h(this.f4110u);
        }
        v0();
        return this;
    }

    @Override // g1.c1
    public final r0 c0(d.g0 g0Var) {
        v4.d.m(g0Var, "scope");
        w wVar = this.W;
        return wVar != null ? new b0(this, g0Var, wVar) : new t(this, g0Var);
    }

    @Override // g1.c1
    public final n0.n l0() {
        return ((n0.n) this.V).f6639s;
    }

    @Override // g1.c1
    public final void u0() {
        super.u0();
        n nVar = this.V;
        if ((((n0.n) nVar).f6639s.f6640t & 512) == 0 || !(nVar instanceof w)) {
            this.W = null;
            r0 r0Var = this.I;
            if (r0Var != null) {
                this.I = new t(this, r0Var.z);
                return;
            }
            return;
        }
        w wVar = (w) nVar;
        this.W = wVar;
        r0 r0Var2 = this.I;
        if (r0Var2 != null) {
            this.I = new b0(this, r0Var2.z, wVar);
        }
    }

    @Override // g1.c1
    public final void x0(s0.p pVar) {
        v4.d.m(pVar, "canvas");
        c1 c1Var = this.z;
        v4.d.j(c1Var);
        c1Var.e0(pVar);
        if (h.s(this.f4491y).getShowLayoutBounds()) {
            f0(pVar, X);
        }
    }
}
