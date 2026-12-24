package d;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
import r2.k1;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f3734b;

    public /* synthetic */ n0(p0 p0Var, int i9) {
        this.f3733a = i9;
        this.f3734b = p0Var;
    }

    @Override // r2.j1
    public final void a() {
        View view;
        int i9 = this.f3733a;
        p0 p0Var = this.f3734b;
        switch (i9) {
            case 0:
                if (p0Var.f3756o && (view = p0Var.f3748g) != null) {
                    view.setTranslationY(0.0f);
                    p0Var.f3745d.setTranslationY(0.0f);
                }
                p0Var.f3745d.setVisibility(8);
                p0Var.f3745d.setTransitioning(false);
                p0Var.f3760s = null;
                h.b bVar = p0Var.f3752k;
                if (bVar != null) {
                    bVar.c(p0Var.f3751j);
                    p0Var.f3751j = null;
                    p0Var.f3752k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = p0Var.f3744c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = y0.f7923a;
                    r2.l0.c(actionBarOverlayLayout);
                }
                break;
            default:
                p0Var.f3760s = null;
                p0Var.f3745d.requestLayout();
                break;
        }
    }
}
