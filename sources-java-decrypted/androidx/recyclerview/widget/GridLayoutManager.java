package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import j.t3;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final t3 K;
    public final Rect L;

    public GridLayoutManager(int i9) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new t3();
        this.L = new Rect();
        i1(i9);
    }

    @Override // androidx.recyclerview.widget.r0
    public final int H(y0 y0Var, e1 e1Var) {
        if (this.f1622p == 0) {
            return this.F;
        }
        if (e1Var.b() < 1) {
            return 0;
        }
        return e1(e1Var.b() - 1, y0Var, e1Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View K0(y0 y0Var, e1 e1Var, int i9, int i10, int i11) {
        D0();
        int iF = this.f1624r.f();
        int iE = this.f1624r.e();
        int i12 = i10 > i9 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i9 != i10) {
            View viewU = u(i9);
            int iF2 = r0.F(viewU);
            if (iF2 >= 0 && iF2 < i11 && f1(iF2, y0Var, e1Var) == 0) {
                if (((s0) viewU.getLayoutParams()).f1905a.isRemoved()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.f1624r.d(viewU) < iE && this.f1624r.b(viewU) >= iF) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            i9 += i12;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0111  */
    /* JADX WARN: Code duplicated, block: B:84:0x0124  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00dd, code lost:
    
        if (r13 == (r2 > r15)) goto L54;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View P(View view, int i9, y0 y0Var, e1 e1Var) {
        View viewA;
        int iV;
        int iV2;
        int i10;
        View view2;
        View view3;
        int iMin;
        y0 y0Var2 = y0Var;
        e1 e1Var2 = e1Var;
        RecyclerView recyclerView = this.f1886b;
        View view4 = null;
        if (recyclerView == null || (viewA = recyclerView.A(view)) == null || this.f1885a.j(viewA)) {
            viewA = null;
        }
        if (viewA == null) {
            return null;
        }
        u uVar = (u) viewA.getLayoutParams();
        int i11 = uVar.f1922e;
        int i12 = uVar.f1923f + i11;
        if (super.P(view, i9, y0Var, e1Var) == null) {
            return null;
        }
        if ((C0(i9) == 1) != this.f1627u) {
            iV2 = v() - 1;
            iV = -1;
            i10 = -1;
        } else {
            iV = v();
            iV2 = 0;
            i10 = 1;
        }
        boolean z = this.f1622p == 1 && P0();
        int iE1 = e1(iV2, y0Var2, e1Var2);
        int i13 = iV2;
        int i14 = i10;
        int i15 = -1;
        int i16 = 0;
        int iMin2 = 0;
        int i17 = -1;
        View view5 = null;
        while (i13 != iV) {
            int i18 = iV;
            int iE2 = e1(i13, y0Var2, e1Var2);
            View viewU = u(i13);
            if (viewU == viewA) {
                break;
            }
            if (!viewU.hasFocusable() || iE2 == iE1) {
                u uVar2 = (u) viewU.getLayoutParams();
                int i19 = uVar2.f1922e;
                view2 = viewA;
                int i20 = uVar2.f1923f + i19;
                if (viewU.hasFocusable() && i19 == i11 && i20 == i12) {
                    return viewU;
                }
                if (!(viewU.hasFocusable() && view4 == null) && (viewU.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i20, i12) - Math.max(i19, i11);
                    if (!viewU.hasFocusable()) {
                        if (view4 == null) {
                            iMin = i16;
                            if (!(this.f1887c.h(viewU) && this.f1888d.h(viewU))) {
                                if (iMin3 <= iMin2) {
                                    if (iMin3 == iMin2) {
                                        if (z == (i19 > i15)) {
                                        }
                                        i13 += i14;
                                        y0Var2 = y0Var;
                                        e1Var2 = e1Var;
                                        iV = i18;
                                        viewA = view2;
                                        i16 = iMin;
                                    }
                                }
                                if (viewU.hasFocusable()) {
                                    int i21 = uVar2.f1922e;
                                    iMin = Math.min(i20, i12) - Math.max(i19, i11);
                                    i17 = i21;
                                    view5 = view3;
                                    view4 = viewU;
                                } else {
                                    int i22 = uVar2.f1922e;
                                    iMin2 = Math.min(i20, i12) - Math.max(i19, i11);
                                    i15 = i22;
                                    view5 = viewU;
                                }
                                i13 += i14;
                                y0Var2 = y0Var;
                                e1Var2 = e1Var;
                                iV = i18;
                                viewA = view2;
                                i16 = iMin;
                            }
                        }
                        view5 = view3;
                        i13 += i14;
                        y0Var2 = y0Var;
                        e1Var2 = e1Var;
                        iV = i18;
                        viewA = view2;
                        i16 = iMin;
                    } else if (iMin3 <= i16) {
                        if (iMin3 == i16) {
                        }
                    }
                } else {
                    view3 = view5;
                }
                iMin = i16;
                if (viewU.hasFocusable()) {
                    int i23 = uVar2.f1922e;
                    iMin = Math.min(i20, i12) - Math.max(i19, i11);
                    i17 = i23;
                    view5 = view3;
                    view4 = viewU;
                } else {
                    int i24 = uVar2.f1922e;
                    iMin2 = Math.min(i20, i12) - Math.max(i19, i11);
                    i15 = i24;
                    view5 = viewU;
                }
                i13 += i14;
                y0Var2 = y0Var;
                e1Var2 = e1Var;
                iV = i18;
                viewA = view2;
                i16 = iMin;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = viewA;
                view3 = view5;
            }
            iMin = i16;
            view5 = view3;
            i13 += i14;
            y0Var2 = y0Var;
            e1Var2 = e1Var;
            iV = i18;
            viewA = view2;
            i16 = iMin;
        }
        return view4 != null ? view4 : view5;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:103:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x0204  */
    /* JADX WARN: Code duplicated, block: B:108:0x0213  */
    /* JADX WARN: Code duplicated, block: B:110:0x0219  */
    /* JADX WARN: Code duplicated, block: B:111:0x0235  */
    /* JADX WARN: Code duplicated, block: B:112:0x0248  */
    /* JADX WARN: Code duplicated, block: B:117:0x0272  */
    /* JADX WARN: Code duplicated, block: B:133:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x015d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7 A[LOOP:1: B:49:0x00b5->B:50:0x00b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:64:0x0100  */
    /* JADX WARN: Code duplicated, block: B:65:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x0116  */
    /* JADX WARN: Code duplicated, block: B:71:0x0130  */
    /* JADX WARN: Code duplicated, block: B:74:0x0136  */
    /* JADX WARN: Code duplicated, block: B:76:0x014a  */
    /* JADX WARN: Code duplicated, block: B:78:0x015c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0163  */
    /* JADX WARN: Code duplicated, block: B:84:0x016f  */
    /* JADX WARN: Code duplicated, block: B:86:0x019a  */
    /* JADX WARN: Code duplicated, block: B:87:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01df  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ee  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v36 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q0(y0 y0Var, e1 e1Var, y yVar, x xVar) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f9;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iL;
        int iC;
        int iL2;
        int i19;
        int i20;
        View view;
        u uVar;
        int i21;
        View view2;
        u uVar2;
        int i22;
        int i23;
        int iD1;
        int iW;
        int iW2;
        int i24;
        int iC2;
        View view3;
        ?? r8;
        RecyclerView recyclerView;
        Rect rect;
        int iC3;
        float fL;
        int i25;
        View viewB;
        b0 b0Var = this.f1624r;
        int i26 = b0Var.f1702d;
        r0 r0Var = b0Var.f1707a;
        switch (i26) {
            case 0:
                i9 = r0Var.f1897m;
                break;
            default:
                i9 = r0Var.f1896l;
                break;
        }
        boolean z = i9 != 1073741824;
        int i27 = v() > 0 ? this.G[this.F] : 0;
        if (z) {
            j1();
        }
        boolean z8 = yVar.f1952e == 1;
        int iF1 = this.F;
        if (!z8) {
            iF1 = f1(yVar.f1951d, y0Var, e1Var) + g1(yVar.f1951d, y0Var, e1Var);
        }
        for (int i28 = 0; i28 < this.F && (i25 = yVar.f1951d) >= 0 && i25 < e1Var.b() && iF1 > 0; i28++) {
            int i29 = yVar.f1951d;
            int iG1 = g1(i29, y0Var, e1Var);
            if (iG1 > this.F) {
                throw new IllegalArgumentException("Item at position " + i29 + " requires " + iG1 + " spans but GridLayoutManager has only " + this.F + " spans.");
            }
            iF1 -= iG1;
            if (iF1 < 0 || (viewB = yVar.b(y0Var)) == null) {
                if (i28 == 0) {
                    xVar.f1943b = true;
                    return;
                }
                if (z8) {
                    i11 = i28;
                    i10 = 0;
                    i12 = 1;
                } else {
                    i10 = i28 - 1;
                    i11 = -1;
                    i12 = -1;
                }
                i13 = 0;
                while (i10 != i11) {
                    View view4 = this.H[i10];
                    u uVar3 = (u) view4.getLayoutParams();
                    int iG2 = g1(r0.F(view4), y0Var, e1Var);
                    uVar3.f1923f = iG2;
                    uVar3.f1922e = i13;
                    i13 += iG2;
                    i10 += i12;
                }
                f9 = 0.0f;
                i15 = 0;
                for (i14 = 0; i14 < i28; i14++) {
                    view3 = this.H[i14];
                    if (yVar.f1958k == null) {
                        r8 = 0;
                        r8 = 0;
                        if (z8) {
                            b(view3, -1, true);
                        } else {
                            b(view3, 0, true);
                        }
                    } else if (z8) {
                        r8 = 0;
                        b(view3, -1, false);
                    } else {
                        r8 = 0;
                        b(view3, 0, false);
                    }
                    recyclerView = this.f1886b;
                    rect = this.L;
                    if (recyclerView == null) {
                        rect.set(r8, r8, r8, r8);
                    } else {
                        rect.set(recyclerView.K(view3));
                    }
                    h1(view3, i9, r8);
                    iC3 = this.f1624r.c(view3);
                    if (iC3 > i15) {
                        i15 = iC3;
                    }
                    fL = (this.f1624r.l(view3) * 1.0f) / ((u) view3.getLayoutParams()).f1923f;
                    if (fL > f9) {
                        f9 = fL;
                    }
                }
                if (z) {
                    b1(Math.max(Math.round(f9 * this.F), i27));
                    i15 = 0;
                    for (i24 = 0; i24 < i28; i24++) {
                        View view5 = this.H[i24];
                        h1(view5, 1073741824, true);
                        iC2 = this.f1624r.c(view5);
                        if (iC2 > i15) {
                            i15 = iC2;
                        }
                    }
                }
                for (i16 = 0; i16 < i28; i16++) {
                    view2 = this.H[i16];
                    if (this.f1624r.c(view2) != i15) {
                        uVar2 = (u) view2.getLayoutParams();
                        Rect rect2 = uVar2.f1906b;
                        i22 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) uVar2).topMargin + ((ViewGroup.MarginLayoutParams) uVar2).bottomMargin;
                        i23 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) uVar2).leftMargin + ((ViewGroup.MarginLayoutParams) uVar2).rightMargin;
                        iD1 = d1(uVar2.f1922e, uVar2.f1923f);
                        if (this.f1622p == 1) {
                            iW2 = r0.w(false, iD1, 1073741824, i23, ((ViewGroup.MarginLayoutParams) uVar2).width);
                            iW = View.MeasureSpec.makeMeasureSpec(i15 - i22, 1073741824);
                        } else {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15 - i23, 1073741824);
                            iW = r0.w(false, iD1, 1073741824, i22, ((ViewGroup.MarginLayoutParams) uVar2).height);
                            iW2 = iMakeMeasureSpec;
                        }
                        if (t0(view2, iW2, iW, (s0) view2.getLayoutParams())) {
                            view2.measure(iW2, iW);
                        }
                    }
                }
                xVar.f1942a = i15;
                if (this.f1622p == 1) {
                    i21 = yVar.f1953f;
                    i19 = yVar.f1949b;
                    if (i21 == -1) {
                        iC = 0;
                        iL = 0;
                        i19 -= i15;
                        iL2 = i19;
                    } else {
                        iL2 = i19 + i15;
                        iC = 0;
                        iL = 0;
                    }
                } else {
                    i17 = yVar.f1953f;
                    i18 = yVar.f1949b;
                    if (i17 == -1) {
                        iC = i18 - i15;
                        iL = i18;
                    } else {
                        iL = i18 + i15;
                        iC = i18;
                    }
                    iL2 = 0;
                    i19 = 0;
                }
                for (i20 = 0; i20 < i28; i20++) {
                    view = this.H[i20];
                    uVar = (u) view.getLayoutParams();
                    if (this.f1622p == 1) {
                        int iE = E() + this.G[uVar.f1922e];
                        i19 = iE;
                        iL2 = this.f1624r.l(view) + iE;
                    } else if (P0()) {
                        int iC4 = C() + this.G[this.F - uVar.f1922e];
                        iL = iC4;
                        iC = iC4 - this.f1624r.l(view);
                    } else {
                        iC = C() + this.G[uVar.f1922e];
                        iL = this.f1624r.l(view) + iC;
                    }
                    r0.L(view, iC, i19, iL, iL2);
                    if (uVar.f1905a.isRemoved() || uVar.f1905a.isUpdated()) {
                        xVar.f1944c = true;
                    }
                    xVar.f1945d = view.hasFocusable() | xVar.f1945d;
                }
                Arrays.fill(this.H, (Object) null);
            }
            this.H[i28] = viewB;
        }
        if (i28 == 0) {
            xVar.f1943b = true;
            return;
        }
        if (z8) {
            i11 = i28;
            i10 = 0;
            i12 = 1;
        } else {
            i10 = i28 - 1;
            i11 = -1;
            i12 = -1;
        }
        i13 = 0;
        while (i10 != i11) {
            View view6 = this.H[i10];
            u uVar4 = (u) view6.getLayoutParams();
            int iG3 = g1(r0.F(view6), y0Var, e1Var);
            uVar4.f1923f = iG3;
            uVar4.f1922e = i13;
            i13 += iG3;
            i10 += i12;
        }
        f9 = 0.0f;
        i15 = 0;
        while (i14 < i28) {
            view3 = this.H[i14];
            if (yVar.f1958k == null) {
                r8 = 0;
                r8 = 0;
                if (z8) {
                    b(view3, -1, true);
                } else {
                    b(view3, 0, true);
                }
            } else if (z8) {
                r8 = 0;
                b(view3, -1, false);
            } else {
                r8 = 0;
                b(view3, 0, false);
            }
            recyclerView = this.f1886b;
            rect = this.L;
            if (recyclerView == null) {
                rect.set(r8, r8, r8, r8);
            } else {
                rect.set(recyclerView.K(view3));
            }
            h1(view3, i9, r8);
            iC3 = this.f1624r.c(view3);
            if (iC3 > i15) {
                i15 = iC3;
            }
            fL = (this.f1624r.l(view3) * 1.0f) / ((u) view3.getLayoutParams()).f1923f;
            if (fL > f9) {
                f9 = fL;
            }
        }
        if (z) {
            b1(Math.max(Math.round(f9 * this.F), i27));
            i15 = 0;
            while (i24 < i28) {
                View view7 = this.H[i24];
                h1(view7, 1073741824, true);
                iC2 = this.f1624r.c(view7);
                if (iC2 > i15) {
                    i15 = iC2;
                }
            }
        }
        while (i16 < i28) {
            view2 = this.H[i16];
            if (this.f1624r.c(view2) != i15) {
                uVar2 = (u) view2.getLayoutParams();
                Rect rect3 = uVar2.f1906b;
                i22 = rect3.top + rect3.bottom + ((ViewGroup.MarginLayoutParams) uVar2).topMargin + ((ViewGroup.MarginLayoutParams) uVar2).bottomMargin;
                i23 = rect3.left + rect3.right + ((ViewGroup.MarginLayoutParams) uVar2).leftMargin + ((ViewGroup.MarginLayoutParams) uVar2).rightMargin;
                iD1 = d1(uVar2.f1922e, uVar2.f1923f);
                if (this.f1622p == 1) {
                    iW2 = r0.w(false, iD1, 1073741824, i23, ((ViewGroup.MarginLayoutParams) uVar2).width);
                    iW = View.MeasureSpec.makeMeasureSpec(i15 - i22, 1073741824);
                } else {
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i15 - i23, 1073741824);
                    iW = r0.w(false, iD1, 1073741824, i22, ((ViewGroup.MarginLayoutParams) uVar2).height);
                    iW2 = iMakeMeasureSpec2;
                }
                if (t0(view2, iW2, iW, (s0) view2.getLayoutParams())) {
                    view2.measure(iW2, iW);
                }
            }
        }
        xVar.f1942a = i15;
        if (this.f1622p == 1) {
            i21 = yVar.f1953f;
            i19 = yVar.f1949b;
            if (i21 == -1) {
                iC = 0;
                iL = 0;
                i19 -= i15;
                iL2 = i19;
            } else {
                iL2 = i19 + i15;
                iC = 0;
                iL = 0;
            }
        } else {
            i17 = yVar.f1953f;
            i18 = yVar.f1949b;
            if (i17 == -1) {
                iC = i18 - i15;
                iL = i18;
            } else {
                iL = i18 + i15;
                iC = i18;
            }
            iL2 = 0;
            i19 = 0;
        }
        while (i20 < i28) {
            view = this.H[i20];
            uVar = (u) view.getLayoutParams();
            if (this.f1622p == 1) {
                int iE2 = E() + this.G[uVar.f1922e];
                i19 = iE2;
                iL2 = this.f1624r.l(view) + iE2;
            } else if (P0()) {
                int iC5 = C() + this.G[this.F - uVar.f1922e];
                iL = iC5;
                iC = iC5 - this.f1624r.l(view);
            } else {
                iC = C() + this.G[uVar.f1922e];
                iL = this.f1624r.l(view) + iC;
            }
            r0.L(view, iC, i19, iL, iL2);
            if (uVar.f1905a.isRemoved()) {
                xVar.f1944c = true;
            } else {
                xVar.f1944c = true;
            }
            xVar.f1945d = view.hasFocusable() | xVar.f1945d;
        }
        Arrays.fill(this.H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void R0(y0 y0Var, e1 e1Var, w wVar, int i9) {
        j1();
        if (e1Var.b() > 0 && !e1Var.f1735g) {
            boolean z = i9 == 1;
            int iF1 = f1(wVar.f1934b, y0Var, e1Var);
            if (z) {
                while (iF1 > 0) {
                    int i10 = wVar.f1934b;
                    if (i10 <= 0) {
                        break;
                    }
                    int i11 = i10 - 1;
                    wVar.f1934b = i11;
                    iF1 = f1(i11, y0Var, e1Var);
                }
            } else {
                int iB = e1Var.b() - 1;
                int i12 = wVar.f1934b;
                while (i12 < iB) {
                    int i13 = i12 + 1;
                    int iF2 = f1(i13, y0Var, e1Var);
                    if (iF2 <= iF1) {
                        break;
                    }
                    i12 = i13;
                    iF1 = iF2;
                }
                wVar.f1934b = i12;
            }
        }
        c1();
    }

    @Override // androidx.recyclerview.widget.r0
    public final void S(y0 y0Var, e1 e1Var, View view, s2.k kVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof u)) {
            R(view, kVar);
            return;
        }
        u uVar = (u) layoutParams;
        int iE1 = e1(uVar.f1905a.getLayoutPosition(), y0Var, e1Var);
        kVar.k(this.f1622p == 0 ? s2.j.a(uVar.f1922e, uVar.f1923f, iE1, 1, false) : s2.j.a(iE1, 1, uVar.f1922e, uVar.f1923f, false));
    }

    @Override // androidx.recyclerview.widget.r0
    public final void T(int i9, int i10) {
        t3 t3Var = this.K;
        t3Var.d();
        ((SparseIntArray) t3Var.f5506d).clear();
    }

    @Override // androidx.recyclerview.widget.r0
    public final void U() {
        t3 t3Var = this.K;
        t3Var.d();
        ((SparseIntArray) t3Var.f5506d).clear();
    }

    @Override // androidx.recyclerview.widget.r0
    public final void V(int i9, int i10) {
        t3 t3Var = this.K;
        t3Var.d();
        ((SparseIntArray) t3Var.f5506d).clear();
    }

    @Override // androidx.recyclerview.widget.r0
    public final void W(int i9, int i10) {
        t3 t3Var = this.K;
        t3Var.d();
        ((SparseIntArray) t3Var.f5506d).clear();
    }

    @Override // androidx.recyclerview.widget.r0
    public final void X(int i9, int i10) {
        t3 t3Var = this.K;
        t3Var.d();
        ((SparseIntArray) t3Var.f5506d).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void X0(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.X0(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final void Y(y0 y0Var, e1 e1Var) {
        boolean z = e1Var.f1735g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z) {
            int iV = v();
            for (int i9 = 0; i9 < iV; i9++) {
                u uVar = (u) u(i9).getLayoutParams();
                int layoutPosition = uVar.f1905a.getLayoutPosition();
                sparseIntArray2.put(layoutPosition, uVar.f1923f);
                sparseIntArray.put(layoutPosition, uVar.f1922e);
            }
        }
        super.Y(y0Var, e1Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final void Z(e1 e1Var) {
        super.Z(e1Var);
        this.E = false;
    }

    public final void b1(int i9) {
        int i10;
        int[] iArr = this.G;
        int i11 = this.F;
        if (iArr == null || iArr.length != i11 + 1 || iArr[iArr.length - 1] != i9) {
            iArr = new int[i11 + 1];
        }
        int i12 = 0;
        iArr[0] = 0;
        int i13 = i9 / i11;
        int i14 = i9 % i11;
        int i15 = 0;
        for (int i16 = 1; i16 <= i11; i16++) {
            i12 += i14;
            if (i12 <= 0 || i11 - i12 >= i14) {
                i10 = i13;
            } else {
                i10 = i13 + 1;
                i12 -= i11;
            }
            i15 += i10;
            iArr[i16] = i15;
        }
        this.G = iArr;
    }

    public final void c1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    public final int d1(int i9, int i10) {
        if (this.f1622p != 1 || !P0()) {
            int[] iArr = this.G;
            return iArr[i10 + i9] - iArr[i9];
        }
        int[] iArr2 = this.G;
        int i11 = this.F;
        return iArr2[i11 - i9] - iArr2[(i11 - i9) - i10];
    }

    public final int e1(int i9, y0 y0Var, e1 e1Var) {
        boolean z = e1Var.f1735g;
        t3 t3Var = this.K;
        if (!z) {
            return t3Var.a(i9, this.F);
        }
        int iB = y0Var.b(i9);
        if (iB != -1) {
            return t3Var.a(iB, this.F);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i9);
        return 0;
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean f(s0 s0Var) {
        return s0Var instanceof u;
    }

    public final int f1(int i9, y0 y0Var, e1 e1Var) {
        boolean z = e1Var.f1735g;
        t3 t3Var = this.K;
        if (!z) {
            return t3Var.b(i9, this.F);
        }
        int i10 = this.J.get(i9, -1);
        if (i10 != -1) {
            return i10;
        }
        int iB = y0Var.b(i9);
        if (iB != -1) {
            return t3Var.b(iB, this.F);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i9);
        return 0;
    }

    public final int g1(int i9, y0 y0Var, e1 e1Var) {
        boolean z = e1Var.f1735g;
        t3 t3Var = this.K;
        if (!z) {
            t3Var.getClass();
            return 1;
        }
        int i10 = this.I.get(i9, -1);
        if (i10 != -1) {
            return i10;
        }
        if (y0Var.b(i9) != -1) {
            t3Var.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i9);
        return 1;
    }

    public final void h1(View view, int i9, boolean z) {
        int iW;
        int iW2;
        u uVar = (u) view.getLayoutParams();
        Rect rect = uVar.f1906b;
        int i10 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) uVar).topMargin + ((ViewGroup.MarginLayoutParams) uVar).bottomMargin;
        int i11 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) uVar).leftMargin + ((ViewGroup.MarginLayoutParams) uVar).rightMargin;
        int iD1 = d1(uVar.f1922e, uVar.f1923f);
        if (this.f1622p == 1) {
            iW2 = r0.w(false, iD1, i9, i11, ((ViewGroup.MarginLayoutParams) uVar).width);
            iW = r0.w(true, this.f1624r.g(), this.f1897m, i10, ((ViewGroup.MarginLayoutParams) uVar).height);
        } else {
            int iW3 = r0.w(false, iD1, i9, i10, ((ViewGroup.MarginLayoutParams) uVar).height);
            int iW4 = r0.w(true, this.f1624r.g(), this.f1896l, i11, ((ViewGroup.MarginLayoutParams) uVar).width);
            iW = iW3;
            iW2 = iW4;
        }
        s0 s0Var = (s0) view.getLayoutParams();
        if (z ? t0(view, iW2, iW, s0Var) : r0(view, iW2, iW, s0Var)) {
            view.measure(iW2, iW);
        }
    }

    public final void i1(int i9) {
        if (i9 == this.F) {
            return;
        }
        this.E = true;
        if (i9 < 1) {
            throw new IllegalArgumentException(a2.a.k("Span count should be at least 1. Provided ", i9));
        }
        this.F = i9;
        this.K.d();
        i0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int j0(int i9, y0 y0Var, e1 e1Var) {
        j1();
        c1();
        return super.j0(i9, y0Var, e1Var);
    }

    public final void j1() {
        int iB;
        int iE;
        if (this.f1622p == 1) {
            iB = this.f1898n - D();
            iE = C();
        } else {
            iB = this.f1899o - B();
            iE = E();
        }
        b1(iB - iE);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int k(e1 e1Var) {
        return A0(e1Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int l(e1 e1Var) {
        return B0(e1Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int l0(int i9, y0 y0Var, e1 e1Var) {
        j1();
        c1();
        return super.l0(i9, y0Var, e1Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int n(e1 e1Var) {
        return A0(e1Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int o(e1 e1Var) {
        return B0(e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final void o0(Rect rect, int i9, int i10) {
        int iG;
        int iG2;
        if (this.G == null) {
            super.o0(rect, i9, i10);
        }
        int iD = D() + C();
        int iB = B() + E();
        if (this.f1622p == 1) {
            int iHeight = rect.height() + iB;
            RecyclerView recyclerView = this.f1886b;
            WeakHashMap weakHashMap = r2.y0.f7923a;
            iG2 = r0.g(i10, iHeight, r2.h0.d(recyclerView));
            int[] iArr = this.G;
            iG = r0.g(i9, iArr[iArr.length - 1] + iD, r2.h0.e(this.f1886b));
        } else {
            int iWidth = rect.width() + iD;
            RecyclerView recyclerView2 = this.f1886b;
            WeakHashMap weakHashMap2 = r2.y0.f7923a;
            iG = r0.g(i9, iWidth, r2.h0.e(recyclerView2));
            int[] iArr2 = this.G;
            iG2 = r0.g(i10, iArr2[iArr2.length - 1] + iB, r2.h0.d(this.f1886b));
        }
        this.f1886b.setMeasuredDimension(iG, iG2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final s0 r() {
        return this.f1622p == 0 ? new u(-2, -1) : new u(-1, -2);
    }

    @Override // androidx.recyclerview.widget.r0
    public final s0 s(Context context, AttributeSet attributeSet) {
        u uVar = new u(context, attributeSet);
        uVar.f1922e = -1;
        uVar.f1923f = 0;
        return uVar;
    }

    @Override // androidx.recyclerview.widget.r0
    public final s0 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            u uVar = new u((ViewGroup.MarginLayoutParams) layoutParams);
            uVar.f1922e = -1;
            uVar.f1923f = 0;
            return uVar;
        }
        u uVar2 = new u(layoutParams);
        uVar2.f1922e = -1;
        uVar2.f1923f = 0;
        return uVar2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final boolean w0() {
        return this.z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.r0
    public final int x(y0 y0Var, e1 e1Var) {
        if (this.f1622p == 1) {
            return this.F;
        }
        if (e1Var.b() < 1) {
            return 0;
        }
        return e1(e1Var.b() - 1, y0Var, e1Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void y0(e1 e1Var, y yVar, r rVar) {
        int i9;
        int i10 = this.F;
        for (int i11 = 0; i11 < this.F && (i9 = yVar.f1951d) >= 0 && i9 < e1Var.b() && i10 > 0; i11++) {
            rVar.a(yVar.f1951d, Math.max(0, yVar.f1954g));
            this.K.getClass();
            i10--;
            yVar.f1951d += yVar.f1952e;
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new t3();
        this.L = new Rect();
        i1(r0.G(context, attributeSet, i9, i10).f1873b);
    }
}
