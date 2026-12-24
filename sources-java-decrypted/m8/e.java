package m8;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class e implements g, f, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p f6561s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f6562t;

    @Override // m8.g
    public final boolean A() {
        return this.f6562t == 0;
    }

    @Override // m8.f
    public final /* bridge */ /* synthetic */ f B(int i9) {
        H(i9);
        return this;
    }

    @Override // m8.t
    public final long C(e eVar, long j5) {
        v4.d.m(eVar, "sink");
        if (!(j5 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
        }
        long j9 = this.f6562t;
        if (j9 == 0) {
            return -1L;
        }
        if (j5 > j9) {
            j5 = j9;
        }
        eVar.u(this, j5);
        return j5;
    }

    @Override // m8.g
    public final long D() throws EOFException {
        int i9;
        if (this.f6562t == 0) {
            throw new EOFException();
        }
        long j5 = 0;
        int i10 = 0;
        boolean z = false;
        do {
            p pVar = this.f6561s;
            v4.d.j(pVar);
            int i11 = pVar.f6587b;
            int i12 = pVar.f6588c;
            while (i11 < i12) {
                byte b9 = pVar.f6586a[i11];
                byte b10 = (byte) 48;
                if (b9 < b10 || b9 > ((byte) 57)) {
                    byte b11 = (byte) 97;
                    if ((b9 < b11 || b9 > ((byte) 102)) && (b9 < (b11 = (byte) 65) || b9 > ((byte) 70))) {
                        z = true;
                        if (i10 != 0) {
                            break;
                        }
                        char[] cArr = n8.b.f6765a;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b9 >> 4) & 15], cArr[b9 & 15]})));
                    }
                    i9 = (b9 - b11) + 10;
                } else {
                    i9 = b9 - b10;
                }
                if (((-1152921504606846976L) & j5) != 0) {
                    e eVar = new e();
                    eVar.I(j5);
                    eVar.H(b9);
                    throw new NumberFormatException("Number too large: ".concat(eVar.g(eVar.f6562t, r7.a.f7989a)));
                }
                j5 = (j5 << 4) | ((long) i9);
                i11++;
                i10++;
            }
            if (i11 == i12) {
                this.f6561s = pVar.a();
                q.a(pVar);
            } else {
                pVar.f6587b = i11;
            }
            if (z) {
                break;
            }
        } while (this.f6561s != null);
        this.f6562t -= (long) i10;
        return j5;
    }

    @Override // m8.g
    public final String E(Charset charset) {
        return g(this.f6562t, charset);
    }

    @Override // m8.g
    public final byte F() throws EOFException {
        if (this.f6562t == 0) {
            throw new EOFException();
        }
        p pVar = this.f6561s;
        v4.d.j(pVar);
        int i9 = pVar.f6587b;
        int i10 = pVar.f6588c;
        int i11 = i9 + 1;
        byte b9 = pVar.f6586a[i9];
        this.f6562t--;
        if (i11 == i10) {
            this.f6561s = pVar.a();
            q.a(pVar);
        } else {
            pVar.f6587b = i11;
        }
        return b9;
    }

    public final void G(t tVar) {
        v4.d.m(tVar, "source");
        while (tVar.C(this, 8192) != -1) {
        }
    }

    public final void H(int i9) {
        p pVarQ = q(1);
        int i10 = pVarQ.f6588c;
        pVarQ.f6588c = i10 + 1;
        pVarQ.f6586a[i10] = (byte) i9;
        this.f6562t++;
    }

    public final void I(long j5) {
        if (j5 == 0) {
            H(48);
            return;
        }
        long j9 = (j5 >>> 1) | j5;
        long j10 = j9 | (j9 >>> 2);
        long j11 = j10 | (j10 >>> 4);
        long j12 = j11 | (j11 >>> 8);
        long j13 = j12 | (j12 >>> 16);
        long j14 = j13 | (j13 >>> 32);
        long j15 = j14 - ((j14 >>> 1) & 6148914691236517205L);
        long j16 = ((j15 >>> 2) & 3689348814741910323L) + (j15 & 3689348814741910323L);
        long j17 = ((j16 >>> 4) + j16) & 1085102592571150095L;
        long j18 = j17 + (j17 >>> 8);
        long j19 = j18 + (j18 >>> 16);
        int i9 = (int) ((((j19 & 63) + ((j19 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        p pVarQ = q(i9);
        int i10 = pVarQ.f6588c;
        for (int i11 = (i10 + i9) - 1; i11 >= i10; i11--) {
            pVarQ.f6586a[i11] = n8.a.f6764a[(int) (15 & j5)];
            j5 >>>= 4;
        }
        pVarQ.f6588c += i9;
        this.f6562t += (long) i9;
    }

    public final void J(int i9) {
        p pVarQ = q(4);
        int i10 = pVarQ.f6588c;
        byte[] bArr = pVarQ.f6586a;
        bArr[i10] = (byte) ((i9 >>> 24) & 255);
        bArr[i10 + 1] = (byte) ((i9 >>> 16) & 255);
        bArr[i10 + 2] = (byte) ((i9 >>> 8) & 255);
        bArr[i10 + 3] = (byte) (i9 & 255);
        pVarQ.f6588c = i10 + 4;
        this.f6562t += 4;
    }

    public final void K(int i9) {
        p pVarQ = q(2);
        int i10 = pVarQ.f6588c;
        byte[] bArr = pVarQ.f6586a;
        bArr[i10] = (byte) ((i9 >>> 8) & 255);
        bArr[i10 + 1] = (byte) (i9 & 255);
        pVarQ.f6588c = i10 + 2;
        this.f6562t += 2;
    }

    public final void L(int i9, int i10, String str) {
        long j5;
        long j9;
        v4.d.m(str, "string");
        if (i9 < 0) {
            throw new IllegalArgumentException(a2.a.k("beginIndex < 0: ", i9).toString());
        }
        if (i10 < i9) {
            throw new IllegalArgumentException(a2.a.m("endIndex < beginIndex: ", i10, " < ", i9).toString());
        }
        if (i10 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i10 + " > " + str.length()).toString());
        }
        while (i9 < i10) {
            char cCharAt = str.charAt(i9);
            if (cCharAt < 128) {
                p pVarQ = q(1);
                int i11 = pVarQ.f6588c - i9;
                int iMin = Math.min(i10, 8192 - i11);
                int i12 = i9 + 1;
                byte[] bArr = pVarQ.f6586a;
                bArr[i9 + i11] = (byte) cCharAt;
                while (i12 < iMin) {
                    char cCharAt2 = str.charAt(i12);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i12 + i11] = (byte) cCharAt2;
                    i12++;
                }
                int i13 = pVarQ.f6588c;
                int i14 = (i11 + i12) - i13;
                pVarQ.f6588c = i13 + i14;
                this.f6562t += (long) i14;
                i9 = i12;
            } else {
                if (cCharAt < 2048) {
                    p pVarQ2 = q(2);
                    int i15 = pVarQ2.f6588c;
                    byte[] bArr2 = pVarQ2.f6586a;
                    bArr2[i15] = (byte) ((cCharAt >> 6) | 192);
                    bArr2[i15 + 1] = (byte) ((cCharAt & '?') | 128);
                    pVarQ2.f6588c = i15 + 2;
                    j5 = this.f6562t;
                    j9 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    p pVarQ3 = q(3);
                    int i16 = pVarQ3.f6588c;
                    byte[] bArr3 = pVarQ3.f6586a;
                    bArr3[i16] = (byte) ((cCharAt >> '\f') | 224);
                    bArr3[i16 + 1] = (byte) ((63 & (cCharAt >> 6)) | 128);
                    bArr3[i16 + 2] = (byte) ((cCharAt & '?') | 128);
                    pVarQ3.f6588c = i16 + 3;
                    j5 = this.f6562t;
                    j9 = 3;
                } else {
                    int i17 = i9 + 1;
                    char cCharAt3 = i17 < i10 ? str.charAt(i17) : (char) 0;
                    if (cCharAt > 56319 || 56320 > cCharAt3 || 57343 < cCharAt3) {
                        H(63);
                        i9 = i17;
                    } else {
                        int i18 = (((cCharAt & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        p pVarQ4 = q(4);
                        int i19 = pVarQ4.f6588c;
                        byte[] bArr4 = pVarQ4.f6586a;
                        bArr4[i19] = (byte) ((i18 >> 18) | 240);
                        bArr4[i19 + 1] = (byte) (((i18 >> 12) & 63) | 128);
                        bArr4[i19 + 2] = (byte) (((i18 >> 6) & 63) | 128);
                        bArr4[i19 + 3] = (byte) ((i18 & 63) | 128);
                        pVarQ4.f6588c = i19 + 4;
                        this.f6562t += 4;
                        i9 += 2;
                    }
                }
                this.f6562t = j5 + j9;
                i9++;
            }
        }
    }

    public final void M(String str) {
        v4.d.m(str, "string");
        L(0, str.length(), str);
    }

    public final void N(int i9) {
        String str;
        long j5;
        long j9;
        if (i9 < 128) {
            H(i9);
            return;
        }
        if (i9 < 2048) {
            p pVarQ = q(2);
            int i10 = pVarQ.f6588c;
            byte[] bArr = pVarQ.f6586a;
            bArr[i10] = (byte) ((i9 >> 6) | 192);
            bArr[i10 + 1] = (byte) ((i9 & 63) | 128);
            pVarQ.f6588c = i10 + 2;
            j5 = this.f6562t;
            j9 = 2;
        } else {
            if (55296 <= i9 && 57343 >= i9) {
                H(63);
                return;
            }
            if (i9 < 65536) {
                p pVarQ2 = q(3);
                int i11 = pVarQ2.f6588c;
                byte[] bArr2 = pVarQ2.f6586a;
                bArr2[i11] = (byte) ((i9 >> 12) | 224);
                bArr2[i11 + 1] = (byte) (((i9 >> 6) & 63) | 128);
                bArr2[i11 + 2] = (byte) ((i9 & 63) | 128);
                pVarQ2.f6588c = i11 + 3;
                j5 = this.f6562t;
                j9 = 3;
            } else {
                if (i9 > 1114111) {
                    StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
                    if (i9 != 0) {
                        char[] cArr = n8.b.f6765a;
                        int i12 = 0;
                        char[] cArr2 = {cArr[(i9 >> 28) & 15], cArr[(i9 >> 24) & 15], cArr[(i9 >> 20) & 15], cArr[(i9 >> 16) & 15], cArr[(i9 >> 12) & 15], cArr[(i9 >> 8) & 15], cArr[(i9 >> 4) & 15], cArr[i9 & 15]};
                        while (i12 < 8 && cArr2[i12] == '0') {
                            i12++;
                        }
                        str = new String(cArr2, i12, 8 - i12);
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    throw new IllegalArgumentException(sb.toString());
                }
                p pVarQ3 = q(4);
                int i13 = pVarQ3.f6588c;
                byte[] bArr3 = pVarQ3.f6586a;
                bArr3[i13] = (byte) ((i9 >> 18) | 240);
                bArr3[i13 + 1] = (byte) (((i9 >> 12) & 63) | 128);
                bArr3[i13 + 2] = (byte) (((i9 >> 6) & 63) | 128);
                bArr3[i13 + 3] = (byte) ((i9 & 63) | 128);
                pVarQ3.f6588c = i13 + 4;
                j5 = this.f6562t;
                j9 = 4;
            }
        }
        this.f6562t = j5 + j9;
    }

    public final void a(e eVar, long j5, long j9) {
        v4.d.m(eVar, "out");
        z.u(this.f6562t, j5, j9);
        if (j9 == 0) {
            return;
        }
        eVar.f6562t += j9;
        p pVar = this.f6561s;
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
            v4.d.j(pVar);
            p pVarC = pVar.c();
            int i9 = pVarC.f6587b + ((int) j5);
            pVarC.f6587b = i9;
            pVarC.f6588c = Math.min(i9 + ((int) j9), pVarC.f6588c);
            p pVar2 = eVar.f6561s;
            if (pVar2 == null) {
                pVarC.f6592g = pVarC;
                pVarC.f6591f = pVarC;
                eVar.f6561s = pVarC;
            } else {
                p pVar3 = pVar2.f6592g;
                v4.d.j(pVar3);
                pVar3.b(pVarC);
            }
            j9 -= (long) (pVarC.f6588c - pVarC.f6587b);
            pVar = pVar.f6591f;
            j5 = 0;
        }
    }

    public final byte b(long j5) {
        z.u(this.f6562t, j5, 1L);
        p pVar = this.f6561s;
        if (pVar == null) {
            v4.d.j(null);
            throw null;
        }
        long j9 = this.f6562t;
        if (j9 - j5 < j5) {
            while (j9 > j5) {
                pVar = pVar.f6592g;
                v4.d.j(pVar);
                j9 -= (long) (pVar.f6588c - pVar.f6587b);
            }
            return pVar.f6586a[(int) ((((long) pVar.f6587b) + j5) - j9)];
        }
        long j10 = 0;
        while (true) {
            int i9 = pVar.f6588c;
            int i10 = pVar.f6587b;
            long j11 = ((long) (i9 - i10)) + j10;
            if (j11 > j5) {
                return pVar.f6586a[(int) ((((long) i10) + j5) - j10)];
            }
            pVar = pVar.f6591f;
            v4.d.j(pVar);
            j10 = j11;
        }
    }

    @Override // m8.t
    public final v c() {
        return v.f6598d;
    }

    public final Object clone() {
        e eVar = new e();
        if (this.f6562t != 0) {
            p pVar = this.f6561s;
            v4.d.j(pVar);
            p pVarC = pVar.c();
            eVar.f6561s = pVarC;
            pVarC.f6592g = pVarC;
            pVarC.f6591f = pVarC;
            for (p pVar2 = pVar.f6591f; pVar2 != pVar; pVar2 = pVar2.f6591f) {
                p pVar3 = pVarC.f6592g;
                v4.d.j(pVar3);
                v4.d.j(pVar2);
                pVar3.b(pVar2.c());
            }
            eVar.f6562t = this.f6562t;
        }
        return eVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, m8.s
    public final void close() {
    }

    @Override // m8.f
    public final f d(byte[] bArr) {
        t(0, bArr, bArr.length);
        return this;
    }

    public final long e(byte b9, long j5, long j9) {
        p pVar;
        long j10 = 0;
        if (0 > j5 || j9 < j5) {
            throw new IllegalArgumentException(("size=" + this.f6562t + " fromIndex=" + j5 + " toIndex=" + j9).toString());
        }
        long j11 = this.f6562t;
        if (j9 > j11) {
            j9 = j11;
        }
        if (j5 == j9 || (pVar = this.f6561s) == null) {
            return -1L;
        }
        if (j11 - j5 < j5) {
            while (j11 > j5) {
                pVar = pVar.f6592g;
                v4.d.j(pVar);
                j11 -= (long) (pVar.f6588c - pVar.f6587b);
            }
            while (j11 < j9) {
                int iMin = (int) Math.min(pVar.f6588c, (((long) pVar.f6587b) + j9) - j11);
                for (int i9 = (int) ((((long) pVar.f6587b) + j5) - j11); i9 < iMin; i9++) {
                    if (pVar.f6586a[i9] == b9) {
                        return ((long) (i9 - pVar.f6587b)) + j11;
                    }
                }
                j11 += (long) (pVar.f6588c - pVar.f6587b);
                pVar = pVar.f6591f;
                v4.d.j(pVar);
                j5 = j11;
            }
            return -1L;
        }
        while (true) {
            long j12 = ((long) (pVar.f6588c - pVar.f6587b)) + j10;
            if (j12 > j5) {
                break;
            }
            pVar = pVar.f6591f;
            v4.d.j(pVar);
            j10 = j12;
        }
        while (j10 < j9) {
            int iMin2 = (int) Math.min(pVar.f6588c, (((long) pVar.f6587b) + j9) - j10);
            for (int i10 = (int) ((((long) pVar.f6587b) + j5) - j10); i10 < iMin2; i10++) {
                if (pVar.f6586a[i10] == b9) {
                    return ((long) (i10 - pVar.f6587b)) + j10;
                }
            }
            j10 += (long) (pVar.f6588c - pVar.f6587b);
            pVar = pVar.f6591f;
            v4.d.j(pVar);
            j5 = j10;
        }
        return -1L;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e) {
                long j5 = this.f6562t;
                e eVar = (e) obj;
                if (j5 == eVar.f6562t) {
                    if (j5 != 0) {
                        p pVar = this.f6561s;
                        v4.d.j(pVar);
                        p pVar2 = eVar.f6561s;
                        v4.d.j(pVar2);
                        int i9 = pVar.f6587b;
                        int i10 = pVar2.f6587b;
                        long j9 = 0;
                        while (j9 < this.f6562t) {
                            long jMin = Math.min(pVar.f6588c - i9, pVar2.f6588c - i10);
                            long j10 = 0;
                            while (j10 < jMin) {
                                int i11 = i9 + 1;
                                byte b9 = pVar.f6586a[i9];
                                int i12 = i10 + 1;
                                if (b9 == pVar2.f6586a[i10]) {
                                    j10++;
                                    i10 = i12;
                                    i9 = i11;
                                }
                            }
                            if (i9 == pVar.f6588c) {
                                p pVar3 = pVar.f6591f;
                                v4.d.j(pVar3);
                                i9 = pVar3.f6587b;
                                pVar = pVar3;
                            }
                            if (i10 == pVar2.f6588c) {
                                pVar2 = pVar2.f6591f;
                                v4.d.j(pVar2);
                                i10 = pVar2.f6587b;
                            }
                            j9 += jMin;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final byte[] f(long j5) throws EOFException {
        int iMin;
        if (j5 < 0 || j5 > Integer.MAX_VALUE) {
            throw new IllegalArgumentException(("byteCount: " + j5).toString());
        }
        if (this.f6562t < j5) {
            throw new EOFException();
        }
        int i9 = (int) j5;
        byte[] bArr = new byte[i9];
        int i10 = 0;
        while (i10 < i9) {
            int i11 = i9 - i10;
            z.u(i9, i10, i11);
            p pVar = this.f6561s;
            if (pVar != null) {
                iMin = Math.min(i11, pVar.f6588c - pVar.f6587b);
                int i12 = pVar.f6587b;
                z6.k.B(i10, i12, i12 + iMin, pVar.f6586a, bArr);
                int i13 = pVar.f6587b + iMin;
                pVar.f6587b = i13;
                this.f6562t -= (long) iMin;
                if (i13 == pVar.f6588c) {
                    this.f6561s = pVar.a();
                    q.a(pVar);
                }
            } else {
                iMin = -1;
            }
            if (iMin == -1) {
                throw new EOFException();
            }
            i10 += iMin;
        }
        return bArr;
    }

    @Override // m8.f, m8.s, java.io.Flushable
    public final void flush() {
    }

    public final String g(long j5, Charset charset) throws EOFException {
        v4.d.m(charset, "charset");
        if (j5 < 0 || j5 > Integer.MAX_VALUE) {
            throw new IllegalArgumentException(("byteCount: " + j5).toString());
        }
        if (this.f6562t < j5) {
            throw new EOFException();
        }
        if (j5 == 0) {
            return "";
        }
        p pVar = this.f6561s;
        v4.d.j(pVar);
        int i9 = pVar.f6587b;
        if (((long) i9) + j5 > pVar.f6588c) {
            return new String(f(j5), charset);
        }
        int i10 = (int) j5;
        String str = new String(pVar.f6586a, i9, i10, charset);
        int i11 = pVar.f6587b + i10;
        pVar.f6587b = i11;
        this.f6562t -= j5;
        if (i11 == pVar.f6588c) {
            this.f6561s = pVar.a();
            q.a(pVar);
        }
        return str;
    }

    @Override // m8.f
    public final /* bridge */ /* synthetic */ f h(long j5) {
        I(j5);
        return this;
    }

    public final int hashCode() {
        p pVar = this.f6561s;
        if (pVar == null) {
            return 0;
        }
        int i9 = 1;
        do {
            int i10 = pVar.f6588c;
            for (int i11 = pVar.f6587b; i11 < i10; i11++) {
                i9 = (i9 * 31) + pVar.f6586a[i11];
            }
            pVar = pVar.f6591f;
            v4.d.j(pVar);
        } while (pVar != this.f6561s);
        return i9;
    }

    @Override // m8.g
    public final h i(long j5) throws EOFException {
        if (!(j5 >= 0 && j5 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j5).toString());
        }
        if (this.f6562t < j5) {
            throw new EOFException();
        }
        if (j5 < 4096) {
            return new h(f(j5));
        }
        h hVarK = k((int) j5);
        l(j5);
        return hVarK;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // m8.g
    public final String j(long j5) throws EOFException {
        if (j5 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j5).toString());
        }
        long j9 = j5 != Long.MAX_VALUE ? j5 + 1 : Long.MAX_VALUE;
        byte b9 = (byte) 10;
        long jE = e(b9, 0L, j9);
        if (jE != -1) {
            return n8.a.a(this, jE);
        }
        if (j9 < this.f6562t && b(j9 - 1) == ((byte) 13) && b(j9) == b9) {
            return n8.a.a(this, j9);
        }
        e eVar = new e();
        a(eVar, 0L, Math.min(32, this.f6562t));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f6562t, j5) + " content=" + eVar.i(eVar.f6562t).c() + (char) 8230);
    }

    public final h k(int i9) {
        if (i9 == 0) {
            return h.f6563v;
        }
        z.u(this.f6562t, 0L, i9);
        p pVar = this.f6561s;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i9) {
            v4.d.j(pVar);
            int i13 = pVar.f6588c;
            int i14 = pVar.f6587b;
            if (i13 == i14) {
                throw new AssertionError("s.limit == s.pos");
            }
            i11 += i13 - i14;
            i12++;
            pVar = pVar.f6591f;
        }
        byte[][] bArr = new byte[i12][];
        int[] iArr = new int[i12 * 2];
        p pVar2 = this.f6561s;
        int i15 = 0;
        while (i10 < i9) {
            v4.d.j(pVar2);
            bArr[i15] = pVar2.f6586a;
            i10 += pVar2.f6588c - pVar2.f6587b;
            iArr[i15] = Math.min(i10, i9);
            iArr[i15 + i12] = pVar2.f6587b;
            pVar2.f6589d = true;
            i15++;
            pVar2 = pVar2.f6591f;
        }
        return new r(bArr, iArr);
    }

    @Override // m8.g
    public final void l(long j5) throws EOFException {
        while (j5 > 0) {
            p pVar = this.f6561s;
            if (pVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j5, pVar.f6588c - pVar.f6587b);
            long j9 = iMin;
            this.f6562t -= j9;
            j5 -= j9;
            int i9 = pVar.f6587b + iMin;
            pVar.f6587b = i9;
            if (i9 == pVar.f6588c) {
                this.f6561s = pVar.a();
                q.a(pVar);
            }
        }
    }

    @Override // m8.g
    public final short m() throws EOFException {
        if (this.f6562t < 2) {
            throw new EOFException();
        }
        p pVar = this.f6561s;
        v4.d.j(pVar);
        int i9 = pVar.f6587b;
        int i10 = pVar.f6588c;
        if (i10 - i9 < 2) {
            return (short) (((F() & 255) << 8) | (F() & 255));
        }
        int i11 = i9 + 1;
        byte[] bArr = pVar.f6586a;
        int i12 = (bArr[i9] & 255) << 8;
        int i13 = i9 + 2;
        int i14 = (bArr[i11] & 255) | i12;
        this.f6562t -= 2;
        if (i13 == i10) {
            this.f6561s = pVar.a();
            q.a(pVar);
        } else {
            pVar.f6587b = i13;
        }
        return (short) i14;
    }

    @Override // m8.f
    public final /* bridge */ /* synthetic */ f n(int i9) {
        K(i9);
        return this;
    }

    @Override // m8.f
    public final /* bridge */ /* synthetic */ f o(h hVar) {
        y(hVar);
        return this;
    }

    @Override // m8.g
    public final int p(m mVar) throws EOFException {
        v4.d.m(mVar, "options");
        int iB = n8.a.b(this, mVar, false);
        if (iB == -1) {
            return -1;
        }
        l(mVar.f6578s[iB].b());
        return iB;
    }

    public final p q(int i9) {
        if (i9 < 1 || i9 > 8192) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        p pVar = this.f6561s;
        if (pVar == null) {
            p pVarB = q.b();
            this.f6561s = pVarB;
            pVarB.f6592g = pVarB;
            pVarB.f6591f = pVarB;
            return pVarB;
        }
        p pVar2 = pVar.f6592g;
        v4.d.j(pVar2);
        if (pVar2.f6588c + i9 <= 8192 && pVar2.f6590e) {
            return pVar2;
        }
        p pVarB2 = q.b();
        pVar2.b(pVarB2);
        return pVarB2;
    }

    @Override // m8.g
    public final int r() throws EOFException {
        if (this.f6562t < 4) {
            throw new EOFException();
        }
        p pVar = this.f6561s;
        v4.d.j(pVar);
        int i9 = pVar.f6587b;
        int i10 = pVar.f6588c;
        if (i10 - i9 < 4) {
            return ((F() & 255) << 24) | ((F() & 255) << 16) | ((F() & 255) << 8) | (F() & 255);
        }
        byte[] bArr = pVar.f6586a;
        int i11 = i9 + 3;
        int i12 = ((bArr[i9 + 1] & 255) << 16) | ((bArr[i9] & 255) << 24) | ((bArr[i9 + 2] & 255) << 8);
        int i13 = i9 + 4;
        int i14 = i12 | (bArr[i11] & 255);
        this.f6562t -= 4;
        if (i13 == i10) {
            this.f6561s = pVar.a();
            q.a(pVar);
        } else {
            pVar.f6587b = i13;
        }
        return i14;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        v4.d.m(byteBuffer, "sink");
        p pVar = this.f6561s;
        if (pVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), pVar.f6588c - pVar.f6587b);
        byteBuffer.put(pVar.f6586a, pVar.f6587b, iMin);
        int i9 = pVar.f6587b + iMin;
        pVar.f6587b = i9;
        this.f6562t -= (long) iMin;
        if (i9 == pVar.f6588c) {
            this.f6561s = pVar.a();
            q.a(pVar);
        }
        return iMin;
    }

    @Override // m8.f
    public final /* bridge */ /* synthetic */ f s(int i9) {
        J(i9);
        return this;
    }

    public final void t(int i9, byte[] bArr, int i10) {
        v4.d.m(bArr, "source");
        long j5 = i10;
        z.u(bArr.length, i9, j5);
        int i11 = i10 + i9;
        while (i9 < i11) {
            p pVarQ = q(1);
            int iMin = Math.min(i11 - i9, 8192 - pVarQ.f6588c);
            int i12 = i9 + iMin;
            z6.k.B(pVarQ.f6588c, i9, i12, bArr, pVarQ.f6586a);
            pVarQ.f6588c += iMin;
            i9 = i12;
        }
        this.f6562t += j5;
    }

    public final String toString() {
        long j5 = this.f6562t;
        if (j5 <= Integer.MAX_VALUE) {
            return k((int) j5).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f6562t).toString());
    }

    @Override // m8.s
    public final void u(e eVar, long j5) {
        p pVarB;
        v4.d.m(eVar, "source");
        if (eVar == this) {
            throw new IllegalArgumentException("source == this".toString());
        }
        z.u(eVar.f6562t, 0L, j5);
        while (j5 > 0) {
            p pVar = eVar.f6561s;
            v4.d.j(pVar);
            int i9 = pVar.f6588c;
            p pVar2 = eVar.f6561s;
            v4.d.j(pVar2);
            int i10 = 0;
            if (j5 < i9 - pVar2.f6587b) {
                p pVar3 = this.f6561s;
                p pVar4 = pVar3 != null ? pVar3.f6592g : null;
                if (pVar4 != null && pVar4.f6590e) {
                    if ((((long) pVar4.f6588c) + j5) - ((long) (pVar4.f6589d ? 0 : pVar4.f6587b)) <= 8192) {
                        p pVar5 = eVar.f6561s;
                        v4.d.j(pVar5);
                        pVar5.d(pVar4, (int) j5);
                        eVar.f6562t -= j5;
                        this.f6562t += j5;
                        return;
                    }
                }
                p pVar6 = eVar.f6561s;
                v4.d.j(pVar6);
                int i11 = (int) j5;
                if (i11 <= 0 || i11 > pVar6.f6588c - pVar6.f6587b) {
                    throw new IllegalArgumentException("byteCount out of range".toString());
                }
                if (i11 >= 1024) {
                    pVarB = pVar6.c();
                } else {
                    pVarB = q.b();
                    int i12 = pVar6.f6587b;
                    z6.k.B(0, i12, i12 + i11, pVar6.f6586a, pVarB.f6586a);
                }
                pVarB.f6588c = pVarB.f6587b + i11;
                pVar6.f6587b += i11;
                p pVar7 = pVar6.f6592g;
                v4.d.j(pVar7);
                pVar7.b(pVarB);
                eVar.f6561s = pVarB;
            }
            p pVar8 = eVar.f6561s;
            v4.d.j(pVar8);
            long j9 = pVar8.f6588c - pVar8.f6587b;
            eVar.f6561s = pVar8.a();
            p pVar9 = this.f6561s;
            if (pVar9 == null) {
                this.f6561s = pVar8;
                pVar8.f6592g = pVar8;
                pVar8.f6591f = pVar8;
            } else {
                p pVar10 = pVar9.f6592g;
                v4.d.j(pVar10);
                pVar10.b(pVar8);
                p pVar11 = pVar8.f6592g;
                if (pVar11 == pVar8) {
                    throw new IllegalStateException("cannot compact".toString());
                }
                v4.d.j(pVar11);
                if (pVar11.f6590e) {
                    int i13 = pVar8.f6588c - pVar8.f6587b;
                    p pVar12 = pVar8.f6592g;
                    v4.d.j(pVar12);
                    int i14 = 8192 - pVar12.f6588c;
                    p pVar13 = pVar8.f6592g;
                    v4.d.j(pVar13);
                    if (!pVar13.f6589d) {
                        p pVar14 = pVar8.f6592g;
                        v4.d.j(pVar14);
                        i10 = pVar14.f6587b;
                    }
                    if (i13 <= i14 + i10) {
                        p pVar15 = pVar8.f6592g;
                        v4.d.j(pVar15);
                        pVar8.d(pVar15, i13);
                        pVar8.a();
                        q.a(pVar8);
                    }
                }
            }
            eVar.f6562t -= j9;
            this.f6562t += j9;
            j5 -= j9;
        }
    }

    @Override // m8.g
    public final String v() {
        return j(Long.MAX_VALUE);
    }

    @Override // m8.g
    public final void w(long j5) throws EOFException {
        if (this.f6562t < j5) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        v4.d.m(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i9 = iRemaining;
        while (i9 > 0) {
            p pVarQ = q(1);
            int iMin = Math.min(i9, 8192 - pVarQ.f6588c);
            byteBuffer.get(pVarQ.f6586a, pVarQ.f6588c, iMin);
            i9 -= iMin;
            pVarQ.f6588c += iMin;
        }
        this.f6562t += (long) iRemaining;
        return iRemaining;
    }

    @Override // m8.f
    public final /* bridge */ /* synthetic */ f x(String str) {
        M(str);
        return this;
    }

    public final void y(h hVar) {
        v4.d.m(hVar, "byteString");
        hVar.j(this, hVar.b());
    }

    @Override // m8.g
    public final e z() {
        return this;
    }
}
