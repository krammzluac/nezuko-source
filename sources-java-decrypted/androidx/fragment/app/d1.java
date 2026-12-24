package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class d1 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1327s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ e1 f1328t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ f1 f1329u;

    public /* synthetic */ d1(f1 f1Var, e1 e1Var, int i9) {
        this.f1327s = i9;
        this.f1329u = f1Var;
        this.f1328t = e1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f1327s;
        e1 e1Var = this.f1328t;
        f1 f1Var = this.f1329u;
        switch (i9) {
            case 0:
                if (f1Var.f1350b.contains(e1Var)) {
                    a2.a.c(e1Var.f1335a, e1Var.f1337c.X);
                }
                break;
            default:
                f1Var.f1350b.remove(e1Var);
                f1Var.f1351c.remove(e1Var);
                break;
        }
    }
}
