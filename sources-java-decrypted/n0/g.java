package n0;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6632c;

    public g(float f9, float f10) {
        this.f6631b = f9;
        this.f6632c = f10;
    }

    public final long a(long j5, long j9, w1.i iVar) {
        v4.d.m(iVar, "layoutDirection");
        float f9 = (((int) (j9 >> 32)) - ((int) (j5 >> 32))) / 2.0f;
        float f10 = (((int) (j9 & 4294967295L)) - ((int) (j5 & 4294967295L))) / 2.0f;
        w1.i iVar2 = w1.i.f9613s;
        float f11 = this.f6631b;
        if (iVar != iVar2) {
            f11 *= -1;
        }
        float f12 = 1;
        return a6.b.c(i8.d.X((f11 + f12) * f9), i8.d.X((f12 + this.f6632c) * f10));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f6631b, gVar.f6631b) == 0 && Float.compare(this.f6632c, gVar.f6632c) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f6632c) + (Float.floatToIntBits(this.f6631b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.f6631b);
        sb.append(", verticalBias=");
        return a2.a.p(sb, this.f6632c, ')');
    }
}
