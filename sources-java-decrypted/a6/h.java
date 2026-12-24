package a6;

import f6.t;
import j.d4;
import java.util.concurrent.Executor;
import s7.r0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f6.f {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final h f351t = new h(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final h f352u = new h(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final h f353v = new h(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final h f354w = new h(3);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f355s;

    public /* synthetic */ h(int i9) {
        this.f355s = i9;
    }

    public final r0 a(d4 d4Var) {
        switch (this.f355s) {
            case 0:
                Object objE = d4Var.e(new t(e6.a.class, Executor.class));
                v4.d.l(objE, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new r0((Executor) objE);
            case 1:
                Object objE2 = d4Var.e(new t(e6.c.class, Executor.class));
                v4.d.l(objE2, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new r0((Executor) objE2);
            case 2:
                Object objE3 = d4Var.e(new t(e6.b.class, Executor.class));
                v4.d.l(objE3, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new r0((Executor) objE3);
            default:
                Object objE4 = d4Var.e(new t(e6.d.class, Executor.class));
                v4.d.l(objE4, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new r0((Executor) objE4);
        }
    }

    @Override // f6.f
    public final /* bridge */ /* synthetic */ Object b(d4 d4Var) {
        switch (this.f355s) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return a(d4Var);
    }
}
