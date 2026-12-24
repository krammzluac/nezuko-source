package j;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class q2 extends k2 implements l2 {
    public static final Method W;
    public l2 V;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                W = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // j.l2
    public final void e(i.o oVar, i.q qVar) {
        l2 l2Var = this.V;
        if (l2Var != null) {
            l2Var.e(oVar, qVar);
        }
    }

    @Override // j.l2
    public final void l(i.o oVar, MenuItem menuItem) {
        l2 l2Var = this.V;
        if (l2Var != null) {
            l2Var.l(oVar, menuItem);
        }
    }

    @Override // j.k2
    public final x1 q(Context context, boolean z) {
        p2 p2Var = new p2(context, z);
        p2Var.setHoverListener(this);
        return p2Var;
    }
}
