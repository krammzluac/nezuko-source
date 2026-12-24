package w4;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class k6 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9943s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f9944t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ e6 f9945u;

    public /* synthetic */ k6(e6 e6Var, long j5, int i9) {
        this.f9943s = i9;
        this.f9944t = j5;
        this.f9945u = e6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f9943s;
        e6 e6Var = this.f9945u;
        long j5 = this.f9944t;
        switch (i9) {
            case 0:
                e6Var.m().f10289l.b(j5);
                p4 p4VarE = e6Var.e();
                p4VarE.f10089m.c(Long.valueOf(j5), "Session timeout duration set");
                break;
            default:
                e6Var.O(true, j5);
                e6Var.t().z(new AtomicReference());
                break;
        }
    }
}
