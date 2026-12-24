package n0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6630a;

    public f(float f9) {
        this.f6630a = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Float.compare(this.f6630a, ((f) obj).f6630a) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f6630a);
    }

    public final String toString() {
        return a2.a.p(new StringBuilder("Vertical(bias="), this.f6630a, ')');
    }
}
