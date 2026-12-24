package y3;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class e0 extends d0 {
    public static boolean A = true;

    @Override // v1.u
    public void l(View view, int i9) {
        if (Build.VERSION.SDK_INT == 28) {
            super.l(view, i9);
        } else if (A) {
            try {
                view.setTransitionVisibility(i9);
            } catch (NoSuchMethodError unused) {
                A = false;
            }
        }
    }
}
