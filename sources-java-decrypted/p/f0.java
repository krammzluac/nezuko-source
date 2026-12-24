package p;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q.z f6913b;

    public f0(float f9, q.z zVar) {
        this.f6912a = f9;
        this.f6913b = zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Float.compare(this.f6912a, f0Var.f6912a) == 0 && v4.d.c(this.f6913b, f0Var.f6913b);
    }

    public final int hashCode() {
        return this.f6913b.hashCode() + (Float.floatToIntBits(this.f6912a) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.f6912a + ", animationSpec=" + this.f6913b + ')';
    }
}
