package h8;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f4866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z f4868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y f4869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e8.h f4870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e8.h f4871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f4872k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public IOException f4873l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f4874m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final u f4875n;

    public a0(int i9, u uVar, boolean z, boolean z8, a8.p pVar) {
        v4.d.m(uVar, "connection");
        this.f4874m = i9;
        this.f4875n = uVar;
        this.f4865d = uVar.K.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f4866e = arrayDeque;
        this.f4868g = new z(this, uVar.J.a(), z8);
        this.f4869h = new y(this, z);
        this.f4870i = new e8.h(1, this);
        this.f4871j = new e8.h(1, this);
        if (pVar == null) {
            if (!h()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else {
            if (!(!h())) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            }
            arrayDeque.add(pVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001b  */
    public final void a() {
        boolean z;
        boolean zI;
        byte[] bArr = b8.c.f2346a;
        synchronized (this) {
            try {
                z zVar = this.f4868g;
                if (zVar.f5004w || !zVar.f5002u) {
                    z = false;
                } else {
                    y yVar = this.f4869h;
                    if (yVar.f4998u || yVar.f4997t) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zI = i();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(b.f4881y, null);
        } else {
            if (zI) {
                return;
            }
            this.f4875n.g(this.f4874m);
        }
    }

    public final void b() throws IOException {
        y yVar = this.f4869h;
        if (yVar.f4997t) {
            throw new IOException("stream closed");
        }
        if (yVar.f4998u) {
            throw new IOException("stream finished");
        }
        if (this.f4872k != null) {
            IOException iOException = this.f4873l;
            if (iOException != null) {
                throw iOException;
            }
            b bVar = this.f4872k;
            v4.d.j(bVar);
            throw new g0(bVar);
        }
    }

    public final void c(b bVar, IOException iOException) {
        if (d(bVar, iOException)) {
            u uVar = this.f4875n;
            uVar.getClass();
            uVar.Q.q(this.f4874m, bVar);
        }
    }

    public final boolean d(b bVar, IOException iOException) {
        byte[] bArr = b8.c.f2346a;
        synchronized (this) {
            if (this.f4872k != null) {
                return false;
            }
            if (this.f4868g.f5004w && this.f4869h.f4998u) {
                return false;
            }
            this.f4872k = bVar;
            this.f4873l = iOException;
            notifyAll();
            this.f4875n.g(this.f4874m);
            return true;
        }
    }

    public final void e(b bVar) {
        if (d(bVar, null)) {
            this.f4875n.y(this.f4874m, bVar);
        }
    }

    public final synchronized b f() {
        return this.f4872k;
    }

    public final y g() {
        synchronized (this) {
            if (!this.f4867f && !h()) {
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
        }
        return this.f4869h;
    }

    public final boolean h() {
        return this.f4875n.f4970s == ((this.f4874m & 1) == 1);
    }

    public final synchronized boolean i() {
        if (this.f4872k != null) {
            return false;
        }
        z zVar = this.f4868g;
        if (zVar.f5004w || zVar.f5002u) {
            y yVar = this.f4869h;
            if ((yVar.f4998u || yVar.f4997t) && this.f4867f) {
                return false;
            }
        }
        return true;
    }

    public final void j(a8.p pVar, boolean z) {
        boolean zI;
        v4.d.m(pVar, "headers");
        byte[] bArr = b8.c.f2346a;
        synchronized (this) {
            try {
                if (this.f4867f && z) {
                    this.f4868g.getClass();
                } else {
                    this.f4867f = true;
                    this.f4866e.add(pVar);
                }
                if (z) {
                    this.f4868g.f5004w = true;
                }
                zI = i();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zI) {
            return;
        }
        this.f4875n.g(this.f4874m);
    }

    public final synchronized void k(b bVar) {
        if (this.f4872k == null) {
            this.f4872k = bVar;
            notifyAll();
        }
    }

    public final void l() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
