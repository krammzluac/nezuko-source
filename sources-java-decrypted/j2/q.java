package j2;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final q f5655k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f5661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f5662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f5663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f5664i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f5665j;

    static {
        float[] fArr = b.f5627c;
        float fC = (float) ((((double) b.c()) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = b.f5625a;
        float f9 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f10 = fArr3[0] * f9;
        float f11 = fArr[1];
        float f12 = (fArr3[1] * f11) + f10;
        float f13 = fArr[2];
        float f14 = (fArr3[2] * f13) + f12;
        float[] fArr4 = fArr2[1];
        float f15 = (fArr4[2] * f13) + (fArr4[1] * f11) + (fArr4[0] * f9);
        float[] fArr5 = fArr2[2];
        float f16 = (f13 * fArr5[2]) + (f11 * fArr5[1]) + (f9 * fArr5[0]);
        float f17 = ((double) 1.0f) >= 0.9d ? 0.69f : 0.655f;
        float fExp = (1.0f - (((float) Math.exp(((-fC) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d9 = fExp;
        if (d9 > 1.0d) {
            fExp = 1.0f;
        } else if (d9 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f14) * fExp) + 1.0f) - fExp, (((100.0f / f15) * fExp) + 1.0f) - fExp, (((100.0f / f16) * fExp) + 1.0f) - fExp};
        float f18 = 1.0f / ((5.0f * fC) + 1.0f);
        float f19 = f18 * f18 * f18 * f18;
        float f20 = 1.0f - f19;
        float fCbrt = (0.1f * f20 * f20 * ((float) Math.cbrt(((double) fC) * 5.0d))) + (f19 * fC);
        float fC2 = b.c() / fArr[1];
        double d10 = fC2;
        float fSqrt = ((float) Math.sqrt(d10)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d10, 0.2d));
        float fPow2 = (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f16)) / 100.0d, 0.42d);
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f14)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f15)) / 100.0d, 0.42d), fPow2};
        float f21 = fArr7[0];
        float f22 = fArr7[1];
        f5655k = new q(fC2, ((((400.0f * fPow2) / (fPow2 + 27.13f)) * 0.05f) + (((f21 * 400.0f) / (f21 + 27.13f)) * 2.0f) + ((f22 * 400.0f) / (f22 + 27.13f))) * fPow, fPow, fPow, f17, 1.0f, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public q(float f9, float f10, float f11, float f12, float f13, float f14, float[] fArr, float f15, float f16, float f17) {
        this.f5661f = f9;
        this.f5656a = f10;
        this.f5657b = f11;
        this.f5658c = f12;
        this.f5659d = f13;
        this.f5660e = f14;
        this.f5662g = fArr;
        this.f5663h = f15;
        this.f5664i = f16;
        this.f5665j = f17;
    }
}
