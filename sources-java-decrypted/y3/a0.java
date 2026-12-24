package y3;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import j.n3;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f10744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n3 f10745b;

    static {
        c0 d0Var;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 29) {
            d0Var = new f0();
        } else if (i9 >= 23) {
            d0Var = new e0();
        } else {
            d0Var = i9 >= 22 ? new d0() : new c0();
        }
        f10744a = d0Var;
        f10745b = new n3(Float.class, "translationAlpha", 6);
        new n3(Rect.class, "clipBounds", 7);
    }

    public static void a(View view, int i9, int i10, int i11, int i12) {
        f10744a.k(view, i9, i10, i11, i12);
    }
}
