package x1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f10544d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f10546b;

    static {
        if (h.f10561v) {
            f10544d = null;
            f10543c = null;
        } else {
            f10544d = new a(null, false);
            f10543c = new a(null, true);
        }
    }

    public a(Throwable th, boolean z) {
        this.f10545a = z;
        this.f10546b = th;
    }
}
