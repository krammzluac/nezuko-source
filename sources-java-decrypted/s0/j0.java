package s0;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f8386b = (((long) Float.floatToIntBits(0.5f)) << 32) | (((long) Float.floatToIntBits(0.5f)) & 4294967295L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f8387c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8388a;

    public static String a(long j5) {
        return "TransformOrigin(packedValue=" + j5 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j0) {
            return this.f8388a == ((j0) obj).f8388a;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f8388a;
        return (int) (j5 ^ (j5 >>> 32));
    }

    public final String toString() {
        return a(this.f8388a);
    }
}
