package w0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f9553g;

    public n(float f9, float f10, float f11, float f12, float f13, float f14) {
        super(true, 2);
        this.f9548b = f9;
        this.f9549c = f10;
        this.f9550d = f11;
        this.f9551e = f12;
        this.f9552f = f13;
        this.f9553g = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Float.compare(this.f9548b, nVar.f9548b) == 0 && Float.compare(this.f9549c, nVar.f9549c) == 0 && Float.compare(this.f9550d, nVar.f9550d) == 0 && Float.compare(this.f9551e, nVar.f9551e) == 0 && Float.compare(this.f9552f, nVar.f9552f) == 0 && Float.compare(this.f9553g, nVar.f9553g) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9553g) + a2.a.i(this.f9552f, a2.a.i(this.f9551e, a2.a.i(this.f9550d, a2.a.i(this.f9549c, Float.floatToIntBits(this.f9548b) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeCurveTo(dx1=");
        sb.append(this.f9548b);
        sb.append(", dy1=");
        sb.append(this.f9549c);
        sb.append(", dx2=");
        sb.append(this.f9550d);
        sb.append(", dy2=");
        sb.append(this.f9551e);
        sb.append(", dx3=");
        sb.append(this.f9552f);
        sb.append(", dy3=");
        return a2.a.p(sb, this.f9553g, ')');
    }
}
