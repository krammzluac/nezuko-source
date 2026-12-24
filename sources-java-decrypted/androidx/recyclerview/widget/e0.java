package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f1725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k1 f1726b = new k1(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b0 f1727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b0 f1728d;

    public static int b(View view, c0 c0Var) {
        return ((c0Var.c(view) / 2) + c0Var.d(view)) - ((c0Var.g() / 2) + c0Var.f());
    }

    public static View c(r0 r0Var, c0 c0Var) {
        int iV = r0Var.v();
        View view = null;
        if (iV == 0) {
            return null;
        }
        int iG = (c0Var.g() / 2) + c0Var.f();
        int i9 = Integer.MAX_VALUE;
        for (int i10 = 0; i10 < iV; i10++) {
            View viewU = r0Var.u(i10);
            int iAbs = Math.abs(((c0Var.c(viewU) / 2) + c0Var.d(viewU)) - iG);
            if (iAbs < i9) {
                view = viewU;
                i9 = iAbs;
            }
        }
        return view;
    }

    public final int[] a(r0 r0Var, View view) {
        int[] iArr = new int[2];
        if (r0Var.d()) {
            iArr[0] = b(view, d(r0Var));
        } else {
            iArr[0] = 0;
        }
        if (r0Var.e()) {
            iArr[1] = b(view, e(r0Var));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public final c0 d(r0 r0Var) {
        b0 b0Var = this.f1728d;
        if (b0Var == null || b0Var.f1707a != r0Var) {
            this.f1728d = new b0(r0Var, 0);
        }
        return this.f1728d;
    }

    public final c0 e(r0 r0Var) {
        b0 b0Var = this.f1727c;
        if (b0Var == null || b0Var.f1707a != r0Var) {
            this.f1727c = new b0(r0Var, 1);
        }
        return this.f1727c;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    public final void f() {
        r0 layoutManager;
        View viewC;
        c0 c0VarD;
        int[] iArrA;
        int i9;
        RecyclerView recyclerView = this.f1725a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        if (!layoutManager.e()) {
            if (layoutManager.d()) {
                c0VarD = d(layoutManager);
            } else {
                viewC = null;
            }
            if (viewC == null) {
                return;
            }
            iArrA = a(layoutManager, viewC);
            i9 = iArrA[0];
            if (i9 == 0 || iArrA[1] != 0) {
                this.f1725a.c0(i9, iArrA[1], false);
            }
            return;
        }
        c0VarD = e(layoutManager);
        viewC = c(layoutManager, c0VarD);
        if (viewC == null) {
            return;
        }
        iArrA = a(layoutManager, viewC);
        i9 = iArrA[0];
        if (i9 == 0) {
        }
        this.f1725a.c0(i9, iArrA[1], false);
    }
}
