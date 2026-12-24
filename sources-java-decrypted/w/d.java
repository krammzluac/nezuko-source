package w;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9403a;

    public d(float f9) {
        this.f9403a = f9;
        if (f9 < 0.0f || f9 > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // w.b
    public final float a(long j5, w1.b bVar) {
        v4.d.m(bVar, "density");
        return (this.f9403a / 100.0f) * r0.f.c(j5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Float.compare(this.f9403a, ((d) obj).f9403a) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9403a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f9403a + "%)";
    }
}
