package w1;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k[] f9616b = {new k(0), new k(4294967296L), new k(8589934592L)};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f9617c = s4.h.U(Float.NaN, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9618a;

    public static final boolean a(long j5, long j9) {
        return j5 == j9;
    }

    public static final long b(long j5) {
        return f9616b[(int) ((j5 & 1095216660480L) >>> 32)].f9619a;
    }

    public static final float c(long j5) {
        return Float.intBitsToFloat((int) (j5 & 4294967295L));
    }

    public static int d(long j5) {
        return (int) (j5 ^ (j5 >>> 32));
    }

    public static String e(long j5) {
        StringBuilder sb;
        String str;
        long jB = b(j5);
        if (k.a(jB, 0L)) {
            return "Unspecified";
        }
        if (k.a(jB, 4294967296L)) {
            sb = new StringBuilder();
            sb.append(c(j5));
            str = ".sp";
        } else {
            if (!k.a(jB, 8589934592L)) {
                return "Invalid";
            }
            sb = new StringBuilder();
            sb.append(c(j5));
            str = ".em";
        }
        sb.append(str);
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f9618a == ((j) obj).f9618a;
        }
        return false;
    }

    public final int hashCode() {
        return d(this.f9618a);
    }

    public final String toString() {
        return e(this.f9618a);
    }
}
