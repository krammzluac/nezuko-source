package m8;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class n implements f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final e f6580s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6581t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final s f6582u;

    public n(s sVar) {
        v4.d.m(sVar, "sink");
        this.f6582u = sVar;
        this.f6580s = new e();
    }

    @Override // m8.f
    public final f B(int i9) {
        if (!(!this.f6581t)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f6580s.H(i9);
        a();
        return this;
    }

    public final f a() {
        if (!(!this.f6581t)) {
            throw new IllegalStateException("closed".toString());
        }
        e eVar = this.f6580s;
        long j5 = eVar.f6562t;
        if (j5 == 0) {
            j5 = 0;
        } else {
            p pVar = eVar.f6561s;
            v4.d.j(pVar);
            p pVar2 = pVar.f6592g;
            v4.d.j(pVar2);
            int i9 = pVar2.f6588c;
            if (i9 < 8192 && pVar2.f6590e) {
                j5 -= (long) (i9 - pVar2.f6587b);
            }
        }
        if (j5 > 0) {
            this.f6582u.u(eVar, j5);
        }
        return this;
    }

    public final f b(int i9, byte[] bArr, int i10) {
        v4.d.m(bArr, "source");
        if (!(!this.f6581t)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f6580s.t(i9, bArr, i10);
        a();
        return this;
    }

    @Override // m8.s
    public final v c() {
        return this.f6582u.c();
    }

    @Override // m8.s, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        s sVar = this.f6582u;
        if (this.f6581t) {
            return;
        }
        e eVar = this.f6580s;
        long j5 = eVar.f6562t;
        if (j5 > 0) {
            sVar.u(eVar, j5);
        }
        th = null;
        try {
            sVar.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f6581t = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // m8.f
    public final f d(byte[] bArr) {
        if (!(!this.f6581t)) {
            throw new IllegalStateException("closed".toString());
        }
        e eVar = this.f6580s;
        eVar.getClass();
        eVar.t(0, bArr, bArr.length);
        a();
        return this;
    }

    @Override // m8.f, m8.s, java.io.Flushable
    public final void flush() {
        if (!(!this.f6581t)) {
            throw new IllegalStateException("closed".toString());
        }
        e eVar = this.f6580s;
        long j5 = eVar.f6562t;
        s sVar = this.f6582u;
        if (j5 > 0) {
            sVar.u(eVar, j5);
        }
        sVar.flush();
    }

    @Override // m8.f
    public final f h(long j5) {
        if (!(!this.f6581t)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f6580s.I(j5);
        a();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f6581t;
    }

    @Override // m8.f
    public final f n(int i9) {
        if (!(!this.f6581t)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f6580s.K(i9);
        a();
        return this;
    }

    @Override // m8.f
    public final f o(h hVar) {
        v4.d.m(hVar, "byteString");
        if (!(!this.f6581t)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f6580s.y(hVar);
        a();
        return this;
    }

    @Override // m8.f
    public final f s(int i9) {
        if (!(!this.f6581t)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f6580s.J(i9);
        a();
        return this;
    }

    public final String toString() {
        return "buffer(" + this.f6582u + ')';
    }

    @Override // m8.s
    public final void u(e eVar, long j5) {
        v4.d.m(eVar, "source");
        if (!(!this.f6581t)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f6580s.u(eVar, j5);
        a();
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        v4.d.m(byteBuffer, "source");
        if (!(!this.f6581t)) {
            throw new IllegalStateException("closed".toString());
        }
        int iWrite = this.f6580s.write(byteBuffer);
        a();
        return iWrite;
    }

    @Override // m8.f
    public final f x(String str) {
        v4.d.m(str, "string");
        if (!(!this.f6581t)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f6580s.M(str);
        a();
        return this;
    }
}
