package w0;

/* JADX INFO: loaded from: classes.dex */
public final class p extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9558c;

    public p(float f9, float f10) {
        super(false, 3);
        this.f9557b = f9;
        this.f9558c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Float.compare(this.f9557b, pVar.f9557b) == 0 && Float.compare(this.f9558c, pVar.f9558c) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9558c) + (Float.floatToIntBits(this.f9557b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeLineTo(dx=");
        sb.append(this.f9557b);
        sb.append(", dy=");
        return a2.a.p(sb, this.f9558c, ')');
    }
}
