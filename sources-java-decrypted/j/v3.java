package j;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v3 implements i.c0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public i.o f5539s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i.q f5540t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Toolbar f5541u;

    public v3(Toolbar toolbar) {
        this.f5541u = toolbar;
    }

    @Override // i.c0
    public final void a(i.o oVar, boolean z) {
    }

    @Override // i.c0
    public final boolean c(i.q qVar) {
        Toolbar toolbar = this.f5541u;
        KeyEvent.Callback callback = toolbar.A;
        if (callback instanceof h.d) {
            ((h.d) callback).d();
        }
        toolbar.removeView(toolbar.A);
        toolbar.removeView(toolbar.z);
        toolbar.A = null;
        ArrayList arrayList = toolbar.W;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f5540t = null;
        toolbar.requestLayout();
        qVar.C = false;
        qVar.f5117n.p(false);
        return true;
    }

    @Override // i.c0
    public final boolean d() {
        return false;
    }

    @Override // i.c0
    public final void e(Context context, i.o oVar) {
        i.q qVar;
        i.o oVar2 = this.f5539s;
        if (oVar2 != null && (qVar = this.f5540t) != null) {
            oVar2.d(qVar);
        }
        this.f5539s = oVar;
    }

    @Override // i.c0
    public final boolean g(i.q qVar) {
        Toolbar toolbar = this.f5541u;
        toolbar.c();
        ViewParent parent = toolbar.z.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.z);
            }
            toolbar.addView(toolbar.z);
        }
        View actionView = qVar.getActionView();
        toolbar.A = actionView;
        this.f5540t = qVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.A);
            }
            w3 w3VarH = Toolbar.h();
            w3VarH.f3592a = (toolbar.F & 112) | 8388611;
            w3VarH.f5559b = 2;
            toolbar.A.setLayoutParams(w3VarH);
            toolbar.addView(toolbar.A);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((w3) childAt.getLayoutParams()).f5559b != 2 && childAt != toolbar.f694s) {
                toolbar.removeViewAt(childCount);
                toolbar.W.add(childAt);
            }
        }
        toolbar.requestLayout();
        qVar.C = true;
        qVar.f5117n.p(false);
        KeyEvent.Callback callback = toolbar.A;
        if (callback instanceof h.d) {
            ((h.d) callback).b();
        }
        return true;
    }

    @Override // i.c0
    public final void h() {
        if (this.f5540t != null) {
            i.o oVar = this.f5539s;
            if (oVar != null) {
                int size = oVar.f5082f.size();
                for (int i9 = 0; i9 < size; i9++) {
                    if (this.f5539s.getItem(i9) == this.f5540t) {
                        return;
                    }
                }
            }
            c(this.f5540t);
        }
    }

    @Override // i.c0
    public final boolean j(i.i0 i0Var) {
        return false;
    }
}
