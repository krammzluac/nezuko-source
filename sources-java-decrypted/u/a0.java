package u;

import androidx.compose.ui.platform.j1;
import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends j1 implements e1.m {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f8838t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f8839u;

    public a0(int i9, float f9, d0 d0Var) {
        y1.m(i9, "direction");
        this.f8838t = i9;
        this.f8839u = f9;
    }

    @Override // e1.m
    public final e1.w b(e1.y yVar, e1.u uVar, long j5) {
        int iH;
        int iF;
        int iE;
        int iU;
        v4.d.m(yVar, "$this$measure");
        boolean zD = w1.a.d(j5);
        float f9 = this.f8839u;
        int i9 = this.f8838t;
        if (!zD || i9 == 1) {
            iH = w1.a.h(j5);
            iF = w1.a.f(j5);
        } else {
            iH = v4.d.u(i8.d.X(w1.a.f(j5) * f9), w1.a.h(j5), w1.a.f(j5));
            iF = iH;
        }
        if (!w1.a.c(j5) || i9 == 2) {
            int iG = w1.a.g(j5);
            iE = w1.a.e(j5);
            iU = iG;
        } else {
            iU = v4.d.u(i8.d.X(w1.a.e(j5) * f9), w1.a.g(j5), w1.a.e(j5));
            iE = iU;
        }
        e1.i0 i0VarA = uVar.a(a6.b.a(iH, iF, iU, iE));
        return yVar.f(i0VarA.f4108s, i0VarA.f4109t, z6.r.f11104s, new z(i0VarA, 0));
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            if (this.f8838t == a0Var.f8838t && this.f8839u == a0Var.f8839u) {
                return true;
            }
        }
        return false;
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f8839u) + (q.i.e(this.f8838t) * 31);
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }
}
