package w4;

/* JADX INFO: loaded from: classes.dex */
public final class e7 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9811s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i4 f9812t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ f7 f9813u;

    public /* synthetic */ e7(f7 f7Var, i4 i4Var, int i9) {
        this.f9811s = i9;
        this.f9812t = i4Var;
        this.f9813u = f7Var;
    }

    private final void a() {
        synchronized (this.f9813u) {
            try {
                this.f9813u.f9831a = false;
                if (!this.f9813u.f9833c.F()) {
                    this.f9813u.f9833c.e().f10090n.d("Connected to service");
                    y6 y6Var = this.f9813u.f9833c;
                    i4 i4Var = this.f9812t;
                    y6Var.o();
                    q4.a.v(i4Var);
                    y6Var.f10375d = i4Var;
                    y6Var.J();
                    y6Var.I();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9811s) {
            case 0:
                a();
                return;
            default:
                synchronized (this.f9813u) {
                    try {
                        this.f9813u.f9831a = false;
                        if (!this.f9813u.f9833c.F()) {
                            this.f9813u.f9833c.e().f10089m.d("Connected to remote service");
                            y6 y6Var = this.f9813u.f9833c;
                            i4 i4Var = this.f9812t;
                            y6Var.o();
                            q4.a.v(i4Var);
                            y6Var.f10375d = i4Var;
                            y6Var.J();
                            y6Var.I();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }
}
