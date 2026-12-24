/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a2.a
 *  android.content.Context
 *  android.graphics.Rect
 *  android.util.AttributeSet
 *  android.util.Log
 *  android.util.SparseIntArray
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewGroup$MarginLayoutParams
 *  androidx.recyclerview.widget.LinearLayoutManager
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.b0
 *  androidx.recyclerview.widget.e1
 *  androidx.recyclerview.widget.r
 *  androidx.recyclerview.widget.r0
 *  androidx.recyclerview.widget.s0
 *  androidx.recyclerview.widget.u
 *  androidx.recyclerview.widget.w
 *  androidx.recyclerview.widget.x
 *  androidx.recyclerview.widget.y
 *  androidx.recyclerview.widget.y0
 *  j.t3
 *  r2.h0
 *  r2.y0
 *  s2.j
 *  s2.k
 */
package androidx.recyclerview.widget;

import a2.a;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b0;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.r0;
import androidx.recyclerview.widget.s0;
import androidx.recyclerview.widget.u;
import androidx.recyclerview.widget.w;
import androidx.recyclerview.widget.x;
import androidx.recyclerview.widget.y;
import androidx.recyclerview.widget.y0;
import j.t3;
import java.util.Arrays;
import java.util.WeakHashMap;
import r2.h0;
import s2.j;
import s2.k;

public class GridLayoutManager
extends LinearLayoutManager {
    public boolean E = false;
    public int F = -1;
    public int[] G;
    public View[] H;
    public final SparseIntArray I = new SparseIntArray();
    public final SparseIntArray J = new SparseIntArray();
    public final t3 K = new t3();
    public final Rect L = new Rect();

    public GridLayoutManager(int n) {
        super(1);
        this.i1(n);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int n, int n2) {
        super(context, attributeSet, n, n2);
        this.i1(r0.G((Context)context, (AttributeSet)attributeSet, (int)n, (int)n2).b);
    }

    public final int H(y0 y02, e1 e12) {
        if (this.p == 0) {
            return this.F;
        }
        if (e12.b() < 1) {
            return 0;
        }
        return this.e1(e12.b() - 1, y02, e12) + 1;
    }

    public final View K0(y0 y02, e1 e12, int n, int n2, int n3) {
        this.D0();
        int n4 = this.r.f();
        int n5 = this.r.e();
        int n6 = n2 > n ? 1 : -1;
        View view = null;
        View view2 = null;
        while (n != n2) {
            View view3 = this.u(n);
            int n7 = r0.F((View)view3);
            View view4 = view;
            View view5 = view2;
            if (n7 >= 0) {
                view4 = view;
                view5 = view2;
                if (n7 < n3) {
                    if (this.f1(n7, y02, e12) != 0) {
                        view4 = view;
                        view5 = view2;
                    } else if (((s0)view3.getLayoutParams()).a.isRemoved()) {
                        view4 = view;
                        view5 = view2;
                        if (view2 == null) {
                            view5 = view3;
                            view4 = view;
                        }
                    } else {
                        if (this.r.d(view3) < n5 && this.r.b(view3) >= n4) {
                            return view3;
                        }
                        view4 = view;
                        view5 = view2;
                        if (view == null) {
                            view4 = view3;
                            view5 = view2;
                        }
                    }
                }
            }
            n += n6;
            view = view4;
            view2 = view5;
        }
        if (view == null) {
            view = view2;
        }
        return view;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final View P(View view, int n, y0 y02, e1 e12) {
        int n2;
        int n3;
        View view2;
        View view3;
        RecyclerView recyclerView;
        block18: {
            block17: {
                recyclerView = ((r0)this).b;
                view3 = null;
                if (recyclerView == null) return null;
                view2 = recyclerView.A(view);
                if (view2 == null) break block17;
                recyclerView = view2;
                if (!((r0)this).a.j(view2)) break block18;
            }
            return null;
        }
        if (recyclerView == null) {
            return null;
        }
        view2 = (u)recyclerView.getLayoutParams();
        int n4 = view2.e;
        int n5 = view2.f + n4;
        if (super.P(view, n, y02, e12) == null) {
            return null;
        }
        boolean bl = this.C0(n) == 1;
        if (bl != this.u) {
            n3 = this.v() - 1;
            n = -1;
            n2 = -1;
        } else {
            n = this.v();
            n3 = 0;
            n2 = 1;
        }
        int n6 = this.p == 1 && this.P0() ? 1 : 0;
        int n7 = this.e1(n3, y02, e12);
        int n8 = -1;
        int n9 = 0;
        int n10 = 0;
        int n11 = -1;
        view = null;
        int n12 = n;
        n = n9;
        while (n3 != n12) {
            block20: {
                int n13;
                int n14;
                u u2;
                block21: {
                    block19: {
                        n9 = this.e1(n3, y02, e12);
                        view2 = this.u(n3);
                        if (view2 == recyclerView) break;
                        if (!view2.hasFocusable() || n9 == n7) break block19;
                        if (view3 != null) {
                            break;
                        }
                        break block20;
                    }
                    u2 = (u)view2.getLayoutParams();
                    n14 = u2.e;
                    n13 = u2.f + n14;
                    if (view2.hasFocusable() && n14 == n4 && n13 == n5) {
                        return view2;
                    }
                    if (view2.hasFocusable() && view3 == null || !view2.hasFocusable() && view == null) break block21;
                    n9 = Math.max(n14, n4);
                    int n15 = Math.min(n13, n5) - n9;
                    if (!(view2.hasFocusable() ? n15 > n || n15 == n && n6 == (n9 = n14 > n11 ? 1 : 0) : view3 == null && ((n9 = ((r0)this).c.h(view2) && ((r0)this).d.h(view2) ? 1 : 0) ^ 1) != 0 && (n15 > n10 || n15 == n10 && n6 == (n9 = n14 > n8 ? 1 : 0)))) break block20;
                }
                if (view2.hasFocusable()) {
                    n11 = u2.e;
                    n = Math.min(n13, n5) - Math.max(n14, n4);
                    view3 = view2;
                } else {
                    n8 = u2.e;
                    n10 = Math.min(n13, n5) - Math.max(n14, n4);
                    view = view2;
                }
            }
            n3 += n2;
        }
        if (view3 == null) return view;
        return view3;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void Q0(y0 object, e1 e12, y y2, x x2) {
        int n;
        int n2;
        int n3;
        int n4;
        b0 b02 = this.r;
        int n5 = b02.d;
        b02 = b02.a;
        switch (n5) {
            default: {
                n4 = b02.l;
                break;
            }
            case 0: {
                n4 = b02.m;
            }
        }
        int n6 = n4 != 0x40000000 ? 1 : 0;
        int n7 = this.v() > 0 ? this.G[this.F] : 0;
        if (n6 != 0) {
            this.j1();
        }
        int n8 = y2.e == 1 ? 1 : 0;
        n5 = this.F;
        if (n8 == 0) {
            n5 = this.f1(y2.d, (y0)object, e12) + this.g1(y2.d, (y0)object, e12);
        }
        for (n3 = 0; n3 < this.F && (n2 = y2.d) >= 0 && n2 < e12.b() && n5 > 0; ++n3) {
            n = y2.d;
            n2 = this.g1(n, (y0)object, e12);
            if (n2 > this.F) {
                object = new StringBuilder("Item at position ");
                ((StringBuilder)object).append(n);
                ((StringBuilder)object).append(" requires ");
                ((StringBuilder)object).append(n2);
                ((StringBuilder)object).append(" spans but GridLayoutManager has only ");
                ((StringBuilder)object).append(this.F);
                ((StringBuilder)object).append(" spans.");
                throw new IllegalArgumentException(((StringBuilder)object).toString());
            }
            if ((n5 -= n2) < 0 || (b02 = y2.b((y0)object)) == null) break;
            this.H[n3] = b02;
        }
        if (n3 == 0) {
            x2.b = true;
            return;
        }
        if (n8 != 0) {
            n2 = n3;
            n5 = 0;
            n = 1;
        } else {
            n5 = n3 - 1;
            n2 = -1;
            n = -1;
        }
        int n9 = 0;
        while (n5 != n2) {
            int n10;
            b02 = this.H[n5];
            u u2 = (u)b02.getLayoutParams();
            u2.f = n10 = this.g1(r0.F((View)b02), (y0)object, e12);
            u2.e = n9;
            n9 += n10;
            n5 += n;
        }
        float f = 0.0f;
        n5 = 0;
        for (n2 = 0; n2 < n3; ++n2) {
            object = this.H[n2];
            if (y2.k == null) {
                if (n8 != 0) {
                    this.b((View)object, -1, false);
                } else {
                    this.b((View)object, 0, false);
                }
            } else if (n8 != 0) {
                this.b((View)object, -1, true);
            } else {
                this.b((View)object, 0, true);
            }
            b02 = ((r0)this).b;
            e12 = this.L;
            if (b02 == null) {
                e12.set(0, 0, 0, 0);
            } else {
                e12.set(b02.K((View)object));
            }
            this.h1((View)object, n4, false);
            n9 = this.r.c((View)object);
            n = n5;
            if (n9 > n5) {
                n = n9;
            }
            e12 = (u)object.getLayoutParams();
            float f2 = (float)this.r.l((View)object) * 1.0f / (float)e12.f;
            float f3 = f;
            if (f2 > f) {
                f3 = f2;
            }
            f = f3;
            n5 = n;
        }
        n4 = n5;
        if (n6 != 0) {
            this.b1(Math.max(Math.round(f * (float)this.F), n7));
            n5 = 0;
            n6 = 0;
            while (true) {
                n4 = n5;
                if (n6 >= n3) break;
                object = this.H[n6];
                this.h1((View)object, 0x40000000, true);
                n7 = this.r.c((View)object);
                n4 = n5;
                if (n7 > n5) {
                    n4 = n7;
                }
                ++n6;
                n5 = n4;
            }
        }
        for (n5 = 0; n5 < n3; ++n5) {
            object = this.H[n5];
            if (this.r.c((View)object) == n4) continue;
            b02 = (u)object.getLayoutParams();
            e12 = b02.b;
            n7 = e12.top + e12.bottom + b02.topMargin + b02.bottomMargin;
            n6 = e12.left + e12.right + b02.leftMargin + b02.rightMargin;
            n8 = this.d1(b02.e, b02.f);
            if (this.p == 1) {
                n6 = r0.w((boolean)false, (int)n8, (int)0x40000000, (int)n6, (int)b02.width);
                n7 = View.MeasureSpec.makeMeasureSpec((int)(n4 - n7), (int)0x40000000);
            } else {
                n6 = View.MeasureSpec.makeMeasureSpec((int)(n4 - n6), (int)0x40000000);
                n7 = r0.w((boolean)false, (int)n8, (int)0x40000000, (int)n7, (int)b02.height);
            }
            if (!this.t0((View)object, n6, n7, (s0)object.getLayoutParams())) continue;
            object.measure(n6, n7);
        }
        x2.a = n4;
        if (this.p == 1) {
            n5 = y2.f;
            n7 = y2.b;
            if (n5 == -1) {
                n2 = 0;
                n6 = 0;
                n8 = n7 - n4;
                n5 = n7;
                n4 = n2;
                n7 = n8;
            } else {
                n5 = n7 + n4;
                n4 = 0;
                n6 = 0;
            }
        } else {
            n6 = y2.f;
            n5 = y2.b;
            if (n6 == -1) {
                n4 = n5 - n4;
                n6 = n5;
            } else {
                n6 = n5 + n4;
                n4 = n5;
            }
            n5 = 0;
            n7 = 0;
        }
        n2 = 0;
        n8 = n7;
        n7 = n2;
        n = n6;
        n2 = n4;
        n6 = n5;
        while (true) {
            if (n7 >= n3) {
                Arrays.fill(this.H, null);
                return;
            }
            e12 = this.H[n7];
            object = (u)e12.getLayoutParams();
            if (this.p == 1) {
                if (this.P0()) {
                    n5 = this.C() + this.G[this.F - ((u)object).e];
                    n2 = this.r.l((View)e12);
                    n4 = n5;
                    n5 -= n2;
                } else {
                    n5 = this.C() + this.G[((u)object).e];
                    n4 = this.r.l((View)e12) + n5;
                }
            } else {
                n5 = this.E() + this.G[((u)object).e];
                n4 = this.r.l((View)e12);
                n8 = n5;
                n6 = n4 + n5;
                n4 = n;
                n5 = n2;
            }
            r0.L((View)e12, (int)n5, (int)n8, (int)n4, (int)n6);
            if (((s0)object).a.isRemoved() || ((s0)object).a.isUpdated()) {
                x2.c = true;
            }
            boolean bl = x2.d;
            x2.d = e12.hasFocusable() | bl;
            ++n7;
            n2 = n5;
            n = n4;
        }
    }

    public final void R0(y0 y02, e1 e12, w w2, int n) {
        this.j1();
        if (e12.b() > 0 && !e12.g) {
            int n2 = n == 1 ? 1 : 0;
            n = this.f1(w2.b, y02, e12);
            if (n2 != 0) {
                while (n > 0 && (n = w2.b) > 0) {
                    w2.b = --n;
                    n = this.f1(n, y02, e12);
                }
            } else {
                int n3;
                int n4;
                int n5 = e12.b();
                n2 = w2.b;
                while (n2 < n5 - 1 && (n4 = this.f1(n3 = n2 + 1, y02, e12)) > n) {
                    n2 = n3;
                    n = n4;
                }
                w2.b = n2;
            }
        }
        this.c1();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void S(y0 y02, e1 e12, View view, k k2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof u)) {
            this.R(view, k2);
            return;
        }
        view = (u)layoutParams;
        int n = this.e1(view.a.getLayoutPosition(), y02, e12);
        y02 = this.p == 0 ? j.a((int)view.e, (int)view.f, (int)n, (int)1, (boolean)false) : j.a((int)n, (int)1, (int)view.e, (int)view.f, (boolean)false);
        k2.k((j)y02);
    }

    public final void T(int n, int n2) {
        t3 t32 = this.K;
        t32.d();
        ((SparseIntArray)t32.d).clear();
    }

    public final void U() {
        t3 t32 = this.K;
        t32.d();
        ((SparseIntArray)t32.d).clear();
    }

    public final void V(int n, int n2) {
        t3 t32 = this.K;
        t32.d();
        ((SparseIntArray)t32.d).clear();
    }

    public final void W(int n, int n2) {
        t3 t32 = this.K;
        t32.d();
        ((SparseIntArray)t32.d).clear();
    }

    public final void X(int n, int n2) {
        t3 t32 = this.K;
        t32.d();
        ((SparseIntArray)t32.d).clear();
    }

    public final void X0(boolean bl) {
        if (!bl) {
            super.X0(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    public final void Y(y0 y02, e1 e12) {
        boolean bl = e12.g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (bl) {
            int n = this.v();
            for (int i = 0; i < n; ++i) {
                u u2 = (u)this.u(i).getLayoutParams();
                int n2 = u2.a.getLayoutPosition();
                sparseIntArray2.put(n2, u2.f);
                sparseIntArray.put(n2, u2.e);
            }
        }
        super.Y(y02, e12);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    public final void Z(e1 e12) {
        super.Z(e12);
        this.E = false;
    }

    public final void b1(int n) {
        int[] nArray;
        int n2;
        int n3;
        block7: {
            block6: {
                int[] nArray2 = this.G;
                n3 = this.F;
                n2 = 1;
                if (nArray2 == null || nArray2.length != n3 + 1) break block6;
                nArray = nArray2;
                if (nArray2[nArray2.length - 1] == n) break block7;
            }
            nArray = new int[n3 + 1];
        }
        int n4 = 0;
        nArray[0] = 0;
        int n5 = n / n3;
        int n6 = n % n3;
        int n7 = 0;
        n = n4;
        while (n2 <= n3) {
            if ((n += n6) > 0 && n3 - n < n6) {
                n4 = n5 + 1;
                n -= n3;
            } else {
                n4 = n5;
            }
            nArray[n2] = n7 += n4;
            ++n2;
        }
        this.G = nArray;
    }

    public final void c1() {
        View[] viewArray = this.H;
        if (viewArray == null || viewArray.length != this.F) {
            this.H = new View[this.F];
        }
    }

    public final int d1(int n, int n2) {
        if (this.p == 1 && this.P0()) {
            int[] nArray = this.G;
            int n3 = this.F;
            return nArray[n3 - n] - nArray[n3 - n - n2];
        }
        int[] nArray = this.G;
        return nArray[n2 + n] - nArray[n];
    }

    public final int e1(int n, y0 object, e1 e12) {
        boolean bl = e12.g;
        e12 = this.K;
        if (!bl) {
            return e12.a(n, this.F);
        }
        int n2 = object.b(n);
        if (n2 == -1) {
            object = new StringBuilder("Cannot find span size for pre layout position. ");
            ((StringBuilder)object).append(n);
            Log.w((String)"GridLayoutManager", (String)((StringBuilder)object).toString());
            return 0;
        }
        return e12.a(n2, this.F);
    }

    public final boolean f(s0 s02) {
        return s02 instanceof u;
    }

    public final int f1(int n, y0 object, e1 e12) {
        boolean bl = e12.g;
        e12 = this.K;
        if (!bl) {
            return e12.b(n, this.F);
        }
        int n2 = this.J.get(n, -1);
        if (n2 != -1) {
            return n2;
        }
        n2 = object.b(n);
        if (n2 == -1) {
            object = new StringBuilder("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
            ((StringBuilder)object).append(n);
            Log.w((String)"GridLayoutManager", (String)((StringBuilder)object).toString());
            return 0;
        }
        return e12.b(n2, this.F);
    }

    public final int g1(int n, y0 object, e1 e12) {
        boolean bl = e12.g;
        e12 = this.K;
        if (!bl) {
            e12.getClass();
            return 1;
        }
        int n2 = this.I.get(n, -1);
        if (n2 != -1) {
            return n2;
        }
        if (object.b(n) == -1) {
            object = new StringBuilder("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
            ((StringBuilder)object).append(n);
            Log.w((String)"GridLayoutManager", (String)((StringBuilder)object).toString());
            return 1;
        }
        e12.getClass();
        return 1;
    }

    public final void h1(View view, int n, boolean bl) {
        u u2 = (u)view.getLayoutParams();
        Rect rect = u2.b;
        int n2 = rect.top + rect.bottom + u2.topMargin + u2.bottomMargin;
        int n3 = rect.left + rect.right + u2.leftMargin + u2.rightMargin;
        int n4 = this.d1(u2.e, u2.f);
        if (this.p == 1) {
            n3 = r0.w((boolean)false, (int)n4, (int)n, (int)n3, (int)u2.width);
            n = r0.w((boolean)true, (int)this.r.g(), (int)((r0)this).m, (int)n2, (int)u2.height);
        } else {
            n = r0.w((boolean)false, (int)n4, (int)n, (int)n2, (int)u2.height);
            n3 = r0.w((boolean)true, (int)this.r.g(), (int)((r0)this).l, (int)n3, (int)u2.width);
        }
        rect = (s0)view.getLayoutParams();
        bl = bl ? this.t0(view, n3, n, (s0)rect) : this.r0(view, n3, n, (s0)rect);
        if (bl) {
            view.measure(n3, n);
        }
    }

    public final void i1(int n) {
        if (n == this.F) {
            return;
        }
        this.E = true;
        if (n >= 1) {
            this.F = n;
            this.K.d();
            this.i0();
            return;
        }
        throw new IllegalArgumentException(a.k((String)"Span count should be at least 1. Provided ", (int)n));
    }

    public final int j0(int n, y0 y02, e1 e12) {
        this.j1();
        this.c1();
        return super.j0(n, y02, e12);
    }

    public final void j1() {
        int n;
        int n2;
        if (this.p == 1) {
            n2 = ((r0)this).n - this.D();
            n = this.C();
        } else {
            n2 = ((r0)this).o - this.B();
            n = this.E();
        }
        this.b1(n2 - n);
    }

    public final int k(e1 e12) {
        return this.A0(e12);
    }

    public final int l(e1 e12) {
        return this.B0(e12);
    }

    public final int l0(int n, y0 y02, e1 e12) {
        this.j1();
        this.c1();
        return super.l0(n, y02, e12);
    }

    public final int n(e1 e12) {
        return this.A0(e12);
    }

    public final int o(e1 e12) {
        return this.B0(e12);
    }

    public final void o0(Rect object, int n, int n2) {
        if (this.G == null) {
            super.o0(object, n, n2);
        }
        int n3 = this.C();
        n3 = this.D() + n3;
        int n4 = this.E();
        n4 = this.B() + n4;
        if (this.p == 1) {
            int n5 = object.height();
            object = ((r0)this).b;
            WeakHashMap weakHashMap = r2.y0.a;
            n2 = r0.g((int)n2, (int)(n5 + n4), (int)h0.d((View)object));
            object = this.G;
            n3 = r0.g((int)n, (int)(object[((Rect)object).length - 1] + n3), (int)h0.e((View)((r0)this).b));
            n = n2;
            n2 = n3;
        } else {
            int n6 = object.width();
            RecyclerView recyclerView = ((r0)this).b;
            object = r2.y0.a;
            n = r0.g((int)n, (int)(n6 + n3), (int)h0.e((View)recyclerView));
            object = this.G;
            n3 = r0.g((int)n2, (int)(object[((Rect)object).length - 1] + n4), (int)h0.d((View)((r0)this).b));
            n2 = n;
            n = n3;
        }
        RecyclerView.e((RecyclerView)((r0)this).b, (int)n2, (int)n);
    }

    public final s0 r() {
        if (this.p == 0) {
            return new u(-2, -1);
        }
        return new u(-1, -2);
    }

    public final s0 s(Context context, AttributeSet attributeSet) {
        context = new s0(context, attributeSet);
        context.e = -1;
        context.f = 0;
        return context;
    }

    public final s0 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            layoutParams = new s0((ViewGroup.MarginLayoutParams)layoutParams);
            layoutParams.e = -1;
            layoutParams.f = 0;
            return layoutParams;
        }
        layoutParams = new s0(layoutParams);
        layoutParams.e = -1;
        layoutParams.f = 0;
        return layoutParams;
    }

    public final boolean w0() {
        boolean bl = this.z == null && !this.E;
        return bl;
    }

    public final int x(y0 y02, e1 e12) {
        if (this.p == 1) {
            return this.F;
        }
        if (e12.b() < 1) {
            return 0;
        }
        return this.e1(e12.b() - 1, y02, e12) + 1;
    }

    public final void y0(e1 e12, y y2, r r2) {
        int n;
        int n2 = this.F;
        for (int i = 0; i < this.F && (n = y2.d) >= 0 && n < e12.b() && n2 > 0; ++i) {
            r2.a(y2.d, Math.max(0, y2.g));
            this.K.getClass();
            --n2;
            y2.d += y2.e;
        }
    }
}
