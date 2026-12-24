package d;

import androidx.appcompat.widget.ActionMenuView;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements i.b0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3686s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3687t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f3688u;

    public j0(k0 k0Var) {
        this.f3686s = 0;
        this.f3688u = k0Var;
    }

    @Override // i.b0
    public final void a(i.o oVar, boolean z) {
        j.m mVar;
        if (this.f3687t) {
            return;
        }
        this.f3687t = true;
        k0 k0Var = (k0) this.f3688u;
        ActionMenuView actionMenuView = k0Var.f3689a.f5594a.f694s;
        if (actionMenuView != null && (mVar = actionMenuView.L) != null) {
            mVar.i();
            j.h hVar = mVar.L;
            if (hVar != null && hVar.b()) {
                hVar.f5031j.dismiss();
            }
        }
        k0Var.f3690b.onPanelClosed(108, oVar);
        this.f3687t = false;
    }

    @Override // i.b0
    public final boolean d(i.o oVar) {
        ((k0) this.f3688u).f3690b.onMenuOpened(108, oVar);
        return true;
    }

    public final String toString() {
        switch (this.f3686s) {
            case 2:
                String str = (String) this.f3688u;
                boolean z = this.f3687t;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
                sb.append("{");
                sb.append(str);
                sb.append("}");
                sb.append(z);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ j0(Object obj, boolean z, int i9) {
        this.f3686s = i9;
        this.f3688u = obj;
        this.f3687t = z;
    }

    public j0(boolean z, Exception exc) {
        this.f3686s = 1;
        this.f3687t = z;
        this.f3688u = exc;
    }
}
