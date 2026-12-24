package f6;

/* JADX INFO: loaded from: classes.dex */
public final class p implements k6.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f4398c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f4399a = f4398c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile k6.a f4400b;

    public p(k6.a aVar) {
        this.f4400b = aVar;
    }

    @Override // k6.a
    public final Object get() {
        Object obj = this.f4399a;
        Object obj2 = f4398c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f4399a;
                    if (obj == obj2) {
                        obj = this.f4400b.get();
                        this.f4399a = obj;
                        this.f4400b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
