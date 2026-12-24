package u;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8858d;

    public f0(float f9, float f10, float f11, float f12) {
        this.f8855a = f9;
        this.f8856b = f10;
        this.f8857c = f11;
        this.f8858d = f12;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return w1.d.a(this.f8855a, f0Var.f8855a) && w1.d.a(this.f8856b, f0Var.f8856b) && w1.d.a(this.f8857c, f0Var.f8857c) && w1.d.a(this.f8858d, f0Var.f8858d);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f8858d) + a2.a.i(this.f8857c, a2.a.i(this.f8856b, Float.floatToIntBits(this.f8855a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) w1.d.b(this.f8855a)) + ", top=" + ((Object) w1.d.b(this.f8856b)) + ", end=" + ((Object) w1.d.b(this.f8857c)) + ", bottom=" + ((Object) w1.d.b(this.f8858d)) + ')';
    }
}
