package c0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f2593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f2594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y6.i f2595f;

    public q1(int i9, ArrayList arrayList) {
        this.f2590a = arrayList;
        this.f2591b = i9;
        if (i9 < 0) {
            throw new IllegalArgumentException("Invalid start index".toString());
        }
        this.f2593d = new ArrayList();
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            d1 d1Var = (d1) this.f2590a.get(i11);
            Integer numValueOf = Integer.valueOf(d1Var.f2456c);
            int i12 = d1Var.f2457d;
            map.put(numValueOf, new y0(i11, i10, i12));
            i10 += i12;
        }
        this.f2594e = map;
        this.f2595f = v4.d.S(new p1(0, this));
    }

    public final int a(d1 d1Var) {
        v4.d.m(d1Var, "keyInfo");
        y0 y0Var = (y0) this.f2594e.get(Integer.valueOf(d1Var.f2456c));
        if (y0Var != null) {
            return y0Var.f2665b;
        }
        return -1;
    }

    public final boolean b(int i9, int i10) {
        int i11;
        HashMap map = this.f2594e;
        y0 y0Var = (y0) map.get(Integer.valueOf(i9));
        if (y0Var == null) {
            return false;
        }
        int i12 = y0Var.f2665b;
        int i13 = i10 - y0Var.f2666c;
        y0Var.f2666c = i10;
        if (i13 == 0) {
            return true;
        }
        Collection<y0> collectionValues = map.values();
        v4.d.l(collectionValues, "groupInfos.values");
        for (y0 y0Var2 : collectionValues) {
            if (y0Var2.f2665b >= i12 && !v4.d.c(y0Var2, y0Var) && (i11 = y0Var2.f2665b + i13) >= 0) {
                y0Var2.f2665b = i11;
            }
        }
        return true;
    }
}
