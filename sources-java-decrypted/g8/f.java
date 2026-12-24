package g8;

import m8.i;
import m8.s;
import m8.v;

/* JADX INFO: loaded from: classes.dex */
public final class f implements s {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i f4707s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4708t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ h f4709u;

    public f(h hVar) {
        this.f4709u = hVar;
        this.f4707s = new i(hVar.f4717g.c());
    }

    @Override // m8.s
    public final v c() {
        return this.f4707s;
    }

    @Override // m8.s, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4708t) {
            return;
        }
        this.f4708t = true;
        h hVar = this.f4709u;
        hVar.getClass();
        i iVar = this.f4707s;
        v vVar = iVar.f6567e;
        iVar.f6567e = v.f6598d;
        vVar.a();
        vVar.b();
        hVar.f4711a = 3;
    }

    @Override // m8.s, java.io.Flushable
    public final void flush() {
        if (this.f4708t) {
            return;
        }
        this.f4709u.f4717g.flush();
    }

    @Override // m8.s
    public final void u(m8.e eVar, long j5) {
        v4.d.m(eVar, "source");
        if (!(!this.f4708t)) {
            throw new IllegalStateException("closed".toString());
        }
        long j9 = eVar.f6562t;
        byte[] bArr = b8.c.f2346a;
        if (j5 < 0 || 0 > j9 || j9 < j5) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.f4709u.f4717g.u(eVar, j5);
    }
}
