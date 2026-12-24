package g1;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class r0 extends q0 implements e1.u {
    public long A;
    public LinkedHashMap B;
    public final e1.t C;
    public e1.w D;
    public final LinkedHashMap E;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final c1 f4584y;
    public final d.g0 z;

    public r0(c1 c1Var, d.g0 g0Var) {
        v4.d.m(c1Var, "coordinator");
        v4.d.m(g0Var, "lookaheadScope");
        this.f4584y = c1Var;
        this.z = g0Var;
        this.A = w1.g.f9609b;
        this.C = new e1.t(this);
        this.E = new LinkedHashMap();
    }

    public static final void Z(r0 r0Var, e1.w wVar) {
        y6.l lVar;
        LinkedHashMap linkedHashMap;
        if (wVar != null) {
            r0Var.getClass();
            r0Var.M(q4.a.e(wVar.a(), wVar.b()));
            lVar = y6.l.f10897a;
        } else {
            lVar = null;
        }
        if (lVar == null) {
            r0Var.M(0L);
        }
        if (!v4.d.c(r0Var.D, wVar) && wVar != null && ((((linkedHashMap = r0Var.B) != null && !linkedHashMap.isEmpty()) || (!wVar.c().isEmpty())) && !v4.d.c(wVar.c(), r0Var.B))) {
            m0 m0Var = r0Var.f4584y.f4491y.Q.f4574l;
            v4.d.j(m0Var);
            m0Var.B.f();
            LinkedHashMap linkedHashMap2 = r0Var.B;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                r0Var.B = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(wVar.c());
        }
        r0Var.D = wVar;
    }

    @Override // e1.i0
    public final void K(long j5, float f9, i7.c cVar) {
        long j9 = this.A;
        int i9 = w1.g.f9610c;
        if (j9 != j5) {
            this.A = j5;
            c1 c1Var = this.f4584y;
            m0 m0Var = c1Var.f4491y.Q.f4574l;
            if (m0Var != null) {
                m0Var.P();
            }
            q0.X(c1Var);
        }
        if (this.f4579w) {
            return;
        }
        a0();
    }

    @Override // g1.q0
    public final q0 Q() {
        c1 c1Var = this.f4584y.z;
        if (c1Var != null) {
            return c1Var.I;
        }
        return null;
    }

    @Override // g1.q0
    public final e1.l R() {
        return this.C;
    }

    @Override // g1.q0
    public final boolean S() {
        return this.D != null;
    }

    @Override // g1.q0
    public final i0 T() {
        return this.f4584y.f4491y;
    }

    @Override // g1.q0
    public final e1.w U() {
        e1.w wVar = this.D;
        if (wVar != null) {
            return wVar;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.".toString());
    }

    @Override // g1.q0
    public final q0 V() {
        c1 c1Var = this.f4584y.A;
        if (c1Var != null) {
            return c1Var.I;
        }
        return null;
    }

    @Override // g1.q0
    public final long W() {
        return this.A;
    }

    @Override // g1.q0
    public final void Y() {
        K(this.A, 0.0f, null);
    }

    public void a0() {
        int iA = U().a();
        w1.i iVar = this.f4584y.f4491y.I;
        int i9 = e1.h0.f4105c;
        w1.i iVar2 = e1.h0.f4104b;
        e1.h0.f4105c = iA;
        e1.h0.f4104b = iVar;
        boolean zG = e1.g0.g(this);
        U().d();
        this.f4580x = zG;
        e1.h0.f4105c = i9;
        e1.h0.f4104b = iVar2;
    }

    @Override // w1.b
    public final float getDensity() {
        return this.f4584y.getDensity();
    }

    @Override // e1.y
    public final w1.i getLayoutDirection() {
        return this.f4584y.f4491y.I;
    }

    @Override // w1.b
    public final float k() {
        return this.f4584y.k();
    }

    @Override // e1.u
    public final Object n() {
        return this.f4584y.n();
    }
}
