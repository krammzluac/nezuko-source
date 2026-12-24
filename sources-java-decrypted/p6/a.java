package p6;

import e6.b;
import e6.c;
import f6.f;
import f6.t;
import j.d4;
import java.util.concurrent.Executor;
import s7.r0;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f7101t = new a(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f7102u = new a(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f7103v = new a(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f7104w = new a(3);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7105s;

    public /* synthetic */ a(int i9) {
        this.f7105s = i9;
    }

    public final r0 a(d4 d4Var) {
        switch (this.f7105s) {
            case 0:
                Object objE = d4Var.e(new t(e6.a.class, Executor.class));
                d.l(objE, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new r0((Executor) objE);
            case 1:
                Object objE2 = d4Var.e(new t(c.class, Executor.class));
                d.l(objE2, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new r0((Executor) objE2);
            case 2:
                Object objE3 = d4Var.e(new t(b.class, Executor.class));
                d.l(objE3, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new r0((Executor) objE3);
            default:
                Object objE4 = d4Var.e(new t(e6.d.class, Executor.class));
                d.l(objE4, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new r0((Executor) objE4);
        }
    }

    @Override // f6.f
    public final /* bridge */ /* synthetic */ Object b(d4 d4Var) {
        switch (this.f7105s) {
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
