package u;

import androidx.compose.ui.platform.j1;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends j1 implements e1.m {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f8896t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f8897u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f8898v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f8899w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f8900x;

    public l0(float f9, float f10, float f11, float f12) {
        this.f8896t = f9;
        this.f8897u = f10;
        this.f8898v = f11;
        this.f8899w = f12;
        this.f8900x = true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    @Override // e1.m
    public final e1.w b(e1.y yVar, e1.u uVar, long j5) {
        int iG;
        int iG2;
        int iG3;
        int iH;
        int iF;
        int iG4;
        int iE;
        long jA;
        v4.d.m(yVar, "$this$measure");
        float f9 = this.f8898v;
        int i9 = 0;
        if (w1.d.a(f9, Float.NaN)) {
            iG = Integer.MAX_VALUE;
        } else {
            w1.d dVar = new w1.d(f9);
            w1.d dVar2 = new w1.d(0);
            if (dVar.compareTo(dVar2) < 0) {
                dVar = dVar2;
            }
            iG = yVar.g(dVar.f9602s);
        }
        float f10 = this.f8899w;
        if (w1.d.a(f10, Float.NaN)) {
            iG2 = Integer.MAX_VALUE;
        } else {
            w1.d dVar3 = new w1.d(f10);
            w1.d dVar4 = new w1.d(0);
            if (dVar3.compareTo(dVar4) < 0) {
                dVar3 = dVar4;
            }
            iG2 = yVar.g(dVar3.f9602s);
        }
        float f11 = this.f8896t;
        if (w1.d.a(f11, Float.NaN)) {
            iG3 = 0;
        } else {
            iG3 = yVar.g(f11);
            if (iG3 > iG) {
                iG3 = iG;
            }
            if (iG3 < 0) {
                iG3 = 0;
            }
            if (iG3 == Integer.MAX_VALUE) {
                iG3 = 0;
            }
        }
        float f12 = this.f8897u;
        if (!w1.d.a(f12, Float.NaN)) {
            int iG5 = yVar.g(f12);
            if (iG5 > iG2) {
                iG5 = iG2;
            }
            if (iG5 < 0) {
                iG5 = 0;
            }
            if (iG5 != Integer.MAX_VALUE) {
                i9 = iG5;
            }
        }
        long jA2 = a6.b.a(iG3, iG, i9, iG2);
        if (this.f8900x) {
            jA = a6.b.a(v4.d.u(w1.a.h(jA2), w1.a.h(j5), w1.a.f(j5)), v4.d.u(w1.a.f(jA2), w1.a.h(j5), w1.a.f(j5)), v4.d.u(w1.a.g(jA2), w1.a.g(j5), w1.a.e(j5)), v4.d.u(w1.a.e(jA2), w1.a.g(j5), w1.a.e(j5)));
        } else {
            if (w1.d.a(f11, Float.NaN)) {
                iH = w1.a.h(j5);
                int iF2 = w1.a.f(jA2);
                if (iH > iF2) {
                    iH = iF2;
                }
            } else {
                iH = w1.a.h(jA2);
            }
            if (w1.d.a(f9, Float.NaN)) {
                iF = w1.a.f(j5);
                int iH2 = w1.a.h(jA2);
                if (iF < iH2) {
                    iF = iH2;
                }
            } else {
                iF = w1.a.f(jA2);
            }
            if (w1.d.a(f12, Float.NaN)) {
                iG4 = w1.a.g(j5);
                int iE2 = w1.a.e(jA2);
                if (iG4 > iE2) {
                    iG4 = iE2;
                }
            } else {
                iG4 = w1.a.g(jA2);
            }
            if (w1.d.a(f10, Float.NaN)) {
                iE = w1.a.e(j5);
                int iG6 = w1.a.g(jA2);
                if (iE < iG6) {
                    iE = iG6;
                }
            } else {
                iE = w1.a.e(jA2);
            }
            jA = a6.b.a(iH, iF, iG4, iE);
        }
        e1.i0 i0VarA = uVar.a(jA);
        return yVar.f(i0VarA.f4108s, i0VarA.f4109t, z6.r.f11104s, new z(i0VarA, 1));
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return w1.d.a(this.f8896t, l0Var.f8896t) && w1.d.a(this.f8897u, l0Var.f8897u) && w1.d.a(this.f8898v, l0Var.f8898v) && w1.d.a(this.f8899w, l0Var.f8899w) && this.f8900x == l0Var.f8900x;
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        return a2.a.i(this.f8899w, a2.a.i(this.f8898v, a2.a.i(this.f8897u, Float.floatToIntBits(this.f8896t) * 31, 31), 31), 31);
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }

    public /* synthetic */ l0(float f9, float f10, float f11, float f12, int i9) {
        this((i9 & 1) != 0 ? Float.NaN : f9, (i9 & 2) != 0 ? Float.NaN : f10, (i9 & 4) != 0 ? Float.NaN : f11, (i9 & 8) != 0 ? Float.NaN : f12);
    }
}
