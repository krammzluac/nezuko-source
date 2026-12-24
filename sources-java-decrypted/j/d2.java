package j;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d2 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5320s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ k2 f5321t;

    public /* synthetic */ d2(k2 k2Var, int i9) {
        this.f5320s = i9;
        this.f5321t = k2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f5320s;
        k2 k2Var = this.f5321t;
        switch (i9) {
            case 1:
                x1 x1Var = k2Var.f5382u;
                if (x1Var != null) {
                    x1Var.setListSelectionHidden(true);
                    x1Var.requestLayout();
                }
                break;
            default:
                x1 x1Var2 = k2Var.f5382u;
                if (x1Var2 != null) {
                    WeakHashMap weakHashMap = r2.y0.f7923a;
                    if (r2.k0.b(x1Var2) && k2Var.f5382u.getCount() > k2Var.f5382u.getChildCount() && k2Var.f5382u.getChildCount() <= k2Var.E) {
                        k2Var.R.setInputMethodMode(2);
                        k2Var.k();
                        break;
                    }
                }
                break;
        }
    }
}
