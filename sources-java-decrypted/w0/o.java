package w0;

/* JADX INFO: loaded from: classes.dex */
public final class o extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9555b;

    public o(float f9) {
        super(false, 3);
        this.f9555b = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Float.compare(this.f9555b, ((o) obj).f9555b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9555b);
    }

    public final String toString() {
        return a2.a.p(new StringBuilder("RelativeHorizontalTo(dx="), this.f9555b, ')');
    }
}
