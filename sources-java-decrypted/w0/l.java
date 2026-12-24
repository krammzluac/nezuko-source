package w0;

/* JADX INFO: loaded from: classes.dex */
public final class l extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9541c;

    public l(float f9, float f10) {
        super(false, 3);
        this.f9540b = f9;
        this.f9541c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Float.compare(this.f9540b, lVar.f9540b) == 0 && Float.compare(this.f9541c, lVar.f9541c) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9541c) + (Float.floatToIntBits(this.f9540b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveTo(x=");
        sb.append(this.f9540b);
        sb.append(", y=");
        return a2.a.p(sb, this.f9541c, ')');
    }
}
