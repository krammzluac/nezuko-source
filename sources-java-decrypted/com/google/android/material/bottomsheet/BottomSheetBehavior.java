package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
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
import androidx.recyclerview.widget.l0;
import androidx.recyclerview.widget.p0;
import c5.b;
import c5.d;
import com.nezukosamp.game.R;
import d.j0;
import f2.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import m5.l;
import r2.c;
import r2.h0;
import r2.i0;
import r2.k0;
import r2.n0;
import r2.p1;
import r2.r1;
import r2.y0;
import s2.i;
import s5.g;
import s5.k;
import w4.c6;
import z2.e;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends a {
    public final d A;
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
    public int L;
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
    public final ArrayList W;
    public VelocityTracker X;
    public int Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3277a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f3278a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3279b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public HashMap f3280b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3281c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final SparseIntArray f3282c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3283d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final b f3284d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f3289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ColorStateList f3290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3292l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3293m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f3294n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f3295o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f3296p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f3297q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f3298r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f3299s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f3300t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f3301u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3302v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3303w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f3304x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final k f3305y;
    public boolean z;

    public BottomSheetBehavior() {
        this.f3277a = 0;
        this.f3279b = true;
        this.f3291k = -1;
        this.f3292l = -1;
        this.A = new d(this, 0);
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = 4;
        this.Q = 0.1f;
        this.W = new ArrayList();
        this.f3282c0 = new SparseIntArray();
        this.f3284d0 = new b(this);
    }

    public static View u(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = y0.f7923a;
        if (n0.p(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View viewU = u(viewGroup.getChildAt(i9));
                if (viewU != null) {
                    return viewU;
                }
            }
        }
        return null;
    }

    public static int v(int i9, int i10, int i11, int i12) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, i10, i12);
        if (i11 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i11), 1073741824);
        }
        if (size != 0) {
            i11 = Math.min(size, i11);
        }
        return View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE);
    }

    public final void A(int i9) {
        if (this.L == i9) {
            return;
        }
        this.L = i9;
        if (i9 != 4 && i9 != 3 && i9 != 6) {
            boolean z = this.I;
        }
        WeakReference weakReference = this.U;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        if (i9 == 3) {
            F(true);
        } else if (i9 == 6 || i9 == 5 || i9 == 4) {
            F(false);
        }
        E(i9, true);
        ArrayList arrayList = this.W;
        if (arrayList.size() <= 0) {
            D();
        } else {
            a2.a.v(arrayList.get(0));
            throw null;
        }
    }

    public final boolean B(View view, float f9) {
        if (this.J) {
            return true;
        }
        if (view.getTop() < this.G) {
            return false;
        }
        return Math.abs(((f9 * this.Q) + ((float) view.getTop())) - ((float) this.G)) / ((float) s()) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r3 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        A(2);
        E(r4, true);
        r2.A.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (r1.o(r3.getLeft(), r0) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(View view, int i9, boolean z) {
        int iX = x(i9);
        e eVar = this.M;
        if (eVar != null) {
            if (!z) {
                int left = view.getLeft();
                eVar.f10987r = view;
                eVar.f10972c = -1;
                boolean zH = eVar.h(left, iX, 0, 0);
                if (!zH && eVar.f10970a == 0 && eVar.f10987r != null) {
                    eVar.f10987r = null;
                }
            }
        }
        A(i9);
    }

    public final void D() {
        View view;
        int i9;
        i iVar;
        p0 p0Var;
        int iA;
        WeakReference weakReference = this.U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        y0.m(view, 524288);
        y0.i(view, 0);
        y0.m(view, 262144);
        y0.i(view, 0);
        y0.m(view, 1048576);
        y0.i(view, 0);
        SparseIntArray sparseIntArray = this.f3282c0;
        int i10 = sparseIntArray.get(0, -1);
        if (i10 != -1) {
            y0.m(view, i10);
            y0.i(view, 0);
            sparseIntArray.delete(0);
        }
        if (!this.f3279b && this.L != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            p0 p0Var2 = new p0();
            p0Var2.f1840t = this;
            p0Var2.f1839s = 6;
            ArrayList arrayListE = y0.e(view);
            int i11 = 0;
            while (true) {
                if (i11 >= arrayListE.size()) {
                    int i12 = -1;
                    int i13 = 0;
                    while (true) {
                        int[] iArr = y0.f7927e;
                        if (i13 >= iArr.length || i12 != -1) {
                            break;
                        }
                        int i14 = iArr[i13];
                        boolean z = true;
                        for (int i15 = 0; i15 < arrayListE.size(); i15++) {
                            z &= ((i) arrayListE.get(i15)).a() != i14;
                        }
                        if (z) {
                            i12 = i14;
                        }
                        i13++;
                    }
                    iA = i12;
                    break;
                }
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((i) arrayListE.get(i11)).f8461a).getLabel())) {
                    iA = ((i) arrayListE.get(i11)).a();
                    break;
                }
                i11++;
            }
            if (iA != -1) {
                i iVar2 = new i(null, iA, string, p0Var2, null);
                View.AccessibilityDelegate accessibilityDelegateC = y0.c(view);
                c cVar = accessibilityDelegateC == null ? null : accessibilityDelegateC instanceof r2.a ? ((r2.a) accessibilityDelegateC).f7813a : new c(accessibilityDelegateC);
                if (cVar == null) {
                    cVar = new c();
                }
                y0.p(view, cVar);
                y0.m(view, iVar2.a());
                y0.e(view).add(iVar2);
                y0.i(view, 0);
            }
            sparseIntArray.put(0, iA);
        }
        if (this.I && this.L != 5) {
            i iVar3 = i.f8456l;
            p0 p0Var3 = new p0();
            p0Var3.f1840t = this;
            p0Var3.f1839s = 5;
            y0.n(view, iVar3, p0Var3);
        }
        int i16 = this.L;
        if (i16 != 3) {
            if (i16 == 4) {
                i9 = this.f3279b ? 3 : 6;
                iVar = i.f8454j;
                p0Var = new p0();
            } else {
                if (i16 != 6) {
                    return;
                }
                i iVar4 = i.f8455k;
                p0 p0Var4 = new p0();
                p0Var4.f1840t = this;
                p0Var4.f1839s = 4;
                y0.n(view, iVar4, p0Var4);
                iVar = i.f8454j;
                p0Var = new p0();
                p0Var.f1840t = this;
                p0Var.f1839s = 3;
            }
            y0.n(view, iVar, p0Var);
        }
        i9 = this.f3279b ? 4 : 6;
        iVar = i.f8455k;
        p0Var = new p0();
        p0Var.f1840t = this;
        p0Var.f1839s = i9;
        y0.n(view, iVar, p0Var);
    }

    public final void E(int i9, boolean z) {
        ValueAnimator valueAnimator;
        if (i9 == 2) {
            return;
        }
        boolean z8 = this.L == 3 && (this.f3304x || w() == 0);
        if (this.z == z8 || this.f3289i == null) {
            return;
        }
        this.z = z8;
        if (!z || (valueAnimator = this.B) == null) {
            ValueAnimator valueAnimator2 = this.B;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.B.cancel();
            }
            this.f3289i.n(this.z ? 0.0f : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.B.reverse();
            return;
        }
        float f9 = z8 ? 0.0f : 1.0f;
        this.B.setFloatValues(1.0f - f9, f9);
        this.B.start();
    }

    public final void F(boolean z) {
        WeakReference weakReference = this.U;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.f3280b0 != null) {
                    return;
                } else {
                    this.f3280b0 = new HashMap(childCount);
                }
            }
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = coordinatorLayout.getChildAt(i9);
                if (childAt != this.U.get() && z) {
                    this.f3280b0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z) {
                return;
            }
            this.f3280b0 = null;
        }
    }

    public final void G() {
        View view;
        if (this.U != null) {
            r();
            if (this.L != 4 || (view = (View) this.U.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // f2.a
    public final void c(f2.d dVar) {
        this.U = null;
        this.M = null;
    }

    @Override // f2.a
    public final void e() {
        this.U = null;
        this.M = null;
    }

    @Override // f2.a
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        e eVar;
        if (!view.isShown() || !this.K) {
            this.N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Y = -1;
            VelocityTracker velocityTracker = this.X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.X = null;
            }
        }
        if (this.X == null) {
            this.X = VelocityTracker.obtain();
        }
        this.X.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x8 = (int) motionEvent.getX();
            this.Z = (int) motionEvent.getY();
            if (this.L != 2) {
                WeakReference weakReference = this.V;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.o(view2, x8, this.Z)) {
                    this.Y = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f3278a0 = true;
                }
            }
            this.N = this.Y == -1 && !coordinatorLayout.o(view, x8, this.Z);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f3278a0 = false;
            this.Y = -1;
            if (this.N) {
                this.N = false;
                return false;
            }
        }
        if (!this.N && (eVar = this.M) != null && eVar.p(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.V;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.N || this.L == 1 || coordinatorLayout.o(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.M == null || Math.abs(((float) this.Z) - motionEvent.getY()) <= ((float) this.M.f10971b)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0188 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x0189  */
    @Override // f2.a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        int iW;
        ArrayList arrayList;
        WeakHashMap weakHashMap = y0.f7923a;
        if (h0.b(coordinatorLayout) && !h0.b(view)) {
            view.setFitsSystemWindows(true);
        }
        int i10 = 3;
        if (this.U == null) {
            this.f3287g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            int i11 = Build.VERSION.SDK_INT;
            boolean z = (i11 < 29 || this.f3294n || this.f3286f) ? false : true;
            if (this.f3295o || this.f3296p || this.f3297q || this.f3299s || this.f3300t || this.f3301u || z) {
                j0 j0Var = new j0(this, z, i10);
                int iF = i0.f(view);
                int paddingTop = view.getPaddingTop();
                int iE = i0.e(view);
                int paddingBottom = view.getPaddingBottom();
                l0 l0Var = new l0();
                l0Var.f1802a = iF;
                l0Var.f1803b = paddingTop;
                l0Var.f1804c = iE;
                l0Var.f1805d = paddingBottom;
                n0.u(view, new g4.b(j0Var, 14, l0Var));
                if (k0.b(view)) {
                    r2.l0.c(view);
                } else {
                    view.addOnAttachStateChangeListener(new l());
                }
            }
            c5.e eVar = new c5.e(view);
            if (i11 >= 30) {
                view.setWindowInsetsAnimationCallback(new r1(eVar));
            } else {
                Object tag = view.getTag(R.id.tag_on_apply_window_listener);
                View.OnApplyWindowInsetsListener p1Var = new p1(view, eVar);
                view.setTag(R.id.tag_window_insets_animation_callback, p1Var);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(p1Var);
                }
            }
            this.U = new WeakReference(view);
            g gVar = this.f3289i;
            if (gVar != null) {
                h0.q(view, gVar);
                g gVar2 = this.f3289i;
                float fI = this.H;
                if (fI == -1.0f) {
                    fI = n0.i(view);
                }
                gVar2.l(fI);
            } else {
                ColorStateList colorStateList = this.f3290j;
                if (colorStateList != null) {
                    y0.r(view, colorStateList);
                }
            }
            D();
            if (h0.c(view) == 0) {
                h0.s(view, 1);
            }
        }
        if (this.M == null) {
            this.M = new e(coordinatorLayout.getContext(), coordinatorLayout, this.f3284d0);
        }
        int top = view.getTop();
        coordinatorLayout.q(view, i9);
        this.S = coordinatorLayout.getWidth();
        this.T = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.R = height;
        int i12 = this.T;
        int i13 = i12 - height;
        int i14 = this.f3303w;
        if (i13 < i14) {
            if (this.f3298r) {
                this.R = i12;
            } else {
                this.R = i12 - i14;
            }
        }
        this.D = Math.max(0, i12 - this.R);
        this.E = (int) ((1.0f - this.F) * this.T);
        r();
        int i15 = this.L;
        if (i15 == 3) {
            iW = w();
        } else if (i15 == 6) {
            iW = this.E;
        } else {
            if (!this.I || i15 != 5) {
                if (i15 == 4) {
                    iW = this.G;
                } else if (i15 == 1 || i15 == 2) {
                    y0.k(view, top - view.getTop());
                }
                E(this.L, false);
                this.V = new WeakReference(u(view));
                arrayList = this.W;
                if (arrayList.size() <= 0) {
                    return true;
                }
                a2.a.v(arrayList.get(0));
                throw null;
            }
            iW = this.T;
        }
        y0.k(view, iW);
        E(this.L, false);
        this.V = new WeakReference(u(view));
        arrayList = this.W;
        if (arrayList.size() <= 0) {
            return true;
        }
        a2.a.v(arrayList.get(0));
        throw null;
    }

    @Override // f2.a
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(v(i9, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, this.f3291k, marginLayoutParams.width), v(i11, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f3292l, marginLayoutParams.height));
        return true;
    }

    @Override // f2.a
    public final boolean i(View view) {
        WeakReference weakReference = this.V;
        return (weakReference == null || view != weakReference.get() || this.L == 3) ? false : true;
    }

    @Override // f2.a
    public final void j(View view, View view2, int i9, int[] iArr, int i10) {
        if (i10 == 1) {
            return;
        }
        WeakReference weakReference = this.V;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i11 = top - i9;
        if (i9 > 0) {
            if (i11 < w()) {
                int iW = top - w();
                iArr[1] = iW;
                y0.k(view, -iW);
                A(3);
            } else {
                if (!this.K) {
                    return;
                }
                iArr[1] = i9;
                y0.k(view, -i9);
                A(1);
            }
        } else if (i9 < 0 && !view2.canScrollVertically(-1)) {
            int i12 = this.G;
            if (i11 > i12 && !this.I) {
                int i13 = top - i12;
                iArr[1] = i13;
                y0.k(view, -i13);
                A(4);
            } else {
                if (!this.K) {
                    return;
                }
                iArr[1] = i9;
                y0.k(view, -i9);
                A(1);
            }
        }
        t(view.getTop());
        this.O = i9;
        this.P = true;
    }

    @Override // f2.a
    public final void k(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11, int[] iArr) {
    }

    @Override // f2.a
    public final void m(View view, Parcelable parcelable) {
        c5.c cVar = (c5.c) parcelable;
        int i9 = this.f3277a;
        if (i9 != 0) {
            if (i9 == -1 || (i9 & 1) == 1) {
                this.f3285e = cVar.f2717v;
            }
            if (i9 == -1 || (i9 & 2) == 2) {
                this.f3279b = cVar.f2718w;
            }
            if (i9 == -1 || (i9 & 4) == 4) {
                this.I = cVar.f2719x;
            }
            if (i9 == -1 || (i9 & 8) == 8) {
                this.J = cVar.f2720y;
            }
        }
        int i10 = cVar.f2716u;
        if (i10 == 1 || i10 == 2) {
            this.L = 4;
        } else {
            this.L = i10;
        }
    }

    @Override // f2.a
    public final Parcelable n(View view) {
        return new c5.c(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // f2.a
    public final boolean o(View view, int i9, int i10) {
        this.O = 0;
        this.P = false;
        return (i9 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    @Override // f2.a
    public final void p(View view, View view2, int i9) {
        int top;
        int top2;
        int i10;
        float yVelocity;
        int i11 = 3;
        if (view.getTop() == w()) {
            A(3);
            return;
        }
        WeakReference weakReference = this.V;
        if (weakReference != null && view2 == weakReference.get() && this.P) {
            if (this.O > 0) {
                if (!this.f3279b && view.getTop() > this.E) {
                    i11 = 6;
                }
            } else if (this.I) {
                VelocityTracker velocityTracker = this.X;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.f3281c);
                    yVelocity = this.X.getYVelocity(this.Y);
                }
                if (B(view, yVelocity)) {
                    i11 = 5;
                } else if (this.O == 0) {
                    top2 = view.getTop();
                    if (this.f3279b) {
                        i10 = this.E;
                        if (top2 < i10) {
                            if (top2 >= Math.abs(top2 - this.G)) {
                            }
                        } else if (Math.abs(top2 - i10) < Math.abs(top2 - this.G)) {
                            i11 = 4;
                        }
                        i11 = 6;
                    } else if (Math.abs(top2 - this.D) >= Math.abs(top2 - this.G)) {
                        i11 = 4;
                    }
                } else {
                    if (!this.f3279b) {
                        top = view.getTop();
                        if (Math.abs(top - this.E) < Math.abs(top - this.G)) {
                            i11 = 6;
                        }
                    }
                    i11 = 4;
                }
            } else if (this.O == 0) {
                top2 = view.getTop();
                if (this.f3279b) {
                    i10 = this.E;
                    if (top2 < i10) {
                        if (top2 >= Math.abs(top2 - this.G)) {
                        }
                    } else if (Math.abs(top2 - i10) < Math.abs(top2 - this.G)) {
                        i11 = 4;
                    }
                    i11 = 6;
                } else if (Math.abs(top2 - this.D) >= Math.abs(top2 - this.G)) {
                    i11 = 4;
                }
            } else {
                if (!this.f3279b) {
                    top = view.getTop();
                    if (Math.abs(top - this.E) < Math.abs(top - this.G)) {
                        i11 = 6;
                    }
                }
                i11 = 4;
            }
            C(view, i11, false);
            this.P = false;
        }
    }

    @Override // f2.a
    public final boolean q(View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i9 = this.L;
        if (i9 == 1 && actionMasked == 0) {
            return true;
        }
        e eVar = this.M;
        if (eVar != null && (this.K || i9 == 1)) {
            eVar.j(motionEvent);
        }
        if (actionMasked == 0) {
            this.Y = -1;
            VelocityTracker velocityTracker = this.X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.X = null;
            }
        }
        if (this.X == null) {
            this.X = VelocityTracker.obtain();
        }
        this.X.addMovement(motionEvent);
        if (this.M != null && ((this.K || this.L == 1) && actionMasked == 2 && !this.N)) {
            float fAbs = Math.abs(this.Z - motionEvent.getY());
            e eVar2 = this.M;
            if (fAbs > eVar2.f10971b) {
                eVar2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.N;
    }

    public final void r() {
        int iS = s();
        if (this.f3279b) {
            this.G = Math.max(this.T - iS, this.D);
        } else {
            this.G = this.T - iS;
        }
    }

    public final int s() {
        int i9;
        if (this.f3286f) {
            return Math.min(Math.max(this.f3287g, this.T - ((this.S * 9) / 16)), this.R) + this.f3302v;
        }
        return (this.f3294n || this.f3295o || (i9 = this.f3293m) <= 0) ? this.f3285e + this.f3302v : Math.max(this.f3285e, i9 + this.f3288h);
    }

    public final void t(int i9) {
        if (((View) this.U.get()) != null) {
            ArrayList arrayList = this.W;
            if (arrayList.isEmpty()) {
                return;
            }
            int i10 = this.G;
            if (i9 <= i10 && i10 != w()) {
                w();
            }
            if (arrayList.size() <= 0) {
                return;
            }
            a2.a.v(arrayList.get(0));
            throw null;
        }
    }

    public final int w() {
        if (this.f3279b) {
            return this.D;
        }
        return Math.max(this.C, this.f3298r ? 0 : this.f3303w);
    }

    public final int x(int i9) {
        if (i9 == 3) {
            return w();
        }
        if (i9 == 4) {
            return this.G;
        }
        if (i9 == 5) {
            return this.T;
        }
        if (i9 == 6) {
            return this.E;
        }
        throw new IllegalArgumentException(a2.a.k("Invalid state to get top offset: ", i9));
    }

    public final void y(int i9) {
        if (i9 == -1) {
            if (this.f3286f) {
                return;
            } else {
                this.f3286f = true;
            }
        } else {
            if (!this.f3286f && this.f3285e == i9) {
                return;
            }
            this.f3286f = false;
            this.f3285e = Math.max(0, i9);
        }
        G();
    }

    public final void z(int i9) {
        if (i9 == 1 || i9 == 2) {
            throw new IllegalArgumentException(a2.a.q(new StringBuilder("STATE_"), i9 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        int i10 = 5;
        if (!this.I && i9 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i9);
            return;
        }
        int i11 = (i9 == 6 && this.f3279b && x(i9) <= this.D) ? 3 : i9;
        WeakReference weakReference = this.U;
        if (weakReference == null || weakReference.get() == null) {
            A(i9);
            return;
        }
        View view = (View) this.U.get();
        androidx.activity.g gVar = new androidx.activity.g(i11, i10, this, view);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = y0.f7923a;
            if (k0.b(view)) {
                view.post(gVar);
                return;
            }
        }
        gVar.run();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int dimensionPixelOffset;
        int i9;
        super(0);
        this.f3277a = 0;
        this.f3279b = true;
        this.f3291k = -1;
        this.f3292l = -1;
        this.A = new d(this, 0);
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = 4;
        this.Q = 0.1f;
        this.W = new ArrayList();
        this.f3282c0 = new SparseIntArray();
        this.f3284d0 = new b(this);
        this.f3288h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y4.a.f10820b);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f3290j = c6.l(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.f3305y = k.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        k kVar = this.f3305y;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.f3289i = gVar;
            gVar.j(context);
            ColorStateList colorStateList = this.f3290j;
            if (colorStateList != null) {
                this.f3289i.m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f3289i.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.B.addUpdateListener(new c5.a(0, this));
        this.H = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f3291k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f3292l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue == null || (i9 = typedValuePeekValue.data) != -1) {
            y(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        } else {
            y(i9);
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(8, false);
        if (this.I != z) {
            this.I = z;
            if (!z && this.L == 5) {
                z(4);
            }
            D();
        }
        this.f3294n = typedArrayObtainStyledAttributes.getBoolean(13, false);
        boolean z8 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f3279b != z8) {
            this.f3279b = z8;
            if (this.U != null) {
                r();
            }
            A((this.f3279b && this.L == 6) ? 3 : this.L);
            E(this.L, true);
            D();
        }
        this.J = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.K = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.f3277a = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f9 = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f9 <= 0.0f || f9 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.F = f9;
        if (this.U != null) {
            this.E = (int) ((1.0f - f9) * this.T);
        }
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
            if (dimensionPixelOffset < 0) {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        } else {
            dimensionPixelOffset = typedValuePeekValue2.data;
            if (dimensionPixelOffset < 0) {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        }
        this.C = dimensionPixelOffset;
        E(this.L, true);
        this.f3283d = typedArrayObtainStyledAttributes.getInt(11, 500);
        this.f3295o = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.f3296p = typedArrayObtainStyledAttributes.getBoolean(18, false);
        this.f3297q = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.f3298r = typedArrayObtainStyledAttributes.getBoolean(20, true);
        this.f3299s = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f3300t = typedArrayObtainStyledAttributes.getBoolean(15, false);
        this.f3301u = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.f3304x = typedArrayObtainStyledAttributes.getBoolean(23, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f3281c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
