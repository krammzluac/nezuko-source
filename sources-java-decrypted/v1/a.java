package v1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9092a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Float.compare(this.f9092a, ((a) obj).f9092a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9092a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f9092a + ')';
    }
}
