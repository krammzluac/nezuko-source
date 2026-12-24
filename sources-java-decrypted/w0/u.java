package w0;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9571a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9572b = 0.0f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Float.compare(this.f9571a, uVar.f9571a) == 0 && Float.compare(this.f9572b, uVar.f9572b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9572b) + (Float.floatToIntBits(this.f9571a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PathPoint(x=");
        sb.append(this.f9571a);
        sb.append(", y=");
        return a2.a.p(sb, this.f9572b, ')');
    }
}
