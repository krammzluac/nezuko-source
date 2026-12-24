package androidx.recyclerview.widget;

import android.database.Observable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends Observable {
    public final boolean a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    public final void b() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            RecyclerView recyclerView = ((a1) ((i0) ((Observable) this).mObservers.get(size))).f1695a;
            recyclerView.i(null);
            recyclerView.f1659w0.f1734f = true;
            recyclerView.V(true);
            if (!recyclerView.f1656v.g()) {
                recyclerView.requestLayout();
            }
        }
    }

    public final void c(int i9, int i10) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            a1 a1Var = (a1) ((i0) ((Observable) this).mObservers.get(size));
            RecyclerView recyclerView = a1Var.f1695a;
            recyclerView.i(null);
            b bVar = recyclerView.f1656v;
            bVar.getClass();
            if (i9 != i10) {
                ArrayList arrayList = bVar.f1697b;
                arrayList.add(bVar.h(null, 8, i9, i10));
                bVar.f1701f |= 8;
                if (arrayList.size() == 1) {
                    a1Var.a();
                }
            }
        }
    }

    public final void d(int i9, int i10, Object obj) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            a1 a1Var = (a1) ((i0) ((Observable) this).mObservers.get(size));
            RecyclerView recyclerView = a1Var.f1695a;
            recyclerView.i(null);
            b bVar = recyclerView.f1656v;
            if (i10 < 1) {
                bVar.getClass();
            } else {
                ArrayList arrayList = bVar.f1697b;
                arrayList.add(bVar.h(obj, 4, i9, i10));
                bVar.f1701f = 4 | bVar.f1701f;
                if (arrayList.size() == 1) {
                    a1Var.a();
                }
            }
        }
    }

    public final void e(int i9, int i10) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            a1 a1Var = (a1) ((i0) ((Observable) this).mObservers.get(size));
            RecyclerView recyclerView = a1Var.f1695a;
            recyclerView.i(null);
            b bVar = recyclerView.f1656v;
            if (i10 < 1) {
                bVar.getClass();
            } else {
                ArrayList arrayList = bVar.f1697b;
                arrayList.add(bVar.h(null, 1, i9, i10));
                bVar.f1701f |= 1;
                if (arrayList.size() == 1) {
                    a1Var.a();
                }
            }
        }
    }

    public final void f(int i9, int i10) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            a1 a1Var = (a1) ((i0) ((Observable) this).mObservers.get(size));
            RecyclerView recyclerView = a1Var.f1695a;
            recyclerView.i(null);
            b bVar = recyclerView.f1656v;
            if (i10 < 1) {
                bVar.getClass();
            } else {
                ArrayList arrayList = bVar.f1697b;
                arrayList.add(bVar.h(null, 2, i9, i10));
                bVar.f1701f |= 2;
                if (arrayList.size() == 1) {
                    a1Var.a();
                }
            }
        }
    }
}
