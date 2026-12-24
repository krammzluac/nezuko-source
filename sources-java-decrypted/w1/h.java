package w1;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9612a;

    public static final boolean a(long j5, long j9) {
        return j5 == j9;
    }

    public static String b(long j5) {
        return ((int) (j5 >> 32)) + " x " + ((int) (j5 & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f9612a == ((h) obj).f9612a;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f9612a;
        return (int) (j5 ^ (j5 >>> 32));
    }

    public final String toString() {
        return b(this.f9612a);
    }
}
