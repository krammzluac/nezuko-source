package h8;

import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes.dex */
public final class y implements m8.s {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final m8.e f4996s = new m8.e();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4997t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f4998u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ a0 f4999v;

    public y(a0 a0Var, boolean z) {
        this.f4999v = a0Var;
        this.f4998u = z;
    }

    public final void a(boolean z) throws InterruptedIOException {
        long jMin;
        boolean z8;
        synchronized (this.f4999v) {
            this.f4999v.f4871j.h();
            while (true) {
                try {
                    a0 a0Var = this.f4999v;
                    if (a0Var.f4864c < a0Var.f4865d || this.f4998u || this.f4997t || a0Var.f() != null) {
                        break;
                    } else {
                        this.f4999v.l();
                    }
                } catch (Throwable th) {
                    this.f4999v.f4871j.l();
                    throw th;
                }
            }
            this.f4999v.f4871j.l();
            this.f4999v.b();
            a0 a0Var2 = this.f4999v;
            jMin = Math.min(a0Var2.f4865d - a0Var2.f4864c, this.f4996s.f6562t);
            a0 a0Var3 = this.f4999v;
            a0Var3.f4864c += jMin;
            z8 = z && jMin == this.f4996s.f6562t && a0Var3.f() == null;
        }
        this.f4999v.f4871j.h();
        try {
            a0 a0Var4 = this.f4999v;
            a0Var4.f4875n.t(a0Var4.f4874m, z8, this.f4996s, jMin);
        } finally {
            this.f4999v.f4871j.l();
        }
    }

    @Override // m8.s
    public final m8.v c() {
        return this.f4999v.f4871j;
    }

    @Override // m8.s, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedIOException {
        a0 a0Var = this.f4999v;
        byte[] bArr = b8.c.f2346a;
        synchronized (a0Var) {
            if (this.f4997t) {
                return;
            }
            boolean z = this.f4999v.f() == null;
            a0 a0Var2 = this.f4999v;
            if (!a0Var2.f4869h.f4998u) {
                if (this.f4996s.f6562t > 0) {
                    while (this.f4996s.f6562t > 0) {
                        a(true);
                    }
                } else if (z) {
                    a0Var2.f4875n.t(a0Var2.f4874m, true, null, 0L);
                }
            }
            synchronized (this.f4999v) {
                this.f4997t = true;
            }
            this.f4999v.f4875n.flush();
            this.f4999v.a();
        }
    }

    @Override // m8.s, java.io.Flushable
    public final void flush() throws InterruptedIOException {
        a0 a0Var = this.f4999v;
        byte[] bArr = b8.c.f2346a;
        synchronized (a0Var) {
            this.f4999v.b();
        }
        while (this.f4996s.f6562t > 0) {
            a(false);
            this.f4999v.f4875n.flush();
        }
    }

    @Override // m8.s
    public final void u(m8.e eVar, long j5) throws InterruptedIOException {
        v4.d.m(eVar, "source");
        byte[] bArr = b8.c.f2346a;
        m8.e eVar2 = this.f4996s;
        eVar2.u(eVar, j5);
        while (eVar2.f6562t >= 16384) {
            a(false);
        }
    }
}
