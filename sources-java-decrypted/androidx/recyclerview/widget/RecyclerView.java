package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final int[] M0 = {R.attr.nestedScrollingEnabled};
    public static final boolean N0;
    public static final boolean O0;
    public static final boolean P0;
    public static final Class[] Q0;
    public static final z2.d R0;
    public final Rect A;
    public boolean A0;
    public final Rect B;
    public final n0 B0;
    public final RectF C;
    public boolean C0;
    public g0 D;
    public j1 D0;
    public r0 E;
    public final int[] E0;
    public final ArrayList F;
    public r2.u F0;
    public final ArrayList G;
    public final int[] G0;
    public u0 H;
    public final int[] H0;
    public boolean I;
    public final int[] I0;
    public boolean J;
    public final ArrayList J0;
    public boolean K;
    public final f0 K0;
    public int L;
    public final n0 L0;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public final AccessibilityManager R;
    public boolean S;
    public boolean T;
    public int U;
    public int V;
    public k0 W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public EdgeEffect f1632a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public EdgeEffect f1633b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public EdgeEffect f1634c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public EdgeEffect f1635d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public m0 f1636e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f1637f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f1638g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public VelocityTracker f1639h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f1640i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f1641j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f1642k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f1643l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f1644m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public t0 f1645n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final int f1646o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final int f1647p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final float f1648q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final float f1649r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final a1 f1650s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f1651s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final y0 f1652t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final g1 f1653t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b1 f1654u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public t f1655u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f1656v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final r f1657v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d f1658w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final e1 f1659w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final t1 f1660x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public v0 f1661x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1662y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public ArrayList f1663y0;
    public final f0 z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f1664z0;

    static {
        N0 = Build.VERSION.SDK_INT >= 23;
        O0 = true;
        P0 = true;
        Class cls = Integer.TYPE;
        Q0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        R0 = new z2.d(1);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.nezukosamp.game.R.attr.recyclerViewStyle);
    }

    public static RecyclerView D(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            RecyclerView recyclerViewD = D(viewGroup.getChildAt(i9));
            if (recyclerViewD != null) {
                return recyclerViewD;
            }
        }
        return null;
    }

    public static h1 I(View view) {
        if (view == null) {
            return null;
        }
        return ((s0) view.getLayoutParams()).f1905a;
    }

    public static void J(View view, Rect rect) {
        s0 s0Var = (s0) view.getLayoutParams();
        Rect rect2 = s0Var.f1906b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) s0Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) s0Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) s0Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) s0Var).bottomMargin);
    }

    private r2.u getScrollingChildHelper() {
        if (this.F0 == null) {
            this.F0 = new r2.u(this);
        }
        return this.F0;
    }

    public static void j(h1 h1Var) {
        WeakReference<RecyclerView> weakReference = h1Var.mNestedRecyclerView;
        if (weakReference == null) {
            return;
        }
        Object parent = weakReference.get();
        while (true) {
            View view = (View) parent;
            while (true) {
                if (view == null) {
                    h1Var.mNestedRecyclerView = null;
                    return;
                } else {
                    if (view == h1Var.itemView) {
                        return;
                    }
                    parent = view.getParent();
                    if (parent instanceof View) {
                        break;
                    } else {
                        view = null;
                    }
                }
            }
        }
    }

    public final View A(View view) {
        Object parent;
        while (true) {
            parent = view.getParent();
            if (parent == null || parent == this || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    public final boolean B(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            u0 u0Var = (u0) arrayList.get(i9);
            q qVar = (q) u0Var;
            int i10 = qVar.f1868v;
            if (i10 == 1) {
                boolean zE = qVar.e(motionEvent.getX(), motionEvent.getY());
                boolean zD = qVar.d(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (zE || zD)) {
                    if (zD) {
                        qVar.f1869w = 1;
                        qVar.f1862p = (int) motionEvent.getX();
                    } else if (zE) {
                        qVar.f1869w = 2;
                        qVar.f1859m = (int) motionEvent.getY();
                    }
                    qVar.g(2);
                    z = true;
                } else {
                    z = false;
                }
            } else if (i10 == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z && action != 3) {
                this.H = u0Var;
                return true;
            }
        }
        return false;
    }

    public final void C(int[] iArr) {
        int iE = this.f1658w.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i9 = Integer.MAX_VALUE;
        int i10 = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < iE; i11++) {
            h1 h1VarI = I(this.f1658w.d(i11));
            if (!h1VarI.shouldIgnore()) {
                int layoutPosition = h1VarI.getLayoutPosition();
                if (layoutPosition < i9) {
                    i9 = layoutPosition;
                }
                if (layoutPosition > i10) {
                    i10 = layoutPosition;
                }
            }
        }
        iArr[0] = i9;
        iArr[1] = i10;
    }

    public final h1 E(int i9) {
        h1 h1Var = null;
        if (this.S) {
            return null;
        }
        int iH = this.f1658w.h();
        for (int i10 = 0; i10 < iH; i10++) {
            h1 h1VarI = I(this.f1658w.g(i10));
            if (h1VarI != null && !h1VarI.isRemoved() && F(h1VarI) == i9) {
                if (!this.f1658w.j(h1VarI.itemView)) {
                    return h1VarI;
                }
                h1Var = h1VarI;
            }
        }
        return h1Var;
    }

    public final int F(h1 h1Var) {
        if (h1Var.hasAnyOfTheFlags(524) || !h1Var.isBound()) {
            return -1;
        }
        b bVar = this.f1656v;
        int i9 = h1Var.mPosition;
        ArrayList arrayList = bVar.f1697b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) arrayList.get(i10);
            int i11 = aVar.f1675a;
            if (i11 != 1) {
                if (i11 == 2) {
                    int i12 = aVar.f1676b;
                    if (i12 <= i9) {
                        int i13 = aVar.f1678d;
                        if (i12 + i13 > i9) {
                            return -1;
                        }
                        i9 -= i13;
                    } else {
                        continue;
                    }
                } else if (i11 == 8) {
                    int i14 = aVar.f1676b;
                    if (i14 == i9) {
                        i9 = aVar.f1678d;
                    } else {
                        if (i14 < i9) {
                            i9--;
                        }
                        if (aVar.f1678d <= i9) {
                            i9++;
                        }
                    }
                }
            } else if (aVar.f1676b <= i9) {
                i9 += aVar.f1678d;
            }
        }
        return i9;
    }

    public final long G(h1 h1Var) {
        return this.D.hasStableIds() ? h1Var.getItemId() : h1Var.mPosition;
    }

    public final h1 H(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return I(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect K(View view) {
        s0 s0Var = (s0) view.getLayoutParams();
        boolean z = s0Var.f1907c;
        Rect rect = s0Var.f1906b;
        if (!z) {
            return rect;
        }
        if (this.f1659w0.f1735g && (s0Var.f1905a.isUpdated() || s0Var.f1905a.isInvalid())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            Rect rect2 = this.A;
            rect2.set(0, 0, 0, 0);
            ((o0) arrayList.get(i9)).a(rect2, view);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        s0Var.f1907c = false;
        return rect;
    }

    public final boolean L() {
        return !this.K || this.S || this.f1656v.g();
    }

    public final boolean M() {
        return this.U > 0;
    }

    public final void N(int i9) {
        if (this.E == null) {
            return;
        }
        setScrollState(2);
        this.E.k0(i9);
        awakenScrollBars();
    }

    public final void O() {
        int iH = this.f1658w.h();
        for (int i9 = 0; i9 < iH; i9++) {
            ((s0) this.f1658w.g(i9).getLayoutParams()).f1907c = true;
        }
        ArrayList arrayList = this.f1652t.f1962c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            s0 s0Var = (s0) ((h1) arrayList.get(i10)).itemView.getLayoutParams();
            if (s0Var != null) {
                s0Var.f1907c = true;
            }
        }
    }

    public final void P(int i9, int i10, boolean z) {
        int i11 = i9 + i10;
        int iH = this.f1658w.h();
        for (int i12 = 0; i12 < iH; i12++) {
            h1 h1VarI = I(this.f1658w.g(i12));
            if (h1VarI != null && !h1VarI.shouldIgnore()) {
                int i13 = h1VarI.mPosition;
                e1 e1Var = this.f1659w0;
                if (i13 >= i11) {
                    h1VarI.offsetPosition(-i10, z);
                } else if (i13 >= i9) {
                    h1VarI.flagRemovedAndOffsetPosition(i9 - 1, -i10, z);
                }
                e1Var.f1734f = true;
            }
        }
        y0 y0Var = this.f1652t;
        ArrayList arrayList = y0Var.f1962c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h1 h1Var = (h1) arrayList.get(size);
            if (h1Var != null) {
                int i14 = h1Var.mPosition;
                if (i14 >= i11) {
                    h1Var.offsetPosition(-i10, z);
                } else if (i14 >= i9) {
                    h1Var.addFlags(8);
                    y0Var.e(size);
                }
            }
        }
        requestLayout();
    }

    public final void Q() {
        this.U++;
    }

    public final void R(boolean z) {
        int i9;
        AccessibilityManager accessibilityManager;
        int i10 = this.U - 1;
        this.U = i10;
        if (i10 < 1) {
            this.U = 0;
            if (z) {
                int i11 = this.P;
                this.P = 0;
                if (i11 != 0 && (accessibilityManager = this.R) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    s2.b.b(accessibilityEventObtain, i11);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.J0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    h1 h1Var = (h1) arrayList.get(size);
                    if (h1Var.itemView.getParent() == this && !h1Var.shouldIgnore() && (i9 = h1Var.mPendingAccessibilityState) != -1) {
                        View view = h1Var.itemView;
                        WeakHashMap weakHashMap = r2.y0.f7923a;
                        r2.h0.s(view, i9);
                        h1Var.mPendingAccessibilityState = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void S(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1638g0) {
            int i9 = actionIndex == 0 ? 1 : 0;
            this.f1638g0 = motionEvent.getPointerId(i9);
            int x8 = (int) (motionEvent.getX(i9) + 0.5f);
            this.f1642k0 = x8;
            this.f1640i0 = x8;
            int y8 = (int) (motionEvent.getY(i9) + 0.5f);
            this.f1643l0 = y8;
            this.f1641j0 = y8;
        }
    }

    public final void T() {
        if (this.C0 || !this.I) {
            return;
        }
        WeakHashMap weakHashMap = r2.y0.f7923a;
        r2.h0.m(this, this.K0);
        this.C0 = true;
    }

    public final void U() {
        boolean z;
        boolean z8 = false;
        if (this.S) {
            b bVar = this.f1656v;
            bVar.l(bVar.f1697b);
            bVar.l(bVar.f1698c);
            bVar.f1701f = 0;
            if (this.T) {
                this.E.U();
            }
        }
        if (this.f1636e0 == null || !this.E.w0()) {
            this.f1656v.c();
        } else {
            this.f1656v.j();
        }
        boolean z9 = this.f1664z0 || this.A0;
        boolean z10 = this.K && this.f1636e0 != null && ((z = this.S) || z9 || this.E.f1890f) && (!z || this.D.hasStableIds());
        e1 e1Var = this.f1659w0;
        e1Var.f1738j = z10;
        if (z10 && z9 && !this.S && this.f1636e0 != null && this.E.w0()) {
            z8 = true;
        }
        e1Var.f1739k = z8;
    }

    public final void V(boolean z) {
        this.T = z | this.T;
        this.S = true;
        int iH = this.f1658w.h();
        for (int i9 = 0; i9 < iH; i9++) {
            h1 h1VarI = I(this.f1658w.g(i9));
            if (h1VarI != null && !h1VarI.shouldIgnore()) {
                h1VarI.addFlags(6);
            }
        }
        O();
        y0 y0Var = this.f1652t;
        ArrayList arrayList = y0Var.f1962c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            h1 h1Var = (h1) arrayList.get(i10);
            if (h1Var != null) {
                h1Var.addFlags(6);
                h1Var.addChangePayload(null);
            }
        }
        g0 g0Var = y0Var.f1967h.D;
        if (g0Var == null || !g0Var.hasStableIds()) {
            y0Var.d();
        }
    }

    public final void W(h1 h1Var, l0 l0Var) {
        h1Var.setFlags(0, 8192);
        boolean z = this.f1659w0.f1736h;
        t1 t1Var = this.f1660x;
        if (z && h1Var.isUpdated() && !h1Var.isRemoved() && !h1Var.shouldIgnore()) {
            ((o.e) t1Var.f1921c).f(G(h1Var), h1Var);
        }
        t1Var.c(h1Var, l0Var);
    }

    public final void X(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.A;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof s0) {
            s0 s0Var = (s0) layoutParams;
            if (!s0Var.f1907c) {
                int i9 = rect.left;
                Rect rect2 = s0Var.f1906b;
                rect.left = i9 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.E.h0(this, view, this.A, !this.K, view2 == null);
    }

    public final void Y() {
        VelocityTracker velocityTracker = this.f1639h0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        f0(0);
        EdgeEffect edgeEffect = this.f1632a0;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f1632a0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f1633b0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f1633b0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f1634c0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f1634c0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f1635d0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f1635d0.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = r2.y0.f7923a;
            r2.h0.k(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00da  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:34:0x010a  */
    public final boolean Z(int i9, int i10, MotionEvent motionEvent) {
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z;
        EdgeEffect edgeEffect;
        float width;
        float height;
        m();
        g0 g0Var = this.D;
        int[] iArr = this.I0;
        if (g0Var != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            a0(i9, i10, iArr);
            int i15 = iArr[0];
            int i16 = iArr[1];
            i12 = i15;
            i11 = i16;
            i13 = i9 - i15;
            i14 = i10 - i16;
        } else {
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if (!this.F.isEmpty()) {
            invalidate();
        }
        int[] iArr2 = this.I0;
        iArr2[0] = 0;
        iArr2[1] = 0;
        int i17 = i11;
        s(i12, i11, i13, i14, this.G0, 0, iArr2);
        int i18 = iArr[0];
        int i19 = i13 - i18;
        int i20 = iArr[1];
        int i21 = i14 - i20;
        boolean z8 = (i18 == 0 && i20 == 0) ? false : true;
        int i22 = this.f1642k0;
        int[] iArr3 = this.G0;
        int i23 = iArr3[0];
        this.f1642k0 = i22 - i23;
        int i24 = this.f1643l0;
        int i25 = iArr3[1];
        this.f1643l0 = i24 - i25;
        int[] iArr4 = this.H0;
        iArr4[0] = iArr4[0] + i23;
        iArr4[1] = iArr4[1] + i25;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !i8.l.p(motionEvent, 8194)) {
                float x8 = motionEvent.getX();
                float f9 = i19;
                float y8 = motionEvent.getY();
                float f10 = i21;
                if (f9 < 0.0f) {
                    v();
                    edgeEffect = this.f1632a0;
                    width = (-f9) / getWidth();
                    height = 1.0f - (y8 / getHeight());
                } else {
                    if (f9 > 0.0f) {
                        w();
                        edgeEffect = this.f1634c0;
                        width = f9 / getWidth();
                        height = y8 / getHeight();
                    } else {
                        z = false;
                    }
                    if (f10 < 0.0f) {
                        x();
                        v2.e.a(this.f1633b0, (-f10) / getHeight(), x8 / getWidth());
                    } else if (f10 > 0.0f) {
                        u();
                        v2.e.a(this.f1635d0, f10 / getHeight(), 1.0f - (x8 / getWidth()));
                    } else if (!z || f9 != 0.0f || f10 != 0.0f) {
                    }
                    WeakHashMap weakHashMap = r2.y0.f7923a;
                    r2.h0.k(this);
                }
                v2.e.a(edgeEffect, width, height);
                z = true;
                if (f10 < 0.0f) {
                    x();
                    v2.e.a(this.f1633b0, (-f10) / getHeight(), x8 / getWidth());
                } else if (f10 > 0.0f) {
                    u();
                    v2.e.a(this.f1635d0, f10 / getHeight(), 1.0f - (x8 / getWidth()));
                } else if (!z) {
                }
                WeakHashMap weakHashMap2 = r2.y0.f7923a;
                r2.h0.k(this);
            }
            l(i9, i10);
        }
        if (i12 != 0 || i17 != 0) {
            t(i12, i17);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z8 && i12 == 0 && i17 == 0) ? false : true;
    }

    public final void a0(int i9, int i10, int[] iArr) {
        h1 h1Var;
        d0();
        Q();
        int i11 = n2.g.f6682a;
        n2.f.a("RV Scroll");
        e1 e1Var = this.f1659w0;
        z(e1Var);
        y0 y0Var = this.f1652t;
        int iJ0 = i9 != 0 ? this.E.j0(i9, y0Var, e1Var) : 0;
        int iL0 = i10 != 0 ? this.E.l0(i10, y0Var, e1Var) : 0;
        n2.f.b();
        int iE = this.f1658w.e();
        for (int i12 = 0; i12 < iE; i12++) {
            View viewD = this.f1658w.d(i12);
            h1 h1VarH = H(viewD);
            if (h1VarH != null && (h1Var = h1VarH.mShadowingHolder) != null) {
                View view = h1Var.itemView;
                int left = viewD.getLeft();
                int top = viewD.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        R(true);
        e0(false);
        if (iArr != null) {
            iArr[0] = iJ0;
            iArr[1] = iL0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i9, int i10) {
        r0 r0Var = this.E;
        if (r0Var != null) {
            r0Var.getClass();
        }
        super.addFocusables(arrayList, i9, i10);
    }

    public final void b0(int i9) {
        a0 a0Var;
        if (this.N) {
            return;
        }
        setScrollState(0);
        g1 g1Var = this.f1653t0;
        g1Var.f1762y.removeCallbacks(g1Var);
        g1Var.f1758u.abortAnimation();
        r0 r0Var = this.E;
        if (r0Var != null && (a0Var = r0Var.f1889e) != null) {
            a0Var.h();
        }
        r0 r0Var2 = this.E;
        if (r0Var2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            r0Var2.k0(i9);
            awakenScrollBars();
        }
    }

    public final void c0(int i9, int i10, boolean z) {
        r0 r0Var = this.E;
        if (r0Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.N) {
            return;
        }
        if (!r0Var.d()) {
            i9 = 0;
        }
        if (!this.E.e()) {
            i10 = 0;
        }
        if (i9 == 0 && i10 == 0) {
            return;
        }
        if (z) {
            int i11 = i9 != 0 ? 1 : 0;
            if (i10 != 0) {
                i11 |= 2;
            }
            getScrollingChildHelper().h(i11, 1);
        }
        this.f1653t0.b(i9, i10, Integer.MIN_VALUE, null);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof s0) && this.E.f((s0) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        r0 r0Var = this.E;
        if (r0Var != null && r0Var.d()) {
            return this.E.j(this.f1659w0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        r0 r0Var = this.E;
        if (r0Var != null && r0Var.d()) {
            return this.E.k(this.f1659w0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        r0 r0Var = this.E;
        if (r0Var != null && r0Var.d()) {
            return this.E.l(this.f1659w0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        r0 r0Var = this.E;
        if (r0Var != null && r0Var.e()) {
            return this.E.m(this.f1659w0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        r0 r0Var = this.E;
        if (r0Var != null && r0Var.e()) {
            return this.E.n(this.f1659w0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        r0 r0Var = this.E;
        if (r0Var != null && r0Var.e()) {
            return this.E.o(this.f1659w0);
        }
        return 0;
    }

    public final void d0() {
        int i9 = this.L + 1;
        this.L = i9;
        if (i9 != 1 || this.N) {
            return;
        }
        this.M = false;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f9, float f10, boolean z) {
        return getScrollingChildHelper().a(f9, f10, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f9, float f10) {
        return getScrollingChildHelper().b(f9, f10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i9, int i10, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i9, i10, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i9, int i10, int i11, int i12, int[] iArr) {
        return getScrollingChildHelper().e(i9, i10, i11, i12, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        float paddingRight;
        float paddingBottom;
        super.draw(canvas);
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        boolean z8 = false;
        for (int i9 = 0; i9 < size; i9++) {
            ((o0) arrayList.get(i9)).c(canvas, this);
        }
        EdgeEffect edgeEffect = this.f1632a0;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom2 = this.f1662y ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom2, 0.0f);
            EdgeEffect edgeEffect2 = this.f1632a0;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f1633b0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f1662y) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f1633b0;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f1634c0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f1662y ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f1634c0;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f1635d0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f1662y) {
                paddingRight = getPaddingRight() + (-getWidth());
                paddingBottom = getPaddingBottom() + (-getHeight());
            } else {
                paddingRight = -getWidth();
                paddingBottom = -getHeight();
            }
            canvas.translate(paddingRight, paddingBottom);
            EdgeEffect edgeEffect8 = this.f1635d0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z8 = true;
            }
            z |= z8;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.f1636e0 == null || arrayList.size() <= 0 || !this.f1636e0.f()) && !z) {
            return;
        }
        WeakHashMap weakHashMap = r2.y0.f7923a;
        r2.h0.k(this);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j5) {
        return super.drawChild(canvas, view, j5);
    }

    public final void e0(boolean z) {
        if (this.L < 1) {
            this.L = 1;
        }
        if (!z && !this.N) {
            this.M = false;
        }
        if (this.L == 1) {
            if (z && this.M && !this.N && this.E != null && this.D != null) {
                o();
            }
            if (!this.N) {
                this.M = false;
            }
        }
        this.L--;
    }

    public final void f(h1 h1Var) {
        View view = h1Var.itemView;
        boolean z = view.getParent() == this;
        this.f1652t.j(H(view));
        if (h1Var.isTmpDetached()) {
            this.f1658w.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            this.f1658w.a(view, -1, true);
            return;
        }
        d dVar = this.f1658w;
        int iIndexOfChild = dVar.f1717a.f1823a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            dVar.f1718b.h(iIndexOfChild);
            dVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void f0(int i9) {
        getScrollingChildHelper().i(i9);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i9) {
        View viewP;
        int i10;
        byte b9;
        boolean z;
        this.E.getClass();
        boolean z8 = (this.D == null || this.E == null || M() || this.N) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        e1 e1Var = this.f1659w0;
        y0 y0Var = this.f1652t;
        if (z8 && (i9 == 2 || i9 == 1)) {
            if (this.E.e()) {
                if (focusFinder.findNextFocus(this, view, i9 == 2 ? 130 : 33) == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!z && this.E.d()) {
                z = focusFinder.findNextFocus(this, view, (this.E.A() == 1) ^ (i9 == 2) ? 66 : 17) == null;
            }
            if (z) {
                m();
                if (A(view) == null) {
                    return null;
                }
                d0();
                this.E.P(view, i9, y0Var, e1Var);
                e0(false);
            }
            viewP = focusFinder.findNextFocus(this, view, i9);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i9);
            if (viewFindNextFocus == null && z8) {
                m();
                if (A(view) == null) {
                    return null;
                }
                d0();
                viewP = this.E.P(view, i9, y0Var, e1Var);
                e0(false);
            } else {
                viewP = viewFindNextFocus;
            }
        }
        if (viewP != null && !viewP.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i9);
            }
            X(viewP, null);
            return view;
        }
        if (viewP != null && viewP != this && A(viewP) != null) {
            if (view == null || A(view) == null) {
                return viewP;
            }
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.A;
            rect.set(0, 0, width, height);
            int width2 = viewP.getWidth();
            int height2 = viewP.getHeight();
            Rect rect2 = this.B;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(viewP, rect2);
            int i11 = this.E.A() == 1 ? -1 : 1;
            int i12 = rect.left;
            int i13 = rect2.left;
            if ((i12 < i13 || rect.right <= i13) && rect.right < rect2.right) {
                i10 = 1;
            } else {
                int i14 = rect.right;
                int i15 = rect2.right;
                i10 = ((i14 > i15 || i12 >= i15) && i12 > i13) ? -1 : 0;
            }
            int i16 = rect.top;
            int i17 = rect2.top;
            if ((i16 < i17 || rect.bottom <= i17) && rect.bottom < rect2.bottom) {
                b9 = 1;
            } else {
                int i18 = rect.bottom;
                int i19 = rect2.bottom;
                b9 = ((i18 > i19 || i16 >= i19) && i16 > i17) ? (byte) -1 : (byte) 0;
            }
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 != 17) {
                        if (i9 != 33) {
                            if (i9 != 66) {
                                if (i9 != 130) {
                                    throw new IllegalArgumentException("Invalid direction: " + i9 + y());
                                }
                                if (b9 > 0) {
                                    return viewP;
                                }
                            } else if (i10 > 0) {
                                return viewP;
                            }
                        } else if (b9 < 0) {
                            return viewP;
                        }
                    } else if (i10 < 0) {
                        return viewP;
                    }
                } else {
                    if (b9 > 0) {
                        return viewP;
                    }
                    if (b9 == 0 && i10 * i11 >= 0) {
                        return viewP;
                    }
                }
            } else {
                if (b9 < 0) {
                    return viewP;
                }
                if (b9 == 0 && i10 * i11 <= 0) {
                    return viewP;
                }
            }
        }
        return super.focusSearch(view, i9);
    }

    public final void g(o0 o0Var) {
        r0 r0Var = this.E;
        if (r0Var != null) {
            r0Var.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.F;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(o0Var);
        O();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        r0 r0Var = this.E;
        if (r0Var != null) {
            return r0Var.r();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        r0 r0Var = this.E;
        if (r0Var != null) {
            return r0Var.s(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public g0 getAdapter() {
        return this.D;
    }

    @Override // android.view.View
    public int getBaseline() {
        r0 r0Var = this.E;
        if (r0Var == null) {
            return super.getBaseline();
        }
        r0Var.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i9, int i10) {
        return super.getChildDrawingOrder(i9, i10);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f1662y;
    }

    public j1 getCompatAccessibilityDelegate() {
        return this.D0;
    }

    public k0 getEdgeEffectFactory() {
        return this.W;
    }

    public m0 getItemAnimator() {
        return this.f1636e0;
    }

    public int getItemDecorationCount() {
        return this.F.size();
    }

    public r0 getLayoutManager() {
        return this.E;
    }

    public int getMaxFlingVelocity() {
        return this.f1647p0;
    }

    public int getMinFlingVelocity() {
        return this.f1646o0;
    }

    public long getNanoTime() {
        if (P0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public t0 getOnFlingListener() {
        return this.f1645n0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f1651s0;
    }

    public x0 getRecycledViewPool() {
        return this.f1652t.c();
    }

    public int getScrollState() {
        return this.f1637f0;
    }

    public final void h(v0 v0Var) {
        if (this.f1663y0 == null) {
            this.f1663y0 = new ArrayList();
        }
        this.f1663y0.add(v0Var);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().g(0);
    }

    public final void i(String str) {
        if (M()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + y());
        }
        if (this.V > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + y()));
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.I;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.N;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f7902d;
    }

    public final void k() {
        int iH = this.f1658w.h();
        for (int i9 = 0; i9 < iH; i9++) {
            h1 h1VarI = I(this.f1658w.g(i9));
            if (!h1VarI.shouldIgnore()) {
                h1VarI.clearOldPosition();
            }
        }
        y0 y0Var = this.f1652t;
        ArrayList arrayList = y0Var.f1962c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((h1) arrayList.get(i10)).clearOldPosition();
        }
        ArrayList arrayList2 = y0Var.f1960a;
        int size2 = arrayList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((h1) arrayList2.get(i11)).clearOldPosition();
        }
        ArrayList arrayList3 = y0Var.f1961b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i12 = 0; i12 < size3; i12++) {
                ((h1) y0Var.f1961b.get(i12)).clearOldPosition();
            }
        }
    }

    public final void l(int i9, int i10) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f1632a0;
        if (edgeEffect == null || edgeEffect.isFinished() || i9 <= 0) {
            zIsFinished = false;
        } else {
            this.f1632a0.onRelease();
            zIsFinished = this.f1632a0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f1634c0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i9 < 0) {
            this.f1634c0.onRelease();
            zIsFinished |= this.f1634c0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f1633b0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i10 > 0) {
            this.f1633b0.onRelease();
            zIsFinished |= this.f1633b0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f1635d0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i10 < 0) {
            this.f1635d0.onRelease();
            zIsFinished |= this.f1635d0.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = r2.y0.f7923a;
            r2.h0.k(this);
        }
    }

    public final void m() {
        if (!this.K || this.S) {
            int i9 = n2.g.f6682a;
            n2.f.a("RV FullInvalidate");
            o();
            n2.f.b();
            return;
        }
        if (this.f1656v.g()) {
            b bVar = this.f1656v;
            int i10 = bVar.f1701f;
            if ((i10 & 4) != 0 && (i10 & 11) == 0) {
                int i11 = n2.g.f6682a;
                n2.f.a("RV PartialInvalidate");
                d0();
                Q();
                this.f1656v.j();
                if (!this.M) {
                    int iE = this.f1658w.e();
                    int i12 = 0;
                    while (true) {
                        if (i12 < iE) {
                            h1 h1VarI = I(this.f1658w.d(i12));
                            if (h1VarI != null && !h1VarI.shouldIgnore() && h1VarI.isUpdated()) {
                                o();
                                break;
                            }
                            i12++;
                        } else {
                            this.f1656v.b();
                            break;
                        }
                    }
                }
                e0(true);
                R(true);
            } else {
                if (!bVar.g()) {
                    return;
                }
                int i13 = n2.g.f6682a;
                n2.f.a("RV FullInvalidate");
                o();
            }
            n2.f.b();
        }
    }

    public final void n(int i9, int i10) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = r2.y0.f7923a;
        setMeasuredDimension(r0.g(i9, paddingRight, r2.h0.e(this)), r0.g(i10, getPaddingBottom() + getPaddingTop(), r2.h0.d(this)));
    }

    /* JADX WARN: Code duplicated, block: B:152:0x0306  */
    /* JADX WARN: Code duplicated, block: B:174:0x0358  */
    /* JADX WARN: Code duplicated, block: B:176:0x035b  */
    /* JADX WARN: Code duplicated, block: B:182:0x0373  */
    /* JADX WARN: Code duplicated, block: B:184:0x037b  */
    /* JADX WARN: Code duplicated, block: B:187:0x0380  */
    /* JADX WARN: Code duplicated, block: B:190:0x0388  */
    /* JADX WARN: Code duplicated, block: B:193:0x038f  */
    /* JADX WARN: Code duplicated, block: B:196:0x039a A[LOOP:4: B:189:0x0386->B:196:0x039a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:202:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:205:0x03b6 A[LOOP:5: B:198:0x03a2->B:205:0x03b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:206:0x03b9 A[EDGE_INSN: B:206:0x03b9->B:207:0x03ba BREAK  A[LOOP:5: B:198:0x03a2->B:205:0x03b6]] */
    /* JADX WARN: Code duplicated, block: B:208:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:237:0x0397 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x039d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x039d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x03b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x03b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x03b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:86:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v27, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v28, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    public final void o() {
        h1 h1Var;
        h1 h1Var2;
        ?? r8;
        int i9;
        int iB;
        int i10;
        int iMin;
        h1 h1VarE;
        h1 h1VarE2;
        int i11;
        ?? r9;
        View viewFindViewById;
        View view;
        l0 l0Var;
        int i12;
        String str;
        if (this.D == null) {
            str = "No adapter attached; skipping layout";
        } else {
            if (this.E != null) {
                e1 e1Var = this.f1659w0;
                e1Var.f1737i = false;
                if (e1Var.f1732d == 1) {
                    p();
                    this.E.m0(this);
                    q();
                } else {
                    b bVar = this.f1656v;
                    if ((bVar.f1698c.isEmpty() || bVar.f1697b.isEmpty()) && this.E.f1898n == getWidth() && this.E.f1899o == getHeight()) {
                        this.E.m0(this);
                    } else {
                        this.E.m0(this);
                        q();
                    }
                }
                e1Var.a(4);
                d0();
                Q();
                e1Var.f1732d = 1;
                boolean z = e1Var.f1738j;
                Long l9 = null;
                y0 y0Var = this.f1652t;
                t1 t1Var = this.f1660x;
                if (z) {
                    int iE = this.f1658w.e() - 1;
                    while (iE >= 0) {
                        h1 h1VarI = I(this.f1658w.d(iE));
                        if (!h1VarI.shouldIgnore()) {
                            long jG = G(h1VarI);
                            this.f1636e0.getClass();
                            l0 l0Var2 = new l0();
                            l0Var2.a(h1VarI);
                            h1 h1Var3 = (h1) ((o.e) t1Var.f1921c).e(jG, l9);
                            if (h1Var3 == null || h1Var3.shouldIgnore()) {
                                t1Var.b(h1VarI, l0Var2);
                            } else {
                                s1 s1Var = (s1) ((o.k) t1Var.f1920b).getOrDefault(h1Var3, l9);
                                boolean z8 = (s1Var == null || (s1Var.f1910a & 1) == 0) ? false : true;
                                s1 s1Var2 = (s1) ((o.k) t1Var.f1920b).getOrDefault(h1VarI, l9);
                                boolean z9 = (s1Var2 == null || (s1Var2.f1910a & 1) == 0) ? false : true;
                                if (z8 && h1Var3 == h1VarI) {
                                    t1Var.b(h1VarI, l0Var2);
                                } else {
                                    l0 l0VarK = t1Var.k(h1Var3, 4);
                                    t1Var.b(h1VarI, l0Var2);
                                    l0 l0VarK2 = t1Var.k(h1VarI, 8);
                                    if (l0VarK == null) {
                                        int iE2 = this.f1658w.e();
                                        for (int i13 = 0; i13 < iE2; i13++) {
                                            h1 h1VarI2 = I(this.f1658w.d(i13));
                                            if (h1VarI2 != h1VarI && G(h1VarI2) == jG) {
                                                g0 g0Var = this.D;
                                                if (g0Var == null || !g0Var.hasStableIds()) {
                                                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + h1VarI2 + " \n View Holder 2:" + h1VarI + y());
                                                }
                                                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + h1VarI2 + " \n View Holder 2:" + h1VarI + y());
                                            }
                                        }
                                        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + h1Var3 + " cannot be found but it is necessary for " + h1VarI + y());
                                    } else {
                                        h1Var3.setIsRecyclable(false);
                                        if (z8) {
                                            f(h1Var3);
                                        }
                                        if (h1Var3 != h1VarI) {
                                            if (z9) {
                                                f(h1VarI);
                                            }
                                            h1Var3.mShadowedHolder = h1VarI;
                                            f(h1Var3);
                                            y0Var.j(h1Var3);
                                            h1VarI.setIsRecyclable(false);
                                            h1VarI.mShadowingHolder = h1Var3;
                                        }
                                        if (this.f1636e0.a(h1Var3, h1VarI, l0VarK, l0VarK2)) {
                                            T();
                                        }
                                    }
                                }
                            }
                        }
                        iE--;
                        l9 = null;
                    }
                    for (int i14 = ((o.k) t1Var.f1920b).f6805u - 1; i14 >= 0; i14--) {
                        h1 h1Var4 = (h1) ((o.k) t1Var.f1920b).h(i14);
                        s1 s1Var3 = (s1) ((o.k) t1Var.f1920b).i(i14);
                        int i15 = s1Var3.f1910a;
                        int i16 = i15 & 3;
                        n0 n0Var = this.L0;
                        if (i16 != 3) {
                            if ((i15 & 1) != 0) {
                                l0 l0Var3 = s1Var3.f1911b;
                                if (l0Var3 == null) {
                                    RecyclerView recyclerView = n0Var.f1823a;
                                    recyclerView.E.f0(h1Var4.itemView, recyclerView.f1652t);
                                } else {
                                    n0Var.g(h1Var4, l0Var3, s1Var3.f1912c);
                                }
                            } else if ((i15 & 14) == 14) {
                                n0Var.f(h1Var4, s1Var3.f1911b, s1Var3.f1912c);
                            } else if ((i15 & 12) == 12) {
                                l0 l0Var4 = s1Var3.f1911b;
                                l0 l0Var5 = s1Var3.f1912c;
                                n0Var.getClass();
                                h1Var4.setIsRecyclable(false);
                                RecyclerView recyclerView2 = n0Var.f1823a;
                                if (!recyclerView2.S) {
                                    k kVar = (k) recyclerView2.f1636e0;
                                    kVar.getClass();
                                    int i17 = l0Var4.f1802a;
                                    int i18 = l0Var5.f1802a;
                                    if (i17 == i18 && l0Var4.f1803b == l0Var5.f1803b) {
                                        kVar.c(h1Var4);
                                    } else if (kVar.g(h1Var4, i17, l0Var4.f1803b, i18, l0Var5.f1803b)) {
                                        recyclerView2.T();
                                    }
                                } else if (recyclerView2.f1636e0.a(h1Var4, h1Var4, l0Var4, l0Var5)) {
                                    recyclerView2.T();
                                }
                            } else {
                                if ((i15 & 4) != 0) {
                                    l0Var = null;
                                    n0Var.g(h1Var4, s1Var3.f1911b, null);
                                } else {
                                    l0Var = null;
                                    if ((i15 & 8) != 0) {
                                        n0Var.f(h1Var4, s1Var3.f1911b, s1Var3.f1912c);
                                    }
                                }
                                i12 = 0;
                            }
                            i12 = 0;
                            l0Var = null;
                        } else {
                            RecyclerView recyclerView3 = n0Var.f1823a;
                            recyclerView3.E.f0(h1Var4.itemView, recyclerView3.f1652t);
                            i12 = 0;
                            l0Var = null;
                        }
                        s1Var3.f1910a = i12;
                        s1Var3.f1911b = l0Var;
                        s1Var3.f1912c = l0Var;
                        s1.f1909d.b(s1Var3);
                    }
                    h1Var = null;
                } else {
                    h1Var = null;
                }
                this.E.e0(y0Var);
                e1Var.f1730b = e1Var.f1733e;
                this.S = false;
                this.T = false;
                e1Var.f1738j = false;
                e1Var.f1739k = false;
                this.E.f1890f = false;
                ArrayList arrayList = y0Var.f1961b;
                if (arrayList != null) {
                    arrayList.clear();
                }
                r0 r0Var = this.E;
                if (r0Var.f1895k) {
                    r0Var.f1894j = 0;
                    r0Var.f1895k = false;
                    y0Var.k();
                }
                this.E.Z(e1Var);
                R(true);
                e0(false);
                t1Var.d();
                int[] iArr = this.E0;
                int i19 = iArr[0];
                int i20 = iArr[1];
                C(iArr);
                if (iArr[0] != i19 || iArr[1] != i20) {
                    t(0, 0);
                }
                if (this.f1651s0 && this.D != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
                    if (isFocused()) {
                        if (e1Var.f1741m == -1) {
                            h1Var2 = h1Var;
                        } else {
                            h1Var2 = h1Var;
                        }
                        if (h1Var2 == null) {
                            if (!this.f1658w.f1719c.contains(h1Var2.itemView)) {
                                if (this.f1658w.e() <= 0) {
                                    r8 = h1Var;
                                    break;
                                }
                                i9 = e1Var.f1740l;
                                if (i9 == -1) {
                                    i9 = 0;
                                }
                                iB = e1Var.b();
                                i10 = i9;
                                while (true) {
                                    if (i10 < iB) {
                                        h1VarE2 = E(i10);
                                        if (h1VarE2 != null) {
                                            if (h1VarE2.itemView.hasFocusable()) {
                                                r8 = h1VarE2.itemView;
                                            } else {
                                                i10++;
                                            }
                                        }
                                    }
                                    iMin = Math.min(iB, i9) - 1;
                                    while (true) {
                                        if (iMin >= 0) {
                                            h1VarE = E(iMin);
                                            if (h1VarE != null) {
                                                if (h1VarE.itemView.hasFocusable()) {
                                                    r8 = h1VarE.itemView;
                                                    break;
                                                }
                                                iMin--;
                                            }
                                        }
                                        r8 = h1Var;
                                        break;
                                    }
                                }
                            } else {
                                if (this.f1658w.e() <= 0) {
                                    r8 = h1Var;
                                    break;
                                }
                                i9 = e1Var.f1740l;
                                if (i9 == -1) {
                                    i9 = 0;
                                }
                                iB = e1Var.b();
                                i10 = i9;
                                while (true) {
                                    if (i10 < iB) {
                                        h1VarE2 = E(i10);
                                        if (h1VarE2 != null) {
                                            if (h1VarE2.itemView.hasFocusable()) {
                                                r8 = h1VarE2.itemView;
                                            } else {
                                                i10++;
                                            }
                                        }
                                    }
                                    iMin = Math.min(iB, i9) - 1;
                                    while (true) {
                                        if (iMin >= 0) {
                                            h1VarE = E(iMin);
                                            if (h1VarE != null) {
                                                if (h1VarE.itemView.hasFocusable()) {
                                                    r8 = h1VarE.itemView;
                                                    break;
                                                }
                                                iMin--;
                                            }
                                        }
                                        r8 = h1Var;
                                        break;
                                    }
                                }
                            }
                        } else {
                            if (this.f1658w.e() <= 0) {
                                r8 = h1Var;
                                break;
                            }
                            i9 = e1Var.f1740l;
                            if (i9 == -1) {
                                i9 = 0;
                            }
                            iB = e1Var.b();
                            i10 = i9;
                            while (true) {
                                if (i10 < iB) {
                                    h1VarE2 = E(i10);
                                    if (h1VarE2 != null) {
                                        if (h1VarE2.itemView.hasFocusable()) {
                                            r8 = h1VarE2.itemView;
                                        } else {
                                            i10++;
                                        }
                                    }
                                }
                                iMin = Math.min(iB, i9) - 1;
                                while (true) {
                                    if (iMin >= 0) {
                                        h1VarE = E(iMin);
                                        if (h1VarE != null) {
                                            if (h1VarE.itemView.hasFocusable()) {
                                                r8 = h1VarE.itemView;
                                                break;
                                            }
                                            iMin--;
                                        }
                                    }
                                    r8 = h1Var;
                                    break;
                                }
                            }
                        }
                        if (r8 != 0) {
                            i11 = e1Var.f1742n;
                            if (i11 != -1) {
                                r8 = view;
                                r9 = r8;
                                r9 = r8;
                                r9 = r8;
                                r9 = viewFindViewById;
                            }
                            r8 = view;
                            r9 = r8;
                            r9 = r8;
                            r9 = r8;
                            r8 = view;
                            r9 = r8;
                            r9 = r8;
                            r8 = view;
                            r9 = r8;
                            r9.requestFocus();
                        }
                    } else if (this.f1658w.f1719c.contains(getFocusedChild())) {
                        if (e1Var.f1741m == -1 && this.D.hasStableIds()) {
                            long j5 = e1Var.f1741m;
                            g0 g0Var2 = this.D;
                            if (g0Var2 == null || !g0Var2.hasStableIds()) {
                                h1Var2 = h1Var;
                            } else {
                                int iH = this.f1658w.h();
                                h1Var2 = h1Var;
                                for (int i21 = 0; i21 < iH; i21++) {
                                    h1 h1VarI3 = I(this.f1658w.g(i21));
                                    if (h1VarI3 != null && !h1VarI3.isRemoved() && h1VarI3.getItemId() == j5) {
                                        if (!this.f1658w.f1719c.contains(h1VarI3.itemView)) {
                                            h1Var2 = h1VarI3;
                                            break;
                                        }
                                        h1Var2 = h1VarI3;
                                    }
                                }
                            }
                        } else {
                            h1Var2 = h1Var;
                        }
                        if (h1Var2 == null) {
                            if (this.f1658w.e() <= 0) {
                                r8 = h1Var;
                                break;
                            }
                            i9 = e1Var.f1740l;
                            if (i9 == -1) {
                                i9 = 0;
                            }
                            iB = e1Var.b();
                            i10 = i9;
                            while (true) {
                                if (i10 < iB) {
                                    h1VarE2 = E(i10);
                                    if (h1VarE2 != null) {
                                        if (h1VarE2.itemView.hasFocusable()) {
                                            r8 = h1VarE2.itemView;
                                        } else {
                                            i10++;
                                        }
                                    }
                                }
                                iMin = Math.min(iB, i9) - 1;
                                while (true) {
                                    if (iMin >= 0) {
                                        h1VarE = E(iMin);
                                        if (h1VarE != null) {
                                            if (h1VarE.itemView.hasFocusable()) {
                                                r8 = h1VarE.itemView;
                                                break;
                                            }
                                            iMin--;
                                        }
                                    }
                                    r8 = h1Var;
                                    break;
                                }
                            }
                        } else if (!this.f1658w.f1719c.contains(h1Var2.itemView) && h1Var2.itemView.hasFocusable()) {
                            view = h1Var2.itemView;
                        } else {
                            if (this.f1658w.e() <= 0) {
                                r8 = h1Var;
                                break;
                            }
                            i9 = e1Var.f1740l;
                            if (i9 == -1) {
                                i9 = 0;
                            }
                            iB = e1Var.b();
                            i10 = i9;
                            while (true) {
                                if (i10 < iB) {
                                    h1VarE2 = E(i10);
                                    if (h1VarE2 != null) {
                                        if (h1VarE2.itemView.hasFocusable()) {
                                            r8 = h1VarE2.itemView;
                                        } else {
                                            i10++;
                                        }
                                    }
                                }
                                iMin = Math.min(iB, i9) - 1;
                                while (true) {
                                    if (iMin >= 0) {
                                        h1VarE = E(iMin);
                                        if (h1VarE != null) {
                                            if (h1VarE.itemView.hasFocusable()) {
                                                r8 = h1VarE.itemView;
                                                break;
                                            }
                                            iMin--;
                                        }
                                    }
                                    r8 = h1Var;
                                    break;
                                }
                            }
                        }
                        if (r8 != 0) {
                            i11 = e1Var.f1742n;
                            if (i11 != -1 && (viewFindViewById = r8.findViewById(i11)) != null && viewFindViewById.isFocusable()) {
                                r8 = view;
                                r9 = r8;
                                r9 = r8;
                                r9 = r8;
                                r9 = viewFindViewById;
                            }
                            r8 = view;
                            r9 = r8;
                            r9 = r8;
                            r9 = r8;
                            r8 = view;
                            r9 = r8;
                            r9 = r8;
                            r8 = view;
                            r9 = r8;
                            r9.requestFocus();
                        }
                    }
                }
                r8 = view;
                e1Var.f1741m = -1L;
                e1Var.f1740l = -1;
                e1Var.f1742n = -1;
                return;
            }
            str = "No layout manager attached; skipping layout";
        }
        Log.e("RecyclerView", str);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.U = 0;
        this.I = true;
        this.K = this.K && !isLayoutRequested();
        r0 r0Var = this.E;
        if (r0Var != null) {
            r0Var.f1891g = true;
        }
        this.C0 = false;
        if (P0) {
            ThreadLocal threadLocal = t.f1913w;
            t tVar = (t) threadLocal.get();
            this.f1655u0 = tVar;
            if (tVar == null) {
                t tVar2 = new t();
                tVar2.f1915s = new ArrayList();
                tVar2.f1918v = new ArrayList();
                this.f1655u0 = tVar2;
                WeakHashMap weakHashMap = r2.y0.f7923a;
                Display displayB = r2.i0.b(this);
                if (isInEditMode() || displayB == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayB.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                t tVar3 = this.f1655u0;
                tVar3.f1917u = (long) (1.0E9f / refreshRate);
                threadLocal.set(tVar3);
            }
            this.f1655u0.f1915s.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        t tVar;
        a0 a0Var;
        super.onDetachedFromWindow();
        m0 m0Var = this.f1636e0;
        if (m0Var != null) {
            m0Var.e();
        }
        setScrollState(0);
        g1 g1Var = this.f1653t0;
        g1Var.f1762y.removeCallbacks(g1Var);
        g1Var.f1758u.abortAnimation();
        r0 r0Var = this.E;
        if (r0Var != null && (a0Var = r0Var.f1889e) != null) {
            a0Var.h();
        }
        this.I = false;
        r0 r0Var2 = this.E;
        if (r0Var2 != null) {
            r0Var2.f1891g = false;
            r0Var2.O(this);
        }
        this.J0.clear();
        removeCallbacks(this.K0);
        this.f1660x.getClass();
        while (s1.f1909d.a() != null) {
        }
        if (!P0 || (tVar = this.f1655u0) == null) {
            return;
        }
        tVar.f1915s.remove(this);
        this.f1655u0 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((o0) arrayList.get(i9)).b(canvas, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f9;
        float axisValue;
        if (this.E != null && !this.N && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f9 = this.E.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.E.d() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.E.e()) {
                    f9 = -axisValue2;
                } else if (this.E.d()) {
                    axisValue = axisValue2;
                    f9 = 0.0f;
                } else {
                    f9 = 0.0f;
                }
            } else {
                f9 = 0.0f;
            }
            if (f9 != 0.0f || axisValue != 0.0f) {
                Z((int) (axisValue * this.f1648q0), (int) (f9 * this.f1649r0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.N) {
            return false;
        }
        this.H = null;
        if (B(motionEvent)) {
            Y();
            setScrollState(0);
            return true;
        }
        r0 r0Var = this.E;
        if (r0Var == null) {
            return false;
        }
        boolean zD = r0Var.d();
        boolean zE = this.E.e();
        if (this.f1639h0 == null) {
            this.f1639h0 = VelocityTracker.obtain();
        }
        this.f1639h0.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.O) {
                this.O = false;
            }
            this.f1638g0 = motionEvent.getPointerId(0);
            int x8 = (int) (motionEvent.getX() + 0.5f);
            this.f1642k0 = x8;
            this.f1640i0 = x8;
            int y8 = (int) (motionEvent.getY() + 0.5f);
            this.f1643l0 = y8;
            this.f1641j0 = y8;
            if (this.f1637f0 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                f0(1);
            }
            int[] iArr = this.H0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i9 = zD;
            if (zE) {
                i9 = (zD ? 1 : 0) | 2;
            }
            getScrollingChildHelper().h(i9, 0);
        } else if (actionMasked == 1) {
            this.f1639h0.clear();
            f0(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f1638g0);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f1638g0 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x9 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y9 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f1637f0 != 1) {
                int i10 = x9 - this.f1640i0;
                int i11 = y9 - this.f1641j0;
                if (!zD || Math.abs(i10) <= this.f1644m0) {
                    z = false;
                } else {
                    this.f1642k0 = x9;
                    z = true;
                }
                if (zE && Math.abs(i11) > this.f1644m0) {
                    this.f1643l0 = y9;
                } else if (z) {
                }
                setScrollState(1);
            }
        } else if (actionMasked == 3) {
            Y();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.f1638g0 = motionEvent.getPointerId(actionIndex);
            int x10 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f1642k0 = x10;
            this.f1640i0 = x10;
            int y10 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f1643l0 = y10;
            this.f1641j0 = y10;
        } else if (actionMasked == 6) {
            S(motionEvent);
        }
        return this.f1637f0 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        int i13 = n2.g.f6682a;
        n2.f.a("RV OnLayout");
        o();
        n2.f.b();
        this.K = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        r0 r0Var = this.E;
        if (r0Var == null) {
            n(i9, i10);
            return;
        }
        boolean zJ = r0Var.J();
        e1 e1Var = this.f1659w0;
        if (zJ) {
            int mode = View.MeasureSpec.getMode(i9);
            int mode2 = View.MeasureSpec.getMode(i10);
            this.E.f1886b.n(i9, i10);
            if ((mode == 1073741824 && mode2 == 1073741824) || this.D == null) {
                return;
            }
            if (e1Var.f1732d == 1) {
                p();
            }
            this.E.n0(i9, i10);
            e1Var.f1737i = true;
            q();
            this.E.p0(i9, i10);
            if (this.E.s0()) {
                this.E.n0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                e1Var.f1737i = true;
                q();
                this.E.p0(i9, i10);
                return;
            }
            return;
        }
        if (this.J) {
            this.E.f1886b.n(i9, i10);
            return;
        }
        if (this.Q) {
            d0();
            Q();
            U();
            R(true);
            if (e1Var.f1739k) {
                e1Var.f1735g = true;
            } else {
                this.f1656v.c();
                e1Var.f1735g = false;
            }
            this.Q = false;
            e0(false);
        } else if (e1Var.f1739k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        g0 g0Var = this.D;
        if (g0Var != null) {
            e1Var.f1733e = g0Var.getItemCount();
        } else {
            e1Var.f1733e = 0;
        }
        d0();
        this.E.f1886b.n(i9, i10);
        e0(false);
        e1Var.f1735g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i9, Rect rect) {
        if (M()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i9, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof b1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b1 b1Var = (b1) parcelable;
        this.f1654u = b1Var;
        super.onRestoreInstanceState(b1Var.f10743s);
        r0 r0Var = this.E;
        if (r0Var == null || (parcelable2 = this.f1654u.f1703u) == null) {
            return;
        }
        r0Var.a0(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        b1 b1Var = new b1(super.onSaveInstanceState());
        b1 b1Var2 = this.f1654u;
        if (b1Var2 != null) {
            b1Var.f1703u = b1Var2.f1703u;
        } else {
            r0 r0Var = this.E;
            b1Var.f1703u = r0Var != null ? r0Var.b0() : null;
        }
        return b1Var;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        if (i9 == i11 && i10 == i12) {
            return;
        }
        this.f1635d0 = null;
        this.f1633b0 = null;
        this.f1634c0 = null;
        this.f1632a0 = null;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0248  */
    /* JADX WARN: Code duplicated, block: B:211:0x0308  */
    /* JADX WARN: Code duplicated, block: B:213:0x030c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x030e  */
    /* JADX WARN: Code duplicated, block: B:217:0x033e  */
    /* JADX WARN: Code duplicated, block: B:219:0x0360  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9 A[PHI: r0
      0x00e9: PHI (r0v56 int) = (r0v43 int), (r0v60 int) binds: [B:44:0x00d4, B:49:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RecyclerView recyclerView;
        boolean z;
        int i9;
        RecyclerView recyclerView2;
        int i10;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        RecyclerView recyclerView3;
        g1 g1Var;
        RecyclerView recyclerView4;
        Interpolator interpolator;
        z2.d dVar;
        int minFlingVelocity;
        boolean z8;
        c0 c0VarD;
        int iF;
        PointF pointFA;
        boolean z9;
        int i11 = 0;
        if (this.N || this.O) {
            return false;
        }
        u0 u0Var = this.H;
        if (u0Var != null) {
            recyclerView = this;
            q qVar = (q) u0Var;
            if (qVar.f1868v != 0) {
                if (motionEvent.getAction() == 0) {
                    boolean zE = qVar.e(motionEvent.getX(), motionEvent.getY());
                    boolean zD = qVar.d(motionEvent.getX(), motionEvent.getY());
                    if (zE || zD) {
                        if (zD) {
                            qVar.f1869w = 1;
                            qVar.f1862p = (int) motionEvent.getX();
                        } else {
                            if (zE) {
                                i9 = 2;
                                qVar.f1869w = 2;
                                qVar.f1859m = (int) motionEvent.getY();
                            }
                            qVar.g(i9);
                        }
                        i9 = 2;
                        qVar.g(i9);
                    }
                } else if (motionEvent.getAction() == 1 && qVar.f1868v == 2) {
                    qVar.f1859m = 0.0f;
                    qVar.f1862p = 0.0f;
                    qVar.g(1);
                    qVar.f1869w = 0;
                } else if (motionEvent.getAction() == 2 && qVar.f1868v == 2) {
                    qVar.h();
                    int i12 = qVar.f1869w;
                    int i13 = qVar.f1848b;
                    if (i12 == 1) {
                        float x8 = motionEvent.getX();
                        int[] iArr = qVar.f1871y;
                        iArr[0] = i13;
                        int i14 = qVar.f1863q - i13;
                        iArr[1] = i14;
                        float fMax = Math.max(i13, Math.min(i14, x8));
                        if (Math.abs(qVar.f1861o - fMax) >= 2.0f) {
                            int iF2 = q.f(qVar.f1862p, fMax, iArr, qVar.f1865s.computeHorizontalScrollRange(), qVar.f1865s.computeHorizontalScrollOffset(), qVar.f1863q);
                            if (iF2 != 0) {
                                qVar.f1865s.scrollBy(iF2, 0);
                            }
                            qVar.f1862p = fMax;
                        }
                    }
                    if (qVar.f1869w == 2) {
                        float y8 = motionEvent.getY();
                        int[] iArr2 = qVar.f1870x;
                        iArr2[0] = i13;
                        int i15 = qVar.f1864r - i13;
                        iArr2[1] = i15;
                        float fMax2 = Math.max(i13, Math.min(i15, y8));
                        if (Math.abs(qVar.f1858l - fMax2) >= 2.0f) {
                            int iF3 = q.f(qVar.f1859m, fMax2, iArr2, qVar.f1865s.computeVerticalScrollRange(), qVar.f1865s.computeVerticalScrollOffset(), qVar.f1864r);
                            if (iF3 != 0) {
                                qVar.f1865s.scrollBy(0, iF3);
                            }
                            qVar.f1859m = fMax2;
                        }
                    }
                }
            }
            int action = motionEvent.getAction();
            z = true;
            if (action == 3 || action == 1) {
                recyclerView.H = null;
            }
        } else {
            if (motionEvent.getAction() == 0 || !B(motionEvent)) {
                r0 r0Var = this.E;
                if (r0Var == null) {
                    return false;
                }
                boolean zD2 = r0Var.d();
                boolean zE2 = this.E.e();
                if (this.f1639h0 == null) {
                    this.f1639h0 = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr3 = this.H0;
                if (actionMasked == 0) {
                    iArr3[1] = 0;
                    iArr3[0] = 0;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(iArr3[0], iArr3[1]);
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int iFindPointerIndex = motionEvent.findPointerIndex(this.f1638g0);
                            if (iFindPointerIndex < 0) {
                                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f1638g0 + " not found. Did any MotionEvents get skipped?");
                                return false;
                            }
                            int x9 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                            int y9 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                            int iMax = this.f1642k0 - x9;
                            int iMax2 = this.f1643l0 - y9;
                            if (this.f1637f0 != 1) {
                                if (zD2) {
                                    int i16 = this.f1644m0;
                                    iMax = iMax > 0 ? Math.max(0, iMax - i16) : Math.min(0, iMax + i16);
                                    if (iMax != 0) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                } else {
                                    z9 = false;
                                }
                                if (zE2) {
                                    int i17 = this.f1644m0;
                                    iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - i17) : Math.min(0, iMax2 + i17);
                                    if (iMax2 != 0) {
                                        z9 = true;
                                    }
                                }
                                if (z9) {
                                    setScrollState(1);
                                }
                            }
                            int i18 = iMax;
                            int i19 = iMax2;
                            if (this.f1637f0 == 1) {
                                int[] iArr4 = this.I0;
                                iArr4[0] = 0;
                                iArr4[1] = 0;
                                boolean zR = r(zD2 ? i18 : 0, zE2 ? i19 : 0, 0, iArr4, this.G0);
                                int[] iArr5 = this.G0;
                                if (zR) {
                                    i18 -= iArr4[0];
                                    i19 -= iArr4[1];
                                    iArr3[0] = iArr3[0] + iArr5[0];
                                    iArr3[1] = iArr3[1] + iArr5[1];
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                int i20 = i18;
                                int i21 = i19;
                                this.f1642k0 = x9 - iArr5[0];
                                this.f1643l0 = y9 - iArr5[1];
                                if (Z(zD2 ? i20 : 0, zE2 ? i21 : 0, motionEvent)) {
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                t tVar = this.f1655u0;
                                if (tVar != null && (i20 != 0 || i21 != 0)) {
                                    tVar.a(this, i20, i21);
                                }
                            }
                        } else if (actionMasked == 3) {
                            Y();
                            setScrollState(0);
                        } else if (actionMasked == 5) {
                            this.f1638g0 = motionEvent.getPointerId(actionIndex);
                            int x10 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.f1642k0 = x10;
                            this.f1640i0 = x10;
                            int y10 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.f1643l0 = y10;
                            this.f1641j0 = y10;
                        } else if (actionMasked == 6) {
                            S(motionEvent);
                        }
                        recyclerView2 = this;
                    } else {
                        this.f1639h0.addMovement(motionEventObtain);
                        VelocityTracker velocityTracker = this.f1639h0;
                        int i22 = this.f1647p0;
                        velocityTracker.computeCurrentVelocity(1000, i22);
                        float f9 = zD2 ? -this.f1639h0.getXVelocity(this.f1638g0) : 0.0f;
                        float f10 = zE2 ? -this.f1639h0.getYVelocity(this.f1638g0) : 0.0f;
                        if (f9 == 0.0f && f10 == 0.0f) {
                            recyclerView3 = this;
                            motionEvent3 = motionEventObtain;
                            recyclerView3.setScrollState(0);
                        } else {
                            int i23 = (int) f9;
                            int i24 = (int) f10;
                            r0 r0Var2 = this.E;
                            if (r0Var2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.N) {
                                int iD = r0Var2.d();
                                boolean zE3 = this.E.e();
                                int i25 = this.f1646o0;
                                if (iD == 0 || Math.abs(i23) < i25) {
                                    i23 = 0;
                                }
                                if (!zE3 || Math.abs(i24) < i25) {
                                    i24 = 0;
                                }
                                if (i23 != 0 || i24 != 0) {
                                    float f11 = i23;
                                    float f12 = i24;
                                    if (!dispatchNestedPreFling(f11, f12)) {
                                        boolean z10 = iD != 0 || zE3;
                                        dispatchNestedFling(f11, f12, z10);
                                        t0 t0Var = this.f1645n0;
                                        if (t0Var != null) {
                                            e0 e0Var = (e0) t0Var;
                                            r0 layoutManager = e0Var.f1725a.getLayoutManager();
                                            if (layoutManager == 0 || e0Var.f1725a.getAdapter() == null || ((Math.abs(i24) <= (minFlingVelocity = e0Var.f1725a.getMinFlingVelocity()) && Math.abs(i23) <= minFlingVelocity) || !((z8 = layoutManager instanceof d1)))) {
                                                motionEvent3 = motionEventObtain;
                                                if (z10) {
                                                    if (zE3) {
                                                        iD = (iD == true ? 1 : 0) | 2;
                                                    }
                                                    getScrollingChildHelper().h(iD, 1);
                                                    int i26 = -i22;
                                                    int iMax3 = Math.max(i26, Math.min(i23, i22));
                                                    int iMax4 = Math.max(i26, Math.min(i24, i22));
                                                    g1Var = this.f1653t0;
                                                    recyclerView4 = g1Var.f1762y;
                                                    recyclerView4.setScrollState(2);
                                                    g1Var.f1757t = 0;
                                                    g1Var.f1756s = 0;
                                                    interpolator = g1Var.f1759v;
                                                    dVar = R0;
                                                    if (interpolator != dVar) {
                                                        g1Var.f1759v = dVar;
                                                        g1Var.f1758u = new OverScroller(recyclerView4.getContext(), dVar);
                                                    }
                                                    g1Var.f1758u.fling(0, 0, iMax3, iMax4, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                    g1Var.a();
                                                } else {
                                                    recyclerView3 = this;
                                                }
                                            } else {
                                                d0 d0Var = !z8 ? null : new d0(e0Var, e0Var.f1725a.getContext(), i11);
                                                if (d0Var == null) {
                                                    motionEvent3 = motionEventObtain;
                                                } else {
                                                    int iZ = layoutManager.z();
                                                    if (iZ != 0) {
                                                        if (layoutManager.e()) {
                                                            c0VarD = e0Var.e(layoutManager);
                                                        } else {
                                                            c0VarD = layoutManager.d() ? e0Var.d(layoutManager) : null;
                                                        }
                                                        if (c0VarD == null) {
                                                            motionEvent3 = motionEventObtain;
                                                        } else {
                                                            int iV = layoutManager.v();
                                                            motionEvent3 = motionEventObtain;
                                                            int i27 = 0;
                                                            int i28 = Integer.MIN_VALUE;
                                                            int i29 = Integer.MAX_VALUE;
                                                            View view = null;
                                                            View view2 = null;
                                                            while (i27 < iV) {
                                                                int i30 = iV;
                                                                View viewU = layoutManager.u(i27);
                                                                if (viewU != null) {
                                                                    int iB = e0.b(viewU, c0VarD);
                                                                    if (iB <= 0 && iB > i28) {
                                                                        i28 = iB;
                                                                        view2 = viewU;
                                                                    }
                                                                    if (iB >= 0 && iB < i29) {
                                                                        i29 = iB;
                                                                        view = viewU;
                                                                    }
                                                                }
                                                                i27++;
                                                                iV = i30;
                                                            }
                                                            boolean z11 = !layoutManager.d() ? i24 <= 0 : i23 <= 0;
                                                            if (z11 && view != null) {
                                                                iF = r0.F(view);
                                                            } else if (z11 || view2 == null) {
                                                                if (z11) {
                                                                    view = view2;
                                                                }
                                                                if (view != null) {
                                                                    int iF4 = ((z8 && (pointFA = ((d1) layoutManager).a(layoutManager.z() - 1)) != null && ((pointFA.x > 0.0f ? 1 : (pointFA.x == 0.0f ? 0 : -1)) < 0 || (pointFA.y > 0.0f ? 1 : (pointFA.y == 0.0f ? 0 : -1)) < 0)) == z11 ? -1 : 1) + r0.F(view);
                                                                    if (iF4 >= 0 && iF4 < iZ) {
                                                                        iF = iF4;
                                                                    }
                                                                }
                                                            } else {
                                                                iF = r0.F(view2);
                                                            }
                                                        }
                                                        iF = -1;
                                                    } else {
                                                        motionEvent3 = motionEventObtain;
                                                        iF = -1;
                                                    }
                                                    if (iF != -1) {
                                                        d0Var.f1679a = iF;
                                                        layoutManager.v0(d0Var);
                                                    }
                                                }
                                                if (z10) {
                                                    if (zE3) {
                                                        iD = (iD == true ? 1 : 0) | 2;
                                                    }
                                                    getScrollingChildHelper().h(iD, 1);
                                                    int i210 = -i22;
                                                    int iMax5 = Math.max(i210, Math.min(i23, i22));
                                                    int iMax6 = Math.max(i210, Math.min(i24, i22));
                                                    g1Var = this.f1653t0;
                                                    recyclerView4 = g1Var.f1762y;
                                                    recyclerView4.setScrollState(2);
                                                    g1Var.f1757t = 0;
                                                    g1Var.f1756s = 0;
                                                    interpolator = g1Var.f1759v;
                                                    dVar = R0;
                                                    if (interpolator != dVar) {
                                                        g1Var.f1759v = dVar;
                                                        g1Var.f1758u = new OverScroller(recyclerView4.getContext(), dVar);
                                                    }
                                                    g1Var.f1758u.fling(0, 0, iMax5, iMax6, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                    g1Var.a();
                                                } else {
                                                    recyclerView3 = this;
                                                }
                                            }
                                        } else {
                                            motionEvent3 = motionEventObtain;
                                            if (z10) {
                                                if (zE3) {
                                                    iD = (iD == true ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().h(iD, 1);
                                                int i211 = -i22;
                                                int iMax7 = Math.max(i211, Math.min(i23, i22));
                                                int iMax8 = Math.max(i211, Math.min(i24, i22));
                                                g1Var = this.f1653t0;
                                                recyclerView4 = g1Var.f1762y;
                                                recyclerView4.setScrollState(2);
                                                g1Var.f1757t = 0;
                                                g1Var.f1756s = 0;
                                                interpolator = g1Var.f1759v;
                                                dVar = R0;
                                                if (interpolator != dVar) {
                                                    g1Var.f1759v = dVar;
                                                    g1Var.f1758u = new OverScroller(recyclerView4.getContext(), dVar);
                                                }
                                                g1Var.f1758u.fling(0, 0, iMax7, iMax8, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                g1Var.a();
                                            } else {
                                                recyclerView3 = this;
                                            }
                                        }
                                    }
                                    recyclerView3.setScrollState(0);
                                }
                            }
                            recyclerView3 = this;
                            motionEvent3 = motionEventObtain;
                            recyclerView3.setScrollState(0);
                        }
                        Y();
                        motionEvent2 = motionEvent3;
                    }
                    motionEvent2.recycle();
                    return true;
                }
                recyclerView2 = this;
                recyclerView2.f1638g0 = motionEvent.getPointerId(0);
                int x11 = (int) (motionEvent.getX() + 0.5f);
                recyclerView2.f1642k0 = x11;
                recyclerView2.f1640i0 = x11;
                int y11 = (int) (motionEvent.getY() + 0.5f);
                recyclerView2.f1643l0 = y11;
                recyclerView2.f1641j0 = y11;
                if (zE2) {
                    i10 = zD2;
                    i10 = (zD2 ? 1 : 0) | 2;
                }
                i10 = zD2;
                getScrollingChildHelper().h(i10, 0);
                motionEvent2 = motionEventObtain;
                recyclerView2.f1639h0.addMovement(motionEvent2);
                motionEvent2.recycle();
                return true;
            }
            recyclerView = this;
            z = true;
        }
        Y();
        recyclerView.setScrollState(0);
        return z;
    }

    public final void p() {
        View viewA;
        int id;
        s1 s1Var;
        e1 e1Var = this.f1659w0;
        e1Var.a(1);
        z(e1Var);
        e1Var.f1737i = false;
        d0();
        t1 t1Var = this.f1660x;
        t1Var.d();
        Q();
        U();
        View focusedChild = (this.f1651s0 && hasFocus() && this.D != null) ? getFocusedChild() : null;
        h1 h1VarH = (focusedChild == null || (viewA = A(focusedChild)) == null) ? null : H(viewA);
        if (h1VarH == null) {
            e1Var.f1741m = -1L;
            e1Var.f1740l = -1;
            e1Var.f1742n = -1;
        } else {
            e1Var.f1741m = this.D.hasStableIds() ? h1VarH.getItemId() : -1L;
            e1Var.f1740l = this.S ? -1 : h1VarH.isRemoved() ? h1VarH.mOldPosition : h1VarH.getAdapterPosition();
            View focusedChild2 = h1VarH.itemView;
            loop3: while (true) {
                id = focusedChild2.getId();
                while (true) {
                    if (focusedChild2.isFocused() || !(focusedChild2 instanceof ViewGroup) || !focusedChild2.hasFocus()) {
                        break loop3;
                    }
                    focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                    if (focusedChild2.getId() != -1) {
                    }
                }
            }
            e1Var.f1742n = id;
        }
        e1Var.f1736h = e1Var.f1738j && this.A0;
        this.A0 = false;
        this.f1664z0 = false;
        e1Var.f1735g = e1Var.f1739k;
        e1Var.f1733e = this.D.getItemCount();
        C(this.E0);
        if (e1Var.f1738j) {
            int iE = this.f1658w.e();
            for (int i9 = 0; i9 < iE; i9++) {
                h1 h1VarI = I(this.f1658w.d(i9));
                if (!h1VarI.shouldIgnore() && (!h1VarI.isInvalid() || this.D.hasStableIds())) {
                    m0 m0Var = this.f1636e0;
                    m0.b(h1VarI);
                    h1VarI.getUnmodifiedPayloads();
                    m0Var.getClass();
                    l0 l0Var = new l0();
                    l0Var.a(h1VarI);
                    t1Var.c(h1VarI, l0Var);
                    if (e1Var.f1736h && h1VarI.isUpdated() && !h1VarI.isRemoved() && !h1VarI.shouldIgnore() && !h1VarI.isInvalid()) {
                        ((o.e) t1Var.f1921c).f(G(h1VarI), h1VarI);
                    }
                }
            }
        }
        if (e1Var.f1739k) {
            int iH = this.f1658w.h();
            for (int i10 = 0; i10 < iH; i10++) {
                h1 h1VarI2 = I(this.f1658w.g(i10));
                if (!h1VarI2.shouldIgnore()) {
                    h1VarI2.saveOldPosition();
                }
            }
            boolean z = e1Var.f1734f;
            e1Var.f1734f = false;
            this.E.Y(this.f1652t, e1Var);
            e1Var.f1734f = z;
            for (int i11 = 0; i11 < this.f1658w.e(); i11++) {
                h1 h1VarI3 = I(this.f1658w.d(i11));
                if (!h1VarI3.shouldIgnore() && ((s1Var = (s1) ((o.k) t1Var.f1920b).getOrDefault(h1VarI3, null)) == null || (s1Var.f1910a & 4) == 0)) {
                    m0.b(h1VarI3);
                    boolean zHasAnyOfTheFlags = h1VarI3.hasAnyOfTheFlags(8192);
                    m0 m0Var2 = this.f1636e0;
                    h1VarI3.getUnmodifiedPayloads();
                    m0Var2.getClass();
                    l0 l0Var2 = new l0();
                    l0Var2.a(h1VarI3);
                    if (zHasAnyOfTheFlags) {
                        W(h1VarI3, l0Var2);
                    } else {
                        s1 s1VarA = (s1) ((o.k) t1Var.f1920b).getOrDefault(h1VarI3, null);
                        if (s1VarA == null) {
                            s1VarA = s1.a();
                            ((o.k) t1Var.f1920b).put(h1VarI3, s1VarA);
                        }
                        s1VarA.f1910a |= 2;
                        s1VarA.f1911b = l0Var2;
                    }
                }
            }
        }
        k();
        R(true);
        e0(false);
        e1Var.f1732d = 2;
    }

    public final void q() {
        d0();
        Q();
        e1 e1Var = this.f1659w0;
        e1Var.a(6);
        this.f1656v.c();
        e1Var.f1733e = this.D.getItemCount();
        e1Var.f1731c = 0;
        e1Var.f1735g = false;
        this.E.Y(this.f1652t, e1Var);
        e1Var.f1734f = false;
        this.f1654u = null;
        e1Var.f1738j = e1Var.f1738j && this.f1636e0 != null;
        e1Var.f1732d = 4;
        R(true);
        e0(false);
    }

    public final boolean r(int i9, int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i9, i10, i11, iArr, iArr2);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        h1 h1VarI = I(view);
        if (h1VarI != null) {
            if (h1VarI.isTmpDetached()) {
                h1VarI.clearTmpDetachFlag();
            } else if (!h1VarI.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + h1VarI + y());
            }
        }
        view.clearAnimation();
        h1 h1VarI2 = I(view);
        g0 g0Var = this.D;
        if (g0Var != null && h1VarI2 != null) {
            g0Var.onViewDetachedFromWindow(h1VarI2);
        }
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        a0 a0Var = this.E.f1889e;
        if ((a0Var == null || !a0Var.f1683e) && !M() && view2 != null) {
            X(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.E.h0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((u0) arrayList.get(i9)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.L != 0 || this.N) {
            this.M = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s(int i9, int i10, int i11, int i12, int[] iArr, int i13, int[] iArr2) {
        getScrollingChildHelper().e(i9, i10, i11, i12, iArr, i13, iArr2);
    }

    @Override // android.view.View
    public final void scrollBy(int i9, int i10) {
        r0 r0Var = this.E;
        if (r0Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.N) {
            return;
        }
        boolean zD = r0Var.d();
        boolean zE = this.E.e();
        if (zD || zE) {
            if (!zD) {
                i9 = 0;
            }
            if (!zE) {
                i10 = 0;
            }
            Z(i9, i10, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i9, int i10) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!M()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int iA = accessibilityEvent != null ? s2.b.a(accessibilityEvent) : 0;
            this.P |= iA != 0 ? iA : 0;
        }
    }

    public void setAccessibilityDelegateCompat(j1 j1Var) {
        this.D0 = j1Var;
        r2.y0.p(this, j1Var);
    }

    public void setAdapter(g0 g0Var) {
        setLayoutFrozen(false);
        g0 g0Var2 = this.D;
        a1 a1Var = this.f1650s;
        if (g0Var2 != null) {
            g0Var2.unregisterAdapterDataObserver(a1Var);
            this.D.onDetachedFromRecyclerView(this);
        }
        m0 m0Var = this.f1636e0;
        if (m0Var != null) {
            m0Var.e();
        }
        r0 r0Var = this.E;
        y0 y0Var = this.f1652t;
        if (r0Var != null) {
            r0Var.d0(y0Var);
            this.E.e0(y0Var);
        }
        y0Var.f1960a.clear();
        y0Var.d();
        b bVar = this.f1656v;
        bVar.l(bVar.f1697b);
        bVar.l(bVar.f1698c);
        bVar.f1701f = 0;
        g0 g0Var3 = this.D;
        this.D = g0Var;
        if (g0Var != null) {
            g0Var.registerAdapterDataObserver(a1Var);
            g0Var.onAttachedToRecyclerView(this);
        }
        g0 g0Var4 = this.D;
        y0Var.f1960a.clear();
        y0Var.d();
        x0 x0VarC = y0Var.c();
        if (g0Var3 != null) {
            x0VarC.f1947b--;
        }
        if (x0VarC.f1947b == 0) {
            int i9 = 0;
            while (true) {
                SparseArray sparseArray = x0VarC.f1946a;
                if (i9 >= sparseArray.size()) {
                    break;
                }
                ((w0) sparseArray.valueAt(i9)).f1938a.clear();
                i9++;
            }
        }
        if (g0Var4 != null) {
            x0VarC.f1947b++;
        }
        this.f1659w0.f1734f = true;
        V(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(j0 j0Var) {
        if (j0Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.f1662y) {
            this.f1635d0 = null;
            this.f1633b0 = null;
            this.f1634c0 = null;
            this.f1632a0 = null;
        }
        this.f1662y = z;
        super.setClipToPadding(z);
        if (this.K) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(k0 k0Var) {
        k0Var.getClass();
        this.W = k0Var;
        this.f1635d0 = null;
        this.f1633b0 = null;
        this.f1634c0 = null;
        this.f1632a0 = null;
    }

    public void setHasFixedSize(boolean z) {
        this.J = z;
    }

    public void setItemAnimator(m0 m0Var) {
        m0 m0Var2 = this.f1636e0;
        if (m0Var2 != null) {
            m0Var2.e();
            this.f1636e0.f1815a = null;
        }
        this.f1636e0 = m0Var;
        if (m0Var != null) {
            m0Var.f1815a = this.B0;
        }
    }

    public void setItemViewCacheSize(int i9) {
        y0 y0Var = this.f1652t;
        y0Var.f1964e = i9;
        y0Var.k();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(r0 r0Var) {
        n0 n0Var;
        a0 a0Var;
        if (r0Var == this.E) {
            return;
        }
        setScrollState(0);
        g1 g1Var = this.f1653t0;
        g1Var.f1762y.removeCallbacks(g1Var);
        g1Var.f1758u.abortAnimation();
        r0 r0Var2 = this.E;
        if (r0Var2 != null && (a0Var = r0Var2.f1889e) != null) {
            a0Var.h();
        }
        r0 r0Var3 = this.E;
        y0 y0Var = this.f1652t;
        if (r0Var3 != null) {
            m0 m0Var = this.f1636e0;
            if (m0Var != null) {
                m0Var.e();
            }
            this.E.d0(y0Var);
            this.E.e0(y0Var);
            y0Var.f1960a.clear();
            y0Var.d();
            if (this.I) {
                r0 r0Var4 = this.E;
                r0Var4.f1891g = false;
                r0Var4.O(this);
            }
            this.E.q0(null);
            this.E = null;
        } else {
            y0Var.f1960a.clear();
            y0Var.d();
        }
        d dVar = this.f1658w;
        dVar.f1718b.g();
        ArrayList arrayList = dVar.f1719c;
        int size = arrayList.size() - 1;
        while (true) {
            n0Var = dVar.f1717a;
            if (size < 0) {
                break;
            }
            View view = (View) arrayList.get(size);
            n0Var.getClass();
            h1 h1VarI = I(view);
            if (h1VarI != null) {
                h1VarI.onLeftHiddenState(n0Var.f1823a);
            }
            arrayList.remove(size);
            size--;
        }
        RecyclerView recyclerView = n0Var.f1823a;
        int childCount = recyclerView.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = recyclerView.getChildAt(i9);
            h1 h1VarI2 = I(childAt);
            g0 g0Var = recyclerView.D;
            if (g0Var != null && h1VarI2 != null) {
                g0Var.onViewDetachedFromWindow(h1VarI2);
            }
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.E = r0Var;
        if (r0Var != null) {
            if (r0Var.f1886b != null) {
                throw new IllegalArgumentException("LayoutManager " + r0Var + " is already attached to a RecyclerView:" + r0Var.f1886b.y());
            }
            r0Var.q0(this);
            if (this.I) {
                this.E.f1891g = true;
            }
        }
        y0Var.k();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        r2.u scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f7902d) {
            WeakHashMap weakHashMap = r2.y0.f7923a;
            r2.n0.z(scrollingChildHelper.f7901c);
        }
        scrollingChildHelper.f7902d = z;
    }

    public void setOnFlingListener(t0 t0Var) {
        this.f1645n0 = t0Var;
    }

    @Deprecated
    public void setOnScrollListener(v0 v0Var) {
        this.f1661x0 = v0Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.f1651s0 = z;
    }

    public void setRecycledViewPool(x0 x0Var) {
        y0 y0Var = this.f1652t;
        x0 x0Var2 = y0Var.f1966g;
        if (x0Var2 != null) {
            x0Var2.f1947b--;
        }
        y0Var.f1966g = x0Var;
        if (x0Var == null || y0Var.f1967h.getAdapter() == null) {
            return;
        }
        y0Var.f1966g.f1947b++;
    }

    public void setRecyclerListener(z0 z0Var) {
    }

    public void setScrollState(int i9) {
        a0 a0Var;
        if (i9 == this.f1637f0) {
            return;
        }
        this.f1637f0 = i9;
        if (i9 != 2) {
            g1 g1Var = this.f1653t0;
            g1Var.f1762y.removeCallbacks(g1Var);
            g1Var.f1758u.abortAnimation();
            r0 r0Var = this.E;
            if (r0Var != null && (a0Var = r0Var.f1889e) != null) {
                a0Var.h();
            }
        }
        r0 r0Var2 = this.E;
        if (r0Var2 != null) {
            r0Var2.c0(i9);
        }
        v0 v0Var = this.f1661x0;
        if (v0Var != null) {
            v0Var.a(this, i9);
        }
        ArrayList arrayList = this.f1663y0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((v0) this.f1663y0.get(size)).a(this, i9);
            }
        }
    }

    public void setScrollingTouchSlop(int i9) {
        int scaledTouchSlop;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i9 == 0) {
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else if (i9 != 1) {
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i9 + "; using default value");
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else {
            scaledTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        }
        this.f1644m0 = scaledTouchSlop;
    }

    public void setViewCacheExtension(f1 f1Var) {
        this.f1652t.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i9) {
        return getScrollingChildHelper().h(i9, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().i(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        a0 a0Var;
        if (z != this.N) {
            i("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.N = false;
                if (this.M && this.E != null && this.D != null) {
                    requestLayout();
                }
                this.M = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.N = true;
            this.O = true;
            setScrollState(0);
            g1 g1Var = this.f1653t0;
            g1Var.f1762y.removeCallbacks(g1Var);
            g1Var.f1758u.abortAnimation();
            r0 r0Var = this.E;
            if (r0Var == null || (a0Var = r0Var.f1889e) == null) {
                return;
            }
            a0Var.h();
        }
    }

    public final void t(int i9, int i10) {
        this.V++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i9, scrollY - i10);
        v0 v0Var = this.f1661x0;
        if (v0Var != null) {
            v0Var.b(this, i9, i10);
        }
        ArrayList arrayList = this.f1663y0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((v0) this.f1663y0.get(size)).b(this, i9, i10);
            }
        }
        this.V--;
    }

    public final void u() {
        int measuredWidth;
        int measuredHeight;
        if (this.f1635d0 != null) {
            return;
        }
        this.W.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f1635d0 = edgeEffect;
        if (this.f1662y) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffect.setSize(measuredWidth, measuredHeight);
    }

    public final void v() {
        int measuredHeight;
        int measuredWidth;
        if (this.f1632a0 != null) {
            return;
        }
        this.W.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f1632a0 = edgeEffect;
        if (this.f1662y) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffect.setSize(measuredHeight, measuredWidth);
    }

    public final void w() {
        int measuredHeight;
        int measuredWidth;
        if (this.f1634c0 != null) {
            return;
        }
        this.W.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f1634c0 = edgeEffect;
        if (this.f1662y) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffect.setSize(measuredHeight, measuredWidth);
    }

    public final void x() {
        int measuredWidth;
        int measuredHeight;
        if (this.f1633b0 != null) {
            return;
        }
        this.W.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f1633b0 = edgeEffect;
        if (this.f1662y) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffect.setSize(measuredWidth, measuredHeight);
    }

    public final String y() {
        return " " + super.toString() + ", adapter:" + this.D + ", layout:" + this.E + ", context:" + getContext();
    }

    public final void z(e1 e1Var) {
        if (getScrollState() != 2) {
            e1Var.getClass();
            return;
        }
        OverScroller overScroller = this.f1653t0.f1758u;
        overScroller.getFinalX();
        overScroller.getCurrX();
        e1Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    /* JADX WARN: Code duplicated, block: B:59:0x02bd A[Catch: ClassCastException -> 0x02c6, IllegalAccessException -> 0x02c9, InstantiationException -> 0x02cc, InvocationTargetException -> 0x02cf, ClassNotFoundException -> 0x02d2, TryCatch #5 {ClassCastException -> 0x02c6, ClassNotFoundException -> 0x02d2, IllegalAccessException -> 0x02c9, InstantiationException -> 0x02cc, InvocationTargetException -> 0x02cf, blocks: (B:57:0x02b7, B:59:0x02bd, B:71:0x02d9, B:72:0x02e3, B:74:0x02ee, B:82:0x030c, B:80:0x0305, B:84:0x031b, B:85:0x033b, B:70:0x02d5), top: B:108:0x02b7 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x02d5 A[Catch: ClassCastException -> 0x02c6, IllegalAccessException -> 0x02c9, InstantiationException -> 0x02cc, InvocationTargetException -> 0x02cf, ClassNotFoundException -> 0x02d2, TryCatch #5 {ClassCastException -> 0x02c6, ClassNotFoundException -> 0x02d2, IllegalAccessException -> 0x02c9, InstantiationException -> 0x02cc, InvocationTargetException -> 0x02cf, blocks: (B:57:0x02b7, B:59:0x02bd, B:71:0x02d9, B:72:0x02e3, B:74:0x02ee, B:82:0x030c, B:80:0x0305, B:84:0x031b, B:85:0x033b, B:70:0x02d5), top: B:108:0x02b7 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x03ce  */
    public RecyclerView(Context context, AttributeSet attributeSet, int i9) {
        float fA;
        int i10;
        char c9;
        boolean z;
        StringBuilder sb;
        ClassLoader classLoader;
        Class<? extends U> clsAsSubclass;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, i9);
        this.f1650s = new a1(this);
        this.f1652t = new y0(this);
        this.f1660x = new t1(0);
        this.z = new f0(this, 0);
        this.A = new Rect();
        this.B = new Rect();
        this.C = new RectF();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.L = 0;
        this.S = false;
        this.T = false;
        this.U = 0;
        this.V = 0;
        this.W = new k0();
        k kVar = new k();
        kVar.f1815a = null;
        kVar.f1816b = new ArrayList();
        kVar.f1817c = 120L;
        kVar.f1818d = 120L;
        kVar.f1819e = 250L;
        kVar.f1820f = 250L;
        int i11 = 1;
        kVar.f1784g = true;
        kVar.f1785h = new ArrayList();
        kVar.f1786i = new ArrayList();
        kVar.f1787j = new ArrayList();
        kVar.f1788k = new ArrayList();
        kVar.f1789l = new ArrayList();
        kVar.f1790m = new ArrayList();
        kVar.f1791n = new ArrayList();
        kVar.f1792o = new ArrayList();
        kVar.f1793p = new ArrayList();
        kVar.f1794q = new ArrayList();
        kVar.f1795r = new ArrayList();
        this.f1636e0 = kVar;
        this.f1637f0 = 0;
        this.f1638g0 = -1;
        this.f1648q0 = Float.MIN_VALUE;
        this.f1649r0 = Float.MIN_VALUE;
        this.f1651s0 = true;
        this.f1653t0 = new g1(this);
        this.f1657v0 = P0 ? new r() : null;
        e1 e1Var = new e1();
        e1Var.f1729a = -1;
        e1Var.f1730b = 0;
        e1Var.f1731c = 0;
        e1Var.f1732d = 1;
        e1Var.f1733e = 0;
        e1Var.f1734f = false;
        e1Var.f1735g = false;
        e1Var.f1736h = false;
        e1Var.f1737i = false;
        e1Var.f1738j = false;
        e1Var.f1739k = false;
        this.f1659w0 = e1Var;
        this.f1664z0 = false;
        this.A0 = false;
        n0 n0Var = new n0(this);
        this.B0 = n0Var;
        this.C0 = false;
        this.E0 = new int[2];
        this.G0 = new int[2];
        this.H0 = new int[2];
        this.I0 = new int[2];
        this.J0 = new ArrayList();
        this.K0 = new f0(this, i11);
        this.L0 = new n0(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f1644m0 = viewConfiguration.getScaledTouchSlop();
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 26) {
            Method method = r2.b1.f7827a;
            fA = r2.z0.a(viewConfiguration);
        } else {
            fA = r2.b1.a(viewConfiguration, context);
        }
        this.f1648q0 = fA;
        this.f1649r0 = i12 >= 26 ? r2.z0.b(viewConfiguration) : r2.b1.a(viewConfiguration, context);
        this.f1646o0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1647p0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f1636e0.f1815a = n0Var;
        this.f1656v = new b(new n0(this));
        this.f1658w = new d(new n0(this));
        WeakHashMap weakHashMap = r2.y0.f7923a;
        if ((i12 < 26 || r2.p0.b(this) == 0) && i12 >= 26) {
            r2.p0.l(this, 8);
        }
        if (r2.h0.c(this) == 0) {
            r2.h0.s(this, 1);
        }
        this.R = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new j1(this));
        int[] iArr = s3.a.f8470a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i9, 0);
        if (i12 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i9, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f1662y = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + y());
            }
            Resources resources = getContext().getResources();
            i10 = 4;
            c9 = 2;
            new q(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.nezukosamp.game.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.nezukosamp.game.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.nezukosamp.game.R.dimen.fastscroll_margin));
        } else {
            i10 = 4;
            c9 = 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (strTrim.isEmpty()) {
                z = true;
            } else {
                try {
                    try {
                        try {
                            if (strTrim.charAt(0) == '.') {
                                sb = new StringBuilder();
                                sb.append(context.getPackageName());
                            } else {
                                if (!strTrim.contains(".")) {
                                    sb = new StringBuilder();
                                    sb.append(RecyclerView.class.getPackage().getName());
                                    sb.append('.');
                                }
                                if (isInEditMode()) {
                                    classLoader = getClass().getClassLoader();
                                } else {
                                    classLoader = context.getClassLoader();
                                }
                                clsAsSubclass = Class.forName(strTrim, false, classLoader).asSubclass(r0.class);
                                constructor = clsAsSubclass.getConstructor(Q0);
                                Object[] objArr2 = new Object[i10];
                                objArr2[0] = context;
                                z = true;
                                objArr2[1] = attributeSet;
                                objArr2[c9] = Integer.valueOf(i9);
                                objArr2[3] = 0;
                                objArr = objArr2;
                                constructor.setAccessible(z);
                                setLayoutManager((r0) constructor.newInstance(objArr));
                            }
                            objArr2[1] = attributeSet;
                            objArr2[c9] = Integer.valueOf(i9);
                            objArr2[3] = 0;
                            objArr = objArr2;
                        } catch (NoSuchMethodException e9) {
                            e = e9;
                            NoSuchMethodException noSuchMethodException = e;
                            try {
                                constructor = clsAsSubclass.getConstructor(new Class[0]);
                                objArr = null;
                            } catch (NoSuchMethodException e10) {
                                e10.initCause(noSuchMethodException);
                                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strTrim, e10);
                            }
                        }
                        constructor = clsAsSubclass.getConstructor(Q0);
                        Object[] objArr3 = new Object[i10];
                        objArr3[0] = context;
                        z = true;
                    } catch (NoSuchMethodException e11) {
                        e = e11;
                        z = true;
                    }
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    clsAsSubclass = Class.forName(strTrim, false, classLoader).asSubclass(r0.class);
                    constructor.setAccessible(z);
                    setLayoutManager((r0) constructor.newInstance(objArr));
                } catch (ClassCastException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strTrim, e12);
                } catch (ClassNotFoundException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strTrim, e13);
                } catch (IllegalAccessException e14) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strTrim, e14);
                } catch (InstantiationException e15) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strTrim, e15);
                } catch (InvocationTargetException e16) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strTrim, e16);
                }
                sb.append(strTrim);
                strTrim = sb.toString();
            }
        } else {
            z = true;
        }
        int i13 = Build.VERSION.SDK_INT;
        int[] iArr2 = M0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i9, 0);
        if (i13 >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i9, 0);
        }
        boolean z8 = typedArrayObtainStyledAttributes2.getBoolean(0, z);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        r0 r0Var = this.E;
        if (r0Var != null) {
            return r0Var.t(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }
}
