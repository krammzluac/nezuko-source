package z4;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f11079a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f3.b f11080b = new f3.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f3.a f11081c = new f3.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f3.c f11082d = new f3.c();

    static {
        new DecelerateInterpolator();
    }

    public static float a(float f9, float f10, float f11) {
        return ((f10 - f9) * f11) + f9;
    }

    public static float b(float f9, float f10, float f11, float f12, float f13) {
        if (f13 <= f11) {
            return f9;
        }
        return f13 >= f12 ? f10 : a(f9, f10, (f13 - f11) / (f12 - f11));
    }

    public static int c(float f9, int i9, int i10) {
        return Math.round(f9 * (i10 - i9)) + i9;
    }
}
