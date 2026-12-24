package w0;

/* JADX INFO: loaded from: classes.dex */
public final class s extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9567b;

    public s(float f9) {
        super(false, 3);
        this.f9567b = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && Float.compare(this.f9567b, ((s) obj).f9567b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9567b);
    }

    public final String toString() {
        return a2.a.p(new StringBuilder("VerticalTo(y="), this.f9567b, ')');
    }
}
