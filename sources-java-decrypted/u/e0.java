package u;

import androidx.compose.ui.platform.j1;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends j1 implements e1.m {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f8850t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f8851u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f8852v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f8853w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f8854x = true;

    public e0(float f9, float f10, float f11, float f12) {
        this.f8850t = f9;
        this.f8851u = f10;
        this.f8852v = f11;
        this.f8853w = f12;
        if ((f9 < 0.0f && !w1.d.a(f9, Float.NaN)) || ((f10 < 0.0f && !w1.d.a(f10, Float.NaN)) || ((f11 < 0.0f && !w1.d.a(f11, Float.NaN)) || (f12 < 0.0f && !w1.d.a(f12, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
    }

    @Override // e1.m
    public final e1.w b(e1.y yVar, e1.u uVar, long j5) {
        v4.d.m(yVar, "$this$measure");
        int iG = yVar.g(this.f8852v) + yVar.g(this.f8850t);
        int iG2 = yVar.g(this.f8853w) + yVar.g(this.f8851u);
        int i9 = -iG;
        int i10 = -iG2;
        int iH = w1.a.h(j5) + i9;
        if (iH < 0) {
            iH = 0;
        }
        int iF = w1.a.f(j5);
        if (iF != Integer.MAX_VALUE && (iF = iF + i9) < 0) {
            iF = 0;
        }
        int iG3 = w1.a.g(j5) + i10;
        if (iG3 < 0) {
            iG3 = 0;
        }
        int iE = w1.a.e(j5);
        if (iE != Integer.MAX_VALUE) {
            int i11 = iE + i10;
            iE = i11 >= 0 ? i11 : 0;
        }
        e1.i0 i0VarA = uVar.a(a6.b.a(iH, iF, iG3, iE));
        return yVar.f(v4.d.u(i0VarA.f4108s + iG, w1.a.h(j5), w1.a.f(j5)), v4.d.u(i0VarA.f4109t + iG2, w1.a.g(j5), w1.a.e(j5)), z6.r.f11104s, new p.v(this, i0VarA, yVar, 5));
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        e0 e0Var = obj instanceof e0 ? (e0) obj : null;
        return e0Var != null && w1.d.a(this.f8850t, e0Var.f8850t) && w1.d.a(this.f8851u, e0Var.f8851u) && w1.d.a(this.f8852v, e0Var.f8852v) && w1.d.a(this.f8853w, e0Var.f8853w) && this.f8854x == e0Var.f8854x;
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        return a2.a.i(this.f8853w, a2.a.i(this.f8852v, a2.a.i(this.f8851u, Float.floatToIntBits(this.f8850t) * 31, 31), 31), 31) + (this.f8854x ? 1231 : 1237);
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }
}
