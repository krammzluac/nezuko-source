package t0;

/* JADX INFO: loaded from: classes.dex */
public final class s extends d {
    public static float g(float f9) {
        return v4.d.t(f9, -2.0f, 2.0f);
    }

    @Override // t0.d
    public final float a(int i9) {
        return 2.0f;
    }

    @Override // t0.d
    public final float b(int i9) {
        return -2.0f;
    }

    @Override // t0.d
    public final long d(float f9, float f10, float f11) {
        float fG = g(f9);
        return (((long) Float.floatToIntBits(g(f10))) & 4294967295L) | (Float.floatToIntBits(fG) << 32);
    }

    @Override // t0.d
    public final float e(float f9, float f10, float f11) {
        return g(f11);
    }

    @Override // t0.d
    public final long f(float f9, float f10, float f11, float f12, d dVar) {
        v4.d.m(dVar, "colorSpace");
        return androidx.compose.ui.graphics.a.a(g(f9), g(f10), g(f11), f12, dVar);
    }
}
