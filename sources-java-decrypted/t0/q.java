package t0;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f8777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f8778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f8779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f8780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f8781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f8782f = 0.0d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f8783g = 0.0d;

    public q(double d9, double d10, double d11, double d12, double d13) {
        this.f8777a = d9;
        this.f8778b = d10;
        this.f8779c = d11;
        this.f8780d = d12;
        this.f8781e = d13;
        if (Double.isNaN(d10) || Double.isNaN(d11) || Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(0.0d) || Double.isNaN(0.0d) || Double.isNaN(d9)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d13 < 0.0d || d13 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d13);
        }
        if (d13 == 0.0d && (d10 == 0.0d || d9 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d13 >= 1.0d && d12 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d10 == 0.0d || d9 == 0.0d) && d12 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d12 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d10 < 0.0d || d9 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Double.compare(this.f8777a, qVar.f8777a) == 0 && Double.compare(this.f8778b, qVar.f8778b) == 0 && Double.compare(this.f8779c, qVar.f8779c) == 0 && Double.compare(this.f8780d, qVar.f8780d) == 0 && Double.compare(this.f8781e, qVar.f8781e) == 0 && Double.compare(this.f8782f, qVar.f8782f) == 0 && Double.compare(this.f8783g, qVar.f8783g) == 0;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f8777a);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f8778b);
        int i9 = ((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.f8779c);
        int i10 = (i9 + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)))) * 31;
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.f8780d);
        int i11 = (i10 + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)))) * 31;
        long jDoubleToLongBits5 = Double.doubleToLongBits(this.f8781e);
        int i12 = (i11 + ((int) (jDoubleToLongBits5 ^ (jDoubleToLongBits5 >>> 32)))) * 31;
        long jDoubleToLongBits6 = Double.doubleToLongBits(this.f8782f);
        int i13 = (i12 + ((int) (jDoubleToLongBits6 ^ (jDoubleToLongBits6 >>> 32)))) * 31;
        long jDoubleToLongBits7 = Double.doubleToLongBits(this.f8783g);
        return i13 + ((int) (jDoubleToLongBits7 ^ (jDoubleToLongBits7 >>> 32)));
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f8777a + ", a=" + this.f8778b + ", b=" + this.f8779c + ", c=" + this.f8780d + ", d=" + this.f8781e + ", e=" + this.f8782f + ", f=" + this.f8783g + ')';
    }
}
