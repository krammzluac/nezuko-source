// [reconstructed] Original obfuscated name: w1.a
// [reconstructed] Recovered name: androidx.compose.ui.unit.Constraints (confidence: Tinggi)
// [reconstructed] Evidence: toString `Constraints(minWidth=, maxWidth=, minHeight=, maxHeight=`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.ui.unit;

import v1.s;

/* JADX INFO: loaded from: classes.dex */
public final class Constraints {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f9596b = {18, 20, 17, 15};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f9597c = {65535, 262143, 32767, 8191};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f9598d = {32767, 8191, 65535, 262143};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9599a;

    public /* synthetic */ Constraints(long j5) {
        this.f9599a = j5;
    }

    public static long Constraints(long j5, int i9, int i10, int i11, int i12, int i13) {
        if ((i13 & 1) != 0) {
            i9 = h(j5);
        }
        if ((i13 & 2) != 0) {
            i10 = f(j5);
        }
        if ((i13 & 4) != 0) {
            i11 = g(j5);
        }
        if ((i13 & 8) != 0) {
            i12 = e(j5);
        }
        if (i11 < 0 || i9 < 0) {
            throw new IllegalArgumentException(("minHeight(" + i11 + ") and minWidth(" + i9 + ") must be >= 0").toString());
        }
        if (i10 < i9 && i10 != Integer.MAX_VALUE) {
            throw new IllegalArgumentException(("maxWidth(" + i10 + ") must be >= minWidth(" + i9 + ')').toString());
        }
        if (i12 >= i11 || i12 == Integer.MAX_VALUE) {
            return s.k(i9, i10, i11, i12);
        }
        throw new IllegalArgumentException(("maxHeight(" + i12 + ") must be >= minHeight(" + i11 + ')').toString());
    }

    public static final boolean b(long j5, long j9) {
        return j5 == j9;
    }

    public static final boolean c(long j5) {
        int i9 = (int) (3 & j5);
        return (((int) (j5 >> (f9596b[i9] + 31))) & f9598d[i9]) != 0;
    }

    public static final boolean d(long j5) {
        return (((int) (j5 >> 33)) & f9597c[(int) (3 & j5)]) != 0;
    }

    public static final int e(long j5) {
        int i9 = (int) (3 & j5);
        int i10 = ((int) (j5 >> (f9596b[i9] + 31))) & f9598d[i9];
        if (i10 == 0) {
            return Integer.MAX_VALUE;
        }
        return i10 - 1;
    }

    public static final int f(long j5) {
        int i9 = ((int) (j5 >> 33)) & f9597c[(int) (3 & j5)];
        if (i9 == 0) {
            return Integer.MAX_VALUE;
        }
        return i9 - 1;
    }

    public static final int g(long j5) {
        int i9 = (int) (3 & j5);
        return ((int) (j5 >> f9596b[i9])) & f9598d[i9];
    }

    public static final int h(long j5) {
        return ((int) (j5 >> 2)) & f9597c[(int) (3 & j5)];
    }

    public static String i(long j5) {
        int iF = f(j5);
        String strValueOf = iF == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iF);
        int iE = e(j5);
        return "Constraints(minWidth = " + h(j5) + ", maxWidth = " + strValueOf + ", minHeight = " + g(j5) + ", maxHeight = " + (iE != Integer.MAX_VALUE ? String.valueOf(iE) : "Infinity") + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f9599a == ((a) obj).f9599a;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f9599a;
        return (int) (j5 ^ (j5 >>> 32));
    }

    public final String toString() {
        return i(this.f9599a);
    }
}
