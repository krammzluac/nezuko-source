package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1823a;

    public /* synthetic */ n0(RecyclerView recyclerView) {
        this.f1823a = recyclerView;
    }

    public final void a(a aVar) {
        int i9 = aVar.f1675a;
        RecyclerView recyclerView = this.f1823a;
        if (i9 == 1) {
            recyclerView.E.T(aVar.f1676b, aVar.f1678d);
            return;
        }
        if (i9 == 2) {
            recyclerView.E.W(aVar.f1676b, aVar.f1678d);
        } else if (i9 == 4) {
            recyclerView.E.X(aVar.f1676b, aVar.f1678d);
        } else {
            if (i9 != 8) {
                return;
            }
            recyclerView.E.V(aVar.f1676b, aVar.f1678d);
        }
    }

    public final h1 b(int i9) {
        RecyclerView recyclerView = this.f1823a;
        int iH = recyclerView.f1658w.h();
        h1 h1Var = null;
        for (int i10 = 0; i10 < iH; i10++) {
            h1 h1VarI = RecyclerView.I(recyclerView.f1658w.g(i10));
            if (h1VarI != null && !h1VarI.isRemoved() && h1VarI.mPosition == i9) {
                if (!recyclerView.f1658w.j(h1VarI.itemView)) {
                    h1Var = h1VarI;
                    break;
                }
                h1Var = h1VarI;
            }
        }
        if (h1Var == null || recyclerView.f1658w.j(h1Var.itemView)) {
            return null;
        }
        return h1Var;
    }

    public final void c(int i9, int i10, Object obj) {
        int i11;
        int i12;
        RecyclerView recyclerView = this.f1823a;
        int iH = recyclerView.f1658w.h();
        int i13 = i10 + i9;
        for (int i14 = 0; i14 < iH; i14++) {
            View viewG = recyclerView.f1658w.g(i14);
            h1 h1VarI = RecyclerView.I(viewG);
            if (h1VarI != null && !h1VarI.shouldIgnore() && (i12 = h1VarI.mPosition) >= i9 && i12 < i13) {
                h1VarI.addFlags(2);
                h1VarI.addChangePayload(obj);
                ((s0) viewG.getLayoutParams()).f1907c = true;
            }
        }
        y0 y0Var = recyclerView.f1652t;
        ArrayList arrayList = y0Var.f1962c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h1 h1Var = (h1) arrayList.get(size);
            if (h1Var != null && (i11 = h1Var.mPosition) >= i9 && i11 < i13) {
                h1Var.addFlags(2);
                y0Var.e(size);
            }
        }
        recyclerView.A0 = true;
    }

    public final void d(int i9, int i10) {
        RecyclerView recyclerView = this.f1823a;
        int iH = recyclerView.f1658w.h();
        for (int i11 = 0; i11 < iH; i11++) {
            h1 h1VarI = RecyclerView.I(recyclerView.f1658w.g(i11));
            if (h1VarI != null && !h1VarI.shouldIgnore() && h1VarI.mPosition >= i9) {
                h1VarI.offsetPosition(i10, false);
                recyclerView.f1659w0.f1734f = true;
            }
        }
        ArrayList arrayList = recyclerView.f1652t.f1962c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            h1 h1Var = (h1) arrayList.get(i12);
            if (h1Var != null && h1Var.mPosition >= i9) {
                h1Var.offsetPosition(i10, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f1664z0 = true;
    }

    public final void e(int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        RecyclerView recyclerView = this.f1823a;
        int iH = recyclerView.f1658w.h();
        int i18 = -1;
        if (i9 < i10) {
            i12 = i9;
            i11 = i10;
            i13 = -1;
        } else {
            i11 = i9;
            i12 = i10;
            i13 = 1;
        }
        for (int i19 = 0; i19 < iH; i19++) {
            h1 h1VarI = RecyclerView.I(recyclerView.f1658w.g(i19));
            if (h1VarI != null && (i17 = h1VarI.mPosition) >= i12 && i17 <= i11) {
                if (i17 == i9) {
                    h1VarI.offsetPosition(i10 - i9, false);
                } else {
                    h1VarI.offsetPosition(i13, false);
                }
                recyclerView.f1659w0.f1734f = true;
            }
        }
        y0 y0Var = recyclerView.f1652t;
        y0Var.getClass();
        if (i9 < i10) {
            i15 = i9;
            i14 = i10;
        } else {
            i14 = i9;
            i15 = i10;
            i18 = 1;
        }
        ArrayList arrayList = y0Var.f1962c;
        int size = arrayList.size();
        for (int i20 = 0; i20 < size; i20++) {
            h1 h1Var = (h1) arrayList.get(i20);
            if (h1Var != null && (i16 = h1Var.mPosition) >= i15 && i16 <= i14) {
                if (i16 == i9) {
                    h1Var.offsetPosition(i10 - i9, false);
                } else {
                    h1Var.offsetPosition(i18, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f1664z0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    public final void f(h1 h1Var, l0 l0Var, l0 l0Var2) {
        RecyclerView recyclerView = this.f1823a;
        recyclerView.getClass();
        h1Var.setIsRecyclable(false);
        k kVar = (k) recyclerView.f1636e0;
        if (l0Var != null) {
            kVar.getClass();
            int i9 = l0Var.f1802a;
            int i10 = l0Var2.f1802a;
            if (i9 == i10 && l0Var.f1803b == l0Var2.f1803b) {
                kVar.l(h1Var);
                h1Var.itemView.setAlpha(0.0f);
                kVar.f1786i.add(h1Var);
            } else if (!kVar.g(h1Var, i9, l0Var.f1803b, i10, l0Var2.f1803b)) {
                return;
            }
        } else {
            kVar.l(h1Var);
            h1Var.itemView.setAlpha(0.0f);
            kVar.f1786i.add(h1Var);
        }
        recyclerView.T();
    }

    public final void g(h1 h1Var, l0 l0Var, l0 l0Var2) {
        RecyclerView recyclerView = this.f1823a;
        recyclerView.f1652t.j(h1Var);
        recyclerView.f(h1Var);
        h1Var.setIsRecyclable(false);
        k kVar = (k) recyclerView.f1636e0;
        kVar.getClass();
        int i9 = l0Var.f1802a;
        int i10 = l0Var.f1803b;
        View view = h1Var.itemView;
        int left = l0Var2 == null ? view.getLeft() : l0Var2.f1802a;
        int top = l0Var2 == null ? view.getTop() : l0Var2.f1803b;
        if (h1Var.isRemoved() || (i9 == left && i10 == top)) {
            kVar.l(h1Var);
            kVar.f1785h.add(h1Var);
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            if (!kVar.g(h1Var, i9, i10, left, top)) {
                return;
            }
        }
        recyclerView.T();
    }

    public final void h(int i9) {
        RecyclerView recyclerView = this.f1823a;
        View childAt = recyclerView.getChildAt(i9);
        if (childAt != null) {
            h1 h1VarI = RecyclerView.I(childAt);
            g0 g0Var = recyclerView.D;
            if (g0Var != null && h1VarI != null) {
                g0Var.onViewDetachedFromWindow(h1VarI);
            }
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i9);
    }
}
