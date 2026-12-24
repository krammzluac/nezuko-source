/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a2.a
 *  android.content.Context
 *  android.content.res.ColorStateList
 *  android.content.res.TypedArray
 *  android.graphics.drawable.Drawable
 *  android.os.Parcelable
 *  android.util.AttributeSet
 *  android.util.TypedValue
 *  android.view.MotionEvent
 *  android.view.VelocityTracker
 *  android.view.View
 *  android.view.View$BaseSavedState
 *  android.view.ViewConfiguration
 *  android.view.ViewGroup
 *  android.view.ViewGroup$MarginLayoutParams
 *  c5.d
 *  f2.a
 *  f2.d
 *  i8.l
 *  r2.h0
 *  r2.k0
 *  r2.n0
 *  r2.y0
 *  s2.i
 *  s2.w
 *  s5.g
 *  s5.k
 *  t5.a
 *  t5.b
 *  t5.c
 *  w4.c6
 *  y3.z
 *  y4.a
 *  z2.e
 */
package com.google.android.material.sidesheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import f2.d;
import i8.l;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import r2.h0;
import r2.k0;
import r2.n0;
import r2.y0;
import s2.i;
import s2.w;
import s5.g;
import s5.k;
import t5.b;
import t5.c;
import w4.c6;
import y3.z;
import y4.a;
import z2.e;

public class SideSheetBehavior<V extends View>
extends f2.a {
    public final z a;
    public final g b;
    public final ColorStateList c;
    public final k d;
    public final c5.d e = new c5.d(this);
    public final float f;
    public final boolean g;
    public int h = 5;
    public e i;
    public boolean j;
    public final float k;
    public int l;
    public int m;
    public int n;
    public WeakReference o;
    public WeakReference p;
    public final int q;
    public VelocityTracker r;
    public int s;
    public final LinkedHashSet t = new LinkedHashSet();
    public final b u = new b(this);

    public SideSheetBehavior() {
        this.g = true;
        this.k = 0.1f;
        this.q = -1;
    }

    public SideSheetBehavior(Context context, AttributeSet object) {
        super(0);
        this.g = true;
        this.k = 0.1f;
        this.q = -1;
        TypedArray typedArray = context.obtainStyledAttributes((AttributeSet)object, y4.a.C);
        if (typedArray.hasValue(3)) {
            this.c = c6.l((Context)context, (TypedArray)typedArray, (int)3);
        }
        if (typedArray.hasValue(6)) {
            this.d = s5.k.b((Context)context, (AttributeSet)object, (int)0, (int)2131952569).a();
        }
        if (typedArray.hasValue(5)) {
            int n;
            this.q = n = typedArray.getResourceId(5, -1);
            object = this.p;
            if (object != null) {
                ((Reference)object).clear();
            }
            this.p = null;
            object = this.o;
            if (object != null) {
                object = (View)((Reference)object).get();
                if (n != -1) {
                    WeakHashMap weakHashMap = y0.a;
                    if (k0.c((View)object)) {
                        object.requestLayout();
                    }
                }
            }
        }
        if ((object = this.d) != null) {
            object = new g((k)object);
            this.b = object;
            object.j(context);
            object = this.c;
            if (object != null) {
                this.b.m((ColorStateList)object);
            } else {
                object = new TypedValue();
                context.getTheme().resolveAttribute(0x1010031, (TypedValue)object, true);
                this.b.setTint(((TypedValue)object).data);
            }
        }
        this.f = typedArray.getDimension(2, -1.0f);
        this.g = typedArray.getBoolean(4, true);
        typedArray.recycle();
        if (this.a == null) {
            this.a = new z(this);
        }
        ViewConfiguration.get((Context)context).getScaledMaximumFlingVelocity();
    }

    public final void c(d d2) {
        this.o = null;
        this.i = null;
    }

    public final void e() {
        this.o = null;
        this.i = null;
    }

    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean bl = view.isShown();
        boolean bl2 = true;
        if ((bl || y0.d((View)view) != null) && this.g) {
            int n = motionEvent.getActionMasked();
            if (n == 0 && (coordinatorLayout = this.r) != null) {
                coordinatorLayout.recycle();
                this.r = null;
            }
            if (this.r == null) {
                this.r = VelocityTracker.obtain();
            }
            this.r.addMovement(motionEvent);
            if (n != 0) {
                if ((n == 1 || n == 3) && this.j) {
                    this.j = false;
                    return false;
                }
            } else {
                this.s = (int)motionEvent.getX();
            }
            if (this.j || (coordinatorLayout = this.i) == null || !coordinatorLayout.p(motionEvent)) {
                bl2 = false;
            }
            return bl2;
        }
        this.j = true;
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final boolean g(CoordinatorLayout object, View view, int n) {
        int n2;
        Object object2 = y0.a;
        if (h0.b((View)object) && !h0.b((View)view)) {
            view.setFitsSystemWindows(true);
        }
        object2 = this.o;
        int n3 = 0;
        if (object2 == null) {
            this.o = new WeakReference<View>(view);
            object2 = this.b;
            if (object2 != null) {
                float f;
                h0.q((View)view, (Drawable)object2);
                object2 = this.b;
                float f2 = f = this.f;
                if (f == -1.0f) {
                    f2 = n0.i((View)view);
                }
                object2.l(f2);
            } else {
                object2 = this.c;
                if (object2 != null) {
                    y0.r((View)view, (ColorStateList)object2);
                }
            }
            n2 = this.h == 5 ? 4 : 0;
            if (view.getVisibility() != n2) {
                view.setVisibility(n2);
            }
            this.u();
            if (h0.c((View)view) == 0) {
                h0.s((View)view, (int)1);
            }
            if (y0.d((View)view) == null) {
                y0.q((View)view, (CharSequence)view.getResources().getString(2131886299));
            }
        }
        if (this.i == null) {
            this.i = new e(object.getContext(), (ViewGroup)object, (l)this.u);
        }
        object2 = this.a;
        object2.getClass();
        n2 = view.getLeft();
        int n4 = ((SideSheetBehavior)((Object)((z)object2).t)).n;
        ((CoordinatorLayout)((Object)object)).q(view, n);
        this.m = object.getWidth();
        this.l = view.getWidth();
        object2 = (ViewGroup.MarginLayoutParams)view.getLayoutParams();
        if (object2 != null) {
            this.a.getClass();
            n = ((ViewGroup.MarginLayoutParams)object2).rightMargin;
        } else {
            n = 0;
        }
        this.n = n;
        int n5 = this.h;
        if (n5 != 1 && n5 != 2) {
            n = n3;
            if (n5 != 3) {
                if (n5 != 5) {
                    object = new StringBuilder("Unexpected value: ");
                    ((StringBuilder)object).append(this.h);
                    throw new IllegalStateException(((StringBuilder)object).toString());
                }
                n = this.a.h();
            }
        } else {
            object2 = this.a;
            object2.getClass();
            n = n2 - n4 - (view.getLeft() - ((SideSheetBehavior)((Object)((z)object2).t)).n);
        }
        y0.j((View)view, (int)n);
        if (this.p == null && (n = this.q) != -1 && (object = object.findViewById(n)) != null) {
            this.p = new WeakReference<Object>(object);
        }
        object = this.t.iterator();
        while (object.hasNext()) {
            a2.a.v(object.next());
        }
        return true;
    }

    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int n, int n2, int n3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)view.getLayoutParams();
        int n4 = coordinatorLayout.getPaddingLeft();
        n2 = ViewGroup.getChildMeasureSpec((int)n, (int)(coordinatorLayout.getPaddingRight() + n4 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + n2), (int)marginLayoutParams.width);
        n = coordinatorLayout.getPaddingTop();
        view.measure(n2, ViewGroup.getChildMeasureSpec((int)n3, (int)(coordinatorLayout.getPaddingBottom() + n + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin), (int)marginLayoutParams.height));
        return true;
    }

    public final void m(View view, Parcelable parcelable) {
        int n;
        block3: {
            block2: {
                int n2 = ((c)parcelable).u;
                if (n2 == 1) break block2;
                n = n2;
                if (n2 != 2) break block3;
            }
            n = 5;
        }
        this.h = n;
    }

    public final Parcelable n(View view) {
        return new c(View.BaseSavedState.EMPTY_STATE, this);
    }

    public final boolean q(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int n = motionEvent.getActionMasked();
        if (this.h == 1 && n == 0) {
            return true;
        }
        if (this.s()) {
            this.i.j(motionEvent);
        }
        if (n == 0 && (velocityTracker = this.r) != null) {
            velocityTracker.recycle();
            this.r = null;
        }
        if (this.r == null) {
            this.r = VelocityTracker.obtain();
        }
        this.r.addMovement(motionEvent);
        if (this.s() && n == 2 && !this.j && this.s()) {
            float f = Math.abs((float)this.s - motionEvent.getX());
            velocityTracker = this.i;
            if (f > (float)velocityTracker.b) {
                velocityTracker.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return this.j ^ true;
    }

    public final void r(int n) {
        if (this.h == n) {
            return;
        }
        this.h = n;
        Object object = this.o;
        if (object == null) {
            return;
        }
        if ((object = (View)((Reference)object).get()) == null) {
            return;
        }
        n = this.h == 5 ? 4 : 0;
        if (object.getVisibility() != n) {
            object.setVisibility(n);
        }
        if (!(object = this.t.iterator()).hasNext()) {
            this.u();
            return;
        }
        a2.a.v(object.next());
        throw null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean s() {
        boolean bl;
        if (this.i == null) return false;
        boolean bl2 = this.g;
        boolean bl3 = bl = true;
        if (bl2) return bl3;
        if (this.h != 1) return false;
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void t(View view, int n, boolean bl) {
        block7: {
            block9: {
                int n2;
                z z2;
                block8: {
                    z2 = this.a;
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior)((Object)z2.t);
                    if (n != 3) {
                        if (n != 5) {
                            ((Object)((Object)sideSheetBehavior)).getClass();
                            throw new IllegalArgumentException(a2.a.k((String)"Invalid state to get outer edge offset: ", (int)n));
                        }
                        n2 = sideSheetBehavior.a.h();
                    } else {
                        n2 = sideSheetBehavior.a.e();
                    }
                    z2 = ((SideSheetBehavior)((Object)z2.t)).i;
                    if (z2 == null) break block7;
                    if (!bl) break block8;
                    if (!z2.o(n2, view.getTop())) break block7;
                    break block9;
                }
                int n3 = view.getTop();
                z2.r = view;
                z2.c = -1;
                bl = z2.h(n2, n3, 0, 0);
                if (!bl && z2.a == 0 && z2.r != null) {
                    z2.r = null;
                }
                if (!bl) break block7;
            }
            this.r(2);
            this.e.a(n);
            return;
        }
        this.r(n);
    }

    public final void u() {
        WeakReference weakReference = this.o;
        if (weakReference == null) {
            return;
        }
        if ((weakReference = (View)weakReference.get()) == null) {
            return;
        }
        y0.m((View)weakReference, (int)262144);
        y0.i((View)weakReference, (int)0);
        y0.m((View)weakReference, (int)0x100000);
        y0.i((View)weakReference, (int)0);
        if (this.h != 5) {
            y0.n((View)weakReference, (i)s2.i.l, (w)new t5.a(this, 5));
        }
        if (this.h != 3) {
            y0.n((View)weakReference, (i)s2.i.j, (w)new t5.a(this, 3));
        }
    }
}
