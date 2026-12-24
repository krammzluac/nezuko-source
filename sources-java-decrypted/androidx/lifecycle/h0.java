package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements v {
    public static final h0 A = new h0();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1551s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1552t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Handler f1555w;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1553u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1554v = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final x f1556x = new x(this);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final androidx.activity.b f1557y = new androidx.activity.b(11, this);
    public final g0 z = new g0(this);

    public final void a() {
        int i9 = this.f1552t + 1;
        this.f1552t = i9;
        if (i9 == 1) {
            if (this.f1553u) {
                this.f1556x.e(n.ON_RESUME);
                this.f1553u = false;
            } else {
                Handler handler = this.f1555w;
                v4.d.j(handler);
                handler.removeCallbacks(this.f1557y);
            }
        }
    }

    @Override // androidx.lifecycle.v
    public final p getLifecycle() {
        return this.f1556x;
    }
}
