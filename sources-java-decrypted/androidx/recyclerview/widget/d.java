package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f1717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f1718b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1719c = new ArrayList();

    public d(n0 n0Var) {
        this.f1717a = n0Var;
    }

    public final void a(View view, int i9, boolean z) {
        n0 n0Var = this.f1717a;
        int childCount = i9 < 0 ? n0Var.f1823a.getChildCount() : f(i9);
        this.f1718b.e(childCount, z);
        if (z) {
            i(view);
        }
        RecyclerView recyclerView = n0Var.f1823a;
        recyclerView.addView(view, childCount);
        h1 h1VarI = RecyclerView.I(view);
        g0 g0Var = recyclerView.D;
        if (g0Var == null || h1VarI == null) {
            return;
        }
        g0Var.onViewAttachedToWindow(h1VarI);
    }

    public final void b(View view, int i9, ViewGroup.LayoutParams layoutParams, boolean z) {
        n0 n0Var = this.f1717a;
        int childCount = i9 < 0 ? n0Var.f1823a.getChildCount() : f(i9);
        this.f1718b.e(childCount, z);
        if (z) {
            i(view);
        }
        n0Var.getClass();
        h1 h1VarI = RecyclerView.I(view);
        RecyclerView recyclerView = n0Var.f1823a;
        if (h1VarI != null) {
            if (!h1VarI.isTmpDetached() && !h1VarI.shouldIgnore()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + h1VarI + recyclerView.y());
            }
            h1VarI.clearTmpDetachFlag();
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void c(int i9) {
        h1 h1VarI;
        int iF = f(i9);
        this.f1718b.f(iF);
        RecyclerView recyclerView = this.f1717a.f1823a;
        View childAt = recyclerView.getChildAt(iF);
        if (childAt != null && (h1VarI = RecyclerView.I(childAt)) != null) {
            if (h1VarI.isTmpDetached() && !h1VarI.shouldIgnore()) {
                throw new IllegalArgumentException("called detach on an already detached child " + h1VarI + recyclerView.y());
            }
            h1VarI.addFlags(256);
        }
        recyclerView.detachViewFromParent(iF);
    }

    public final View d(int i9) {
        return this.f1717a.f1823a.getChildAt(f(i9));
    }

    public final int e() {
        return this.f1717a.f1823a.getChildCount() - this.f1719c.size();
    }

    public final int f(int i9) {
        if (i9 < 0) {
            return -1;
        }
        int childCount = this.f1717a.f1823a.getChildCount();
        int i10 = i9;
        while (i10 < childCount) {
            c cVar = this.f1718b;
            int iB = i9 - (i10 - cVar.b(i10));
            if (iB == 0) {
                while (cVar.d(i10)) {
                    i10++;
                }
                return i10;
            }
            i10 += iB;
        }
        return -1;
    }

    public final View g(int i9) {
        return this.f1717a.f1823a.getChildAt(i9);
    }

    public final int h() {
        return this.f1717a.f1823a.getChildCount();
    }

    public final void i(View view) {
        this.f1719c.add(view);
        n0 n0Var = this.f1717a;
        n0Var.getClass();
        h1 h1VarI = RecyclerView.I(view);
        if (h1VarI != null) {
            h1VarI.onEnteredHiddenState(n0Var.f1823a);
        }
    }

    public final boolean j(View view) {
        return this.f1719c.contains(view);
    }

    public final void k(View view) {
        if (this.f1719c.remove(view)) {
            n0 n0Var = this.f1717a;
            n0Var.getClass();
            h1 h1VarI = RecyclerView.I(view);
            if (h1VarI != null) {
                h1VarI.onLeftHiddenState(n0Var.f1823a);
            }
        }
    }

    public final String toString() {
        return this.f1718b.toString() + ", hidden list:" + this.f1719c.size();
    }
}
