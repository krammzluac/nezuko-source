package androidx.compose.ui.layout;

import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import c0.b0;
import c0.d0;
import c0.e0;
import c0.j1;
import c0.m;
import c0.u1;
import e1.m0;
import e1.n0;
import e1.p0;
import g1.c1;
import g1.k;
import g1.v;
import i7.c;
import i7.e;
import j7.h;
import n0.l;
import n0.o;
import p.q;
import p.r;
import r.g;
import r.j0;
import r0.f;
import s7.z;
import v4.d;
import w1.b;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final long a(float f9, float f10) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f10)) & 4294967295L) | (Float.floatToIntBits(f9) << 32);
        int i9 = m0.f4119b;
        return jFloatToIntBits;
    }

    public static final void b(p0 p0Var, o oVar, e eVar, m mVar, int i9, int i10) {
        d.m(p0Var, "state");
        d.m(eVar, "measurePolicy");
        d0 d0Var = (d0) mVar;
        d0Var.V(-511989831);
        if ((i10 & 2) != 0) {
            oVar = l.f6638s;
        }
        o oVar2 = oVar;
        c0.o oVarB = e0.B(d0Var);
        o oVarR = h.r(d0Var, oVar2);
        b bVar = (b) d0Var.k(f1.f973e);
        i iVar = (i) d0Var.k(f1.f979k);
        h2 h2Var = (h2) d0Var.k(f1.f984p);
        k kVar = k.f4530u;
        d0Var.U(1886828752);
        if (!(d0Var.f2429a instanceof c0.e)) {
            e0.w();
            throw null;
        }
        d0Var.Q(125, 1, null, null);
        d0Var.f2445q = true;
        if (d0Var.L) {
            d0Var.l(new r.e0(kVar, 3));
        } else {
            d0Var.g0();
        }
        e0.G(d0Var, p0Var, p0Var.f4137b);
        e0.G(d0Var, oVarB, p0Var.f4138c);
        e0.G(d0Var, eVar, p0Var.f4139d);
        g1.m.f4551k.getClass();
        e0.G(d0Var, bVar, g1.l.f4537d);
        e0.G(d0Var, iVar, g1.l.f4539f);
        e0.G(d0Var, h2Var, g1.l.f4540g);
        e0.G(d0Var, oVarR, g1.l.f4536c);
        d0Var.q(true);
        int i11 = 0;
        d0Var.q(false);
        d0Var.U(-607848778);
        if (!d0Var.x()) {
            j0 j0Var = new j0(11, p0Var);
            d0Var.U(-1288466761);
            d0Var.H(new b0(i11, j0Var));
            d0Var.q(false);
        }
        d0Var.q(false);
        j1 j1VarC = e0.C(p0Var, d0Var);
        y6.l lVar = y6.l.f10897a;
        d0Var.U(1157296644);
        boolean zE = d0Var.e(j1VarC);
        Object objA = d0Var.A();
        if (zE || objA == c0.l.f2533s) {
            objA = new q(j1VarC, 2);
            d0Var.e0(objA);
        }
        d0Var.q(false);
        e0.b(lVar, (c) objA, d0Var);
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new n0(p0Var, oVar2, eVar, i9, i10);
    }

    public static final void c(o oVar, e eVar, m mVar, int i9, int i10) {
        int i11;
        o oVar2;
        d.m(eVar, "measurePolicy");
        d0 d0Var = (d0) mVar;
        d0Var.V(-1298353104);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 14) == 0) {
            i11 = (d0Var.e(oVar) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i9 & 112) == 0) {
            i11 |= d0Var.g(eVar) ? 32 : 16;
        }
        if ((i11 & 91) == 18 && d0Var.x()) {
            d0Var.P();
            oVar2 = oVar;
        } else {
            o oVar3 = i12 != 0 ? l.f6638s : oVar;
            d0Var.U(-492369756);
            Object objA = d0Var.A();
            if (objA == c0.l.f2533s) {
                objA = new p0();
                d0Var.e0(objA);
            }
            d0Var.q(false);
            int i13 = i11 << 3;
            b((p0) objA, oVar3, eVar, d0Var, (i13 & 112) | 8 | (i13 & 896), 0);
            oVar2 = oVar3;
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new w0.f1(i9, i10, 1, oVar2, eVar);
    }

    public static final r0.d d(v vVar) {
        d.m(vVar, "<this>");
        c1 c1VarK0 = vVar.k0();
        if (c1VarK0 != null) {
            return c1VarK0.w(vVar, true);
        }
        long j5 = vVar.f4110u;
        return new r0.d(0.0f, 0.0f, (int) (j5 >> 32), (int) (j5 & 4294967295L));
    }

    public static final e1.l e(c1 c1Var) {
        c1 c1Var2;
        c1 c1Var3;
        do {
            c1Var2 = c1Var;
            c1Var = c1Var.k0();
        } while (c1Var != null);
        do {
            c1Var3 = c1Var2;
            c1Var2 = c1Var2.A;
        } while (c1Var2 != null);
        return c1Var3;
    }

    public static final o f(o oVar, g gVar) {
        d.m(oVar, "<this>");
        return oVar.c(new LayoutModifierElement(gVar));
    }

    public static final j0.b g(o oVar) {
        d.m(oVar, "modifier");
        return q4.a.D(new r(3, oVar), true, -1586257396);
    }

    public static final long h(long j5, long j9) {
        float fD = f.d(j5);
        long j10 = m0.f4118a;
        if (j9 == j10) {
            throw new IllegalStateException("ScaleFactor is unspecified".toString());
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32)) * fD;
        float fB = f.b(j5);
        if (j9 != j10) {
            return z.i(fIntBitsToFloat, Float.intBitsToFloat((int) (j9 & 4294967295L)) * fB);
        }
        throw new IllegalStateException("ScaleFactor is unspecified".toString());
    }
}
