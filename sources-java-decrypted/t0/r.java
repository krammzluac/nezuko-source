package t0;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8785b;

    public r(float f9, float f10) {
        this.f8784a = f9;
        this.f8785b = f10;
    }

    public final float[] a() {
        float f9 = this.f8784a;
        float f10 = this.f8785b;
        return new float[]{f9 / f10, 1.0f, ((1.0f - f9) - f10) / f10};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Float.compare(this.f8784a, rVar.f8784a) == 0 && Float.compare(this.f8785b, rVar.f8785b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f8785b) + (Float.floatToIntBits(this.f8784a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.f8784a);
        sb.append(", y=");
        return a2.a.p(sb, this.f8785b, ')');
    }
}
