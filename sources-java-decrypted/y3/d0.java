package y3;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class d0 extends c0 {
    public static boolean z = true;

    @Override // v1.u
    public void k(View view, int i9, int i10, int i11, int i12) {
        if (z) {
            try {
                view.setLeftTopRightBottom(i9, i10, i11, i12);
            } catch (NoSuchMethodError unused) {
                z = false;
            }
        }
    }
}
