package w0;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends c1 implements Iterable, k7.a {
    public final List A;
    public final List B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f9410s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f9411t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f9412u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f9413v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f9414w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f9415x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f9416y;
    public final float z;

    public a1(String str, float f9, float f10, float f11, float f12, float f13, float f14, float f15, List list, List list2) {
        v4.d.m(str, "name");
        v4.d.m(list, "clipPathData");
        v4.d.m(list2, "children");
        this.f9410s = str;
        this.f9411t = f9;
        this.f9412u = f10;
        this.f9413v = f11;
        this.f9414w = f12;
        this.f9415x = f13;
        this.f9416y = f14;
        this.z = f15;
        this.A = list;
        this.B = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof a1)) {
            a1 a1Var = (a1) obj;
            return v4.d.c(this.f9410s, a1Var.f9410s) && this.f9411t == a1Var.f9411t && this.f9412u == a1Var.f9412u && this.f9413v == a1Var.f9413v && this.f9414w == a1Var.f9414w && this.f9415x == a1Var.f9415x && this.f9416y == a1Var.f9416y && this.z == a1Var.z && v4.d.c(this.A, a1Var.A) && v4.d.c(this.B, a1Var.B);
        }
        return false;
    }

    public final int hashCode() {
        return this.B.hashCode() + ((this.A.hashCode() + a2.a.i(this.z, a2.a.i(this.f9416y, a2.a.i(this.f9415x, a2.a.i(this.f9414w, a2.a.i(this.f9413v, a2.a.i(this.f9412u, a2.a.i(this.f9411t, this.f9410s.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new g0.h(this);
    }
}
