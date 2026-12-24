package p;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6885b;

    public a(float f9, float f10) {
        this.f6884a = f9;
        this.f6885b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f6884a, aVar.f6884a) == 0 && Float.compare(this.f6885b, aVar.f6885b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f6885b) + (Float.floatToIntBits(this.f6884a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingResult(distanceCoefficient=");
        sb.append(this.f6884a);
        sb.append(", velocityCoefficient=");
        return a2.a.p(sb, this.f6885b, ')');
    }
}
