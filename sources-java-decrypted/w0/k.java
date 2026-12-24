package w0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9538c;

    public k(float f9, float f10) {
        super(false, 3);
        this.f9537b = f9;
        this.f9538c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Float.compare(this.f9537b, kVar.f9537b) == 0 && Float.compare(this.f9538c, kVar.f9538c) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9538c) + (Float.floatToIntBits(this.f9537b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineTo(x=");
        sb.append(this.f9537b);
        sb.append(", y=");
        return a2.a.p(sb, this.f9538c, ')');
    }
}
