// [reconstructed] Original obfuscated name: androidx.recyclerview.widget.r0
// [reconstructed] Recovered name: recovered.androidx.recyclerview.widget.RecyclerViewLayoutManager (confidence: Tinggi)
// [reconstructed] Evidence: string `Added View has RecyclerView as parent...`, method layout/scroll; field `recyclerView.E`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class RecyclerViewLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f1885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f1886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t1 f1887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t1 f1888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a0 f1889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1892h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1893i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1894j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1895k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1896l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1897m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1898n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1899o;

    public RecyclerViewLayoutManager() {
        p0 p0Var = new p0(0, this);
        p0 p0Var2 = new p0(1, this);
        this.f1887c = new t1(p0Var);
        this.f1888d = new t1(p0Var2);
        this.f1890f = false;
        this.f1891g = false;
        this.f1892h = true;
        this.f1893i = true;
    }

    public static int F(View view) {
        return ((s0) view.getLayoutParams()).f1905a.getLayoutPosition();
    }

    public static q0 G(Context context, AttributeSet attributeSet, int i9, int i10) {
        q0 q0Var = new q0();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s3.a.f8470a, i9, i10);
        q0Var.f1872a = typedArrayObtainStyledAttributes.getInt(0, 1);
        q0Var.f1873b = typedArrayObtainStyledAttributes.getInt(10, 1);
        q0Var.f1874c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        q0Var.f1875d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return q0Var;
    }

    public static boolean K(int i9, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (i11 > 0 && i9 != i11) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i9;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i9;
        }
        return true;
    }

    public static void L(View view, int i9, int i10, int i11, int i12) {
        s0 s0Var = (s0) view.getLayoutParams();
        Rect rect = s0Var.f1906b;
        view.layout(i9 + rect.left + ((ViewGroup.MarginLayoutParams) s0Var).leftMargin, i10 + rect.top + ((ViewGroup.MarginLayoutParams) s0Var).topMargin, (i11 - rect.right) - ((ViewGroup.MarginLayoutParams) s0Var).rightMargin, (i12 - rect.bottom) - ((ViewGroup.MarginLayoutParams) s0Var).bottomMargin);
    }

    public static int g(int i9, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i10, i11) : size;
        }
        return Math.min(size, Math.max(i10, i11));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static int w(boolean z, int i9, int i10, int i11, int i12) {
        int iMax = Math.max(0, i9 - i11);
        if (z) {
            if (i12 >= 0) {
                i10 = 1073741824;
            } else if (i12 != -1 || (i10 != Integer.MIN_VALUE && (i10 == 0 || i10 != 1073741824))) {
                i10 = 0;
                i12 = 0;
            } else {
                i12 = iMax;
            }
        } else if (i12 >= 0) {
            i10 = 1073741824;
        } else if (i12 == -1) {
            i12 = iMax;
        } else if (i12 != -2) {
            i10 = 0;
            i12 = 0;
        } else if (i10 == Integer.MIN_VALUE || i10 == 1073741824) {
            i12 = iMax;
            i10 = Integer.MIN_VALUE;
        } else {
            i12 = iMax;
            i10 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i12, i10);
    }

    public final int A() {
        RecyclerView recyclerView = this.f1886b;
        WeakHashMap weakHashMap = r2.y0.f7923a;
        return r2.i0.d(recyclerView);
    }

    public final int B() {
        RecyclerView recyclerView = this.f1886b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int C() {
        RecyclerView recyclerView = this.f1886b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int D() {
        RecyclerView recyclerView = this.f1886b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int E() {
        RecyclerView recyclerView = this.f1886b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int H(y0 y0Var, e1 e1Var) {
        RecyclerView recyclerView = this.f1886b;
        if (recyclerView == null || recyclerView.D == null || !e()) {
            return 1;
        }
        return this.f1886b.D.getItemCount();
    }

    public final void I(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((s0) view.getLayoutParams()).f1906b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f1886b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f1886b.C;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public boolean J() {
        return false;
    }

    public void M(int i9) {
        RecyclerView recyclerView = this.f1886b;
        if (recyclerView != null) {
            int iE = recyclerVierecovered.w.RoundedCornerShapeFactory1658w.e();
            for (int i10 = 0; i10 < iE; i10++) {
                recyclerVierecovered.w.RoundedCornerShapeFactory1658w.d(i10).offsetLeftAndRight(i9);
            }
        }
    }

    public void N(int i9) {
        RecyclerView recyclerView = this.f1886b;
        if (recyclerView != null) {
            int iE = recyclerVierecovered.w.RoundedCornerShapeFactory1658w.e();
            for (int i10 = 0; i10 < iE; i10++) {
                recyclerVierecovered.w.RoundedCornerShapeFactory1658w.d(i10).offsetTopAndBottom(i9);
            }
        }
    }

    public void O(RecyclerView recyclerView) {
    }

    public View P(View view, int i9, y0 y0Var, e1 e1Var) {
        return null;
    }

    public void Q(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f1886b;
        y0 y0Var = recyclerVierecovered.w.RoundedCornerShapeFactory1652t;
        e1 e1Var = recyclerVierecovered.w.RoundedCornerShapeFactory1659w0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.f1886b.canScrollVertically(-1) && !this.f1886b.canScrollHorizontally(-1) && !this.f1886b.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        g0 g0Var = this.f1886b.D;
        if (g0Var != null) {
            accessibilityEvent.setItemCount(g0Var.getItemCount());
        }
    }

    public final void R(View view, s2.k kVar) {
        h1 h1VarI = RecyclerView.I(view);
        if (h1VarI == null || h1VarI.isRemoved()) {
            return;
        }
        d dVar = this.f1885a;
        if (dVar.f1719c.contains(h1VarI.itemView)) {
            return;
        }
        RecyclerView recyclerView = this.f1886b;
        S(recyclerVierecovered.w.RoundedCornerShapeFactory1652t, recyclerVierecovered.w.RoundedCornerShapeFactory1659w0, view, kVar);
    }

    public void S(y0 y0Var, e1 e1Var, View view, s2.k kVar) {
        kVar.k(s2.j.a(e() ? F(view) : 0, 1, d() ? F(view) : 0, 1, false));
    }

    public void T(int i9, int i10) {
    }

    public void U() {
    }

    public void V(int i9, int i10) {
    }

    public void W(int i9, int i10) {
    }

    public void X(int i9, int i10) {
    }

    public abstract void Y(y0 y0Var, e1 e1Var);

    public abstract void Z(e1 e1Var);

    public void a0(Parcelable parcelable) {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    public final void b(View view, int i9, boolean z) {
        int iB;
        h1 h1VarI = RecyclerView.I(view);
        if (z || h1VarI.isRemoved()) {
            this.f1886b.f1660x.a(h1VarI);
        } else {
            this.f1886b.f1660x.l(h1VarI);
        }
        s0 s0Var = (s0) view.getLayoutParams();
        if (h1VarI.wasReturnedFromScrap() || h1VarI.isScrap()) {
            if (h1VarI.isScrap()) {
                h1VarI.unScrap();
            } else {
                h1VarI.clearReturnedFromScrapFlag();
            }
            this.f1885a.b(view, i9, view.getLayoutParams(), false);
        } else {
            if (view.getParent() == this.f1886b) {
                d dVar = this.f1885a;
                int iIndexOfChild = dVar.f1717a.f1823a.indexOfChild(view);
                if (iIndexOfChild == -1) {
                    iB = -1;
                } else {
                    c cVar = dVar.f1718b;
                    if (cVar.d(iIndexOfChild)) {
                        iB = -1;
                    } else {
                        iB = iIndexOfChild - cVar.b(iIndexOfChild);
                    }
                }
                if (i9 == -1) {
                    i9 = this.f1885a.e();
                }
                if (iB == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f1886b.indexOfChild(view) + this.f1886b.y());
                }
                if (iB != i9) {
                    r0 r0Var = this.f1886b.E;
                    View viewU = r0Var.u(iB);
                    if (viewU == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + r0Var.f1886b.toString());
                    }
                    r0Var.u(iB);
                    r0Var.f1885a.c(iB);
                    s0 s0Var2 = (s0) viewU.getLayoutParams();
                    h1 h1VarI2 = RecyclerView.I(viewU);
                    if (h1VarI2.isRemoved()) {
                        r0Var.f1886b.f1660x.a(h1VarI2);
                    } else {
                        r0Var.f1886b.f1660x.l(h1VarI2);
                    }
                    r0Var.f1885a.b(viewU, i9, s0Var2, h1VarI2.isRemoved());
                }
            } else {
                this.f1885a.a(view, i9, false);
                s0Var.f1907c = true;
                a0 a0Var = this.f1889e;
                if (a0Var != null && a0Var.f1683e) {
                    a0Var.f1680b.getClass();
                    h1 h1VarI3 = RecyclerView.I(view);
                    if ((h1VarI3 != null ? h1VarI3.getLayoutPosition() : -1) == a0Var.f1679a) {
                        a0Var.f1684f = view;
                    }
                }
            }
        }
        if (s0Var.f1908d) {
            h1VarI.itemView.invalidate();
            s0Var.f1908d = false;
        }
    }

    public Parcelable b0() {
        return null;
    }

    public void c(String str) {
        RecyclerView recyclerView = this.f1886b;
        if (recyclerView != null) {
            recyclerView.i(str);
        }
    }

    public void c0(int i9) {
    }

    public abstract boolean d();

    public final void d0(y0 y0Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            if (!RecyclerView.I(u(iV)).shouldIgnore()) {
                View viewU = u(iV);
                g0(iV);
                y0Var.f(viewU);
            }
        }
    }

    public boolean e() {
        return false;
    }

    public final void e0(y0 y0Var) {
        ArrayList arrayList;
        int size = y0Var.f1960a.size();
        int i9 = size - 1;
        while (true) {
            arrayList = y0Var.f1960a;
            if (i9 < 0) {
                break;
            }
            View view = ((h1) arrayList.get(i9)).itemView;
            h1 h1VarI = RecyclerView.I(view);
            if (!h1VarI.shouldIgnore()) {
                h1VarI.setIsRecyclable(false);
                if (h1VarI.isTmpDetached()) {
                    this.f1886b.removeDetachedView(view, false);
                }
                m0 m0Var = this.f1886b.f1636e0;
                if (m0Var != null) {
                    m0Var.d(h1VarI);
                }
                h1VarI.setIsRecyclable(true);
                h1 h1VarI2 = RecyclerView.I(view);
                h1VarI2.mScrapContainer = null;
                h1VarI2.mInChangeScrap = false;
                h1VarI2.clearReturnedFromScrapFlag();
                y0Var.g(h1VarI2);
            }
            i9--;
        }
        arrayList.clear();
        ArrayList arrayList2 = y0Var.f1961b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f1886b.invalidate();
        }
    }

    public boolean f(s0 s0Var) {
        return s0Var != null;
    }

    public final void f0(View view, y0 y0Var) {
        d dVar = this.f1885a;
        n0 n0Var = dVar.f1717a;
        int iIndexOfChild = n0Var.f1823a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (dVar.f1718b.f(iIndexOfChild)) {
                dVar.k(view);
            }
            n0Var.h(iIndexOfChild);
        }
        y0Var.f(view);
    }

    public final void g0(int i9) {
        if (u(i9) != null) {
            d dVar = this.f1885a;
            int iF = dVar.f(i9);
            n0 n0Var = dVar.f1717a;
            View childAt = n0Var.f1823a.getChildAt(iF);
            if (childAt == null) {
                return;
            }
            if (dVar.f1718b.f(iF)) {
                dVar.k(childAt);
            }
            n0Var.h(iF);
        }
    }

    public void h(int i9, int i10, e1 e1Var, r rVar) {
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    public boolean h0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z8) {
        int iC = C();
        int iE = E();
        int iD = this.f1898n - D();
        int iB = this.f1899o - B();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i9 = left - iC;
        int iMin = Math.min(0, i9);
        int i10 = top - iE;
        int iMin2 = Math.min(0, i10);
        int i11 = iWidth - iD;
        int iMax = Math.max(0, i11);
        int iMax2 = Math.max(0, iHeight - iB);
        if (A() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i9, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i11);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i10, iMax2);
        }
        if (z8) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int iC2 = C();
                int iE2 = E();
                int iD2 = this.f1898n - D();
                int iB2 = this.f1899o - B();
                Rect rect2 = this.f1886b.A;
                y(focusedChild, rect2);
                if (rect2.left - iMax < iD2 && rect2.right - iMax > iC2 && rect2.top - iMin2 < iB2 && rect2.bottom - iMin2 > iE2) {
                    if (iMax == 0) {
                    }
                    if (z) {
                        recyclerView.scrollBy(iMax, iMin2);
                    } else {
                        recyclerView.c0(iMax, iMin2, false);
                    }
                    return true;
                }
            }
        } else if (iMax == 0 || iMin2 != 0) {
            if (z) {
                recyclerView.scrollBy(iMax, iMin2);
            } else {
                recyclerView.c0(iMax, iMin2, false);
            }
            return true;
        }
        return false;
    }

    public void i(int i9, r rVar) {
    }

    public final void i0() {
        RecyclerView recyclerView = this.f1886b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int j(e1 e1Var);

    public abstract int j0(int i9, y0 y0Var, e1 e1Var);

    public abstract int k(e1 e1Var);

    public abstract void k0(int i9);

    public abstract int l(e1 e1Var);

    public int l0(int i9, y0 y0Var, e1 e1Var) {
        return 0;
    }

    public int m(e1 e1Var) {
        return 0;
    }

    public final void m0(RecyclerView recyclerView) {
        n0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public int n(e1 e1Var) {
        return 0;
    }

    public final void n0(int i9, int i10) {
        this.f1898n = View.MeasureSpec.getSize(i9);
        int mode = View.MeasureSpec.getMode(i9);
        this.f1896l = mode;
        if (mode == 0 && !RecyclerView.N0) {
            this.f1898n = 0;
        }
        this.f1899o = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i10);
        this.f1897m = mode2;
        if (mode2 != 0 || RecyclerView.N0) {
            return;
        }
        this.f1899o = 0;
    }

    public int o(e1 e1Var) {
        return 0;
    }

    public void o0(Rect rect, int i9, int i10) {
        int iD = D() + C() + rect.width();
        int iB = B() + E() + rect.height();
        RecyclerView recyclerView = this.f1886b;
        WeakHashMap weakHashMap = r2.y0.f7923a;
        this.f1886b.setMeasuredDimension(g(i9, iD, r2.h0.e(recyclerView)), g(i10, iB, r2.h0.d(this.f1886b)));
    }

    public final void p(y0 y0Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            h1 h1VarI = RecyclerView.I(viewU);
            if (!h1VarI.shouldIgnore()) {
                if (!h1VarI.isInvalid() || h1VarI.isRemoved() || this.f1886b.D.hasStableIds()) {
                    u(iV);
                    this.f1885a.c(iV);
                    y0Var.h(viewU);
                    this.f1886b.f1660x.l(h1VarI);
                } else {
                    g0(iV);
                    y0Var.g(h1VarI);
                }
            }
        }
    }

    public final void p0(int i9, int i10) {
        int iV = v();
        if (iV == 0) {
            this.f1886b.n(i9, i10);
            return;
        }
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MIN_VALUE;
        int i13 = Integer.MAX_VALUE;
        int i14 = Integer.MAX_VALUE;
        for (int i15 = 0; i15 < iV; i15++) {
            View viewU = u(i15);
            Rect rect = this.f1886b.A;
            y(viewU, rect);
            int i16 = rect.left;
            if (i16 < i13) {
                i13 = i16;
            }
            int i17 = rect.right;
            if (i17 > i11) {
                i11 = i17;
            }
            int i18 = rect.top;
            if (i18 < i14) {
                i14 = i18;
            }
            int i19 = rect.bottom;
            if (i19 > i12) {
                i12 = i19;
            }
        }
        this.f1886b.A.set(i13, i14, i11, i12);
        o0(this.f1886b.A, i9, i10);
    }

    public View q(int i9) {
        int iV = v();
        for (int i10 = 0; i10 < iV; i10++) {
            View viewU = u(i10);
            h1 h1VarI = RecyclerView.I(viewU);
            if (h1VarI != null && h1VarI.getLayoutPosition() == i9 && !h1VarI.shouldIgnore() && (this.f1886b.f1659w0.f1735g || !h1VarI.isRemoved())) {
                return viewU;
            }
        }
        return null;
    }

    public final void q0(RecyclerView recyclerView) {
        int height;
        if (recyclerView == null) {
            this.f1886b = null;
            this.f1885a = null;
            height = 0;
            this.f1898n = 0;
        } else {
            this.f1886b = recyclerView;
            this.f1885a = recyclerVierecovered.w.RoundedCornerShapeFactory1658w;
            this.f1898n = recyclerView.getWidth();
            height = recyclerView.getHeight();
        }
        this.f1899o = height;
        this.f1896l = 1073741824;
        this.f1897m = 1073741824;
    }

    public abstract s0 r();

    public final boolean RecyclerViewLayoutManager(View view, int i9, int i10, s0 s0Var) {
        return (!view.isLayoutRequested() && this.f1892h && K(view.getWidth(), i9, ((ViewGroup.MarginLayoutParams) s0Var).width) && K(view.getHeight(), i10, ((ViewGroup.MarginLayoutParams) s0Var).height)) ? false : true;
    }

    public s0 s(Context context, AttributeSet attributeSet) {
        return new s0(context, attributeSet);
    }

    public boolean s0() {
        return false;
    }

    public s0 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof s0) {
            return new s0((s0) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new s0((ViewGroup.MarginLayoutParams) layoutParams) : new s0(layoutParams);
    }

    public final boolean t0(View view, int i9, int i10, s0 s0Var) {
        return (this.f1892h && K(view.getMeasuredWidth(), i9, ((ViewGroup.MarginLayoutParams) s0Var).width) && K(view.getMeasuredHeight(), i10, ((ViewGroup.MarginLayoutParams) s0Var).height)) ? false : true;
    }

    public final View u(int i9) {
        d dVar = this.f1885a;
        if (dVar != null) {
            return dVar.d(i9);
        }
        return null;
    }

    public abstract void u0(RecyclerView recyclerView, int i9);

    public final int v() {
        d dVar = this.f1885a;
        if (dVar != null) {
            return dVar.e();
        }
        return 0;
    }

    public final void v0(a0 a0Var) {
        a0 a0Var2 = this.f1889e;
        if (a0Var2 != null && a0Var != a0Var2 && a0Var2.f1683e) {
            a0Var2.h();
        }
        this.f1889e = a0Var;
        RecyclerView recyclerView = this.f1886b;
        g1 g1Var = recyclerVierecovered.w.RoundedCornerShapeFactory1653t0;
        g1Var.f1762y.removeCallbacks(g1Var);
        g1Var.f1758u.abortAnimation();
        if (a0Var.f1686h) {
            Log.w("RecyclerView", "An instance of " + a0Var.getClass().getSimpleName() + " was started more than once. Each instance of" + a0Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        a0Var.f1680b = recyclerView;
        a0Var.f1681c = this;
        int i9 = a0Var.f1679a;
        if (i9 == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerVierecovered.w.RoundedCornerShapeFactory1659w0.f1729a = i9;
        a0Var.f1683e = true;
        a0Var.f1682d = true;
        a0Var.f1684f = recyclerView.E.q(i9);
        a0Var.f1680b.f1653t0.a();
        a0Var.f1686h = true;
    }

    public boolean w0() {
        return false;
    }

    public int x(y0 y0Var, e1 e1Var) {
        RecyclerView recyclerView = this.f1886b;
        if (recyclerView == null || recyclerView.D == null || !d()) {
            return 1;
        }
        return this.f1886b.D.getItemCount();
    }

    public void y(View view, Rect rect) {
        RecyclerView.J(view, rect);
    }

    public final int z() {
        RecyclerView recyclerView = this.f1886b;
        g0 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }
}
