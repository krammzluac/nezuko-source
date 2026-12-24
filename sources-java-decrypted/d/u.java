package d;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
import r2.k1;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class u extends k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3773b;

    public /* synthetic */ u(int i9, Object obj) {
        this.f3772a = i9;
        this.f3773b = obj;
    }

    @Override // r2.j1
    public final void a() {
        int i9 = this.f3772a;
        Object obj = this.f3773b;
        switch (i9) {
            case 0:
                s sVar = (s) obj;
                sVar.f3769t.G.setAlpha(1.0f);
                c0 c0Var = sVar.f3769t;
                c0Var.J.d(null);
                c0Var.J = null;
                break;
            case 1:
                c0 c0Var2 = (c0) obj;
                c0Var2.G.setAlpha(1.0f);
                c0Var2.J.d(null);
                c0Var2.J = null;
                break;
            default:
                v vVar = (v) obj;
                vVar.f3775b.G.setVisibility(8);
                c0 c0Var3 = vVar.f3775b;
                PopupWindow popupWindow = c0Var3.H;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (c0Var3.G.getParent() instanceof View) {
                    View view = (View) c0Var3.G.getParent();
                    WeakHashMap weakHashMap = y0.f7923a;
                    r2.l0.c(view);
                }
                c0Var3.G.e();
                c0Var3.J.d(null);
                c0Var3.J = null;
                ViewGroup viewGroup = c0Var3.L;
                WeakHashMap weakHashMap2 = y0.f7923a;
                r2.l0.c(viewGroup);
                break;
        }
    }

    @Override // r2.k1, r2.j1
    public final void c() {
        int i9 = this.f3772a;
        Object obj = this.f3773b;
        switch (i9) {
            case 0:
                ((s) obj).f3769t.G.setVisibility(0);
                break;
            case 1:
                c0 c0Var = (c0) obj;
                c0Var.G.setVisibility(0);
                if (c0Var.G.getParent() instanceof View) {
                    View view = (View) c0Var.G.getParent();
                    WeakHashMap weakHashMap = y0.f7923a;
                    r2.l0.c(view);
                }
                break;
        }
    }
}
