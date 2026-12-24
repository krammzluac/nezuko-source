package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a1 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f911a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f912b = new int[2];

    @Override // androidx.compose.ui.platform.y0
    public void a(View view, float[] fArr) {
        v4.d.m(view, "view");
        v4.d.m(fArr, "matrix");
        Matrix matrix = this.f911a;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        while (true) {
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                int[] iArr = this.f912b;
                view.getLocationOnScreen(iArr);
                int i9 = iArr[0];
                int i10 = iArr[1];
                view.getLocationInWindow(iArr);
                matrix.postTranslate(iArr[0] - i9, iArr[1] - i10);
                androidx.compose.ui.graphics.a.j(matrix, fArr);
                return;
            }
            view = (View) parent;
        }
    }
}
