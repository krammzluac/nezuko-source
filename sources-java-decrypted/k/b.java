package k;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i8.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile b f5734g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f5735f = new e();

    public static b b0() {
        if (f5734g != null) {
            return f5734g;
        }
        synchronized (b.class) {
            try {
                if (f5734g == null) {
                    f5734g = new b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f5734g;
    }
}
