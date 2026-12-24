package d;

import android.view.ViewGroup;
import java.util.WeakHashMap;
import r2.i1;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3768s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c0 f3769t;

    public /* synthetic */ s(c0 c0Var, int i9) {
        this.f3768s = i9;
        this.f3769t = c0Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ViewGroup viewGroup;
        int i9 = this.f3768s;
        int i10 = 0;
        c0 c0Var = this.f3769t;
        switch (i9) {
            case 0:
                if ((1 & c0Var.f3623k0) != 0) {
                    c0Var.u(0);
                }
                if ((c0Var.f3623k0 & 4096) != 0) {
                    c0Var.u(108);
                }
                c0Var.f3622j0 = false;
                c0Var.f3623k0 = 0;
                break;
            default:
                c0Var.H.showAtLocation(c0Var.G, 55, 0, 0);
                i1 i1Var = c0Var.J;
                if (i1Var != null) {
                    i1Var.b();
                }
                if (c0Var.K && (viewGroup = c0Var.L) != null) {
                    WeakHashMap weakHashMap = y0.f7923a;
                    z = r2.k0.c(viewGroup);
                }
                if (!z) {
                    c0Var.G.setAlpha(1.0f);
                    c0Var.G.setVisibility(0);
                } else {
                    c0Var.G.setAlpha(0.0f);
                    i1 i1VarA = y0.a(c0Var.G);
                    i1VarA.a(1.0f);
                    c0Var.J = i1VarA;
                    i1VarA.d(new u(i10, this));
                }
                break;
        }
    }
}
