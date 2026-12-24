package y3;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 extends v1.u {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f10747w = true;

    public float m(View view) {
        if (f10747w) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f10747w = false;
            }
        }
        return view.getAlpha();
    }

    public void n(View view, float f9) {
        if (f10747w) {
            try {
                view.setTransitionAlpha(f9);
                return;
            } catch (NoSuchMethodError unused) {
                f10747w = false;
            }
        }
        view.setAlpha(f9);
    }
}
