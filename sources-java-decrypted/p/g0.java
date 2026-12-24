package p;

/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6919c;

    public g0(float f9, float f10, long j5) {
        this.f6917a = f9;
        this.f6918b = f10;
        this.f6919c = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Float.compare(this.f6917a, g0Var.f6917a) == 0 && Float.compare(this.f6918b, g0Var.f6918b) == 0 && this.f6919c == g0Var.f6919c;
    }

    public final int hashCode() {
        int i9 = a2.a.i(this.f6918b, Float.floatToIntBits(this.f6917a) * 31, 31);
        long j5 = this.f6919c;
        return i9 + ((int) (j5 ^ (j5 >>> 32)));
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.f6917a + ", distance=" + this.f6918b + ", duration=" + this.f6919c + ')';
    }
}
