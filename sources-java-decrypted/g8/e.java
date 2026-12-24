package g8;

import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f4705v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ h f4706w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, long j5) {
        super(hVar);
        this.f4706w = hVar;
        this.f4705v = j5;
        if (j5 == 0) {
            a();
        }
    }

    @Override // g8.b, m8.t
    public final long C(m8.e eVar, long j5) throws ProtocolException {
        v4.d.m(eVar, "sink");
        if (!(j5 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
        }
        if (!(true ^ this.f4696t)) {
            throw new IllegalStateException("closed".toString());
        }
        long j9 = this.f4705v;
        if (j9 == 0) {
            return -1L;
        }
        long jC = super.C(eVar, Math.min(j9, j5));
        if (jC == -1) {
            this.f4706w.f4715e.l();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a();
            throw protocolException;
        }
        long j10 = this.f4705v - jC;
        this.f4705v = j10;
        if (j10 == 0) {
            a();
        }
        return jC;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4696t) {
            return;
        }
        if (this.f4705v != 0 && !b8.c.f(this, TimeUnit.MILLISECONDS)) {
            this.f4706w.f4715e.l();
            a();
        }
        this.f4696t = true;
    }
}
