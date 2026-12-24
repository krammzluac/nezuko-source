package r;

import androidx.compose.ui.focus.FocusTargetModifierNode$FocusTargetModifierElement;
import c0.n2;
import c0.v2;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7768s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f7769t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7770u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(t.m mVar, boolean z) {
        super(3);
        this.f7768s = 1;
        this.f7769t = z;
        this.f7770u = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(t.m mVar, c0.j1 j1Var, c7.e eVar) {
        l1 l1Var;
        n2 n2Var;
        t.h hVar;
        if (eVar instanceof l1) {
            l1Var = (l1) eVar;
            int i9 = l1Var.f7658v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                l1Var.f7658v = i9 - Integer.MIN_VALUE;
            } else {
                l1Var = new l1(eVar);
            }
        } else {
            l1Var = new l1(eVar);
        }
        Object obj = l1Var.f7657u;
        Object obj2 = d7.a.f4017s;
        int i10 = l1Var.f7658v;
        if (i10 == 0) {
            c6.w(obj);
            n2Var = (n2) j1Var;
            if (((t.h) n2Var.getValue()) == null) {
                t.h hVar2 = new t.h();
                l1Var.f7655s = n2Var;
                l1Var.f7656t = hVar2;
                l1Var.f7658v = 1;
                if (mVar.a(hVar2, l1Var) == obj2) {
                    return obj2;
                }
                hVar = hVar2;
            }
            return y6.l.f10897a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        hVar = l1Var.f7656t;
        n2Var = l1Var.f7655s;
        c6.w(obj);
        n2Var.a(hVar);
        return y6.l.f10897a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(t.m mVar, c0.j1 j1Var, c7.e eVar) {
        m1 m1Var;
        n2 n2Var;
        if (eVar instanceof m1) {
            m1Var = (m1) eVar;
            int i9 = m1Var.f7670u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                m1Var.f7670u = i9 - Integer.MIN_VALUE;
            } else {
                m1Var = new m1(eVar);
            }
        } else {
            m1Var = new m1(eVar);
        }
        Object obj = m1Var.f7669t;
        Object obj2 = d7.a.f4017s;
        int i10 = m1Var.f7670u;
        if (i10 == 0) {
            c6.w(obj);
            n2 n2Var2 = (n2) j1Var;
            t.h hVar = (t.h) n2Var2.getValue();
            if (hVar != null) {
                t.k iVar = new t.i(hVar);
                m1Var.f7668s = n2Var2;
                m1Var.f7670u = 1;
                if (mVar.a(iVar, m1Var) == obj2) {
                    return obj2;
                }
                n2Var = n2Var2;
            }
            return y6.l.f10897a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n2Var = m1Var.f7668s;
        c6.w(obj);
        n2Var.a(null);
        return y6.l.f10897a;
    }

    public final n0.o c(n0.o oVar, c0.m mVar) {
        boolean z;
        n0.o oVar2;
        Object obj;
        androidx.compose.ui.platform.t tVar = androidx.compose.ui.platform.t.M;
        s5.e eVar = c0.l.f2533s;
        n0.o oVarC = n0.l.f6638s;
        v2 v2Var = v2.f2645a;
        int i9 = this.f7768s;
        int i10 = 0;
        boolean z8 = this.f7769t;
        Object obj2 = this.f7770u;
        switch (i9) {
            case 0:
                v4.d.m(oVar, "$this$composed");
                c0.d0 d0Var = (c0.d0) mVar;
                d0Var.U(1871352361);
                d0Var.U(773894976);
                d0Var.U(-492369756);
                Object objA = d0Var.A();
                if (objA == eVar) {
                    c0.m0 m0Var = new c0.m0(c0.e0.t(d0Var));
                    d0Var.e0(m0Var);
                    objA = m0Var;
                }
                d0Var.q(false);
                s7.y yVar = ((c0.m0) objA).f2558a;
                d0Var.q(false);
                d0Var.U(-492369756);
                Object objA2 = d0Var.A();
                if (objA2 == eVar) {
                    objA2 = c0.e0.z(null, v2Var);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                c0.j1 j1Var = (c0.j1) objA2;
                d0Var.U(-492369756);
                Object objA3 = d0Var.A();
                if (objA3 == eVar) {
                    objA3 = c0.e0.z(Boolean.FALSE, v2Var);
                    d0Var.e0(objA3);
                }
                d0Var.q(false);
                c0.j1 j1Var2 = (c0.j1) objA3;
                d0Var.U(-492369756);
                Object objA4 = d0Var.A();
                if (objA4 == eVar) {
                    objA4 = new q0.l();
                    d0Var.e0(objA4);
                }
                d0Var.q(false);
                q0.l lVar = (q0.l) objA4;
                d0Var.U(-492369756);
                Object objA5 = d0Var.A();
                if (objA5 == eVar) {
                    objA5 = new v.h();
                    d0Var.e0(objA5);
                }
                d0Var.q(false);
                v.f fVar = (v.f) objA5;
                t.m mVar2 = (t.m) obj2;
                d0Var.U(511388516);
                boolean zE = d0Var.e(j1Var) | d0Var.e(mVar2);
                Object objA6 = d0Var.A();
                if (zE || objA6 == eVar) {
                    objA6 = new r0(j1Var, mVar2, i10);
                    d0Var.e0(objA6);
                }
                d0Var.q(false);
                c0.e0.b(mVar2, (i7.c) objA6, d0Var);
                c0.e0.b(Boolean.valueOf(z8), new d0(z8, yVar, j1Var, mVar2), d0Var);
                if (z8) {
                    d0Var.U(1407540673);
                    n2 n2Var = (n2) j1Var2;
                    if (((Boolean) n2Var.getValue()).booleanValue()) {
                        d0Var.U(-492369756);
                        Object objA7 = d0Var.A();
                        if (objA7 == eVar) {
                            objA7 = new d1();
                            d0Var.e0(objA7);
                        }
                        z = false;
                        d0Var.q(false);
                        oVar2 = (n0.o) objA7;
                    } else {
                        z = false;
                        oVar2 = oVarC;
                    }
                    d0Var.q(z);
                    a2.a.v(d0Var.k(e1.f0.f4100a));
                    d0Var.U(-492369756);
                    Object objA8 = d0Var.A();
                    if (objA8 == eVar) {
                        objA8 = c0.e0.z(null, v2Var);
                        d0Var.e0(objA8);
                    }
                    d0Var.q(false);
                    c0.j1 j1Var3 = (c0.j1) objA8;
                    d0Var.U(1618982084);
                    boolean zE2 = d0Var.e(n2Var) | d0Var.e(j1Var3) | d0Var.e(null);
                    Object objA9 = d0Var.A();
                    if (zE2 || objA9 == eVar) {
                        obj = null;
                        objA9 = new p.v(obj, n2Var, j1Var3, 2);
                        d0Var.e0(objA9);
                    } else {
                        obj = null;
                    }
                    d0Var.q(false);
                    c0.e0.b(obj, (i7.c) objA9, d0Var);
                    d0Var.U(511388516);
                    boolean zE3 = d0Var.e(n2Var) | d0Var.e(lVar);
                    Object objA10 = d0Var.A();
                    if (zE3 || objA10 == eVar) {
                        objA10 = new p(n2Var, 2, lVar);
                        d0Var.e0(objA10);
                    }
                    d0Var.q(false);
                    n0.o oVarV0 = q4.a.v0(oVarC, false, (i7.c) objA10);
                    v4.d.m(oVarV0, "<this>");
                    v4.d.m(fVar, "bringIntoViewRequester");
                    n0.o oVarU = androidx.compose.ui.focus.a.u(androidx.compose.ui.focus.a.k(j7.h.m(oVarV0, tVar, new p.r(1, fVar)), lVar).c(oVar2), new x0(yVar, n2Var, j1Var3, j1Var, mVar2, fVar));
                    v4.d.m(oVarU, "<this>");
                    oVarC = oVarU.c(FocusTargetModifierNode$FocusTargetModifierElement.f847s);
                }
                d0Var.q(false);
                return oVarC;
            case 1:
                v4.d.m(oVar, "$this$composed");
                c0.d0 d0Var2 = (c0.d0) mVar;
                d0Var2.U(-618949501);
                n0.o oVarI = androidx.compose.ui.focus.a.i(oVarC, new p.d0(2, (y0.b) d0Var2.k(androidx.compose.ui.platform.f1.f978j)));
                v4.d.m(oVarI, "<this>");
                n0.o oVarM = j7.h.m(oVarI, tVar, new y0((t.m) obj2, z8, i10));
                d0Var2.q(false);
                return oVarM;
            case 2:
                v4.d.m(oVar, "$this$composed");
                c0.d0 d0Var3 = (c0.d0) mVar;
                d0Var3.U(1294013553);
                d0Var3.U(773894976);
                d0Var3.U(-492369756);
                Object objA11 = d0Var3.A();
                if (objA11 == eVar) {
                    c0.m0 m0Var2 = new c0.m0(c0.e0.t(d0Var3));
                    d0Var3.e0(m0Var2);
                    objA11 = m0Var2;
                }
                d0Var3.q(false);
                s7.y yVar2 = ((c0.m0) objA11).f2558a;
                d0Var3.q(false);
                d0Var3.U(-492369756);
                Object objA12 = d0Var3.A();
                if (objA12 == eVar) {
                    objA12 = c0.e0.z(null, v2Var);
                    d0Var3.e0(objA12);
                }
                d0Var3.q(false);
                c0.j1 j1Var4 = (c0.j1) objA12;
                t.m mVar3 = (t.m) obj2;
                d0Var3.U(511388516);
                boolean zE4 = d0Var3.e(j1Var4) | d0Var3.e(mVar3);
                Object objA13 = d0Var3.A();
                if (zE4 || objA13 == eVar) {
                    objA13 = new r0(j1Var4, mVar3, 1);
                    d0Var3.e0(objA13);
                }
                d0Var3.q(false);
                c0.e0.b(mVar3, (i7.c) objA13, d0Var3);
                Boolean boolValueOf = Boolean.valueOf(z8);
                Boolean boolValueOf2 = Boolean.valueOf(z8);
                d0Var3.U(1618982084);
                boolean zE5 = d0Var3.e(boolValueOf2) | d0Var3.e(j1Var4) | d0Var3.e(mVar3);
                Object objA14 = d0Var3.A();
                if (zE5 || objA14 == eVar) {
                    objA14 = new g1(z8, j1Var4, mVar3, null);
                    d0Var3.e0(objA14);
                }
                d0Var3.q(false);
                c0.e0.c(boolValueOf, (i7.e) objA14, d0Var3);
                if (z8) {
                    oVarC = b1.h0.a(oVarC, mVar3, new k1(yVar2, mVar3, j1Var4, null));
                }
                d0Var3.q(false);
                return oVarC;
            default:
                v4.d.m(oVar, "$this$composed");
                c0.d0 d0Var4 = (c0.d0) mVar;
                d0Var4.U(811087536);
                b1.o oVar3 = (b1.o) d0Var4.k(androidx.compose.ui.platform.f1.f986r);
                if (oVar3 != null) {
                    b1.l lVar2 = (b1.l) obj2;
                    oVarC = b1.h0.b(oVar, lVar2, Boolean.valueOf(z8), new b1.n(z8, oVar3, lVar2, null));
                }
                d0Var4.q(false);
                return oVarC;
        }
    }

    @Override // i7.f
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f7768s) {
            case 0:
                ((Number) obj3).intValue();
                break;
            case 1:
                ((Number) obj3).intValue();
                break;
            case 2:
                ((Number) obj3).intValue();
                break;
            default:
                ((Number) obj3).intValue();
                break;
        }
        return c((n0.o) obj, (c0.m) obj2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y0(t.m mVar, boolean z, int i9) {
        super(3);
        this.f7768s = i9;
        this.f7770u = mVar;
        this.f7769t = z;
    }
}
