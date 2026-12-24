package h8;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Closeable {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Logger f4883y = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final m8.e f4884s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4885t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4886u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final e f4887v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final m8.f f4888w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f4889x;

    public b0(m8.f fVar, boolean z) {
        this.f4888w = fVar;
        this.f4889x = z;
        m8.e eVar = new m8.e();
        this.f4884s = eVar;
        this.f4885t = 16384;
        this.f4887v = new e(eVar);
    }

    public final void G(long j5, int i9) {
        while (j5 > 0) {
            long jMin = Math.min(this.f4885t, j5);
            j5 -= jMin;
            e(i9, (int) jMin, 9, j5 == 0 ? 4 : 0);
            this.f4888w.u(this.f4884s, jMin);
        }
    }

    public final synchronized void a(f0 f0Var) {
        try {
            v4.d.m(f0Var, "peerSettings");
            if (this.f4886u) {
                throw new IOException("closed");
            }
            int i9 = this.f4885t;
            int i10 = f0Var.f4925a;
            if ((i10 & 32) != 0) {
                i9 = f0Var.f4926b[5];
            }
            this.f4885t = i9;
            if (((i10 & 2) != 0 ? f0Var.f4926b[1] : -1) != -1) {
                e eVar = this.f4887v;
                int i11 = (i10 & 2) != 0 ? f0Var.f4926b[1] : -1;
                eVar.getClass();
                int iMin = Math.min(i11, 16384);
                int i12 = eVar.f4915c;
                if (i12 != iMin) {
                    if (iMin < i12) {
                        eVar.f4913a = Math.min(eVar.f4913a, iMin);
                    }
                    eVar.f4914b = true;
                    eVar.f4915c = iMin;
                    int i13 = eVar.f4919g;
                    if (iMin < i13) {
                        if (iMin == 0) {
                            z6.k.H(eVar.f4916d);
                            eVar.f4917e = eVar.f4916d.length - 1;
                            eVar.f4918f = 0;
                            eVar.f4919g = 0;
                        } else {
                            eVar.a(i13 - iMin);
                        }
                    }
                }
            }
            e(0, 0, 4, 1);
            this.f4888w.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(boolean z, int i9, m8.e eVar, int i10) {
        if (this.f4886u) {
            throw new IOException("closed");
        }
        e(i9, i10, 0, z ? 1 : 0);
        if (i10 > 0) {
            v4.d.j(eVar);
            this.f4888w.u(eVar, i10);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f4886u = true;
        this.f4888w.close();
    }

    public final void e(int i9, int i10, int i11, int i12) {
        Level level = Level.FINE;
        Logger logger = f4883y;
        if (logger.isLoggable(level)) {
            logger.fine(g.a(false, i9, i10, i11, i12));
        }
        if (i10 > this.f4885t) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f4885t + ": " + i10).toString());
        }
        if ((i9 & ((int) 2147483648L)) != 0) {
            throw new IllegalArgumentException(a2.a.k("reserved bit set: ", i9).toString());
        }
        byte[] bArr = b8.c.f2346a;
        m8.f fVar = this.f4888w;
        v4.d.m(fVar, "$this$writeMedium");
        fVar.B((i10 >>> 16) & 255);
        fVar.B((i10 >>> 8) & 255);
        fVar.B(i10 & 255);
        fVar.B(i11 & 255);
        fVar.B(i12 & 255);
        fVar.s(i9 & Integer.MAX_VALUE);
    }

    public final synchronized void f(int i9, b bVar, byte[] bArr) {
        try {
            if (this.f4886u) {
                throw new IOException("closed");
            }
            if (bVar.f4882s == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
            e(0, bArr.length + 8, 7, 0);
            this.f4888w.s(i9);
            this.f4888w.s(bVar.f4882s);
            if (!(bArr.length == 0)) {
                this.f4888w.d(bArr);
            }
            this.f4888w.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void flush() {
        if (this.f4886u) {
            throw new IOException("closed");
        }
        this.f4888w.flush();
    }

    public final synchronized void g(int i9, ArrayList arrayList, boolean z) {
        if (this.f4886u) {
            throw new IOException("closed");
        }
        this.f4887v.d(arrayList);
        long j5 = this.f4884s.f6562t;
        long jMin = Math.min(this.f4885t, j5);
        int i10 = j5 == jMin ? 4 : 0;
        if (z) {
            i10 |= 1;
        }
        e(i9, (int) jMin, 1, i10);
        this.f4888w.u(this.f4884s, jMin);
        if (j5 > jMin) {
            G(j5 - jMin, i9);
        }
    }

    public final synchronized void k(int i9, int i10, boolean z) {
        if (this.f4886u) {
            throw new IOException("closed");
        }
        e(0, 8, 6, z ? 1 : 0);
        this.f4888w.s(i9);
        this.f4888w.s(i10);
        this.f4888w.flush();
    }

    public final synchronized void q(int i9, b bVar) {
        v4.d.m(bVar, "errorCode");
        if (this.f4886u) {
            throw new IOException("closed");
        }
        if (bVar.f4882s == -1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        e(i9, 4, 3, 0);
        this.f4888w.s(bVar.f4882s);
        this.f4888w.flush();
    }

    public final synchronized void t(f0 f0Var) {
        int i9;
        try {
            v4.d.m(f0Var, "settings");
            if (this.f4886u) {
                throw new IOException("closed");
            }
            int i10 = 0;
            e(0, Integer.bitCount(f0Var.f4925a) * 6, 4, 0);
            while (i10 < 10) {
                if (((1 << i10) & f0Var.f4925a) != 0) {
                    if (i10 != 4) {
                        i9 = i10 != 7 ? i10 : 4;
                    } else {
                        i9 = 3;
                    }
                    this.f4888w.n(i9);
                    this.f4888w.s(f0Var.f4926b[i10]);
                }
                i10++;
            }
            this.f4888w.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void y(long j5, int i9) {
        if (this.f4886u) {
            throw new IOException("closed");
        }
        if (j5 == 0 || j5 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j5).toString());
        }
        e(i9, 4, 8, 0);
        this.f4888w.s((int) j5);
        this.f4888w.flush();
    }
}
