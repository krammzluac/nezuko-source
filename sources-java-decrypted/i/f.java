package i;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import com.nezukosamp.game.R;
import java.util.WeakHashMap;
import r2.d1;
import r2.k0;
import r2.y0;
import s7.x0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5039s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f5040t;

    public /* synthetic */ f(int i9, Object obj) {
        this.f5039s = i9;
        this.f5040t = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager;
        int i9 = this.f5039s;
        Object obj = this.f5040t;
        switch (i9) {
            case 0:
            case 1:
                break;
            case 2:
                v4.d.m(view, "view");
                androidx.compose.ui.platform.h0 h0Var = (androidx.compose.ui.platform.h0) obj;
                h0Var.f995f.addAccessibilityStateChangeListener(h0Var.f996g);
                h0Var.f995f.addTouchExplorationStateChangeListener(h0Var.f997h);
                break;
            case 3:
                v4.d.m(view, "v");
                break;
            case 4:
                v4.d.m(view, "v");
                break;
            default:
                v5.o oVar = (v5.o) obj;
                int i10 = v5.o.O;
                if (oVar.M != null && (accessibilityManager = oVar.L) != null) {
                    WeakHashMap weakHashMap = y0.f7923a;
                    if (k0.b(oVar)) {
                        s2.c.a(accessibilityManager, oVar.M);
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        int i9 = this.f5039s;
        Object obj = this.f5040t;
        switch (i9) {
            case 0:
                i iVar = (i) obj;
                ViewTreeObserver viewTreeObserver = iVar.Q;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        iVar.Q = view.getViewTreeObserver();
                    }
                    iVar.Q.removeGlobalOnLayoutListener(iVar.B);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                h0 h0Var = (h0) obj;
                ViewTreeObserver viewTreeObserver2 = h0Var.H;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        h0Var.H = view.getViewTreeObserver();
                    }
                    h0Var.H.removeGlobalOnLayoutListener(h0Var.B);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                v4.d.m(view, "view");
                androidx.compose.ui.platform.h0 h0Var2 = (androidx.compose.ui.platform.h0) obj;
                h0Var2.f999j.removeCallbacks(h0Var2.D);
                AccessibilityManager accessibilityManager2 = h0Var2.f995f;
                accessibilityManager2.removeAccessibilityStateChangeListener(h0Var2.f996g);
                accessibilityManager2.removeTouchExplorationStateChangeListener(h0Var2.f997h);
                break;
            case 3:
                v4.d.m(view, "v");
                androidx.compose.ui.platform.a aVar = (androidx.compose.ui.platform.a) obj;
                v4.d.m(aVar, "<this>");
                for (Object obj2 : q7.j.y(aVar.getParent(), d1.A)) {
                    if (obj2 instanceof View) {
                        View view2 = (View) obj2;
                        v4.d.m(view2, "<this>");
                        Object tag = view2.getTag(R.id.is_pooling_container_tag);
                        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                        if (bool != null && bool.booleanValue()) {
                            break;
                        }
                    }
                }
                c0.f0 f0Var = aVar.f904u;
                if (f0Var != null) {
                    f0Var.a();
                }
                aVar.f904u = null;
                aVar.requestLayout();
                break;
            case 4:
                v4.d.m(view, "v");
                view.removeOnAttachStateChangeListener(this);
                ((x0) obj).a(null);
                break;
            default:
                v5.o oVar = (v5.o) obj;
                int i10 = v5.o.O;
                s2.d dVar = oVar.M;
                if (dVar != null && (accessibilityManager = oVar.L) != null) {
                    s2.c.b(accessibilityManager, dVar);
                    break;
                }
                break;
        }
    }
}
