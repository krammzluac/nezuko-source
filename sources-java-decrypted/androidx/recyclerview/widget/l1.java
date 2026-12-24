package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f1811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f1812g;

    public l1(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f1812g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f1806a = -1;
        this.f1807b = Integer.MIN_VALUE;
        this.f1808c = false;
        this.f1809d = false;
        this.f1810e = false;
        int[] iArr = this.f1811f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
