package w0;

/* JADX INFO: loaded from: classes.dex */
public final class m extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9546e;

    public m(float f9, float f10, float f11, float f12) {
        super(true, 2);
        this.f9543b = f9;
        this.f9544c = f10;
        this.f9545d = f11;
        this.f9546e = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Float.compare(this.f9543b, mVar.f9543b) == 0 && Float.compare(this.f9544c, mVar.f9544c) == 0 && Float.compare(this.f9545d, mVar.f9545d) == 0 && Float.compare(this.f9546e, mVar.f9546e) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9546e) + a2.a.i(this.f9545d, a2.a.i(this.f9544c, Float.floatToIntBits(this.f9543b) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
        sb.append(this.f9543b);
        sb.append(", y1=");
        sb.append(this.f9544c);
        sb.append(", x2=");
        sb.append(this.f9545d);
        sb.append(", y2=");
        return a2.a.p(sb, this.f9546e, ')');
    }
}
