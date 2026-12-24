package i;

import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class s extends r implements ActionProvider.VisibilityListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d.g0 f5131c;

    @Override // i.r
    public final boolean a() {
        return this.f5129a.isVisible();
    }

    @Override // i.r
    public final View b(MenuItem menuItem) {
        return this.f5129a.onCreateActionView(menuItem);
    }

    @Override // i.r
    public final boolean c() {
        return this.f5129a.overridesItemVisibility();
    }

    @Override // i.r
    public final void d(d.g0 g0Var) {
        this.f5131c = g0Var;
        this.f5129a.setVisibilityListener(this);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        d.g0 g0Var = this.f5131c;
        if (g0Var != null) {
            o oVar = ((q) g0Var.f3661t).f5117n;
            oVar.f5084h = true;
            oVar.p(true);
        }
    }
}
