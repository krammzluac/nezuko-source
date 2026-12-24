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
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import c5.d;
import com.nezukosamp.game.R;
import f2.a;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import r2.h0;
import r2.k0;
import r2.n0;
import r2.y0;
import s2.i;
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
    public final void c(f2.d r8) {
        this.f3430o = null;
        this.f3424i = null;
    }

    @Override // f2.a
    public final void e() {
        this.f3430o = null;
        this.f3424i = null;
    }

    @Override // f2.a
    public final boolean f(CoordinatorLayout r8, View r9, MotionEvent r10) {
        if (r9.isShown() == true) goto L7;
        if (y0.d(r9) != null) goto L7;
    L36:
        this.f3425j = true;
        return false;
    L7:
        if (this.f3422g == false) goto L36;
        int r11 = r10.getActionMasked();
        if (r11 != 0) goto L14;
        VelocityTracker r12 = this.f3433r;
        if (r12 == null) goto L14;
        r12.recycle();
        this.f3433r = null;
    L14:
        if (this.f3433r != null) goto L16;
        this.f3433r = VelocityTracker.obtain();
    L16:
        this.f3433r.addMovement(r10);
        if (r11 == 0) goto L26;
        if (r11 == 1) goto L23;
        if (r11 == 3) goto L23;
    L28:
        if (this.f3425j == true) goto L34;
        e r13 = this.f3424i;
        if (r13 == null) goto L34;
        if (r13.p(r10) == false) goto L34;
        return true;
    L34:
        return false;
    L23:
        if (this.f3425j == false) goto L28;
        this.f3425j = false;
        return false;
    L26:
        this.f3434s = (int) r10.getX();
        goto L28
    }

    @Override // f2.a
    public final boolean g(CoordinatorLayout r8, View r9, int r10) {
        WeakHashMap r11 = y0.f7923a;
        if (h0.b(r8) == true) goto L5;
    L7:
        int r12 = 0;
        if (this.f3430o != null) goto L32;
        this.f3430o = new WeakReference(r9);
        g r13 = this.f3417b;
        if (r13 == null) goto L15;
        h0.q(r9, r13);
        g r14 = this.f3417b;
        float r15 = this.f3421f;
        if (r15 != (-1.0f)) goto L14;
        r15 = n0.i(r9);
    L14:
        r14.l(r15);
    L19:
        if (this.f3423h != 5) goto L21;
        int r16 = 4;
    L23:
        if (r9.getVisibility() == r16) goto L25;
        r9.setVisibility(r16);
    L25:
        u();
        if (h0.c(r9) != 0) goto L29;
        h0.s(r9, 1);
    L29:
        if (y0.d(r9) != null) goto L32;
        y0.q(r9, r9.getResources().getString(R.string.side_sheet_accessibility_pane_title));
        goto L32
    L21:
        r16 = 0;
        goto L23
    L15:
        ColorStateList r17 = this.f3418c;
        if (r17 == null) goto L19;
        y0.r(r9, r17);
    L32:
        if (this.f3424i != null) goto L34;
        this.f3424i = new e(r8.getContext(), r8, this.f3436u);
    L34:
        z r18 = this.f3416a;
        r18.getClass();
        int r19 = r9.getLeft() - ((SideSheetBehavior) r18.f10818t).f3429n;
        r8.q(r9, r10);
        this.f3428m = r8.getWidth();
        this.f3427l = r9.getWidth();
        ViewGroup.MarginLayoutParams r20 = (ViewGroup.MarginLayoutParams) r9.getLayoutParams();
        if (r20 == null) goto L37;
        getClass();
        int r21 = r20.rightMargin;
    L38:
        this.f3429n = r21;
        int r22 = this.f3423h;
        if (r22 != 1) goto L41;
    L48:
        z r23 = this.f3416a;
        r23.getClass();
        r12 = r19 - (r9.getLeft() - ((SideSheetBehavior) r23.f10818t).f3429n);
    L49:
        y0.j(r9, r12);
        if (this.f3431p != null) goto L56;
        int r24 = this.f3432q;
        if (r24 == (-1)) goto L56;
        View r25 = r8.findViewById(r24);
        if (r25 == null) goto L56;
        this.f3431p = new WeakReference(r25);
    L56:
        Iterator r26 = this.f3435t.iterator();
    L58:
        if (r26.hasNext() == false) goto L60;
        a2.a.v(r26.next());
        goto L58
    L60:
        return true;
    L41:
        if (r22 == 2) goto L48;
        if (r22 == 3) goto L49;
        if (r22 != 5) goto L47;
        r12 = h();
        goto L49
    L47:
        throw new IllegalStateException("Unexpected value: " + this.f3423h);
    L37:
        r21 = 0;
        goto L38
    L5:
        if (h0.b(r9) == true) goto L7;
        r9.setFitsSystemWindows(true);
        goto L7
    }

    @Override // f2.a
    public final boolean h(CoordinatorLayout r8, View r9, int r10, int r11, int r12) {
        ViewGroup.MarginLayoutParams r13 = (ViewGroup.MarginLayoutParams) r9.getLayoutParams();
        int r14 = r8.getPaddingLeft();
        int r15 = ViewGroup.getChildMeasureSpec(r10, (((r8.getPaddingRight() + r14) + r13.leftMargin) + r13.rightMargin) + r11, r13.width);
        int r16 = r8.getPaddingTop();
        r9.measure(r15, ViewGroup.getChildMeasureSpec(r12, ((r8.getPaddingBottom() + r16) + r13.topMargin) + r13.bottomMargin, r13.height));
        return true;
    }

    @Override // f2.a
    public final void m(View r8, Parcelable r9) {
        int r10 = ((c) r9).f8804u;
        if (r10 != 1) goto L5;
    L6:
        r10 = 5;
    L7:
        this.f3423h = r10;
        return;
    L5:
        if (r10 != 2) goto L7;
        goto L6
    }

    @Override // f2.a
    public final Parcelable n(View r8) {
        return new c(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // f2.a
    public final boolean q(View r8, MotionEvent r9) {
        if (r8.isShown() == true) goto L6;
        return false;
    L6:
        int r10 = r9.getActionMasked();
        if (this.f3423h != 1) goto L11;
        if (r10 != 0) goto L11;
        return true;
    L11:
        if (s() == false) goto L13;
        j(r9);
    L13:
        if (r10 != 0) goto L18;
        VelocityTracker r11 = this.f3433r;
        if (r11 == null) goto L18;
        r11.recycle();
        this.f3433r = null;
    L18:
        if (this.f3433r != null) goto L20;
        this.f3433r = VelocityTracker.obtain();
    L20:
        this.f3433r.addMovement(r9);
        if (s() == false) goto L33;
        if (r10 != 2) goto L33;
        if (this.f3425j == true) goto L33;
        if (s() == false) goto L33;
        float r12 = Math.abs(this.f3434s - r9.getX());
        e r13 = this.f3424i;
        if (r12 <= r13.f10971b) goto L33;
        r13.b(r8, r9.getPointerId(r9.getActionIndex()));
    L33:
        return !this.f3425j;
    }

    public final void r(int r8) {
        if (this.f3423h != r8) goto L5;
        return;
    L5:
        this.f3423h = r8;
        WeakReference r9 = this.f3430o;
        if (r9 != null) goto L8;
        return;
    L8:
        View r10 = (View) r9.get();
        if (r10 != null) goto L12;
        return;
    L12:
        if (this.f3423h != 5) goto L14;
        int r11 = 4;
    L16:
        if (r10.getVisibility() == r11) goto L18;
        r10.setVisibility(r11);
    L18:
        Iterator r12 = this.f3435t.iterator();
        if (r12.hasNext() == true) goto L22;
        u();
        return;
    L22:
        a2.a.v(r12.next());
        throw null;
    L14:
        r11 = 0;
        goto L16
    }

    public final boolean s() {
        if (this.f3424i != null) goto L5;
    L9:
        return false;
    L5:
        if (this.f3422g == false) goto L7;
        return true;
    L7:
        if (this.f3423h != 1) goto L9;
        return true;
    }

    public final void t(View r8, int r9, boolean r10) {
        z r11 = this.f3416a;
        SideSheetBehavior r12 = (SideSheetBehavior) r11.f10818t;
        if (r9 != 3) goto L5;
        int r13 = r12.f3416a.e();
    L10:
        e r14 = ((SideSheetBehavior) r11.f10818t).f3424i;
        if (r14 == null) goto L25;
        if (r10 == true) goto L14;
        int r15 = r8.getTop();
        r14.f10987r = r8;
        r14.f10972c = -1;
        boolean r16 = r14.h(r13, r15, 0, 0);
        if (r16 == false) goto L19;
    L23:
        if (r16 == false) goto L25;
    L24:
        r(2);
        a(r9);
        return;
    L19:
        if (r14.f10970a != 0) goto L23;
        if (r14.f10987r == null) goto L23;
        r14.f10987r = null;
        goto L23
    L14:
        if (r14.o(r13, r8.getTop()) == true) goto L24;
    L25:
        r(r9);
        return;
    L5:
        if (r9 != 5) goto L7;
        r13 = r12.f3416a.h();
        goto L10
    L7:
        r12.getClass();
        throw new IllegalArgumentException(a2.a.k("Invalid state to get outer edge offset: ", r9));
    }

    public final void u() {
        WeakReference r8 = this.f3430o;
        if (r8 != null) goto L5;
        return;
    L5:
        View r9 = (View) r8.get();
        if (r9 != null) goto L8;
        return;
    L8:
        y0.m(r9, 262144);
        y0.i(r9, 0);
        y0.m(r9, 1048576);
        y0.i(r9, 0);
        final int r10 = 5;
        if (this.f3423h == 5) goto L11;
        y0.n(r9, i.f8456l, new t5.a(this, r10));
    L11:
        final int r11 = 3;
        if (this.f3423h == 3) goto L15;
        y0.n(r9, i.f8454j, new t5.a(this, r11));
        return;
    }

    public SideSheetBehavior(Context r8, AttributeSet r9) {
        super(0);
        this.f3420e = new d(this);
        this.f3422g = true;
        this.f3423h = 5;
        this.f3426k = 0.1f;
        this.f3432q = -1;
        this.f3435t = new LinkedHashSet();
        this.f3436u = new b(this);
        TypedArray r10 = r8.obtainStyledAttributes(r9, y4.a.C);
        if (r10.hasValue(3) == false) goto L6;
        this.f3418c = c6.l(r8, r10, 3);
    L6:
        if (r10.hasValue(6) == false) goto L9;
        this.f3419d = k.b(r8, r9, 0, R.style.Widget_Material3_SideSheet).a();
    L9:
        if (r10.hasValue(5) == false) goto L20;
        int r11 = r10.getResourceId(5, -1);
        this.f3432q = r11;
        WeakReference r12 = this.f3431p;
        if (r12 == null) goto L13;
        r12.clear();
    L13:
        this.f3431p = null;
        WeakReference r13 = this.f3430o;
        if (r13 == null) goto L20;
        View r14 = (View) r13.get();
        if (r11 == (-1)) goto L20;
        WeakHashMap r15 = y0.f7923a;
        if (k0.c(r14) == false) goto L20;
        r14.requestLayout();
    L20:
        k r16 = this.f3419d;
        if (r16 == null) goto L27;
        g r17 = new g(r16);
        this.f3417b = r17;
        r17.j(r8);
        ColorStateList r18 = this.f3418c;
        if (r18 == null) goto L26;
        m(r18);
        goto L27
    L26:
        TypedValue r19 = new TypedValue();
        r8.getTheme().resolveAttribute(android.R.attr.colorBackground, r19, true);
        setTint(r19.data);
    L27:
        this.f3421f = r10.getDimension(2, -1.0f);
        this.f3422g = r10.getBoolean(4, true);
        r10.recycle();
        if (this.f3416a != null) goto L31;
        this.f3416a = new z(this);
    L31:
        ViewConfiguration.get(r8).getScaledMaximumFlingVelocity();
    }
}
