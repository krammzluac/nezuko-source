package y3;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends e0 {
    @Override // y3.d0, v1.u
    public final void k(View view, int i9, int i10, int i11, int i12) {
        view.setLeftTopRightBottom(i9, i10, i11, i12);
    }

    @Override // y3.e0, v1.u
    public final void l(View view, int i9) {
        view.setTransitionVisibility(i9);
    }

    @Override // y3.b0
    public final float m(View view) {
        return view.getTransitionAlpha();
    }

    @Override // y3.b0
    public final void n(View view, float f9) {
        view.setTransitionAlpha(f9);
    }

    @Override // y3.c0
    public final void o(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // y3.c0
    public final void p(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
