package g1;

import java.util.Map;
import r.y1;

/* JADX INFO: loaded from: classes.dex */
public abstract class q0 extends e1.i0 implements e1.y {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4579w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4580x;

    public static void X(c1 c1Var) {
        j0 j0Var;
        v4.d.m(c1Var, "<this>");
        c1 c1Var2 = c1Var.z;
        i0 i0Var = c1Var2 != null ? c1Var2.f4491y : null;
        i0 i0Var2 = c1Var.f4491y;
        if (v4.d.c(i0Var, i0Var2)) {
            b bVarB = i0Var2.Q.f4573k.b();
            if (bVarB == null || (j0Var = ((o0) bVarB).D) == null) {
                return;
            }
        } else {
            j0Var = i0Var2.Q.f4573k.D;
        }
        j0Var.f();
    }

    @Override // w1.b
    public final float D(int i9) {
        return i9 / getDensity();
    }

    @Override // w1.b
    public final float E(float f9) {
        return f9 / getDensity();
    }

    public abstract int O(e1.a aVar);

    public final int P(e1.a aVar) {
        int iO;
        v4.d.m(aVar, "alignmentLine");
        if (!S() || (iO = O(aVar)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        long jH = H();
        int i9 = w1.g.f9610c;
        return iO + ((int) (jH & 4294967295L));
    }

    public abstract q0 Q();

    public abstract e1.l R();

    public abstract boolean S();

    public abstract i0 T();

    public abstract e1.w U();

    public abstract q0 V();

    public abstract long W();

    public abstract void Y();

    @Override // e1.y
    public final e1.x f(int i9, int i10, Map map, i7.c cVar) {
        v4.d.m(map, "alignmentLines");
        return new e1.x(i9, i10, this, map, cVar);
    }

    @Override // w1.b
    public final /* synthetic */ int g(float f9) {
        return y1.b(f9, this);
    }

    @Override // w1.b
    public final /* synthetic */ long p(long j5) {
        return y1.e(j5, this);
    }

    @Override // w1.b
    public final float r(float f9) {
        return getDensity() * f9;
    }

    @Override // w1.b
    public final /* synthetic */ float s(long j5) {
        return y1.d(j5, this);
    }
}
