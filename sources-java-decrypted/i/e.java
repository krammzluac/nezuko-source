package i;

import android.view.View;
import android.view.ViewTreeObserver;
import j.m0;
import j.n0;
import j.q2;
import j.s0;
import j.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import r2.k0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5037s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f5038t;

    public /* synthetic */ e(int i9, Object obj) {
        this.f5037s = i9;
        this.f5038t = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i9 = this.f5037s;
        Object obj = this.f5038t;
        switch (i9) {
            case 0:
                i iVar = (i) obj;
                if (iVar.b()) {
                    ArrayList arrayList = iVar.A;
                    if (arrayList.size() > 0 && !((h) arrayList.get(0)).f5047a.Q) {
                        View view = iVar.H;
                        if (view != null && view.isShown()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((h) it.next()).f5047a.k();
                            }
                        } else {
                            iVar.dismiss();
                        }
                        break;
                    }
                }
                break;
            case 1:
                h0 h0Var = (h0) obj;
                if (h0Var.b()) {
                    q2 q2Var = h0Var.A;
                    if (!q2Var.Q) {
                        View view2 = h0Var.F;
                        if (view2 != null && view2.isShown()) {
                            q2Var.k();
                        } else {
                            h0Var.dismiss();
                        }
                    }
                }
                break;
            case 2:
                v0 v0Var = (v0) obj;
                if (!v0Var.getInternalPopup().b()) {
                    v0Var.f5533x.d(n0.b(v0Var), n0.a(v0Var));
                }
                ViewTreeObserver viewTreeObserver = v0Var.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    m0.a(viewTreeObserver, this);
                }
                break;
            default:
                s0 s0Var = (s0) obj;
                v0 v0Var2 = s0Var.Z;
                WeakHashMap weakHashMap = y0.f7923a;
                if (k0.b(v0Var2) && v0Var2.getGlobalVisibleRect(s0Var.X)) {
                    s0Var.s();
                    s0Var.k();
                } else {
                    s0Var.dismiss();
                }
                break;
        }
    }
}
