package n0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6629a;

    public e(float f9) {
        this.f6629a = f9;
    }

    public final int a(int i9, w1.i iVar) {
        v4.d.m(iVar, "layoutDirection");
        float f9 = i9 / 2.0f;
        w1.i iVar2 = w1.i.f9613s;
        float f10 = this.f6629a;
        if (iVar != iVar2) {
            f10 *= -1;
        }
        return i8.d.X((1 + f10) * f9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f6629a, ((e) obj).f6629a) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f6629a);
    }

    public final String toString() {
        return a2.a.p(new StringBuilder("Horizontal(bias="), this.f6629a, ')');
    }
}
