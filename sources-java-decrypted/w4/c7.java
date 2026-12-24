package w4;

/* JADX INFO: loaded from: classes.dex */
public final class c7 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9729s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ u7 f9730t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f9731u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ y6 f9732v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ n4.a f9733w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Object f9734x;

    public c7(y6 y6Var, u7 u7Var, boolean z, e eVar, e eVar2) {
        this.f9730t = u7Var;
        this.f9731u = z;
        this.f9733w = eVar;
        this.f9732v = y6Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i9 = this.f9729s;
        boolean z = this.f9731u;
        u7 u7Var = this.f9730t;
        n4.a aVar = this.f9733w;
        y6 y6Var = this.f9732v;
        switch (i9) {
            case 0:
                i4 i4Var = y6Var.f10375d;
                if (i4Var != null) {
                    q4.a.v(u7Var);
                    y6Var.B(i4Var, z ? null : (w) aVar, u7Var);
                    y6Var.J();
                } else {
                    y6Var.e().f10082f.d("Discarding data. Failed to send event to service");
                }
                break;
            default:
                i4 i4Var2 = y6Var.f10375d;
                if (i4Var2 != null) {
                    q4.a.v(u7Var);
                    y6Var.B(i4Var2, z ? null : (e) aVar, u7Var);
                    y6Var.J();
                } else {
                    y6Var.e().f10082f.d("Discarding data. Failed to send conditional user property to service");
                }
                break;
        }
    }

    public c7(y6 y6Var, u7 u7Var, boolean z, w wVar, String str) {
        this.f9730t = u7Var;
        this.f9731u = z;
        this.f9733w = wVar;
        this.f9732v = y6Var;
    }
}
