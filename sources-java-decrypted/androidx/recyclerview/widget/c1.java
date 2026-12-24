package androidx.recyclerview.widget;

import android.util.Log;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Interpolator f1714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1716g;

    public final void a(RecyclerView recyclerView) {
        int i9 = this.f1713d;
        if (i9 >= 0) {
            this.f1713d = -1;
            recyclerView.N(i9);
            this.f1715f = false;
            return;
        }
        if (!this.f1715f) {
            this.f1716g = 0;
            return;
        }
        Interpolator interpolator = this.f1714e;
        if (interpolator != null && this.f1712c < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        int i10 = this.f1712c;
        if (i10 < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        recyclerView.f1653t0.b(this.f1710a, this.f1711b, i10, interpolator);
        int i11 = this.f1716g + 1;
        this.f1716g = i11;
        if (i11 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f1715f = false;
    }
}
