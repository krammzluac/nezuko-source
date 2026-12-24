package m8;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class k implements t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6573s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6574t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final g f6575u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Inflater f6576v;

    public k(o oVar, Inflater inflater) {
        this.f6575u = oVar;
        this.f6576v = inflater;
    }

    @Override // m8.t
    public final long C(e eVar, long j5) throws IOException {
        long j9;
        v4.d.m(eVar, "sink");
        while (j5 >= 0) {
            if (!(!this.f6574t)) {
                throw new IllegalStateException("closed".toString());
            }
            g gVar = this.f6575u;
            Inflater inflater = this.f6576v;
            if (j5 == 0) {
                j9 = 0;
            } else {
                try {
                    p pVarQ = eVar.q(1);
                    int iMin = (int) Math.min(j5, 8192 - pVarQ.f6588c);
                    if (inflater.needsInput() && !gVar.A()) {
                        p pVar = gVar.z().f6561s;
                        v4.d.j(pVar);
                        int i9 = pVar.f6588c;
                        int i10 = pVar.f6587b;
                        int i11 = i9 - i10;
                        this.f6573s = i11;
                        inflater.setInput(pVar.f6586a, i10, i11);
                    }
                    int iInflate = inflater.inflate(pVarQ.f6586a, pVarQ.f6588c, iMin);
                    int i12 = this.f6573s;
                    if (i12 != 0) {
                        int remaining = i12 - inflater.getRemaining();
                        this.f6573s -= remaining;
                        gVar.l(remaining);
                    }
                    if (iInflate > 0) {
                        pVarQ.f6588c += iInflate;
                        j9 = iInflate;
                        eVar.f6562t += j9;
                    } else {
                        if (pVarQ.f6587b == pVarQ.f6588c) {
                            eVar.f6561s = pVarQ.a();
                            q.a(pVarQ);
                        }
                        j9 = 0;
                    }
                } catch (DataFormatException e9) {
                    throw new IOException(e9);
                }
            }
            if (j9 > 0) {
                return j9;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
            if (gVar.A()) {
                throw new EOFException("source exhausted prematurely");
            }
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
    }

    @Override // m8.t
    public final v c() {
        return this.f6575u.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f6574t) {
            return;
        }
        this.f6576v.end();
        this.f6574t = true;
        this.f6575u.close();
    }
}
