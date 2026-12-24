package s;

import androidx.compose.ui.focus.FocusTargetModifierNode$FocusTargetModifierElement;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ r0 f8180s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ r1 f8181t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f8182u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ t.m f8183v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ h f8184w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ r.b2 f8185x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ boolean f8186y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(r.b2 b2Var, h hVar, r0 r0Var, r.j2 j2Var, t.m mVar, boolean z, boolean z8) {
        super(3);
        this.f8180s = r0Var;
        this.f8181t = j2Var;
        this.f8182u = z;
        this.f8183v = mVar;
        this.f8184w = hVar;
        this.f8185x = b2Var;
        this.f8186y = z8;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        ((Number) obj3).intValue();
        v4.d.m((n0.o) obj, "$this$composed");
        c0.d0 d0Var = (c0.d0) ((c0.m) obj2);
        d0Var.U(-629830927);
        d0Var.U(773894976);
        d0Var.U(-492369756);
        Object objA = d0Var.A();
        s5.e eVar = c0.l.f2533s;
        if (objA == eVar) {
            c0.m0 m0Var = new c0.m0(c0.e0.t(d0Var));
            d0Var.e0(m0Var);
            objA = m0Var;
        }
        d0Var.q(false);
        s7.y yVar = ((c0.m0) objA).f2558a;
        d0Var.q(false);
        r0 r0Var = this.f8180s;
        r1 r1Var = this.f8181t;
        boolean z8 = this.f8182u;
        Object[] objArr = {yVar, r0Var, r1Var, Boolean.valueOf(z8)};
        d0Var.U(-568225417);
        boolean zE = false;
        for (int i9 = 0; i9 < 4; i9++) {
            zE |= d0Var.e(objArr[i9]);
        }
        Object objA2 = d0Var.A();
        if (zE || objA2 == eVar) {
            objA2 = new f(yVar, r0Var, r1Var, z8);
            d0Var.e0(objA2);
        }
        d0Var.q(false);
        n0.l lVar = n0.l.f6638s;
        androidx.compose.ui.platform.p1 p1Var = r.z0.f7774a;
        lVar.c(p1Var);
        n0.o oVarI = androidx.compose.ui.focus.a.i(p1Var, r.o.f7678u);
        v4.d.m(oVarI, "<this>");
        n0.o oVarC = oVarI.c(FocusTargetModifierNode$FocusTargetModifierElement.f847s).c(((f) objA2).E);
        t.m mVar = this.f8183v;
        r0 r0Var2 = this.f8180s;
        boolean z9 = this.f8182u;
        r1 r1Var2 = this.f8181t;
        r.b2 b2Var = this.f8185x;
        boolean z10 = this.f8186y;
        d0Var.U(-2012025036);
        d0Var.U(-1730186281);
        h hVar = this.f8184w;
        if (hVar == null) {
            d0Var.U(1107739818);
            float f9 = p.n0.f6957a;
            d0Var.U(904445851);
            w1.b bVar = (w1.b) d0Var.k(androidx.compose.ui.platform.f1.f973e);
            Float fValueOf = Float.valueOf(bVar.getDensity());
            d0Var.U(1157296644);
            boolean zE2 = d0Var.e(fValueOf);
            Object objA3 = d0Var.A();
            if (zE2 || objA3 == eVar) {
                objA3 = new q.v(new p.m0(bVar));
                d0Var.e0(objA3);
            }
            d0Var.q(false);
            q.v vVar = (q.v) objA3;
            d0Var.q(false);
            d0Var.U(1157296644);
            boolean zE3 = d0Var.e(vVar);
            Object objA4 = d0Var.A();
            if (zE3 || objA4 == eVar) {
                objA4 = new h(vVar);
                d0Var.e0(objA4);
            }
            d0Var.q(false);
            hVar = (h) objA4;
            d0Var.q(false);
        }
        h hVar2 = hVar;
        d0Var.q(false);
        d0Var.U(-492369756);
        Object objA5 = d0Var.A();
        if (objA5 == eVar) {
            objA5 = c0.e0.z(new a1.d(), c0.v2.f2645a);
            d0Var.e0(objA5);
        }
        d0Var.q(false);
        c0.j1 j1Var = (c0.j1) objA5;
        c0.j1 j1VarC = c0.e0.C(new x1(r0Var2, z9, j1Var, r1Var2, hVar2, b2Var), d0Var);
        Boolean boolValueOf = Boolean.valueOf(z10);
        d0Var.U(1157296644);
        boolean zE4 = d0Var.e(boolValueOf);
        Object objA6 = d0Var.A();
        if (zE4 || objA6 == eVar) {
            z = z10;
            objA6 = new p1(j1VarC, z);
            d0Var.e0(objA6);
        } else {
            z = z10;
        }
        d0Var.q(false);
        a1.a aVar = (a1.a) objA6;
        d0Var.U(-492369756);
        Object objA7 = d0Var.A();
        if (objA7 == eVar) {
            objA7 = new a1(j1VarC);
            d0Var.e0(objA7);
        }
        d0Var.q(false);
        a1 a1Var = (a1) objA7;
        d0Var.U(-1485272842);
        d0Var.q(false);
        a aVar2 = a.f8006a;
        d0Var.U(1157296644);
        boolean zE5 = d0Var.e(j1VarC);
        Object objA8 = d0Var.A();
        if (zE5 || objA8 == eVar) {
            objA8 = new r.j0(2, j1VarC);
            d0Var.e0(objA8);
        }
        d0Var.q(false);
        i7.a aVar3 = (i7.a) objA8;
        d0Var.U(511388516);
        boolean zE6 = d0Var.e(j1Var) | d0Var.e(j1VarC);
        Object objA9 = d0Var.A();
        if (zE6 || objA9 == eVar) {
            objA9 = new m1(j1Var, j1VarC, null);
            d0Var.e0(objA9);
        }
        d0Var.q(false);
        i7.f fVar = (i7.f) objA9;
        e0 e0Var = new e0(0, null);
        v4.d.m(oVarC, "<this>");
        v4.d.m(a1Var, "state");
        v4.d.m(aVar3, "startDragImmediately");
        v4.d.m(fVar, "onDragStopped");
        androidx.compose.ui.platform.t tVar = androidx.compose.ui.platform.t.M;
        n0.o oVarB = b1.h0.b(j7.h.m(oVarC, tVar, new k0(r0Var2, a1Var, mVar, aVar3, e0Var, fVar, z, false)), j1VarC, aVar2, new j1(aVar2, j1VarC, null));
        a1.d dVar = (a1.d) ((c0.n2) j1Var).getValue();
        v4.d.m(oVarB, "<this>");
        v4.d.m(aVar, "connection");
        n0.o oVarM = j7.h.m(oVarB, tVar, new r.p1(dVar, 5, aVar));
        d0Var.q(false);
        n0.o oVarC2 = oVarM.c(this.f8186y ? q0.f8208s : lVar);
        d0Var.q(false);
        return oVarC2;
    }
}
