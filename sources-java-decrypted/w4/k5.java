package w4;

/* JADX INFO: loaded from: classes.dex */
public final class k5 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j5 f9942b;

    public k5(j5 j5Var, String str) {
        this.f9942b = j5Var;
        this.f9941a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f9942b.e().f10082f.c(th, this.f9941a);
    }
}
