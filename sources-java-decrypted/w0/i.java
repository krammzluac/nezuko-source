package w0;

/* JADX INFO: loaded from: classes.dex */
public final class i extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f9527g;

    public i(float f9, float f10, float f11, float f12, float f13, float f14) {
        super(true, 2);
        this.f9522b = f9;
        this.f9523c = f10;
        this.f9524d = f11;
        this.f9525e = f12;
        this.f9526f = f13;
        this.f9527g = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.f9522b, iVar.f9522b) == 0 && Float.compare(this.f9523c, iVar.f9523c) == 0 && Float.compare(this.f9524d, iVar.f9524d) == 0 && Float.compare(this.f9525e, iVar.f9525e) == 0 && Float.compare(this.f9526f, iVar.f9526f) == 0 && Float.compare(this.f9527g, iVar.f9527g) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9527g) + a2.a.i(this.f9526f, a2.a.i(this.f9525e, a2.a.i(this.f9524d, a2.a.i(this.f9523c, Float.floatToIntBits(this.f9522b) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CurveTo(x1=");
        sb.append(this.f9522b);
        sb.append(", y1=");
        sb.append(this.f9523c);
        sb.append(", x2=");
        sb.append(this.f9524d);
        sb.append(", y2=");
        sb.append(this.f9525e);
        sb.append(", x3=");
        sb.append(this.f9526f);
        sb.append(", y3=");
        return a2.a.p(sb, this.f9527g, ')');
    }
}
