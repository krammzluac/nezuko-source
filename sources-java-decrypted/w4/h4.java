package w4;

/* JADX INFO: loaded from: classes.dex */
public final class h4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f9859g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f4 f9861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f9863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f9864e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f9865f = null;

    public h4(String str, Object obj, Object obj2, f4 f4Var) {
        this.f9860a = str;
        this.f9862c = obj;
        this.f9863d = obj2;
        this.f9861b = f4Var;
    }

    public final Object a(Object obj) {
        synchronized (this.f9864e) {
        }
        if (obj != null) {
            return obj;
        }
        if (i8.l.f5263w == null) {
            return this.f9862c;
        }
        synchronized (f9859g) {
            try {
                if (com.google.android.gms.internal.measurement.q0.f()) {
                    return this.f9865f == null ? this.f9862c : this.f9865f;
                }
                try {
                    for (h4 h4Var : y.f10307a) {
                        if (com.google.android.gms.internal.measurement.q0.f()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objB = null;
                        try {
                            f4 f4Var = h4Var.f9861b;
                            if (f4Var != null) {
                                objB = f4Var.b();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f9859g) {
                            h4Var.f9865f = objB;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                f4 f4Var2 = this.f9861b;
                if (f4Var2 == null) {
                    return this.f9862c;
                }
                try {
                    return f4Var2.b();
                } catch (IllegalStateException unused3) {
                    return this.f9862c;
                } catch (SecurityException unused4) {
                    return this.f9862c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
