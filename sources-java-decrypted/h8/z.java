package h8;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class z implements m8.t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final m8.e f5000s = new m8.e();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final m8.e f5001t = new m8.e();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5002u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f5003v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5004w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ a0 f5005x;

    public z(a0 a0Var, long j5, boolean z) {
        this.f5005x = a0Var;
        this.f5003v = j5;
        this.f5004w = z;
    }

    @Override // m8.t
    public final long C(m8.e eVar, long j5) throws Throwable {
        Throwable g0Var;
        boolean z;
        long jC;
        v4.d.m(eVar, "sink");
        long j9 = 0;
        if (j5 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
        }
        while (true) {
            synchronized (this.f5005x) {
                this.f5005x.f4870i.h();
                try {
                    if (this.f5005x.f() != null) {
                        g0Var = this.f5005x.f4873l;
                        if (g0Var == null) {
                            b bVarF = this.f5005x.f();
                            v4.d.j(bVarF);
                            g0Var = new g0(bVarF);
                        }
                    } else {
                        g0Var = null;
                    }
                    if (this.f5002u) {
                        throw new IOException("stream closed");
                    }
                    m8.e eVar2 = this.f5001t;
                    long j10 = eVar2.f6562t;
                    z = false;
                    if (j10 > j9) {
                        jC = eVar2.C(eVar, Math.min(j5, j10));
                        a0 a0Var = this.f5005x;
                        long j11 = a0Var.f4862a + jC;
                        a0Var.f4862a = j11;
                        long j12 = j11 - a0Var.f4863b;
                        if (g0Var == null && j12 >= a0Var.f4875n.J.a() / 2) {
                            a0 a0Var2 = this.f5005x;
                            a0Var2.f4875n.G(j12, a0Var2.f4874m);
                            a0 a0Var3 = this.f5005x;
                            a0Var3.f4863b = a0Var3.f4862a;
                        }
                    } else {
                        if (!this.f5004w && g0Var == null) {
                            this.f5005x.l();
                            z = true;
                        }
                        jC = -1;
                    }
                    this.f5005x.f4870i.l();
                } catch (Throwable th) {
                    this.f5005x.f4870i.l();
                    throw th;
                }
            }
            if (!z) {
                if (jC != -1) {
                    a(jC);
                    return jC;
                }
                if (g0Var == null) {
                    return -1L;
                }
                throw g0Var;
            }
            j9 = 0;
        }
    }

    public final void a(long j5) {
        byte[] bArr = b8.c.f2346a;
        this.f5005x.f4875n.q(j5);
    }

    @Override // m8.t
    public final m8.v c() {
        return this.f5005x.f4870i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j5;
        synchronized (this.f5005x) {
            this.f5002u = true;
            m8.e eVar = this.f5001t;
            j5 = eVar.f6562t;
            eVar.l(j5);
            a0 a0Var = this.f5005x;
            if (a0Var == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
            }
            a0Var.notifyAll();
        }
        if (j5 > 0) {
            a(j5);
        }
        this.f5005x.a();
    }
}
