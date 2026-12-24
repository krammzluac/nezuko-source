package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class z0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f1156a = new int[2];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f1157b = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    @Override // androidx.compose.ui.platform.y0
    public final void a(View view, float[] fArr) {
        v4.d.m(view, "view");
        v4.d.m(fArr, "matrix");
        s0.z.f(fArr);
        c(view, fArr);
    }

    public final void b(float[] fArr, float f9, float f10) {
        float[] fArr2 = this.f1157b;
        s0.z.f(fArr2);
        s0.z.g(fArr2, f9, f10);
        j1.f(fArr, fArr2);
    }

    public final void c(View view, float[] fArr) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            c((View) parent, fArr);
            b(fArr, -view.getScrollX(), -view.getScrollY());
            b(fArr, view.getLeft(), view.getTop());
        } else {
            int[] iArr = this.f1156a;
            view.getLocationInWindow(iArr);
            b(fArr, -view.getScrollX(), -view.getScrollY());
            b(fArr, iArr[0], iArr[1]);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        float[] fArr2 = this.f1157b;
        androidx.compose.ui.graphics.a.j(matrix, fArr2);
        j1.f(fArr, fArr2);
    }
}
