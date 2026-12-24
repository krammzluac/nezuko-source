package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class j1 extends r2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f1781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i1 f1782e;

    public j1(RecyclerView recyclerView) {
        this.f1781d = recyclerView;
        i1 i1Var = this.f1782e;
        this.f1782e = i1Var == null ? new i1(this) : i1Var;
    }

    @Override // r2.c
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f1781d.L()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().Q(accessibilityEvent);
        }
    }

    @Override // r2.c
    public final void d(View view, s2.k kVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f7830a;
        AccessibilityNodeInfo accessibilityNodeInfo = kVar.f8467a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        RecyclerView recyclerView = this.f1781d;
        if (recyclerView.L() || recyclerView.getLayoutManager() == null) {
            return;
        }
        r0 layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f1886b;
        y0 y0Var = recyclerView2.f1652t;
        if (recyclerView2.canScrollVertically(-1) || layoutManager.f1886b.canScrollHorizontally(-1)) {
            kVar.a(8192);
            kVar.n(true);
        }
        if (layoutManager.f1886b.canScrollVertically(1) || layoutManager.f1886b.canScrollHorizontally(1)) {
            kVar.a(4096);
            kVar.n(true);
        }
        e1 e1Var = recyclerView2.f1659w0;
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(layoutManager.H(y0Var, e1Var), layoutManager.x(y0Var, e1Var), false, 0));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[PHI: r0
      0x0056: PHI (r0v8 int) = (r0v4 int), (r0v12 int) binds: [B:27:0x0073, B:19:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // r2.c
    public final boolean g(View view, int i9, Bundle bundle) {
        int iE;
        int iC;
        if (super.g(view, i9, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f1781d;
        if (recyclerView.L() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        r0 layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f1886b;
        y0 y0Var = recyclerView2.f1652t;
        if (i9 == 4096) {
            iE = recyclerView2.canScrollVertically(1) ? (layoutManager.f1899o - layoutManager.E()) - layoutManager.B() : 0;
            if (layoutManager.f1886b.canScrollHorizontally(1)) {
                iC = (layoutManager.f1898n - layoutManager.C()) - layoutManager.D();
            } else {
                iC = 0;
            }
        } else if (i9 != 8192) {
            iC = 0;
            iE = 0;
        } else {
            iE = recyclerView2.canScrollVertically(-1) ? -((layoutManager.f1899o - layoutManager.E()) - layoutManager.B()) : 0;
            if (layoutManager.f1886b.canScrollHorizontally(-1)) {
                iC = -((layoutManager.f1898n - layoutManager.C()) - layoutManager.D());
            } else {
                iC = 0;
            }
        }
        if (iE == 0 && iC == 0) {
            return false;
        }
        layoutManager.f1886b.c0(iC, iE, true);
        return true;
    }
}
