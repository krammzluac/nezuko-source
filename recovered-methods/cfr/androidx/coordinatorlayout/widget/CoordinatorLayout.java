/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.TypedArray
 *  android.graphics.Canvas
 *  android.graphics.Matrix
 *  android.graphics.Rect
 *  android.graphics.RectF
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.Drawable$Callback
 *  android.os.Build$VERSION
 *  android.os.Parcelable
 *  android.os.SystemClock
 *  android.util.AttributeSet
 *  android.util.Log
 *  android.util.SparseArray
 *  android.view.Gravity
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewGroup$MarginLayoutParams
 *  android.view.ViewGroup$OnHierarchyChangeListener
 *  android.view.ViewParent
 *  android.view.ViewTreeObserver$OnPreDrawListener
 *  androidx.compose.ui.platform.v1
 *  c0.v
 *  d.g0
 *  e2.a
 *  f2.a
 *  f2.b
 *  f2.c
 *  f2.d
 *  f2.e
 *  f2.f
 *  f2.g
 *  h.h
 *  i2.c
 *  i2.h
 *  o.k
 *  q2.d
 *  r2.h0
 *  r2.i0
 *  r2.i2
 *  r2.k
 *  r2.k0
 *  r2.l0
 *  r2.n0
 *  r2.v
 *  r2.w
 *  r2.x
 *  r2.y
 *  r2.y0
 *  y1.e
 *  y2.b
 */
package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.compose.ui.platform.v1;
import d.g0;
import e2.a;
import f2.e;
import f2.f;
import f2.g;
import h.h;
import i2.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.WeakHashMap;
import q2.d;
import r2.h0;
import r2.i0;
import r2.i2;
import r2.k;
import r2.k0;
import r2.l0;
import r2.n0;
import r2.v;
import r2.w;
import r2.x;
import r2.y;
import r2.y0;
import y2.b;

public class CoordinatorLayout
extends ViewGroup
implements v,
w {
    public static final String L;
    public static final Class[] M;
    public static final ThreadLocal N;
    public static final c0.v O;
    public static final d P;
    public final int[] A;
    public View B;
    public View C;
    public e D;
    public boolean E;
    public i2 F;
    public boolean G;
    public Drawable H;
    public ViewGroup.OnHierarchyChangeListener I;
    public g0 J;
    public final x K;
    public final ArrayList s = new ArrayList();
    public final h t = new h(2);
    public final ArrayList u = new ArrayList();
    public final ArrayList v = new ArrayList();
    public final int[] w = new int[2];
    public final int[] x = new int[2];
    public boolean y;
    public boolean z;

    static {
        Object object = CoordinatorLayout.class.getPackage();
        object = object != null ? ((Package)object).getName() : null;
        L = object;
        O = new c0.v(3);
        M = new Class[]{Context.class, AttributeSet.class};
        N = new ThreadLocal();
        P = new d();
    }

    public CoordinatorLayout(Context object, AttributeSet object2) {
        super(object, object2, 2130903370);
        int n;
        this.K = new x();
        int[] nArray = a.a;
        int n2 = 0;
        TypedArray typedArray = object.obtainStyledAttributes(object2, nArray, 2130903370, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            v1.n((CoordinatorLayout)this, (Context)object, (int[])nArray, (AttributeSet)object2, (TypedArray)typedArray);
        }
        if ((n = typedArray.getResourceId(0, 0)) != 0) {
            object = object.getResources();
            object2 = object.getIntArray(n);
            this.A = (int[])object2;
            float f = object.getDisplayMetrics().density;
            n = ((AttributeSet)object2).length;
            while (n2 < n) {
                object = this.A;
                object[n2] = (Context)((int)((float)object[n2] * f));
                ++n2;
            }
        }
        this.H = typedArray.getDrawable(1);
        typedArray.recycle();
        this.w();
        super.setOnHierarchyChangeListener((ViewGroup.OnHierarchyChangeListener)new f2.c(this));
        object = y0.a;
        if (h0.c((View)this) == 0) {
            h0.s((View)this, (int)1);
        }
    }

    public static Rect g() {
        Rect rect;
        Rect rect2 = rect = (Rect)P.a();
        if (rect == null) {
            rect2 = new Rect();
        }
        return rect2;
    }

    public static void l(int n, Rect rect, Rect rect2, f2.d d2, int n2, int n3) {
        int n4;
        int n5 = n4 = d2.c;
        if (n4 == 0) {
            n5 = 17;
        }
        int n6 = Gravity.getAbsoluteGravity((int)n5, (int)n);
        n5 = n4 = d2.d;
        if ((n4 & 7) == 0) {
            n5 = n4 | 0x800003;
        }
        n4 = n5;
        if ((n5 & 0x70) == 0) {
            n4 = n5 | 0x30;
        }
        n = Gravity.getAbsoluteGravity((int)n4, (int)n);
        int n7 = n6 & 7;
        n6 &= 0x70;
        n4 = n & 7;
        n5 = n & 0x70;
        n = n4 != 1 ? (n4 != 5 ? rect.left : rect.right) : rect.left + rect.width() / 2;
        n5 = n5 != 16 ? (n5 != 80 ? rect.top : rect.bottom) : rect.top + rect.height() / 2;
        if (n7 != 1) {
            n4 = n;
            if (n7 != 5) {
                n4 = n - n2;
            }
        } else {
            n4 = n - n2 / 2;
        }
        if (n6 != 16) {
            n = n5;
            if (n6 != 80) {
                n = n5 - n3;
            }
        } else {
            n = n5 - n3 / 2;
        }
        rect2.set(n4, n, n2 + n4, n3 + n);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static f2.d n(View view) {
        f2.d d2 = (f2.d)view.getLayoutParams();
        if (!d2.b) {
            block8: {
                Object object;
                f2.a a2 = view.getClass();
                view = null;
                while (a2 != null) {
                    object = a2.getAnnotation(f2.b.class);
                    view = object;
                    if (object != null) break;
                    a2 = a2.getSuperclass();
                    view = object;
                }
                if (view != null) {
                    try {
                        a2 = (f2.a)view.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        object = d2.a;
                        if (object == a2) break block8;
                        if (object != null) {
                            object.e();
                        }
                        d2.a = a2;
                        d2.b = true;
                        if (a2 != null) {
                            a2.c(d2);
                        }
                    }
                    catch (Exception exception) {
                        object = new StringBuilder("Default behavior class ");
                        ((StringBuilder)object).append(view.value().getName());
                        ((StringBuilder)object).append(" could not be instantiated. Did you forget a default constructor?");
                        Log.e((String)"CoordinatorLayout", (String)((StringBuilder)object).toString(), (Throwable)exception);
                    }
                }
            }
            d2.b = true;
        }
        return d2;
    }

    public static void u(View view, int n) {
        f2.d d2 = (f2.d)view.getLayoutParams();
        int n2 = d2.i;
        if (n2 != n) {
            y0.j((View)view, (int)(n - n2));
            d2.i = n;
        }
    }

    public static void v(View view, int n) {
        f2.d d2 = (f2.d)view.getLayoutParams();
        int n2 = d2.j;
        if (n2 != n) {
            y0.k((View)view, (int)(n - n2));
            d2.j = n;
        }
    }

    public final void a(View view, View view2, int n, int n2) {
        view = this.K;
        if (n2 == 1) {
            view.b = n;
        } else {
            view.a = n;
        }
        this.C = view2;
        n2 = this.getChildCount();
        for (n = 0; n < n2; ++n) {
            ((f2.d)this.getChildAt(n).getLayoutParams()).getClass();
        }
    }

    public final void b(View view, int n) {
        x x2 = this.K;
        if (n == 1) {
            x2.b = 0;
        } else {
            x2.a = 0;
        }
        int n2 = this.getChildCount();
        for (int i = 0; i < n2; ++i) {
            View view2 = this.getChildAt(i);
            f2.d d2 = (f2.d)view2.getLayoutParams();
            if (!d2.a(n)) continue;
            x2 = d2.a;
            if (x2 != null) {
                x2.p(view2, view, n);
            }
            if (n != 0) {
                if (n == 1) {
                    d2.o = false;
                }
            } else {
                d2.n = false;
            }
            d2.getClass();
        }
        this.C = null;
    }

    public final void c(View view, int n, int n2, int[] nArray, int n3) {
        int n4 = this.getChildCount();
        int n5 = 0;
        int n6 = 0;
        boolean bl = false;
        for (int i = 0; i < n4; ++i) {
            int n7;
            int n8;
            View view2 = this.getChildAt(i);
            if (view2.getVisibility() == 8) {
                n8 = n5;
                n7 = n6;
            } else {
                f2.d d2 = (f2.d)view2.getLayoutParams();
                if (!d2.a(n3)) {
                    n8 = n5;
                    n7 = n6;
                } else {
                    d2 = d2.a;
                    n8 = n5;
                    n7 = n6;
                    if (d2 != null) {
                        int[] nArray2 = this.w;
                        nArray2[0] = 0;
                        nArray2[1] = 0;
                        d2.j(view2, view, n2, nArray2, n3);
                        n5 = n > 0 ? Math.max(n5, nArray2[0]) : Math.min(n5, nArray2[0]);
                        n6 = n2 > 0 ? Math.max(n6, nArray2[1]) : Math.min(n6, nArray2[1]);
                        bl = true;
                        n7 = n6;
                        n8 = n5;
                    }
                }
            }
            n5 = n8;
            n6 = n7;
        }
        nArray[0] = n5;
        nArray[1] = n6;
        if (bl) {
            this.p(1);
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        boolean bl = layoutParams instanceof f2.d && super.checkLayoutParams(layoutParams);
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void d(View view, int n, int n2, int n3, int n4, int n5, int[] nArray) {
        int n6 = this.getChildCount();
        boolean bl = false;
        int n7 = 0;
        int n8 = 0;
        for (int i = 0; i < n6; ++i) {
            int n9;
            view = this.getChildAt(i);
            if (view.getVisibility() == 8) {
                n9 = n7;
                n = n8;
            } else {
                f2.d d2 = (f2.d)view.getLayoutParams();
                if (!d2.a(n5)) {
                    n9 = n7;
                    n = n8;
                } else {
                    f2.a a2 = d2.a;
                    n9 = n7;
                    n = n8;
                    if (a2 != null) {
                        int[] nArray2 = this.w;
                        nArray2[0] = 0;
                        nArray2[1] = 0;
                        a2.k(this, view, n2, n3, n4, nArray2);
                        n = n3 > 0 ? Math.max(n7, nArray2[0]) : Math.min(n7, nArray2[0]);
                        n9 = n;
                        n = n4 > 0 ? Math.max(n8, nArray2[1]) : Math.min(n8, nArray2[1]);
                        bl = true;
                    }
                }
            }
            n7 = n9;
            n8 = n;
        }
        nArray[0] = nArray[0] + n7;
        nArray[1] = nArray[1] + n8;
        if (bl) {
            this.p(1);
        }
    }

    public final boolean drawChild(Canvas canvas, View view, long l) {
        f2.a a2 = ((f2.d)view.getLayoutParams()).a;
        if (a2 != null) {
            a2.getClass();
        }
        return super.drawChild(canvas, view, l);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] nArray = this.getDrawableState();
        Drawable drawable = this.H;
        if (drawable != null && drawable.isStateful() && drawable.setState(nArray)) {
            this.invalidate();
        }
    }

    public final void e(View view, int n, int n2, int n3, int n4, int n5) {
        this.d(view, n, n2, n3, n4, 0, this.x);
    }

    public final boolean f(View view, View view2, int n, int n2) {
        int n3 = this.getChildCount();
        boolean bl = false;
        for (int i = 0; i < n3; ++i) {
            view = this.getChildAt(i);
            if (view.getVisibility() == 8) continue;
            view2 = (f2.d)view.getLayoutParams();
            f2.a a2 = view2.a;
            if (a2 != null) {
                boolean bl2 = a2.o(view, n, n2);
                bl |= bl2;
                if (n2 != 0) {
                    if (n2 != 1) continue;
                    view2.o = bl2;
                    continue;
                }
                view2.n = bl2;
                continue;
            }
            if (n2 != 0) {
                if (n2 != 1) continue;
                view2.o = false;
                continue;
            }
            view2.n = false;
        }
        return bl;
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f2.d();
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f2.d(this.getContext(), attributeSet);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams = layoutParams instanceof f2.d ? new f2.d((f2.d)layoutParams) : (layoutParams instanceof ViewGroup.MarginLayoutParams ? new f2.d((ViewGroup.MarginLayoutParams)layoutParams) : new f2.d(layoutParams));
        return layoutParams;
    }

    public final List<View> getDependencySortedChildren() {
        this.s();
        return Collections.unmodifiableList(this.s);
    }

    public final i2 getLastWindowInsets() {
        return this.F;
    }

    public int getNestedScrollAxes() {
        x x2 = this.K;
        int n = x2.a;
        return x2.b | n;
    }

    public Drawable getStatusBarBackground() {
        return this.H;
    }

    public int getSuggestedMinimumHeight() {
        int n = super.getSuggestedMinimumHeight();
        int n2 = this.getPaddingTop();
        return Math.max(n, this.getPaddingBottom() + n2);
    }

    public int getSuggestedMinimumWidth() {
        int n = super.getSuggestedMinimumWidth();
        int n2 = this.getPaddingLeft();
        return Math.max(n, this.getPaddingRight() + n2);
    }

    public final void h(f2.d d2, Rect rect, int n, int n2) {
        int n3 = this.getWidth();
        int n4 = this.getHeight();
        n3 = Math.max(this.getPaddingLeft() + d2.leftMargin, Math.min(rect.left, n3 - this.getPaddingRight() - n - d2.rightMargin));
        n4 = Math.max(this.getPaddingTop() + d2.topMargin, Math.min(rect.top, n4 - this.getPaddingBottom() - n2 - d2.bottomMargin));
        rect.set(n3, n4, n + n3, n2 + n4);
    }

    public final void i(View view, Rect rect, boolean bl) {
        if (!view.isLayoutRequested() && view.getVisibility() != 8) {
            if (bl) {
                this.k(view, rect);
            } else {
                rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            return;
        }
        rect.setEmpty();
    }

    public final ArrayList j(View object) {
        h h2 = this.t;
        int n = ((o.k)h2.d).u;
        ArrayList<Object> arrayList = null;
        for (int i = 0; i < n; ++i) {
            ArrayList arrayList2 = (ArrayList)((o.k)h2.d).j(i);
            ArrayList<Object> arrayList3 = arrayList;
            if (arrayList2 != null) {
                arrayList3 = arrayList;
                if (arrayList2.contains(object)) {
                    arrayList3 = arrayList;
                    if (arrayList == null) {
                        arrayList3 = new ArrayList<Object>();
                    }
                    arrayList3.add(((o.k)h2.d).h(i));
                }
            }
            arrayList = arrayList3;
        }
        object = this.v;
        ((ArrayList)object).clear();
        if (arrayList != null) {
            ((ArrayList)object).addAll(arrayList);
        }
        return object;
    }

    public final void k(View object, Rect rect) {
        ThreadLocal threadLocal = g.a;
        rect.set(0, 0, object.getWidth(), object.getHeight());
        ThreadLocal threadLocal2 = g.a;
        threadLocal = (Matrix)threadLocal2.get();
        if (threadLocal == null) {
            threadLocal = new Matrix();
            threadLocal2.set(threadLocal);
        } else {
            threadLocal.reset();
        }
        g.a((ViewParent)this, (View)object, (Matrix)threadLocal);
        ThreadLocal threadLocal3 = g.b;
        threadLocal2 = (RectF)threadLocal3.get();
        object = threadLocal2;
        if (threadLocal2 == null) {
            object = new RectF();
            threadLocal3.set(object);
        }
        object.set(rect);
        threadLocal.mapRect((RectF)object);
        rect.set((int)(object.left + 0.5f), (int)(object.top + 0.5f), (int)(object.right + 0.5f), (int)(object.bottom + 0.5f));
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final int m(int n) {
        void var2_4;
        int[] nArray = this.A;
        if (nArray == null) {
            StringBuilder stringBuilder = new StringBuilder("No keylines defined for ");
            stringBuilder.append((Object)this);
            stringBuilder.append(" - attempted index lookup ");
            stringBuilder.append(n);
        } else {
            if (n >= 0 && n < nArray.length) {
                return nArray[n];
            }
            StringBuilder stringBuilder = new StringBuilder("Keyline index ");
            stringBuilder.append(n);
            stringBuilder.append(" out of range for ");
            stringBuilder.append((Object)this);
        }
        Log.e((String)"CoordinatorLayout", (String)var2_4.toString());
        return 0;
    }

    public final boolean o(View view, int n, int n2) {
        d d2 = P;
        Rect rect = CoordinatorLayout.g();
        this.k(view, rect);
        try {
            boolean bl = rect.contains(n, n2);
            return bl;
        }
        finally {
            rect.setEmpty();
            d2.b((Object)rect);
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.t(false);
        if (this.E) {
            if (this.D == null) {
                this.D = new e(this);
            }
            this.getViewTreeObserver().addOnPreDrawListener((ViewTreeObserver.OnPreDrawListener)this.D);
        }
        if (this.F == null) {
            WeakHashMap weakHashMap = y0.a;
            if (h0.b((View)this)) {
                l0.c((View)this);
            }
        }
        this.z = true;
    }

    public final void onDetachedFromWindow() {
        View view;
        super.onDetachedFromWindow();
        this.t(false);
        if (this.E && this.D != null) {
            this.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener)this.D);
        }
        if ((view = this.C) != null) {
            this.onStopNestedScroll(view);
        }
        this.z = false;
    }

    public final void onDraw(Canvas canvas) {
        i2 i22;
        int n;
        super.onDraw(canvas);
        if (this.G && this.H != null && (n = (i22 = this.F) != null ? i22.d() : 0) > 0) {
            this.H.setBounds(0, 0, this.getWidth(), n);
            this.H.draw(canvas);
        }
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int n = motionEvent.getActionMasked();
        if (n == 0) {
            this.t(true);
        }
        boolean bl = this.r(motionEvent, 0);
        if (n == 1 || n == 3) {
            this.t(true);
        }
        return bl;
    }

    public final void onLayout(boolean bl, int n, int n2, int n3, int n4) {
        WeakHashMap weakHashMap = y0.a;
        n3 = i0.d((View)this);
        ArrayList arrayList = this.s;
        n2 = arrayList.size();
        for (n = 0; n < n2; ++n) {
            View view = (View)arrayList.get(n);
            if (view.getVisibility() == 8 || (weakHashMap = ((f2.d)view.getLayoutParams()).a) != null && weakHashMap.g(this, view, n3)) continue;
            this.q(view, n3);
        }
    }

    /*
     * Unable to fully structure code
     */
    public final void onMeasure(int var1_1, int var2_2) {
        block17: {
            this.s();
            var5_3 = this.getChildCount();
            for (var3_4 = 0; var3_4 < var5_3; ++var3_4) {
                var27_7 = this.getChildAt(var3_4);
                var28_8 = this.t;
                var6_6 = ((o.k)var28_8.d).u;
                for (var4_5 = 0; var4_5 < var6_6; ++var4_5) {
                    var29_9 = (ArrayList)((o.k)var28_8.d).j(var4_5);
                    if (var29_9 == null || !var29_9.contains(var27_7)) continue;
                    var26_10 = true;
                    break block17;
                }
            }
            var26_10 = false;
        }
        if (var26_10 != this.E) {
            if (var26_10) {
                if (this.z) {
                    if (this.D == null) {
                        this.D = new e(this);
                    }
                    this.getViewTreeObserver().addOnPreDrawListener((ViewTreeObserver.OnPreDrawListener)this.D);
                }
                this.E = true;
            } else {
                if (this.z && this.D != null) {
                    this.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener)this.D);
                }
                this.E = false;
            }
        }
        var17_11 = this.getPaddingLeft();
        var19_12 = this.getPaddingTop();
        var18_13 = this.getPaddingRight();
        var20_14 = this.getPaddingBottom();
        var27_7 = y0.a;
        var10_15 = i0.d((View)this);
        var7_16 = var10_15 == 1;
        var23_17 = View.MeasureSpec.getMode((int)var1_1);
        var21_18 = View.MeasureSpec.getSize((int)var1_1);
        var24_19 = View.MeasureSpec.getMode((int)var2_2);
        var22_20 = View.MeasureSpec.getSize((int)var2_2);
        var12_21 = this.getSuggestedMinimumWidth();
        var13_22 = this.getSuggestedMinimumHeight();
        var8_23 = this.F != null && h0.b((View)this) != false;
        var27_7 = this.s;
        var9_24 = var27_7.size();
        var4_5 = 0;
        var3_4 = 0;
        var6_6 = var18_13;
        var5_3 = var17_11;
        while (true) {
            block19: {
                block18: {
                    var11_25 = var5_3;
                    if (var3_4 >= var9_24) break;
                    var30_30 = (View)var27_7.get(var3_4);
                    if (var30_30.getVisibility() != 8) break block18;
                    var5_3 = var3_4;
                    break block19;
                }
                var29_9 = (f2.d)var30_30.getLayoutParams();
                var5_3 = var29_9.e;
                if (var5_3 < 0 || var23_17 == 0) ** GOTO lbl-1000
                var15_27 = this.m(var5_3);
                var5_3 = var14_26 = var29_9.c;
                if (var14_26 == 0) {
                    var5_3 = 8388661;
                }
                if ((var5_3 = Gravity.getAbsoluteGravity((int)var5_3, (int)var10_15) & 7) == 3 && !var7_16 || var5_3 == 5 && var7_16) {
                    var5_3 = Math.max(0, var21_18 - var6_6 - var15_27);
                } else if (var5_3 == 5 && !var7_16 || var5_3 == 3 && var7_16) {
                    var5_3 = Math.max(0, var15_27 - var11_25);
                } else lbl-1000:
                // 2 sources

                {
                    var5_3 = 0;
                }
                if (var8_23 && !h0.b((View)var30_30)) {
                    var25_29 = this.F.b();
                    var15_27 = this.F.c();
                    var16_28 = this.F.d();
                    var14_26 = this.F.a();
                    var15_27 = View.MeasureSpec.makeMeasureSpec((int)(var21_18 - (var15_27 + var25_29)), (int)var23_17);
                    var14_26 = View.MeasureSpec.makeMeasureSpec((int)(var22_20 - (var14_26 + var16_28)), (int)var24_19);
                    var16_28 = var15_27;
                    var15_27 = var14_26;
                } else {
                    var14_26 = var1_1;
                    var15_27 = var2_2;
                    var16_28 = var14_26;
                }
                var28_8 = var29_9.a;
                if (var28_8 == null || !var28_8.h(this, var30_30, var16_28, var5_3, var15_27)) {
                    this.measureChildWithMargins(var30_30, var16_28, var5_3, var15_27, 0);
                }
                var5_3 = var3_4;
                var12_21 = Math.max(var12_21, var30_30.getMeasuredWidth() + (var17_11 + var18_13) + var29_9.leftMargin + var29_9.rightMargin);
                var13_22 = Math.max(var13_22, var30_30.getMeasuredHeight() + (var19_12 + var20_14) + var29_9.topMargin + var29_9.bottomMargin);
                var4_5 = View.combineMeasuredStates((int)var4_5, (int)var30_30.getMeasuredState());
            }
            ++var3_4;
            var5_3 = var11_25;
        }
        this.setMeasuredDimension(View.resolveSizeAndState((int)var12_21, (int)var1_1, (int)(-16777216 & var4_5)), View.resolveSizeAndState((int)var13_22, (int)var2_2, (int)(var4_5 << 16)));
    }

    public final boolean onNestedFling(View view, float f, float f2, boolean bl) {
        int n = this.getChildCount();
        for (int i = 0; i < n; ++i) {
            view = this.getChildAt(i);
            if (view.getVisibility() == 8 || !(view = (f2.d)view.getLayoutParams()).a(0)) continue;
            view = view.a;
        }
        return false;
    }

    public final boolean onNestedPreFling(View view, float f, float f2) {
        int n = this.getChildCount();
        boolean bl = false;
        for (int i = 0; i < n; ++i) {
            boolean bl2;
            View view2 = this.getChildAt(i);
            if (view2.getVisibility() == 8) {
                bl2 = bl;
            } else if (!(view2 = (f2.d)view2.getLayoutParams()).a(0)) {
                bl2 = bl;
            } else {
                view2 = view2.a;
                bl2 = bl;
                if (view2 != null) {
                    bl2 = bl | view2.i(view);
                }
            }
            bl = bl2;
        }
        return bl;
    }

    public final void onNestedPreScroll(View view, int n, int n2, int[] nArray) {
        this.c(view, n, n2, nArray, 0);
    }

    public final void onNestedScroll(View view, int n, int n2, int n3, int n4) {
        this.e(view, n, n2, n3, n4, 0);
    }

    public final void onNestedScrollAccepted(View view, View view2, int n) {
        this.a(view, view2, n, 0);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        parcelable = (f)parcelable;
        super.onRestoreInstanceState(parcelable.s);
        SparseArray sparseArray = parcelable.u;
        int n = this.getChildCount();
        for (int i = 0; i < n; ++i) {
            Parcelable parcelable2;
            View view = this.getChildAt(i);
            int n2 = view.getId();
            parcelable = CoordinatorLayout.n((View)view).a;
            if (n2 == -1 || parcelable == null || (parcelable2 = (Parcelable)sparseArray.get(n2)) == null) continue;
            parcelable.m(view, parcelable2);
        }
    }

    public final Parcelable onSaveInstanceState() {
        b b2 = new b(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int n = this.getChildCount();
        for (int i = 0; i < n; ++i) {
            View view = this.getChildAt(i);
            int n2 = view.getId();
            f2.a a2 = ((f2.d)view.getLayoutParams()).a;
            if (n2 == -1 || a2 == null || (view = a2.n(view)) == null) continue;
            sparseArray.append(n2, (Object)view);
        }
        b2.u = sparseArray;
        return b2;
    }

    public final boolean onStartNestedScroll(View view, View view2, int n) {
        return this.f(view, view2, n, 0);
    }

    public final void onStopNestedScroll(View view) {
        this.b(view, 0);
    }

    /*
     * Unable to fully structure code
     */
    public final boolean onTouchEvent(MotionEvent var1_1) {
        block9: {
            var2_2 = var1_1.getActionMasked();
            if (this.B == null) {
                var4_4 = var3_3 = this.r(var1_1, 1);
                if (!var3_3) lbl-1000:
                // 2 sources

                {
                    while (true) {
                        var5_6 = false;
                        var3_3 = var4_4;
                        var4_4 = var5_6;
                        break block9;
                        break;
                    }
                }
            } else {
                var3_3 = false;
            }
            var8_5 = ((f2.d)this.B.getLayoutParams()).a;
            var4_4 = var3_3;
            ** while (var8_5 == null)
lbl15:
            // 1 sources

            var4_4 = var8_5.q(this.B, var1_1);
        }
        var9_7 = this.B;
        var8_5 = null;
        if (var9_7 == null) {
            var5_6 = var4_4 | super.onTouchEvent(var1_1);
            var1_1 = var8_5;
        } else {
            var5_6 = var4_4;
            var1_1 = var8_5;
            if (var3_3) {
                var6_8 = SystemClock.uptimeMillis();
                var1_1 = MotionEvent.obtain((long)var6_8, (long)var6_8, (int)3, (float)0.0f, (float)0.0f, (int)0);
                super.onTouchEvent(var1_1);
                var5_6 = var4_4;
            }
        }
        if (var1_1 != null) {
            var1_1.recycle();
        }
        if (var2_2 == 1 || var2_2 == 3) {
            this.t(false);
        }
        return var5_6;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void p(int var1_1) {
        var9_2 = y0.a;
        var7_3 = i0.d((View)this);
        var10_4 = this.s;
        var2_5 = var10_4.size();
        var14_6 = CoordinatorLayout.g();
        var15_7 = CoordinatorLayout.g();
        var9_2 = CoordinatorLayout.g();
        var3_8 = 0;
        while (true) {
            block34: {
                block33: {
                    var12_14 /* !! */  = CoordinatorLayout.P;
                    if (var3_8 >= var2_5) break;
                    var11_13 = (View)var10_4.get(var3_8);
                    var13_15 /* !! */  = (f2.d)var11_13.getLayoutParams();
                    if (var1_1 != 0 || var11_13.getVisibility() != 8) break block33;
                    var5_10 = var3_8;
                    break block34;
                }
                for (var4_9 = 0; var4_9 < var3_8; ++var4_9) {
                    var16_16 = (View)var10_4.get(var4_9);
                    if (var13_15 /* !! */ .l != var16_16) continue;
                    var17_17 = (f2.d)var11_13.getLayoutParams();
                    if (var17_17.k == null) continue;
                    var18_18 = CoordinatorLayout.g();
                    var20_20 = CoordinatorLayout.g();
                    var16_16 = CoordinatorLayout.g();
                    this.k(var17_17.k, var18_18);
                    this.i((View)var11_13, var20_20, false);
                    var6_11 = var11_13.getMeasuredWidth();
                    var8_12 = var11_13.getMeasuredHeight();
                    CoordinatorLayout.l(var7_3, var18_18, (Rect)var16_16, var17_17, var6_11, var8_12);
                    var5_10 = var16_16.left == var20_20.left && var16_16.top == var20_20.top ? 0 : 1;
                    this.h(var17_17, (Rect)var16_16, var6_11, var8_12);
                    var8_12 = var16_16.left - var20_20.left;
                    var6_11 = var16_16.top - var20_20.top;
                    if (var8_12 != 0) {
                        y0.j((View)var11_13, (int)var8_12);
                    }
                    if (var6_11 != 0) {
                        y0.k((View)var11_13, (int)var6_11);
                    }
                    if (var5_10 != 0 && (var19_19 = var17_17.a) != null) {
                        var19_19.d(this, (View)var11_13, var17_17.k);
                    }
                    var18_18.setEmpty();
                    var12_14 /* !! */ .b((Object)var18_18);
                    var20_20.setEmpty();
                    var12_14 /* !! */ .b((Object)var20_20);
                    var16_16.setEmpty();
                    var12_14 /* !! */ .b((Object)var16_16);
                }
                this.i((View)var11_13, var15_7, true);
                if (var13_15 /* !! */ .g != 0 && !var15_7.isEmpty()) {
                    var4_9 = Gravity.getAbsoluteGravity((int)var13_15 /* !! */ .g, (int)var7_3);
                    var5_10 = var4_9 & 112;
                    if (var5_10 != 48) {
                        if (var5_10 == 80) {
                            var14_6.bottom = Math.max(var14_6.bottom, this.getHeight() - var15_7.top);
                        }
                    } else {
                        var14_6.top = Math.max(var14_6.top, var15_7.bottom);
                    }
                    if ((var4_9 &= 7) != 3) {
                        if (var4_9 == 5) {
                            var14_6.right = Math.max(var14_6.right, this.getWidth() - var15_7.left);
                        }
                    } else {
                        var14_6.left = Math.max(var14_6.left, var15_7.right);
                    }
                }
                if (var13_15 /* !! */ .h != 0 && var11_13.getVisibility() == 0) {
                    var13_15 /* !! */  = y0.a;
                    if (k0.c((View)var11_13) && var11_13.getWidth() > 0 && var11_13.getHeight() > 0) {
                        var18_18 = (f2.d)var11_13.getLayoutParams();
                        var17_17 = var18_18.a;
                        var16_16 = CoordinatorLayout.g();
                        var13_15 /* !! */  = CoordinatorLayout.g();
                        var13_15 /* !! */ .set(var11_13.getLeft(), var11_13.getTop(), var11_13.getRight(), var11_13.getBottom());
                        if (var17_17 != null && var17_17.a((View)var11_13)) {
                            if (!var13_15 /* !! */ .contains((Rect)var16_16)) {
                                var9_2 = new StringBuilder("Rect should be within the child's bounds. Rect:");
                                var9_2.append(var16_16.toShortString());
                                var9_2.append(" | Bounds:");
                                var9_2.append(var13_15 /* !! */ .toShortString());
                                throw new IllegalArgumentException(var9_2.toString());
                            }
                        } else {
                            var16_16.set((Rect)var13_15 /* !! */ );
                        }
                        var13_15 /* !! */ .setEmpty();
                        var12_14 /* !! */ .b((Object)var13_15 /* !! */ );
                        if (var16_16.isEmpty()) {
                            var16_16.setEmpty();
                            var12_14 /* !! */ .b((Object)var16_16);
                        } else {
                            var5_10 = Gravity.getAbsoluteGravity((int)var18_18.h, (int)var7_3);
                            if ((var5_10 & 48) == 48 && (var4_9 = var16_16.top - var18_18.topMargin - var18_18.j) < (var6_11 = var14_6.top)) {
                                CoordinatorLayout.v((View)var11_13, var6_11 - var4_9);
                                var4_9 = 1;
                            } else {
                                var4_9 = 0;
                            }
                            if ((var5_10 & 80) == 80 && (var8_12 = this.getHeight() - var16_16.bottom - var18_18.bottomMargin + var18_18.j) < (var6_11 = var14_6.bottom)) {
                                CoordinatorLayout.v((View)var11_13, var8_12 - var6_11);
                            } else if (var4_9 == 0) {
                                CoordinatorLayout.v((View)var11_13, 0);
                            }
                            if ((var5_10 & 3) == 3 && (var6_11 = var16_16.left - var18_18.leftMargin - var18_18.i) < (var4_9 = var14_6.left)) {
                                CoordinatorLayout.u((View)var11_13, var4_9 - var6_11);
                                var4_9 = 1;
                            } else {
                                var4_9 = 0;
                            }
                            if ((var5_10 & 5) == 5 && (var5_10 = this.getWidth() - var16_16.right - var18_18.rightMargin + var18_18.i) < (var6_11 = var14_6.right)) {
                                CoordinatorLayout.u((View)var11_13, var5_10 - var6_11);
                            } else if (var4_9 == 0) {
                                CoordinatorLayout.u((View)var11_13, 0);
                            }
                            var16_16.setEmpty();
                            var12_14 /* !! */ .b((Object)var16_16);
                        }
                    }
                }
                if (var1_1 == 2) ** GOTO lbl127
                var13_15 /* !! */  = ((f2.d)var11_13.getLayoutParams()).p;
                var12_14 /* !! */  = var9_2;
                var12_14 /* !! */ .set((Rect)var13_15 /* !! */ );
                if (var12_14 /* !! */ .equals((Object)var15_7)) {
                    var9_2 = var12_14 /* !! */ ;
                    var5_10 = var3_8;
                } else {
                    ((f2.d)var11_13.getLayoutParams()).p.set(var15_7);
lbl127:
                    // 2 sources

                    var12_14 /* !! */  = var9_2;
                    var6_11 = var3_8 + 1;
                    var4_9 = var2_5;
                    while (true) {
                        var11_13 = var10_4;
                        var2_5 = var4_9;
                        var9_2 = var12_14 /* !! */ ;
                        var10_4 = var11_13;
                        var5_10 = var3_8;
                        if (var6_11 >= var4_9) break;
                        var10_4 = (View)var11_13.get(var6_11);
                        var9_2 = ((f2.d)var10_4.getLayoutParams()).a;
                        if (var9_2 != null) {
                            var9_2.b((View)var10_4);
                        }
                        ++var6_11;
                        var10_4 = var11_13;
                    }
                }
            }
            var3_8 = var5_10 + 1;
        }
        var14_6.setEmpty();
        var12_14 /* !! */ .b((Object)var14_6);
        var15_7.setEmpty();
        var12_14 /* !! */ .b((Object)var15_7);
        var9_2.setEmpty();
        var12_14 /* !! */ .b(var9_2);
    }

    public final void q(View view, int n) {
        f2.d d2 = (f2.d)view.getLayoutParams();
        Object object = d2.k;
        if (object == null && d2.f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        d d3 = P;
        if (object != null) {
            d2 = CoordinatorLayout.g();
            Rect rect = CoordinatorLayout.g();
            try {
                this.k((View)object, (Rect)d2);
                object = (f2.d)view.getLayoutParams();
                int n2 = view.getMeasuredWidth();
                int n3 = view.getMeasuredHeight();
                CoordinatorLayout.l(n, (Rect)d2, rect, (f2.d)object, n2, n3);
                this.h((f2.d)object, rect, n2, n3);
                view.layout(rect.left, rect.top, rect.right, rect.bottom);
            }
            finally {
                d2.setEmpty();
                d3.b((Object)d2);
                rect.setEmpty();
                d3.b((Object)rect);
            }
        } else {
            int n4 = d2.e;
            if (n4 >= 0) {
                int n5;
                d3 = (f2.d)view.getLayoutParams();
                int n6 = n5 = d3.c;
                if (n5 == 0) {
                    n6 = 8388661;
                }
                n6 = Gravity.getAbsoluteGravity((int)n6, (int)n);
                int n7 = n6 & 7;
                int n8 = n6 & 0x70;
                int n9 = this.getWidth();
                int n10 = this.getHeight();
                int n11 = view.getMeasuredWidth();
                n5 = view.getMeasuredHeight();
                n6 = n4;
                if (n == 1) {
                    n6 = n9 - n4;
                }
                n = this.m(n6) - n11;
                if (n7 != 1) {
                    if (n7 == 5) {
                        n += n11;
                    }
                } else {
                    n += n11 / 2;
                }
                n6 = n8 != 16 ? (n8 != 80 ? 0 : n5) : n5 / 2;
                n = Math.max(this.getPaddingLeft() + d3.leftMargin, Math.min(n, n9 - this.getPaddingRight() - n11 - d3.rightMargin));
                n6 = Math.max(this.getPaddingTop() + d3.topMargin, Math.min(n6, n10 - this.getPaddingBottom() - n5 - d3.bottomMargin));
                view.layout(n, n6, n11 + n, n5 + n6);
            } else {
                int n12;
                int n13;
                d2 = (f2.d)view.getLayoutParams();
                Rect rect = CoordinatorLayout.g();
                rect.set(this.getPaddingLeft() + d2.leftMargin, this.getPaddingTop() + d2.topMargin, this.getWidth() - this.getPaddingRight() - d2.rightMargin, this.getHeight() - this.getPaddingBottom() - d2.bottomMargin);
                if (this.F != null) {
                    object = y0.a;
                    if (h0.b((View)this) && !h0.b((View)view)) {
                        n13 = rect.left;
                        rect.left = this.F.b() + n13;
                        n13 = rect.top;
                        rect.top = this.F.d() + n13;
                        rect.right -= this.F.c();
                        rect.bottom -= this.F.a();
                    }
                }
                object = CoordinatorLayout.g();
                n13 = n12 = d2.c;
                if ((n12 & 7) == 0) {
                    n13 = n12 | 0x800003;
                }
                n12 = n13;
                if ((n13 & 0x70) == 0) {
                    n12 = n13 | 0x30;
                }
                k.b((int)n12, (int)view.getMeasuredWidth(), (int)view.getMeasuredHeight(), (Rect)rect, (Rect)object, (int)n);
                view.layout(object.left, object.top, object.right, object.bottom);
                rect.setEmpty();
                d3.b((Object)rect);
                object.setEmpty();
                d3.b(object);
            }
        }
    }

    public final boolean r(MotionEvent motionEvent, int n) {
        boolean bl;
        int n2;
        int n3;
        int n4 = motionEvent.getActionMasked();
        ArrayList arrayList = this.u;
        arrayList.clear();
        boolean bl2 = this.isChildrenDrawingOrderEnabled();
        int n5 = this.getChildCount();
        for (n3 = n5 - 1; n3 >= 0; --n3) {
            n2 = bl2 ? this.getChildDrawingOrder(n5, n3) : n3;
            arrayList.add(this.getChildAt(n2));
        }
        c0.v v2 = O;
        if (v2 != null) {
            Collections.sort(arrayList, v2);
        }
        int n6 = arrayList.size();
        v2 = null;
        n2 = 0;
        bl2 = false;
        n3 = 0;
        while (true) {
            boolean bl3;
            bl = bl2;
            if (n2 >= n6) break;
            View view = (View)arrayList.get(n2);
            f2.d d2 = (f2.d)view.getLayoutParams();
            f2.a a2 = d2.a;
            if ((bl2 || n3 != 0) && n4 != 0) {
                d2 = v2;
                bl3 = bl2;
                n5 = n3;
                if (a2 != null) {
                    d2 = v2;
                    if (v2 == null) {
                        long l = SystemClock.uptimeMillis();
                        d2 = MotionEvent.obtain((long)l, (long)l, (int)3, (float)0.0f, (float)0.0f, (int)0);
                    }
                    if (n != 0) {
                        if (n != 1) {
                            bl3 = bl2;
                            n5 = n3;
                        } else {
                            a2.q(view, (MotionEvent)d2);
                            bl3 = bl2;
                            n5 = n3;
                        }
                    } else {
                        a2.f(this, view, (MotionEvent)d2);
                        bl3 = bl2;
                        n5 = n3;
                    }
                }
            } else {
                bl = bl2;
                if (!bl2) {
                    bl = bl2;
                    if (a2 != null) {
                        if (n != 0) {
                            if (n == 1) {
                                bl2 = a2.q(view, motionEvent);
                            }
                        } else {
                            bl2 = a2.f(this, view, motionEvent);
                        }
                        bl = bl2;
                        if (bl2) {
                            this.B = view;
                            bl = bl2;
                        }
                    }
                }
                if (d2.a == null) {
                    d2.m = false;
                }
                if (bl3 = d2.m) {
                    bl2 = true;
                } else {
                    d2.m = bl3;
                    bl2 = bl3;
                }
                n3 = bl2 && !bl3 ? 1 : 0;
                d2 = v2;
                bl3 = bl;
                n5 = n3;
                if (bl2) {
                    d2 = v2;
                    bl3 = bl;
                    n5 = n3;
                    if (n3 == 0) break;
                }
            }
            ++n2;
            v2 = d2;
            bl2 = bl3;
            n3 = n5;
        }
        arrayList.clear();
        return bl;
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean bl) {
        f2.a a2 = ((f2.d)view.getLayoutParams()).a;
        if (a2 != null) {
            a2.l(this, view);
        }
        return super.requestChildRectangleOnScreen(view, rect, bl);
    }

    public final void requestDisallowInterceptTouchEvent(boolean bl) {
        super.requestDisallowInterceptTouchEvent(bl);
        if (bl && !this.y) {
            this.t(false);
            this.y = true;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void s() {
        var11_1 = this.s;
        var11_1.clear();
        var10_2 = this.t;
        var2_3 = ((o.k)var10_2.d).u;
        var3_4 = 0;
        for (var1_5 = 0; var1_5 < var2_3; ++var1_5) {
            var7_6 = (ArrayList)((o.k)var10_2.d).j(var1_5);
            if (var7_6 == null) continue;
            var7_6.clear();
            ((y1.e)var10_2.a).b((Object)var7_6);
        }
        ((o.k)var10_2.d).clear();
        var4_7 = this.getChildCount();
        for (var1_5 = 0; var1_5 < var4_7; ++var1_5) {
            block23: {
                block19: {
                    block21: {
                        block18: {
                            block20: {
                                var9_11 = this.getChildAt(var1_5);
                                var12_12 = CoordinatorLayout.n(var9_11);
                                var2_3 = var12_12.f;
                                if (var2_3 != -1) break block20;
                                var12_12.l = null;
                                var12_12.k = null;
                                break block19;
                            }
                            var7_6 = var12_12.k;
                            if (var7_6 == null || var7_6.getId() != var2_3) break block18;
                            var8_10 /* !! */  = var12_12.k;
                            for (var7_6 = var8_10 /* !! */ .getParent(); var7_6 != this; var7_6 = var7_6.getParent()) {
                                if (var7_6 != null && var7_6 != var9_11) {
                                    if (!(var7_6 instanceof View)) continue;
                                    var8_10 /* !! */  = (View)var7_6;
                                    continue;
                                }
                                var12_12.l = null;
                                var12_12.k = null;
                                break block18;
                            }
                            var12_12.l = var8_10 /* !! */ ;
                            break block19;
                        }
                        var12_12.k = var8_10 /* !! */  = this.findViewById(var2_3);
                        if (var8_10 /* !! */  == null) break block21;
                        if (var8_10 /* !! */  == this) {
                            if (this.isInEditMode()) lbl-1000:
                            // 3 sources

                            {
                                while (true) {
                                    var12_12.l = null;
                                    var12_12.k = null;
                                    break block19;
                                    break;
                                }
                            }
                            throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                        }
                        for (var7_6 = var8_10 /* !! */ .getParent(); var7_6 != this && var7_6 != null; var7_6 = var7_6.getParent()) {
                            block22: {
                                if (var7_6 != var9_11) break block22;
                                if (this.isInEditMode()) ** GOTO lbl-1000
                                throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                            }
                            if (!(var7_6 instanceof View)) continue;
                            var8_10 /* !! */  = (View)var7_6;
                        }
                        var12_12.l = var8_10 /* !! */ ;
                        break block19;
                    }
                    if (this.isInEditMode()) {
                        ** continue;
                    }
                    break block23;
                }
                if (!((o.k)var10_2.d).containsKey((Object)var9_11)) {
                    ((o.k)var10_2.d).put((Object)var9_11, null);
                }
                for (var2_3 = 0; var2_3 < var4_7; ++var2_3) {
                    if (var2_3 == var1_5) continue;
                    var13_13 = this.getChildAt(var2_3);
                    if (var13_13 != var12_12.l) {
                        var7_6 = y0.a;
                        var6_9 = i0.d((View)this);
                        var5_8 = Gravity.getAbsoluteGravity((int)((f2.d)var13_13.getLayoutParams()).g, (int)var6_9);
                        if (var5_8 == 0 || (Gravity.getAbsoluteGravity((int)var12_12.h, (int)var6_9) & var5_8) != var5_8) {
                            var7_6 = var12_12.a;
                            if (var7_6 == null) continue;
                            var7_6.b(var9_11);
                            continue;
                        }
                    }
                    if (!((o.k)var10_2.d).containsKey((Object)var13_13) && !((o.k)var10_2.d).containsKey((Object)var13_13)) {
                        ((o.k)var10_2.d).put((Object)var13_13, null);
                    }
                    if (((o.k)var10_2.d).containsKey((Object)var13_13) && ((o.k)var10_2.d).containsKey((Object)var9_11)) {
                        var8_10 /* !! */  = (ArrayList)((o.k)var10_2.d).getOrDefault((Object)var13_13, null);
                        var7_6 = var8_10 /* !! */ ;
                        if (var8_10 /* !! */  == null) {
                            var8_10 /* !! */  = (ArrayList)((y1.e)var10_2.a).a();
                            var7_6 = var8_10 /* !! */ ;
                            if (var8_10 /* !! */  == null) {
                                var7_6 = new ArrayList();
                            }
                            ((o.k)var10_2.d).put((Object)var13_13, var7_6);
                        }
                        var7_6.add(var9_11);
                        continue;
                    }
                    throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
                }
                continue;
            }
            var7_6 = new StringBuilder("Could not find CoordinatorLayout descendant view with id ");
            var7_6.append(this.getResources().getResourceName(var2_3));
            var7_6.append(" to anchor view ");
            var7_6.append(var9_11);
            throw new IllegalStateException(var7_6.toString());
        }
        ((ArrayList)var10_2.c).clear();
        ((HashSet)var10_2.b).clear();
        var2_3 = ((o.k)var10_2.d).u;
        for (var1_5 = var3_4; var1_5 < var2_3; ++var1_5) {
            var10_2.f(((o.k)var10_2.d).h(var1_5), (ArrayList)var10_2.c, (HashSet)var10_2.b);
        }
        var11_1.addAll((ArrayList)var10_2.c);
        Collections.reverse(var11_1);
    }

    public void setFitsSystemWindows(boolean bl) {
        super.setFitsSystemWindows(bl);
        this.w();
    }

    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.I = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable object) {
        Drawable drawable = this.H;
        if (drawable != object) {
            Object object2 = null;
            if (drawable != null) {
                drawable.setCallback(null);
            }
            if (object != null) {
                object2 = object.mutate();
            }
            this.H = object2;
            if (object2 != null) {
                if (object2.isStateful()) {
                    this.H.setState(this.getDrawableState());
                }
                object = this.H;
                object2 = y0.a;
                s4.h.i0(object, i0.d((View)this));
                object = this.H;
                boolean bl = this.getVisibility() == 0;
                object.setVisible(bl, false);
                this.H.setCallback((Drawable.Callback)this);
            }
            object = y0.a;
            h0.k((View)this);
        }
    }

    public void setStatusBarBackgroundColor(int n) {
        this.setStatusBarBackground((Drawable)new ColorDrawable(n));
    }

    public void setStatusBarBackgroundResource(int n) {
        Context context;
        if (n != 0) {
            context = this.getContext();
            Object object = i2.h.a;
            context = c.b((Context)context, (int)n);
        } else {
            context = null;
        }
        this.setStatusBarBackground((Drawable)context);
    }

    public void setVisibility(int n) {
        super.setVisibility(n);
        boolean bl = n == 0;
        Drawable drawable = this.H;
        if (drawable != null && drawable.isVisible() != bl) {
            this.H.setVisible(bl, false);
        }
    }

    public final void t(boolean bl) {
        int n;
        int n2 = this.getChildCount();
        for (n = 0; n < n2; ++n) {
            View view = this.getChildAt(n);
            f2.a a2 = ((f2.d)view.getLayoutParams()).a;
            if (a2 == null) continue;
            long l = SystemClock.uptimeMillis();
            MotionEvent motionEvent = MotionEvent.obtain((long)l, (long)l, (int)3, (float)0.0f, (float)0.0f, (int)0);
            if (bl) {
                a2.f(this, view, motionEvent);
            } else {
                a2.q(view, motionEvent);
            }
            motionEvent.recycle();
        }
        for (n = 0; n < n2; ++n) {
            ((f2.d)this.getChildAt((int)n).getLayoutParams()).m = false;
        }
        this.B = null;
        this.y = false;
    }

    public final boolean verifyDrawable(Drawable drawable) {
        boolean bl = super.verifyDrawable(drawable) || drawable == this.H;
        return bl;
    }

    public final void w() {
        WeakHashMap weakHashMap = y0.a;
        if (h0.b((View)this)) {
            if (this.J == null) {
                this.J = new g0(13, (Object)this);
            }
            n0.u((View)this, (y)this.J);
            this.setSystemUiVisibility(1280);
        } else {
            n0.u((View)this, null);
        }
    }
}
