package y7;

/* JADX INFO: loaded from: classes.dex */
public final class d extends g {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final d f10916v = new d(j.f10924c, j.f10925d, j.f10926e, j.f10922a);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // s7.u
    public final String toString() {
        return "Dispatchers.Default";
    }
}
