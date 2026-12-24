package d4;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f3979b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3980a = new b();

    public static a a() {
        if (f3979b == null) {
            synchronized (a.class) {
                try {
                    if (f3979b == null) {
                        f3979b = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f3979b;
    }
}
