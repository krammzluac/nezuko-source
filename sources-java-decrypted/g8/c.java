package g8;

import m8.i;
import m8.s;
import m8.v;

/* JADX INFO: loaded from: classes.dex */
public final class c implements s {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i f4698s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4699t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ h f4700u;

    public c(h hVar) {
        this.f4700u = hVar;
        this.f4698s = new i(hVar.f4717g.c());
    }

    @Override // m8.s
    public final v c() {
        return this.f4698s;
    }

    @Override // m8.s, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f4699t) {
            return;
        }
        this.f4699t = true;
        this.f4700u.f4717g.x("0\r\n\r\n");
        h hVar = this.f4700u;
        i iVar = this.f4698s;
        hVar.getClass();
        v vVar = iVar.f6567e;
        iVar.f6567e = v.f6598d;
        vVar.a();
        vVar.b();
        this.f4700u.f4711a = 3;
    }

    @Override // m8.s, java.io.Flushable
    public final synchronized void flush() {
        if (this.f4699t) {
            return;
        }
        this.f4700u.f4717g.flush();
    }

    @Override // m8.s
    public final void u(m8.e eVar, long j5) {
        v4.d.m(eVar, "source");
        if (!(!this.f4699t)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j5 == 0) {
            return;
        }
        h hVar = this.f4700u;
        hVar.f4717g.h(j5);
        m8.f fVar = hVar.f4717g;
        fVar.x("\r\n");
        fVar.u(eVar, j5);
        fVar.x("\r\n");
    }
}
