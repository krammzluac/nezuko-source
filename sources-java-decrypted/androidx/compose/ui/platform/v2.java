package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v2 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1129s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f1130t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f1131u;

    public v2(View view, c0.b2 b2Var) {
        this.f1129s = 0;
        this.f1130t = view;
        this.f1131u = b2Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i9 = this.f1129s;
        Object obj = this.f1130t;
        switch (i9) {
            case 0:
                v4.d.m(view, "v");
                break;
            case 1:
                androidx.fragment.app.r0 r0Var = (androidx.fragment.app.r0) obj;
                androidx.fragment.app.r rVar = r0Var.f1468c;
                r0Var.k();
                androidx.fragment.app.f1.f((ViewGroup) rVar.X.getParent(), ((androidx.fragment.app.y) this.f1131u).f1504s.F()).e();
                break;
            default:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = r2.y0.f7923a;
                r2.l0.c(view2);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f1129s) {
            case 0:
                v4.d.m(view, "v");
                ((View) this.f1130t).removeOnAttachStateChangeListener(this);
                ((c0.b2) this.f1131u).u();
                break;
        }
    }

    public /* synthetic */ v2(Object obj, int i9, Object obj2) {
        this.f1129s = i9;
        this.f1131u = obj;
        this.f1130t = obj2;
    }
}
