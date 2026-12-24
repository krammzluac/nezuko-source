package w0;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h1 extends c1 {
    public final int A;
    public final int B;
    public final float C;
    public final float D;
    public final float E;
    public final float F;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f9515s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f9516t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f9517u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final s0.n f9518v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f9519w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final s0.n f9520x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f9521y;
    public final float z;

    public h1(String str, List list, int i9, s0.n nVar, float f9, s0.n nVar2, float f10, float f11, int i10, int i11, float f12, float f13, float f14, float f15) {
        this.f9515s = str;
        this.f9516t = list;
        this.f9517u = i9;
        this.f9518v = nVar;
        this.f9519w = f9;
        this.f9520x = nVar2;
        this.f9521y = f10;
        this.z = f11;
        this.A = i10;
        this.B = i11;
        this.C = f12;
        this.D = f13;
        this.E = f14;
        this.F = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h1.class == obj.getClass()) {
            h1 h1Var = (h1) obj;
            return v4.d.c(this.f9515s, h1Var.f9515s) && v4.d.c(this.f9518v, h1Var.f9518v) && this.f9519w == h1Var.f9519w && v4.d.c(this.f9520x, h1Var.f9520x) && this.f9521y == h1Var.f9521y && this.z == h1Var.z && s0.h0.a(this.A, h1Var.A) && s0.i0.a(this.B, h1Var.B) && this.C == h1Var.C && this.D == h1Var.D && this.E == h1Var.E && this.F == h1Var.F && this.f9517u == h1Var.f9517u && v4.d.c(this.f9516t, h1Var.f9516t);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f9516t.hashCode() + (this.f9515s.hashCode() * 31)) * 31;
        s0.n nVar = this.f9518v;
        int i9 = a2.a.i(this.f9519w, (iHashCode + (nVar != null ? nVar.hashCode() : 0)) * 31, 31);
        s0.n nVar2 = this.f9520x;
        return a2.a.i(this.F, a2.a.i(this.E, a2.a.i(this.D, a2.a.i(this.C, (((a2.a.i(this.z, a2.a.i(this.f9521y, (i9 + (nVar2 != null ? nVar2.hashCode() : 0)) * 31, 31), 31) + this.A) * 31) + this.B) * 31, 31), 31), 31), 31) + this.f9517u;
    }
}
