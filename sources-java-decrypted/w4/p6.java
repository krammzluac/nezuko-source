package w4;

import com.google.android.gms.internal.measurement.ua;

/* JADX INFO: loaded from: classes.dex */
public final class p6 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ a6 f10092s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f10093t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f10094u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f10095v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ a6 f10096w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ e6 f10097x;

    public p6(e6 e6Var, a6 a6Var, long j5, long j9, boolean z, a6 a6Var2) {
        this.f10092s = a6Var;
        this.f10093t = j5;
        this.f10094u = j9;
        this.f10095v = z;
        this.f10096w = a6Var2;
        this.f10097x = e6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e6 e6Var = this.f10097x;
        a6 a6Var = this.f10092s;
        e6Var.K(a6Var);
        e6Var.O(false, this.f10093t);
        e6.M(this.f10097x, this.f10092s, this.f10094u, true, this.f10095v);
        ua.a();
        if (e6Var.k().A(null, y.f10344r0)) {
            e6.N(e6Var, a6Var, this.f10096w);
        }
    }
}
