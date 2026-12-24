package q;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f7288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f7289b;

    public s(double d9, double d10) {
        this.f7288a = d9;
        this.f7289b = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Double.compare(this.f7288a, sVar.f7288a) == 0 && Double.compare(this.f7289b, sVar.f7289b) == 0;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f7288a);
        int i9 = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f7289b);
        return i9 + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.f7288a + ", _imaginary=" + this.f7289b + ')';
    }
}
