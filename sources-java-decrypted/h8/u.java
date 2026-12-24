package h8;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Closeable {
    public static final f0 T;
    public final d8.c A;
    public final d8.c B;
    public final d8.c C;
    public final j6.d D;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;
    public final f0 J;
    public f0 K;
    public long L;
    public long M;
    public long N;
    public long O;
    public final Socket P;
    public final b0 Q;
    public final p R;
    public final LinkedHashSet S;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f4970s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final k f4971t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final LinkedHashMap f4972u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f4973v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4974w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4975x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4976y;
    public final d8.f z;

    static {
        f0 f0Var = new f0();
        f0Var.c(7, 65535);
        f0Var.c(5, 16384);
        T = f0Var;
    }

    public u(i iVar) {
        boolean z = iVar.f4941h;
        this.f4970s = z;
        this.f4971t = iVar.f4938e;
        this.f4972u = new LinkedHashMap();
        String str = iVar.f4935b;
        if (str == null) {
            v4.d.q0("connectionName");
            throw null;
        }
        this.f4973v = str;
        this.f4975x = z ? 3 : 2;
        d8.f fVar = iVar.f4942i;
        this.z = fVar;
        d8.c cVarF = fVar.f();
        this.A = cVarF;
        this.B = fVar.f();
        this.C = fVar.f();
        this.D = iVar.f4939f;
        f0 f0Var = new f0();
        if (z) {
            f0Var.c(7, 16777216);
        }
        this.J = f0Var;
        f0 f0Var2 = T;
        this.K = f0Var2;
        this.O = f0Var2.a();
        Socket socket = iVar.f4934a;
        if (socket == null) {
            v4.d.q0("socket");
            throw null;
        }
        this.P = socket;
        m8.f fVar2 = iVar.f4937d;
        if (fVar2 == null) {
            v4.d.q0("sink");
            throw null;
        }
        this.Q = new b0(fVar2, z);
        m8.g gVar = iVar.f4936c;
        if (gVar == null) {
            v4.d.q0("source");
            throw null;
        }
        this.R = new p(this, new x(gVar, z));
        this.S = new LinkedHashSet();
        int i9 = iVar.f4940g;
        if (i9 != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(i9);
            cVarF.c(new h(str.concat(" ping"), this, nanos), nanos);
        }
    }

    public final void G(long j5, int i9) {
        this.A.c(new t(this.f4973v + '[' + i9 + "] windowUpdate", this, i9, j5), 0L);
    }

    public final void a(b bVar, b bVar2, IOException iOException) {
        int i9;
        a0[] a0VarArr;
        byte[] bArr = b8.c.f2346a;
        try {
            k(bVar);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (!this.f4972u.isEmpty()) {
                    Object[] array = this.f4972u.values().toArray(new a0[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    a0VarArr = (a0[]) array;
                    this.f4972u.clear();
                } else {
                    a0VarArr = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (a0VarArr != null) {
            for (a0 a0Var : a0VarArr) {
                try {
                    a0Var.c(bVar2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.Q.close();
        } catch (IOException unused3) {
        }
        try {
            this.P.close();
        } catch (IOException unused4) {
        }
        this.A.e();
        this.B.e();
        this.C.e();
    }

    public final void b(IOException iOException) {
        b bVar = b.f4877u;
        a(bVar, bVar, iOException);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(b.f4876t, b.f4881y, null);
    }

    public final synchronized a0 e(int i9) {
        return (a0) this.f4972u.get(Integer.valueOf(i9));
    }

    public final synchronized boolean f(long j5) {
        if (this.f4976y) {
            return false;
        }
        return this.H >= this.G || j5 < this.I;
    }

    public final void flush() {
        this.Q.flush();
    }

    public final synchronized a0 g(int i9) {
        a0 a0Var;
        a0Var = (a0) this.f4972u.remove(Integer.valueOf(i9));
        notifyAll();
        return a0Var;
    }

    public final void k(b bVar) {
        synchronized (this.Q) {
            synchronized (this) {
                if (this.f4976y) {
                    return;
                }
                this.f4976y = true;
                this.Q.f(this.f4974w, bVar, b8.c.f2346a);
            }
        }
    }

    public final synchronized void q(long j5) {
        long j9 = this.L + j5;
        this.L = j9;
        long j10 = j9 - this.M;
        if (j10 >= this.J.a() / 2) {
            G(j10, 0);
            this.M += j10;
        }
    }

    public final void t(int i9, boolean z, m8.e eVar, long j5) {
        long j9;
        long j10;
        int iMin;
        long j11;
        if (j5 == 0) {
            this.Q.b(z, i9, eVar, 0);
            return;
        }
        while (j5 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j9 = this.N;
                            j10 = this.O;
                            if (j9 >= j10) {
                                if (!this.f4972u.containsKey(Integer.valueOf(i9))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j5, j10 - j9), this.Q.f4885t);
                j11 = iMin;
                this.N += j11;
            }
            j5 -= j11;
            this.Q.b(z && j5 == 0, i9, eVar, iMin);
        }
    }

    public final void y(int i9, b bVar) {
        this.A.c(new s(this.f4973v + '[' + i9 + "] writeSynReset", this, i9, bVar, 1), 0L);
    }
}
