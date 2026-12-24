package r0;

import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f7783b = z.f(0.0f, 0.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f7784c = z.f(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f7785d = z.f(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f7786e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7787a;

    public /* synthetic */ c(long j5) {
        this.f7787a = j5;
    }

    public static final boolean a(long j5, long j9) {
        return j5 == j9;
    }

    public static final float b(long j5) {
        return (float) Math.sqrt((d(j5) * d(j5)) + (c(j5) * c(j5)));
    }

    public static final float c(long j5) {
        if (j5 != f7785d) {
            return Float.intBitsToFloat((int) (j5 >> 32));
        }
        throw new IllegalStateException("Offset is unspecified".toString());
    }

    public static final float d(long j5) {
        if (j5 != f7785d) {
            return Float.intBitsToFloat((int) (j5 & 4294967295L));
        }
        throw new IllegalStateException("Offset is unspecified".toString());
    }

    public static final long e(long j5, long j9) {
        return z.f(c(j5) - c(j9), d(j5) - d(j9));
    }

    public static final long f(long j5, long j9) {
        return z.f(c(j9) + c(j5), d(j9) + d(j5));
    }

    public static final long g(float f9, long j5) {
        return z.f(c(j5) * f9, d(j5) * f9);
    }

    public static String h(long j5) {
        if (j5 == f7785d) {
            return "Offset.Unspecified";
        }
        return "Offset(" + q4.a.H0(c(j5)) + ", " + q4.a.H0(d(j5)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f7787a == ((c) obj).f7787a;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f7787a;
        return (int) (j5 ^ (j5 >>> 32));
    }

    public final String toString() {
        return h(this.f7787a);
    }
}
