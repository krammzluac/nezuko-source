package w0;

/* JADX INFO: loaded from: classes.dex */
public final class q extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9563e;

    public q(float f9, float f10, float f11, float f12) {
        super(true, 2);
        this.f9560b = f9;
        this.f9561c = f10;
        this.f9562d = f11;
        this.f9563e = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Float.compare(this.f9560b, qVar.f9560b) == 0 && Float.compare(this.f9561c, qVar.f9561c) == 0 && Float.compare(this.f9562d, qVar.f9562d) == 0 && Float.compare(this.f9563e, qVar.f9563e) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9563e) + a2.a.i(this.f9562d, a2.a.i(this.f9561c, Float.floatToIntBits(this.f9560b) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        sb.append(this.f9560b);
        sb.append(", dy1=");
        sb.append(this.f9561c);
        sb.append(", dx2=");
        sb.append(this.f9562d);
        sb.append(", dy2=");
        return a2.a.p(sb, this.f9563e, ')');
    }
}
