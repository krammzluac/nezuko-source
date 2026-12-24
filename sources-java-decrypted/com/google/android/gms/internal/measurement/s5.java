package com.google.android.gms.internal.measurement;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class s5 extends j4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f3136f = Logger.getLogger(s5.class.getName());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f3137g = y7.f3229e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y3.z f3138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f3139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3141e;

    public s5(byte[] bArr, int i9) {
        if (((bArr.length - i9) | i9) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i9)));
        }
        this.f3139c = bArr;
        this.f3141e = 0;
        this.f3140d = i9;
    }

    public static int B(int i9) {
        return (352 - (Integer.numberOfLeadingZeros(i9) * 9)) >>> 6;
    }

    public static int b(int i9) {
        return B(i9 << 3) + 4;
    }

    public static int c(int i9, int i10) {
        return w(i10) + B(i9 << 3);
    }

    public static int d(int i9, p5 p5Var) {
        int iB = B(i9 << 3);
        int iO = p5Var.o();
        return B(iO) + iO + iB;
    }

    public static int e(int i9, c7 c7Var, n7 n7Var) {
        return ((h5) c7Var).a(n7Var) + (B(i9 << 3) << 1);
    }

    public static int f(int i9, String str) {
        return g(str) + B(i9 << 3);
    }

    public static int g(String str) {
        int length;
        try {
            length = c8.b(str);
        } catch (d8 unused) {
            length = str.getBytes(e6.f2811a).length;
        }
        return B(length) + length;
    }

    public static int i(int i9) {
        return B(i9 << 3) + 1;
    }

    public static int j(int i9) {
        return B(i9 << 3) + 8;
    }

    public static int k(int i9) {
        return B(i9 << 3) + 8;
    }

    public static int m(int i9) {
        return B(i9 << 3) + 4;
    }

    public static int n(long j5, int i9) {
        return w(j5) + B(i9 << 3);
    }

    public static int q(int i9) {
        return B(i9 << 3) + 8;
    }

    public static int r(int i9, int i10) {
        return w(i10) + B(i9 << 3);
    }

    public static int t(int i9) {
        return B(i9 << 3) + 4;
    }

    public static int u(long j5, int i9) {
        return w((j5 >> 63) ^ (j5 << 1)) + B(i9 << 3);
    }

    public static int v(int i9, int i10) {
        return B((i10 >> 31) ^ (i10 << 1)) + B(i9 << 3);
    }

    public static int w(long j5) {
        return (640 - (Long.numberOfLeadingZeros(j5) * 9)) >>> 6;
    }

    public static int x(long j5, int i9) {
        return w(j5) + B(i9 << 3);
    }

    public static int y(int i9) {
        return B(i9 << 3);
    }

    public static int z(int i9, int i10) {
        return B(i10) + B(i9 << 3);
    }

    public final void A(long j5) {
        try {
            byte[] bArr = this.f3139c;
            int i9 = this.f3141e;
            bArr[i9] = (byte) j5;
            bArr[i9 + 1] = (byte) (j5 >> 8);
            bArr[i9 + 2] = (byte) (j5 >> 16);
            bArr[i9 + 3] = (byte) (j5 >> 24);
            bArr[i9 + 4] = (byte) (j5 >> 32);
            bArr[i9 + 5] = (byte) (j5 >> 40);
            bArr[i9 + 6] = (byte) (j5 >> 48);
            this.f3141e = i9 + 8;
            bArr[i9 + 7] = (byte) (j5 >> 56);
        } catch (IndexOutOfBoundsException e9) {
            throw new r5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3141e), Integer.valueOf(this.f3140d), 1), e9);
        }
    }

    public final void C(int i9) {
        try {
            byte[] bArr = this.f3139c;
            int i10 = this.f3141e;
            bArr[i10] = (byte) i9;
            bArr[i10 + 1] = (byte) (i9 >> 8);
            bArr[i10 + 2] = (byte) (i9 >> 16);
            this.f3141e = i10 + 4;
            bArr[i10 + 3] = (byte) (i9 >>> 24);
        } catch (IndexOutOfBoundsException e9) {
            throw new r5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3141e), Integer.valueOf(this.f3140d), 1), e9);
        }
    }

    public final void D(long j5) {
        boolean z = f3137g;
        byte[] bArr = this.f3139c;
        if (z && l() >= 10) {
            while ((j5 & (-128)) != 0) {
                int i9 = this.f3141e;
                this.f3141e = i9 + 1;
                y7.g(bArr, i9, (byte) (((int) j5) | 128));
                j5 >>>= 7;
            }
            int i10 = this.f3141e;
            this.f3141e = i10 + 1;
            y7.g(bArr, i10, (byte) j5);
            return;
        }
        while ((j5 & (-128)) != 0) {
            try {
                int i11 = this.f3141e;
                this.f3141e = i11 + 1;
                bArr[i11] = (byte) (((int) j5) | 128);
                j5 >>>= 7;
            } catch (IndexOutOfBoundsException e9) {
                throw new r5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3141e), Integer.valueOf(this.f3140d), 1), e9);
            }
        }
        int i12 = this.f3141e;
        this.f3141e = i12 + 1;
        bArr[i12] = (byte) j5;
    }

    public final void E(int i9) {
        if (i9 >= 0) {
            G(i9);
        } else {
            D(i9);
        }
    }

    public final void F(int i9, int i10) {
        G((i9 << 3) | i10);
    }

    public final void G(int i9) {
        while (true) {
            int i10 = i9 & (-128);
            byte[] bArr = this.f3139c;
            if (i10 == 0) {
                int i11 = this.f3141e;
                this.f3141e = i11 + 1;
                bArr[i11] = (byte) i9;
                return;
            } else {
                try {
                    int i12 = this.f3141e;
                    this.f3141e = i12 + 1;
                    bArr[i12] = (byte) (i9 | 128);
                    i9 >>>= 7;
                } catch (IndexOutOfBoundsException e9) {
                    throw new r5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3141e), Integer.valueOf(this.f3140d), 1), e9);
                }
            }
            throw new r5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3141e), Integer.valueOf(this.f3140d), 1), e9);
        }
    }

    public final void h(byte b9) {
        try {
            byte[] bArr = this.f3139c;
            int i9 = this.f3141e;
            this.f3141e = i9 + 1;
            bArr[i9] = b9;
        } catch (IndexOutOfBoundsException e9) {
            throw new r5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3141e), Integer.valueOf(this.f3140d), 1), e9);
        }
    }

    public final int l() {
        return this.f3140d - this.f3141e;
    }

    public final void o(p5 p5Var) {
        G(p5Var.o());
        q5 q5Var = (q5) p5Var;
        s(q5Var.p(), q5Var.f3106v, q5Var.o());
    }

    public final void p(String str) throws r5 {
        int i9 = this.f3141e;
        try {
            int iB = B(str.length() * 3);
            int iB2 = B(str.length());
            byte[] bArr = this.f3139c;
            if (iB2 != iB) {
                G(c8.b(str));
                this.f3141e = c8.c(str, bArr, this.f3141e, l());
                return;
            }
            int i10 = i9 + iB2;
            this.f3141e = i10;
            int iC = c8.c(str, bArr, i10, l());
            this.f3141e = i9;
            G((iC - i9) - iB2);
            this.f3141e = iC;
        } catch (d8 e9) {
            this.f3141e = i9;
            f3136f.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e9);
            byte[] bytes = str.getBytes(e6.f2811a);
            try {
                G(bytes.length);
                s(0, bytes, bytes.length);
            } catch (IndexOutOfBoundsException e10) {
                throw new r5(e10);
            }
        } catch (IndexOutOfBoundsException e11) {
            throw new r5(e11);
        }
    }

    public final void s(int i9, byte[] bArr, int i10) throws r5 {
        try {
            System.arraycopy(bArr, i9, this.f3139c, this.f3141e, i10);
            this.f3141e += i10;
        } catch (IndexOutOfBoundsException e9) {
            throw new r5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3141e), Integer.valueOf(this.f3140d), Integer.valueOf(i10)), e9);
        }
    }
}
