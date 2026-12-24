package d;

import android.view.MenuItem;
import android.view.Window;
import j.x3;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements x3, i.m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ k0 f3682s;

    public /* synthetic */ i0(k0 k0Var) {
        this.f3682s = k0Var;
    }

    @Override // i.m
    public final void b(i.o oVar) {
        k0 k0Var = this.f3682s;
        boolean zQ = k0Var.f3689a.f5594a.q();
        Window.Callback callback = k0Var.f3690b;
        if (zQ) {
            callback.onPanelClosed(108, oVar);
        } else if (callback.onPreparePanel(0, null, oVar)) {
            callback.onMenuOpened(108, oVar);
        }
    }

    @Override // i.m
    public final boolean m(i.o oVar, MenuItem menuItem) {
        return false;
    }
}
