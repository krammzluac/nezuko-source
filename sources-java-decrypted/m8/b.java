package m8;

import java.io.IOException;
import java.io.OutputStream;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class b implements s {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6549s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f6550t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f6551u;

    public b(e8.h hVar, b bVar) {
        this.f6550t = hVar;
        this.f6551u = bVar;
    }

    @Override // m8.s
    public final v c() {
        switch (this.f6549s) {
            case 0:
                return (d) this.f6550t;
            default:
                return (v) this.f6551u;
        }
    }

    @Override // m8.s, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i9 = this.f6549s;
        Object obj = this.f6550t;
        switch (i9) {
            case 0:
                d dVar = (d) obj;
                dVar.h();
                try {
                    try {
                        ((s) this.f6551u).close();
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
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // m8.s, java.io.Flushable
    public final void flush() throws IOException {
        int i9 = this.f6549s;
        Object obj = this.f6550t;
        switch (i9) {
            case 0:
                d dVar = (d) obj;
                dVar.h();
                try {
                    try {
                        ((s) this.f6551u).flush();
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
                ((OutputStream) obj).flush();
                return;
        }
    }

    public final String toString() {
        switch (this.f6549s) {
            case 0:
                return "AsyncTimeout.sink(" + ((s) this.f6551u) + ')';
            default:
                return "sink(" + ((OutputStream) this.f6550t) + ')';
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0098 A[LOOP:1: B:12:0x0062->B:25:0x0098, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x009a A[SYNTHETIC] */
    @Override // m8.s
    public final void u(e eVar, long j5) throws IOException {
        d dVar;
        int i9 = this.f6549s;
        Object obj = this.f6550t;
        Object obj2 = this.f6551u;
        switch (i9) {
            case 0:
                v4.d.m(eVar, "source");
                z.u(eVar.f6562t, 0L, j5);
                while (j5 > 0) {
                    p pVar = eVar.f6561s;
                    v4.d.j(pVar);
                    long j9 = 0;
                    try {
                        try {
                            while (j9 < 65536) {
                                j9 += (long) (pVar.f6588c - pVar.f6587b);
                                if (j9 >= j5) {
                                    j9 = j5;
                                    dVar = (d) obj;
                                    dVar.h();
                                    ((s) obj2).u(eVar, j9);
                                    if (!dVar.i()) {
                                        throw dVar.j(null);
                                    }
                                    j5 -= j9;
                                } else {
                                    pVar = pVar.f6591f;
                                    v4.d.j(pVar);
                                }
                            }
                            ((s) obj2).u(eVar, j9);
                            if (!dVar.i()) {
                                throw dVar.j(null);
                            }
                            j5 -= j9;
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
                    dVar = (d) obj;
                    dVar.h();
                }
                return;
            default:
                v4.d.m(eVar, "source");
                z.u(eVar.f6562t, 0L, j5);
                while (j5 > 0) {
                    ((v) obj2).f();
                    p pVar2 = eVar.f6561s;
                    v4.d.j(pVar2);
                    int iMin = (int) Math.min(j5, pVar2.f6588c - pVar2.f6587b);
                    ((OutputStream) obj).write(pVar2.f6586a, pVar2.f6587b, iMin);
                    int i10 = pVar2.f6587b + iMin;
                    pVar2.f6587b = i10;
                    long j10 = iMin;
                    j5 -= j10;
                    eVar.f6562t -= j10;
                    if (i10 == pVar2.f6588c) {
                        eVar.f6561s = pVar2.a();
                        q.a(pVar2);
                    }
                }
                return;
        }
    }

    public b(OutputStream outputStream, e8.h hVar) {
        this.f6550t = outputStream;
        this.f6551u = hVar;
    }
}
