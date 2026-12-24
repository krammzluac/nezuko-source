package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends j7.i implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final c1 f931t = new c1(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c1 f932u = new c1(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final c1 f933v = new c1(2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f934s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1(int i9) {
        super(2);
        this.f934s = i9;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f934s) {
            case 0:
                c0.m mVar = (c0.m) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    c0.d0 d0Var = (c0.d0) mVar;
                    if (d0Var.x()) {
                        d0Var.P();
                    }
                }
                break;
            case 1:
                g1 g1Var = (g1) obj;
                Matrix matrix = (Matrix) obj2;
                v4.d.m(g1Var, "rn");
                v4.d.m(matrix, "matrix");
                g1Var.H(matrix);
                break;
            default:
                View view = (View) obj;
                Matrix matrix2 = (Matrix) obj2;
                v4.d.m(view, "view");
                v4.d.m(matrix2, "matrix");
                matrix2.set(view.getMatrix());
                break;
        }
        return lVar;
    }
}
