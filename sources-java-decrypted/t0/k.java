package t0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends d {
    @Override // t0.d
    public final float a(int i9) {
        return i9 == 0 ? 100.0f : 128.0f;
    }

    @Override // t0.d
    public final float b(int i9) {
        return i9 == 0 ? 0.0f : -128.0f;
    }

    @Override // t0.d
    public final long d(float f9, float f10, float f11) {
        float fT = (v4.d.t(f9, 0.0f, 100.0f) + 16.0f) / 116.0f;
        float fT2 = (v4.d.t(f9, -128.0f, 128.0f) * 0.002f) + fT;
        float f12 = fT2 > 0.20689656f ? fT2 * fT2 * fT2 : (fT2 - 0.13793103f) * 0.12841855f;
        float f13 = fT > 0.20689656f ? fT * fT * fT : (fT - 0.13793103f) * 0.12841855f;
        float[] fArr = j.f8753e;
        return (((long) Float.floatToIntBits(f12 * fArr[0])) << 32) | (((long) Float.floatToIntBits(f13 * fArr[1])) & 4294967295L);
    }

    @Override // t0.d
    public final float e(float f9, float f10, float f11) {
        float fT = ((v4.d.t(f9, 0.0f, 100.0f) + 16.0f) / 116.0f) - (v4.d.t(f11, -128.0f, 128.0f) * 0.005f);
        return (fT > 0.20689656f ? fT * fT * fT : 0.12841855f * (fT - 0.13793103f)) * j.f8753e[2];
    }

    @Override // t0.d
    public final long f(float f9, float f10, float f11, float f12, d dVar) {
        v4.d.m(dVar, "colorSpace");
        float[] fArr = j.f8753e;
        float f13 = f9 / fArr[0];
        float f14 = f10 / fArr[1];
        float f15 = f11 / fArr[2];
        float fPow = f13 > 0.008856452f ? (float) Math.pow(f13, 0.33333334f) : (f13 * 7.787037f) + 0.13793103f;
        float fPow2 = f14 > 0.008856452f ? (float) Math.pow(f14, 0.33333334f) : (f14 * 7.787037f) + 0.13793103f;
        return androidx.compose.ui.graphics.a.a(v4.d.t((116.0f * fPow2) - 16.0f, 0.0f, 100.0f), v4.d.t((fPow - fPow2) * 500.0f, -128.0f, 128.0f), v4.d.t((fPow2 - (f15 > 0.008856452f ? (float) Math.pow(f15, 0.33333334f) : (f15 * 7.787037f) + 0.13793103f)) * 200.0f, -128.0f, 128.0f), f12, dVar);
    }
}
