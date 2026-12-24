package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.ListView;
import java.util.WeakHashMap;
import r2.h0;
import r2.n0;
import r2.u;
import r2.v;
import r2.w;
import r2.x;
import r2.y0;
import v2.i;
import w3.a;
import w3.d;
import w3.e;
import w3.f;
import w3.g;
import w3.h;
import w3.j;
import w3.k;

/* JADX INFO: loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements w, v {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final int[] f1972f0 = {R.attr.enabled};
    public final int[] A;
    public final int[] B;
    public final int[] C;
    public boolean D;
    public final int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public int J;
    public final DecelerateInterpolator K;
    public final a L;
    public int M;
    public int N;
    public final int O;
    public final int P;
    public int Q;
    public final e R;
    public g S;
    public g T;
    public h U;
    public h V;
    public boolean W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f1973a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f1974b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final f f1975c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final g f1976d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final g f1977e0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f1978s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j f1979t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1980u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f1981v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f1982w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f1983x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final x f1984y;
    public final u z;

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1980u = false;
        this.f1982w = -1.0f;
        this.A = new int[2];
        this.B = new int[2];
        this.C = new int[2];
        this.J = -1;
        this.M = -1;
        this.f1975c0 = new f(this, 0);
        this.f1976d0 = new g(this, 2);
        this.f1977e0 = new g(this, 3);
        this.f1981v = ViewConfiguration.get(context).getScaledTouchSlop();
        this.E = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.K = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f1973a0 = (int) (displayMetrics.density * 40.0f);
        a aVar = new a(getContext());
        float f9 = aVar.getContext().getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = aVar.getContext().obtainStyledAttributes(v3.a.f9155a);
        aVar.f9632t = typedArrayObtainStyledAttributes.getColor(0, -328966);
        typedArrayObtainStyledAttributes.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        WeakHashMap weakHashMap = y0.f7923a;
        n0.s(aVar, f9 * 4.0f);
        shapeDrawable.getPaint().setColor(aVar.f9632t);
        h0.q(aVar, shapeDrawable);
        this.L = aVar;
        e eVar = new e(getContext());
        this.R = eVar;
        eVar.c(1);
        this.L.setImageDrawable(this.R);
        this.L.setVisibility(8);
        addView(this.L);
        setChildrenDrawingOrderEnabled(true);
        int i9 = (int) (displayMetrics.density * 64.0f);
        this.P = i9;
        this.f1982w = i9;
        this.f1984y = new x();
        this.z = new u(this);
        setNestedScrollingEnabled(true);
        int i10 = -this.f1973a0;
        this.F = i10;
        this.O = i10;
        k(1.0f);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f1972f0);
        setEnabled(typedArrayObtainStyledAttributes2.getBoolean(0, true));
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void setColorViewAlpha(int i9) {
        this.L.getBackground().setAlpha(i9);
        this.R.setAlpha(i9);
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

    @Override // r2.w
    public final void d(View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        if (i13 != 0) {
            return;
        }
        int i14 = iArr[1];
        int[] iArr2 = this.B;
        if (i13 == 0) {
            this.z.d(i9, i10, i11, i12, iArr2, i13, iArr);
        }
        int i15 = i12 - (iArr[1] - i14);
        int i16 = i15 == 0 ? i12 + this.B[1] : i15;
        if (i16 >= 0 || g()) {
            return;
        }
        float fAbs = this.f1983x + Math.abs(i16);
        this.f1983x = fAbs;
        j(fAbs);
        iArr[1] = iArr[1] + i15;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f9, float f10, boolean z) {
        return this.z.a(f9, f10, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f9, float f10) {
        return this.z.b(f9, f10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i9, int i10, int[] iArr, int[] iArr2) {
        return this.z.c(i9, i10, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i9, int i10, int i11, int i12, int[] iArr) {
        return this.z.e(i9, i10, i11, i12, iArr, 0, null);
    }

    @Override // r2.v
    public final void e(View view, int i9, int i10, int i11, int i12, int i13) {
        d(view, i9, i10, i11, i12, i13, this.C);
    }

    @Override // r2.v
    public final boolean f(View view, View view2, int i9, int i10) {
        if (i10 == 0) {
            return onStartNestedScroll(view, view2, i9);
        }
        return false;
    }

    public final boolean g() {
        View view = this.f1978s;
        return view instanceof ListView ? i.a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i9, int i10) {
        int i11 = this.M;
        if (i11 < 0) {
            return i10;
        }
        if (i10 == i9 - 1) {
            return i11;
        }
        return i10 >= i11 ? i10 + 1 : i10;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        x xVar = this.f1984y;
        return xVar.f7917b | xVar.f7916a;
    }

    public int getProgressCircleDiameter() {
        return this.f1973a0;
    }

    public int getProgressViewEndOffset() {
        return this.P;
    }

    public int getProgressViewStartOffset() {
        return this.O;
    }

    public final void h() {
        if (this.f1978s == null) {
            for (int i9 = 0; i9 < getChildCount(); i9++) {
                View childAt = getChildAt(i9);
                if (!childAt.equals(this.L)) {
                    this.f1978s = childAt;
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.z.g(0);
    }

    public final void i(float f9) {
        int i9 = 1;
        if (f9 > this.f1982w) {
            m(true, true);
            return;
        }
        this.f1980u = false;
        e eVar = this.R;
        d dVar = eVar.f9659s;
        dVar.f9641e = 0.0f;
        dVar.f9642f = 0.0f;
        eVar.invalidateSelf();
        f fVar = new f(this, i9);
        this.N = this.F;
        g gVar = this.f1977e0;
        gVar.reset();
        gVar.setDuration(200L);
        gVar.setInterpolator(this.K);
        a aVar = this.L;
        aVar.f9631s = fVar;
        aVar.clearAnimation();
        this.L.startAnimation(gVar);
        e eVar2 = this.R;
        d dVar2 = eVar2.f9659s;
        if (dVar2.f9650n) {
            dVar2.f9650n = false;
        }
        eVar2.invalidateSelf();
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.z.f7902d;
    }

    public final void j(float f9) {
        h hVar;
        h hVar2;
        e eVar = this.R;
        d dVar = eVar.f9659s;
        if (!dVar.f9650n) {
            dVar.f9650n = true;
        }
        eVar.invalidateSelf();
        float fMin = Math.min(1.0f, Math.abs(f9 / this.f1982w));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f9) - this.f1982w;
        int i9 = this.Q;
        if (i9 <= 0) {
            i9 = this.P;
        }
        float f10 = i9;
        double dMax = Math.max(0.0f, Math.min(fAbs, f10 * 2.0f) / f10) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i10 = this.O + ((int) ((f10 * fMin) + (f10 * fPow * 2.0f)));
        if (this.L.getVisibility() != 0) {
            this.L.setVisibility(0);
        }
        this.L.setScaleX(1.0f);
        this.L.setScaleY(1.0f);
        if (f9 < this.f1982w) {
            if (this.R.f9659s.f9656t > 76 && ((hVar2 = this.U) == null || !hVar2.hasStarted() || hVar2.hasEnded())) {
                h hVar3 = new h(this, this.R.f9659s.f9656t, 76);
                hVar3.setDuration(300L);
                a aVar = this.L;
                aVar.f9631s = null;
                aVar.clearAnimation();
                this.L.startAnimation(hVar3);
                this.U = hVar3;
            }
        } else if (this.R.f9659s.f9656t < 255 && ((hVar = this.V) == null || !hVar.hasStarted() || hVar.hasEnded())) {
            h hVar4 = new h(this, this.R.f9659s.f9656t, 255);
            hVar4.setDuration(300L);
            a aVar2 = this.L;
            aVar2.f9631s = null;
            aVar2.clearAnimation();
            this.L.startAnimation(hVar4);
            this.V = hVar4;
        }
        e eVar2 = this.R;
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        d dVar2 = eVar2.f9659s;
        dVar2.f9641e = 0.0f;
        dVar2.f9642f = fMin2;
        eVar2.invalidateSelf();
        e eVar3 = this.R;
        float fMin3 = Math.min(1.0f, fMax);
        d dVar3 = eVar3.f9659s;
        if (fMin3 != dVar3.f9652p) {
            dVar3.f9652p = fMin3;
        }
        eVar3.invalidateSelf();
        e eVar4 = this.R;
        eVar4.f9659s.f9643g = ((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f;
        eVar4.invalidateSelf();
        setTargetOffsetTopAndBottom(i10 - this.F);
    }

    public final void k(float f9) {
        int i9 = this.N;
        setTargetOffsetTopAndBottom((i9 + ((int) ((this.O - i9) * f9))) - this.L.getTop());
    }

    public final void l() {
        this.L.clearAnimation();
        this.R.stop();
        this.L.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.O - this.F);
        this.F = this.L.getTop();
    }

    public final void m(boolean z, boolean z8) {
        if (this.f1980u != z) {
            this.W = z8;
            h();
            this.f1980u = z;
            f fVar = this.f1975c0;
            if (!z) {
                g gVar = new g(this, 1);
                this.T = gVar;
                gVar.setDuration(150L);
                a aVar = this.L;
                aVar.f9631s = fVar;
                aVar.clearAnimation();
                this.L.startAnimation(this.T);
                return;
            }
            this.N = this.F;
            g gVar2 = this.f1976d0;
            gVar2.reset();
            gVar2.setDuration(200L);
            gVar2.setInterpolator(this.K);
            if (fVar != null) {
                this.L.f9631s = fVar;
            }
            this.L.clearAnimation();
            this.L.startAnimation(gVar2);
        }
    }

    public final void n(float f9) {
        float f10 = this.H;
        float f11 = f9 - f10;
        int i9 = this.f1981v;
        if (f11 <= i9 || this.I) {
            return;
        }
        this.G = f10 + i9;
        this.I = true;
        this.R.setAlpha(76);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        h();
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled() || g() || this.f1980u || this.D) {
            return false;
        }
        if (actionMasked == 0) {
            setTargetOffsetTopAndBottom(this.O - this.L.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.J = pointerId;
            this.I = false;
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            this.H = motionEvent.getY(iFindPointerIndex);
        } else if (actionMasked == 1) {
            this.I = false;
            this.J = -1;
        } else if (actionMasked == 2) {
            int i9 = this.J;
            if (i9 == -1) {
                Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but don't have an active pointer id.");
                return false;
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(i9);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            n(motionEvent.getY(iFindPointerIndex2));
        } else if (actionMasked == 3) {
            this.I = false;
            this.J = -1;
        } else if (actionMasked == 6) {
            int actionIndex = motionEvent.getActionIndex();
            if (motionEvent.getPointerId(actionIndex) == this.J) {
                this.J = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
            }
        }
        return this.I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f1978s == null) {
            h();
        }
        View view = this.f1978s;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.L.getMeasuredWidth();
        int measuredHeight2 = this.L.getMeasuredHeight();
        int i13 = measuredWidth / 2;
        int i14 = measuredWidth2 / 2;
        int i15 = this.F;
        this.L.layout(i13 - i14, i15, i13 + i14, measuredHeight2 + i15);
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.f1978s == null) {
            h();
        }
        View view = this.f1978s;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.L.measure(View.MeasureSpec.makeMeasureSpec(this.f1973a0, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f1973a0, 1073741824));
        this.M = -1;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if (getChildAt(i11) == this.L) {
                this.M = i11;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f9, float f10, boolean z) {
        return dispatchNestedFling(f9, f10, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f9, float f10) {
        return dispatchNestedPreFling(f9, f10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i9, int i10, int[] iArr) {
        if (i10 > 0) {
            float f9 = this.f1983x;
            if (f9 > 0.0f) {
                float f10 = i10;
                if (f10 > f9) {
                    iArr[1] = (int) f9;
                    this.f1983x = 0.0f;
                } else {
                    this.f1983x = f9 - f10;
                    iArr[1] = i10;
                }
                j(this.f1983x);
            }
        }
        int i11 = i9 - iArr[0];
        int i12 = i10 - iArr[1];
        int[] iArr2 = this.A;
        if (dispatchNestedPreScroll(i11, i12, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i9, int i10, int i11, int i12) {
        d(view, i9, i10, i11, i12, 0, this.C);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i9) {
        this.f1984y.f7916a = i9;
        startNestedScroll(i9 & 2);
        this.f1983x = 0.0f;
        this.D = true;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        k kVar = (k) parcelable;
        super.onRestoreInstanceState(kVar.getSuperState());
        setRefreshing(kVar.f9672s);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new k(super.onSaveInstanceState(), this.f1980u);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i9) {
        return (!isEnabled() || this.f1980u || (i9 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.f1984y.f7916a = 0;
        this.D = false;
        float f9 = this.f1983x;
        if (f9 > 0.0f) {
            i(f9);
            this.f1983x = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled() || g() || this.f1980u || this.D) {
            return false;
        }
        if (actionMasked == 0) {
            this.J = motionEvent.getPointerId(0);
            this.I = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.J);
                if (iFindPointerIndex < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.I) {
                    float y8 = (motionEvent.getY(iFindPointerIndex) - this.G) * 0.5f;
                    this.I = false;
                    i(y8);
                }
                this.J = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.J);
                if (iFindPointerIndex2 < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y9 = motionEvent.getY(iFindPointerIndex2);
                n(y9);
                if (this.I) {
                    float f9 = (y9 - this.G) * 0.5f;
                    if (f9 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j(f9);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e("SwipeRefreshLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.J = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    int actionIndex2 = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex2) == this.J) {
                        this.J = motionEvent.getPointerId(actionIndex2 == 0 ? 1 : 0);
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent;
        View view = this.f1978s;
        if (view != null) {
            WeakHashMap weakHashMap = y0.f7923a;
            if (!n0.p(view)) {
                if (this.f1974b0 || (parent = getParent()) == null) {
                    return;
                }
                parent.requestDisallowInterceptTouchEvent(z);
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void setAnimationProgress(float f9) {
        this.L.setScaleX(f9);
        this.L.setScaleY(f9);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        h();
        e eVar = this.R;
        d dVar = eVar.f9659s;
        dVar.f9645i = iArr;
        dVar.a(0);
        dVar.a(0);
        eVar.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i9 = 0; i9 < iArr.length; i9++) {
            iArr2[i9] = i2.h.b(context, iArr[i9]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i9) {
        this.f1982w = i9;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        l();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z) {
        this.f1974b0 = z;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        u uVar = this.z;
        if (uVar.f7902d) {
            WeakHashMap weakHashMap = y0.f7923a;
            n0.z(uVar.f7901c);
        }
        uVar.f7902d = z;
    }

    public void setOnChildScrollUpCallback(w3.i iVar) {
    }

    public void setOnRefreshListener(j jVar) {
        this.f1979t = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i9) {
        setProgressBackgroundColorSchemeResource(i9);
    }

    public void setProgressBackgroundColorSchemeColor(int i9) {
        this.L.setBackgroundColor(i9);
    }

    public void setProgressBackgroundColorSchemeResource(int i9) {
        setProgressBackgroundColorSchemeColor(i2.h.b(getContext(), i9));
    }

    public void setRefreshing(boolean z) {
        if (!z || this.f1980u == z) {
            m(z, false);
            return;
        }
        this.f1980u = z;
        setTargetOffsetTopAndBottom((this.P + this.O) - this.F);
        this.W = false;
        f fVar = this.f1975c0;
        this.L.setVisibility(0);
        this.R.setAlpha(255);
        g gVar = new g(this, 0);
        this.S = gVar;
        gVar.setDuration(this.E);
        if (fVar != null) {
            this.L.f9631s = fVar;
        }
        this.L.clearAnimation();
        this.L.startAnimation(this.S);
    }

    public void setSize(int i9) {
        if (i9 == 0 || i9 == 1) {
            this.f1973a0 = (int) (getResources().getDisplayMetrics().density * (i9 == 0 ? 56.0f : 40.0f));
            this.L.setImageDrawable(null);
            this.R.c(i9);
            this.L.setImageDrawable(this.R);
        }
    }

    public void setSlingshotDistance(int i9) {
        this.Q = i9;
    }

    public void setTargetOffsetTopAndBottom(int i9) {
        this.L.bringToFront();
        y0.k(this.L, i9);
        this.F = this.L.getTop();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i9) {
        return this.z.h(i9, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.z.i(0);
    }
}
