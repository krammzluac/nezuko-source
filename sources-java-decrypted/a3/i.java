package a3;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f297i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f298j;

    public i() {
        this.f289a = Math.sqrt(1500.0d);
        this.f290b = 0.5d;
        this.f291c = false;
        this.f297i = Double.MAX_VALUE;
        this.f298j = new f();
    }

    public final f a(double d9, double d10, long j5) {
        double dCos;
        double dPow;
        if (!this.f291c) {
            if (this.f297i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d11 = this.f290b;
            if (d11 > 1.0d) {
                double d12 = this.f289a;
                this.f294f = (Math.sqrt((d11 * d11) - 1.0d) * d12) + ((-d11) * d12);
                double d13 = this.f290b;
                double d14 = this.f289a;
                this.f295g = ((-d13) * d14) - (Math.sqrt((d13 * d13) - 1.0d) * d14);
            } else if (d11 >= 0.0d && d11 < 1.0d) {
                this.f296h = Math.sqrt(1.0d - (d11 * d11)) * this.f289a;
            }
            this.f291c = true;
        }
        double d15 = j5 / 1000.0d;
        double d16 = d9 - this.f297i;
        double d17 = this.f290b;
        if (d17 > 1.0d) {
            double d18 = this.f295g;
            double d19 = this.f294f;
            double d20 = d16 - (((d18 * d16) - d10) / (d18 - d19));
            double d21 = ((d16 * d18) - d10) / (d18 - d19);
            dPow = (Math.pow(2.718281828459045d, this.f294f * d15) * d21) + (Math.pow(2.718281828459045d, d18 * d15) * d20);
            double d22 = this.f295g;
            double dPow2 = Math.pow(2.718281828459045d, d22 * d15) * d20 * d22;
            double d23 = this.f294f;
            dCos = (Math.pow(2.718281828459045d, d23 * d15) * d21 * d23) + dPow2;
        } else if (d17 == 1.0d) {
            double d24 = this.f289a;
            double d25 = (d24 * d16) + d10;
            double d26 = (d25 * d15) + d16;
            double dPow3 = Math.pow(2.718281828459045d, (-d24) * d15) * d26;
            double dPow4 = Math.pow(2.718281828459045d, (-this.f289a) * d15) * d26;
            double d27 = this.f289a;
            dCos = (Math.pow(2.718281828459045d, (-d27) * d15) * d25) + (dPow4 * (-d27));
            dPow = dPow3;
        } else {
            double d28 = 1.0d / this.f296h;
            double d29 = this.f289a;
            double d30 = ((d17 * d29 * d16) + d10) * d28;
            double dSin = ((Math.sin(this.f296h * d15) * d30) + (Math.cos(this.f296h * d15) * d16)) * Math.pow(2.718281828459045d, (-d17) * d29 * d15);
            double d31 = this.f289a;
            double d32 = this.f290b;
            double d33 = (-d31) * dSin * d32;
            double dPow5 = Math.pow(2.718281828459045d, (-d32) * d31 * d15);
            double d34 = this.f296h;
            double dSin2 = Math.sin(d34 * d15) * (-d34) * d16;
            double d35 = this.f296h;
            dCos = (((Math.cos(d35 * d15) * d30 * d35) + dSin2) * dPow5) + d33;
            dPow = dSin;
        }
        float f9 = (float) (dPow + this.f297i);
        f fVar = this.f298j;
        fVar.f266a = f9;
        fVar.f267b = (float) dCos;
        return fVar;
    }

    public i(float f9) {
        this.f289a = Math.sqrt(1500.0d);
        this.f290b = 0.5d;
        this.f291c = false;
        this.f298j = new f();
        this.f297i = f9;
    }
}
