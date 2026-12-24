/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a2.a
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.content.Context
 *  android.content.res.ColorStateList
 *  android.content.res.TypedArray
 *  android.graphics.drawable.Drawable
 *  android.os.Build$VERSION
 *  android.os.Parcelable
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.util.Log
 *  android.util.SparseIntArray
 *  android.util.TypedValue
 *  android.view.MotionEvent
 *  android.view.VelocityTracker
 *  android.view.View
 *  android.view.View$AccessibilityDelegate
 *  android.view.View$BaseSavedState
 *  android.view.View$MeasureSpec
 *  android.view.View$OnApplyWindowInsetsListener
 *  android.view.View$OnAttachStateChangeListener
 *  android.view.ViewConfiguration
 *  android.view.ViewGroup
 *  android.view.ViewGroup$MarginLayoutParams
 *  android.view.ViewParent
 *  android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction
 *  androidx.activity.g
 *  androidx.recyclerview.widget.p0
 *  c5.a
 *  c5.b
 *  c5.c
 *  c5.d
 *  c5.e
 *  com.nvidia.devtech.a
 *  d.j0
 *  f2.a
 *  f2.d
 *  g4.b
 *  i8.l
 *  r2.a
 *  r2.c
 *  r2.h0
 *  r2.i0
 *  r2.k0
 *  r2.l0
 *  r2.n0
 *  r2.p1
 *  r2.r1
 *  r2.y
 *  r2.y0
 *  s2.i
 *  s2.w
 *  s5.g
 *  s5.k
 *  w4.c6
 *  y4.a
 *  z2.e
 */
package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.p0;
import d.j0;
import f2.d;
import g4.b;
import i8.l;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import r2.c;
import r2.h0;
import r2.i0;
import r2.k0;
import r2.l0;
import r2.n0;
import r2.p1;
import r2.r1;
import r2.y;
import r2.y0;
import s2.i;
import s2.w;
import s5.g;
import s5.k;
import w4.c6;
import y4.a;
import z2.e;

public class BottomSheetBehavior<V extends View>
extends f2.a {
    public final c5.d A = new c5.d(this, 0);
    public final ValueAnimator B;
    public final int C;
    public int D;
    public int E;
    public final float F;
    public int G;
    public final float H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L = 4;
    public e M;
    public boolean N;
    public int O;
    public boolean P;
    public final float Q;
    public int R;
    public int S;
    public int T;
    public WeakReference U;
    public WeakReference V;
    public final ArrayList W = new ArrayList();
    public VelocityTracker X;
    public int Y;
    public int Z;
    public final int a;
    public boolean a0;
    public boolean b = true;
    public HashMap b0;
    public final float c;
    public final SparseIntArray c0 = new SparseIntArray();
    public final int d;
    public final c5.b d0 = new c5.b(this);
    public int e;
    public boolean f;
    public int g;
    public final int h;
    public final g i;
    public final ColorStateList j;
    public final int k;
    public final int l;
    public int m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public int v;
    public int w;
    public final boolean x;
    public final k y;
    public boolean z;

    public BottomSheetBehavior() {
        this.a = 0;
        this.k = -1;
        this.l = -1;
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.Q = 0.1f;
    }

    /*
     * Enabled aggressive block sorting
     */
    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        int n;
        this.a = 0;
        this.k = -1;
        this.l = -1;
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.Q = 0.1f;
        this.h = context.getResources().getDimensionPixelSize(2131101088);
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, y4.a.b);
        int n2 = 3;
        if (typedArray.hasValue(3)) {
            this.j = c6.l((Context)context, (TypedArray)typedArray, (int)3);
        }
        if (typedArray.hasValue(21)) {
            this.y = s5.k.b((Context)context, (AttributeSet)attributeSet, (int)2130903165, (int)2131952427).a();
        }
        if ((attributeSet = this.y) != null) {
            attributeSet = new g((k)attributeSet);
            this.i = attributeSet;
            attributeSet.j(context);
            attributeSet = this.j;
            if (attributeSet != null) {
                this.i.m((ColorStateList)attributeSet);
            } else {
                attributeSet = new TypedValue();
                context.getTheme().resolveAttribute(0x1010031, (TypedValue)attributeSet, true);
                this.i.setTint(attributeSet.data);
            }
        }
        attributeSet = ValueAnimator.ofFloat((float[])new float[]{0.0f, 1.0f});
        this.B = attributeSet;
        attributeSet.setDuration(500L);
        this.B.addUpdateListener((ValueAnimator.AnimatorUpdateListener)new c5.a(0, (Object)this));
        this.H = typedArray.getDimension(2, -1.0f);
        if (typedArray.hasValue(0)) {
            this.k = typedArray.getDimensionPixelSize(0, -1);
        }
        if (typedArray.hasValue(1)) {
            this.l = typedArray.getDimensionPixelSize(1, -1);
        }
        if ((attributeSet = typedArray.peekValue(9)) != null && (n = attributeSet.data) == -1) {
            this.y(n);
        } else {
            this.y(typedArray.getDimensionPixelSize(9, -1));
        }
        boolean bl = typedArray.getBoolean(8, false);
        if (this.I != bl) {
            this.I = bl;
            if (!bl && this.L == 5) {
                this.z(4);
            }
            this.D();
        }
        this.n = typedArray.getBoolean(13, false);
        bl = typedArray.getBoolean(6, true);
        if (this.b != bl) {
            this.b = bl;
            if (this.U != null) {
                this.r();
            }
            if (!this.b || this.L != 6) {
                n2 = this.L;
            }
            this.A(n2);
            this.E(this.L, true);
            this.D();
        }
        this.J = typedArray.getBoolean(12, false);
        this.K = typedArray.getBoolean(4, true);
        this.a = typedArray.getInt(10, 0);
        float f = typedArray.getFloat(7, 0.5f);
        if (!(f <= 0.0f) && !(f >= 1.0f)) {
            this.F = f;
            if (this.U != null) {
                this.E = (int)((1.0f - f) * (float)this.T);
            }
            if ((attributeSet = typedArray.peekValue(5)) != null && attributeSet.type == 16 ? (n2 = attributeSet.data) < 0 : (n2 = typedArray.getDimensionPixelOffset(5, 0)) < 0) {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
            this.C = n2;
            this.E(this.L, true);
            this.d = typedArray.getInt(11, 500);
            this.o = typedArray.getBoolean(17, false);
            this.p = typedArray.getBoolean(18, false);
            this.q = typedArray.getBoolean(19, false);
            this.r = typedArray.getBoolean(20, true);
            this.s = typedArray.getBoolean(14, false);
            this.t = typedArray.getBoolean(15, false);
            this.u = typedArray.getBoolean(16, false);
            this.x = typedArray.getBoolean(23, true);
            typedArray.recycle();
            this.c = ViewConfiguration.get((Context)context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    public static View u(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = y0.a;
        if (n0.p((View)view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            view = (ViewGroup)view;
            int n = view.getChildCount();
            for (int i = 0; i < n; ++i) {
                weakHashMap = BottomSheetBehavior.u(view.getChildAt(i));
                if (weakHashMap == null) continue;
                return weakHashMap;
            }
        }
        return null;
    }

    public static int v(int n, int n2, int n3, int n4) {
        n2 = ViewGroup.getChildMeasureSpec((int)n, (int)n2, (int)n4);
        if (n3 == -1) {
            return n2;
        }
        n = View.MeasureSpec.getMode((int)n2);
        n2 = View.MeasureSpec.getSize((int)n2);
        if (n != 0x40000000) {
            if (n2 != 0) {
                n3 = Math.min(n2, n3);
            }
            return View.MeasureSpec.makeMeasureSpec((int)n3, (int)Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec((int)Math.min(n2, n3), (int)0x40000000);
    }

    public final void A(int n) {
        Object object;
        if (this.L == n) {
            return;
        }
        this.L = n;
        if (n != 4 && n != 3 && n != 6) {
            boolean bl = this.I;
        }
        if ((object = this.U) == null) {
            return;
        }
        if ((View)((Reference)object).get() == null) {
            return;
        }
        if (n == 3) {
            this.F(true);
        } else if (n == 6 || n == 5 || n == 4) {
            this.F(false);
        }
        this.E(n, true);
        object = this.W;
        if (((ArrayList)object).size() <= 0) {
            this.D();
            return;
        }
        a2.a.v(((ArrayList)object).get(0));
        throw null;
    }

    public final boolean B(View view, float f) {
        boolean bl = this.J;
        boolean bl2 = true;
        if (bl) {
            return true;
        }
        if (view.getTop() < this.G) {
            return false;
        }
        int n = this.s();
        float f2 = view.getTop();
        if (!(Math.abs(f * this.Q + f2 - (float)this.G) / (float)n > 0.5f)) {
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void C(View view, int n, boolean bl) {
        block4: {
            block6: {
                e e2;
                int n2;
                block5: {
                    n2 = this.x(n);
                    e2 = this.M;
                    if (e2 == null) break block4;
                    if (!bl) break block5;
                    if (!e2.o(view.getLeft(), n2)) break block4;
                    break block6;
                }
                int n3 = view.getLeft();
                e2.r = view;
                e2.c = -1;
                bl = e2.h(n3, n2, 0, 0);
                if (!bl && e2.a == 0 && e2.r != null) {
                    e2.r = null;
                }
                if (!bl) break block4;
            }
            this.A(2);
            this.E(n, true);
            this.A.a(n);
            return;
        }
        this.A(n);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final void D() {
        void var10_16;
        View view;
        Object object;
        block15: {
            int n;
            block16: {
                int n2;
                block13: {
                    block14: {
                        object = this.U;
                        if (object == null) return;
                        view = (View)((Reference)object).get();
                        if (view == null) {
                            return;
                        }
                        y0.m((View)view, (int)524288);
                        y0.i((View)view, (int)0);
                        y0.m((View)view, (int)262144);
                        y0.i((View)view, (int)0);
                        y0.m((View)view, (int)0x100000);
                        y0.i((View)view, (int)0);
                        SparseIntArray sparseIntArray = this.c0;
                        n = sparseIntArray.get(0, -1);
                        if (n != -1) {
                            y0.m((View)view, (int)n);
                            y0.i((View)view, (int)0);
                            sparseIntArray.delete(0);
                        }
                        boolean bl = this.b;
                        n2 = 6;
                        if (!bl && this.L != 6) {
                            ArrayList arrayList;
                            Object object2;
                            block12: {
                                int[] nArray;
                                object = view.getResources().getString(2131886117);
                                object2 = new Object();
                                ((p0)object2).t = this;
                                ((p0)object2).s = 6;
                                arrayList = y0.e((View)view);
                                for (n = 0; n < arrayList.size(); ++n) {
                                    if (!TextUtils.equals((CharSequence)object, (CharSequence)((AccessibilityNodeInfo.AccessibilityAction)((i)arrayList.get((int)n)).a).getLabel())) continue;
                                    n = ((i)arrayList.get(n)).a();
                                    break block12;
                                }
                                n = -1;
                                for (int i2 = 0; i2 < (nArray = y0.e).length && n == -1; ++i2) {
                                    boolean bl2;
                                    int n3 = nArray[i2];
                                    boolean bl3 = true;
                                    for (int i3 = 0; i3 < arrayList.size(); bl3 &= bl2, ++i3) {
                                        bl2 = ((i)arrayList.get(i3)).a() != n3;
                                    }
                                    if (!bl3) continue;
                                    n = n3;
                                }
                            }
                            if (n != -1) {
                                void var10_10;
                                arrayList = new i(null, n, (String)object, (w)object2, null);
                                object = y0.c((View)view);
                                object = object == null ? null : (object instanceof r2.a ? ((r2.a)object).a : new c((View.AccessibilityDelegate)object));
                                Object object3 = object;
                                if (object == null) {
                                    c c2 = new c();
                                }
                                y0.p((View)view, (c)var10_10);
                                y0.m((View)view, (int)arrayList.a());
                                y0.e((View)view).add(arrayList);
                                y0.i((View)view, (int)0);
                            }
                            sparseIntArray.put(0, n);
                        }
                        if (this.I && this.L != 5) {
                            i i4 = s2.i.l;
                            object = new Object();
                            ((p0)object).t = this;
                            ((p0)object).s = 5;
                            y0.n((View)view, (i)i4, (w)object);
                        }
                        if ((n = this.L) == 3) break block13;
                        if (n == 4) break block14;
                        if (n != 6) {
                            return;
                        }
                        object = s2.i.k;
                        Object object4 = new Object();
                        ((p0)object4).t = this;
                        ((p0)object4).s = 4;
                        y0.n((View)view, (i)object, (w)object4);
                        i i5 = s2.i.j;
                        object = new Object();
                        ((p0)object).t = this;
                        ((p0)object).s = 3;
                        break block15;
                    }
                    n = n2;
                    if (this.b) {
                        n = 3;
                    }
                    i i6 = s2.i.j;
                    object = new Object();
                    break block16;
                }
                n = n2;
                if (this.b) {
                    n = 4;
                }
                i i7 = s2.i.k;
                object = new Object();
            }
            ((p0)object).t = this;
            ((p0)object).s = n;
        }
        y0.n((View)view, (i)var10_16, (w)object);
    }

    public final void E(int n, boolean bl) {
        if (n == 2) {
            return;
        }
        boolean bl2 = this.L == 3 && (this.x || this.w() == 0);
        if (this.z != bl2 && this.i != null) {
            ValueAnimator valueAnimator;
            this.z = bl2;
            float f = 0.0f;
            float f2 = 0.0f;
            if (bl && (valueAnimator = this.B) != null) {
                if (valueAnimator.isRunning()) {
                    this.B.reverse();
                } else {
                    if (!bl2) {
                        f2 = 1.0f;
                    }
                    this.B.setFloatValues(new float[]{1.0f - f2, f2});
                    this.B.start();
                }
            } else {
                valueAnimator = this.B;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.B.cancel();
                }
                valueAnimator = this.i;
                f2 = this.z ? f : 1.0f;
                valueAnimator.n(f2);
            }
        }
    }

    public final void F(boolean bl) {
        Object object = this.U;
        if (object == null) {
            return;
        }
        if (!((object = ((View)object.get()).getParent()) instanceof CoordinatorLayout)) {
            return;
        }
        object = (CoordinatorLayout)((Object)object);
        int n = object.getChildCount();
        if (bl) {
            if (this.b0 == null) {
                this.b0 = new HashMap(n);
            } else {
                return;
            }
        }
        for (int i3 = 0; i3 < n; ++i3) {
            View view = object.getChildAt(i3);
            if (view == this.U.get() || !bl) continue;
            this.b0.put(view, view.getImportantForAccessibility());
        }
        if (!bl) {
            this.b0 = null;
        }
    }

    public final void G() {
        if (this.U != null) {
            View view;
            this.r();
            if (this.L == 4 && (view = (View)this.U.get()) != null) {
                view.requestLayout();
            }
        }
    }

    public final void c(d d2) {
        this.U = null;
        this.M = null;
    }

    public final void e() {
        this.U = null;
        this.M = null;
    }

    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean bl = view.isShown();
        boolean bl2 = false;
        if (bl && this.K) {
            Object object;
            int n = motionEvent.getActionMasked();
            Object var9_7 = null;
            if (n == 0) {
                this.Y = -1;
                object = this.X;
                if (object != null) {
                    object.recycle();
                    this.X = null;
                }
            }
            if (this.X == null) {
                this.X = VelocityTracker.obtain();
            }
            this.X.addMovement(motionEvent);
            if (n != 0) {
                if (n == 1 || n == 3) {
                    this.a0 = false;
                    this.Y = -1;
                    if (this.N) {
                        this.N = false;
                        return false;
                    }
                }
            } else {
                int n2 = (int)motionEvent.getX();
                this.Z = (int)motionEvent.getY();
                if (this.L != 2 && (object = (object = this.V) != null ? (View)((Reference)object).get() : null) != null && coordinatorLayout.o((View)object, n2, this.Z)) {
                    this.Y = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.a0 = true;
                }
                bl = this.Y == -1 && !coordinatorLayout.o(view, n2, this.Z);
                this.N = bl;
            }
            if (!this.N && (view = this.M) != null && view.p(motionEvent)) {
                return true;
            }
            object = this.V;
            view = var9_7;
            if (object != null) {
                view = (View)((Reference)object).get();
            }
            bl = bl2;
            if (n == 2) {
                bl = bl2;
                if (view != null) {
                    bl = bl2;
                    if (!this.N) {
                        bl = bl2;
                        if (this.L != 1) {
                            bl = bl2;
                            if (!coordinatorLayout.o(view, (int)motionEvent.getX(), (int)motionEvent.getY())) {
                                bl = bl2;
                                if (this.M != null) {
                                    bl = bl2;
                                    if (Math.abs((float)this.Z - motionEvent.getY()) > (float)this.M.b) {
                                        bl = true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return bl;
        }
        this.N = true;
        return false;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final boolean g(CoordinatorLayout var1_1, View var2_2, int var3_3) {
        block20: {
            block22: {
                block21: {
                    var12_4 = y0.a;
                    if (h0.b((View)var1_1) && !h0.b((View)var2_2)) {
                        var2_2.setFitsSystemWindows(true);
                    }
                    if (this.U == null) {
                        this.g = var1_1.getResources().getDimensionPixelSize(2131100517);
                        var6_5 = Build.VERSION.SDK_INT;
                        var11_6 = var6_5 >= 29 && this.n == false && this.f == false;
                        if (this.o || this.p || this.q || this.s || this.t || this.u || var11_6) {
                            var12_4 = new j0((Object)this, var11_6, 3);
                            var8_7 = i0.f((View)var2_2);
                            var7_8 = var2_2.getPaddingTop();
                            var9_9 = i0.e((View)var2_2);
                            var10_10 = var2_2.getPaddingBottom();
                            var13_11 /* !! */  = new Object();
                            var13_11 /* !! */ .a = var8_7;
                            var13_11 /* !! */ .b = var7_8;
                            var13_11 /* !! */ .c = var9_9;
                            var13_11 /* !! */ .d = var10_10;
                            n0.u((View)var2_2, (y)new b(var12_4, 14, (Object)var13_11 /* !! */ ));
                            if (k0.b((View)var2_2)) {
                                l0.c((View)var2_2);
                            } else {
                                var2_2.addOnAttachStateChangeListener((View.OnAttachStateChangeListener)new Object());
                            }
                        }
                        var13_11 /* !! */  = new c5.e(var2_2);
                        if (var6_5 >= 30) {
                            com.nvidia.devtech.a.n((View)var2_2, (r1)new r1(var13_11 /* !! */ ));
                        } else {
                            var12_4 = var2_2.getTag(2131296865);
                            var13_11 /* !! */  = new p1(var2_2, var13_11 /* !! */ );
                            var2_2.setTag(2131296873, (Object)var13_11 /* !! */ );
                            if (var12_4 == null) {
                                var2_2.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener)var13_11 /* !! */ );
                            }
                        }
                        this.U = new WeakReference<View>(var2_2);
                        var12_4 = this.i;
                        if (var12_4 != null) {
                            h0.q((View)var2_2, (Drawable)var12_4);
                            var12_4 = this.i;
                            var4_13 = var5_12 = this.H;
                            if (var5_12 == -1.0f) {
                                var4_13 = n0.i((View)var2_2);
                            }
                            var12_4.l(var4_13);
                        } else {
                            var12_4 = this.j;
                            if (var12_4 != null) {
                                y0.r((View)var2_2, (ColorStateList)var12_4);
                            }
                        }
                        this.D();
                        if (h0.c((View)var2_2) == 0) {
                            h0.s((View)var2_2, (int)1);
                        }
                    }
                    if (this.M == null) {
                        this.M = new e(var1_1.getContext(), (ViewGroup)var1_1, (l)this.d0);
                    }
                    var6_5 = var2_2.getTop();
                    var1_1.q(var2_2, var3_3);
                    this.S = var1_1.getWidth();
                    this.T = var1_1.getHeight();
                    this.R = var7_8 = var2_2.getHeight();
                    var8_7 = this.T;
                    var3_3 = this.w;
                    if (var8_7 - var7_8 < var3_3) {
                        this.R = this.r != false ? var8_7 : var8_7 - var3_3;
                    }
                    this.D = Math.max(0, var8_7 - this.R);
                    var4_13 = this.T;
                    this.E = (int)((1.0f - this.F) * var4_13);
                    this.r();
                    var3_3 = this.L;
                    if (var3_3 == 3) {
                        var3_3 = this.w();
lbl67:
                        // 4 sources

                        while (true) {
                            y0.k((View)var2_2, (int)var3_3);
                            break block20;
                            break;
                        }
                    }
                    if (var3_3 != 6) break block21;
                    var3_3 = this.E;
                    ** GOTO lbl67
                }
                if (!this.I || var3_3 != 5) break block22;
                var3_3 = this.T;
                ** GOTO lbl67
            }
            if (var3_3 == 4) {
                var3_3 = this.G;
                ** continue;
            }
            if (var3_3 == 1 || var3_3 == 2) {
                y0.k((View)var2_2, (int)(var6_5 - var2_2.getTop()));
            }
        }
        this.E(this.L, false);
        this.V = new WeakReference<View>(BottomSheetBehavior.u(var2_2));
        var1_1 = this.W;
        if (var1_1.size() <= 0) {
            return true;
        }
        a2.a.v(var1_1.get(0));
        throw null;
    }

    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int n, int n2, int n3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)view.getLayoutParams();
        int n4 = coordinatorLayout.getPaddingLeft();
        n = BottomSheetBehavior.v(n, coordinatorLayout.getPaddingRight() + n4 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + n2, this.k, marginLayoutParams.width);
        n2 = coordinatorLayout.getPaddingTop();
        view.measure(n, BottomSheetBehavior.v(n3, coordinatorLayout.getPaddingBottom() + n2 + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.l, marginLayoutParams.height));
        return true;
    }

    public final boolean i(View view) {
        boolean bl;
        WeakReference weakReference = this.V;
        boolean bl2 = bl = false;
        if (weakReference != null) {
            bl2 = bl;
            if (view == weakReference.get()) {
                bl2 = this.L == 3 ? bl : true;
            }
        }
        return bl2;
    }

    public final void j(View view, View view2, int n, int[] nArray, int n2) {
        if (n2 == 1) {
            return;
        }
        WeakReference weakReference = this.V;
        weakReference = weakReference != null ? (View)weakReference.get() : null;
        if (view2 != weakReference) {
            return;
        }
        int n3 = view.getTop();
        n2 = n3 - n;
        if (n > 0) {
            if (n2 < this.w()) {
                nArray[1] = n2 = n3 - this.w();
                y0.k((View)view, (int)(-n2));
                this.A(3);
            } else {
                if (!this.K) {
                    return;
                }
                nArray[1] = n;
                y0.k((View)view, (int)(-n));
                this.A(1);
            }
        } else if (n < 0 && !view2.canScrollVertically(-1)) {
            int n4 = this.G;
            if (n2 > n4 && !this.I) {
                nArray[1] = n2 = n3 - n4;
                y0.k((View)view, (int)(-n2));
                this.A(4);
            } else {
                if (!this.K) {
                    return;
                }
                nArray[1] = n;
                y0.k((View)view, (int)(-n));
                this.A(1);
            }
        }
        this.t(view.getTop());
        this.O = n;
        this.P = true;
    }

    public final void k(CoordinatorLayout coordinatorLayout, View view, int n, int n2, int n3, int[] nArray) {
    }

    public final void m(View view, Parcelable parcelable) {
        view = (c5.c)parcelable;
        int n = this.a;
        if (n != 0) {
            if (n == -1 || (n & 1) == 1) {
                this.e = view.v;
            }
            if (n == -1 || (n & 2) == 2) {
                this.b = view.w;
            }
            if (n == -1 || (n & 4) == 4) {
                this.I = view.x;
            }
            if (n == -1 || (n & 8) == 8) {
                this.J = view.y;
            }
        }
        this.L = (n = view.u) != 1 && n != 2 ? n : 4;
    }

    public final Parcelable n(View view) {
        return new c5.c(View.BaseSavedState.EMPTY_STATE, this);
    }

    public final boolean o(View view, int n, int n2) {
        boolean bl = false;
        this.O = 0;
        this.P = false;
        if ((n & 2) != 0) {
            bl = true;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    public final void p(View var1_1, View var2_2, int var3_3) {
        block6: {
            block8: {
                block10: {
                    block12: {
                        block11: {
                            block9: {
                                block7: {
                                    var5_4 = var1_1.getTop();
                                    var6_5 = this.w();
                                    var3_3 = 3;
                                    if (var5_4 == var6_5) {
                                        this.A(3);
                                        return;
                                    }
                                    var7_6 = this.V;
                                    if (var7_6 == null || var2_2 != var7_6.get() || !this.P) break block6;
                                    if (this.O <= 0) break block7;
                                    if (this.b || var1_1.getTop() <= this.E) break block8;
                                    ** GOTO lbl43
                                }
                                if (!this.I) break block9;
                                var2_2 = this.X;
                                if (var2_2 == null) {
                                    var4_7 = 0.0f;
                                } else {
                                    var2_2.computeCurrentVelocity(1000, this.c);
                                    var4_7 = this.X.getYVelocity(this.Y);
                                }
                                if (!this.B(var1_1, var4_7)) break block9;
                                var3_3 = 5;
                                break block8;
                            }
                            if (this.O != 0) break block10;
                            var5_4 = var1_1.getTop();
                            if (!this.b) break block11;
                            if (Math.abs(var5_4 - this.D) >= Math.abs(var5_4 - this.G)) ** GOTO lbl-1000
                            break block8;
                        }
                        var6_5 = this.E;
                        if (var5_4 >= var6_5) break block12;
                        if (var5_4 >= Math.abs(var5_4 - this.G)) ** GOTO lbl43
                        break block8;
                    }
                    if (Math.abs(var5_4 - var6_5) >= Math.abs(var5_4 - this.G)) ** GOTO lbl-1000
                    ** GOTO lbl43
                }
                if (this.b) lbl-1000:
                // 4 sources

                {
                    while (true) {
                        var3_3 = 4;
                        break;
                    }
                } else {
                    if (Math.abs((var3_3 = var1_1.getTop()) - this.E) >= Math.abs(var3_3 - this.G)) ** continue;
lbl43:
                    // 4 sources

                    var3_3 = 6;
                }
            }
            this.C(var1_1, var3_3, false);
            this.P = false;
        }
    }

    public final boolean q(View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int n = motionEvent.getActionMasked();
        int n2 = this.L;
        if (n2 == 1 && n == 0) {
            return true;
        }
        e e2 = this.M;
        if (e2 != null && (this.K || n2 == 1)) {
            e2.j(motionEvent);
        }
        if (n == 0) {
            this.Y = -1;
            e2 = this.X;
            if (e2 != null) {
                e2.recycle();
                this.X = null;
            }
        }
        if (this.X == null) {
            this.X = VelocityTracker.obtain();
        }
        this.X.addMovement(motionEvent);
        if (this.M != null && (this.K || this.L == 1) && n == 2 && !this.N) {
            float f = Math.abs((float)this.Z - motionEvent.getY());
            e2 = this.M;
            if (f > (float)e2.b) {
                e2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return this.N ^ true;
    }

    public final void r() {
        int n = this.s();
        this.G = this.b ? Math.max(this.T - n, this.D) : this.T - n;
    }

    public final int s() {
        int n;
        if (this.f) {
            return Math.min(Math.max(this.g, this.T - this.S * 9 / 16), this.R) + this.v;
        }
        if (!this.n && !this.o && (n = this.m) > 0) {
            return Math.max(this.e, n + this.h);
        }
        return this.e + this.v;
    }

    public final void t(int n) {
        ArrayList arrayList;
        if ((View)this.U.get() != null && !(arrayList = this.W).isEmpty()) {
            int n2 = this.G;
            if (n <= n2 && n2 != this.w()) {
                this.w();
            }
            if (arrayList.size() > 0) {
                a2.a.v(arrayList.get(0));
                throw null;
            }
        }
    }

    public final int w() {
        int n;
        if (this.b) {
            n = this.D;
        } else {
            int n2 = this.C;
            n = this.r ? 0 : this.w;
            n = Math.max(n2, n);
        }
        return n;
    }

    public final int x(int n) {
        if (n != 3) {
            if (n != 4) {
                if (n != 5) {
                    if (n == 6) {
                        return this.E;
                    }
                    throw new IllegalArgumentException(a2.a.k((String)"Invalid state to get top offset: ", (int)n));
                }
                return this.T;
            }
            return this.G;
        }
        return this.w();
    }

    public final void y(int n) {
        block3: {
            block4: {
                block2: {
                    if (n != -1) break block2;
                    if (this.f) break block3;
                    this.f = true;
                    break block4;
                }
                if (!this.f && this.e == n) break block3;
                this.f = false;
                this.e = Math.max(0, n);
            }
            this.G();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void z(int n) {
        String string;
        if (n != 1 && n != 2) {
            if (!this.I && n == 5) {
                StringBuilder stringBuilder = new StringBuilder("Cannot set state: ");
                stringBuilder.append(n);
                Log.w((String)"BottomSheetBehavior", (String)stringBuilder.toString());
                return;
            }
            int n2 = n == 6 && this.b && this.x(n) <= this.D ? 3 : n;
            WeakReference weakReference = this.U;
            if (weakReference != null && weakReference.get() != null) {
                View view = (View)this.U.get();
                weakReference = new androidx.activity.g(n2, 5, (Object)this, (Object)view);
                ViewParent viewParent = view.getParent();
                if (viewParent != null && viewParent.isLayoutRequested()) {
                    WeakHashMap weakHashMap = y0.a;
                    if (k0.b((View)view)) {
                        view.post((Runnable)((Object)weakReference));
                        return;
                    }
                }
                weakReference.run();
                return;
            }
            this.A(n);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("STATE_");
        if (n == 1) {
            string = "DRAGGING";
            throw new IllegalArgumentException(a2.a.q((StringBuilder)stringBuilder, (String)string, (String)" should not be set externally."));
        }
        string = "SETTLING";
        throw new IllegalArgumentException(a2.a.q((StringBuilder)stringBuilder, (String)string, (String)" should not be set externally."));
    }
}
