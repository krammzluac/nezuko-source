package m8;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class o implements g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final e f6583s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6584t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final t f6585u;

    public o(t tVar) {
        v4.d.m(tVar, "source");
        this.f6585u = tVar;
        this.f6583s = new e();
    }

    @Override // m8.g
    public final boolean A() {
        if (!(!this.f6584t)) {
            throw new IllegalStateException("closed".toString());
        }
        e eVar = this.f6583s;
        if (eVar.A()) {
            if (this.f6585u.C(eVar, 8192) == -1) {
                return true;
            }
        }
        return false;
    }

    @Override // m8.t
    public final long C(e eVar, long j5) {
        v4.d.m(eVar, "sink");
        if (!(j5 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
        }
        if (!(true ^ this.f6584t)) {
            throw new IllegalStateException("closed".toString());
        }
        e eVar2 = this.f6583s;
        if (eVar2.f6562t == 0) {
            if (this.f6585u.C(eVar2, 8192) == -1) {
                return -1L;
            }
        }
        return eVar2.C(eVar, Math.min(j5, eVar2.f6562t));
    }

    @Override // m8.g
    public final long D() throws EOFException {
        e eVar;
        w(1L);
        int i9 = 0;
        while (true) {
            int i10 = i9 + 1;
            boolean zE = e(i10);
            eVar = this.f6583s;
            if (!zE) {
                break;
            }
            byte b9 = eVar.b(i9);
            if ((b9 < ((byte) 48) || b9 > ((byte) 57)) && ((b9 < ((byte) 97) || b9 > ((byte) 102)) && (b9 < ((byte) 65) || b9 > ((byte) 70)))) {
                if (i9 != 0) {
                    break;
                }
                v4.d.q(16);
                v4.d.q(16);
                String string = Integer.toString(b9, 16);
                v4.d.l(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i9 = i10;
        }
        return eVar.D();
    }

    @Override // m8.g
    public final String E(Charset charset) {
        e eVar = this.f6583s;
        eVar.G(this.f6585u);
        return eVar.g(eVar.f6562t, charset);
    }

    @Override // m8.g
    public final byte F() {
        w(1L);
        return this.f6583s.F();
    }

    public final long a(byte b9, long j5, long j9) {
        if (!(!this.f6584t)) {
            throw new IllegalStateException("closed".toString());
        }
        long jMax = 0;
        if (j9 < 0) {
            throw new IllegalArgumentException(("fromIndex=0 toIndex=" + j9).toString());
        }
        while (jMax < j9) {
            long jE = this.f6583s.e(b9, jMax, j9);
            if (jE != -1) {
                return jE;
            }
            e eVar = this.f6583s;
            long j10 = eVar.f6562t;
            if (j10 >= j9) {
                return -1L;
            }
            if (this.f6585u.C(eVar, 8192) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j10);
        }
        return -1L;
    }

    public final int b() throws EOFException {
        w(4L);
        int iR = this.f6583s.r();
        return ((iR & 255) << 24) | (((-16777216) & iR) >>> 24) | ((16711680 & iR) >>> 8) | ((65280 & iR) << 8);
    }

    @Override // m8.t
    public final v c() {
        return this.f6585u.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.f6584t) {
            return;
        }
        this.f6584t = true;
        this.f6585u.close();
        e eVar = this.f6583s;
        eVar.l(eVar.f6562t);
    }

    public final boolean e(long j5) {
        e eVar;
        if (!(j5 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
        }
        if (!(!this.f6584t)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            eVar = this.f6583s;
            if (eVar.f6562t >= j5) {
                return true;
            }
        } while (this.f6585u.C(eVar, 8192) != -1);
        return false;
    }

    @Override // m8.g
    public final h i(long j5) throws EOFException {
        w(j5);
        return this.f6583s.i(j5);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f6584t;
    }

    @Override // m8.g
    public final String j(long j5) throws EOFException {
        if (j5 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j5).toString());
        }
        long j9 = j5 == Long.MAX_VALUE ? Long.MAX_VALUE : j5 + 1;
        byte b9 = (byte) 10;
        long jA = a(b9, 0L, j9);
        e eVar = this.f6583s;
        if (jA != -1) {
            return n8.a.a(eVar, jA);
        }
        if (j9 < Long.MAX_VALUE && e(j9) && eVar.b(j9 - 1) == ((byte) 13) && e(1 + j9) && eVar.b(j9) == b9) {
            return n8.a.a(eVar, j9);
        }
        e eVar2 = new e();
        eVar.a(eVar2, 0L, Math.min(32, eVar.f6562t));
        throw new EOFException("\\n not found: limit=" + Math.min(eVar.f6562t, j5) + " content=" + eVar2.i(eVar2.f6562t).c() + "…");
    }

    @Override // m8.g
    public final void l(long j5) throws EOFException {
        if (!(!this.f6584t)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j5 > 0) {
            e eVar = this.f6583s;
            if (eVar.f6562t == 0) {
                if (this.f6585u.C(eVar, 8192) == -1) {
                    throw new EOFException();
                }
            }
            long jMin = Math.min(j5, eVar.f6562t);
            eVar.l(jMin);
            j5 -= jMin;
        }
    }

    @Override // m8.g
    public final short m() throws EOFException {
        w(2L);
        return this.f6583s.m();
    }

    @Override // m8.g
    public final int p(m mVar) throws EOFException {
        e eVar;
        v4.d.m(mVar, "options");
        if (!(!this.f6584t)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            eVar = this.f6583s;
            int iB = n8.a.b(eVar, mVar, true);
            if (iB != -2) {
                if (iB == -1) {
                    break;
                }
                eVar.l(mVar.f6578s[iB].b());
                return iB;
            }
        } while (this.f6585u.C(eVar, 8192) != -1);
        return -1;
    }

    @Override // m8.g
    public final int r() throws EOFException {
        w(4L);
        return this.f6583s.r();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        v4.d.m(byteBuffer, "sink");
        e eVar = this.f6583s;
        if (eVar.f6562t == 0) {
            if (this.f6585u.C(eVar, 8192) == -1) {
                return -1;
            }
        }
        return eVar.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.f6585u + ')';
    }

    @Override // m8.g
    public final String v() {
        return j(Long.MAX_VALUE);
    }

    @Override // m8.g
    public final void w(long j5) throws EOFException {
        if (!e(j5)) {
            throw new EOFException();
        }
    }

    @Override // m8.g
    public final e z() {
        return this.f6583s;
    }
}
