package w1;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f9620b = a6.b.d(0.0f, 0.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f9621c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9622a;

    public /* synthetic */ l(long j5) {
        this.f9622a = j5;
    }

    public static long a(long j5, float f9, float f10, int i9) {
        if ((i9 & 1) != 0) {
            f9 = b(j5);
        }
        if ((i9 & 2) != 0) {
            f10 = c(j5);
        }
        return a6.b.d(f9, f10);
    }

    public static final float b(long j5) {
        return Float.intBitsToFloat((int) (j5 >> 32));
    }

    public static final float c(long j5) {
        return Float.intBitsToFloat((int) (j5 & 4294967295L));
    }

    public static final long d(long j5, long j9) {
        return a6.b.d(b(j5) - b(j9), c(j5) - c(j9));
    }

    public static final long e(long j5, long j9) {
        return a6.b.d(b(j9) + b(j5), c(j9) + c(j5));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f9622a == ((l) obj).f9622a;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f9622a;
        return (int) (j5 ^ (j5 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j5 = this.f9622a;
        sb.append(b(j5));
        sb.append(", ");
        sb.append(c(j5));
        sb.append(") px/sec");
        return sb.toString();
    }
}
