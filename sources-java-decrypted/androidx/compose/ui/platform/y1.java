package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class y1 implements g1.g1 {
    public final r1 A;
    public final d.g0 B;
    public long C;
    public final g1 D;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AndroidComposeView f1142s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i7.c f1143t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i7.a f1144u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1145v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final t1 f1146w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1147x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1148y;
    public s0.e z;

    public y1(AndroidComposeView androidComposeView, i7.c cVar, r.j0 j0Var) {
        v4.d.m(cVar, "drawBlock");
        this.f1142s = androidComposeView;
        this.f1143t = cVar;
        this.f1144u = j0Var;
        this.f1146w = new t1(androidComposeView.getDensity());
        this.A = new r1(c1.f932u);
        this.B = new d.g0(9, (a2.a) null);
        this.C = s0.j0.f8386b;
        g1 w1Var = Build.VERSION.SDK_INT >= 29 ? new w1(androidComposeView) : new u1(androidComposeView);
        w1Var.G();
        this.D = w1Var;
    }

    @Override // g1.g1
    public final void a(float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, long j5, s0.d0 d0Var, boolean z, long j9, long j10, int i9, w1.i iVar, w1.b bVar) {
        i7.a aVar;
        v4.d.m(d0Var, "shape");
        v4.d.m(iVar, "layoutDirection");
        v4.d.m(bVar, "density");
        this.C = j5;
        g1 g1Var = this.D;
        boolean zM = g1Var.m();
        t1 t1Var = this.f1146w;
        boolean z8 = false;
        boolean z9 = zM && !(t1Var.f1106i ^ true);
        g1Var.E(f9);
        g1Var.h(f10);
        g1Var.g(f11);
        g1Var.f(f12);
        g1Var.x(f13);
        g1Var.i(f14);
        g1Var.L(androidx.compose.ui.graphics.a.l(j9));
        g1Var.C(androidx.compose.ui.graphics.a.l(j10));
        g1Var.v(f17);
        g1Var.F(f15);
        g1Var.d(f16);
        g1Var.y(f18);
        int i10 = s0.j0.f8387c;
        g1Var.w(Float.intBitsToFloat((int) (j5 >> 32)) * g1Var.a());
        g1Var.e(Float.intBitsToFloat((int) (j5 & 4294967295L)) * g1Var.b());
        r.l0 l0Var = s0.z.f8414a;
        g1Var.t(z && d0Var != l0Var);
        g1Var.A(z && d0Var == l0Var);
        g1Var.p();
        g1Var.u(i9);
        boolean zD = this.f1146w.d(d0Var, g1Var.c(), g1Var.m(), g1Var.J(), iVar, bVar);
        g1Var.B(t1Var.b());
        if (g1Var.m() && !(!t1Var.f1106i)) {
            z8 = true;
        }
        AndroidComposeView androidComposeView = this.f1142s;
        if (z9 != z8 || (z8 && zD)) {
            if (!this.f1145v && !this.f1147x) {
                androidComposeView.invalidate();
                k(true);
            }
        } else if (Build.VERSION.SDK_INT >= 26) {
            f3.f987a.a(androidComposeView);
        } else {
            androidComposeView.invalidate();
        }
        if (!this.f1148y && g1Var.J() > 0.0f && (aVar = this.f1144u) != null) {
            aVar.invoke();
        }
        this.A.c();
    }

    @Override // g1.g1
    public final void b(r.j0 j0Var, i7.c cVar) {
        v4.d.m(cVar, "drawBlock");
        k(false);
        this.f1147x = false;
        this.f1148y = false;
        this.C = s0.j0.f8386b;
        this.f1143t = cVar;
        this.f1144u = j0Var;
    }

    @Override // g1.g1
    public final void c() {
        g1 g1Var = this.D;
        if (g1Var.z()) {
            g1Var.I();
        }
        this.f1143t = null;
        this.f1144u = null;
        this.f1147x = true;
        k(false);
        AndroidComposeView androidComposeView = this.f1142s;
        androidComposeView.L = true;
        androidComposeView.A(this);
    }

    @Override // g1.g1
    public final void d(s0.p pVar) {
        v4.d.m(pVar, "canvas");
        Canvas canvas = s0.c.f8366a;
        Canvas canvas2 = ((s0.b) pVar).f8356a;
        boolean zIsHardwareAccelerated = canvas2.isHardwareAccelerated();
        g1 g1Var = this.D;
        if (zIsHardwareAccelerated) {
            f();
            boolean z = g1Var.J() > 0.0f;
            this.f1148y = z;
            if (z) {
                pVar.m();
            }
            g1Var.q(canvas2);
            if (this.f1148y) {
                pVar.g();
                return;
            }
            return;
        }
        float fS = g1Var.s();
        float fR = g1Var.r();
        float fL = g1Var.l();
        float fK = g1Var.k();
        if (g1Var.c() < 1.0f) {
            s0.e eVarD = this.z;
            if (eVarD == null) {
                eVarD = androidx.compose.ui.graphics.a.d();
                this.z = eVarD;
            }
            eVarD.a(g1Var.c());
            canvas2.saveLayer(fS, fR, fL, fK, eVarD.f8372a);
        } else {
            pVar.e();
        }
        pVar.o(fS, fR);
        pVar.k(this.A.b(g1Var));
        if (g1Var.m() || g1Var.o()) {
            this.f1146w.a(pVar);
        }
        i7.c cVar = this.f1143t;
        if (cVar != null) {
            cVar.invoke(pVar);
        }
        pVar.a();
        k(false);
    }

    @Override // g1.g1
    public final void e(long j5) {
        g1 g1Var = this.D;
        int iS = g1Var.s();
        int iR = g1Var.r();
        int i9 = w1.g.f9610c;
        int i10 = (int) (j5 >> 32);
        int i11 = (int) (j5 & 4294967295L);
        if (iS == i10 && iR == i11) {
            return;
        }
        g1Var.j(i10 - iS);
        g1Var.n(i11 - iR);
        int i12 = Build.VERSION.SDK_INT;
        AndroidComposeView androidComposeView = this.f1142s;
        if (i12 >= 26) {
            f3.f987a.a(androidComposeView);
        } else {
            androidComposeView.invalidate();
        }
        this.A.c();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024  */
    @Override // g1.g1
    public final void f() {
        s0.x xVar;
        boolean z = this.f1145v;
        g1 g1Var = this.D;
        if (z || !g1Var.z()) {
            k(false);
            if (g1Var.m()) {
                t1 t1Var = this.f1146w;
                if (!t1Var.f1106i) {
                    xVar = null;
                } else {
                    t1Var.e();
                    xVar = t1Var.f1104g;
                }
            } else {
                xVar = null;
            }
            i7.c cVar = this.f1143t;
            if (cVar != null) {
                g1Var.K(this.B, xVar, cVar);
            }
        }
    }

    @Override // g1.g1
    public final void g(r0.b bVar, boolean z) {
        g1 g1Var = this.D;
        r1 r1Var = this.A;
        if (!z) {
            s0.z.e(r1Var.b(g1Var), bVar);
            return;
        }
        float[] fArrA = r1Var.a(g1Var);
        if (fArrA != null) {
            s0.z.e(fArrA, bVar);
            return;
        }
        bVar.f7779a = 0.0f;
        bVar.f7780b = 0.0f;
        bVar.f7781c = 0.0f;
        bVar.f7782d = 0.0f;
    }

    @Override // g1.g1
    public final void h(long j5) {
        int i9 = (int) (j5 >> 32);
        int i10 = (int) (j5 & 4294967295L);
        long j9 = this.C;
        int i11 = s0.j0.f8387c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32));
        float f9 = i9;
        g1 g1Var = this.D;
        g1Var.w(fIntBitsToFloat * f9);
        float f10 = i10;
        g1Var.e(Float.intBitsToFloat((int) (4294967295L & this.C)) * f10);
        if (g1Var.D(g1Var.s(), g1Var.r(), g1Var.s() + i9, g1Var.r() + i10)) {
            long jI = s7.z.i(f9, f10);
            t1 t1Var = this.f1146w;
            if (!r0.f.a(t1Var.f1101d, jI)) {
                t1Var.f1101d = jI;
                t1Var.f1105h = true;
            }
            g1Var.B(t1Var.b());
            if (!this.f1145v && !this.f1147x) {
                this.f1142s.invalidate();
                k(true);
            }
            this.A.c();
        }
    }

    @Override // g1.g1
    public final long i(boolean z, long j5) {
        g1 g1Var = this.D;
        r1 r1Var = this.A;
        if (!z) {
            return s0.z.d(r1Var.b(g1Var), j5);
        }
        float[] fArrA = r1Var.a(g1Var);
        if (fArrA != null) {
            return s0.z.d(fArrA, j5);
        }
        int i9 = r0.c.f7786e;
        return r0.c.f7784c;
    }

    @Override // g1.g1
    public final void invalidate() {
        if (this.f1145v || this.f1147x) {
            return;
        }
        this.f1142s.invalidate();
        k(true);
    }

    @Override // g1.g1
    public final boolean j(long j5) {
        float fC = r0.c.c(j5);
        float fD = r0.c.d(j5);
        g1 g1Var = this.D;
        if (g1Var.o()) {
            return 0.0f <= fC && fC < ((float) g1Var.a()) && 0.0f <= fD && fD < ((float) g1Var.b());
        }
        if (g1Var.m()) {
            return this.f1146w.c(j5);
        }
        return true;
    }

    public final void k(boolean z) {
        if (z != this.f1145v) {
            this.f1145v = z;
            this.f1142s.t(this, z);
        }
    }
}
