package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1841a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1842b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1843c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1844d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f1846f;

    public p1(StaggeredGridLayoutManager staggeredGridLayoutManager, int i9) {
        this.f1846f = staggeredGridLayoutManager;
        this.f1845e = i9;
    }

    public final void a() {
        ArrayList arrayList = this.f1841a;
        View view = (View) arrayList.get(arrayList.size() - 1);
        m1 m1Var = (m1) view.getLayoutParams();
        this.f1843c = this.f1846f.f1667r.b(view);
        m1Var.getClass();
    }

    public final void b() {
        this.f1841a.clear();
        this.f1842b = Integer.MIN_VALUE;
        this.f1843c = Integer.MIN_VALUE;
        this.f1844d = 0;
    }

    public final int c() {
        boolean z = this.f1846f.f1672w;
        ArrayList arrayList = this.f1841a;
        return z ? e(arrayList.size() - 1, -1) : e(0, arrayList.size());
    }

    public final int d() {
        boolean z = this.f1846f.f1672w;
        ArrayList arrayList = this.f1841a;
        return z ? e(0, arrayList.size()) : e(arrayList.size() - 1, -1);
    }

    public final int e(int i9, int i10) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f1846f;
        int iF = staggeredGridLayoutManager.f1667r.f();
        int iE = staggeredGridLayoutManager.f1667r.e();
        int i11 = i10 > i9 ? 1 : -1;
        while (i9 != i10) {
            View view = (View) this.f1841a.get(i9);
            int iD = staggeredGridLayoutManager.f1667r.d(view);
            int iB = staggeredGridLayoutManager.f1667r.b(view);
            boolean z = iD <= iE;
            boolean z8 = iB >= iF;
            if (z && z8 && (iD < iF || iB > iE)) {
                return r0.F(view);
            }
            i9 += i11;
        }
        return -1;
    }

    public final int f(int i9) {
        int i10 = this.f1843c;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (this.f1841a.size() == 0) {
            return i9;
        }
        a();
        return this.f1843c;
    }

    public final View g(int i9, int i10) {
        ArrayList arrayList = this.f1841a;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f1846f;
        View view = null;
        if (i10 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f1672w && r0.F(view2) >= i9) || ((!staggeredGridLayoutManager.f1672w && r0.F(view2) <= i9) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
        } else {
            int size2 = arrayList.size();
            int i11 = 0;
            while (i11 < size2) {
                View view3 = (View) arrayList.get(i11);
                if ((staggeredGridLayoutManager.f1672w && r0.F(view3) <= i9) || ((!staggeredGridLayoutManager.f1672w && r0.F(view3) >= i9) || !view3.hasFocusable())) {
                    break;
                }
                i11++;
                view = view3;
            }
        }
        return view;
    }

    public final int h(int i9) {
        int i10 = this.f1842b;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (this.f1841a.size() == 0) {
            return i9;
        }
        View view = (View) this.f1841a.get(0);
        m1 m1Var = (m1) view.getLayoutParams();
        this.f1842b = this.f1846f.f1667r.d(view);
        m1Var.getClass();
        return this.f1842b;
    }
}
