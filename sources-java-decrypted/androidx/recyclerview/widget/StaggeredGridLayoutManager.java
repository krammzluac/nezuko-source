package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends r0 implements d1 {
    public final t1 B;
    public final int C;
    public boolean D;
    public boolean E;
    public o1 F;
    public final Rect G;
    public final l1 H;
    public final boolean I;
    public int[] J;
    public final m K;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f1665p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p1[] f1666q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final c0 f1667r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c0 f1668s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1669t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1670u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final v f1671v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1672w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final BitSet f1674y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1673x = false;
    public int z = -1;
    public int A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i9, int i10) {
        this.f1665p = -1;
        this.f1672w = false;
        t1 t1Var = new t1(1);
        this.B = t1Var;
        this.C = 2;
        this.G = new Rect();
        this.H = new l1(this);
        this.I = true;
        this.K = new m(1, this);
        q0 q0VarG = r0.G(context, attributeSet, i9, i10);
        int i11 = q0VarG.f1872a;
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i11 != this.f1669t) {
            this.f1669t = i11;
            c0 c0Var = this.f1667r;
            this.f1667r = this.f1668s;
            this.f1668s = c0Var;
            i0();
        }
        int i12 = q0VarG.f1873b;
        c(null);
        if (i12 != this.f1665p) {
            t1Var.d();
            i0();
            this.f1665p = i12;
            this.f1674y = new BitSet(this.f1665p);
            this.f1666q = new p1[this.f1665p];
            for (int i13 = 0; i13 < this.f1665p; i13++) {
                this.f1666q[i13] = new p1(this, i13);
            }
            i0();
        }
        boolean z = q0VarG.f1874c;
        c(null);
        o1 o1Var = this.F;
        if (o1Var != null && o1Var.z != z) {
            o1Var.z = z;
        }
        this.f1672w = z;
        i0();
        v vVar = new v();
        vVar.f1924a = true;
        vVar.f1929f = 0;
        vVar.f1930g = 0;
        this.f1671v = vVar;
        this.f1667r = c0.a(this, this.f1669t);
        this.f1668s = c0.a(this, 1 - this.f1669t);
    }

    public static int a1(int i9, int i10, int i11) {
        if (i10 == 0 && i11 == 0) {
            return i9;
        }
        int mode = View.MeasureSpec.getMode(i9);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i9) - i10) - i11), mode) : i9;
    }

    public final int A0(e1 e1Var) {
        if (v() == 0) {
            return 0;
        }
        c0 c0Var = this.f1667r;
        boolean z = this.I;
        return q4.a.F(e1Var, c0Var, E0(!z), D0(!z), this, this.I, this.f1673x);
    }

    public final int B0(e1 e1Var) {
        if (v() == 0) {
            return 0;
        }
        c0 c0Var = this.f1667r;
        boolean z = this.I;
        return q4.a.G(e1Var, c0Var, E0(!z), D0(!z), this, this.I);
    }

    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public final int C0(y0 y0Var, v vVar, e1 e1Var) {
        p1 p1Var;
        ?? r8;
        int i9;
        int iH;
        int iC;
        int iF;
        int iC2;
        int i10;
        int i11;
        int i12;
        int i13 = 1;
        this.f1674y.set(0, this.f1665p, true);
        v vVar2 = this.f1671v;
        int i14 = vVar2.f1932i ? vVar.f1928e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : vVar.f1928e == 1 ? vVar.f1930g + vVar.f1925b : vVar.f1929f - vVar.f1925b;
        int i15 = vVar.f1928e;
        for (int i16 = 0; i16 < this.f1665p; i16++) {
            if (!this.f1666q[i16].f1841a.isEmpty()) {
                Z0(this.f1666q[i16], i15, i14);
            }
        }
        int iE = this.f1673x ? this.f1667r.e() : this.f1667r.f();
        boolean z = false;
        while (true) {
            int i17 = vVar.f1926c;
            if (!(i17 >= 0 && i17 < e1Var.b()) || (!vVar2.f1932i && this.f1674y.isEmpty())) {
                break;
            }
            View view = y0Var.i(vVar.f1926c, Long.MAX_VALUE).itemView;
            vVar.f1926c += vVar.f1927d;
            m1 m1Var = (m1) view.getLayoutParams();
            int layoutPosition = m1Var.f1905a.getLayoutPosition();
            t1 t1Var = this.B;
            int[] iArr = (int[]) t1Var.f1920b;
            int i18 = (iArr == null || layoutPosition >= iArr.length) ? -1 : iArr[layoutPosition];
            if (i18 == -1) {
                if (Q0(vVar.f1928e)) {
                    i11 = this.f1665p - i13;
                    i10 = -1;
                    i12 = -1;
                } else {
                    i10 = this.f1665p;
                    i11 = 0;
                    i12 = 1;
                }
                p1 p1Var2 = null;
                if (vVar.f1928e == i13) {
                    int iF2 = this.f1667r.f();
                    int i19 = Integer.MAX_VALUE;
                    while (i11 != i10) {
                        p1 p1Var3 = this.f1666q[i11];
                        int iF3 = p1Var3.f(iF2);
                        if (iF3 < i19) {
                            i19 = iF3;
                            p1Var2 = p1Var3;
                        }
                        i11 += i12;
                    }
                } else {
                    int iE2 = this.f1667r.e();
                    int i20 = Integer.MIN_VALUE;
                    while (i11 != i10) {
                        p1 p1Var4 = this.f1666q[i11];
                        int iH2 = p1Var4.h(iE2);
                        if (iH2 > i20) {
                            p1Var2 = p1Var4;
                            i20 = iH2;
                        }
                        i11 += i12;
                    }
                }
                p1Var = p1Var2;
                t1Var.e(layoutPosition);
                ((int[]) t1Var.f1920b)[layoutPosition] = p1Var.f1845e;
            } else {
                p1Var = this.f1666q[i18];
            }
            m1Var.f1821e = p1Var;
            if (vVar.f1928e == 1) {
                r8 = 0;
                b(view, -1, false);
            } else {
                r8 = 0;
                b(view, 0, false);
            }
            if (this.f1669t == 1) {
                i9 = 1;
                O0(view, r0.w(r8, this.f1670u, this.f1896l, r8, ((ViewGroup.MarginLayoutParams) m1Var).width), r0.w(true, this.f1899o, this.f1897m, B() + E(), ((ViewGroup.MarginLayoutParams) m1Var).height));
            } else {
                i9 = 1;
                O0(view, r0.w(true, this.f1898n, this.f1896l, D() + C(), ((ViewGroup.MarginLayoutParams) m1Var).width), r0.w(false, this.f1670u, this.f1897m, 0, ((ViewGroup.MarginLayoutParams) m1Var).height));
            }
            if (vVar.f1928e == i9) {
                iC = p1Var.f(iE);
                iH = this.f1667r.c(view) + iC;
            } else {
                iH = p1Var.h(iE);
                iC = iH - this.f1667r.c(view);
            }
            if (vVar.f1928e == 1) {
                p1 p1Var5 = m1Var.f1821e;
                p1Var5.getClass();
                m1 m1Var2 = (m1) view.getLayoutParams();
                m1Var2.f1821e = p1Var5;
                ArrayList arrayList = p1Var5.f1841a;
                arrayList.add(view);
                p1Var5.f1843c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    p1Var5.f1842b = Integer.MIN_VALUE;
                }
                if (m1Var2.f1905a.isRemoved() || m1Var2.f1905a.isUpdated()) {
                    p1Var5.f1844d = p1Var5.f1846f.f1667r.c(view) + p1Var5.f1844d;
                }
            } else {
                p1 p1Var6 = m1Var.f1821e;
                p1Var6.getClass();
                m1 m1Var3 = (m1) view.getLayoutParams();
                m1Var3.f1821e = p1Var6;
                ArrayList arrayList2 = p1Var6.f1841a;
                arrayList2.add(0, view);
                p1Var6.f1842b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    p1Var6.f1843c = Integer.MIN_VALUE;
                }
                if (m1Var3.f1905a.isRemoved() || m1Var3.f1905a.isUpdated()) {
                    p1Var6.f1844d = p1Var6.f1846f.f1667r.c(view) + p1Var6.f1844d;
                }
            }
            if (N0() && this.f1669t == 1) {
                iC2 = this.f1668s.e() - (((this.f1665p - 1) - p1Var.f1845e) * this.f1670u);
                iF = iC2 - this.f1668s.c(view);
            } else {
                iF = this.f1668s.f() + (p1Var.f1845e * this.f1670u);
                iC2 = this.f1668s.c(view) + iF;
            }
            if (this.f1669t == 1) {
                r0.L(view, iF, iC, iC2, iH);
            } else {
                r0.L(view, iC, iF, iH, iC2);
            }
            Z0(p1Var, vVar2.f1928e, i14);
            S0(y0Var, vVar2);
            if (vVar2.f1931h && view.hasFocusable()) {
                this.f1674y.set(p1Var.f1845e, false);
            }
            i13 = 1;
            z = true;
        }
        if (!z) {
            S0(y0Var, vVar2);
        }
        int iF4 = vVar2.f1928e == -1 ? this.f1667r.f() - K0(this.f1667r.f()) : J0(this.f1667r.e()) - this.f1667r.e();
        if (iF4 > 0) {
            return Math.min(vVar.f1925b, iF4);
        }
        return 0;
    }

    public final View D0(boolean z) {
        int iF = this.f1667r.f();
        int iE = this.f1667r.e();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iD = this.f1667r.d(viewU);
            int iB = this.f1667r.b(viewU);
            if (iB > iF && iD < iE) {
                if (iB <= iE || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final View E0(boolean z) {
        int iF = this.f1667r.f();
        int iE = this.f1667r.e();
        int iV = v();
        View view = null;
        for (int i9 = 0; i9 < iV; i9++) {
            View viewU = u(i9);
            int iD = this.f1667r.d(viewU);
            if (this.f1667r.b(viewU) > iF && iD < iE) {
                if (iD >= iF || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final void F0(y0 y0Var, e1 e1Var, boolean z) {
        int iE;
        int iJ0 = J0(Integer.MIN_VALUE);
        if (iJ0 != Integer.MIN_VALUE && (iE = this.f1667r.e() - iJ0) > 0) {
            int i9 = iE - (-W0(-iE, y0Var, e1Var));
            if (!z || i9 <= 0) {
                return;
            }
            this.f1667r.k(i9);
        }
    }

    public final void G0(y0 y0Var, e1 e1Var, boolean z) {
        int iF;
        int iK0 = K0(Integer.MAX_VALUE);
        if (iK0 != Integer.MAX_VALUE && (iF = iK0 - this.f1667r.f()) > 0) {
            int iW0 = iF - W0(iF, y0Var, e1Var);
            if (!z || iW0 <= 0) {
                return;
            }
            this.f1667r.k(-iW0);
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final int H(y0 y0Var, e1 e1Var) {
        return this.f1669t == 0 ? this.f1665p : super.H(y0Var, e1Var);
    }

    public final int H0() {
        if (v() == 0) {
            return 0;
        }
        return r0.F(u(0));
    }

    public final int I0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return r0.F(u(iV - 1));
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean J() {
        return this.C != 0;
    }

    public final int J0(int i9) {
        int iF = this.f1666q[0].f(i9);
        for (int i10 = 1; i10 < this.f1665p; i10++) {
            int iF2 = this.f1666q[i10].f(i9);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    public final int K0(int i9) {
        int iH = this.f1666q[0].h(i9);
        for (int i10 = 1; i10 < this.f1665p; i10++) {
            int iH2 = this.f1666q[i10].h(i9);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public final void L0(int i9, int i10, int i11) {
        int i12;
        int i13;
        t1 t1Var;
        int iI0;
        int iI1 = this.f1673x ? I0() : H0();
        if (i11 == 8) {
            if (i9 < i10) {
                i12 = i10 + 1;
            } else {
                i12 = i9 + 1;
                i13 = i10;
            }
            t1Var = this.B;
            t1Var.g(i13);
            if (i11 != 1) {
                t1Var.i(i9, i10);
            } else if (i11 != 2) {
                t1Var.j(i9, i10);
            } else if (i11 == 8) {
                t1Var.j(i9, 1);
                t1Var.i(i10, 1);
            }
            if (i12 <= iI1) {
                return;
            }
            if (this.f1673x) {
                iI0 = H0();
            } else {
                iI0 = I0();
            }
            if (i13 <= iI0) {
                i0();
            }
        }
        i12 = i9 + i10;
        i13 = i9;
        t1Var = this.B;
        t1Var.g(i13);
        if (i11 != 1) {
            t1Var.i(i9, i10);
        } else if (i11 != 2) {
            t1Var.j(i9, i10);
        } else if (i11 == 8) {
            t1Var.j(i9, 1);
            t1Var.i(i10, 1);
        }
        if (i12 <= iI1) {
            return;
        }
        if (this.f1673x) {
            iI0 = H0();
        } else {
            iI0 = I0();
        }
        if (i13 <= iI0) {
            i0();
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final void M(int i9) {
        super.M(i9);
        for (int i10 = 0; i10 < this.f1665p; i10++) {
            p1 p1Var = this.f1666q[i10];
            int i11 = p1Var.f1842b;
            if (i11 != Integer.MIN_VALUE) {
                p1Var.f1842b = i11 + i9;
            }
            int i12 = p1Var.f1843c;
            if (i12 != Integer.MIN_VALUE) {
                p1Var.f1843c = i12 + i9;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x002c A[SYNTHETIC] */
    public final View M0() {
        boolean z;
        boolean z8;
        View view;
        int iV = v();
        int i9 = iV - 1;
        BitSet bitSet = new BitSet(this.f1665p);
        bitSet.set(0, this.f1665p, true);
        byte b9 = (this.f1669t == 1 && N0()) ? (byte) 1 : (byte) -1;
        if (this.f1673x) {
            iV = -1;
        } else {
            i9 = 0;
        }
        int i10 = i9 < iV ? 1 : -1;
        while (i9 != iV) {
            View viewU = u(i9);
            m1 m1Var = (m1) viewU.getLayoutParams();
            if (bitSet.get(m1Var.f1821e.f1845e)) {
                p1 p1Var = m1Var.f1821e;
                if (this.f1673x) {
                    int i11 = p1Var.f1843c;
                    if (i11 == Integer.MIN_VALUE) {
                        p1Var.a();
                        i11 = p1Var.f1843c;
                    }
                    if (i11 < this.f1667r.e()) {
                        ArrayList arrayList = p1Var.f1841a;
                        view = (View) arrayList.get(arrayList.size() - 1);
                        ((m1) view.getLayoutParams()).getClass();
                        return viewU;
                    }
                    bitSet.clear(m1Var.f1821e.f1845e);
                } else {
                    int i12 = p1Var.f1842b;
                    if (i12 == Integer.MIN_VALUE) {
                        View view2 = (View) p1Var.f1841a.get(0);
                        m1 m1Var2 = (m1) view2.getLayoutParams();
                        p1Var.f1842b = p1Var.f1846f.f1667r.d(view2);
                        m1Var2.getClass();
                        i12 = p1Var.f1842b;
                    }
                    if (i12 > this.f1667r.f()) {
                        view = (View) p1Var.f1841a.get(0);
                        ((m1) view.getLayoutParams()).getClass();
                        return viewU;
                    }
                    bitSet.clear(m1Var.f1821e.f1845e);
                }
            }
            i9 += i10;
            if (i9 != iV) {
                View viewU2 = u(i9);
                if (this.f1673x) {
                    int iB = this.f1667r.b(viewU);
                    int iB2 = this.f1667r.b(viewU2);
                    if (iB < iB2) {
                        return viewU;
                    }
                    if (iB == iB2) {
                        if (m1Var.f1821e.f1845e - ((m1) viewU2.getLayoutParams()).f1821e.f1845e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b9 < 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z != z8) {
                            return viewU;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int iD = this.f1667r.d(viewU);
                    int iD2 = this.f1667r.d(viewU2);
                    if (iD > iD2) {
                        return viewU;
                    }
                    if (iD == iD2) {
                        if (m1Var.f1821e.f1845e - ((m1) viewU2.getLayoutParams()).f1821e.f1845e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b9 < 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z != z8) {
                            return viewU;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void N(int i9) {
        super.N(i9);
        for (int i10 = 0; i10 < this.f1665p; i10++) {
            p1 p1Var = this.f1666q[i10];
            int i11 = p1Var.f1842b;
            if (i11 != Integer.MIN_VALUE) {
                p1Var.f1842b = i11 + i9;
            }
            int i12 = p1Var.f1843c;
            if (i12 != Integer.MIN_VALUE) {
                p1Var.f1843c = i12 + i9;
            }
        }
    }

    public final boolean N0() {
        return A() == 1;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void O(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f1886b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i9 = 0; i9 < this.f1665p; i9++) {
            this.f1666q[i9].b();
        }
        recyclerView.requestLayout();
    }

    public final void O0(View view, int i9, int i10) {
        RecyclerView recyclerView = this.f1886b;
        Rect rect = this.G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.K(view));
        }
        m1 m1Var = (m1) view.getLayoutParams();
        int iA1 = a1(i9, ((ViewGroup.MarginLayoutParams) m1Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) m1Var).rightMargin + rect.right);
        int iA2 = a1(i10, ((ViewGroup.MarginLayoutParams) m1Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) m1Var).bottomMargin + rect.bottom);
        if (r0(view, iA1, iA2, m1Var)) {
            view.measure(iA1, iA2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0058  */
    /* JADX WARN: Code duplicated, block: B:46:0x0060  */
    @Override // androidx.recyclerview.widget.r0
    public final View P(View view, int i9, y0 y0Var, e1 e1Var) {
        View viewA;
        int i10;
        if (v() == 0) {
            return null;
        }
        RecyclerView recyclerView = this.f1886b;
        if (recyclerView == null || (viewA = recyclerView.A(view)) == null || this.f1885a.j(viewA)) {
            viewA = null;
        }
        if (viewA == null) {
            return null;
        }
        V0();
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 != 17) {
                    if (i9 != 33) {
                        if (i9 == 66 ? this.f1669t == 0 : !(i9 != 130 || this.f1669t != 1)) {
                            i10 = 1;
                        }
                    } else if (this.f1669t == 1) {
                        i10 = -1;
                    }
                    i10 = Integer.MIN_VALUE;
                } else if (this.f1669t == 0) {
                    i10 = -1;
                } else {
                    i10 = Integer.MIN_VALUE;
                }
            } else if (this.f1669t != 1 && N0()) {
                i10 = -1;
            } else {
                i10 = 1;
            }
        } else if (this.f1669t != 1 && N0()) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        if (i10 == Integer.MIN_VALUE) {
            return null;
        }
        m1 m1Var = (m1) viewA.getLayoutParams();
        m1Var.getClass();
        p1 p1Var = m1Var.f1821e;
        int iI0 = i10 == 1 ? I0() : H0();
        Y0(iI0, e1Var);
        X0(i10);
        v vVar = this.f1671v;
        vVar.f1926c = vVar.f1927d + iI0;
        vVar.f1925b = (int) (this.f1667r.g() * 0.33333334f);
        vVar.f1931h = true;
        vVar.f1924a = false;
        C0(y0Var, vVar, e1Var);
        this.D = this.f1673x;
        View viewG = p1Var.g(iI0, i10);
        if (viewG != null && viewG != viewA) {
            return viewG;
        }
        if (Q0(i10)) {
            for (int i11 = this.f1665p - 1; i11 >= 0; i11--) {
                View viewG2 = this.f1666q[i11].g(iI0, i10);
                if (viewG2 != null && viewG2 != viewA) {
                    return viewG2;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f1665p; i12++) {
                View viewG3 = this.f1666q[i12].g(iI0, i10);
                if (viewG3 != null && viewG3 != viewA) {
                    return viewG3;
                }
            }
        }
        boolean z = (this.f1672w ^ true) == (i10 == -1);
        View viewQ = q(z ? p1Var.c() : p1Var.d());
        if (viewQ != null && viewQ != viewA) {
            return viewQ;
        }
        if (Q0(i10)) {
            for (int i13 = this.f1665p - 1; i13 >= 0; i13--) {
                if (i13 != p1Var.f1845e) {
                    p1[] p1VarArr = this.f1666q;
                    View viewQ2 = q(z ? p1VarArr[i13].c() : p1VarArr[i13].d());
                    if (viewQ2 != null && viewQ2 != viewA) {
                        return viewQ2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f1665p; i14++) {
                p1[] p1VarArr2 = this.f1666q;
                View viewQ3 = q(z ? p1VarArr2[i14].c() : p1VarArr2[i14].d());
                if (viewQ3 != null && viewQ3 != viewA) {
                    return viewQ3;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:128:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:267:0x0418  */
    /* JADX WARN: Code duplicated, block: B:278:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x01de A[SYNTHETIC] */
    public final void P0(y0 y0Var, e1 e1Var, boolean z) {
        int i9;
        int i10;
        boolean z8;
        int i11;
        int i12;
        int i13;
        o1 o1Var;
        int iV;
        int i14;
        int iF;
        int iF2;
        int iV2;
        int i15;
        int iE;
        int iE2;
        int iF3;
        int iD;
        boolean z9;
        o1 o1Var2 = this.F;
        l1 l1Var = this.H;
        if (!(o1Var2 == null && this.z == -1) && e1Var.b() == 0) {
            d0(y0Var);
            l1Var.a();
            return;
        }
        boolean z10 = (l1Var.f1810e && this.z == -1 && this.F == null) ? false : true;
        t1 t1Var = this.B;
        StaggeredGridLayoutManager staggeredGridLayoutManager = l1Var.f1812g;
        if (z10) {
            l1Var.a();
            o1 o1Var3 = this.F;
            if (o1Var3 != null) {
                int i16 = o1Var3.f1833u;
                if (i16 > 0) {
                    if (i16 == this.f1665p) {
                        for (int i17 = 0; i17 < this.f1665p; i17++) {
                            this.f1666q[i17].b();
                            o1 o1Var4 = this.F;
                            int iE3 = o1Var4.f1834v[i17];
                            if (iE3 != Integer.MIN_VALUE) {
                                iE3 += o1Var4.A ? this.f1667r.e() : this.f1667r.f();
                            }
                            p1 p1Var = this.f1666q[i17];
                            p1Var.f1842b = iE3;
                            p1Var.f1843c = iE3;
                        }
                    } else {
                        o1Var3.f1834v = null;
                        o1Var3.f1833u = 0;
                        o1Var3.f1835w = 0;
                        o1Var3.f1836x = null;
                        o1Var3.f1837y = null;
                        o1Var3.f1831s = o1Var3.f1832t;
                    }
                }
                o1 o1Var5 = this.F;
                this.E = o1Var5.B;
                boolean z11 = o1Var5.z;
                c(null);
                o1 o1Var6 = this.F;
                if (o1Var6 != null && o1Var6.z != z11) {
                    o1Var6.z = z11;
                }
                this.f1672w = z11;
                i0();
                V0();
                o1 o1Var7 = this.F;
                int i18 = o1Var7.f1831s;
                if (i18 != -1) {
                    this.z = i18;
                    z9 = o1Var7.A;
                } else {
                    z9 = this.f1673x;
                }
                l1Var.f1808c = z9;
                if (o1Var7.f1835w > 1) {
                    t1Var.f1920b = o1Var7.f1836x;
                    t1Var.f1921c = o1Var7.f1837y;
                }
            } else {
                V0();
                l1Var.f1808c = this.f1673x;
            }
            if (e1Var.f1735g || (i15 = this.z) == -1) {
                if (this.D) {
                    int iB = e1Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iF2 = 0;
                            break;
                        }
                        iF2 = r0.F(u(iV2));
                        if (iF2 < 0 && iF2 < iB) {
                            break;
                        } else {
                            iV2--;
                        }
                    }
                } else {
                    int iB2 = e1Var.b();
                    iV = v();
                    i14 = 0;
                    while (true) {
                        if (i14 >= iV) {
                            iF2 = 0;
                            break;
                        }
                        iF = r0.F(u(i14));
                        if (iF < 0 && iF < iB2) {
                            iF2 = iF;
                            break;
                        }
                        i14++;
                    }
                }
                l1Var.f1806a = iF2;
                l1Var.f1807b = Integer.MIN_VALUE;
            } else if (i15 < 0 || i15 >= e1Var.b()) {
                this.z = -1;
                this.A = Integer.MIN_VALUE;
                if (this.D) {
                    int iB3 = e1Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iF2 = 0;
                            break;
                        } else {
                            iF2 = r0.F(u(iV2));
                            if (iF2 < 0) {
                            }
                            iV2--;
                        }
                    }
                } else {
                    int iB4 = e1Var.b();
                    iV = v();
                    i14 = 0;
                    while (true) {
                        if (i14 >= iV) {
                            iF2 = 0;
                            break;
                        } else {
                            iF = r0.F(u(i14));
                            if (iF < 0) {
                            }
                            i14++;
                        }
                    }
                }
                l1Var.f1806a = iF2;
                l1Var.f1807b = Integer.MIN_VALUE;
            } else {
                o1 o1Var8 = this.F;
                if (o1Var8 == null || o1Var8.f1831s == -1 || o1Var8.f1833u < 1) {
                    View viewQ = q(this.z);
                    if (viewQ != null) {
                        l1Var.f1806a = this.f1673x ? I0() : H0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (l1Var.f1808c) {
                                iF3 = this.f1667r.e() - this.A;
                                iD = this.f1667r.b(viewQ);
                            } else {
                                iF3 = this.f1667r.f() + this.A;
                                iD = this.f1667r.d(viewQ);
                            }
                            iE = iF3 - iD;
                        } else {
                            if (this.f1667r.c(viewQ) > this.f1667r.g()) {
                                iE2 = l1Var.f1808c ? this.f1667r.e() : this.f1667r.f();
                            } else {
                                int iD2 = this.f1667r.d(viewQ) - this.f1667r.f();
                                if (iD2 < 0) {
                                    iE2 = -iD2;
                                } else {
                                    iE = this.f1667r.e() - this.f1667r.b(viewQ);
                                    if (iE >= 0) {
                                        l1Var.f1807b = Integer.MIN_VALUE;
                                    }
                                }
                            }
                            l1Var.f1807b = iE2;
                        }
                        l1Var.f1807b = iE;
                    } else {
                        int i19 = this.z;
                        l1Var.f1806a = i19;
                        int i20 = this.A;
                        if (i20 == Integer.MIN_VALUE) {
                            boolean z12 = x0(i19) == 1;
                            l1Var.f1808c = z12;
                            l1Var.f1807b = z12 ? staggeredGridLayoutManager.f1667r.e() : staggeredGridLayoutManager.f1667r.f();
                        } else {
                            l1Var.f1807b = l1Var.f1808c ? staggeredGridLayoutManager.f1667r.e() - i20 : staggeredGridLayoutManager.f1667r.f() + i20;
                        }
                        l1Var.f1809d = true;
                    }
                } else {
                    l1Var.f1807b = Integer.MIN_VALUE;
                    l1Var.f1806a = this.z;
                }
            }
            l1Var.f1810e = true;
        }
        if (this.F == null && this.z == -1 && (l1Var.f1808c != this.D || N0() != this.E)) {
            t1Var.d();
            l1Var.f1809d = true;
        }
        if (v() > 0 && ((o1Var = this.F) == null || o1Var.f1833u < 1)) {
            if (l1Var.f1809d) {
                for (int i21 = 0; i21 < this.f1665p; i21++) {
                    this.f1666q[i21].b();
                    int i22 = l1Var.f1807b;
                    if (i22 != Integer.MIN_VALUE) {
                        p1 p1Var2 = this.f1666q[i21];
                        p1Var2.f1842b = i22;
                        p1Var2.f1843c = i22;
                    }
                }
            } else if (z10 || l1Var.f1811f == null) {
                for (int i23 = 0; i23 < this.f1665p; i23++) {
                    p1 p1Var3 = this.f1666q[i23];
                    boolean z13 = this.f1673x;
                    int i24 = l1Var.f1807b;
                    int iF4 = z13 ? p1Var3.f(Integer.MIN_VALUE) : p1Var3.h(Integer.MIN_VALUE);
                    p1Var3.b();
                    if (iF4 != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = p1Var3.f1846f;
                        if ((!z13 || iF4 >= staggeredGridLayoutManager2.f1667r.e()) && (z13 || iF4 <= staggeredGridLayoutManager2.f1667r.f())) {
                            if (i24 != Integer.MIN_VALUE) {
                                iF4 += i24;
                            }
                            p1Var3.f1843c = iF4;
                            p1Var3.f1842b = iF4;
                        }
                    }
                }
                p1[] p1VarArr = this.f1666q;
                int length = p1VarArr.length;
                int[] iArr = l1Var.f1811f;
                if (iArr == null || iArr.length < length) {
                    l1Var.f1811f = new int[staggeredGridLayoutManager.f1666q.length];
                }
                for (int i25 = 0; i25 < length; i25++) {
                    l1Var.f1811f[i25] = p1VarArr[i25].h(Integer.MIN_VALUE);
                }
            } else {
                for (int i26 = 0; i26 < this.f1665p; i26++) {
                    p1 p1Var4 = this.f1666q[i26];
                    p1Var4.b();
                    int i27 = l1Var.f1811f[i26];
                    p1Var4.f1842b = i27;
                    p1Var4.f1843c = i27;
                }
            }
        }
        p(y0Var);
        v vVar = this.f1671v;
        vVar.f1924a = false;
        int iG = this.f1668s.g();
        this.f1670u = iG / this.f1665p;
        b0 b0Var = (b0) this.f1668s;
        int i28 = b0Var.f1702d;
        r0 r0Var = b0Var.f1707a;
        switch (i28) {
            case 0:
                i9 = r0Var.f1896l;
                break;
            default:
                i9 = r0Var.f1897m;
                break;
        }
        View.MeasureSpec.makeMeasureSpec(iG, i9);
        Y0(l1Var.f1806a, e1Var);
        if (l1Var.f1808c) {
            X0(-1);
            C0(y0Var, vVar, e1Var);
            X0(1);
        } else {
            X0(1);
            C0(y0Var, vVar, e1Var);
            X0(-1);
        }
        vVar.f1926c = l1Var.f1806a + vVar.f1927d;
        C0(y0Var, vVar, e1Var);
        b0 b0Var2 = (b0) this.f1668s;
        int i29 = b0Var2.f1702d;
        r0 r0Var2 = b0Var2.f1707a;
        switch (i29) {
            case 0:
                i10 = r0Var2.f1896l;
                break;
            default:
                i10 = r0Var2.f1897m;
                break;
        }
        if (i10 != 1073741824) {
            int iV3 = v();
            float fMax = 0.0f;
            for (int i30 = 0; i30 < iV3; i30++) {
                View viewU = u(i30);
                float fC = this.f1668s.c(viewU);
                if (fC >= fMax) {
                    ((m1) viewU.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i31 = this.f1670u;
            int iRound = Math.round(fMax * this.f1665p);
            c0 c0Var = this.f1668s;
            b0 b0Var3 = (b0) c0Var;
            int i32 = b0Var3.f1702d;
            r0 r0Var3 = b0Var3.f1707a;
            switch (i32) {
                case 0:
                    i11 = r0Var3.f1896l;
                    break;
                default:
                    i11 = r0Var3.f1897m;
                    break;
            }
            if (i11 == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, c0Var.g());
            }
            this.f1670u = iRound / this.f1665p;
            b0 b0Var4 = (b0) this.f1668s;
            int i33 = b0Var4.f1702d;
            r0 r0Var4 = b0Var4.f1707a;
            switch (i33) {
                case 0:
                    i12 = r0Var4.f1896l;
                    break;
                default:
                    i12 = r0Var4.f1897m;
                    break;
            }
            View.MeasureSpec.makeMeasureSpec(iRound, i12);
            if (this.f1670u != i31) {
                for (int i34 = 0; i34 < iV3; i34++) {
                    View viewU2 = u(i34);
                    m1 m1Var = (m1) viewU2.getLayoutParams();
                    m1Var.getClass();
                    if (N0() && this.f1669t == 1) {
                        int i35 = -((this.f1665p - 1) - m1Var.f1821e.f1845e);
                        i13 = (this.f1670u * i35) - (i35 * i31);
                    } else {
                        int i36 = m1Var.f1821e.f1845e;
                        int i37 = this.f1669t;
                        i13 = (this.f1670u * i36) - (i36 * i31);
                        if (i37 != 1) {
                            viewU2.offsetTopAndBottom(i13);
                        }
                    }
                    viewU2.offsetLeftAndRight(i13);
                }
            }
        }
        if (v() > 0) {
            if (this.f1673x) {
                F0(y0Var, e1Var, true);
                G0(y0Var, e1Var, false);
            } else {
                G0(y0Var, e1Var, true);
                F0(y0Var, e1Var, false);
            }
        }
        if (z && !e1Var.f1735g && this.C != 0 && v() > 0 && M0() != null) {
            RecyclerView recyclerView = this.f1886b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.K);
            }
            z8 = y0();
        }
        if (e1Var.f1735g) {
            l1Var.a();
        }
        this.D = l1Var.f1808c;
        this.E = N0();
        if (z8) {
            l1Var.a();
            P0(y0Var, e1Var, false);
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final void Q(AccessibilityEvent accessibilityEvent) {
        super.Q(accessibilityEvent);
        if (v() > 0) {
            View viewE0 = E0(false);
            View viewD0 = D0(false);
            if (viewE0 == null || viewD0 == null) {
                return;
            }
            int iF = r0.F(viewE0);
            int iF2 = r0.F(viewD0);
            if (iF < iF2) {
                accessibilityEvent.setFromIndex(iF);
                accessibilityEvent.setToIndex(iF2);
            } else {
                accessibilityEvent.setFromIndex(iF2);
                accessibilityEvent.setToIndex(iF);
            }
        }
    }

    public final boolean Q0(int i9) {
        if (this.f1669t == 0) {
            return (i9 == -1) != this.f1673x;
        }
        return ((i9 == -1) == this.f1673x) == N0();
    }

    public final void R0(int i9, e1 e1Var) {
        int iH0;
        int i10;
        if (i9 > 0) {
            iH0 = I0();
            i10 = 1;
        } else {
            iH0 = H0();
            i10 = -1;
        }
        v vVar = this.f1671v;
        vVar.f1924a = true;
        Y0(iH0, e1Var);
        X0(i10);
        vVar.f1926c = iH0 + vVar.f1927d;
        vVar.f1925b = Math.abs(i9);
    }

    @Override // androidx.recyclerview.widget.r0
    public final void S(y0 y0Var, e1 e1Var, View view, s2.k kVar) {
        s2.j jVarA;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof m1)) {
            R(view, kVar);
            return;
        }
        m1 m1Var = (m1) layoutParams;
        if (this.f1669t == 0) {
            p1 p1Var = m1Var.f1821e;
            jVarA = s2.j.a(p1Var == null ? -1 : p1Var.f1845e, 1, -1, -1, false);
        } else {
            p1 p1Var2 = m1Var.f1821e;
            jVarA = s2.j.a(-1, -1, p1Var2 == null ? -1 : p1Var2.f1845e, 1, false);
        }
        kVar.k(jVarA);
    }

    public final void S0(y0 y0Var, v vVar) {
        int iMin;
        if (!vVar.f1924a || vVar.f1932i) {
            return;
        }
        if (vVar.f1925b == 0) {
            if (vVar.f1928e == -1) {
                T0(vVar.f1930g, y0Var);
                return;
            } else {
                U0(vVar.f1929f, y0Var);
                return;
            }
        }
        int i9 = 1;
        if (vVar.f1928e == -1) {
            int i10 = vVar.f1929f;
            int iH = this.f1666q[0].h(i10);
            while (i9 < this.f1665p) {
                int iH2 = this.f1666q[i9].h(i10);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i9++;
            }
            int i11 = i10 - iH;
            T0(i11 < 0 ? vVar.f1930g : vVar.f1930g - Math.min(i11, vVar.f1925b), y0Var);
            return;
        }
        int i12 = vVar.f1930g;
        int iF = this.f1666q[0].f(i12);
        while (i9 < this.f1665p) {
            int iF2 = this.f1666q[i9].f(i12);
            if (iF2 < iF) {
                iF = iF2;
            }
            i9++;
        }
        int i13 = iF - vVar.f1930g;
        if (i13 < 0) {
            iMin = vVar.f1929f;
        } else {
            iMin = Math.min(i13, vVar.f1925b) + vVar.f1929f;
        }
        U0(iMin, y0Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final void T(int i9, int i10) {
        L0(i9, i10, 1);
    }

    public final void T0(int i9, y0 y0Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            if (this.f1667r.d(viewU) < i9 || this.f1667r.j(viewU) < i9) {
                return;
            }
            m1 m1Var = (m1) viewU.getLayoutParams();
            m1Var.getClass();
            if (m1Var.f1821e.f1841a.size() == 1) {
                return;
            }
            p1 p1Var = m1Var.f1821e;
            ArrayList arrayList = p1Var.f1841a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            m1 m1Var2 = (m1) view.getLayoutParams();
            m1Var2.f1821e = null;
            if (m1Var2.f1905a.isRemoved() || m1Var2.f1905a.isUpdated()) {
                p1Var.f1844d -= p1Var.f1846f.f1667r.c(view);
            }
            if (size == 1) {
                p1Var.f1842b = Integer.MIN_VALUE;
            }
            p1Var.f1843c = Integer.MIN_VALUE;
            f0(viewU, y0Var);
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final void U() {
        this.B.d();
        i0();
    }

    public final void U0(int i9, y0 y0Var) {
        while (v() > 0) {
            View viewU = u(0);
            if (this.f1667r.b(viewU) > i9 || this.f1667r.i(viewU) > i9) {
                return;
            }
            m1 m1Var = (m1) viewU.getLayoutParams();
            m1Var.getClass();
            if (m1Var.f1821e.f1841a.size() == 1) {
                return;
            }
            p1 p1Var = m1Var.f1821e;
            ArrayList arrayList = p1Var.f1841a;
            View view = (View) arrayList.remove(0);
            m1 m1Var2 = (m1) view.getLayoutParams();
            m1Var2.f1821e = null;
            if (arrayList.size() == 0) {
                p1Var.f1843c = Integer.MIN_VALUE;
            }
            if (m1Var2.f1905a.isRemoved() || m1Var2.f1905a.isUpdated()) {
                p1Var.f1844d -= p1Var.f1846f.f1667r.c(view);
            }
            p1Var.f1842b = Integer.MIN_VALUE;
            f0(viewU, y0Var);
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final void V(int i9, int i10) {
        L0(i9, i10, 8);
    }

    public final void V0() {
        this.f1673x = (this.f1669t == 1 || !N0()) ? this.f1672w : !this.f1672w;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void W(int i9, int i10) {
        L0(i9, i10, 2);
    }

    public final int W0(int i9, y0 y0Var, e1 e1Var) {
        if (v() == 0 || i9 == 0) {
            return 0;
        }
        R0(i9, e1Var);
        v vVar = this.f1671v;
        int iC0 = C0(y0Var, vVar, e1Var);
        if (vVar.f1925b >= iC0) {
            i9 = i9 < 0 ? -iC0 : iC0;
        }
        this.f1667r.k(-i9);
        this.D = this.f1673x;
        vVar.f1925b = 0;
        S0(y0Var, vVar);
        return i9;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void X(int i9, int i10) {
        L0(i9, i10, 4);
    }

    public final void X0(int i9) {
        v vVar = this.f1671v;
        vVar.f1928e = i9;
        vVar.f1927d = this.f1673x != (i9 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void Y(y0 y0Var, e1 e1Var) {
        P0(y0Var, e1Var, true);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:38:0x008a  */
    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    public final void Y0(int i9, e1 e1Var) {
        int iG;
        int iG2;
        RecyclerView recyclerView;
        int i10;
        r0 r0Var;
        int i11;
        c0 c0Var;
        int i12;
        r0 r0Var2;
        int i13;
        int i14;
        r0 r0Var3;
        int i15;
        int i16;
        v vVar = this.f1671v;
        boolean z = false;
        vVar.f1925b = 0;
        vVar.f1926c = i9;
        a0 a0Var = this.f1889e;
        if ((a0Var != null && a0Var.f1683e) && (i16 = e1Var.f1729a) != -1) {
            if (this.f1673x == (i16 < i9)) {
                iG = this.f1667r.g();
            } else {
                iG2 = this.f1667r.g();
                iG = 0;
            }
            recyclerView = this.f1886b;
            if (recyclerView == null && recyclerView.f1662y) {
                vVar.f1929f = this.f1667r.f() - iG2;
                vVar.f1930g = this.f1667r.e() + iG;
            } else {
                b0 b0Var = (b0) this.f1667r;
                i10 = b0Var.f1702d;
                r0Var = b0Var.f1707a;
                switch (i10) {
                    case 0:
                        i11 = r0Var.f1898n;
                        break;
                    default:
                        i11 = r0Var.f1899o;
                        break;
                }
                vVar.f1930g = i11 + iG;
                vVar.f1929f = -iG2;
            }
            vVar.f1931h = false;
            vVar.f1924a = true;
            c0Var = this.f1667r;
            b0 b0Var2 = (b0) c0Var;
            i12 = b0Var2.f1702d;
            r0Var2 = b0Var2.f1707a;
            switch (i12) {
                case 0:
                    i13 = r0Var2.f1896l;
                    break;
                default:
                    i13 = r0Var2.f1897m;
                    break;
            }
            if (i13 == 0) {
                b0 b0Var3 = (b0) c0Var;
                i14 = b0Var3.f1702d;
                r0Var3 = b0Var3.f1707a;
                switch (i14) {
                    case 0:
                        i15 = r0Var3.f1898n;
                        break;
                    default:
                        i15 = r0Var3.f1899o;
                        break;
                }
                if (i15 == 0) {
                    z = true;
                }
            }
            vVar.f1932i = z;
        }
        iG = 0;
        iG2 = 0;
        recyclerView = this.f1886b;
        if (recyclerView == null) {
            b0 b0Var4 = (b0) this.f1667r;
            i10 = b0Var4.f1702d;
            r0Var = b0Var4.f1707a;
            switch (i10) {
                case 0:
                    i11 = r0Var.f1898n;
                    break;
                default:
                    i11 = r0Var.f1899o;
                    break;
            }
            vVar.f1930g = i11 + iG;
            vVar.f1929f = -iG2;
        } else {
            b0 b0Var5 = (b0) this.f1667r;
            i10 = b0Var5.f1702d;
            r0Var = b0Var5.f1707a;
            switch (i10) {
                case 0:
                    i11 = r0Var.f1898n;
                    break;
                default:
                    i11 = r0Var.f1899o;
                    break;
            }
            vVar.f1930g = i11 + iG;
            vVar.f1929f = -iG2;
        }
        vVar.f1931h = false;
        vVar.f1924a = true;
        c0Var = this.f1667r;
        b0 b0Var6 = (b0) c0Var;
        i12 = b0Var6.f1702d;
        r0Var2 = b0Var6.f1707a;
        switch (i12) {
            case 0:
                i13 = r0Var2.f1896l;
                break;
            default:
                i13 = r0Var2.f1897m;
                break;
        }
        if (i13 == 0) {
            b0 b0Var7 = (b0) c0Var;
            i14 = b0Var7.f1702d;
            r0Var3 = b0Var7.f1707a;
            switch (i14) {
                case 0:
                    i15 = r0Var3.f1898n;
                    break;
                default:
                    i15 = r0Var3.f1899o;
                    break;
            }
            if (i15 == 0) {
                z = true;
            }
        }
        vVar.f1932i = z;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void Z(e1 e1Var) {
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    public final void Z0(p1 p1Var, int i9, int i10) {
        int i11 = p1Var.f1844d;
        int i12 = p1Var.f1845e;
        if (i9 == -1) {
            int i13 = p1Var.f1842b;
            if (i13 == Integer.MIN_VALUE) {
                View view = (View) p1Var.f1841a.get(0);
                m1 m1Var = (m1) view.getLayoutParams();
                p1Var.f1842b = p1Var.f1846f.f1667r.d(view);
                m1Var.getClass();
                i13 = p1Var.f1842b;
            }
            if (i13 + i11 > i10) {
                return;
            }
        } else {
            int i14 = p1Var.f1843c;
            if (i14 == Integer.MIN_VALUE) {
                p1Var.a();
                i14 = p1Var.f1843c;
            }
            if (i14 - i11 < i10) {
                return;
            }
        }
        this.f1674y.set(i12, false);
    }

    @Override // androidx.recyclerview.widget.d1
    public final PointF a(int i9) {
        int iX0 = x0(i9);
        PointF pointF = new PointF();
        if (iX0 == 0) {
            return null;
        }
        if (this.f1669t == 0) {
            pointF.x = iX0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iX0;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void a0(Parcelable parcelable) {
        if (parcelable instanceof o1) {
            this.F = (o1) parcelable;
            i0();
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final Parcelable b0() {
        int iH;
        int iF;
        int[] iArr;
        o1 o1Var = this.F;
        if (o1Var != null) {
            o1 o1Var2 = new o1();
            o1Var2.f1833u = o1Var.f1833u;
            o1Var2.f1831s = o1Var.f1831s;
            o1Var2.f1832t = o1Var.f1832t;
            o1Var2.f1834v = o1Var.f1834v;
            o1Var2.f1835w = o1Var.f1835w;
            o1Var2.f1836x = o1Var.f1836x;
            o1Var2.z = o1Var.z;
            o1Var2.A = o1Var.A;
            o1Var2.B = o1Var.B;
            o1Var2.f1837y = o1Var.f1837y;
            return o1Var2;
        }
        o1 o1Var3 = new o1();
        o1Var3.z = this.f1672w;
        o1Var3.A = this.D;
        o1Var3.B = this.E;
        t1 t1Var = this.B;
        if (t1Var == null || (iArr = (int[]) t1Var.f1920b) == null) {
            o1Var3.f1835w = 0;
        } else {
            o1Var3.f1836x = iArr;
            o1Var3.f1835w = iArr.length;
            o1Var3.f1837y = (List) t1Var.f1921c;
        }
        if (v() > 0) {
            o1Var3.f1831s = this.D ? I0() : H0();
            View viewD0 = this.f1673x ? D0(true) : E0(true);
            o1Var3.f1832t = viewD0 != null ? r0.F(viewD0) : -1;
            int i9 = this.f1665p;
            o1Var3.f1833u = i9;
            o1Var3.f1834v = new int[i9];
            for (int i10 = 0; i10 < this.f1665p; i10++) {
                if (this.D) {
                    iH = this.f1666q[i10].f(Integer.MIN_VALUE);
                    if (iH != Integer.MIN_VALUE) {
                        iF = this.f1667r.e();
                        iH -= iF;
                    }
                } else {
                    iH = this.f1666q[i10].h(Integer.MIN_VALUE);
                    if (iH != Integer.MIN_VALUE) {
                        iF = this.f1667r.f();
                        iH -= iF;
                    }
                }
                o1Var3.f1834v[i10] = iH;
            }
        } else {
            o1Var3.f1831s = -1;
            o1Var3.f1832t = -1;
            o1Var3.f1833u = 0;
        }
        return o1Var3;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final void c0(int i9) {
        if (i9 == 0) {
            y0();
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean d() {
        return this.f1669t == 0;
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean e() {
        return this.f1669t == 1;
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean f(s0 s0Var) {
        return s0Var instanceof m1;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void h(int i9, int i10, e1 e1Var, r rVar) {
        v vVar;
        int iF;
        int iH;
        if (this.f1669t != 0) {
            i9 = i10;
        }
        if (v() == 0 || i9 == 0) {
            return;
        }
        R0(i9, e1Var);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.f1665p) {
            this.J = new int[this.f1665p];
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = this.f1665p;
            vVar = this.f1671v;
            if (i11 >= i13) {
                break;
            }
            if (vVar.f1927d == -1) {
                iF = vVar.f1929f;
                iH = this.f1666q[i11].h(iF);
            } else {
                iF = this.f1666q[i11].f(vVar.f1930g);
                iH = vVar.f1930g;
            }
            int i14 = iF - iH;
            if (i14 >= 0) {
                this.J[i12] = i14;
                i12++;
            }
            i11++;
        }
        Arrays.sort(this.J, 0, i12);
        for (int i15 = 0; i15 < i12; i15++) {
            int i16 = vVar.f1926c;
            if (i16 < 0 || i16 >= e1Var.b()) {
                return;
            }
            rVar.a(vVar.f1926c, this.J[i15]);
            vVar.f1926c += vVar.f1927d;
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final int j(e1 e1Var) {
        return z0(e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final int j0(int i9, y0 y0Var, e1 e1Var) {
        return W0(i9, y0Var, e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final int k(e1 e1Var) {
        return A0(e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final void k0(int i9) {
        o1 o1Var = this.F;
        if (o1Var != null && o1Var.f1831s != i9) {
            o1Var.f1834v = null;
            o1Var.f1833u = 0;
            o1Var.f1831s = -1;
            o1Var.f1832t = -1;
        }
        this.z = i9;
        this.A = Integer.MIN_VALUE;
        i0();
    }

    @Override // androidx.recyclerview.widget.r0
    public final int l(e1 e1Var) {
        return B0(e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final int l0(int i9, y0 y0Var, e1 e1Var) {
        return W0(i9, y0Var, e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final int m(e1 e1Var) {
        return z0(e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final int n(e1 e1Var) {
        return A0(e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final int o(e1 e1Var) {
        return B0(e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final void o0(Rect rect, int i9, int i10) {
        int iG;
        int iG2;
        int iD = D() + C();
        int iB = B() + E();
        if (this.f1669t == 1) {
            int iHeight = rect.height() + iB;
            RecyclerView recyclerView = this.f1886b;
            WeakHashMap weakHashMap = r2.y0.f7923a;
            iG2 = r0.g(i10, iHeight, r2.h0.d(recyclerView));
            iG = r0.g(i9, (this.f1670u * this.f1665p) + iD, r2.h0.e(this.f1886b));
        } else {
            int iWidth = rect.width() + iD;
            RecyclerView recyclerView2 = this.f1886b;
            WeakHashMap weakHashMap2 = r2.y0.f7923a;
            iG = r0.g(i9, iWidth, r2.h0.e(recyclerView2));
            iG2 = r0.g(i10, (this.f1670u * this.f1665p) + iB, r2.h0.d(this.f1886b));
        }
        this.f1886b.setMeasuredDimension(iG, iG2);
    }

    @Override // androidx.recyclerview.widget.r0
    public final s0 r() {
        return this.f1669t == 0 ? new m1(-2, -1) : new m1(-1, -2);
    }

    @Override // androidx.recyclerview.widget.r0
    public final s0 s(Context context, AttributeSet attributeSet) {
        return new m1(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.r0
    public final s0 t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new m1((ViewGroup.MarginLayoutParams) layoutParams) : new m1(layoutParams);
    }

    @Override // androidx.recyclerview.widget.r0
    public final void u0(RecyclerView recyclerView, int i9) {
        a0 a0Var = new a0(recyclerView.getContext());
        a0Var.f1679a = i9;
        v0(a0Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean w0() {
        return this.F == null;
    }

    @Override // androidx.recyclerview.widget.r0
    public final int x(y0 y0Var, e1 e1Var) {
        return this.f1669t == 1 ? this.f1665p : super.x(y0Var, e1Var);
    }

    public final int x0(int i9) {
        if (v() == 0) {
            return this.f1673x ? 1 : -1;
        }
        return (i9 < H0()) != this.f1673x ? -1 : 1;
    }

    public final boolean y0() {
        int iH0;
        if (v() != 0 && this.C != 0 && this.f1891g) {
            if (this.f1673x) {
                iH0 = I0();
                H0();
            } else {
                iH0 = H0();
                I0();
            }
            t1 t1Var = this.B;
            if (iH0 == 0 && M0() != null) {
                t1Var.d();
                this.f1890f = true;
                i0();
                return true;
            }
        }
        return false;
    }

    public final int z0(e1 e1Var) {
        if (v() == 0) {
            return 0;
        }
        c0 c0Var = this.f1667r;
        boolean z = this.I;
        return q4.a.E(e1Var, c0Var, E0(!z), D0(!z), this, this.I);
    }
}
