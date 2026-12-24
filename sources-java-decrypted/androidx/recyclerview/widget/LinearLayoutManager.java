package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends r0 implements d1 {
    public final w A;
    public final x B;
    public final int C;
    public final int[] D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1622p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public y f1623q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b0 f1624r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1625s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f1626t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1627u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1628v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1629w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1630x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1631y;
    public z z;

    public LinearLayoutManager(int i9) {
        this.f1622p = 1;
        this.f1626t = false;
        this.f1627u = false;
        this.f1628v = false;
        this.f1629w = true;
        this.f1630x = -1;
        this.f1631y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new w();
        this.B = new x();
        this.C = 2;
        this.D = new int[2];
        W0(i9);
        c(null);
        if (this.f1626t) {
            this.f1626t = false;
            i0();
        }
    }

    public final int A0(e1 e1Var) {
        if (v() == 0) {
            return 0;
        }
        D0();
        b0 b0Var = this.f1624r;
        boolean z = !this.f1629w;
        return q4.a.F(e1Var, b0Var, G0(z), F0(z), this, this.f1629w, this.f1627u);
    }

    public final int B0(e1 e1Var) {
        if (v() == 0) {
            return 0;
        }
        D0();
        b0 b0Var = this.f1624r;
        boolean z = !this.f1629w;
        return q4.a.G(e1Var, b0Var, G0(z), F0(z), this, this.f1629w);
    }

    public final int C0(int i9) {
        if (i9 == 1) {
            return (this.f1622p != 1 && P0()) ? 1 : -1;
        }
        if (i9 == 2) {
            return (this.f1622p != 1 && P0()) ? -1 : 1;
        }
        if (i9 == 17) {
            return this.f1622p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i9 == 33) {
            return this.f1622p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i9 != 66) {
            return (i9 == 130 && this.f1622p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f1622p == 0 ? 1 : Integer.MIN_VALUE;
    }

    public final void D0() {
        if (this.f1623q == null) {
            y yVar = new y();
            yVar.f1948a = true;
            yVar.f1955h = 0;
            yVar.f1956i = 0;
            yVar.f1958k = null;
            this.f1623q = yVar;
        }
    }

    public final int E0(y0 y0Var, y yVar, e1 e1Var, boolean z) {
        int i9;
        int i10 = yVar.f1950c;
        int i11 = yVar.f1954g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                yVar.f1954g = i11 + i10;
            }
            S0(y0Var, yVar);
        }
        int i12 = yVar.f1950c + yVar.f1955h;
        while (true) {
            if ((!yVar.f1959l && i12 <= 0) || (i9 = yVar.f1951d) < 0 || i9 >= e1Var.b()) {
                break;
            }
            x xVar = this.B;
            xVar.f1942a = 0;
            xVar.f1943b = false;
            xVar.f1944c = false;
            xVar.f1945d = false;
            Q0(y0Var, e1Var, yVar, xVar);
            if (!xVar.f1943b) {
                int i13 = yVar.f1949b;
                int i14 = xVar.f1942a;
                yVar.f1949b = (yVar.f1953f * i14) + i13;
                if (!xVar.f1944c || yVar.f1958k != null || !e1Var.f1735g) {
                    yVar.f1950c -= i14;
                    i12 -= i14;
                }
                int i15 = yVar.f1954g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + i14;
                    yVar.f1954g = i16;
                    int i17 = yVar.f1950c;
                    if (i17 < 0) {
                        yVar.f1954g = i16 + i17;
                    }
                    S0(y0Var, yVar);
                }
                if (z && xVar.f1945d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - yVar.f1950c;
    }

    public final View F0(boolean z) {
        int iV;
        int iV2;
        if (this.f1627u) {
            iV = 0;
            iV2 = v();
        } else {
            iV = v() - 1;
            iV2 = -1;
        }
        return J0(iV, iV2, z);
    }

    public final View G0(boolean z) {
        int iV;
        int iV2;
        if (this.f1627u) {
            iV = v() - 1;
            iV2 = -1;
        } else {
            iV = 0;
            iV2 = v();
        }
        return J0(iV, iV2, z);
    }

    public final int H0() {
        View viewJ0 = J0(v() - 1, -1, false);
        if (viewJ0 == null) {
            return -1;
        }
        return r0.F(viewJ0);
    }

    public final View I0(int i9, int i10) {
        int i11;
        int i12;
        D0();
        if (i10 <= i9 && i10 >= i9) {
            return u(i9);
        }
        if (this.f1624r.d(u(i9)) < this.f1624r.f()) {
            i11 = 16644;
            i12 = 16388;
        } else {
            i11 = 4161;
            i12 = 4097;
        }
        return (this.f1622p == 0 ? this.f1887c : this.f1888d).f(i9, i10, i11, i12);
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean J() {
        return true;
    }

    public final View J0(int i9, int i10, boolean z) {
        D0();
        return (this.f1622p == 0 ? this.f1887c : this.f1888d).f(i9, i10, z ? 24579 : 320, 320);
    }

    public View K0(y0 y0Var, e1 e1Var, int i9, int i10, int i11) {
        D0();
        int iF = this.f1624r.f();
        int iE = this.f1624r.e();
        int i12 = i10 > i9 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i9 != i10) {
            View viewU = u(i9);
            int iF2 = r0.F(viewU);
            if (iF2 >= 0 && iF2 < i11) {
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

    public final int L0(int i9, y0 y0Var, e1 e1Var, boolean z) {
        int iE;
        int iE2 = this.f1624r.e() - i9;
        if (iE2 <= 0) {
            return 0;
        }
        int i10 = -V0(-iE2, y0Var, e1Var);
        int i11 = i9 + i10;
        if (!z || (iE = this.f1624r.e() - i11) <= 0) {
            return i10;
        }
        this.f1624r.k(iE);
        return iE + i10;
    }

    public final int M0(int i9, y0 y0Var, e1 e1Var, boolean z) {
        int iF;
        int iF2 = i9 - this.f1624r.f();
        if (iF2 <= 0) {
            return 0;
        }
        int i10 = -V0(iF2, y0Var, e1Var);
        int i11 = i9 + i10;
        if (!z || (iF = i11 - this.f1624r.f()) <= 0) {
            return i10;
        }
        this.f1624r.k(-iF);
        return i10 - iF;
    }

    public final View N0() {
        return u(this.f1627u ? 0 : v() - 1);
    }

    @Override // androidx.recyclerview.widget.r0
    public final void O(RecyclerView recyclerView) {
    }

    public final View O0() {
        return u(this.f1627u ? v() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.r0
    public View P(View view, int i9, y0 y0Var, e1 e1Var) {
        int iC0;
        View viewI0;
        U0();
        if (v() == 0 || (iC0 = C0(i9)) == Integer.MIN_VALUE) {
            return null;
        }
        D0();
        Y0(iC0, (int) (this.f1624r.g() * 0.33333334f), false, e1Var);
        y yVar = this.f1623q;
        yVar.f1954g = Integer.MIN_VALUE;
        yVar.f1948a = false;
        E0(y0Var, yVar, e1Var, true);
        if (iC0 == -1) {
            viewI0 = this.f1627u ? I0(v() - 1, -1) : I0(0, v());
        } else {
            viewI0 = this.f1627u ? I0(0, v()) : I0(v() - 1, -1);
        }
        View viewO0 = iC0 == -1 ? O0() : N0();
        if (!viewO0.hasFocusable()) {
            return viewI0;
        }
        if (viewI0 == null) {
            return null;
        }
        return viewO0;
    }

    public final boolean P0() {
        return A() == 1;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void Q(AccessibilityEvent accessibilityEvent) {
        super.Q(accessibilityEvent);
        if (v() > 0) {
            View viewJ0 = J0(0, v(), false);
            accessibilityEvent.setFromIndex(viewJ0 == null ? -1 : r0.F(viewJ0));
            accessibilityEvent.setToIndex(H0());
        }
    }

    public void Q0(y0 y0Var, e1 e1Var, y yVar, x xVar) {
        int iC;
        int i9;
        int i10;
        int iL;
        View viewB = yVar.b(y0Var);
        if (viewB == null) {
            xVar.f1943b = true;
            return;
        }
        s0 s0Var = (s0) viewB.getLayoutParams();
        if (yVar.f1958k == null) {
            if (this.f1627u == (yVar.f1953f == -1)) {
                b(viewB, -1, false);
            } else {
                b(viewB, 0, false);
            }
        } else {
            if (this.f1627u == (yVar.f1953f == -1)) {
                b(viewB, -1, true);
            } else {
                b(viewB, 0, true);
            }
        }
        s0 s0Var2 = (s0) viewB.getLayoutParams();
        Rect rectK = this.f1886b.K(viewB);
        int i11 = rectK.left + rectK.right;
        int i12 = rectK.top + rectK.bottom;
        int iW = r0.w(d(), this.f1898n, this.f1896l, D() + C() + ((ViewGroup.MarginLayoutParams) s0Var2).leftMargin + ((ViewGroup.MarginLayoutParams) s0Var2).rightMargin + i11, ((ViewGroup.MarginLayoutParams) s0Var2).width);
        int iW2 = r0.w(e(), this.f1899o, this.f1897m, B() + E() + ((ViewGroup.MarginLayoutParams) s0Var2).topMargin + ((ViewGroup.MarginLayoutParams) s0Var2).bottomMargin + i12, ((ViewGroup.MarginLayoutParams) s0Var2).height);
        if (r0(viewB, iW, iW2, s0Var2)) {
            viewB.measure(iW, iW2);
        }
        xVar.f1942a = this.f1624r.c(viewB);
        if (this.f1622p == 1) {
            if (P0()) {
                iL = this.f1898n - D();
                iC = iL - this.f1624r.l(viewB);
            } else {
                iC = C();
                iL = this.f1624r.l(viewB) + iC;
            }
            if (yVar.f1953f == -1) {
                i9 = yVar.f1949b;
                i10 = i9 - xVar.f1942a;
            } else {
                i10 = yVar.f1949b;
                i9 = xVar.f1942a + i10;
            }
        } else {
            int iE = E();
            int iL2 = this.f1624r.l(viewB) + iE;
            int i13 = yVar.f1953f;
            int i14 = yVar.f1949b;
            if (i13 == -1) {
                int i15 = i14 - xVar.f1942a;
                iL = i14;
                i9 = iL2;
                iC = i15;
                i10 = iE;
            } else {
                int i16 = xVar.f1942a + i14;
                iC = i14;
                i9 = iL2;
                i10 = iE;
                iL = i16;
            }
        }
        r0.L(viewB, iC, i10, iL, i9);
        if (s0Var.f1905a.isRemoved() || s0Var.f1905a.isUpdated()) {
            xVar.f1944c = true;
        }
        xVar.f1945d = viewB.hasFocusable();
    }

    public void R0(y0 y0Var, e1 e1Var, w wVar, int i9) {
    }

    public final void S0(y0 y0Var, y yVar) {
        int i9;
        if (!yVar.f1948a || yVar.f1959l) {
            return;
        }
        int i10 = yVar.f1954g;
        int i11 = yVar.f1956i;
        if (yVar.f1953f != -1) {
            if (i10 < 0) {
                return;
            }
            int i12 = i10 - i11;
            int iV = v();
            if (!this.f1627u) {
                for (int i13 = 0; i13 < iV; i13++) {
                    View viewU = u(i13);
                    if (this.f1624r.b(viewU) > i12 || this.f1624r.i(viewU) > i12) {
                        T0(y0Var, 0, i13);
                        return;
                    }
                }
                return;
            }
            int i14 = iV - 1;
            for (int i15 = i14; i15 >= 0; i15--) {
                View viewU2 = u(i15);
                if (this.f1624r.b(viewU2) > i12 || this.f1624r.i(viewU2) > i12) {
                    T0(y0Var, i14, i15);
                    return;
                }
            }
            return;
        }
        int iV2 = v();
        if (i10 < 0) {
            return;
        }
        b0 b0Var = this.f1624r;
        int i16 = b0Var.f1702d;
        r0 r0Var = b0Var.f1707a;
        switch (i16) {
            case 0:
                i9 = r0Var.f1898n;
                break;
            default:
                i9 = r0Var.f1899o;
                break;
        }
        int i17 = (i9 - i10) + i11;
        if (this.f1627u) {
            for (int i18 = 0; i18 < iV2; i18++) {
                View viewU3 = u(i18);
                if (this.f1624r.d(viewU3) < i17 || this.f1624r.j(viewU3) < i17) {
                    T0(y0Var, 0, i18);
                    return;
                }
            }
            return;
        }
        int i19 = iV2 - 1;
        for (int i20 = i19; i20 >= 0; i20--) {
            View viewU4 = u(i20);
            if (this.f1624r.d(viewU4) < i17 || this.f1624r.j(viewU4) < i17) {
                T0(y0Var, i19, i20);
                return;
            }
        }
    }

    public final void T0(y0 y0Var, int i9, int i10) {
        if (i9 == i10) {
            return;
        }
        if (i10 <= i9) {
            while (i9 > i10) {
                View viewU = u(i9);
                g0(i9);
                y0Var.f(viewU);
                i9--;
            }
            return;
        }
        for (int i11 = i10 - 1; i11 >= i9; i11--) {
            View viewU2 = u(i11);
            g0(i11);
            y0Var.f(viewU2);
        }
    }

    public final void U0() {
        this.f1627u = (this.f1622p == 1 || !P0()) ? this.f1626t : !this.f1626t;
    }

    public final int V0(int i9, y0 y0Var, e1 e1Var) {
        if (v() == 0 || i9 == 0) {
            return 0;
        }
        D0();
        this.f1623q.f1948a = true;
        int i10 = i9 > 0 ? 1 : -1;
        int iAbs = Math.abs(i9);
        Y0(i10, iAbs, true, e1Var);
        y yVar = this.f1623q;
        int iE0 = E0(y0Var, yVar, e1Var, false) + yVar.f1954g;
        if (iE0 < 0) {
            return 0;
        }
        if (iAbs > iE0) {
            i9 = i10 * iE0;
        }
        this.f1624r.k(-i9);
        this.f1623q.f1957j = i9;
        return i9;
    }

    public final void W0(int i9) {
        if (i9 != 0 && i9 != 1) {
            throw new IllegalArgumentException(a2.a.k("invalid orientation:", i9));
        }
        c(null);
        if (i9 != this.f1622p || this.f1624r == null) {
            b0 b0VarA = c0.a(this, i9);
            this.f1624r = b0VarA;
            this.A.f1933a = b0VarA;
            this.f1622p = i9;
            i0();
        }
    }

    public void X0(boolean z) {
        c(null);
        if (this.f1628v == z) {
            return;
        }
        this.f1628v = z;
        i0();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0193  */
    /* JADX WARN: Code duplicated, block: B:110:0x01be  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:122:0x0212  */
    /* JADX WARN: Code duplicated, block: B:124:0x0227  */
    /* JADX WARN: Code duplicated, block: B:126:0x0232  */
    /* JADX WARN: Code duplicated, block: B:134:0x0258  */
    /* JADX WARN: Code duplicated, block: B:135:0x025f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0268  */
    /* JADX WARN: Code duplicated, block: B:139:0x026f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0275  */
    /* JADX WARN: Code duplicated, block: B:184:0x0322  */
    /* JADX WARN: Code duplicated, block: B:94:0x017c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0180  */
    @Override // androidx.recyclerview.widget.r0
    public void Y(y0 y0Var, e1 e1Var) {
        View focusedChild;
        int iB;
        RecyclerView recyclerView;
        View focusedChild2;
        View viewK0;
        int iF;
        s0 s0Var;
        int i9;
        int iF2;
        int i10;
        int iE;
        int i11;
        int i12;
        int iD;
        int i13;
        boolean z;
        int i14;
        int i15;
        List list;
        int i16;
        int i17;
        int iL0;
        int i18;
        int i19;
        View viewQ;
        int iD2;
        int iE2;
        int i20;
        int i21 = -1;
        if (!(this.z == null && this.f1630x == -1) && e1Var.b() == 0) {
            d0(y0Var);
            return;
        }
        z zVar = this.z;
        if (zVar != null && (i20 = zVar.f1968s) >= 0) {
            this.f1630x = i20;
        }
        D0();
        this.f1623q.f1948a = false;
        U0();
        RecyclerView recyclerView2 = this.f1886b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || this.f1885a.j(focusedChild)) {
            focusedChild = null;
        }
        w wVar = this.A;
        if (!wVar.f1937e || this.f1630x != -1 || this.z != null) {
            wVar.d();
            wVar.f1936d = this.f1627u ^ this.f1628v;
            if (e1Var.f1735g || (i9 = this.f1630x) == -1) {
                if (v() != 0) {
                    recyclerView = this.f1886b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || this.f1885a.j(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        s0Var = (s0) focusedChild2.getLayoutParams();
                        if (s0Var.f1905a.isRemoved() && s0Var.f1905a.getLayoutPosition() >= 0 && s0Var.f1905a.getLayoutPosition() < e1Var.b()) {
                            wVar.c(focusedChild2, r0.F(focusedChild2));
                        } else if (this.f1625s == this.f1628v) {
                            if (wVar.f1936d) {
                                if (this.f1627u) {
                                    viewK0 = K0(y0Var, e1Var, 0, v(), e1Var.b());
                                } else {
                                    viewK0 = K0(y0Var, e1Var, v() - 1, -1, e1Var.b());
                                }
                            } else if (this.f1627u) {
                                viewK0 = K0(y0Var, e1Var, v() - 1, -1, e1Var.b());
                            } else {
                                viewK0 = K0(y0Var, e1Var, 0, v(), e1Var.b());
                            }
                            if (viewK0 != null) {
                                wVar.b(viewK0, r0.F(viewK0));
                                if (!e1Var.f1735g && w0() && (this.f1624r.d(viewK0) >= this.f1624r.e() || this.f1624r.b(viewK0) < this.f1624r.f())) {
                                    if (wVar.f1936d) {
                                        iF = this.f1624r.e();
                                    } else {
                                        iF = this.f1624r.f();
                                    }
                                    wVar.f1935c = iF;
                                }
                            } else {
                                wVar.a();
                                if (this.f1628v) {
                                    iB = e1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                wVar.f1934b = iB;
                            }
                        } else {
                            wVar.a();
                            if (this.f1628v) {
                                iB = e1Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            wVar.f1934b = iB;
                        }
                    } else if (this.f1625s == this.f1628v) {
                        if (wVar.f1936d) {
                            if (this.f1627u) {
                                viewK0 = K0(y0Var, e1Var, 0, v(), e1Var.b());
                            } else {
                                viewK0 = K0(y0Var, e1Var, v() - 1, -1, e1Var.b());
                            }
                        } else if (this.f1627u) {
                            viewK0 = K0(y0Var, e1Var, v() - 1, -1, e1Var.b());
                        } else {
                            viewK0 = K0(y0Var, e1Var, 0, v(), e1Var.b());
                        }
                        if (viewK0 != null) {
                            wVar.b(viewK0, r0.F(viewK0));
                            if (!e1Var.f1735g) {
                                if (wVar.f1936d) {
                                    iF = this.f1624r.e();
                                } else {
                                    iF = this.f1624r.f();
                                }
                                wVar.f1935c = iF;
                            }
                        } else {
                            wVar.a();
                            if (this.f1628v) {
                                iB = e1Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            wVar.f1934b = iB;
                        }
                    } else {
                        wVar.a();
                        if (this.f1628v) {
                            iB = e1Var.b() - 1;
                        } else {
                            iB = 0;
                        }
                        wVar.f1934b = iB;
                    }
                } else {
                    wVar.a();
                    if (this.f1628v) {
                        iB = e1Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    wVar.f1934b = iB;
                }
            } else if (i9 < 0 || i9 >= e1Var.b()) {
                this.f1630x = -1;
                this.f1631y = Integer.MIN_VALUE;
                if (v() != 0) {
                    recyclerView = this.f1886b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        s0Var = (s0) focusedChild2.getLayoutParams();
                        if (s0Var.f1905a.isRemoved()) {
                            if (this.f1625s == this.f1628v) {
                                if (wVar.f1936d) {
                                    if (this.f1627u) {
                                        viewK0 = K0(y0Var, e1Var, 0, v(), e1Var.b());
                                    } else {
                                        viewK0 = K0(y0Var, e1Var, v() - 1, -1, e1Var.b());
                                    }
                                } else if (this.f1627u) {
                                    viewK0 = K0(y0Var, e1Var, v() - 1, -1, e1Var.b());
                                } else {
                                    viewK0 = K0(y0Var, e1Var, 0, v(), e1Var.b());
                                }
                                if (viewK0 != null) {
                                    wVar.b(viewK0, r0.F(viewK0));
                                    if (!e1Var.f1735g) {
                                        if (wVar.f1936d) {
                                            iF = this.f1624r.e();
                                        } else {
                                            iF = this.f1624r.f();
                                        }
                                        wVar.f1935c = iF;
                                    }
                                } else {
                                    wVar.a();
                                    if (this.f1628v) {
                                        iB = e1Var.b() - 1;
                                    } else {
                                        iB = 0;
                                    }
                                    wVar.f1934b = iB;
                                }
                            } else {
                                wVar.a();
                                if (this.f1628v) {
                                    iB = e1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                wVar.f1934b = iB;
                            }
                        } else if (this.f1625s == this.f1628v) {
                            if (wVar.f1936d) {
                                if (this.f1627u) {
                                    viewK0 = K0(y0Var, e1Var, 0, v(), e1Var.b());
                                } else {
                                    viewK0 = K0(y0Var, e1Var, v() - 1, -1, e1Var.b());
                                }
                            } else if (this.f1627u) {
                                viewK0 = K0(y0Var, e1Var, v() - 1, -1, e1Var.b());
                            } else {
                                viewK0 = K0(y0Var, e1Var, 0, v(), e1Var.b());
                            }
                            if (viewK0 != null) {
                                wVar.b(viewK0, r0.F(viewK0));
                                if (!e1Var.f1735g) {
                                    if (wVar.f1936d) {
                                        iF = this.f1624r.e();
                                    } else {
                                        iF = this.f1624r.f();
                                    }
                                    wVar.f1935c = iF;
                                }
                            } else {
                                wVar.a();
                                if (this.f1628v) {
                                    iB = e1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                wVar.f1934b = iB;
                            }
                        } else {
                            wVar.a();
                            if (this.f1628v) {
                                iB = e1Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            wVar.f1934b = iB;
                        }
                    } else if (this.f1625s == this.f1628v) {
                        if (wVar.f1936d) {
                            if (this.f1627u) {
                                viewK0 = K0(y0Var, e1Var, 0, v(), e1Var.b());
                            } else {
                                viewK0 = K0(y0Var, e1Var, v() - 1, -1, e1Var.b());
                            }
                        } else if (this.f1627u) {
                            viewK0 = K0(y0Var, e1Var, v() - 1, -1, e1Var.b());
                        } else {
                            viewK0 = K0(y0Var, e1Var, 0, v(), e1Var.b());
                        }
                        if (viewK0 != null) {
                            wVar.b(viewK0, r0.F(viewK0));
                            if (!e1Var.f1735g) {
                                if (wVar.f1936d) {
                                    iF = this.f1624r.e();
                                } else {
                                    iF = this.f1624r.f();
                                }
                                wVar.f1935c = iF;
                            }
                        } else {
                            wVar.a();
                            if (this.f1628v) {
                                iB = e1Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            wVar.f1934b = iB;
                        }
                    } else {
                        wVar.a();
                        if (this.f1628v) {
                            iB = e1Var.b() - 1;
                        } else {
                            iB = 0;
                        }
                        wVar.f1934b = iB;
                    }
                } else {
                    wVar.a();
                    if (this.f1628v) {
                        iB = e1Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    wVar.f1934b = iB;
                }
            } else {
                int i22 = this.f1630x;
                wVar.f1934b = i22;
                z zVar2 = this.z;
                if (zVar2 != null && zVar2.f1968s >= 0) {
                    boolean z8 = zVar2.f1970u;
                    wVar.f1936d = z8;
                    if (z8) {
                        iE = this.f1624r.e();
                        i11 = this.z.f1969t;
                        i12 = iE - i11;
                        wVar.f1935c = i12;
                    } else {
                        iF2 = this.f1624r.f();
                        i10 = this.z.f1969t;
                        i12 = iF2 + i10;
                        wVar.f1935c = i12;
                    }
                } else if (this.f1631y == Integer.MIN_VALUE) {
                    View viewQ2 = q(i22);
                    if (viewQ2 != null) {
                        if (this.f1624r.c(viewQ2) <= this.f1624r.g()) {
                            if (this.f1624r.d(viewQ2) - this.f1624r.f() < 0) {
                                wVar.f1935c = this.f1624r.f();
                                wVar.f1936d = false;
                            } else if (this.f1624r.e() - this.f1624r.b(viewQ2) < 0) {
                                wVar.f1935c = this.f1624r.e();
                                wVar.f1936d = true;
                            } else {
                                wVar.f1935c = wVar.f1936d ? this.f1624r.h() + this.f1624r.b(viewQ2) : this.f1624r.d(viewQ2);
                            }
                        }
                    } else if (v() > 0) {
                        wVar.f1936d = (this.f1630x < r0.F(u(0))) == this.f1627u;
                    }
                    wVar.a();
                } else {
                    boolean z9 = this.f1627u;
                    wVar.f1936d = z9;
                    if (z9) {
                        iE = this.f1624r.e();
                        i11 = this.f1631y;
                        i12 = iE - i11;
                        wVar.f1935c = i12;
                    } else {
                        iF2 = this.f1624r.f();
                        i10 = this.f1631y;
                        i12 = iF2 + i10;
                        wVar.f1935c = i12;
                    }
                }
            }
            wVar.f1937e = true;
        } else if (focusedChild != null && (this.f1624r.d(focusedChild) >= this.f1624r.e() || this.f1624r.b(focusedChild) <= this.f1624r.f())) {
            wVar.c(focusedChild, r0.F(focusedChild));
        }
        y yVar = this.f1623q;
        yVar.f1953f = yVar.f1957j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        x0(e1Var, iArr);
        int iF3 = this.f1624r.f() + Math.max(0, iArr[0]);
        int iMax = Math.max(0, iArr[1]);
        b0 b0Var = this.f1624r;
        int i23 = b0Var.f1702d;
        r0 r0Var = b0Var.f1707a;
        switch (i23) {
            case 0:
                iD = r0Var.D();
                break;
            default:
                iD = r0Var.B();
                break;
        }
        int i24 = iD + iMax;
        if (e1Var.f1735g && (i19 = this.f1630x) != -1 && this.f1631y != Integer.MIN_VALUE && (viewQ = q(i19)) != null) {
            if (this.f1627u) {
                iE2 = this.f1624r.e() - this.f1624r.b(viewQ);
                iD2 = this.f1631y;
            } else {
                iD2 = this.f1624r.d(viewQ) - this.f1624r.f();
                iE2 = this.f1631y;
            }
            int i25 = iE2 - iD2;
            if (i25 > 0) {
                iF3 += i25;
            } else {
                i24 -= i25;
            }
        }
        if (!wVar.f1936d ? !this.f1627u : this.f1627u) {
            i21 = 1;
        }
        R0(y0Var, e1Var, wVar, i21);
        p(y0Var);
        y yVar2 = this.f1623q;
        b0 b0Var2 = this.f1624r;
        int i26 = b0Var2.f1702d;
        r0 r0Var2 = b0Var2.f1707a;
        switch (i26) {
            case 0:
                i13 = r0Var2.f1896l;
                break;
            default:
                i13 = r0Var2.f1897m;
                break;
        }
        if (i13 == 0) {
            switch (i26) {
                case 0:
                    i18 = r0Var2.f1898n;
                    break;
                default:
                    i18 = r0Var2.f1899o;
                    break;
            }
            if (i18 == 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        yVar2.f1959l = z;
        yVar2.getClass();
        this.f1623q.f1956i = 0;
        if (wVar.f1936d) {
            a1(wVar.f1934b, wVar.f1935c);
            y yVar3 = this.f1623q;
            yVar3.f1955h = iF3;
            E0(y0Var, yVar3, e1Var, false);
            y yVar4 = this.f1623q;
            i15 = yVar4.f1949b;
            int i27 = yVar4.f1951d;
            int i28 = yVar4.f1950c;
            if (i28 > 0) {
                i24 += i28;
            }
            Z0(wVar.f1934b, wVar.f1935c);
            y yVar5 = this.f1623q;
            yVar5.f1955h = i24;
            yVar5.f1951d += yVar5.f1952e;
            E0(y0Var, yVar5, e1Var, false);
            y yVar6 = this.f1623q;
            i14 = yVar6.f1949b;
            int i29 = yVar6.f1950c;
            if (i29 > 0) {
                a1(i27, i15);
                y yVar7 = this.f1623q;
                yVar7.f1955h = i29;
                E0(y0Var, yVar7, e1Var, false);
                i15 = this.f1623q.f1949b;
            }
        } else {
            Z0(wVar.f1934b, wVar.f1935c);
            y yVar8 = this.f1623q;
            yVar8.f1955h = i24;
            E0(y0Var, yVar8, e1Var, false);
            y yVar9 = this.f1623q;
            i14 = yVar9.f1949b;
            int i30 = yVar9.f1951d;
            int i31 = yVar9.f1950c;
            if (i31 > 0) {
                iF3 += i31;
            }
            a1(wVar.f1934b, wVar.f1935c);
            y yVar10 = this.f1623q;
            yVar10.f1955h = iF3;
            yVar10.f1951d += yVar10.f1952e;
            E0(y0Var, yVar10, e1Var, false);
            y yVar11 = this.f1623q;
            i15 = yVar11.f1949b;
            int i32 = yVar11.f1950c;
            if (i32 > 0) {
                Z0(i30, i14);
                y yVar12 = this.f1623q;
                yVar12.f1955h = i32;
                E0(y0Var, yVar12, e1Var, false);
                i14 = this.f1623q.f1949b;
            }
        }
        if (v() > 0) {
            if (this.f1627u ^ this.f1628v) {
                int iL1 = L0(i14, y0Var, e1Var, true);
                i16 = i15 + iL1;
                i17 = i14 + iL1;
                iL0 = M0(i16, y0Var, e1Var, false);
            } else {
                int iM0 = M0(i15, y0Var, e1Var, true);
                i16 = i15 + iM0;
                i17 = i14 + iM0;
                iL0 = L0(i17, y0Var, e1Var, false);
            }
            i15 = i16 + iL0;
            i14 = i17 + iL0;
        }
        if (e1Var.f1739k && v() != 0 && !e1Var.f1735g && w0()) {
            List list2 = y0Var.f1963d;
            int size = list2.size();
            int iF4 = r0.F(u(0));
            int iC = 0;
            int iC2 = 0;
            for (int i33 = 0; i33 < size; i33++) {
                h1 h1Var = (h1) list2.get(i33);
                if (!h1Var.isRemoved()) {
                    if ((h1Var.getLayoutPosition() < iF4) != this.f1627u) {
                        iC += this.f1624r.c(h1Var.itemView);
                    } else {
                        iC2 += this.f1624r.c(h1Var.itemView);
                    }
                }
            }
            this.f1623q.f1958k = list2;
            if (iC > 0) {
                a1(r0.F(O0()), i15);
                y yVar13 = this.f1623q;
                yVar13.f1955h = iC;
                yVar13.f1950c = 0;
                yVar13.a(null);
                E0(y0Var, this.f1623q, e1Var, false);
            }
            if (iC2 > 0) {
                Z0(r0.F(N0()), i14);
                y yVar14 = this.f1623q;
                yVar14.f1955h = iC2;
                yVar14.f1950c = 0;
                list = null;
                yVar14.a(null);
                E0(y0Var, this.f1623q, e1Var, false);
            } else {
                list = null;
            }
            this.f1623q.f1958k = list;
        }
        if (e1Var.f1735g) {
            wVar.d();
        } else {
            b0 b0Var3 = this.f1624r;
            b0Var3.f1708b = b0Var3.g();
        }
        this.f1625s = this.f1628v;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    public final void Y0(int i9, int i10, boolean z, e1 e1Var) {
        int i11;
        boolean z8;
        int iF;
        int iD;
        int i12;
        y yVar = this.f1623q;
        b0 b0Var = this.f1624r;
        int i13 = b0Var.f1702d;
        r0 r0Var = b0Var.f1707a;
        switch (i13) {
            case 0:
                i11 = r0Var.f1896l;
                break;
            default:
                i11 = r0Var.f1897m;
                break;
        }
        if (i11 == 0) {
            switch (i13) {
                case 0:
                    i12 = r0Var.f1898n;
                    break;
                default:
                    i12 = r0Var.f1899o;
                    break;
            }
            if (i12 == 0) {
                z8 = true;
            } else {
                z8 = false;
            }
        } else {
            z8 = false;
        }
        yVar.f1959l = z8;
        yVar.f1953f = i9;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        x0(e1Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z9 = i9 == 1;
        y yVar2 = this.f1623q;
        int i14 = z9 ? iMax2 : iMax;
        yVar2.f1955h = i14;
        if (!z9) {
            iMax = iMax2;
        }
        yVar2.f1956i = iMax;
        if (z9) {
            b0 b0Var2 = this.f1624r;
            int i15 = b0Var2.f1702d;
            r0 r0Var2 = b0Var2.f1707a;
            switch (i15) {
                case 0:
                    iD = r0Var2.D();
                    break;
                default:
                    iD = r0Var2.B();
                    break;
            }
            yVar2.f1955h = iD + i14;
            View viewN0 = N0();
            y yVar3 = this.f1623q;
            yVar3.f1952e = this.f1627u ? -1 : 1;
            int iF2 = r0.F(viewN0);
            y yVar4 = this.f1623q;
            yVar3.f1951d = iF2 + yVar4.f1952e;
            yVar4.f1949b = this.f1624r.b(viewN0);
            iF = this.f1624r.b(viewN0) - this.f1624r.e();
        } else {
            View viewO0 = O0();
            y yVar5 = this.f1623q;
            yVar5.f1955h = this.f1624r.f() + yVar5.f1955h;
            y yVar6 = this.f1623q;
            yVar6.f1952e = this.f1627u ? 1 : -1;
            int iF3 = r0.F(viewO0);
            y yVar7 = this.f1623q;
            yVar6.f1951d = iF3 + yVar7.f1952e;
            yVar7.f1949b = this.f1624r.d(viewO0);
            iF = (-this.f1624r.d(viewO0)) + this.f1624r.f();
        }
        y yVar8 = this.f1623q;
        yVar8.f1950c = i10;
        if (z) {
            yVar8.f1950c = i10 - iF;
        }
        yVar8.f1954g = iF;
    }

    @Override // androidx.recyclerview.widget.r0
    public void Z(e1 e1Var) {
        this.z = null;
        this.f1630x = -1;
        this.f1631y = Integer.MIN_VALUE;
        this.A.d();
    }

    public final void Z0(int i9, int i10) {
        this.f1623q.f1950c = this.f1624r.e() - i10;
        y yVar = this.f1623q;
        yVar.f1952e = this.f1627u ? -1 : 1;
        yVar.f1951d = i9;
        yVar.f1953f = 1;
        yVar.f1949b = i10;
        yVar.f1954g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.d1
    public final PointF a(int i9) {
        if (v() == 0) {
            return null;
        }
        int i10 = (i9 < r0.F(u(0))) != this.f1627u ? -1 : 1;
        return this.f1622p == 0 ? new PointF(i10, 0.0f) : new PointF(0.0f, i10);
    }

    @Override // androidx.recyclerview.widget.r0
    public final void a0(Parcelable parcelable) {
        if (parcelable instanceof z) {
            this.z = (z) parcelable;
            i0();
        }
    }

    public final void a1(int i9, int i10) {
        this.f1623q.f1950c = i10 - this.f1624r.f();
        y yVar = this.f1623q;
        yVar.f1951d = i9;
        yVar.f1952e = this.f1627u ? 1 : -1;
        yVar.f1953f = -1;
        yVar.f1949b = i10;
        yVar.f1954g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.r0
    public final Parcelable b0() {
        z zVar = this.z;
        if (zVar != null) {
            z zVar2 = new z();
            zVar2.f1968s = zVar.f1968s;
            zVar2.f1969t = zVar.f1969t;
            zVar2.f1970u = zVar.f1970u;
            return zVar2;
        }
        z zVar3 = new z();
        if (v() > 0) {
            D0();
            boolean z = this.f1625s ^ this.f1627u;
            zVar3.f1970u = z;
            if (z) {
                View viewN0 = N0();
                zVar3.f1969t = this.f1624r.e() - this.f1624r.b(viewN0);
                zVar3.f1968s = r0.F(viewN0);
            } else {
                View viewO0 = O0();
                zVar3.f1968s = r0.F(viewO0);
                zVar3.f1969t = this.f1624r.d(viewO0) - this.f1624r.f();
            }
        } else {
            zVar3.f1968s = -1;
        }
        return zVar3;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void c(String str) {
        if (this.z == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean d() {
        return this.f1622p == 0;
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean e() {
        return this.f1622p == 1;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void h(int i9, int i10, e1 e1Var, r rVar) {
        if (this.f1622p != 0) {
            i9 = i10;
        }
        if (v() == 0 || i9 == 0) {
            return;
        }
        D0();
        Y0(i9 > 0 ? 1 : -1, Math.abs(i9), true, e1Var);
        y0(e1Var, this.f1623q, rVar);
    }

    @Override // androidx.recyclerview.widget.r0
    public final void i(int i9, r rVar) {
        boolean z;
        int i10;
        z zVar = this.z;
        if (zVar == null || (i10 = zVar.f1968s) < 0) {
            U0();
            z = this.f1627u;
            i10 = this.f1630x;
            if (i10 == -1) {
                i10 = z ? i9 - 1 : 0;
            }
        } else {
            z = zVar.f1970u;
        }
        int i11 = z ? -1 : 1;
        for (int i12 = 0; i12 < this.C && i10 >= 0 && i10 < i9; i12++) {
            rVar.a(i10, 0);
            i10 += i11;
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final int j(e1 e1Var) {
        return z0(e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public int j0(int i9, y0 y0Var, e1 e1Var) {
        if (this.f1622p == 1) {
            return 0;
        }
        return V0(i9, y0Var, e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public int k(e1 e1Var) {
        return A0(e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final void k0(int i9) {
        this.f1630x = i9;
        this.f1631y = Integer.MIN_VALUE;
        z zVar = this.z;
        if (zVar != null) {
            zVar.f1968s = -1;
        }
        i0();
    }

    @Override // androidx.recyclerview.widget.r0
    public int l(e1 e1Var) {
        return B0(e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public int l0(int i9, y0 y0Var, e1 e1Var) {
        if (this.f1622p == 0) {
            return 0;
        }
        return V0(i9, y0Var, e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final int m(e1 e1Var) {
        return z0(e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public int n(e1 e1Var) {
        return A0(e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public int o(e1 e1Var) {
        return B0(e1Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final View q(int i9) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iF = i9 - r0.F(u(0));
        if (iF >= 0 && iF < iV) {
            View viewU = u(iF);
            if (r0.F(viewU) == i9) {
                return viewU;
            }
        }
        return super.q(i9);
    }

    @Override // androidx.recyclerview.widget.r0
    public s0 r() {
        return new s0(-2, -2);
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean s0() {
        if (this.f1897m == 1073741824 || this.f1896l == 1073741824) {
            return false;
        }
        int iV = v();
        for (int i9 = 0; i9 < iV; i9++) {
            ViewGroup.LayoutParams layoutParams = u(i9).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.r0
    public void u0(RecyclerView recyclerView, int i9) {
        a0 a0Var = new a0(recyclerView.getContext());
        a0Var.f1679a = i9;
        v0(a0Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public boolean w0() {
        return this.z == null && this.f1625s == this.f1628v;
    }

    public void x0(e1 e1Var, int[] iArr) {
        int i9;
        int iG = e1Var.f1729a != -1 ? this.f1624r.g() : 0;
        if (this.f1623q.f1953f == -1) {
            i9 = 0;
        } else {
            i9 = iG;
            iG = 0;
        }
        iArr[0] = iG;
        iArr[1] = i9;
    }

    public void y0(e1 e1Var, y yVar, r rVar) {
        int i9 = yVar.f1951d;
        if (i9 < 0 || i9 >= e1Var.b()) {
            return;
        }
        rVar.a(i9, Math.max(0, yVar.f1954g));
    }

    public final int z0(e1 e1Var) {
        if (v() == 0) {
            return 0;
        }
        D0();
        b0 b0Var = this.f1624r;
        boolean z = !this.f1629w;
        return q4.a.E(e1Var, b0Var, G0(z), F0(z), this, this.f1629w);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i9, int i10) {
        this.f1622p = 1;
        this.f1626t = false;
        this.f1627u = false;
        this.f1628v = false;
        this.f1629w = true;
        this.f1630x = -1;
        this.f1631y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new w();
        this.B = new x();
        this.C = 2;
        this.D = new int[2];
        q0 q0VarG = r0.G(context, attributeSet, i9, i10);
        W0(q0VarG.f1872a);
        boolean z = q0VarG.f1874c;
        c(null);
        if (z != this.f1626t) {
            this.f1626t = z;
            i0();
        }
        X0(q0VarG.f1875d);
    }
}
