package w0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9535b;

    public j(float f9) {
        super(false, 3);
        this.f9535b = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Float.compare(this.f9535b, ((j) obj).f9535b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9535b);
    }

    public final String toString() {
        return a2.a.p(new StringBuilder("HorizontalTo(x="), this.f9535b, ')');
    }
}
