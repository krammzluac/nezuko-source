package w1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f9600s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f9601t;

    public c(float f9, float f10) {
        this.f9600s = f9;
        this.f9601t = f10;
    }

    @Override // w1.b
    public final float D(int i9) {
        return i9 / this.f9600s;
    }

    @Override // w1.b
    public final float E(float f9) {
        return f9 / this.f9600s;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f9600s, cVar.f9600s) == 0 && Float.compare(this.f9601t, cVar.f9601t) == 0;
    }

    @Override // w1.b
    public final /* synthetic */ int g(float f9) {
        return y1.b(f9, this);
    }

    @Override // w1.b
    public final float getDensity() {
        return this.f9600s;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9601t) + (Float.floatToIntBits(this.f9600s) * 31);
    }

    @Override // w1.b
    public final float k() {
        return this.f9601t;
    }

    @Override // w1.b
    public final /* synthetic */ long p(long j5) {
        return y1.e(j5, this);
    }

    @Override // w1.b
    public final float r(float f9) {
        return getDensity() * f9;
    }

    @Override // w1.b
    public final /* synthetic */ float s(long j5) {
        return y1.d(j5, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.f9600s);
        sb.append(", fontScale=");
        return a2.a.p(sb, this.f9601t, ')');
    }
}
