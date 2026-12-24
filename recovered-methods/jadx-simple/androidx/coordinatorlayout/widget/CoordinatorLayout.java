package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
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
import androidx.compose.ui.platform.v1;
import com.nezukosamp.game.R;
import d.g0;
import e2.a;
import f2.b;
import f2.c;
import f2.e;
import f2.f;
import f2.g;
import h.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.WeakHashMap;
import o.k;
import q2.d;
import r2.h0;
import r2.i0;
import r2.i2;
import r2.l0;
import r2.n0;
import r2.v;
import r2.w;
import r2.x;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements v, w {
    public static final String L = null;
    public static final Class[] M = null;
    public static final ThreadLocal N = null;
    public static final c0.v O = null;
    public static final d P = null;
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

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f1173s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final h f1174t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f1175u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f1176v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int[] f1177w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f1178x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1179y;
    public boolean z;

    static {
        Package r8 = CoordinatorLayout.class.getPackage();
        if (r8 == null) goto L5;
        String r9 = r8.getName();
    L6:
        L = r9;
        O = new c0.v(3);
        M = new Class[]{Context.class, AttributeSet.class};
        N = new ThreadLocal();
        P = new d();
        return;
    L5:
        r9 = null;
        goto L6
    }

    public CoordinatorLayout(Context r8, AttributeSet r9) {
        super(r8, r9, R.attr.coordinatorLayoutStyle);
        this.f1173s = new ArrayList();
        this.f1174t = new h(2);
        this.f1175u = new ArrayList();
        this.f1176v = new ArrayList();
        this.f1177w = new int[2];
        this.f1178x = new int[2];
        this.K = new x();
        int[] r10 = a.f4165a;
        int r11 = 0;
        TypedArray r12 = r8.obtainStyledAttributes(r9, r10, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT < 29) goto L5;
        v1.n(this, r8, r10, r9, r12);
    L5:
        int r13 = r12.getResourceId(0, 0);
        if (r13 == 0) goto L10;
        Resources r14 = r8.getResources();
        int[] r15 = r14.getIntArray(r13);
        this.A = r15;
        float r16 = r14.getDisplayMetrics().density;
        int r17 = r15.length;
    L8:
        if (r11 >= r17) goto L10;
        int[] r18 = this.A;
        r18[r11] = (int) (r18[r11] * r16);
        r11 = r11 + 1;
    L10:
        this.H = r12.getDrawable(1);
        r12.recycle();
        w();
        super.setOnHierarchyChangeListener(new c(this));
        WeakHashMap r19 = y0.f7923a;
        if (h0.c(this) != 0) goto L15;
        h0.s(this, 1);
        return;
    }

    public static Rect g() {
        Rect r8 = (Rect) P.a();
        if (r8 == null) goto L5;
        return r8;
    L5:
        return new Rect();
    }

    public static void l(int r8, Rect r9, Rect r10, f2.d r11, int r12, int r13) {
        int r14 = r11.f4336c;
        if (r14 != 0) goto L5;
        r14 = 17;
    L5:
        int r15 = Gravity.getAbsoluteGravity(r14, r8);
        int r16 = r11.f4337d;
        if ((r16 & 7) != 0) goto L9;
        r16 = r16 | 8388611;
    L9:
        if ((r16 & 112) != 0) goto L11;
        r16 = r16 | 48;
    L11:
        int r17 = Gravity.getAbsoluteGravity(r16, r8);
        int r18 = r15 & 7;
        int r19 = r15 & 112;
        int r20 = r17 & 7;
        int r21 = r17 & 112;
        if (r20 == 1) goto L16;
        if (r20 == 5) goto L15;
        int r22 = r9.left;
    L18:
        if (r21 == 16) goto L22;
        if (r21 == 80) goto L21;
        int r23 = r9.top;
    L23:
        if (r18 == 1) goto L26;
        if (r18 == 5) goto L27;
        r22 = r22 - r12;
    L27:
        if (r19 == 16) goto L30;
        if (r19 == 80) goto L31;
        r23 = r23 - r13;
    L31:
        r10.set(r22, r23, r12 + r22, r13 + r23);
        return;
    L30:
        r23 = r23 - (r13 / 2);
        goto L31
    L26:
        r22 = r22 - (r12 / 2);
        goto L27
    L21:
        r23 = r9.bottom;
        goto L23
    L22:
        r23 = r9.top + (r9.height() / 2);
        goto L23
    L15:
        r22 = r9.right;
        goto L18
    L16:
        r22 = r9.left + (r9.width() / 2);
        goto L18
    }

    public static f2.d n(View r8) {
        f2.d r9 = (f2.d) r8.getLayoutParams();
        if (r9.f4335b == true) goto L22;
        Class<?> r10 = r8.getClass();
        b r11 = null;
    L5:
        if (r10 == null) goto L10;
        r11 = (b) r10.getAnnotation(b.class);
        if (r11 != null) goto L10;
        r10 = r10.getSuperclass();
    L10:
        if (r11 != null) goto L23;
    L21:
        r9.f4335b = true;
        goto L22
    L23:
        f2.a r12 = (f2.a) r11.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L19
        f2.a r13 = r9.f4334a;     // Catch: Exception -> L19
        if (r13 == r12) goto L21;
        if (r13 == null) goto L15;
        r13.e();     // Catch: Exception -> L19
    L15:
        r9.f4334a = r12;     // Catch: Exception -> L19
        r9.f4335b = true;     // Catch: Exception -> L19
        if (r12 == null) goto L21;
        r12.c(r9);     // Catch: Exception -> L19
    L19:
        e = move-exception;
        Log.e("CoordinatorLayout", "Default behavior class " + r11.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
    L22:
        return r9;
    }

    public static void u(View r8, int r9) {
        f2.d r10 = (f2.d) r8.getLayoutParams();
        int r11 = r10.f4342i;
        if (r11 == r9) goto L6;
        y0.j(r8, r9 - r11);
        r10.f4342i = r9;
        return;
    }

    public static void v(View r8, int r9) {
        f2.d r10 = (f2.d) r8.getLayoutParams();
        int r11 = r10.f4343j;
        if (r11 == r9) goto L6;
        y0.k(r8, r9 - r11);
        r10.f4343j = r9;
        return;
    }

    @Override // r2.v
    public final void a(View r8, View r9, int r10, int r11) {
        x r12 = this.K;
        if (r11 != 1) goto L5;
        r12.f7917b = r10;
    L6:
        this.C = r9;
        int r13 = getChildCount();
        int r14 = 0;
    L7:
        if (r14 >= r13) goto L9;
        ((f2.d) getChildAt(r14).getLayoutParams()).getClass();
        r14 = r14 + 1;
        goto L7
    L9:
        return;
    L5:
        r12.f7916a = r10;
        goto L6
    }

    @Override // r2.v
    public final void b(View r8, int r9) {
        x r10 = this.K;
        if (r9 != 1) goto L5;
        r10.f7917b = 0;
    L6:
        int r11 = getChildCount();
        int r12 = 0;
    L7:
        if (r12 >= r11) goto L21;
        View r13 = getChildAt(r12);
        f2.d r14 = (f2.d) r13.getLayoutParams();
        if (r14.a(r9) == false) goto L20;
        f2.a r15 = r14.f4334a;
        if (r15 == null) goto L14;
        r15.p(r13, r8, r9);
    L14:
        if (r9 == 0) goto L18;
        if (r9 != 1) goto L19;
        r14.f4348o = false;
    L19:
        r14.getClass();
        goto L20
    L18:
        r14.f4347n = false;
    L20:
        r12 = r12 + 1;
        goto L7
    L21:
        this.C = null;
        return;
    L5:
        r10.f7916a = 0;
        goto L6
    }

    @Override // r2.v
    public final void c(View r16, int r17, int r18, int[] r19, int r20) {
        int r8 = getChildCount();
        int r9 = 0;
        int r10 = 0;
        int r11 = 0;
        boolean r12 = false;
    L4:
        if (r9 >= r8) goto L22;
        View r13 = getChildAt(r9);
        if (r13.getVisibility() == 8) goto L21;
        f2.d r14 = (f2.d) r13.getLayoutParams();
        if (r14.a(r20) == false) goto L21;
        f2.a r15 = r14.f4334a;
        if (r15 == null) goto L21;
        int[] r21 = this.f1177w;
        r21[0] = 0;
        r21[1] = 0;
        r15.j(r13, r16, r18, r21, r20);
        if (r17 <= 0) goto L16;
        r10 = Math.max(r10, r21[0]);
    L17:
        if (r18 <= 0) goto L19;
        r11 = Math.max(r11, r21[1]);
    L20:
        r12 = true;
        goto L21
    L19:
        r11 = Math.min(r11, r21[1]);
        goto L20
    L16:
        r10 = Math.min(r10, r21[0]);
    L21:
        r9 = r9 + 1;
        goto L4
    L22:
        r19[0] = r10;
        r19[1] = r11;
        if (r12 == false) goto L31;
        p(1);
        return;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams r8) {
        if ((r8 instanceof f2.d) == true) goto L5;
    L7:
        return false;
    L5:
        if (super.checkLayoutParams(r8) == false) goto L7;
        return true;
    }

    @Override // r2.w
    public final void d(View r17, int r18, int r19, int r20, int r21, int r22, int[] r23) {
        int r8 = getChildCount();
        boolean r9 = false;
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
    L4:
        if (r10 >= r8) goto L24;
        View r13 = getChildAt(r10);
        if (r13.getVisibility() == 8) goto L23;
        f2.d r14 = (f2.d) r13.getLayoutParams();
        if (r14.a(r22) == false) goto L23;
        f2.a r15 = r14.f4334a;
        if (r15 == null) goto L23;
        int[] r16 = this.f1177w;
        r16[0] = 0;
        r16[1] = 0;
        r15.k(this, r13, r19, r20, r21, r16);
        if (r20 <= 0) goto L17;
        int r24 = Math.max(r11, r16[0]);
    L16:
        r11 = r24;
        if (r21 <= 0) goto L21;
        int r25 = Math.max(r12, r16[1]);
    L20:
        r12 = r25;
        r9 = true;
        goto L23
    L21:
        r25 = Math.min(r12, r16[1]);
        goto L20
    L17:
        r24 = Math.min(r11, r16[0]);
    L23:
        r10 = r10 + 1;
        goto L4
    L24:
        r23[0] = r23[0] + r11;
        r23[1] = r23[1] + r12;
        if (r9 == false) goto L33;
        p(1);
        return;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas r8, View r9, long r10) {
        f2.a r11 = ((f2.d) r9.getLayoutParams()).f4334a;
        if (r11 == null) goto L6;
        r11.getClass();
    L6:
        return super.drawChild(r8, r9, r10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] r8 = getDrawableState();
        Drawable r9 = this.H;
        if (r9 != null) goto L5;
        return;
    L5:
        if (r9.isStateful() == true) goto L7;
        return;
    L7:
        if (r9.setState(r8) == false) goto L12;
        invalidate();
        return;
    }

    @Override // r2.v
    public final void e(View r9, int r10, int r11, int r12, int r13, int r14) {
        d(r9, r10, r11, r12, r13, 0, this.f1178x);
    }

    @Override // r2.v
    public final boolean f(View r8, View r9, int r10, int r11) {
        int r12 = getChildCount();
        int r13 = 0;
        boolean r14 = false;
    L3:
        if (r13 >= r12) goto L21;
        View r15 = getChildAt(r13);
        if (r15.getVisibility() == 8) goto L20;
        f2.d r16 = (f2.d) r15.getLayoutParams();
        f2.a r17 = r16.f4334a;
        if (r17 == null) goto L15;
        boolean r18 = r17.o(r15, r10, r11);
        r14 = r14 | r18;
        if (r11 == 0) goto L14;
        if (r11 != 1) goto L20;
        r16.f4348o = r18;
        goto L20
    L14:
        r16.f4347n = r18;
        goto L20
    L15:
        if (r11 == 0) goto L19;
        if (r11 != 1) goto L20;
        r16.f4348o = false;
        goto L20
    L19:
        r16.f4347n = false;
    L20:
        r13 = r13 + 1;
        goto L3
    L21:
        return r14;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f2.d();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet r8) {
        return new f2.d(getContext(), r8);
    }

    public final List<View> getDependencySortedChildren() {
        s();
        return Collections.unmodifiableList(this.f1173s);
    }

    public final i2 getLastWindowInsets() {
        return this.F;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        x r8 = this.K;
        int r9 = r8.f7916a;
        return r8.f7917b | r9;
    }

    public Drawable getStatusBarBackground() {
        return this.H;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        int r8 = super.getSuggestedMinimumHeight();
        int r9 = getPaddingTop();
        return Math.max(r8, getPaddingBottom() + r9);
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        int r8 = super.getSuggestedMinimumWidth();
        int r9 = getPaddingLeft();
        return Math.max(r8, getPaddingRight() + r9);
    }

    public final void h(f2.d r8, Rect r9, int r10, int r11) {
        int r12 = getWidth();
        int r13 = getHeight();
        int r14 = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) r8).leftMargin, Math.min(r9.left, ((r12 - getPaddingRight()) - r10) - ((ViewGroup.MarginLayoutParams) r8).rightMargin));
        int r15 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) r8).topMargin, Math.min(r9.top, ((r13 - getPaddingBottom()) - r11) - ((ViewGroup.MarginLayoutParams) r8).bottomMargin));
        r9.set(r14, r15, r10 + r14, r11 + r15);
    }

    public final void i(View r8, Rect r9, boolean r10) {
        if (r8.isLayoutRequested() == false) goto L5;
    L11:
        r9.setEmpty();
        return;
    L5:
        if (r8.getVisibility() == 8) goto L11;
        if (r10 == false) goto L9;
        k(r8, r9);
        return;
    L9:
        r9.set(r8.getLeft(), r8.getTop(), r8.getRight(), r8.getBottom());
    }

    public final ArrayList j(View r8) {
        h r9 = this.f1174t;
        int r10 = ((k) r9.f4736d).f6805u;
        ArrayList r11 = null;
        int r12 = 0;
    L3:
        if (r12 >= r10) goto L12;
        ArrayList r13 = (ArrayList) ((k) r9.f4736d).j(r12);
        if (r13 == null) goto L11;
        if (r13.contains(r8) == false) goto L11;
        if (r11 != null) goto L10;
        r11 = new ArrayList();
    L10:
        r11.add(((k) r9.f4736d).h(r12));
    L11:
        r12 = r12 + 1;
        goto L3
    L12:
        ArrayList r14 = this.f1176v;
        r14.clear();
        if (r11 == null) goto L15;
        r14.addAll(r11);
    L15:
        return r14;
    }

    public final void k(View r8, Rect r9) {
        ThreadLocal r10 = g.f4352a;
        r9.set(0, 0, r8.getWidth(), r8.getHeight());
        ThreadLocal r11 = g.f4352a;
        Matrix r12 = (Matrix) r11.get();
        if (r12 != null) goto L5;
        r12 = new Matrix();
        r11.set(r12);
    L6:
        g.a(this, r8, r12);
        ThreadLocal r13 = g.f4353b;
        RectF r14 = (RectF) r13.get();
        if (r14 != null) goto L9;
        r14 = new RectF();
        r13.set(r14);
    L9:
        r14.set(r9);
        r12.mapRect(r14);
        r9.set((int) (r14.left + 0.5f), (int) (r14.top + 0.5f), (int) (r14.right + 0.5f), (int) (r14.bottom + 0.5f));
        return;
    L5:
        r12.reset();
        goto L6
    }

    public final int m(int r8) {
        int[] r9 = this.A;
        if (r9 != null) goto L7;
        StringBuilder r10 = new StringBuilder("No keylines defined for ");
        r10.append(this);
        r10.append(" - attempted index lookup ");
        r10.append(r8);
    L5:
        Log.e("CoordinatorLayout", r10.toString());
        return 0;
    L7:
        if (r8 >= 0) goto L9;
    L13:
        r10 = new StringBuilder("Keyline index ");
        r10.append(r8);
        r10.append(" out of range for ");
        r10.append(this);
        goto L5
    L9:
        if (r8 >= r9.length) goto L13;
        return r9[r8];
    }

    public final boolean o(View r8, int r9, int r10) {
        d r11 = P;
        Rect r12 = g();
        k(r8, r12);
        boolean r13 = r12.contains(r9, r10);     // Catch: Throwable -> L6
        r12.setEmpty();
        r11.b(r12);
        return r13;
    L6:
        th = move-exception;
        r12.setEmpty();
        r11.b(r12);
        throw th;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t(false);
        if (this.E == false) goto L9;
        if (this.D != null) goto L7;
        this.D = new e(this);
    L7:
        getViewTreeObserver().addOnPreDrawListener(this.D);
    L9:
        if (this.F != null) goto L13;
        WeakHashMap r8 = y0.f7923a;
        if (h0.b(this) == false) goto L13;
        l0.c(this);
    L13:
        this.z = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t(false);
        if (this.E == true) goto L5;
    L7:
        View r8 = this.C;
        if (r8 == null) goto L10;
        onStopNestedScroll(r8);
    L10:
        this.z = false;
        return;
    L5:
        if (this.D == null) goto L7;
        getViewTreeObserver().removeOnPreDrawListener(this.D);
        goto L7
    }

    @Override // android.view.View
    public final void onDraw(Canvas r8) {
        super.onDraw(r8);
        if (this.G == true) goto L5;
        return;
    L5:
        if (this.H == null) goto L14;
        i2 r9 = this.F;
        if (r9 == null) goto L9;
        int r10 = r9.d();
    L10:
        if (r10 <= 0) goto L15;
        this.H.setBounds(0, 0, getWidth(), r10);
        this.H.draw(r8);
        return;
    L15:
        return;
    L9:
        r10 = 0;
        goto L10
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent r8) {
        int r9 = r8.getActionMasked();
        if (r9 != 0) goto L5;
        t(true);
    L5:
        boolean r10 = r(r8, 0);
        if (r9 != 1) goto L8;
    L9:
        t(true);
    L10:
        return r10;
    L8:
        if (r9 != 3) goto L10;
        goto L9
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r8, int r9, int r10, int r11, int r12) {
        WeakHashMap r13 = y0.f7923a;
        int r14 = i0.d(this);
        ArrayList r15 = this.f1173s;
        int r16 = r15.size();
        int r17 = 0;
    L3:
        if (r17 >= r16) goto L13;
        View r18 = (View) r15.get(r17);
        if (r18.getVisibility() == 8) goto L12;
        f2.a r19 = ((f2.d) r18.getLayoutParams()).f4334a;
        if (r19 != null) goto L10;
    L11:
        q(r18, r14);
        goto L12
    L10:
        if (r19.g(this, r18, r14) == false) goto L11;
    L12:
        r17 = r17 + 1;
        goto L3
    }

    @Override // android.view.View
    public final void onMeasure(int r31, int r32) {
        s();
        int r8 = getChildCount();
        int r9 = 0;
    L4:
        if (r9 >= r8) goto L14;
        View r10 = getChildAt(r9);
        h r11 = this.f1174t;
        int r12 = ((k) r11.f4736d).f6805u;
        int r13 = 0;
    L6:
        if (r13 >= r12) goto L13;
        ArrayList r14 = (ArrayList) ((k) r11.f4736d).j(r13);
        if (r14 == null) goto L12;
        if (r14.contains(r10) == false) goto L12;
        boolean r15 = true;
    L16:
        if (r15 == this.E) goto L31;
        if (r15 == false) goto L26;
        if (this.z == true) goto L21;
    L24:
        this.E = true;
        goto L31
    L21:
        if (this.D != null) goto L23;
        this.D = new e(this);
    L23:
        getViewTreeObserver().addOnPreDrawListener(this.D);
        goto L24
    L26:
        if (this.z == true) goto L28;
    L30:
        this.E = false;
        goto L31
    L28:
        if (this.D == null) goto L30;
        getViewTreeObserver().removeOnPreDrawListener(this.D);
    L31:
        int r16 = getPaddingLeft();
        int r17 = getPaddingTop();
        int r18 = getPaddingRight();
        int r19 = getPaddingBottom();
        WeakHashMap r20 = y0.f7923a;
        int r110 = i0.d(this);
        if (r110 != 1) goto L34;
        boolean r111 = true;
    L35:
        int r112 = View.MeasureSpec.getMode(r31);
        int r113 = View.MeasureSpec.getSize(r31);
        int r114 = View.MeasureSpec.getMode(r32);
        int r115 = View.MeasureSpec.getSize(r32);
        int r116 = r16 + r18;
        int r117 = r17 + r19;
        int r21 = getSuggestedMinimumWidth();
        int r22 = getSuggestedMinimumHeight();
        if (this.F != null) goto L38;
    L40:
        boolean r118 = false;
    L41:
        ArrayList r23 = this.f1173s;
        int r24 = r23.size();
        int r25 = r21;
        int r26 = r22;
        int r27 = 0;
        int r28 = 0;
    L42:
        if (r28 >= r24) goto L82;
        View r119 = (View) r23.get(r28);
        int r29 = r27;
        if (r119.getVisibility() != 8) goto L46;
        int r210 = r24;
        ArrayList r211 = r23;
        int r212 = r16;
        int r213 = r18;
        int r214 = r110;
        r27 = r29;
        int r215 = r28;
    L81:
        r28 = r215 + 1;
        r16 = r212;
        r18 = r213;
        r110 = r214;
        r24 = r210;
        r23 = r211;
        goto L42
    L46:
        f2.d r30 = (f2.d) r119.getLayoutParams();
        int r33 = r30.f4338e;
        if (r33 < 0) goto L66;
        if (r112 == 0) goto L66;
        int r34 = m(r33);
        int r216 = r28;
        int r35 = r30.f4336c;
        if (r35 != 0) goto L52;
        r35 = 8388661;
    L52:
        int r36 = Gravity.getAbsoluteGravity(r35, r110) & 7;
        int r217 = r26;
        if (r36 != 3) goto L56;
        if (r111 == true) goto L56;
    L58:
        int r218 = Math.max(0, (r113 - r18) - r34);
    L68:
        if (r118 == true) goto L70;
    L72:
        int r219 = r31;
        int r220 = r32;
    L73:
        f2.a r37 = r30.f4334a;
        if (r37 == null) goto L78;
        r215 = r216;
        r213 = r18;
        int r38 = r217;
        r212 = r16;
        int r39 = r29;
        r214 = r110;
        int r120 = r25;
        r210 = r24;
        r211 = r23;
        if (r37.h(this, r119, r219, r218, r220) == false) goto L79;
    L80:
        int r40 = Math.max(r120, ((r119.getMeasuredWidth() + r116) + ((ViewGroup.MarginLayoutParams) r30).leftMargin) + ((ViewGroup.MarginLayoutParams) r30).rightMargin);
        int r41 = Math.max(r38, ((r119.getMeasuredHeight() + r117) + ((ViewGroup.MarginLayoutParams) r30).topMargin) + ((ViewGroup.MarginLayoutParams) r30).bottomMargin);
        r25 = r40;
        r27 = View.combineMeasuredStates(r39, r119.getMeasuredState());
        r26 = r41;
    L79:
        measureChildWithMargins(r119, r219, r218, r220, 0);
        goto L80
    L78:
        r210 = r24;
        r211 = r23;
        r213 = r18;
        r214 = r110;
        r38 = r217;
        r120 = r25;
        r212 = r16;
        r39 = r29;
        r215 = r216;
        goto L79
    L70:
        if (h0.b(r119) == true) goto L72;
        int r42 = b();
        int r43 = c() + r42;
        int r44 = d();
        int r45 = a() + r44;
        int r46 = View.MeasureSpec.makeMeasureSpec(r113 - r43, r112);
        r219 = r46;
        r220 = View.MeasureSpec.makeMeasureSpec(r115 - r45, r114);
    L56:
        if (r36 != 5) goto L59;
        if (r111 == true) goto L58;
    L59:
        if (r36 != 5) goto L62;
        if (r111 == true) goto L62;
    L64:
        r218 = Math.max(0, r34 - r16);
    L62:
        if (r36 != 3) goto L67;
        if (r111 == true) goto L64;
    L67:
        r218 = 0;
    L66:
        r216 = r28;
        r217 = r26;
        goto L67
    L82:
        int r47 = r27;
        setMeasuredDimension(View.resolveSizeAndState(r25, r31, (-16777216) & r47), View.resolveSizeAndState(r26, r32, r47 << 16));
        return;
    L38:
        if (h0.b(this) == false) goto L40;
        r118 = true;
        goto L41
    L34:
        r111 = false;
    L12:
        r13 = r13 + 1;
        goto L6
    L13:
        r9 = r9 + 1;
        goto L4
    L14:
        r15 = false;
        goto L16
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View r8, float r9, float r10, boolean r11) {
        int r12 = getChildCount();
        int r13 = 0;
    L3:
        if (r13 >= r12) goto L12;
        View r14 = getChildAt(r13);
        if (r14.getVisibility() == 8) goto L11;
        f2.d r15 = (f2.d) r14.getLayoutParams();
        if (r15.a(0) == false) goto L11;
        f2.a r16 = r15.f4334a;
    L11:
        r13 = r13 + 1;
        goto L3
    L12:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View r8, float r9, float r10) {
        int r11 = getChildCount();
        int r12 = 0;
        boolean r13 = false;
    L3:
        if (r12 >= r11) goto L14;
        View r14 = getChildAt(r12);
        if (r14.getVisibility() == 8) goto L13;
        f2.d r15 = (f2.d) r14.getLayoutParams();
        if (r15.a(0) == false) goto L13;
        f2.a r16 = r15.f4334a;
        if (r16 == null) goto L13;
        r13 = r13 | r16.i(r8);
    L13:
        r12 = r12 + 1;
        goto L3
    L14:
        return r13;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View r8, int r9, int r10, int[] r11) {
        c(r8, r9, r10, r11, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View r8, int r9, int r10, int r11, int r12) {
        e(r8, r9, r10, r11, r12, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View r8, View r9, int r10) {
        a(r8, r9, r10, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable r8) {
        if ((r8 instanceof f) == true) goto L6;
        super.onRestoreInstanceState(r8);
        return;
    L6:
        f r9 = (f) r8;
        super.onRestoreInstanceState(r9.f10743s);
        SparseArray r10 = r9.f4351u;
        int r11 = getChildCount();
        int r12 = 0;
    L7:
        if (r12 >= r11) goto L15;
        View r13 = getChildAt(r12);
        int r14 = r13.getId();
        f2.a r15 = n(r13).f4334a;
        if (r14 == (-1)) goto L14;
        if (r15 == null) goto L14;
        Parcelable r16 = (Parcelable) r10.get(r14);
        if (r16 == null) goto L14;
        r15.m(r13, r16);
    L14:
        r12 = r12 + 1;
        goto L7
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        f r8 = new f(super.onSaveInstanceState());
        SparseArray r9 = new SparseArray();
        int r10 = getChildCount();
        int r11 = 0;
    L3:
        if (r11 >= r10) goto L11;
        View r12 = getChildAt(r11);
        int r13 = r12.getId();
        f2.a r14 = ((f2.d) r12.getLayoutParams()).f4334a;
        if (r13 == (-1)) goto L10;
        if (r14 == null) goto L10;
        Parcelable r15 = r14.n(r12);
        if (r15 == null) goto L10;
        r9.append(r13, r15);
    L10:
        r11 = r11 + 1;
        goto L3
    L11:
        r8.f4351u = r9;
        return r8;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View r8, View r9, int r10) {
        return f(r8, r9, r10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View r8) {
        b(r8, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r18) {
        int r8 = r18.getActionMasked();
        if (this.B != null) goto L8;
        boolean r9 = r(r18, 1);
        if (r9 == true) goto L9;
    L7:
        boolean r10 = false;
    L12:
        MotionEvent r11 = null;
        if (this.B != null) goto L15;
        r10 = r10 | super.onTouchEvent(r18);
    L17:
        if (r11 == null) goto L19;
        r11.recycle();
    L19:
        if (r8 != 1) goto L21;
    L22:
        t(false);
    L23:
        return r10;
    L21:
        if (r8 != 3) goto L23;
    L15:
        if (r9 == false) goto L17;
        long r12 = SystemClock.uptimeMillis();
        r11 = MotionEvent.obtain(r12, r12, 3, 0.0f, 0.0f, 0);
        super.onTouchEvent(r11);
    L9:
        f2.a r13 = ((f2.d) this.B.getLayoutParams()).f4334a;
        if (r13 == null) goto L7;
        r10 = r13.q(this.B, r18);
        goto L12
    L8:
        r9 = false;
        goto L9
    }

    public final void p(int r26) {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00af: INVOKE 
              (r25v0 'this' androidx.coordinatorlayout.widget.CoordinatorLayout A[IMMUTABLE_TYPE, THIS])
              (r16v3 f2.d)
              (r9v6 'r22' android.graphics.Rect)
              (r5v17 'r23' int)
              (r10v9 'r111' int)
             VIRTUAL call: androidx.coordinatorlayout.widget.CoordinatorLayout.h(f2.d, android.graphics.Rect, int, int):void A[MD:(f2.d, android.graphics.Rect, int, int):void (m)] (LINE:176) in method: androidx.coordinatorlayout.widget.CoordinatorLayout.p(int):void, file: classes.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:348)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v3 f2.d
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            */
        /*
            Method dump skipped, instruction units count: 741
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.p(int):void");
    }

    public final void q(View r13, int r14) {
        f2.d r8 = (f2.d) r13.getLayoutParams();
        View r9 = r8.f4344k;
        if (r9 == null) goto L5;
    L9:
        d r10 = P;
        if (r9 == null) goto L17;
        Rect r11 = g();
        Rect r12 = g();
        k(r9, r11);     // Catch: Throwable -> L14
        f2.d r15 = (f2.d) r13.getLayoutParams();     // Catch: Throwable -> L14
        int r16 = r13.getMeasuredWidth();     // Catch: Throwable -> L14
        int r17 = r13.getMeasuredHeight();     // Catch: Throwable -> L14
        l(r14, r11, r12, r15, r16, r17);     // Catch: Throwable -> L14
        h(r15, r12, r16, r17);     // Catch: Throwable -> L14
        r13.layout(r12.left, r12.top, r12.right, r12.bottom);     // Catch: Throwable -> L14
        r11.setEmpty();
        r10.b(r11);
        r12.setEmpty();
        r10.b(r12);
        return;
    L14:
        th = move-exception;
        r11.setEmpty();
        r10.b(r11);
        r12.setEmpty();
        r10.b(r12);
        throw th;
    L17:
        int r18 = r8.f4338e;
        if (r18 < 0) goto L40;
        f2.d r19 = (f2.d) r13.getLayoutParams();
        int r20 = r19.f4336c;
        if (r20 != 0) goto L22;
        r20 = 8388661;
    L22:
        int r21 = Gravity.getAbsoluteGravity(r20, r14);
        int r22 = r21 & 7;
        int r23 = r21 & 112;
        int r24 = getWidth();
        int r25 = getHeight();
        int r26 = r13.getMeasuredWidth();
        int r27 = r13.getMeasuredHeight();
        if (r14 != 1) goto L25;
        r18 = r24 - r18;
    L25:
        int r110 = m(r18) - r26;
        if (r22 != 1) goto L28;
        r110 = r110 + (r26 / 2);
    L33:
        if (r23 != 16) goto L35;
        int r28 = r27 / 2;
    L39:
        int r111 = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) r19).leftMargin, Math.min(r110, ((r24 - getPaddingRight()) - r26) - ((ViewGroup.MarginLayoutParams) r19).rightMargin));
        int r29 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) r19).topMargin, Math.min(r28, ((r25 - getPaddingBottom()) - r27) - ((ViewGroup.MarginLayoutParams) r19).bottomMargin));
        r13.layout(r111, r29, r26 + r111, r27 + r29);
        return;
    L35:
        if (r23 == 80) goto L37;
        r28 = 0;
        goto L39
    L37:
        r28 = r27;
        goto L39
    L28:
        if (r22 != 5) goto L33;
        r110 = r110 + r26;
        goto L33
    L40:
        f2.d r30 = (f2.d) r13.getLayoutParams();
        Rect r31 = g();
        r31.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) r30).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) r30).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) r30).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) r30).bottomMargin);
        if (this.F == null) goto L47;
        WeakHashMap r32 = y0.f7923a;
        if (h0.b(this) == false) goto L47;
        if (h0.b(r13) == true) goto L47;
        r31.left = b() + r31.left;
        r31.top = d() + r31.top;
        r31.right -= c();
        r31.bottom -= a();
    L47:
        Rect r33 = g();
        int r34 = r30.f4336c;
        if ((r34 & 7) != 0) goto L51;
        r34 = r34 | 8388611;
    L51:
        if ((r34 & 112) != 0) goto L53;
        r34 = r34 | 48;
    L53:
        r2.k.b(r34, r13.getMeasuredWidth(), r13.getMeasuredHeight(), r31, r33, r14);
        r13.layout(r33.left, r33.top, r33.right, r33.bottom);
        r31.setEmpty();
        r10.b(r31);
        r33.setEmpty();
        r10.b(r33);
        return;
    L5:
        if (r8.f4339f == (-1)) goto L9;
        throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
    }

    public final boolean r(MotionEvent r24, int r25) {
        int r8 = r24.getActionMasked();
        ArrayList r9 = this.f1175u;
        r9.clear();
        boolean r10 = isChildrenDrawingOrderEnabled();
        int r11 = getChildCount();
        int r12 = r11 - 1;
    L3:
        if (r12 < 0) goto L8;
        if (r10 == false) goto L6;
        int r13 = getChildDrawingOrder(r11, r12);
    L7:
        r9.add(getChildAt(r13));
        r12 = r12 - 1;
        goto L3
    L6:
        r13 = r12;
        goto L7
    L8:
        c0.v r14 = O;
        if (r14 == null) goto L11;
        Collections.sort(r9, r14);
    L11:
        int r15 = r9.size();
        MotionEvent r16 = null;
        int r17 = 0;
        boolean r18 = false;
        boolean r19 = false;
    L12:
        if (r17 >= r15) goto L49;
        View r110 = (View) r9.get(r17);
        f2.d r111 = (f2.d) r110.getLayoutParams();
        f2.a r112 = r111.f4334a;
        if (r18 == true) goto L16;
        if (r19 == true) goto L16;
    L25:
        if (r18 == true) goto L35;
        if (r112 == null) goto L35;
        if (r25 == 0) goto L31;
        if (r25 != 1) goto L32;
        r18 = r112.q(r110, r24);
    L32:
        if (r18 == false) goto L35;
        this.B = r110;
        goto L35
    L31:
        r18 = r112.f(this, r110, r24);
    L35:
        if (r111.f4334a != null) goto L37;
        r111.f4346m = false;
    L37:
        boolean r113 = r111.f4346m;
        if (r113 == false) goto L40;
        boolean r114 = true;
    L41:
        if (r114 == false) goto L44;
        if (r113 == true) goto L44;
        r19 = true;
    L45:
        if (r114 == false) goto L48;
        if (r19 == false) goto L49;
    L48:
        r17 = r17 + 1;
    L44:
        r19 = false;
        goto L45
    L40:
        r111.f4346m = r113;
        r114 = r113;
    L16:
        if (r8 == 0) goto L25;
        if (r112 == null) goto L48;
        if (r16 != null) goto L20;
        long r115 = SystemClock.uptimeMillis();
        r16 = MotionEvent.obtain(r115, r115, 3, 0.0f, 0.0f, 0);
    L20:
        if (r25 == 0) goto L24;
        if (r25 != 1) goto L48;
        r112.q(r110, r16);
        goto L48
    L24:
        r112.f(this, r110, r16);
    L49:
        r9.clear();
        return r18;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View r8, Rect r9, boolean r10) {
        f2.a r11 = ((f2.d) r8.getLayoutParams()).f4334a;
        if (r11 == null) goto L6;
        r11.l(this, r8);
    L6:
        return super.requestChildRectangleOnScreen(r8, r9, r10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean r8) {
        super.requestDisallowInterceptTouchEvent(r8);
        if (r8 == true) goto L5;
        return;
    L5:
        if (this.f1179y == true) goto L9;
        t(false);
        this.f1179y = true;
        return;
    }

    public final void s() {
        ArrayList r8 = this.f1173s;
        r8.clear();
        h r9 = this.f1174t;
        int r10 = ((k) r9.f4736d).f6805u;
        int r11 = 0;
        int r12 = 0;
    L3:
        if (r12 >= r10) goto L8;
        ArrayList r13 = (ArrayList) ((k) r9.f4736d).j(r12);
        if (r13 == null) goto L7;
        r13.clear();
        ((y1.e) r9.f4733a).b(r13);
    L7:
        r12 = r12 + 1;
        goto L3
    L8:
        ((k) r9.f4736d).clear();
        int r14 = getChildCount();
        int r15 = 0;
    L9:
        if (r15 >= r14) goto L93;
        View r16 = getChildAt(r15);
        f2.d r17 = n(r16);
        int r18 = r17.f4339f;
        if (r18 != (-1)) goto L13;
        r17.f4345l = null;
        r17.f4344k = null;
    L55:
        if (((k) r9.f4736d).containsKey(r16) == true) goto L57;
        ((k) r9.f4736d).put(r16, null);
    L57:
        int r19 = 0;
    L58:
        if (r19 >= r14) goto L90;
        if (r19 == r15) goto L87;
        View r20 = getChildAt(r19);
        if (r20 == r17.f4345l) goto L72;
        WeakHashMap r110 = y0.f7923a;
        int r111 = i0.d(this);
        int r112 = Gravity.getAbsoluteGravity(((f2.d) r20.getLayoutParams()).f4340g, r111);
        if (r112 != 0) goto L66;
    L68:
        f2.a r21 = r17.f4334a;
        if (r21 == null) goto L87;
        r21.b(r16);
        goto L87
    L66:
        if ((Gravity.getAbsoluteGravity(r17.f4341h, r111) & r112) != r112) goto L68;
    L72:
        if (((k) r9.f4736d).containsKey(r20) == true) goto L77;
        if (((k) r9.f4736d).containsKey(r20) == true) goto L77;
        ((k) r9.f4736d).put(r20, null);
    L77:
        if (((k) r9.f4736d).containsKey(r20) == false) goto L89;
        if (((k) r9.f4736d).containsKey(r16) == false) goto L89;
        ArrayList r113 = (ArrayList) ((k) r9.f4736d).getOrDefault(r20, null);
        if (r113 != null) goto L86;
        r113 = (ArrayList) ((y1.e) r9.f4733a).a();
        if (r113 != null) goto L85;
        r113 = new ArrayList();
    L85:
        ((k) r9.f4736d).put(r20, r113);
    L86:
        r113.add(r16);
    L89:
        throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
    L87:
        r19 = r19 + 1;
        goto L58
    L90:
        r15 = r15 + 1;
        goto L9
    L13:
        View r22 = r17.f4344k;
        if (r22 != null) goto L16;
    L29:
        View r23 = findViewById(r18);
        r17.f4344k = r23;
        if (r23 == null) goto L52;
        if (r23 == this) goto L33;
        ViewParent r24 = r23.getParent();
    L38:
        if (r24 == this) goto L50;
        if (r24 == null) goto L50;
        if (r24 == r16) goto L42;
        if ((r24 instanceof View) == false) goto L49;
        r23 = r24;
    L49:
        r24 = r24.getParent();
        goto L38
    L42:
        if (isInEditMode() == false) goto L45;
    L34:
        r17.f4345l = null;
        r17.f4344k = null;
        goto L55
    L45:
        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
    L50:
        r17.f4345l = r23;
        goto L55
    L33:
        if (isInEditMode() == true) goto L34;
        throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
    L52:
        if (isInEditMode() == true) goto L34;
        throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + getResources().getResourceName(r18) + " to anchor view " + r16);
    L16:
        if (r22.getId() != r18) goto L29;
        View r25 = r17.f4344k;
        ViewParent r114 = r25.getParent();
    L19:
        if (r114 == this) goto L28;
        if (r114 == null) goto L27;
        if (r114 == r16) goto L27;
        if ((r114 instanceof View) == false) goto L26;
        r25 = r114;
    L26:
        r114 = r114.getParent();
    L27:
        r17.f4345l = null;
        r17.f4344k = null;
        goto L29
    L28:
        r17.f4345l = r25;
        goto L55
    L93:
        ((ArrayList) r9.f4735c).clear();
        ((HashSet) r9.f4734b).clear();
        int r26 = ((k) r9.f4736d).f6805u;
    L94:
        if (r11 >= r26) goto L96;
        r9.f(((k) r9.f4736d).h(r11), (ArrayList) r9.f4735c, (HashSet) r9.f4734b);
        r11 = r11 + 1;
        goto L94
    L96:
        r8.addAll((ArrayList) r9.f4735c);
        Collections.reverse(r8);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean r8) {
        super.setFitsSystemWindows(r8);
        w();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener r8) {
        this.I = r8;
    }

    public void setStatusBarBackground(Drawable r8) {
        Drawable r9 = this.H;
        if (r9 == r8) goto L21;
        Drawable r10 = null;
        if (r9 == null) goto L7;
        r9.setCallback(null);
    L7:
        if (r8 == null) goto L9;
        r10 = r8.mutate();
    L9:
        this.H = r10;
        if (r10 != null) goto L12;
    L19:
        WeakHashMap r11 = y0.f7923a;
        h0.k(this);
        return;
    L12:
        if (r10.isStateful() == false) goto L14;
        this.H.setState(getDrawableState());
    L14:
        Drawable r12 = this.H;
        WeakHashMap r13 = y0.f7923a;
        s4.h.i0(r12, i0.d(this));
        Drawable r14 = this.H;
        if (getVisibility() != 0) goto L17;
        boolean r15 = true;
    L18:
        r14.setVisible(r15, false);
        this.H.setCallback(this);
        goto L19
    L17:
        r15 = false;
        goto L18
    }

    public void setStatusBarBackgroundColor(int r8) {
        setStatusBarBackground(new ColorDrawable(r8));
    }

    public void setStatusBarBackgroundResource(int r8) {
        if (r8 == 0) goto L4;
        Context r9 = getContext();
        Object r10 = i2.h.f5223a;
        Drawable r11 = i2.c.b(r9, r8);
    L5:
        setStatusBarBackground(r11);
        return;
    L4:
        r11 = null;
        goto L5
    }

    @Override // android.view.View
    public void setVisibility(int r8) {
        super.setVisibility(r8);
        if (r8 != 0) goto L5;
        boolean r9 = true;
    L6:
        Drawable r10 = this.H;
        if (r10 != null) goto L9;
        return;
    L9:
        if (r10.isVisible() == r9) goto L13;
        this.H.setVisible(r9, false);
        return;
    L13:
        return;
    L5:
        r9 = false;
        goto L6
    }

    public final void t(boolean r14) {
        int r8 = getChildCount();
        int r9 = 0;
    L3:
        if (r9 >= r8) goto L12;
        View r10 = getChildAt(r9);
        f2.a r11 = ((f2.d) r10.getLayoutParams()).f4334a;
        if (r11 == null) goto L11;
        long r12 = SystemClock.uptimeMillis();
        MotionEvent r13 = MotionEvent.obtain(r12, r12, 3, 0.0f, 0.0f, 0);
        if (r14 == false) goto L9;
        r11.f(this, r10, r13);
    L10:
        r13.recycle();
        goto L11
    L9:
        r11.q(r10, r13);
    L11:
        r9 = r9 + 1;
        goto L3
    L12:
        int r15 = 0;
    L13:
        if (r15 >= r8) goto L15;
        ((f2.d) getChildAt(r15).getLayoutParams()).f4346m = false;
        r15 = r15 + 1;
        goto L13
    L15:
        this.B = null;
        this.f1179y = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable r8) {
        if (super.verifyDrawable(r8) == false) goto L5;
    L8:
        return true;
    L5:
        if (r8 == this.H) goto L8;
        return false;
    }

    public final void w() {
        WeakHashMap r8 = y0.f7923a;
        if (h0.b(this) == true) goto L5;
        n0.u(this, null);
        return;
    L5:
        if (this.J != null) goto L7;
        this.J = new g0(13, this);
    L7:
        n0.u(this, this.J);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r8) {
        if ((r8 instanceof f2.d) == false) goto L6;
        return new f2.d((f2.d) r8);
    L6:
        if ((r8 instanceof ViewGroup.MarginLayoutParams) == false) goto L9;
        return new f2.d((ViewGroup.MarginLayoutParams) r8);
    L9:
        return new f2.d(r8);
    }
}
