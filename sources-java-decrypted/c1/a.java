package c1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2682b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2681a == aVar.f2681a && Float.compare(this.f2682b, aVar.f2682b) == 0;
    }

    public final int hashCode() {
        long j5 = this.f2681a;
        return Float.floatToIntBits(this.f2682b) + (((int) (j5 ^ (j5 >>> 32))) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataPointAtTime(time=");
        sb.append(this.f2681a);
        sb.append(", dataPoint=");
        return a2.a.p(sb, this.f2682b, ')');
    }
}
