package r;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s0.n f7709b;

    public s(float f9, s0.g0 g0Var) {
        this.f7708a = f9;
        this.f7709b = g0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return w1.d.a(this.f7708a, sVar.f7708a) && v4.d.c(this.f7709b, sVar.f7709b);
    }

    public final int hashCode() {
        return this.f7709b.hashCode() + (Float.floatToIntBits(this.f7708a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) w1.d.b(this.f7708a)) + ", brush=" + this.f7709b + ')';
    }
}
