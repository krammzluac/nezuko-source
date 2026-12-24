package t0;

/* JADX INFO: loaded from: classes.dex */
public final class l extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f8754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[] f8755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float[] f8756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float[] f8757g;

    static {
        float[] fArrI0 = q4.a.i0(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, q4.a.z(b.f8708b.f8709a, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f8754d = fArrI0;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f8755e = fArr;
        f8756f = q4.a.a0(fArrI0);
        f8757g = q4.a.a0(fArr);
    }

    @Override // t0.d
    public final float a(int i9) {
        return i9 == 0 ? 1.0f : 0.5f;
    }

    @Override // t0.d
    public final float b(int i9) {
        return i9 == 0 ? 0.0f : -0.5f;
    }

    @Override // t0.d
    public final long d(float f9, float f10, float f11) {
        float fT = v4.d.t(f9, 0.0f, 1.0f);
        float fT2 = v4.d.t(f10, -0.5f, 0.5f);
        float fT3 = v4.d.t(f11, -0.5f, 0.5f);
        float[] fArr = f8757g;
        float fL0 = q4.a.l0(fArr, fT, fT2, fT3);
        float fM0 = q4.a.m0(fArr, fT, fT2, fT3);
        float fN0 = q4.a.n0(fArr, fT, fT2, fT3);
        float f12 = fL0 * fL0 * fL0;
        float f13 = fM0 * fM0 * fM0;
        float f14 = fN0 * fN0 * fN0;
        float[] fArr2 = f8756f;
        float fL1 = q4.a.l0(fArr2, f12, f13, f14);
        float fM1 = q4.a.m0(fArr2, f12, f13, f14);
        return (((long) Float.floatToIntBits(fL1)) << 32) | (((long) Float.floatToIntBits(fM1)) & 4294967295L);
    }

    @Override // t0.d
    public final float e(float f9, float f10, float f11) {
        float fT = v4.d.t(f9, 0.0f, 1.0f);
        float fT2 = v4.d.t(f10, -0.5f, 0.5f);
        float fT3 = v4.d.t(f11, -0.5f, 0.5f);
        float[] fArr = f8757g;
        float fL0 = q4.a.l0(fArr, fT, fT2, fT3);
        float fM0 = q4.a.m0(fArr, fT, fT2, fT3);
        float fN0 = q4.a.n0(fArr, fT, fT2, fT3);
        float f12 = fN0 * fN0 * fN0;
        return q4.a.n0(f8756f, fL0 * fL0 * fL0, fM0 * fM0 * fM0, f12);
    }

    @Override // t0.d
    public final long f(float f9, float f10, float f11, float f12, d dVar) {
        v4.d.m(dVar, "colorSpace");
        float[] fArr = f8754d;
        float fL0 = q4.a.l0(fArr, f9, f10, f11);
        float fM0 = q4.a.m0(fArr, f9, f10, f11);
        float fN0 = q4.a.n0(fArr, f9, f10, f11);
        double d9 = 0.33333334f;
        float fSignum = Math.signum(fL0) * ((float) Math.pow(Math.abs(fL0), d9));
        float fSignum2 = Math.signum(fM0) * ((float) Math.pow(Math.abs(fM0), d9));
        float fSignum3 = Math.signum(fN0) * ((float) Math.pow(Math.abs(fN0), d9));
        float[] fArr2 = f8755e;
        return androidx.compose.ui.graphics.a.a(q4.a.l0(fArr2, fSignum, fSignum2, fSignum3), q4.a.m0(fArr2, fSignum, fSignum2, fSignum3), q4.a.n0(fArr2, fSignum, fSignum2, fSignum3), f12, dVar);
    }
}
