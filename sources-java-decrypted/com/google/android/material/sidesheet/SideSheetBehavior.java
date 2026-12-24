package com.google.android.material.sidesheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import c5.d;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.nezukosamp.game.R;
import f2.a;
import j2.m;
import java.lang.ref.WeakReference;
import java.util.Iterator;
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
import z2.e;

/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f3416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f3417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f3418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f3419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f3420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f3424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f3426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3428m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3429n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public WeakReference f3430o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference f3431p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3432q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public VelocityTracker f3433r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3434s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final LinkedHashSet f3435t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b f3436u;

    public SideSheetBehavior() {
        this.f3420e = new d(this);
        this.f3422g = true;
        this.f3423h = 5;
        this.f3426k = 0.1f;
        this.f3432q = -1;
        this.f3435t = new LinkedHashSet();
        this.f3436u = new b(this);
    }

    @Override // f2.a
    public final void c(f2.d dVar) {
        this.f3430o = null;
        this.f3424i = null;
    }

    @Override // f2.a
    public final void e() {
        this.f3430o = null;
        this.f3424i = null;
    }

    @Override // f2.a
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        e eVar;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && y0.d(view) == null) || !this.f3422g) {
            this.f3425j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.f3433r) != null) {
            velocityTracker.recycle();
            this.f3433r = null;
        }
        if (this.f3433r == null) {
            this.f3433r = VelocityTracker.obtain();
        }
        this.f3433r.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f3434s = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f3425j) {
            this.f3425j = false;
            return false;
        }
        return (this.f3425j || (eVar = this.f3424i) == null || !eVar.p(motionEvent)) ? false : true;
    }

    @Override // f2.a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        int i10;
        int i11;
        View viewFindViewById;
        WeakHashMap weakHashMap = y0.f7923a;
        if (h0.b(coordinatorLayout) && !h0.b(view)) {
            view.setFitsSystemWindows(true);
        }
        int left = 0;
        if (this.f3430o == null) {
            this.f3430o = new WeakReference(view);
            g gVar = this.f3417b;
            if (gVar != null) {
                h0.q(view, gVar);
                g gVar2 = this.f3417b;
                float fI = this.f3421f;
                if (fI == -1.0f) {
                    fI = n0.i(view);
                }
                gVar2.l(fI);
            } else {
                ColorStateList colorStateList = this.f3418c;
                if (colorStateList != null) {
                    y0.r(view, colorStateList);
                }
            }
            int i12 = this.f3423h == 5 ? 4 : 0;
            if (view.getVisibility() != i12) {
                view.setVisibility(i12);
            }
            u();
            if (h0.c(view) == 0) {
                h0.s(view, 1);
            }
            if (y0.d(view) == null) {
                y0.q(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        if (this.f3424i == null) {
            this.f3424i = new e(coordinatorLayout.getContext(), coordinatorLayout, this.f3436u);
        }
        z zVar = this.f3416a;
        zVar.getClass();
        int left2 = view.getLeft() - ((SideSheetBehavior) zVar.f10818t).f3429n;
        coordinatorLayout.q(view, i9);
        this.f3428m = coordinatorLayout.getWidth();
        this.f3427l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            this.f3416a.getClass();
            i10 = marginLayoutParams.rightMargin;
        } else {
            i10 = 0;
        }
        this.f3429n = i10;
        int i13 = this.f3423h;
        if (i13 == 1 || i13 == 2) {
            z zVar2 = this.f3416a;
            zVar2.getClass();
            left = left2 - (view.getLeft() - ((SideSheetBehavior) zVar2.f10818t).f3429n);
        } else if (i13 != 3) {
            if (i13 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f3423h);
            }
            left = this.f3416a.h();
        }
        y0.j(view, left);
        if (this.f3431p == null && (i11 = this.f3432q) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i11)) != null) {
            this.f3431p = new WeakReference(viewFindViewById);
        }
        Iterator it = this.f3435t.iterator();
        while (it.hasNext()) {
            a2.a.v(it.next());
        }
        return true;
    }

    @Override // f2.a
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i9, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i11, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // f2.a
    public final void m(View view, Parcelable parcelable) {
        int i9 = ((c) parcelable).f8804u;
        if (i9 == 1 || i9 == 2) {
            i9 = 5;
        }
        this.f3423h = i9;
    }

    @Override // f2.a
    public final Parcelable n(View view) {
        return new c(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // f2.a
    public final boolean q(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f3423h == 1 && actionMasked == 0) {
            return true;
        }
        if (s()) {
            this.f3424i.j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f3433r) != null) {
            velocityTracker.recycle();
            this.f3433r = null;
        }
        if (this.f3433r == null) {
            this.f3433r = VelocityTracker.obtain();
        }
        this.f3433r.addMovement(motionEvent);
        if (s() && actionMasked == 2 && !this.f3425j && s()) {
            float fAbs = Math.abs(this.f3434s - motionEvent.getX());
            e eVar = this.f3424i;
            if (fAbs > eVar.f10971b) {
                eVar.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f3425j;
    }

    public final void r(int i9) {
        View view;
        if (this.f3423h == i9) {
            return;
        }
        this.f3423h = i9;
        WeakReference weakReference = this.f3430o;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i10 = this.f3423h == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
        Iterator it = this.f3435t.iterator();
        if (it.hasNext()) {
            a2.a.v(it.next());
            throw null;
        }
        u();
    }

    public final boolean s() {
        return this.f3424i != null && (this.f3422g || this.f3423h == 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r0.o(r1, r4.getTop()) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        if (r4 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        r(2);
        r3.f3420e.a(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(View view, int i9, boolean z) {
        int iE;
        z zVar = this.f3416a;
        SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) zVar.f10818t;
        if (i9 == 3) {
            iE = sideSheetBehavior.f3416a.e();
        } else {
            if (i9 != 5) {
                sideSheetBehavior.getClass();
                throw new IllegalArgumentException(a2.a.k("Invalid state to get outer edge offset: ", i9));
            }
            iE = sideSheetBehavior.f3416a.h();
        }
        e eVar = ((SideSheetBehavior) zVar.f10818t).f3424i;
        if (eVar != null) {
            if (!z) {
                int top = view.getTop();
                eVar.f10987r = view;
                eVar.f10972c = -1;
                boolean zH = eVar.h(iE, top, 0, 0);
                if (!zH && eVar.f10970a == 0 && eVar.f10987r != null) {
                    eVar.f10987r = null;
                }
            }
        }
        r(i9);
    }

    public final void u() {
        View view;
        WeakReference weakReference = this.f3430o;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        y0.m(view, 262144);
        y0.i(view, 0);
        y0.m(view, 1048576);
        y0.i(view, 0);
        final int i9 = 5;
        if (this.f3423h != 5) {
            y0.n(view, i.f8456l, new w() { // from class: t5.a
                /* JADX WARN: Code duplicated, block: B:19:0x003e  */
                @Override // s2.w
                public final boolean b(View view2) {
                    SideSheetBehavior sideSheetBehavior = this.f8802s;
                    sideSheetBehavior.getClass();
                    int i10 = 1;
                    int i11 = i9;
                    if (i11 == 1 || i11 == 2) {
                        throw new IllegalArgumentException(a2.a.q(new StringBuilder("STATE_"), i11 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
                    }
                    WeakReference weakReference2 = sideSheetBehavior.f3430o;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        sideSheetBehavior.r(i11);
                    } else {
                        View view3 = (View) sideSheetBehavior.f3430o.get();
                        m mVar = new m(i11, i10, sideSheetBehavior);
                        ViewParent parent = view3.getParent();
                        if (parent == null || !parent.isLayoutRequested()) {
                            mVar.run();
                        } else {
                            WeakHashMap weakHashMap = y0.f7923a;
                            if (k0.b(view3)) {
                                view3.post(mVar);
                            } else {
                                mVar.run();
                            }
                        }
                    }
                    return true;
                }
            });
        }
        final int i10 = 3;
        if (this.f3423h != 3) {
            y0.n(view, i.f8454j, new w() { // from class: t5.a
                /* JADX WARN: Code duplicated, block: B:19:0x003e  */
                @Override // s2.w
                public final boolean b(View view2) {
                    SideSheetBehavior sideSheetBehavior = this.f8802s;
                    sideSheetBehavior.getClass();
                    int i11 = 1;
                    int i12 = i10;
                    if (i12 == 1 || i12 == 2) {
                        throw new IllegalArgumentException(a2.a.q(new StringBuilder("STATE_"), i12 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
                    }
                    WeakReference weakReference2 = sideSheetBehavior.f3430o;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        sideSheetBehavior.r(i12);
                    } else {
                        View view3 = (View) sideSheetBehavior.f3430o.get();
                        m mVar = new m(i12, i11, sideSheetBehavior);
                        ViewParent parent = view3.getParent();
                        if (parent == null || !parent.isLayoutRequested()) {
                            mVar.run();
                        } else {
                            WeakHashMap weakHashMap = y0.f7923a;
                            if (k0.b(view3)) {
                                view3.post(mVar);
                            } else {
                                mVar.run();
                            }
                        }
                    }
                    return true;
                }
            });
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        this.f3420e = new d(this);
        this.f3422g = true;
        this.f3423h = 5;
        this.f3426k = 0.1f;
        this.f3432q = -1;
        this.f3435t = new LinkedHashSet();
        this.f3436u = new b(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y4.a.C);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f3418c = c6.l(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f3419d = k.b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.f3432q = resourceId;
            WeakReference weakReference = this.f3431p;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f3431p = null;
            WeakReference weakReference2 = this.f3430o;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = y0.f7923a;
                    if (k0.c(view)) {
                        view.requestLayout();
                    }
                }
            }
        }
        k kVar = this.f3419d;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.f3417b = gVar;
            gVar.j(context);
            ColorStateList colorStateList = this.f3418c;
            if (colorStateList != null) {
                this.f3417b.m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f3417b.setTint(typedValue.data);
            }
        }
        this.f3421f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.f3422g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        if (this.f3416a == null) {
            this.f3416a = new z(this);
        }
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
