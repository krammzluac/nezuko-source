package e8;

import java.io.IOException;
import java.net.ProtocolException;
import m8.t;
import m8.v;

/* JADX INFO: loaded from: classes.dex */
public final class c implements t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final t f4224s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f4225t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4226u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4227v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4228w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f4229x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ d f4230y;

    public c(d dVar, t tVar, long j5) {
        v4.d.m(tVar, "delegate");
        this.f4230y = dVar;
        this.f4224s = tVar;
        this.f4229x = j5;
        this.f4226u = true;
        if (j5 == 0) {
            b(null);
        }
    }

    @Override // m8.t
    public final long C(m8.e eVar, long j5) throws IOException {
        v4.d.m(eVar, "sink");
        if (!(!this.f4228w)) {
            throw new IllegalStateException("closed".toString());
        }
        try {
            long jC = this.f4224s.C(eVar, j5);
            if (this.f4226u) {
                this.f4226u = false;
                d dVar = this.f4230y;
                a8.m mVar = dVar.f4234d;
                i iVar = dVar.f4233c;
                mVar.getClass();
                v4.d.m(iVar, "call");
            }
            if (jC == -1) {
                b(null);
                return -1L;
            }
            long j9 = this.f4225t + jC;
            long j10 = this.f4229x;
            if (j10 == -1 || j9 <= j10) {
                this.f4225t = j9;
                if (j9 == j10) {
                    b(null);
                }
                return jC;
            }
            throw new ProtocolException("expected " + j10 + " bytes but received " + j9);
        } catch (IOException e9) {
            throw b(e9);
        }
    }

    public final void a() throws IOException {
        this.f4224s.close();
    }

    public final IOException b(IOException iOException) {
        if (this.f4227v) {
            return iOException;
        }
        this.f4227v = true;
        d dVar = this.f4230y;
        if (iOException == null && this.f4226u) {
            this.f4226u = false;
            dVar.f4234d.getClass();
            v4.d.m(dVar.f4233c, "call");
        }
        return dVar.a(true, false, iOException);
    }

    @Override // m8.t
    public final v c() {
        return this.f4224s.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f4228w) {
            return;
        }
        this.f4228w = true;
        try {
            a();
            b(null);
        } catch (IOException e9) {
            throw b(e9);
        }
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        return c.class.getSimpleName() + '(' + this.f4224s + ')';
    }
}
