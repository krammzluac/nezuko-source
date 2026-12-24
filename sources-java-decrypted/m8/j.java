package m8;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class j implements t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte f6568s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final o f6569t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Inflater f6570u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final k f6571v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final CRC32 f6572w;

    public j(t tVar) {
        v4.d.m(tVar, "source");
        o oVar = new o(tVar);
        this.f6569t = oVar;
        Inflater inflater = new Inflater(true);
        this.f6570u = inflater;
        this.f6571v = new k(oVar, inflater);
        this.f6572w = new CRC32();
    }

    public static void a(int i9, int i10, String str) throws IOException {
        if (i10 == i9) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i10), Integer.valueOf(i9)}, 3));
        v4.d.l(str2, "java.lang.String.format(this, *args)");
        throw new IOException(str2);
    }

    @Override // m8.t
    public final long C(e eVar, long j5) throws IOException {
        o oVar;
        long j9;
        v4.d.m(eVar, "sink");
        if (j5 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
        }
        if (j5 == 0) {
            return 0L;
        }
        byte b9 = this.f6568s;
        CRC32 crc32 = this.f6572w;
        o oVar2 = this.f6569t;
        if (b9 == 0) {
            oVar2.w(10L);
            e eVar2 = oVar2.f6583s;
            byte b10 = eVar2.b(3L);
            boolean z = ((b10 >> 1) & 1) == 1;
            if (z) {
                b(oVar2.f6583s, 0L, 10L);
            }
            a(8075, oVar2.m(), "ID1ID2");
            oVar2.l(8L);
            if (((b10 >> 2) & 1) == 1) {
                oVar2.w(2L);
                if (z) {
                    b(oVar2.f6583s, 0L, 2L);
                }
                short sM = eVar2.m();
                long j10 = (short) (((sM & 255) << 8) | ((sM & 65280) >>> 8));
                oVar2.w(j10);
                if (z) {
                    b(oVar2.f6583s, 0L, j10);
                    j9 = j10;
                } else {
                    j9 = j10;
                }
                oVar2.l(j9);
            }
            if (((b10 >> 3) & 1) == 1) {
                oVar = oVar2;
                long jA = oVar2.a((byte) 0, 0L, Long.MAX_VALUE);
                if (jA == -1) {
                    throw new EOFException();
                }
                if (z) {
                    b(oVar.f6583s, 0L, jA + 1);
                }
                oVar.l(jA + 1);
            } else {
                oVar = oVar2;
            }
            if (((b10 >> 4) & 1) == 1) {
                long jA2 = oVar.a((byte) 0, 0L, Long.MAX_VALUE);
                if (jA2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    b(oVar.f6583s, 0L, jA2 + 1);
                }
                oVar.l(jA2 + 1);
            }
            if (z) {
                oVar.w(2L);
                short sM2 = eVar2.m();
                a((short) (((sM2 & 255) << 8) | ((sM2 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            this.f6568s = (byte) 1;
        } else {
            oVar = oVar2;
        }
        if (this.f6568s == 1) {
            long j11 = eVar.f6562t;
            long jC = this.f6571v.C(eVar, j5);
            if (jC != -1) {
                b(eVar, j11, jC);
                return jC;
            }
            this.f6568s = (byte) 2;
        }
        if (this.f6568s != 2) {
            return -1L;
        }
        a(oVar.b(), (int) crc32.getValue(), "CRC");
        a(oVar.b(), (int) this.f6570u.getBytesWritten(), "ISIZE");
        this.f6568s = (byte) 3;
        if (oVar.A()) {
            return -1L;
        }
        throw new IOException("gzip finished without exhausting source");
    }

    public final void b(e eVar, long j5, long j9) {
        p pVar = eVar.f6561s;
        while (true) {
            v4.d.j(pVar);
            long j10 = pVar.f6588c - pVar.f6587b;
            if (j5 < j10) {
                break;
            }
            j5 -= j10;
            pVar = pVar.f6591f;
        }
        while (j9 > 0) {
            int i9 = (int) (((long) pVar.f6587b) + j5);
            int iMin = (int) Math.min(pVar.f6588c - i9, j9);
            this.f6572w.update(pVar.f6586a, i9, iMin);
            j9 -= (long) iMin;
            pVar = pVar.f6591f;
            v4.d.j(pVar);
            j5 = 0;
        }
    }

    @Override // m8.t
    public final v c() {
        return this.f6569t.f6585u.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f6571v.close();
    }
}
