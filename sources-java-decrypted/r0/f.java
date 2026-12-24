package r0;

import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f7801b = z.i(0.0f, 0.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f7802c = z.i(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f7803d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7804a;

    public static final boolean a(long j5, long j9) {
        return j5 == j9;
    }

    public static final float b(long j5) {
        if (j5 != f7802c) {
            return Float.intBitsToFloat((int) (j5 & 4294967295L));
        }
        throw new IllegalStateException("Size is unspecified".toString());
    }

    public static final float c(long j5) {
        return Math.min(Math.abs(d(j5)), Math.abs(b(j5)));
    }

    public static final float d(long j5) {
        if (j5 != f7802c) {
            return Float.intBitsToFloat((int) (j5 >> 32));
        }
        throw new IllegalStateException("Size is unspecified".toString());
    }

    public static final boolean e(long j5) {
        return d(j5) <= 0.0f || b(j5) <= 0.0f;
    }

    public static String f(long j5) {
        if (j5 == f7802c) {
            return "Size.Unspecified";
        }
        return "Size(" + q4.a.H0(d(j5)) + ", " + q4.a.H0(b(j5)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f7804a == ((f) obj).f7804a;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f7804a;
        return (int) (j5 ^ (j5 >>> 32));
    }

    public final String toString() {
        return f(this.f7804a);
    }
}
