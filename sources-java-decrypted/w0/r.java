package w0;

/* JADX INFO: loaded from: classes.dex */
public final class r extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9565b;

    public r(float f9) {
        super(false, 3);
        this.f9565b = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && Float.compare(this.f9565b, ((r) obj).f9565b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9565b);
    }

    public final String toString() {
        return a2.a.p(new StringBuilder("RelativeVerticalTo(dy="), this.f9565b, ')');
    }
}
