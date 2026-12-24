package v1;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f9116c = new q(1.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9118b;

    public q(float f9, float f10) {
        this.f9117a = f9;
        this.f9118b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f9117a == qVar.f9117a && this.f9118b == qVar.f9118b;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9118b) + (Float.floatToIntBits(this.f9117a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextGeometricTransform(scaleX=");
        sb.append(this.f9117a);
        sb.append(", skewX=");
        return a2.a.p(sb, this.f9118b, ')');
    }
}
