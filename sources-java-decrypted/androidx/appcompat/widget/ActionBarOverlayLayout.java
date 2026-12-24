package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.nezukosamp.game.R;
import d.p0;
import d.t;
import h.n;
import i.o;
import j.e;
import j.f;
import j.g;
import j.m;
import j.p1;
import j.q1;
import j.v3;
import j.z3;
import j7.h;
import java.util.WeakHashMap;
import r2.f2;
import r2.h0;
import r2.i2;
import r2.l0;
import r2.n0;
import r2.v;
import r2.w;
import r2.w1;
import r2.x;
import r2.x1;
import r2.y0;
import r2.y1;
import r2.z1;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements p1, v, w {
    public static final int[] T = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public final Rect F;
    public final Rect G;
    public final Rect H;
    public i2 I;
    public i2 J;
    public i2 K;
    public i2 L;
    public f M;
    public OverScroller N;
    public ViewPropertyAnimator O;
    public final j.d P;
    public final e Q;
    public final e R;
    public final x S;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f634s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f635t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ContentFrameLayout f636u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ActionBarContainer f637v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public q1 f638w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Drawable f639x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f640y;
    public boolean z;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f635t = 0;
        this.F = new Rect();
        this.G = new Rect();
        this.H = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        i2 i2Var = i2.f7858b;
        this.I = i2Var;
        this.J = i2Var;
        this.K = i2Var;
        this.L = i2Var;
        this.P = new j.d(0, this);
        this.Q = new e(this, 0);
        this.R = new e(this, 1);
        i(context);
        this.S = new x();
    }

    public static boolean g(FrameLayout frameLayout, Rect rect, boolean z) {
        boolean z8;
        g gVar = (g) frameLayout.getLayoutParams();
        int i9 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin;
        int i10 = rect.left;
        if (i9 != i10) {
            ((ViewGroup.MarginLayoutParams) gVar).leftMargin = i10;
            z8 = true;
        } else {
            z8 = false;
        }
        int i11 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        int i12 = rect.top;
        if (i11 != i12) {
            ((ViewGroup.MarginLayoutParams) gVar).topMargin = i12;
            z8 = true;
        }
        int i13 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
        int i14 = rect.right;
        if (i13 != i14) {
            ((ViewGroup.MarginLayoutParams) gVar).rightMargin = i14;
            z8 = true;
        }
        if (z) {
            int i15 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            int i16 = rect.bottom;
            if (i15 != i16) {
                ((ViewGroup.MarginLayoutParams) gVar).bottomMargin = i16;
                return true;
            }
        }
        return z8;
    }

    @Override // r2.v
    public final void a(View view, View view2, int i9, int i10) {
        if (i10 == 0) {
            onNestedScrollAccepted(view, view2, i9);
        }
    }

    @Override // r2.v
    public final void b(View view, int i9) {
        if (i9 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // r2.v
    public final void c(View view, int i9, int i10, int[] iArr, int i11) {
        if (i11 == 0) {
            onNestedPreScroll(view, i9, i10, iArr);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof g;
    }

    @Override // r2.w
    public final void d(View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        e(view, i9, i10, i11, i12, i13);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f639x == null || this.f640y) {
            return;
        }
        if (this.f637v.getVisibility() == 0) {
            translationY = (int) (this.f637v.getTranslationY() + this.f637v.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f639x.setBounds(0, translationY, getWidth(), this.f639x.getIntrinsicHeight() + translationY);
        this.f639x.draw(canvas);
    }

    @Override // r2.v
    public final void e(View view, int i9, int i10, int i11, int i12, int i13) {
        if (i13 == 0) {
            onNestedScroll(view, i9, i10, i11, i12);
        }
    }

    @Override // r2.v
    public final boolean f(View view, View view2, int i9, int i10) {
        return i10 == 0 && onStartNestedScroll(view, view2, i9);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f637v;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        x xVar = this.S;
        return xVar.f7917b | xVar.f7916a;
    }

    public CharSequence getTitle() {
        k();
        return ((z3) this.f638w).f5594a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.Q);
        removeCallbacks(this.R);
        ViewPropertyAnimator viewPropertyAnimator = this.O;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(T);
        this.f634s = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f639x = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f640y = context.getApplicationInfo().targetSdkVersion < 19;
        this.N = new OverScroller(context);
    }

    public final void j(int i9) {
        k();
        if (i9 == 2) {
            ((z3) this.f638w).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i9 == 5) {
            ((z3) this.f638w).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i9 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        q1 wrapper;
        if (this.f636u == null) {
            this.f636u = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f637v = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof q1) {
                wrapper = (q1) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f638w = wrapper;
        }
    }

    public final void l(o oVar, t tVar) {
        k();
        z3 z3Var = (z3) this.f638w;
        m mVar = z3Var.f5606m;
        Toolbar toolbar = z3Var.f5594a;
        if (mVar == null) {
            z3Var.f5606m = new m(toolbar.getContext());
        }
        m mVar2 = z3Var.f5606m;
        mVar2.f5409w = tVar;
        if (oVar == null && toolbar.f694s == null) {
            return;
        }
        toolbar.f();
        o oVar2 = toolbar.f694s.H;
        if (oVar2 == oVar) {
            return;
        }
        if (oVar2 != null) {
            oVar2.r(toolbar.f688g0);
            oVar2.r(toolbar.f689h0);
        }
        if (toolbar.f689h0 == null) {
            toolbar.f689h0 = new v3(toolbar);
        }
        mVar2.I = true;
        if (oVar != null) {
            oVar.b(mVar2, toolbar.B);
            oVar.b(toolbar.f689h0, toolbar.B);
        } else {
            mVar2.e(toolbar.B, null);
            toolbar.f689h0.e(toolbar.B, null);
            mVar2.h();
            toolbar.f689h0.h();
        }
        toolbar.f694s.setPopupTheme(toolbar.C);
        toolbar.f694s.setPresenter(mVar2);
        toolbar.f688g0 = mVar2;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        i2 i2VarG = i2.g(this, windowInsets);
        boolean zG = g(this.f637v, new Rect(i2VarG.b(), i2VarG.d(), i2VarG.c(), i2VarG.a()), false);
        WeakHashMap weakHashMap = y0.f7923a;
        Rect rect = this.F;
        n0.b(this, i2VarG, rect);
        int i9 = rect.left;
        int i10 = rect.top;
        int i11 = rect.right;
        int i12 = rect.bottom;
        f2 f2Var = i2VarG.f7859a;
        i2 i2VarL = f2Var.l(i9, i10, i11, i12);
        this.I = i2VarL;
        if (!this.J.equals(i2VarL)) {
            this.J = this.I;
            zG = true;
        }
        Rect rect2 = this.G;
        if (rect2.equals(rect)) {
            if (zG) {
            }
            return f2Var.a().f7859a.c().f7859a.b().f();
        }
        rect2.set(rect);
        requestLayout();
        return f2Var.a().f7859a.c().f7859a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = y0.f7923a;
        l0.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                g gVar = (g) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i14 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin + paddingLeft;
                int i15 = ((ViewGroup.MarginLayoutParams) gVar).topMargin + paddingTop;
                childAt.layout(i14, i15, measuredWidth + i14, measuredHeight + i15);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        int measuredHeight;
        z1 x1Var;
        i2 i2VarB;
        k();
        measureChildWithMargins(this.f637v, i9, 0, i10, 0);
        g gVar = (g) this.f637v.getLayoutParams();
        int iMax = Math.max(0, this.f637v.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) gVar).leftMargin + ((ViewGroup.MarginLayoutParams) gVar).rightMargin);
        int iMax2 = Math.max(0, this.f637v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + ((ViewGroup.MarginLayoutParams) gVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f637v.getMeasuredState());
        WeakHashMap weakHashMap = y0.f7923a;
        boolean z = (h0.g(this) & 256) != 0;
        if (z) {
            measuredHeight = this.f634s;
            if (this.A && this.f637v.getTabContainer() != null) {
                measuredHeight += this.f634s;
            }
        } else {
            measuredHeight = this.f637v.getVisibility() != 8 ? this.f637v.getMeasuredHeight() : 0;
        }
        Rect rect = this.F;
        Rect rect2 = this.H;
        rect2.set(rect);
        i2 i2Var = this.I;
        this.K = i2Var;
        if (this.z || z) {
            k2.c cVarB = k2.c.b(i2Var.b(), this.K.d() + measuredHeight, this.K.c(), this.K.a());
            i2 i2Var2 = this.K;
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 30) {
                x1Var = new y1(i2Var2);
            } else {
                x1Var = i11 >= 29 ? new x1(i2Var2) : new w1(i2Var2);
            }
            x1Var.g(cVarB);
            i2VarB = x1Var.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            i2VarB = i2Var.f7859a.l(0, measuredHeight, 0, 0);
        }
        this.K = i2VarB;
        g(this.f636u, rect2, true);
        if (!this.L.equals(this.K)) {
            i2 i2Var3 = this.K;
            this.L = i2Var3;
            ContentFrameLayout contentFrameLayout = this.f636u;
            WindowInsets windowInsetsF = i2Var3.f();
            if (windowInsetsF != null) {
                WindowInsets windowInsetsA = l0.a(contentFrameLayout, windowInsetsF);
                if (!windowInsetsA.equals(windowInsetsF)) {
                    i2.g(contentFrameLayout, windowInsetsA);
                }
            }
        }
        measureChildWithMargins(this.f636u, i9, 0, i10, 0);
        g gVar2 = (g) this.f636u.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f636u.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) gVar2).leftMargin + ((ViewGroup.MarginLayoutParams) gVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f636u.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar2).topMargin + ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f636u.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i9, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f9, float f10, boolean z) {
        if (!this.B || !z) {
            return false;
        }
        this.N.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.N.getFinalY() > this.f637v.getHeight()) {
            h();
            this.R.run();
        } else {
            h();
            this.Q.run();
        }
        this.C = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f9, float f10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i9, int i10, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i9, int i10, int i11, int i12) {
        int i13 = this.D + i10;
        this.D = i13;
        setActionBarHideOffset(i13);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i9) {
        p0 p0Var;
        n nVar;
        this.S.f7916a = i9;
        this.D = getActionBarHideOffset();
        h();
        f fVar = this.M;
        if (fVar == null || (nVar = (p0Var = (p0) fVar).f3760s) == null) {
            return;
        }
        nVar.a();
        p0Var.f3760s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i9) {
        if ((i9 & 2) == 0 || this.f637v.getVisibility() != 0) {
            return false;
        }
        return this.B;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.B || this.C) {
            return;
        }
        if (this.D <= this.f637v.getHeight()) {
            h();
            postDelayed(this.Q, 600L);
        } else {
            h();
            postDelayed(this.R, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i9) {
        super.onWindowSystemUiVisibilityChanged(i9);
        k();
        int i10 = this.E ^ i9;
        this.E = i9;
        boolean z = (i9 & 4) == 0;
        boolean z8 = (i9 & 256) != 0;
        f fVar = this.M;
        if (fVar != null) {
            ((p0) fVar).f3756o = !z8;
            if (z || !z8) {
                p0 p0Var = (p0) fVar;
                if (p0Var.f3757p) {
                    p0Var.f3757p = false;
                    p0Var.s(true);
                }
            } else {
                p0 p0Var2 = (p0) fVar;
                if (!p0Var2.f3757p) {
                    p0Var2.f3757p = true;
                    p0Var2.s(true);
                }
            }
        }
        if ((i10 & 256) == 0 || this.M == null) {
            return;
        }
        WeakHashMap weakHashMap = y0.f7923a;
        l0.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        this.f635t = i9;
        f fVar = this.M;
        if (fVar != null) {
            ((p0) fVar).f3755n = i9;
        }
    }

    public void setActionBarHideOffset(int i9) {
        h();
        this.f637v.setTranslationY(-Math.max(0, Math.min(i9, this.f637v.getHeight())));
    }

    public void setActionBarVisibilityCallback(f fVar) {
        this.M = fVar;
        if (getWindowToken() != null) {
            ((p0) this.M).f3755n = this.f635t;
            int i9 = this.E;
            if (i9 != 0) {
                onWindowSystemUiVisibilityChanged(i9);
                WeakHashMap weakHashMap = y0.f7923a;
                l0.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.A = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.B) {
            this.B = z;
            if (z) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i9) {
        k();
        z3 z3Var = (z3) this.f638w;
        z3Var.f5597d = i9 != 0 ? h.n(z3Var.f5594a.getContext(), i9) : null;
        z3Var.c();
    }

    public void setLogo(int i9) {
        k();
        z3 z3Var = (z3) this.f638w;
        z3Var.f5598e = i9 != 0 ? h.n(z3Var.f5594a.getContext(), i9) : null;
        z3Var.c();
    }

    public void setOverlayMode(boolean z) {
        this.z = z;
        this.f640y = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i9) {
    }

    @Override // j.p1
    public void setWindowCallback(Window.Callback callback) {
        k();
        ((z3) this.f638w).f5604k = callback;
    }

    @Override // j.p1
    public void setWindowTitle(CharSequence charSequence) {
        k();
        z3 z3Var = (z3) this.f638w;
        if (z3Var.f5600g) {
            return;
        }
        z3Var.f5601h = charSequence;
        if ((z3Var.f5595b & 8) != 0) {
            Toolbar toolbar = z3Var.f5594a;
            toolbar.setTitle(charSequence);
            if (z3Var.f5600g) {
                y0.q(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new g(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        z3 z3Var = (z3) this.f638w;
        z3Var.f5597d = drawable;
        z3Var.c();
    }
}
