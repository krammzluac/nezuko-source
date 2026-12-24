package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import d.e;
import java.util.ArrayList;
import java.util.WeakHashMap;
import r2.h0;
import r2.n0;
import r2.u;
import r2.w;
import r2.x;
import r2.y0;
import v2.f;
import v2.j;
import v2.k;
import v2.l;
import v2.m;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements w {
    public static final float T = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final j U = new j();
    public static final int[] V = {R.attr.fillViewport};
    public boolean A;
    public View B;
    public boolean C;
    public VelocityTracker D;
    public boolean E;
    public boolean F;
    public final int G;
    public final int H;
    public final int I;
    public int J;
    public final int[] K;
    public final int[] L;
    public int M;
    public int N;
    public m O;
    public final x P;
    public final u Q;
    public float R;
    public l S;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f1201s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f1202t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f1203u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final OverScroller f1204v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final EdgeEffect f1205w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final EdgeEffect f1206x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1207y;
    public boolean z;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.nezukosamp.game.R.attr.nestedScrollViewStyle);
        this.f1203u = new Rect();
        this.z = true;
        this.A = false;
        this.B = null;
        this.C = false;
        this.F = true;
        this.J = -1;
        this.K = new int[2];
        this.L = new int[2];
        int i9 = Build.VERSION.SDK_INT;
        this.f1205w = i9 >= 31 ? f.a(context, attributeSet) : new EdgeEffect(context);
        this.f1206x = i9 >= 31 ? f.a(context, attributeSet) : new EdgeEffect(context);
        this.f1201s = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f1204v = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.G = viewConfiguration.getScaledTouchSlop();
        this.H = viewConfiguration.getScaledMinimumFlingVelocity();
        this.I = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V, com.nezukosamp.game.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.P = new x();
        this.Q = new u(this);
        setNestedScrollingEnabled(true);
        y0.p(this, U);
    }

    private float getVerticalScrollFactorCompat() {
        if (this.R == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.R = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.R;
    }

    public static boolean m(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m((View) parent, view2);
    }

    @Override // r2.v
    public final void a(View view, View view2, int i9, int i10) {
        x xVar = this.P;
        if (i10 == 1) {
            xVar.f7917b = i9;
        } else {
            xVar.f7916a = i9;
        }
        this.Q.h(2, i10);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // r2.v
    public final void b(View view, int i9) {
        x xVar = this.P;
        if (i9 == 1) {
            xVar.f7917b = 0;
        } else {
            xVar.f7916a = 0;
        }
        v(i9);
    }

    @Override // r2.v
    public final void c(View view, int i9, int i10, int[] iArr, int i11) {
        this.Q.c(i9, i10, i11, iArr, null);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0084  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ec  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i9;
        int scrollRange;
        int overScrollMode;
        if (this.f1204v.isFinished()) {
            return;
        }
        this.f1204v.computeScrollOffset();
        int currY = this.f1204v.getCurrY();
        int i10 = currY - this.N;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f1206x;
        EdgeEffect edgeEffect2 = this.f1205w;
        if (i10 <= 0 || i8.l.l(edgeEffect2) == 0.0f) {
            if (i10 < 0 && i8.l.l(edgeEffect) != 0.0f) {
                float f9 = height;
                iRound = Math.round(i8.l.u(edgeEffect, (i10 * 4.0f) / f9, 0.5f) * (f9 / 4.0f));
                if (iRound != i10) {
                    edgeEffect.finish();
                }
            }
            this.N = currY;
            iArr = this.L;
            iArr[1] = 0;
            this.Q.c(0, i10, 1, iArr, null);
            i9 = i10 - iArr[1];
            scrollRange = getScrollRange();
            if (i9 != 0) {
                int scrollY = getScrollY();
                q(i9, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i11 = i9 - scrollY2;
                iArr[1] = 0;
                this.Q.e(0, scrollY2, 0, i11, this.K, 1, iArr);
                i9 = i11 - iArr[1];
            }
            if (i9 != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i9 < 0) {
                        if (edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb((int) this.f1204v.getCurrVelocity());
                        }
                    } else if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f1204v.getCurrVelocity());
                    }
                }
                this.f1204v.abortAnimation();
                v(1);
            }
            if (!this.f1204v.isFinished()) {
                v(1);
            } else {
                WeakHashMap weakHashMap = y0.f7923a;
                h0.k(this);
            }
        }
        iRound = Math.round(i8.l.u(edgeEffect2, ((-i10) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i10) {
            edgeEffect2.finish();
        }
        i10 -= iRound;
        this.N = currY;
        iArr = this.L;
        iArr[1] = 0;
        this.Q.c(0, i10, 1, iArr, null);
        i9 = i10 - iArr[1];
        scrollRange = getScrollRange();
        if (i9 != 0) {
            int scrollY3 = getScrollY();
            q(i9, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i12 = i9 - scrollY4;
            iArr[1] = 0;
            this.Q.e(0, scrollY4, 0, i12, this.K, 1, iArr);
            i9 = i12 - iArr[1];
        }
        if (i9 != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i9 < 0) {
                    if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) this.f1204v.getCurrVelocity());
                    }
                } else if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) this.f1204v.getCurrVelocity());
                }
            } else if (i9 < 0) {
                if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) this.f1204v.getCurrVelocity());
                }
            } else if (edgeEffect.isFinished()) {
                edgeEffect.onAbsorb((int) this.f1204v.getCurrVelocity());
            }
            this.f1204v.abortAnimation();
            v(1);
        }
        if (!this.f1204v.isFinished()) {
            v(1);
        } else {
            WeakHashMap weakHashMap2 = y0.f7923a;
            h0.k(this);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    @Override // r2.w
    public final void d(View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        o(i12, i13, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || j(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f9, float f10, boolean z) {
        return this.Q.a(f9, f10, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f9, float f10) {
        return this.Q.b(f9, f10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i9, int i10, int[] iArr, int[] iArr2) {
        return this.Q.c(i9, i10, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i9, int i10, int i11, int i12, int[] iArr) {
        return this.Q.e(i9, i10, i11, i12, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f1205w;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (k.a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (k.a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                WeakHashMap weakHashMap = y0.f7923a;
                h0.k(this);
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f1206x;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (k.a(this)) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (k.a(this)) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            WeakHashMap weakHashMap2 = y0.f7923a;
            h0.k(this);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // r2.v
    public final void e(View view, int i9, int i10, int i11, int i12, int i13) {
        o(i12, i13, null);
    }

    @Override // r2.v
    public final boolean f(View view, View view2, int i9, int i10) {
        return (i9 & 2) != 0;
    }

    public final boolean g(int i9) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i9);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !n(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i9 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i9 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i9 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            i(maxScrollAmount);
        } else {
            Rect rect = this.f1203u;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            i(h(rect));
            viewFindNextFocus.requestFocus(i9);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && (!n(viewFindFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        x xVar = this.P;
        return xVar.f7917b | xVar.f7916a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public final int h(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i9 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i10 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i9 - verticalFadingEdgeLength : i9;
        int i11 = rect.bottom;
        if (i11 > i10 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i10, (childAt.getBottom() + layoutParams.bottomMargin) - i9);
        }
        if (rect.top >= scrollY || i11 >= i10) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i10 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.Q.g(0);
    }

    public final void i(int i9) {
        if (i9 != 0) {
            if (this.F) {
                t(0, i9, false);
            } else {
                scrollBy(0, i9);
            }
        }
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.Q.f7902d;
    }

    public final boolean j(KeyEvent keyEvent) {
        Rect rect = this.f1203u;
        rect.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19) {
                    return !keyEvent.isAltPressed() ? g(33) : l(33);
                }
                if (keyCode == 20) {
                    return !keyEvent.isAltPressed() ? g(130) : l(130);
                }
                if (keyCode != 62) {
                    return false;
                }
                int i9 = keyEvent.isShiftPressed() ? 33 : 130;
                boolean z = i9 == 130;
                int height = getHeight();
                if (z) {
                    rect.top = getScrollY() + height;
                    int childCount = getChildCount();
                    if (childCount > 0) {
                        View childAt2 = getChildAt(childCount - 1);
                        int paddingBottom = getPaddingBottom() + childAt2.getBottom() + ((FrameLayout.LayoutParams) childAt2.getLayoutParams()).bottomMargin;
                        if (rect.top + height > paddingBottom) {
                            rect.top = paddingBottom - height;
                        }
                    }
                } else {
                    int scrollY = getScrollY() - height;
                    rect.top = scrollY;
                    if (scrollY < 0) {
                        rect.top = 0;
                    }
                }
                int i10 = rect.top;
                int i11 = height + i10;
                rect.bottom = i11;
                r(i9, i10, i11);
                return false;
            }
        }
        if (!isFocused() || keyEvent.getKeyCode() == 4) {
            return false;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
        return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) ? false : true;
    }

    public final void k(int i9) {
        if (getChildCount() > 0) {
            this.f1204v.fling(getScrollX(), getScrollY(), 0, i9, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            this.Q.h(2, 1);
            this.N = getScrollY();
            WeakHashMap weakHashMap = y0.f7923a;
            h0.k(this);
        }
    }

    public final boolean l(int i9) {
        int childCount;
        boolean z = i9 == 130;
        int height = getHeight();
        Rect rect = this.f1203u;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            rect.bottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.top = rect.bottom - height;
        }
        return r(i9, rect.top, rect.bottom);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i9, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i9, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final boolean n(View view, int i9, int i10) {
        Rect rect = this.f1203u;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i9 >= getScrollY() && rect.top - i9 <= getScrollY() + i10;
    }

    public final void o(int i9, int i10, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i9);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.Q.e(0, scrollY2, 0, i9 - scrollY2, null, i10, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A = false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        int i9;
        int scrollRange;
        int scrollY;
        int i10;
        int overScrollMode;
        boolean z;
        int overScrollMode2;
        int i11 = 0;
        if (motionEvent.getAction() == 8 && !this.C) {
            if (i8.l.p(motionEvent, 2)) {
                i9 = 9;
            } else {
                if (i8.l.p(motionEvent, 4194304)) {
                    i9 = 26;
                } else {
                    axisValue = 0.0f;
                }
                if (axisValue != 0.0f) {
                    int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                    scrollRange = getScrollRange();
                    scrollY = getScrollY();
                    i10 = scrollY - verticalScrollFactorCompat;
                    if (i10 < 0) {
                        overScrollMode2 = getOverScrollMode();
                        if ((overScrollMode2 != 0 || (overScrollMode2 == 1 && getScrollRange() > 0)) && !i8.l.p(motionEvent, 8194)) {
                            float height = (-i10) / getHeight();
                            EdgeEffect edgeEffect = this.f1205w;
                            i8.l.u(edgeEffect, height, 0.5f);
                            edgeEffect.onRelease();
                            invalidate();
                            z = 1;
                        } else {
                            z = 0;
                        }
                    } else if (i10 > scrollRange) {
                        overScrollMode = getOverScrollMode();
                        if ((overScrollMode != 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !i8.l.p(motionEvent, 8194)) {
                            float height2 = (i10 - scrollRange) / getHeight();
                            EdgeEffect edgeEffect2 = this.f1206x;
                            i8.l.u(edgeEffect2, height2, 0.5f);
                            edgeEffect2.onRelease();
                            invalidate();
                            i11 = 1;
                        }
                        z = i11;
                        i11 = scrollRange;
                    } else {
                        i11 = i10;
                        z = 0;
                    }
                    if (i11 != scrollY) {
                        return z;
                    }
                    super.scrollTo(getScrollX(), i11);
                    return true;
                }
            }
            axisValue = motionEvent.getAxisValue(i9);
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat2 = (int) (axisValue * getVerticalScrollFactorCompat());
                scrollRange = getScrollRange();
                scrollY = getScrollY();
                i10 = scrollY - verticalScrollFactorCompat2;
                if (i10 < 0) {
                    overScrollMode2 = getOverScrollMode();
                    if (overScrollMode2 != 0) {
                        float height3 = (-i10) / getHeight();
                        EdgeEffect edgeEffect3 = this.f1205w;
                        i8.l.u(edgeEffect3, height3, 0.5f);
                        edgeEffect3.onRelease();
                        invalidate();
                        z = 1;
                    } else {
                        float height4 = (-i10) / getHeight();
                        EdgeEffect edgeEffect4 = this.f1205w;
                        i8.l.u(edgeEffect4, height4, 0.5f);
                        edgeEffect4.onRelease();
                        invalidate();
                        z = 1;
                    }
                } else if (i10 > scrollRange) {
                    overScrollMode = getOverScrollMode();
                    if (overScrollMode != 0) {
                        float height5 = (i10 - scrollRange) / getHeight();
                        EdgeEffect edgeEffect5 = this.f1206x;
                        i8.l.u(edgeEffect5, height5, 0.5f);
                        edgeEffect5.onRelease();
                        invalidate();
                        i11 = 1;
                    } else {
                        float height6 = (i10 - scrollRange) / getHeight();
                        EdgeEffect edgeEffect6 = this.f1206x;
                        i8.l.u(edgeEffect6, height6, 0.5f);
                        edgeEffect6.onRelease();
                        invalidate();
                        i11 = 1;
                    }
                    z = i11;
                    i11 = scrollRange;
                } else {
                    i11 = i10;
                    z = 0;
                }
                if (i11 != scrollY) {
                    return z;
                }
                super.scrollTo(getScrollX(), i11);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x011b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0131  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2 && this.C) {
            return true;
        }
        int i9 = action & 255;
        if (i9 == 0) {
            int y8 = (int) motionEvent.getY();
            int x8 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y8 < childAt.getTop() - scrollY || y8 >= childAt.getBottom() - scrollY || x8 < childAt.getLeft() || x8 >= childAt.getRight()) {
                    if (!u(motionEvent) && this.f1204v.isFinished()) {
                        z = false;
                    }
                    this.C = z;
                    velocityTracker = this.D;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.D = null;
                    }
                } else {
                    this.f1207y = y8;
                    this.J = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.D;
                    if (velocityTracker3 == null) {
                        this.D = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.D.addMovement(motionEvent);
                    this.f1204v.computeScrollOffset();
                    if (!u(motionEvent) && this.f1204v.isFinished()) {
                        z = false;
                    }
                    this.C = z;
                    this.Q.h(2, 0);
                }
            } else {
                if (!u(motionEvent)) {
                    z = false;
                }
                this.C = z;
                velocityTracker = this.D;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.D = null;
                }
            }
        } else if (i9 == 1) {
            this.C = false;
            this.J = -1;
            velocityTracker2 = this.D;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.D = null;
            }
            if (this.f1204v.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap weakHashMap = y0.f7923a;
                h0.k(this);
            }
            v(0);
        } else if (i9 == 2) {
            int i10 = this.J;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i10 + " in onInterceptTouchEvent");
                } else {
                    int y9 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y9 - this.f1207y) > this.G && (2 & getNestedScrollAxes()) == 0) {
                        this.C = true;
                        this.f1207y = y9;
                        if (this.D == null) {
                            this.D = VelocityTracker.obtain();
                        }
                        this.D.addMovement(motionEvent);
                        this.M = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i9 == 3) {
            this.C = false;
            this.J = -1;
            velocityTracker2 = this.D;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.D = null;
            }
            if (this.f1204v.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap weakHashMap2 = y0.f7923a;
                h0.k(this);
            }
            v(0);
        } else if (i9 == 6) {
            p(motionEvent);
        }
        return this.C;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        int measuredHeight;
        super.onLayout(z, i9, i10, i11, i12);
        int i13 = 0;
        this.z = false;
        View view = this.B;
        if (view != null && m(view, this)) {
            View view2 = this.B;
            Rect rect = this.f1203u;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iH = h(rect);
            if (iH != 0) {
                scrollBy(0, iH);
            }
        }
        this.B = null;
        if (!this.A) {
            if (this.O != null) {
                scrollTo(getScrollX(), this.O.f9148s);
                this.O = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i12 - i10) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i13 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i13 != scrollY) {
                scrollTo(getScrollX(), i13);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.A = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.E && View.MeasureSpec.getMode(i10) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f9, float f10, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f10, true);
        k((int) f10);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f9, float f10) {
        return dispatchNestedPreFling(f9, f10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i9, int i10, int[] iArr) {
        this.Q.c(i9, i10, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i9, int i10, int i11, int i12) {
        o(i12, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i9) {
        a(view, view2, i9, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i9, int i10, boolean z, boolean z8) {
        super.scrollTo(i9, i10);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i9, Rect rect) {
        if (i9 == 2) {
            i9 = 130;
        } else if (i9 == 1) {
            i9 = 33;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        View viewFindNextFocus = rect == null ? focusFinder.findNextFocus(this, null, i9) : focusFinder.findNextFocusFromRect(this, rect, i9);
        if (viewFindNextFocus == null || (true ^ n(viewFindNextFocus, 0, getHeight()))) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i9, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof m)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        m mVar = (m) parcelable;
        super.onRestoreInstanceState(mVar.getSuperState());
        this.O = mVar;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        m mVar = new m(super.onSaveInstanceState());
        mVar.f9148s = getScrollY();
        return mVar;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i9, int i10, int i11, int i12) {
        super.onScrollChanged(i9, i10, i11, i12);
        l lVar = this.S;
        if (lVar != null) {
            e eVar = (e) lVar;
            d.l.b(this, (View) eVar.f3639t, (View) eVar.f3640u);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !n(viewFindFocus, 0, i12)) {
            return;
        }
        Rect rect = this.f1203u;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        i(h(rect));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i9) {
        return f(view, view2, i9, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0093 A[PHI: r1
      0x0093: PHI (r1v15 android.view.VelocityTracker) = (r1v8 android.view.VelocityTracker), (r1v29 android.view.VelocityTracker) binds: [B:118:0x02a8, B:30:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0128  */
    /* JADX WARN: Code duplicated, block: B:56:0x013e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0147  */
    /* JADX WARN: Code duplicated, block: B:60:0x0149  */
    /* JADX WARN: Code duplicated, block: B:63:0x014e  */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:72:0x018e  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x0212  */
    /* JADX WARN: Code duplicated, block: B:95:0x0228 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x022a  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        VelocityTracker velocityTracker;
        int i9;
        float fU;
        int iRound;
        int i10;
        boolean zC;
        int[] iArr;
        int[] iArr2;
        int scrollY;
        int scrollRange;
        int overScrollMode;
        boolean z;
        boolean z8;
        int i11;
        int i12;
        ViewParent parent2;
        int i13;
        if (this.D == null) {
            this.D = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.M = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f9 = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.M);
        u uVar = this.Q;
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f1206x;
            EdgeEffect edgeEffect2 = this.f1205w;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker2 = this.D;
                velocityTracker2.computeCurrentVelocity(1000, this.I);
                int yVelocity = (int) velocityTracker2.getYVelocity(this.J);
                if (Math.abs(yVelocity) >= this.H) {
                    if (i8.l.l(edgeEffect2) != 0.0f) {
                        if (s(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            i9 = -yVelocity;
                            k(i9);
                        }
                    } else if (i8.l.l(edgeEffect) != 0.0f) {
                        i9 = -yVelocity;
                        if (s(edgeEffect, i9)) {
                            edgeEffect.onAbsorb(i9);
                        } else {
                            k(i9);
                        }
                    } else {
                        int i14 = -yVelocity;
                        float f10 = i14;
                        if (!dispatchNestedPreFling(0.0f, f10)) {
                            dispatchNestedFling(0.0f, f10, true);
                            k(i14);
                        }
                    }
                } else if (this.f1204v.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap weakHashMap = y0.f7923a;
                    h0.k(this);
                }
                this.J = -1;
                this.C = false;
                velocityTracker = this.D;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.D = null;
                }
                v(0);
                this.f1205w.onRelease();
                this.f1206x.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.J);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.J + " in onTouchEvent");
                } else {
                    int y8 = (int) motionEvent.getY(iFindPointerIndex);
                    int i15 = this.f1207y - y8;
                    float x8 = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i15 / getHeight();
                    if (i8.l.l(edgeEffect2) != 0.0f) {
                        fU = -i8.l.u(edgeEffect2, -height, x8);
                        if (i8.l.l(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                    } else if (i8.l.l(edgeEffect) != 0.0f) {
                        fU = i8.l.u(edgeEffect, height, 1.0f - x8);
                        if (i8.l.l(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                    } else {
                        iRound = Math.round(f9 * getHeight());
                        if (iRound != 0) {
                            invalidate();
                        }
                        i10 = i15 - iRound;
                        if (!this.C && Math.abs(i10) > this.G) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.C = true;
                            i13 = this.G;
                            if (i10 > 0) {
                                i10 -= i13;
                            } else {
                                i10 += i13;
                            }
                        }
                        if (this.C) {
                            zC = this.Q.c(0, i10, 0, this.L, this.K);
                            iArr = this.L;
                            iArr2 = this.K;
                            if (zC) {
                                i10 -= iArr[1];
                                this.M += iArr2[1];
                            }
                            this.f1207y = y8 - iArr2[1];
                            scrollY = getScrollY();
                            scrollRange = getScrollRange();
                            overScrollMode = getOverScrollMode();
                            if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (q(i10, 0, getScrollY(), scrollRange) || uVar.g(0)) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            int scrollY2 = getScrollY() - scrollY;
                            iArr[1] = 0;
                            this.Q.e(0, scrollY2, 0, i10 - scrollY2, this.K, 0, iArr);
                            int i16 = this.f1207y;
                            int i17 = iArr2[1];
                            this.f1207y = i16 - i17;
                            this.M += i17;
                            if (!z) {
                                i11 = i10 - iArr[1];
                                i12 = scrollY + i11;
                                if (i12 < 0) {
                                    i8.l.u(edgeEffect2, (-i11) / getHeight(), motionEvent.getX(iFindPointerIndex) / getWidth());
                                    if (!edgeEffect.isFinished()) {
                                        edgeEffect.onRelease();
                                    }
                                } else if (i12 > scrollRange) {
                                    i8.l.u(edgeEffect, i11 / getHeight(), 1.0f - (motionEvent.getX(iFindPointerIndex) / getWidth()));
                                    if (!edgeEffect2.isFinished()) {
                                        edgeEffect2.onRelease();
                                    }
                                }
                                if (edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
                                    WeakHashMap weakHashMap2 = y0.f7923a;
                                    h0.k(this);
                                } else if (z8) {
                                    this.D.clear();
                                }
                            } else if (z8) {
                                this.D.clear();
                            }
                        }
                    }
                    f9 = fU;
                    iRound = Math.round(f9 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    i10 = i15 - iRound;
                    if (!this.C) {
                        parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.C = true;
                        i13 = this.G;
                        if (i10 > 0) {
                            i10 -= i13;
                        } else {
                            i10 += i13;
                        }
                    }
                    if (this.C) {
                        zC = this.Q.c(0, i10, 0, this.L, this.K);
                        iArr = this.L;
                        iArr2 = this.K;
                        if (zC) {
                            i10 -= iArr[1];
                            this.M += iArr2[1];
                        }
                        this.f1207y = y8 - iArr2[1];
                        scrollY = getScrollY();
                        scrollRange = getScrollRange();
                        overScrollMode = getOverScrollMode();
                        if (overScrollMode != 0) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (q(i10, 0, getScrollY(), scrollRange)) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        int scrollY3 = getScrollY() - scrollY;
                        iArr[1] = 0;
                        this.Q.e(0, scrollY3, 0, i10 - scrollY3, this.K, 0, iArr);
                        int i18 = this.f1207y;
                        int i19 = iArr2[1];
                        this.f1207y = i18 - i19;
                        this.M += i19;
                        if (!z) {
                            i11 = i10 - iArr[1];
                            i12 = scrollY + i11;
                            if (i12 < 0) {
                                i8.l.u(edgeEffect2, (-i11) / getHeight(), motionEvent.getX(iFindPointerIndex) / getWidth());
                                if (!edgeEffect.isFinished()) {
                                    edgeEffect.onRelease();
                                }
                            } else if (i12 > scrollRange) {
                                i8.l.u(edgeEffect, i11 / getHeight(), 1.0f - (motionEvent.getX(iFindPointerIndex) / getWidth()));
                                if (!edgeEffect2.isFinished()) {
                                    edgeEffect2.onRelease();
                                }
                            }
                            if (edgeEffect2.isFinished()) {
                            }
                            WeakHashMap weakHashMap3 = y0.f7923a;
                            h0.k(this);
                        } else if (z8) {
                            this.D.clear();
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.C && getChildCount() > 0 && this.f1204v.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap weakHashMap4 = y0.f7923a;
                    h0.k(this);
                }
                this.J = -1;
                this.C = false;
                velocityTracker = this.D;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.D = null;
                }
                v(0);
                this.f1205w.onRelease();
                this.f1206x.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f1207y = (int) motionEvent.getY(actionIndex);
                this.J = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                p(motionEvent);
                this.f1207y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.J));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.C && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f1204v.isFinished()) {
                this.f1204v.abortAnimation();
                v(1);
            }
            this.f1207y = (int) motionEvent.getY();
            this.J = motionEvent.getPointerId(0);
            uVar.h(2, 0);
        }
        VelocityTracker velocityTracker3 = this.D;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public final void p(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.J) {
            int i9 = actionIndex == 0 ? 1 : 0;
            this.f1207y = (int) motionEvent.getY(i9);
            this.J = motionEvent.getPointerId(i9);
            VelocityTracker velocityTracker = this.D;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean q(int i9, int i10, int i11, int i12) {
        boolean z;
        boolean z8;
        getOverScrollMode();
        computeHorizontalScrollRange();
        computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        computeVerticalScrollExtent();
        int i13 = i11 + i9;
        if (i10 <= 0 && i10 >= 0) {
            z = false;
        } else {
            i10 = 0;
            z = true;
        }
        if (i13 > i12) {
            z8 = true;
        } else if (i13 < 0) {
            z8 = true;
            i12 = 0;
        } else {
            i12 = i13;
            z8 = false;
        }
        if (z8 && !this.Q.g(1)) {
            this.f1204v.springBack(i10, i12, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i10, i12, z, z8);
        return z || z8;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean r(int i9, int i10, int i11) {
        boolean z;
        int height = getHeight();
        int scrollY = getScrollY();
        int i12 = height + scrollY;
        boolean z8 = i9 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z9 = false;
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = focusables.get(i13);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i10 < bottom && top < i11) {
                boolean z10 = i10 < top && bottom < i11;
                if (view == null) {
                    view = view2;
                    z9 = z10;
                } else {
                    boolean z11 = (z8 && top < view.getTop()) || (!z8 && bottom > view.getBottom());
                    if (z9) {
                        if (z10 && z11) {
                            view = view2;
                        }
                    } else if (z10) {
                        view = view2;
                        z9 = true;
                    } else if (z11) {
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i10 < scrollY || i11 > i12) {
            i(z8 ? i10 - scrollY : i11 - i12);
            z = true;
        } else {
            z = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i9);
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.z) {
            this.B = view2;
        } else {
            Rect rect = this.f1203u;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iH = h(rect);
            if (iH != 0) {
                scrollBy(0, iH);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iH = h(rect);
        boolean z8 = iH != 0;
        if (z8) {
            if (z) {
                scrollBy(0, iH);
            } else {
                t(0, iH, false);
            }
        }
        return z8;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.D) != null) {
            velocityTracker.recycle();
            this.D = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.z = true;
        super.requestLayout();
    }

    public final boolean s(EdgeEffect edgeEffect, int i9) {
        if (i9 > 0) {
            return true;
        }
        float fL = i8.l.l(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i9) * 0.35f;
        float f9 = this.f1201s * 0.015f;
        double dLog = Math.log(fAbs / f9);
        double d9 = T;
        return ((float) (Math.exp((d9 / (d9 - 1.0d)) * dLog) * ((double) f9))) < fL;
    }

    @Override // android.view.View
    public final void scrollTo(int i9, int i10) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i9 < 0) {
                i9 = 0;
            } else if (width + i9 > width2) {
                i9 = width2 - width;
            }
            if (height >= height2 || i10 < 0) {
                i10 = 0;
            } else if (height + i10 > height2) {
                i10 = height2 - height;
            }
            if (i9 == getScrollX() && i10 == getScrollY()) {
                return;
            }
            super.scrollTo(i9, i10);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.E) {
            this.E = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        u uVar = this.Q;
        if (uVar.f7902d) {
            WeakHashMap weakHashMap = y0.f7923a;
            n0.z(uVar.f7901c);
        }
        uVar.f7902d = z;
    }

    public void setOnScrollChangeListener(l lVar) {
        this.S = lVar;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.F = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i9) {
        return this.Q.h(i9, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        v(0);
    }

    public final void t(int i9, int i10, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f1202t > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f1204v.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i10 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z) {
                this.Q.h(2, 1);
            } else {
                v(1);
            }
            this.N = getScrollY();
            WeakHashMap weakHashMap = y0.f7923a;
            h0.k(this);
        } else {
            if (!this.f1204v.isFinished()) {
                this.f1204v.abortAnimation();
                v(1);
            }
            scrollBy(i9, i10);
        }
        this.f1202t = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean u(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.f1205w;
        if (i8.l.l(edgeEffect) != 0.0f) {
            i8.l.u(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z = true;
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.f1206x;
        if (i8.l.l(edgeEffect2) == 0.0f) {
            return z;
        }
        i8.l.u(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public final void v(int i9) {
        this.Q.i(i9);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i9);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i9, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, layoutParams);
    }
}
