package w1;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f9603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f9604c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9605a;

    static {
        float f9 = 0;
        s4.h.b(f9, f9);
        f9603b = s4.h.b(Float.NaN, Float.NaN);
    }

    public /* synthetic */ e(long j5) {
        this.f9605a = j5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f9605a == ((e) obj).f9605a;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f9605a;
        return (int) (j5 ^ (j5 >>> 32));
    }

    public final String toString() {
        long j5 = f9603b;
        long j9 = this.f9605a;
        if (j9 == j5) {
            return "DpOffset.Unspecified";
        }
        StringBuilder sb = new StringBuilder("(");
        if (j9 == j5) {
            throw new IllegalStateException("DpOffset is unspecified".toString());
        }
        sb.append((Object) d.b(Float.intBitsToFloat((int) (j9 >> 32))));
        sb.append(", ");
        if (j9 == j5) {
            throw new IllegalStateException("DpOffset is unspecified".toString());
        }
        sb.append((Object) d.b(Float.intBitsToFloat((int) (4294967295L & j9))));
        sb.append(')');
        return sb.toString();
    }
}
