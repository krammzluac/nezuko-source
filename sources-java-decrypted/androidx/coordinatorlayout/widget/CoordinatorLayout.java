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
        L = r8 != null ? r8.getName() : null;
        O = new c0.v(3);
        M = new Class[]{Context.class, AttributeSet.class};
        N = new ThreadLocal();
        P = new d();
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.f1173s = new ArrayList();
        this.f1174t = new h(2);
        this.f1175u = new ArrayList();
        this.f1176v = new ArrayList();
        this.f1177w = new int[2];
        this.f1178x = new int[2];
        this.K = new x();
        int[] iArr = a.f4165a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.A = intArray;
            float f9 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i9 = 0; i9 < length; i9++) {
                int[] iArr2 = this.A;
                iArr2[i9] = (int) (iArr2[i9] * f9);
            }
        }
        this.H = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        w();
        super.setOnHierarchyChangeListener(new c(this));
        WeakHashMap weakHashMap = y0.f7923a;
        if (h0.c(this) == 0) {
            h0.s(this, 1);
        }
    }

    public static Rect g() {
        Rect rect = (Rect) P.a();
        return rect == null ? new Rect() : rect;
    }

    public static void l(int i9, Rect rect, Rect rect2, f2.d dVar, int i10, int i11) {
        int iWidth;
        int iHeight;
        int i12 = dVar.f4336c;
        if (i12 == 0) {
            i12 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i12, i9);
        int i13 = dVar.f4337d;
        if ((i13 & 7) == 0) {
            i13 |= 8388611;
        }
        if ((i13 & 112) == 0) {
            i13 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i13, i9);
        int i14 = absoluteGravity & 7;
        int i15 = absoluteGravity & 112;
        int i16 = absoluteGravity2 & 7;
        int i17 = absoluteGravity2 & 112;
        if (i16 != 1) {
            iWidth = i16 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i17 != 16) {
            iHeight = i17 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i14 == 1) {
            iWidth -= i10 / 2;
        } else if (i14 != 5) {
            iWidth -= i10;
        }
        if (i15 == 16) {
            iHeight -= i11 / 2;
        } else if (i15 != 80) {
            iHeight -= i11;
        }
        rect2.set(iWidth, iHeight, i10 + iWidth, i11 + iHeight);
    }

    public static f2.d n(View view) {
        f2.d dVar = (f2.d) view.getLayoutParams();
        if (!dVar.f4335b) {
            b bVar = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                bVar = (b) superclass.getAnnotation(b.class);
                if (bVar != null) {
                    break;
                }
            }
            if (bVar != null) {
                try {
                    f2.a aVar = (f2.a) bVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    f2.a aVar2 = dVar.f4334a;
                    if (aVar2 != aVar) {
                        if (aVar2 != null) {
                            aVar2.e();
                        }
                        dVar.f4334a = aVar;
                        dVar.f4335b = true;
                        if (aVar != null) {
                            aVar.c(dVar);
                        }
                    }
                } catch (Exception e9) {
                    Log.e("CoordinatorLayout", "Default behavior class " + bVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e9);
                }
            }
            dVar.f4335b = true;
        }
        return dVar;
    }

    public static void u(View view, int i9) {
        f2.d dVar = (f2.d) view.getLayoutParams();
        int i10 = dVar.f4342i;
        if (i10 != i9) {
            y0.j(view, i9 - i10);
            dVar.f4342i = i9;
        }
    }

    public static void v(View view, int i9) {
        f2.d dVar = (f2.d) view.getLayoutParams();
        int i10 = dVar.f4343j;
        if (i10 != i9) {
            y0.k(view, i9 - i10);
            dVar.f4343j = i9;
        }
    }

    @Override // r2.v
    public final void a(View view, View view2, int i9, int i10) {
        x xVar = this.K;
        if (i10 == 1) {
            xVar.f7917b = i9;
        } else {
            xVar.f7916a = i9;
        }
        this.C = view2;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            ((f2.d) getChildAt(i11).getLayoutParams()).getClass();
        }
    }

    @Override // r2.v
    public final void b(View view, int i9) {
        x xVar = this.K;
        if (i9 == 1) {
            xVar.f7917b = 0;
        } else {
            xVar.f7916a = 0;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            f2.d dVar = (f2.d) childAt.getLayoutParams();
            if (dVar.a(i9)) {
                f2.a aVar = dVar.f4334a;
                if (aVar != null) {
                    aVar.p(childAt, view, i9);
                }
                if (i9 == 0) {
                    dVar.f4347n = false;
                } else if (i9 == 1) {
                    dVar.f4348o = false;
                }
                dVar.getClass();
            }
        }
        this.C = null;
    }

    @Override // r2.v
    public final void c(View view, int i9, int i10, int[] iArr, int i11) {
        f2.a aVar;
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        boolean z = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f2.d dVar = (f2.d) childAt.getLayoutParams();
                if (dVar.a(i11) && (aVar = dVar.f4334a) != null) {
                    int[] iArr2 = this.f1177w;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    aVar.j(childAt, view, i10, iArr2, i11);
                    iMax = i9 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i10 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z) {
            p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f2.d) && super.checkLayoutParams(layoutParams);
    }

    @Override // r2.w
    public final void d(View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        f2.a aVar;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                f2.d dVar = (f2.d) childAt.getLayoutParams();
                if (dVar.a(i13) && (aVar = dVar.f4334a) != null) {
                    int[] iArr2 = this.f1177w;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    aVar.k(this, childAt, i10, i11, i12, iArr2);
                    iMax = i11 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i12 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z) {
            p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j5) {
        f2.a aVar = ((f2.d) view.getLayoutParams()).f4334a;
        if (aVar != null) {
            aVar.getClass();
        }
        return super.drawChild(canvas, view, j5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.H;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // r2.v
    public final void e(View view, int i9, int i10, int i11, int i12, int i13) {
        d(view, i9, i10, i11, i12, 0, this.f1178x);
    }

    @Override // r2.v
    public final boolean f(View view, View view2, int i9, int i10) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                f2.d dVar = (f2.d) childAt.getLayoutParams();
                f2.a aVar = dVar.f4334a;
                if (aVar != null) {
                    boolean zO = aVar.o(childAt, i9, i10);
                    z |= zO;
                    if (i10 == 0) {
                        dVar.f4347n = zO;
                    } else if (i10 == 1) {
                        dVar.f4348o = zO;
                    }
                } else if (i10 == 0) {
                    dVar.f4347n = false;
                } else if (i10 == 1) {
                    dVar.f4348o = false;
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f2.d();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f2.d(getContext(), attributeSet);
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
        x xVar = this.K;
        return xVar.f7917b | xVar.f7916a;
    }

    public Drawable getStatusBarBackground() {
        return this.H;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void h(f2.d dVar, Rect rect, int i9, int i10) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i9) - ((ViewGroup.MarginLayoutParams) dVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i10) - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin));
        rect.set(iMax, iMax2, i9 + iMax, i10 + iMax2);
    }

    public final void i(View view, Rect rect, boolean z) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            k(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList j(View view) {
        h hVar = this.f1174t;
        int i9 = ((k) hVar.f4736d).f6805u;
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < i9; i10++) {
            ArrayList arrayList2 = (ArrayList) ((k) hVar.f4736d).j(i10);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(((k) hVar.f4736d).h(i10));
            }
        }
        ArrayList arrayList3 = this.f1176v;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    public final void k(View view, Rect rect) {
        ThreadLocal threadLocal = g.f4352a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = g.f4352a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        g.a(this, view, matrix);
        ThreadLocal threadLocal3 = g.f4353b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final int m(int i9) {
        StringBuilder sb;
        int[] iArr = this.A;
        if (iArr == null) {
            sb = new StringBuilder("No keylines defined for ");
            sb.append(this);
            sb.append(" - attempted index lookup ");
            sb.append(i9);
        } else {
            if (i9 >= 0 && i9 < iArr.length) {
                return iArr[i9];
            }
            sb = new StringBuilder("Keyline index ");
            sb.append(i9);
            sb.append(" out of range for ");
            sb.append(this);
        }
        Log.e("CoordinatorLayout", sb.toString());
        return 0;
    }

    public final boolean o(View view, int i9, int i10) {
        d dVar = P;
        Rect rectG = g();
        k(view, rectG);
        try {
            return rectG.contains(i9, i10);
        } finally {
            rectG.setEmpty();
            dVar.b(rectG);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t(false);
        if (this.E) {
            if (this.D == null) {
                this.D = new e(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.D);
        }
        if (this.F == null) {
            WeakHashMap weakHashMap = y0.f7923a;
            if (h0.b(this)) {
                l0.c(this);
            }
        }
        this.z = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t(false);
        if (this.E && this.D != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.D);
        }
        View view = this.C;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.z = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.G || this.H == null) {
            return;
        }
        i2 i2Var = this.F;
        int iD = i2Var != null ? i2Var.d() : 0;
        if (iD > 0) {
            this.H.setBounds(0, 0, getWidth(), iD);
            this.H.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            t(true);
        }
        boolean zR = r(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            t(true);
        }
        return zR;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        f2.a aVar;
        WeakHashMap weakHashMap = y0.f7923a;
        int iD = i0.d(this);
        ArrayList arrayList = this.f1173s;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            View view = (View) arrayList.get(i13);
            if (view.getVisibility() != 8 && ((aVar = ((f2.d) view.getLayoutParams()).f4334a) == null || !aVar.g(this, view, iD))) {
                q(view, iD);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0166  */
    /* JADX WARN: Code duplicated, block: B:75:0x016e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        boolean z;
        int i11;
        int i12;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        f2.a aVar;
        int i13;
        ArrayList arrayList;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        s();
        int childCount = getChildCount();
        int i21 = 0;
        loop0: while (true) {
            if (i21 >= childCount) {
                z = false;
                break;
            }
            View childAt = getChildAt(i21);
            h hVar = this.f1174t;
            int i22 = ((k) hVar.f4736d).f6805u;
            for (int i23 = 0; i23 < i22; i23++) {
                ArrayList arrayList2 = (ArrayList) ((k) hVar.f4736d).j(i23);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z = true;
                    break loop0;
                }
            }
            i21++;
        }
        if (z != this.E) {
            if (z) {
                if (this.z) {
                    if (this.D == null) {
                        this.D = new e(this);
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.D);
                }
                this.E = true;
            } else {
                if (this.z && this.D != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.D);
                }
                this.E = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = y0.f7923a;
        int iD = i0.d(this);
        boolean z8 = iD == 1;
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        int i24 = paddingLeft + paddingRight;
        int i25 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z9 = this.F != null && h0.b(this);
        ArrayList arrayList3 = this.f1173s;
        int size3 = arrayList3.size();
        int i26 = suggestedMinimumWidth;
        int i27 = suggestedMinimumHeight;
        int iCombineMeasuredStates = 0;
        int i28 = 0;
        while (i28 < size3) {
            View view = (View) arrayList3.get(i28);
            int i29 = iCombineMeasuredStates;
            if (view.getVisibility() == 8) {
                i13 = size3;
                arrayList = arrayList3;
                i18 = paddingLeft;
                i14 = paddingRight;
                i15 = iD;
                iCombineMeasuredStates = i29;
                i20 = i28;
            } else {
                f2.d dVar = (f2.d) view.getLayoutParams();
                int i30 = dVar.f4338e;
                if (i30 < 0 || mode == 0) {
                    i11 = i28;
                    i12 = i27;
                } else {
                    int iM = m(i30);
                    i11 = i28;
                    int i31 = dVar.f4336c;
                    if (i31 == 0) {
                        i31 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i31, iD) & 7;
                    i12 = i27;
                    if ((absoluteGravity == 3 && !z8) || (absoluteGravity == 5 && z8)) {
                        iMax = Math.max(0, (size - paddingRight) - iM);
                    } else if ((absoluteGravity == 5 && !z8) || (absoluteGravity == 3 && z8)) {
                        iMax = Math.max(0, iM - paddingLeft);
                    }
                    if (z9 || h0.b(view)) {
                        iMakeMeasureSpec = i9;
                        iMakeMeasureSpec2 = i10;
                    } else {
                        int iC = this.F.c() + this.F.b();
                        int iA = this.F.a() + this.F.d();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                    }
                    aVar = dVar.f4334a;
                    if (aVar != null) {
                        i20 = i11;
                        i14 = paddingRight;
                        i16 = i12;
                        i18 = paddingLeft;
                        i19 = i29;
                        i15 = iD;
                        i17 = i26;
                        i13 = size3;
                        arrayList = arrayList3;
                        if (!aVar.h(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2)) {
                        }
                        int iMax2 = Math.max(i17, view.getMeasuredWidth() + i24 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                        int iMax3 = Math.max(i16, view.getMeasuredHeight() + i25 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                        i26 = iMax2;
                        iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                        i27 = iMax3;
                    } else {
                        i13 = size3;
                        arrayList = arrayList3;
                        i14 = paddingRight;
                        i15 = iD;
                        i16 = i12;
                        i17 = i26;
                        i18 = paddingLeft;
                        i19 = i29;
                        i20 = i11;
                    }
                    measureChildWithMargins(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                    int iMax4 = Math.max(i17, view.getMeasuredWidth() + i24 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                    int iMax5 = Math.max(i16, view.getMeasuredHeight() + i25 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                    i26 = iMax4;
                    iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                    i27 = iMax5;
                }
                iMax = 0;
                if (z9) {
                    iMakeMeasureSpec = i9;
                    iMakeMeasureSpec2 = i10;
                } else {
                    iMakeMeasureSpec = i9;
                    iMakeMeasureSpec2 = i10;
                }
                aVar = dVar.f4334a;
                if (aVar != null) {
                    i20 = i11;
                    i14 = paddingRight;
                    i16 = i12;
                    i18 = paddingLeft;
                    i19 = i29;
                    i15 = iD;
                    i17 = i26;
                    i13 = size3;
                    arrayList = arrayList3;
                    if (!aVar.h(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2)) {
                    }
                    int iMax6 = Math.max(i17, view.getMeasuredWidth() + i24 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                    int iMax7 = Math.max(i16, view.getMeasuredHeight() + i25 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                    i26 = iMax6;
                    iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                    i27 = iMax7;
                } else {
                    i13 = size3;
                    arrayList = arrayList3;
                    i14 = paddingRight;
                    i15 = iD;
                    i16 = i12;
                    i17 = i26;
                    i18 = paddingLeft;
                    i19 = i29;
                    i20 = i11;
                }
                measureChildWithMargins(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                int iMax8 = Math.max(i17, view.getMeasuredWidth() + i24 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                int iMax9 = Math.max(i16, view.getMeasuredHeight() + i25 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                i26 = iMax8;
                iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                i27 = iMax9;
            }
            i28 = i20 + 1;
            paddingLeft = i18;
            paddingRight = i14;
            iD = i15;
            size3 = i13;
            arrayList3 = arrayList;
        }
        int i32 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(i26, i9, (-16777216) & i32), View.resolveSizeAndState(i27, i10, i32 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f9, float f10, boolean z) {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                f2.d dVar = (f2.d) childAt.getLayoutParams();
                if (dVar.a(0)) {
                    f2.a aVar = dVar.f4334a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f9, float f10) {
        f2.a aVar;
        int childCount = getChildCount();
        boolean zI = false;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                f2.d dVar = (f2.d) childAt.getLayoutParams();
                if (dVar.a(0) && (aVar = dVar.f4334a) != null) {
                    zI |= aVar.i(view);
                }
            }
        }
        return zI;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i9, int i10, int[] iArr) {
        c(view, i9, i10, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i9, int i10, int i11, int i12) {
        e(view, i9, i10, i11, i12, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i9) {
        a(view, view2, i9, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.f10743s);
        SparseArray sparseArray = fVar.f4351u;
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            int id = childAt.getId();
            f2.a aVar = n(childAt).f4334a;
            if (id != -1 && aVar != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                aVar.m(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableN;
        f fVar = new f(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            int id = childAt.getId();
            f2.a aVar = ((f2.d) childAt.getLayoutParams()).f4334a;
            if (id != -1 && aVar != null && (parcelableN = aVar.n(childAt)) != null) {
                sparseArray.append(id, parcelableN);
            }
        }
        fVar.f4351u = sparseArray;
        return fVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i9) {
        return f(view, view2, i9, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
      0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0022, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zR;
        boolean zQ;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.B == null) {
            zR = r(motionEvent, 1);
            if (!zR) {
                zQ = false;
            }
            motionEventObtain = null;
            if (this.B == null) {
                zQ |= super.onTouchEvent(motionEvent);
            } else if (zR) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                t(false);
            }
            return zQ;
        }
        zR = false;
        f2.a aVar = ((f2.d) this.B.getLayoutParams()).f4334a;
        if (aVar != null) {
            zQ = aVar.q(this.B, motionEvent);
        } else {
            zQ = false;
        }
        motionEventObtain = null;
        if (this.B == null) {
            zQ |= super.onTouchEvent(motionEvent);
        } else if (zR) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked != 1) {
            t(false);
        } else {
            t(false);
        }
        return zQ;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x027f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e6  */
    public final void p(int i9) {
        int i10;
        Rect rect;
        int i11;
        ArrayList arrayList;
        boolean z;
        boolean z8;
        int width;
        int i12;
        int i13;
        int i14;
        int height;
        int i15;
        int i16;
        int i17;
        View view;
        d dVar;
        f2.a aVar;
        WeakHashMap weakHashMap = y0.f7923a;
        int iD = i0.d(this);
        ArrayList arrayList2 = this.f1173s;
        int size = arrayList2.size();
        Rect rectG = g();
        Rect rectG2 = g();
        Rect rectG3 = g();
        int i18 = 0;
        while (true) {
            d dVar2 = P;
            if (i18 >= size) {
                Rect rect2 = rectG3;
                rectG.setEmpty();
                dVar2.b(rectG);
                rectG2.setEmpty();
                dVar2.b(rectG2);
                rect2.setEmpty();
                dVar2.b(rect2);
                return;
            }
            View view2 = (View) arrayList2.get(i18);
            f2.d dVar3 = (f2.d) view2.getLayoutParams();
            if (i9 == 0 && view2.getVisibility() == 8) {
                arrayList = arrayList2;
                i11 = size;
                rect = rectG3;
                i10 = i18;
            } else {
                int i19 = 0;
                while (i19 < i18) {
                    if (dVar3.f4345l == ((View) arrayList2.get(i19))) {
                        f2.d dVar4 = (f2.d) view2.getLayoutParams();
                        if (dVar4.f4344k != null) {
                            Rect rectG4 = g();
                            Rect rectG5 = g();
                            Rect rectG6 = g();
                            k(dVar4.f4344k, rectG4);
                            i(view2, rectG5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            int measuredHeight = view2.getMeasuredHeight();
                            view = view2;
                            dVar = dVar2;
                            l(iD, rectG4, rectG6, dVar4, measuredWidth, measuredHeight);
                            boolean z9 = (rectG6.left == rectG5.left && rectG6.top == rectG5.top) ? false : true;
                            h(
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00af: INVOKE 
                                  (r25v0 'this' androidx.coordinatorlayout.widget.CoordinatorLayout A[IMMUTABLE_TYPE, THIS])
                                  (r16v3 f2.d)
                                  (r9v6 'rectG6' android.graphics.Rect)
                                  (r5v17 'measuredWidth' int)
                                  (r10v9 'measuredHeight' int)
                                 VIRTUAL call: androidx.coordinatorlayout.widget.CoordinatorLayout.h(f2.d, android.graphics.Rect, int, int):void A[MD:(f2.d, android.graphics.Rect, int, int):void (m)] (LINE:176) in method: androidx.coordinatorlayout.widget.CoordinatorLayout.p(int):void, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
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

                        public final void q(View view, int i9) {
                            int i10;
                            f2.d dVar = (f2.d) view.getLayoutParams();
                            View view2 = dVar.f4344k;
                            if (view2 == null && dVar.f4339f != -1) {
                                throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
                            }
                            d dVar2 = P;
                            if (view2 != null) {
                                Rect rectG = g();
                                Rect rectG2 = g();
                                try {
                                    k(view2, rectG);
                                    f2.d dVar3 = (f2.d) view.getLayoutParams();
                                    int measuredWidth = view.getMeasuredWidth();
                                    int measuredHeight = view.getMeasuredHeight();
                                    l(i9, rectG, rectG2, dVar3, measuredWidth, measuredHeight);
                                    h(dVar3, rectG2, measuredWidth, measuredHeight);
                                    view.layout(rectG2.left, rectG2.top, rectG2.right, rectG2.bottom);
                                    return;
                                } finally {
                                    rectG.setEmpty();
                                    dVar2.b(rectG);
                                    rectG2.setEmpty();
                                    dVar2.b(rectG2);
                                }
                            }
                            int i11 = dVar.f4338e;
                            if (i11 < 0) {
                                f2.d dVar4 = (f2.d) view.getLayoutParams();
                                Rect rectG3 = g();
                                rectG3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar4).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar4).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) dVar4).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) dVar4).bottomMargin);
                                if (this.F != null) {
                                    WeakHashMap weakHashMap = y0.f7923a;
                                    if (h0.b(this) && !h0.b(view)) {
                                        rectG3.left = this.F.b() + rectG3.left;
                                        rectG3.top = this.F.d() + rectG3.top;
                                        rectG3.right -= this.F.c();
                                        rectG3.bottom -= this.F.a();
                                    }
                                }
                                Rect rectG4 = g();
                                int i12 = dVar4.f4336c;
                                if ((i12 & 7) == 0) {
                                    i12 |= 8388611;
                                }
                                if ((i12 & 112) == 0) {
                                    i12 |= 48;
                                }
                                r2.k.b(i12, view.getMeasuredWidth(), view.getMeasuredHeight(), rectG3, rectG4, i9);
                                view.layout(rectG4.left, rectG4.top, rectG4.right, rectG4.bottom);
                                rectG3.setEmpty();
                                dVar2.b(rectG3);
                                rectG4.setEmpty();
                                dVar2.b(rectG4);
                                return;
                            }
                            f2.d dVar5 = (f2.d) view.getLayoutParams();
                            int i13 = dVar5.f4336c;
                            if (i13 == 0) {
                                i13 = 8388661;
                            }
                            int absoluteGravity = Gravity.getAbsoluteGravity(i13, i9);
                            int i14 = absoluteGravity & 7;
                            int i15 = absoluteGravity & 112;
                            int width = getWidth();
                            int height = getHeight();
                            int measuredWidth2 = view.getMeasuredWidth();
                            int measuredHeight2 = view.getMeasuredHeight();
                            if (i9 == 1) {
                                i11 = width - i11;
                            }
                            int iM = m(i11) - measuredWidth2;
                            if (i14 == 1) {
                                iM += measuredWidth2 / 2;
                            } else if (i14 == 5) {
                                iM += measuredWidth2;
                            }
                            if (i15 != 16) {
                                i10 = i15 != 80 ? 0 : measuredHeight2;
                            } else {
                                i10 = measuredHeight2 / 2;
                            }
                            int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar5).leftMargin, Math.min(iM, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) dVar5).rightMargin));
                            int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar5).topMargin, Math.min(i10, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) dVar5).bottomMargin));
                            view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
                        }

                        public final boolean r(MotionEvent motionEvent, int i9) {
                            boolean z;
                            int actionMasked = motionEvent.getActionMasked();
                            ArrayList arrayList = this.f1175u;
                            arrayList.clear();
                            boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
                            int childCount = getChildCount();
                            for (int i10 = childCount - 1; i10 >= 0; i10--) {
                                arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i10) : i10));
                            }
                            c0.v vVar = O;
                            if (vVar != null) {
                                Collections.sort(arrayList, vVar);
                            }
                            int size = arrayList.size();
                            MotionEvent motionEventObtain = null;
                            boolean zF = false;
                            boolean z8 = false;
                            for (int i11 = 0; i11 < size; i11++) {
                                View view = (View) arrayList.get(i11);
                                f2.d dVar = (f2.d) view.getLayoutParams();
                                f2.a aVar = dVar.f4334a;
                                if (!(zF || z8) || actionMasked == 0) {
                                    if (!zF && aVar != null) {
                                        if (i9 == 0) {
                                            zF = aVar.f(this, view, motionEvent);
                                        } else if (i9 == 1) {
                                            zF = aVar.q(view, motionEvent);
                                        }
                                        if (zF) {
                                            this.B = view;
                                        }
                                    }
                                    if (dVar.f4334a == null) {
                                        dVar.f4346m = false;
                                    }
                                    boolean z9 = dVar.f4346m;
                                    if (z9) {
                                        z = true;
                                    } else {
                                        dVar.f4346m = z9;
                                        z = z9;
                                    }
                                    z8 = z && !z9;
                                    if (z && !z8) {
                                        break;
                                    }
                                } else if (aVar != null) {
                                    if (motionEventObtain == null) {
                                        long jUptimeMillis = SystemClock.uptimeMillis();
                                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                                    }
                                    if (i9 == 0) {
                                        aVar.f(this, view, motionEventObtain);
                                    } else if (i9 == 1) {
                                        aVar.q(view, motionEventObtain);
                                    }
                                }
                            }
                            arrayList.clear();
                            return zF;
                        }

                        @Override // android.view.ViewGroup, android.view.ViewParent
                        public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
                            f2.a aVar = ((f2.d) view.getLayoutParams()).f4334a;
                            if (aVar != null) {
                                aVar.l(this, view);
                            }
                            return super.requestChildRectangleOnScreen(view, rect, z);
                        }

                        @Override // android.view.ViewGroup, android.view.ViewParent
                        public final void requestDisallowInterceptTouchEvent(boolean z) {
                            super.requestDisallowInterceptTouchEvent(z);
                            if (!z || this.f1179y) {
                                return;
                            }
                            t(false);
                            this.f1179y = true;
                        }

                        /* JADX WARN: Code duplicated, block: B:102:0x008d A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:31:0x0080 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:32:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0095  */
                        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                            jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:38:0x0099
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
                            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
                            */
                        public final void s() {
                            /*
                                Method dump skipped, instruction units count: 459
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.s():void");
                        }

                        @Override // android.view.View
                        public void setFitsSystemWindows(boolean z) {
                            super.setFitsSystemWindows(z);
                            w();
                        }

                        @Override // android.view.ViewGroup
                        public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
                            this.I = onHierarchyChangeListener;
                        }

                        public void setStatusBarBackground(Drawable drawable) {
                            Drawable drawable2 = this.H;
                            if (drawable2 != drawable) {
                                if (drawable2 != null) {
                                    drawable2.setCallback(null);
                                }
                                Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
                                this.H = drawableMutate;
                                if (drawableMutate != null) {
                                    if (drawableMutate.isStateful()) {
                                        this.H.setState(getDrawableState());
                                    }
                                    Drawable drawable3 = this.H;
                                    WeakHashMap weakHashMap = y0.f7923a;
                                    s4.h.i0(drawable3, i0.d(this));
                                    this.H.setVisible(getVisibility() == 0, false);
                                    this.H.setCallback(this);
                                }
                                WeakHashMap weakHashMap2 = y0.f7923a;
                                h0.k(this);
                            }
                        }

                        public void setStatusBarBackgroundColor(int i9) {
                            setStatusBarBackground(new ColorDrawable(i9));
                        }

                        public void setStatusBarBackgroundResource(int i9) {
                            Drawable drawableB;
                            if (i9 != 0) {
                                Context context = getContext();
                                Object obj = i2.h.f5223a;
                                drawableB = i2.c.b(context, i9);
                            } else {
                                drawableB = null;
                            }
                            setStatusBarBackground(drawableB);
                        }

                        @Override // android.view.View
                        public void setVisibility(int i9) {
                            super.setVisibility(i9);
                            boolean z = i9 == 0;
                            Drawable drawable = this.H;
                            if (drawable == null || drawable.isVisible() == z) {
                                return;
                            }
                            this.H.setVisible(z, false);
                        }

                        public final void t(boolean z) {
                            int childCount = getChildCount();
                            for (int i9 = 0; i9 < childCount; i9++) {
                                View childAt = getChildAt(i9);
                                f2.a aVar = ((f2.d) childAt.getLayoutParams()).f4334a;
                                if (aVar != null) {
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                                    if (z) {
                                        aVar.f(this, childAt, motionEventObtain);
                                    } else {
                                        aVar.q(childAt, motionEventObtain);
                                    }
                                    motionEventObtain.recycle();
                                }
                            }
                            for (int i10 = 0; i10 < childCount; i10++) {
                                ((f2.d) getChildAt(i10).getLayoutParams()).f4346m = false;
                            }
                            this.B = null;
                            this.f1179y = false;
                        }

                        @Override // android.view.View
                        public final boolean verifyDrawable(Drawable drawable) {
                            return super.verifyDrawable(drawable) || drawable == this.H;
                        }

                        public final void w() {
                            WeakHashMap weakHashMap = y0.f7923a;
                            if (!h0.b(this)) {
                                n0.u(this, null);
                                return;
                            }
                            if (this.J == null) {
                                this.J = new g0(13, this);
                            }
                            n0.u(this, this.J);
                            setSystemUiVisibility(1280);
                        }

                        @Override // android.view.ViewGroup
                        public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
                            if (layoutParams instanceof f2.d) {
                                return new f2.d((f2.d) layoutParams);
                            }
                            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f2.d((ViewGroup.MarginLayoutParams) layoutParams) : new f2.d(layoutParams);
                        }
                    }
