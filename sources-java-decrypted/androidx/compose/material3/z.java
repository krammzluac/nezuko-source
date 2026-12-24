package androidx.compose.material3;

import c0.t1;
import c0.x0;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f835a = c0.e0.r(d.f755x);

    public static final void a(n0.o oVar, s0.d0 d0Var, long j5, long j9, float f9, float f10, r.s sVar, j0.b bVar, c0.m mVar, int i9, int i10) {
        c0.d0 d0Var2 = (c0.d0) mVar;
        d0Var2.U(-513881741);
        n0.o oVar2 = (i10 & 1) != 0 ? n0.l.f6638s : oVar;
        s0.d0 d0Var3 = (i10 & 2) != 0 ? s0.z.f8414a : d0Var;
        long jB = (i10 & 4) != 0 ? ((c) d0Var2.k(e.f773a)).b() : j5;
        long jA = (i10 & 8) != 0 ? e.a(jB, d0Var2) : j9;
        float f11 = (i10 & 16) != 0 ? 0 : f9;
        float f12 = (i10 & 32) != 0 ? 0 : f10;
        r.s sVar2 = (i10 & 64) != 0 ? null : sVar;
        x0 x0Var = f835a;
        float f13 = f11 + ((w1.d) d0Var2.k(x0Var)).f9602s;
        c0.e0.a(new t1[]{f.f775a.b(new s0.r(jA)), x0Var.b(new w1.d(f13))}, q4.a.C(d0Var2, -70914509, new y(oVar2, d0Var3, jB, f13, i9, sVar2, f12, bVar)), d0Var2, 56);
        d0Var2.q(false);
    }
}
