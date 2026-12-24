package q;

/* JADX INFO: loaded from: classes.dex */
public final class t implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7295a;

    public t(float f9) {
        this.f7295a = f9;
        if (Float.isNaN(0.4f) || Float.isNaN(0.0f) || Float.isNaN(f9) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException(("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: 0.4, 0.0, " + f9 + ", 1.0.").toString());
        }
    }

    public static float b(float f9, float f10, float f11) {
        float f12 = 3;
        float f13 = 1 - f11;
        return (f11 * f11 * f11) + (f12 * f10 * f13 * f11 * f11) + (f9 * f12 * f13 * f13 * f11);
    }

    @Override // q.w
    public final float a(float f9) {
        if (f9 <= 0.0f || f9 >= 1.0f) {
            return f9;
        }
        float f10 = 0.0f;
        float f11 = 1.0f;
        while (true) {
            float f12 = (f10 + f11) / 2;
            float fB = b(0.4f, this.f7295a, f12);
            if (Math.abs(f9 - fB) < 0.001f) {
                return b(0.0f, 1.0f, f12);
            }
            if (fB < f9) {
                f10 = f12;
            } else {
                f11 = f12;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            t tVar = (t) obj;
            tVar.getClass();
            if (this.f7295a == tVar.f7295a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(1.0f) + a2.a.i(this.f7295a, a2.a.i(0.0f, Float.floatToIntBits(0.4f) * 31, 31), 31);
    }
}
