package w4;

/* JADX INFO: loaded from: classes.dex */
public final class b7 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ u7 f9706s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f9707t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ d8 f9708u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ y6 f9709v;

    public b7(y6 y6Var, u7 u7Var, boolean z, d8 d8Var) {
        this.f9706s = u7Var;
        this.f9707t = z;
        this.f9708u = d8Var;
        this.f9709v = y6Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        y6 y6Var = this.f9709v;
        i4 i4Var = y6Var.f10375d;
        if (i4Var == null) {
            y6Var.e().f10082f.d("Discarding data. Failed to set user property");
            return;
        }
        u7 u7Var = this.f9706s;
        q4.a.v(u7Var);
        y6Var.B(i4Var, this.f9707t ? null : this.f9708u, u7Var);
        y6Var.J();
    }
}
