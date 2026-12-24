package m8;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c implements t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6552s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f6553t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f6554u;

    public c(e8.h hVar, c cVar) {
        this.f6553t = hVar;
        this.f6554u = cVar;
    }

    @Override // m8.t
    public final long C(e eVar, long j5) throws IOException {
        int i9 = this.f6552s;
        Object obj = this.f6553t;
        Object obj2 = this.f6554u;
        switch (i9) {
            case 0:
                v4.d.m(eVar, "sink");
                d dVar = (d) obj;
                dVar.h();
                try {
                    try {
                        long jC = ((t) obj2).C(eVar, j5);
                        if (dVar.i()) {
                            throw dVar.j(null);
                        }
                        return jC;
                    } catch (IOException e9) {
                        if (dVar.i()) {
                            throw dVar.j(e9);
                        }
                        throw e9;
                    }
                } catch (Throwable th) {
                    dVar.i();
                    throw th;
                }
            default:
                v4.d.m(eVar, "sink");
                if (j5 == 0) {
                    return 0L;
                }
                if (j5 < 0) {
                    throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
                }
                try {
                    ((v) obj2).f();
                    p pVarQ = eVar.q(1);
                    int i10 = ((InputStream) obj).read(pVarQ.f6586a, pVarQ.f6588c, (int) Math.min(j5, 8192 - pVarQ.f6588c));
                    if (i10 == -1) {
                        if (pVarQ.f6587b == pVarQ.f6588c) {
                            eVar.f6561s = pVarQ.a();
                            q.a(pVarQ);
                        }
                        return -1L;
                    }
                    pVarQ.f6588c += i10;
                    long j9 = i10;
                    eVar.f6562t += j9;
                    return j9;
                } catch (AssertionError e10) {
                    if (j7.v.l(e10)) {
                        throw new IOException(e10);
                    }
                    throw e10;
                }
        }
    }

    @Override // m8.t
    public final v c() {
        switch (this.f6552s) {
            case 0:
                return (d) this.f6553t;
            default:
                return (v) this.f6554u;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i9 = this.f6552s;
        Object obj = this.f6553t;
        switch (i9) {
            case 0:
                d dVar = (d) obj;
                dVar.h();
                try {
                    try {
                        ((t) this.f6554u).close();
                        if (dVar.i()) {
                            throw dVar.j(null);
                        }
                        return;
                    } catch (IOException e9) {
                        if (!dVar.i()) {
                            throw e9;
                        }
                        throw dVar.j(e9);
                    }
                } catch (Throwable th) {
                    dVar.i();
                    throw th;
                }
            default:
                ((InputStream) obj).close();
                return;
        }
    }

    public final String toString() {
        switch (this.f6552s) {
            case 0:
                return "AsyncTimeout.source(" + ((t) this.f6554u) + ')';
            default:
                return "source(" + ((InputStream) this.f6553t) + ')';
        }
    }

    public c(InputStream inputStream, v vVar) {
        this.f6553t = inputStream;
        this.f6554u = vVar;
    }
}
