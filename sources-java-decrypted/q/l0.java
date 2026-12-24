package q;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f7232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f7234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f7235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f7236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f7237g;

    public final long a(float f9, float f10, long j5) {
        double dCos;
        double dExp;
        if (!this.f7233c) {
            if (this.f7231a == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f11 = this.f7237g;
            double d9 = f11;
            double d10 = d9 * d9;
            if (f11 > 1.0f) {
                double d11 = this.f7232b;
                double d12 = d10 - ((double) 1);
                this.f7234d = (Math.sqrt(d12) * d11) + (((double) (-f11)) * d11);
                double d13 = -this.f7237g;
                double d14 = this.f7232b;
                this.f7235e = (d13 * d14) - (Math.sqrt(d12) * d14);
            } else if (f11 >= 0.0f && f11 < 1.0f) {
                this.f7236f = Math.sqrt(((double) 1) - d10) * this.f7232b;
            }
            this.f7233c = true;
        }
        float f12 = f9 - this.f7231a;
        double d15 = j5 / 1000.0d;
        float f13 = this.f7237g;
        if (f13 > 1.0f) {
            double d16 = f12;
            double d17 = this.f7235e;
            double d18 = f10;
            double d19 = this.f7234d;
            double d20 = d16 - (((d17 * d16) - d18) / (d17 - d19));
            double d21 = ((d16 * d17) - d18) / (d17 - d19);
            dExp = (Math.exp(this.f7234d * d15) * d21) + (Math.exp(d17 * d15) * d20);
            double d22 = this.f7235e;
            double dExp2 = Math.exp(d22 * d15) * d20 * d22;
            double d23 = this.f7234d;
            dCos = (Math.exp(d23 * d15) * d21 * d23) + dExp2;
        } else if (f13 == 1.0f) {
            double d24 = this.f7232b;
            double d25 = f12;
            double d26 = (d24 * d25) + ((double) f10);
            double d27 = (d26 * d15) + d25;
            dExp = Math.exp((-d24) * d15) * d27;
            double dExp3 = Math.exp((-this.f7232b) * d15) * d27;
            double d28 = this.f7232b;
            dCos = (Math.exp((-d28) * d15) * d26) + (dExp3 * (-d28));
        } else {
            double d29 = ((double) 1) / this.f7236f;
            double d30 = this.f7232b;
            double d31 = f12;
            double d32 = ((((double) f13) * d30 * d31) + ((double) f10)) * d29;
            double dExp4 = Math.exp(((double) (-f13)) * d30 * d15) * ((Math.sin(this.f7236f * d15) * d32) + (Math.cos(this.f7236f * d15) * d31));
            double d33 = this.f7232b;
            float f14 = this.f7237g;
            double d34 = (-d33) * dExp4 * ((double) f14);
            double dExp5 = Math.exp(((double) (-f14)) * d33 * d15);
            double d35 = this.f7236f;
            double dSin = Math.sin(d35 * d15) * (-d35) * d31;
            double d36 = this.f7236f;
            dCos = (((Math.cos(d36 * d15) * d32 * d36) + dSin) * dExp5) + d34;
            dExp = dExp4;
        }
        return (((long) Float.floatToIntBits((float) dCos)) & 4294967295L) | (Float.floatToIntBits((float) (dExp + ((double) this.f7231a))) << 32);
    }
}
