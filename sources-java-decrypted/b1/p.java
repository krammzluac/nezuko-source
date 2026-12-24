package b1;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2213a;

    public static final boolean a(long j5, long j9) {
        return j5 == j9;
    }

    public static String b(long j5) {
        return "PointerId(value=" + j5 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f2213a == ((p) obj).f2213a;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f2213a;
        return (int) (j5 ^ (j5 >>> 32));
    }

    public final String toString() {
        return b(this.f2213a);
    }
}
