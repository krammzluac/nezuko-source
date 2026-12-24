package y3;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class c0 extends b0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static boolean f10748x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static boolean f10749y = true;

    public void o(View view, Matrix matrix) {
        if (f10748x) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f10748x = false;
            }
        }
    }

    public void p(View view, Matrix matrix) {
        if (f10749y) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f10749y = false;
            }
        }
    }
}
