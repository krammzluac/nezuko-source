package w1;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9619a;

    public static final boolean a(long j5, long j9) {
        return j5 == j9;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f9619a == ((k) obj).f9619a;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f9619a;
        return (int) (j5 ^ (j5 >>> 32));
    }

    public final String toString() {
        long j5 = this.f9619a;
        if (a(j5, 0L)) {
            return "Unspecified";
        }
        if (a(j5, 4294967296L)) {
            return "Sp";
        }
        return a(j5, 8589934592L) ? "Em" : "Invalid";
    }
}
