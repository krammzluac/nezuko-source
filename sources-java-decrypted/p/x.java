package p;

import c0.j1;
import c0.l2;
import c0.m1;
import c0.n2;
import c0.s2;
import c0.v2;
import q.c1;
import q.g1;
import q.h1;
import q.w0;

/* JADX INFO: loaded from: classes.dex */
public final class x extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6990s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f6991t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f6992u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f6993v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f6994w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(Object obj, Object obj2, Object obj3, Object obj4, int i9) {
        super(3);
        this.f6990s = i9;
        this.f6991t = obj;
        this.f6992u = obj2;
        this.f6993v = obj3;
        this.f6994w = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x0146  */
    /* JADX WARN: Code duplicated, block: B:50:0x0159  */
    /* JADX WARN: Code duplicated, block: B:56:0x016d A[PHI: r3
      0x016d: PHI (r3v20 p.m) = (r3v17 p.m), (r3v31 p.m) binds: [B:63:0x0184, B:55:0x016b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x0170  */
    /* JADX WARN: Code duplicated, block: B:58:0x0172  */
    /* JADX WARN: Code duplicated, block: B:67:0x0198  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x0212  */
    /* JADX WARN: Code duplicated, block: B:83:0x0233  */
    /* JADX WARN: Code duplicated, block: B:84:0x0236  */
    /* JADX WARN: Code duplicated, block: B:86:0x023a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0244  */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x0097, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x0198, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x01dd, please report this as an issue */
    public final n0.o a(n0.o oVar, c0.m mVar) {
        Boolean bool;
        s2 s2Var;
        s2 s2Var2;
        m mVar2;
        m mVar3;
        n0.d dVar;
        j1 j1VarC;
        String str;
        Object objA;
        w0 w0VarP;
        boolean z;
        Object objA2;
        w0 w0VarP2;
        boolean zE;
        Object objA3;
        e0 e0Var;
        n0.d dVar2;
        m mVar4;
        m mVar5;
        m mVar6;
        Boolean bool2;
        String str2;
        Object objA4;
        w0 w0VarP3;
        s2 s2Var3;
        s2 s2Var4;
        boolean zE2;
        Object objA5;
        n0.o oVarC = oVar;
        s5.e eVar = c0.l.f2533s;
        v2 v2Var = v2.f2645a;
        int i9 = this.f6990s;
        Object obj = this.f6994w;
        Object obj2 = this.f6992u;
        Object obj3 = this.f6993v;
        Object obj4 = this.f6991t;
        switch (i9) {
            case 0:
                v4.d.m(oVarC, "$this$composed");
                c0.d0 d0Var = (c0.d0) mVar;
                d0Var.U(-140634085);
                c1 c1Var = (c1) obj4;
                d0Var.U(1157296644);
                boolean zE3 = d0Var.e(c1Var);
                Object objA6 = d0Var.A();
                if (zE3 || objA6 == eVar) {
                    objA6 = c0.e0.z(Boolean.FALSE, v2Var);
                    d0Var.e0(objA6);
                }
                d0Var.q(false);
                j1 j1Var = (j1) objA6;
                Object objB = c1Var.b();
                m1 m1Var = c1Var.f7139c;
                if (objB != m1Var.getValue() || c1Var.d()) {
                    if (((s2) obj2).getValue() != null || ((s2) obj3).getValue() != null) {
                        bool = Boolean.TRUE;
                    }
                    if (((Boolean) ((n2) j1Var).getValue()).booleanValue()) {
                        s2Var = (s2) obj2;
                        s2Var2 = (s2) obj3;
                        if (c1Var.c().a(t.f6973s, t.f6974t)) {
                            mVar6 = (m) s2Var.getValue();
                            if (mVar6 != null || (dVar = mVar6.f6945a) == null) {
                                mVar3 = (m) s2Var2.getValue();
                                if (mVar3 != null) {
                                    dVar = mVar3.f6945a;
                                } else {
                                    dVar = null;
                                }
                            }
                        } else {
                            mVar2 = (m) s2Var2.getValue();
                            if (mVar2 != null || (dVar = mVar2.f6945a) == null) {
                                mVar3 = (m) s2Var.getValue();
                                if (mVar3 != null) {
                                    dVar = mVar3.f6945a;
                                } else {
                                    dVar = null;
                                }
                            }
                        }
                        j1VarC = c0.e0.C(dVar, d0Var);
                        g1 g1Var = h1.f7198h;
                        str = (String) obj;
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == eVar) {
                            objA = str + " shrink/expand";
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        w0VarP = i8.d.p(c1Var, g1Var, (String) objA, d0Var);
                        if (c1Var.b() == m1Var.getValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        d0Var.Q(-1553213624, 0, Boolean.valueOf(z), null);
                        int i10 = w1.g.f9610c;
                        g1 g1Var2 = h1.f7197g;
                        d0Var.U(-492369756);
                        objA2 = d0Var.A();
                        if (objA2 == eVar) {
                            objA2 = str + " InterruptionHandlingOffset";
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        w0VarP2 = i8.d.p(c1Var, g1Var2, (String) objA2, d0Var);
                        d0Var.q(false);
                        d0Var.U(1157296644);
                        zE = d0Var.e(c1Var);
                        objA3 = d0Var.A();
                        if (zE || objA3 == eVar) {
                            e0 e0Var2 = new e0(w0VarP, w0VarP2, s2Var, s2Var2, j1VarC);
                            d0Var.e0(e0Var2);
                            objA3 = e0Var2;
                        }
                        d0Var.q(false);
                        e0Var = (e0) objA3;
                        if (c1Var.b() == m1Var.getValue()) {
                            e0Var.f6908x = 0;
                        } else if (e0Var.f6908x == null) {
                            dVar2 = (n0.d) ((n2) j1VarC).getValue();
                            if (dVar2 == null) {
                                dVar2 = n0.a.f6621s;
                            }
                            e0Var.f6908x = dVar2;
                        }
                        mVar4 = (m) s2Var.getValue();
                        n0.o oVarH = n0.l.f6638s;
                        if ((mVar4 != null || mVar4.f6948d) && ((mVar5 = (m) s2Var2.getValue()) == null || mVar5.f6948d)) {
                        }
                        oVarC = oVarC.c(oVarH).c(e0Var);
                    }
                    d0Var.q(false);
                } else {
                    bool = Boolean.FALSE;
                }
                ((n2) j1Var).a(bool);
                if (((Boolean) ((n2) j1Var).getValue()).booleanValue()) {
                    s2Var = (s2) obj2;
                    s2Var2 = (s2) obj3;
                    if (c1Var.c().a(t.f6973s, t.f6974t)) {
                        mVar6 = (m) s2Var.getValue();
                        if (mVar6 != null) {
                        }
                        mVar3 = (m) s2Var2.getValue();
                        if (mVar3 != null) {
                            dVar = mVar3.f6945a;
                        } else {
                            dVar = null;
                        }
                    } else {
                        mVar2 = (m) s2Var2.getValue();
                        if (mVar2 != null) {
                        }
                        mVar3 = (m) s2Var.getValue();
                        if (mVar3 != null) {
                            dVar = mVar3.f6945a;
                        } else {
                            dVar = null;
                        }
                    }
                    j1VarC = c0.e0.C(dVar, d0Var);
                    g1 g1Var3 = h1.f7198h;
                    str = (String) obj;
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == eVar) {
                        objA = str + " shrink/expand";
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    w0VarP = i8.d.p(c1Var, g1Var3, (String) objA, d0Var);
                    if (c1Var.b() == m1Var.getValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    d0Var.Q(-1553213624, 0, Boolean.valueOf(z), null);
                    int i11 = w1.g.f9610c;
                    g1 g1Var4 = h1.f7197g;
                    d0Var.U(-492369756);
                    objA2 = d0Var.A();
                    if (objA2 == eVar) {
                        objA2 = str + " InterruptionHandlingOffset";
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    w0VarP2 = i8.d.p(c1Var, g1Var4, (String) objA2, d0Var);
                    d0Var.q(false);
                    d0Var.U(1157296644);
                    zE = d0Var.e(c1Var);
                    objA3 = d0Var.A();
                    if (zE) {
                        e0 e0Var3 = new e0(w0VarP, w0VarP2, s2Var, s2Var2, j1VarC);
                        d0Var.e0(e0Var3);
                        objA3 = e0Var3;
                    } else {
                        e0 e0Var4 = new e0(w0VarP, w0VarP2, s2Var, s2Var2, j1VarC);
                        d0Var.e0(e0Var4);
                        objA3 = e0Var4;
                    }
                    d0Var.q(false);
                    e0Var = (e0) objA3;
                    if (c1Var.b() == m1Var.getValue()) {
                        e0Var.f6908x = 0;
                    } else if (e0Var.f6908x == null) {
                        dVar2 = (n0.d) ((n2) j1VarC).getValue();
                        if (dVar2 == null) {
                            dVar2 = n0.a.f6621s;
                        }
                        e0Var.f6908x = dVar2;
                    }
                    mVar4 = (m) s2Var.getValue();
                    n0.o oVarH2 = n0.l.f6638s;
                    oVarH2 = mVar4 != null ? androidx.compose.ui.graphics.a.h(oVarH2, 0.0f, r15, true, 126975) : androidx.compose.ui.graphics.a.h(oVarH2, 0.0f, r15, true, 126975);
                    oVarC = oVarC.c(oVarH2).c(e0Var);
                }
                d0Var.q(false);
                break;
            default:
                v4.d.m(oVarC, "$this$composed");
                c0.d0 d0Var2 = (c0.d0) mVar;
                d0Var2.U(158379472);
                c1 c1Var2 = (c1) obj4;
                d0Var2.U(1157296644);
                boolean zE4 = d0Var2.e(c1Var2);
                Object objA7 = d0Var2.A();
                if (zE4 || objA7 == eVar) {
                    objA7 = c0.e0.z(Boolean.FALSE, v2Var);
                    d0Var2.e0(objA7);
                }
                d0Var2.q(false);
                j1 j1Var2 = (j1) objA7;
                if (c1Var2.b() != c1Var2.f7139c.getValue() || c1Var2.d()) {
                    if (((s2) obj2).getValue() != null || ((s2) obj3).getValue() != null) {
                        bool2 = Boolean.TRUE;
                    }
                    if (((Boolean) ((n2) j1Var2).getValue()).booleanValue()) {
                        int i12 = w1.g.f9610c;
                        g1 g1Var5 = h1.f7197g;
                        str2 = (String) obj;
                        d0Var2.U(-492369756);
                        objA4 = d0Var2.A();
                        if (objA4 == eVar) {
                            objA4 = str2 + " slide";
                            d0Var2.e0(objA4);
                        }
                        d0Var2.q(false);
                        w0VarP3 = i8.d.p(c1Var2, g1Var5, (String) objA4, d0Var2);
                        s2Var3 = (s2) obj2;
                        s2Var4 = (s2) obj3;
                        d0Var2.U(1157296644);
                        zE2 = d0Var2.e(c1Var2);
                        objA5 = d0Var2.A();
                        if (zE2 || objA5 == eVar) {
                            objA5 = new l0(w0VarP3, s2Var3, s2Var4);
                            d0Var2.e0(objA5);
                        }
                        d0Var2.q(false);
                        oVarC = oVarC.c((l0) objA5);
                    }
                    d0Var2.q(false);
                } else {
                    bool2 = Boolean.FALSE;
                }
                ((n2) j1Var2).a(bool2);
                if (((Boolean) ((n2) j1Var2).getValue()).booleanValue()) {
                    int i13 = w1.g.f9610c;
                    g1 g1Var6 = h1.f7197g;
                    str2 = (String) obj;
                    d0Var2.U(-492369756);
                    objA4 = d0Var2.A();
                    if (objA4 == eVar) {
                        objA4 = str2 + " slide";
                        d0Var2.e0(objA4);
                    }
                    d0Var2.q(false);
                    w0VarP3 = i8.d.p(c1Var2, g1Var6, (String) objA4, d0Var2);
                    s2Var3 = (s2) obj2;
                    s2Var4 = (s2) obj3;
                    d0Var2.U(1157296644);
                    zE2 = d0Var2.e(c1Var2);
                    objA5 = d0Var2.A();
                    if (zE2) {
                        objA5 = new l0(w0VarP3, s2Var3, s2Var4);
                        d0Var2.e0(objA5);
                    } else {
                        objA5 = new l0(w0VarP3, s2Var3, s2Var4);
                        d0Var2.e0(objA5);
                    }
                    d0Var2.q(false);
                    oVarC = oVarC.c((l0) objA5);
                }
                d0Var2.q(false);
                break;
        }
        return oVarC;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f6990s) {
            case 0:
                ((Number) obj3).intValue();
                return a((n0.o) obj, (c0.m) obj2);
            case 1:
                ((Number) obj3).intValue();
                return a((n0.o) obj, (c0.m) obj2);
            default:
                v4.d.m((c0.e) obj, "<anonymous parameter 0>");
                v4.d.m((l2) obj2, "slots");
                v4.d.m((c0.i0) obj3, "<anonymous parameter 2>");
                c0.g0 g0Var = ((c0.d0) this.f6992u).f2430b;
                a2.a.v(this.f6993v);
                g0Var.h();
                c0.e0.q("Could not resolve state for movable content");
                throw null;
        }
    }
}
