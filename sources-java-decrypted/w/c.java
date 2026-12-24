package w;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9402a;

    public c(float f9) {
        this.f9402a = f9;
    }

    @Override // w.b
    public final float a(long j5, w1.b bVar) {
        v4.d.m(bVar, "density");
        return bVar.r(this.f9402a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && w1.d.a(this.f9402a, ((c) obj).f9402a);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9402a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f9402a + ".dp)";
    }
}
