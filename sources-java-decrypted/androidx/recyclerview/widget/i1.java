package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends r2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j1 f1774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakHashMap f1775e = new WeakHashMap();

    public i1(j1 j1Var) {
        this.f1774d = j1Var;
    }

    @Override // r2.c
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        r2.c cVar = (r2.c) this.f1775e.get(view);
        return cVar != null ? cVar.a(view, accessibilityEvent) : this.f7830a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // r2.c
    public final p0 b(View view) {
        r2.c cVar = (r2.c) this.f1775e.get(view);
        return cVar != null ? cVar.b(view) : super.b(view);
    }

    @Override // r2.c
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        r2.c cVar = (r2.c) this.f1775e.get(view);
        if (cVar != null) {
            cVar.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    @Override // r2.c
    public final void d(View view, s2.k kVar) {
        j1 j1Var = this.f1774d;
        boolean zL = j1Var.f1781d.L();
        AccessibilityNodeInfo accessibilityNodeInfo = kVar.f8467a;
        View.AccessibilityDelegate accessibilityDelegate = this.f7830a;
        if (!zL) {
            RecyclerView recyclerView = j1Var.f1781d;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().R(view, kVar);
                r2.c cVar = (r2.c) this.f1775e.get(view);
                if (cVar != null) {
                    cVar.d(view, kVar);
                    return;
                }
            }
        }
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
    }

    @Override // r2.c
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        r2.c cVar = (r2.c) this.f1775e.get(view);
        if (cVar != null) {
            cVar.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // r2.c
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        r2.c cVar = (r2.c) this.f1775e.get(viewGroup);
        return cVar != null ? cVar.f(viewGroup, view, accessibilityEvent) : this.f7830a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // r2.c
    public final boolean g(View view, int i9, Bundle bundle) {
        j1 j1Var = this.f1774d;
        if (!j1Var.f1781d.L()) {
            RecyclerView recyclerView = j1Var.f1781d;
            if (recyclerView.getLayoutManager() != null) {
                r2.c cVar = (r2.c) this.f1775e.get(view);
                if (cVar != null) {
                    if (cVar.g(view, i9, bundle)) {
                        return true;
                    }
                } else if (super.g(view, i9, bundle)) {
                    return true;
                }
                y0 y0Var = recyclerView.getLayoutManager().f1886b.f1652t;
                return false;
            }
        }
        return super.g(view, i9, bundle);
    }

    @Override // r2.c
    public final void h(View view, int i9) {
        r2.c cVar = (r2.c) this.f1775e.get(view);
        if (cVar != null) {
            cVar.h(view, i9);
        } else {
            super.h(view, i9);
        }
    }

    @Override // r2.c
    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        r2.c cVar = (r2.c) this.f1775e.get(view);
        if (cVar != null) {
            cVar.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
