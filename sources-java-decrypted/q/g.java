package q;

import c0.n2;
import c0.s2;
import c0.v2;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f7179a = i8.d.Y(0.0f, null, 7);

    static {
        Map map = o1.f7267a;
        int i9 = r0.f.f7803d;
        s7.z.i(0.5f, 0.5f);
        int i10 = r0.c.f7786e;
        s7.z.f(0.5f, 0.5f);
        int i11 = w1.g.f9610c;
        a6.b.c(1, 1);
    }

    public static final s2 a(float f9, f1 f1Var, String str, c0.m mVar) {
        l m0Var;
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.U(668842840);
        d0Var.U(841393662);
        s5.e eVar = c0.l.f2533s;
        if (f1Var == f7179a) {
            Float fValueOf = Float.valueOf(0.01f);
            d0Var.U(1157296644);
            boolean zE = d0Var.e(fValueOf);
            Object objA = d0Var.A();
            if (zE || objA == eVar) {
                objA = i8.d.Y(0.0f, Float.valueOf(0.01f), 3);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            m0Var = (l) objA;
        } else {
            m0Var = f1Var;
        }
        d0Var.q(false);
        Float fValueOf2 = Float.valueOf(f9);
        g1 g1Var = h1.f7191a;
        Float fValueOf3 = Float.valueOf(0.01f);
        v4.d.m(g1Var, "typeConverter");
        d0Var.U(-1994373980);
        d0Var.U(-492369756);
        Object objA2 = d0Var.A();
        if (objA2 == eVar) {
            objA2 = c0.e0.z(null, v2.f2645a);
            d0Var.e0(objA2);
        }
        d0Var.q(false);
        c0.j1 j1Var = (c0.j1) objA2;
        d0Var.U(-492369756);
        Object objA3 = d0Var.A();
        if (objA3 == eVar) {
            objA3 = new c(fValueOf2, g1Var, fValueOf3, str);
            d0Var.e0(objA3);
        }
        d0Var.q(false);
        c cVar = (c) objA3;
        c0.j1 j1VarC = c0.e0.C(null, d0Var);
        if (fValueOf3 != null && (m0Var instanceof m0)) {
            m0 m0Var2 = (m0) m0Var;
            if (!v4.d.c(m0Var2.f7250c, fValueOf3)) {
                m0Var = new m0(m0Var2.f7248a, m0Var2.f7249b, fValueOf3);
            }
        }
        c0.j1 j1VarC2 = c0.e0.C(m0Var, d0Var);
        d0Var.U(-492369756);
        Object objA4 = d0Var.A();
        if (objA4 == eVar) {
            objA4 = s7.z.b(-1, null, 6);
            d0Var.e0(objA4);
        }
        d0Var.q(false);
        u7.g gVar = (u7.g) objA4;
        d dVar = new d(gVar, fValueOf2);
        d0Var.U(-1288466761);
        d0Var.H(new c0.b0(0, dVar));
        d0Var.q(false);
        c0.e0.c(gVar, new f(gVar, cVar, j1VarC2, j1VarC, null), d0Var);
        s2 s2Var = (s2) ((n2) j1Var).getValue();
        if (s2Var == null) {
            s2Var = cVar.f7127c;
        }
        d0Var.q(false);
        d0Var.q(false);
        return s2Var;
    }
}
