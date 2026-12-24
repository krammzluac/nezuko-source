package n2;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f6679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6680c;

    public final void a(c cVar) {
        synchronized (this) {
            while (this.f6680c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f6679b == cVar) {
                return;
            }
            this.f6679b = cVar;
            if (this.f6678a) {
                cVar.n();
            }
        }
    }
}
