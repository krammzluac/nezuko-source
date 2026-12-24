package n;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f6620a = Math.cos(Math.toRadians(45.0d));

    public static float a(float f9, float f10, boolean z) {
        if (!z) {
            return f9;
        }
        return (float) (((1.0d - f6620a) * ((double) f10)) + ((double) f9));
    }

    public static float b(float f9, float f10, boolean z) {
        float f11 = f9 * 1.5f;
        if (!z) {
            return f11;
        }
        return (float) (((1.0d - f6620a) * ((double) f10)) + ((double) f11));
    }
}
