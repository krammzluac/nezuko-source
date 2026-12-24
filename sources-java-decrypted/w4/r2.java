package w4;

/* JADX INFO: loaded from: classes.dex */
public final class r2 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10124s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f10125t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ q1 f10126u;

    public /* synthetic */ r2(q1 q1Var, long j5, int i9) {
        this.f10124s = i9;
        this.f10125t = j5;
        this.f10126u = q1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f10124s;
        long j5 = this.f10125t;
        q1 q1Var = this.f10126u;
        switch (i9) {
            case 0:
                ((b) q1Var).A(j5);
                break;
            default:
                w6 w6Var = (w6) q1Var;
                ((o5) w6Var.f7062a).n().v(j5);
                w6Var.f10267e = null;
                break;
        }
    }
}
