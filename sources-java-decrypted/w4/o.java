package w4;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile com.google.android.gms.internal.measurement.r0 f10032d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x5 f10033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j.j f10034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f10035c;

    public o(x5 x5Var) {
        q4.a.v(x5Var);
        this.f10033a = x5Var;
        this.f10034b = new j.j(this, 11, x5Var);
    }

    public final void a() {
        this.f10035c = 0L;
        d().removeCallbacks(this.f10034b);
    }

    public final void b(long j5) {
        a();
        if (j5 >= 0) {
            ((p4.b) this.f10033a.g()).getClass();
            this.f10035c = System.currentTimeMillis();
            if (d().postDelayed(this.f10034b, j5)) {
                return;
            }
            this.f10033a.e().f10082f.c(Long.valueOf(j5), "Failed to schedule delayed post. time");
        }
    }

    public abstract void c();

    public final Handler d() {
        com.google.android.gms.internal.measurement.r0 r0Var;
        if (f10032d != null) {
            return f10032d;
        }
        synchronized (o.class) {
            try {
                if (f10032d == null) {
                    f10032d = new com.google.android.gms.internal.measurement.r0(this.f10033a.b().getMainLooper());
                }
                r0Var = f10032d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return r0Var;
    }
}
