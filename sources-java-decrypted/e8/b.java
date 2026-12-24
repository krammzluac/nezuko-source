package e8;

import java.io.IOException;
import java.net.ProtocolException;
import m8.s;
import m8.v;

/* JADX INFO: loaded from: classes.dex */
public final class b implements s {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final s f4218s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4219t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f4220u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4221v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f4222w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ d f4223x;

    public b(d dVar, s sVar, long j5) {
        v4.d.m(sVar, "delegate");
        this.f4223x = dVar;
        this.f4218s = sVar;
        this.f4222w = j5;
    }

    public final void a() {
        this.f4218s.close();
    }

    public final IOException b(IOException iOException) {
        if (this.f4219t) {
            return iOException;
        }
        this.f4219t = true;
        return this.f4223x.a(false, true, iOException);
    }

    @Override // m8.s
    public final v c() {
        return this.f4218s.c();
    }

    @Override // m8.s, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f4221v) {
            return;
        }
        this.f4221v = true;
        long j5 = this.f4222w;
        if (j5 != -1 && this.f4220u != j5) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            a();
            b(null);
        } catch (IOException e9) {
            throw b(e9);
        }
    }

    public final void e() {
        this.f4218s.flush();
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        return b.class.getSimpleName() + '(' + this.f4218s + ')';
    }

    @Override // m8.s, java.io.Flushable
    public final void flush() throws IOException {
        try {
            e();
        } catch (IOException e9) {
            throw b(e9);
        }
    }

    @Override // m8.s
    public final void u(m8.e eVar, long j5) throws IOException {
        v4.d.m(eVar, "source");
        if (!(!this.f4221v)) {
            throw new IllegalStateException("closed".toString());
        }
        long j9 = this.f4222w;
        if (j9 == -1 || this.f4220u + j5 <= j9) {
            try {
                this.f4218s.u(eVar, j5);
                this.f4220u += j5;
                return;
            } catch (IOException e9) {
                throw b(e9);
            }
        }
        throw new ProtocolException("expected " + j9 + " bytes but received " + (this.f4220u + j5));
    }
}
