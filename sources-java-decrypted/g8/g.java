package g8;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4710v;

    @Override // g8.b, m8.t
    public final long C(m8.e eVar, long j5) {
        v4.d.m(eVar, "sink");
        if (!(j5 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
        }
        if (!(!this.f4696t)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.f4710v) {
            return -1L;
        }
        long jC = super.C(eVar, j5);
        if (jC != -1) {
            return jC;
        }
        this.f4710v = true;
        a();
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4696t) {
            return;
        }
        if (!this.f4710v) {
            a();
        }
        this.f4696t = true;
    }
}
