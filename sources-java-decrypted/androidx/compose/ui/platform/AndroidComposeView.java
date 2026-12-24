package androidx.compose.ui.platform;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.input.key.OnKeyEventElement;
import androidx.compose.ui.input.rotary.OnRotaryScrollEventElement;
import com.google.android.gms.internal.measurement.r4;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor", "VisibleForTests"})
public final class AndroidComposeView extends ViewGroup implements g1.j1, g1.p1, b1.y, androidx.lifecycle.f {
    public static Class H0;
    public static Method I0;
    public final AndroidComposeView A;
    public final androidx.activity.f A0;
    public final i1.l B;
    public final androidx.activity.b B0;
    public final h0 C;
    public boolean C0;
    public final o0.h D;
    public final r.j0 D0;
    public final ArrayList E;
    public final y0 E0;
    public ArrayList F;
    public boolean F0;
    public boolean G;
    public final u G0;
    public final b1.e H;
    public final a0.a0 I;
    public i7.c J;
    public final o0.a K;
    public boolean L;
    public final m M;
    public final l N;
    public final g1.l1 O;
    public boolean P;
    public x0 Q;
    public k1 R;
    public w1.a S;
    public boolean T;
    public final g1.t0 U;
    public final w0 V;
    public long W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int[] f859a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float[] f860b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final float[] f861c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f862d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f863e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f864f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f865g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final c0.m1 f866h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public i7.c f867i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final o f868j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final p f869k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final q f870l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final q1.q f871m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final q1.a0 f872n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final n1 f873o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final c0.m1 f874p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f875q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final c0.m1 f876r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f877s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final j6.d f878s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f879t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final y0.c f880t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final g1.k0 f881u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final f1.e f882u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public w1.c f883v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final n1 f884v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final q0.g f885w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public MotionEvent f886w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final q2 f887x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public long f888x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d.g0 f889y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final r4 f890y0;
    public final g1.i0 z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final d0.h f891z0;

    /* JADX WARN: Type inference failed for: r6v5, types: [androidx.compose.ui.platform.o] */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.ui.platform.p] */
    /* JADX WARN: Type inference failed for: r6v7, types: [androidx.compose.ui.platform.q] */
    public AndroidComposeView(Context context) {
        super(context);
        this.f877s = r0.c.f7785d;
        this.f879t = true;
        this.f881u = new g1.k0();
        this.f883v = s4.h.a(context);
        i1.h hVar = new i1.h(false, t.f1091v, t.M);
        this.f885w = new q0.g(new s(this, 1));
        this.f887x = new q2();
        OnKeyEventElement onKeyEventElement = new OnKeyEventElement(new s(this, 2));
        OnRotaryScrollEventElement onRotaryScrollEventElement = new OnRotaryScrollEventElement();
        this.f889y = new d.g0(9, (a2.a) null);
        int i9 = 3;
        g1.i0 i0Var = new g1.i0(false, 3);
        i0Var.L(e1.l0.f4117a);
        w1.b density = getDensity();
        v4.d.m(density, "value");
        if (!v4.d.c(i0Var.G, density)) {
            i0Var.G = density;
            i0Var.s();
            g1.i0 i0VarK = i0Var.k();
            if (i0VarK != null) {
                i0VarK.p();
            }
            i0Var.r();
        }
        i0Var.M(a2.a.b(hVar, onRotaryScrollEventElement).c(((q0.g) getFocusOwner()).f7352c).c(onKeyEventElement));
        this.z = i0Var;
        this.A = this;
        this.B = new i1.l(getRoot());
        h0 h0Var = new h0(this);
        this.C = h0Var;
        this.D = new o0.h();
        this.E = new ArrayList();
        this.H = new b1.e();
        this.I = new a0.a0(getRoot());
        this.J = t.f1089t;
        this.K = a() ? new o0.a(this, getAutofillTree()) : null;
        this.M = new m(context);
        l lVar = new l();
        Object systemService = context.getSystemService("accessibility");
        v4.d.k(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.N = lVar;
        this.O = new g1.l1(new s(this, i9));
        this.U = new g1.t0(getRoot());
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        v4.d.l(viewConfiguration, "get(context)");
        this.V = new w0(viewConfiguration);
        this.W = a6.b.c(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f859a0 = new int[]{0, 0};
        int i10 = 16;
        this.f860b0 = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f861c0 = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f862d0 = -1L;
        this.f864f0 = r0.c.f7784c;
        this.f865g0 = true;
        c0.v2 v2Var = c0.v2.f2645a;
        this.f866h0 = c0.e0.z(null, v2Var);
        this.f868j0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.compose.ui.platform.o
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Class cls = AndroidComposeView.H0;
                AndroidComposeView androidComposeView = this.f1053s;
                v4.d.m(androidComposeView, "this$0");
                androidComposeView.G();
            }
        };
        this.f869k0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.compose.ui.platform.p
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                Class cls = AndroidComposeView.H0;
                AndroidComposeView androidComposeView = this.f1061a;
                v4.d.m(androidComposeView, "this$0");
                androidComposeView.G();
            }
        };
        this.f870l0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: androidx.compose.ui.platform.q
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z) {
                Class cls = AndroidComposeView.H0;
                AndroidComposeView androidComposeView = this.f1063s;
                v4.d.m(androidComposeView, "this$0");
                int i11 = z ? 1 : 2;
                y0.c cVar = androidComposeView.f880t0;
                cVar.getClass();
                cVar.f10695a.a(new y0.a(i11));
            }
        };
        this.f871m0 = new q1.q(new s.t(7, this));
        q1.q platformTextInputPluginRegistry = getPlatformTextInputPluginRegistry();
        q1.b bVar = q1.b.f7376a;
        platformTextInputPluginRegistry.getClass();
        l0.v vVar = platformTextInputPluginRegistry.f7408b;
        q1.p pVar = (q1.p) vVar.get(bVar);
        if (pVar == null) {
            Object objInvoke = platformTextInputPluginRegistry.f7407a.invoke(bVar, new q1.o());
            v4.d.k(objInvoke, "null cannot be cast to non-null type T of androidx.compose.ui.text.input.PlatformTextInputPluginRegistryImpl.instantiateAdapter");
            q1.p pVar2 = new q1.p(platformTextInputPluginRegistry, (q1.l) objInvoke);
            vVar.put(bVar, pVar2);
            pVar = pVar2;
        }
        pVar.f7405b.a(Integer.valueOf(pVar.a() + 1));
        q1.l lVar2 = pVar.f7404a;
        v4.d.m(lVar2, "adapter");
        this.f872n0 = ((q1.a) lVar2).f7374a;
        this.f873o0 = new n1();
        this.f874p0 = c0.e0.z(a6.b.l(context), c0.c2.f2427a);
        Configuration configuration = context.getResources().getConfiguration();
        v4.d.l(configuration, "context.resources.configuration");
        int i11 = Build.VERSION.SDK_INT;
        this.f875q0 = i11 >= 31 ? configuration.fontWeightAdjustment : 0;
        Configuration configuration2 = context.getResources().getConfiguration();
        v4.d.l(configuration2, "context.resources.configuration");
        int layoutDirection = configuration2.getLayoutDirection();
        w1.i iVar = w1.i.f9613s;
        if (layoutDirection != 0 && layoutDirection == 1) {
            iVar = w1.i.f9614t;
        }
        this.f876r0 = c0.e0.z(iVar, v2Var);
        this.f878s0 = new j6.d();
        this.f880t0 = new y0.c(isInTouchMode() ? 1 : 2);
        this.f882u0 = new f1.e(this);
        this.f884v0 = new n1();
        this.f890y0 = new r4(4);
        d0.h hVar2 = new d0.h();
        hVar2.f3807s = new i7.a[16];
        hVar2.f3809u = 0;
        this.f891z0 = hVar2;
        this.A0 = new androidx.activity.f(5, this);
        this.B0 = new androidx.activity.b(6, this);
        this.D0 = new r.j0(i10, this);
        this.E0 = i11 >= 29 ? new a1() : new z0();
        setWillNotDraw(false);
        setFocusable(true);
        if (i11 >= 26) {
            l0.f1034a.a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        r2.y0.p(this, h0Var);
        getRoot().b(this);
        if (i11 >= 29) {
            j0.f1022a.a(this);
        }
        this.G0 = new u(this);
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static void e(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = viewGroup.getChildAt(i9);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).u();
            } else if (childAt instanceof ViewGroup) {
                e((ViewGroup) childAt);
            }
        }
    }

    public static y6.e g(int i9) {
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        if (mode == Integer.MIN_VALUE) {
            return new y6.e(0, Integer.valueOf(size));
        }
        if (mode == 0) {
            return new y6.e(0, Integer.MAX_VALUE);
        }
        if (mode == 1073741824) {
            return new y6.e(Integer.valueOf(size), Integer.valueOf(size));
        }
        throw new IllegalStateException();
    }

    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public static View k(View view, int i9) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT >= 29) {
            return null;
        }
        Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", new Class[0]);
        declaredMethod.setAccessible(true);
        if (v4.d.c(declaredMethod.invoke(view, new Object[0]), Integer.valueOf(i9))) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            v4.d.l(childAt, "currentView.getChildAt(i)");
            View viewK = k(childAt, i9);
            if (viewK != null) {
                return viewK;
            }
        }
        return null;
    }

    public static void m(g1.i0 i0Var) {
        i0Var.r();
        d0.h hVarM = i0Var.m();
        int i9 = hVarM.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVarM.f3807s;
            int i10 = 0;
            do {
                m((g1.i0) objArr[i10]);
                i10++;
            } while (i10 < i9);
        }
    }

    public static boolean o(MotionEvent motionEvent) {
        float x8 = motionEvent.getX();
        if (!Float.isInfinite(x8) && !Float.isNaN(x8)) {
            float y8 = motionEvent.getY();
            if (!Float.isInfinite(y8) && !Float.isNaN(y8)) {
                float rawX = motionEvent.getRawX();
                if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
                    float rawY = motionEvent.getRawY();
                    if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private void setFontFamilyResolver(p1.d dVar) {
        this.f874p0.a(dVar);
    }

    private void setLayoutDirection(w1.i iVar) {
        this.f876r0.a(iVar);
    }

    private final void setViewTreeOwners(r rVar) {
        this.f866h0.a(rVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    public final boolean A(g1.g1 g1Var) {
        boolean z;
        v4.d.m(g1Var, "layer");
        k1 k1Var = this.R;
        r4 r4Var = this.f890y0;
        if (k1Var == null || k2.K || Build.VERSION.SDK_INT >= 23) {
            z = true;
        } else {
            r4Var.d();
            if (((d0.h) r4Var.f3123t).f3809u < 10) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            r4Var.d();
            ((d0.h) r4Var.f3123t).b(new WeakReference(g1Var, (ReferenceQueue) r4Var.f3124u));
        }
        return z;
    }

    public final void B(i7.a aVar) {
        v4.d.m(aVar, "listener");
        d0.h hVar = this.f891z0;
        if (hVar.h(aVar)) {
            return;
        }
        hVar.b(aVar);
    }

    public final void C(g1.i0 i0Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (i0Var != null) {
            while (i0Var != null && i0Var.Z == 1) {
                if (!this.T) {
                    g1.i0 i0VarK = i0Var.k();
                    if (i0VarK == null) {
                        break;
                    }
                    long j5 = i0VarK.P.f4608b.f4111v;
                    if (w1.a.f(j5) == w1.a.h(j5) && w1.a.e(j5) == w1.a.g(j5)) {
                        break;
                    }
                }
                i0Var = i0Var.k();
            }
            if (i0Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long D(long j5) {
        z();
        return s0.z.d(this.f861c0, s7.z.f(r0.c.c(j5) - r0.c.c(this.f864f0), r0.c.d(j5) - r0.c.d(this.f864f0)));
    }

    public final int E(MotionEvent motionEvent) {
        Object objPrevious;
        int iD = 0;
        if (this.F0) {
            this.F0 = false;
            int metaState = motionEvent.getMetaState();
            this.f887x.getClass();
            q2.f1066b.a(new b1.x(metaState));
        }
        b1.e eVar = this.H;
        b1.t tVarA = eVar.a(motionEvent, this);
        a0.a0 a0Var = this.I;
        if (tVarA != null) {
            List list = tVarA.f2230a;
            ListIterator listIterator = list.listIterator(list.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((b1.u) objPrevious).f2236e);
            b1.u uVar = (b1.u) objPrevious;
            if (uVar != null) {
                this.f877s = uVar.f2235d;
            }
            iD = a0Var.d(tVarA, this, p(motionEvent));
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked == 0 || actionMasked == 5) && (iD & 1) == 0) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                eVar.f2172c.delete(pointerId);
                eVar.f2171b.delete(pointerId);
            }
        } else {
            a0Var.e();
        }
        return iD;
    }

    public final void F(MotionEvent motionEvent, int i9, long j5, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i9 != 9 && i9 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i10 = 0; i10 < pointerCount; i10++) {
            pointerPropertiesArr[i10] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i11 = 0; i11 < pointerCount; i11++) {
            pointerCoordsArr[i11] = new MotionEvent.PointerCoords();
        }
        int i12 = 0;
        while (i12 < pointerCount) {
            int i13 = ((actionIndex < 0 || i12 < actionIndex) ? 0 : 1) + i12;
            motionEvent.getPointerProperties(i13, pointerPropertiesArr[i12]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i12];
            motionEvent.getPointerCoords(i13, pointerCoords);
            long jR = r(s7.z.f(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = r0.c.c(jR);
            pointerCoords.y = r0.c.d(jR);
            i12++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j5 : motionEvent.getDownTime(), j5, i9, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        v4.d.l(motionEventObtain, "event");
        b1.t tVarA = this.H.a(motionEventObtain, this);
        v4.d.j(tVarA);
        this.I.d(tVarA, this, true);
        motionEventObtain.recycle();
    }

    public final void G() {
        int[] iArr = this.f859a0;
        getLocationOnScreen(iArr);
        long j5 = this.W;
        int i9 = w1.g.f9610c;
        int i10 = (int) (j5 >> 32);
        int i11 = (int) (j5 & 4294967295L);
        boolean z = false;
        int i12 = iArr[0];
        if (i10 != i12 || i11 != iArr[1]) {
            this.W = a6.b.c(i12, iArr[1]);
            if (i10 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
                getRoot().Q.f4573k.O();
                z = true;
            }
        }
        this.U.a(z);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        o0.a aVar;
        v4.d.m(sparseArray, "values");
        if (!a() || (aVar = this.K) == null) {
            return;
        }
        int size = sparseArray.size();
        for (int i9 = 0; i9 < size; i9++) {
            int iKeyAt = sparseArray.keyAt(i9);
            AutofillValue autofillValueC = j.c(sparseArray.get(iKeyAt));
            o0.f fVar = o0.f.f6818a;
            v4.d.l(autofillValueC, "value");
            if (fVar.d(autofillValueC)) {
                String string = fVar.i(autofillValueC).toString();
                o0.h hVar = aVar.f6815b;
                hVar.getClass();
                v4.d.m(string, "value");
                a2.a.v(hVar.f6820a.get(Integer.valueOf(iKeyAt)));
            } else {
                if (fVar.b(autofillValueC)) {
                    throw new y6.d("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (fVar.c(autofillValueC)) {
                    throw new y6.d("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (fVar.e(autofillValueC)) {
                    throw new y6.d("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    @Override // androidx.lifecycle.f
    public final void b(androidx.lifecycle.v vVar) {
        setShowLayoutBounds(n1.a());
    }

    @Override // androidx.lifecycle.f
    public final void c(androidx.lifecycle.v vVar) {
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i9) {
        return this.C.l(false, i9, this.f877s);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i9) {
        return this.C.l(true, i9, this.f877s);
    }

    @Override // androidx.lifecycle.f
    public final void d(androidx.lifecycle.v vVar) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        v4.d.m(canvas, "canvas");
        if (!isAttachedToWindow()) {
            m(getRoot());
        }
        s(true);
        this.G = true;
        d.g0 g0Var = this.f889y;
        s0.b bVar = (s0.b) g0Var.f3661t;
        Canvas canvas2 = bVar.f8356a;
        bVar.getClass();
        bVar.f8356a = canvas;
        getRoot().g((s0.b) g0Var.f3661t);
        ((s0.b) g0Var.f3661t).r(canvas2);
        ArrayList arrayList = this.E;
        if (true ^ arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                ((g1.g1) arrayList.get(i9)).f();
            }
        }
        if (k2.K) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        arrayList.clear();
        this.G = false;
        ArrayList arrayList2 = this.F;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00da  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        float fA;
        d1.a aVar;
        i7.c cVar;
        i7.c cVar2;
        int size;
        int i9;
        i7.c cVar3;
        int size2;
        v4.d.m(motionEvent, "event");
        if (motionEvent.getActionMasked() == 8) {
            if (motionEvent.isFromSource(4194304)) {
                ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
                float f9 = -motionEvent.getAxisValue(26);
                Context context = getContext();
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 26) {
                    Method method = r2.b1.f7827a;
                    fA = r2.z0.b(viewConfiguration);
                } else {
                    fA = r2.b1.a(viewConfiguration, context);
                }
                d1.c cVar4 = new d1.c(fA * f9, (i10 >= 26 ? r2.z0.a(viewConfiguration) : r2.b1.a(viewConfiguration, getContext())) * f9, motionEvent.getEventTime());
                q0.g gVar = (q0.g) getFocusOwner();
                gVar.getClass();
                q0.q qVarF = androidx.compose.ui.focus.a.f(gVar.f7350a);
                if (qVarF != null) {
                    g1.n nVarN = g1.h.n(qVarF, 16384);
                    if (!(nVarN instanceof d1.a)) {
                        nVarN = null;
                    }
                    aVar = (d1.a) nVarN;
                } else {
                    aVar = null;
                }
                if (aVar == null) {
                    return false;
                }
                ArrayList arrayListF = g1.h.f(aVar, 16384);
                ArrayList arrayList = arrayListF instanceof List ? arrayListF : null;
                if (arrayList != null && (size2 = arrayList.size() - 1) >= 0) {
                    while (true) {
                        int i11 = size2 - 1;
                        i7.c cVar5 = ((d1.b) ((d1.a) arrayList.get(size2))).D;
                        if (cVar5 == null || !((Boolean) cVar5.invoke(cVar4)).booleanValue()) {
                            if (i11 < 0) {
                                break;
                            }
                            size2 = i11;
                        }
                    }
                    d1.b bVar = (d1.b) aVar;
                    cVar = bVar.D;
                    if (cVar != null) {
                        if (arrayList == null) {
                            return false;
                        }
                        size = arrayList.size();
                        for (i9 = 0; i9 < size; i9++) {
                            cVar3 = ((d1.b) ((d1.a) arrayList.get(i9))).C;
                            if (cVar3 != null) {
                            }
                        }
                        return false;
                    }
                    if (arrayList == null) {
                        return false;
                    }
                    size = arrayList.size();
                    while (i9 < size) {
                        cVar3 = ((d1.b) ((d1.a) arrayList.get(i9))).C;
                        if (cVar3 != null) {
                        }
                    }
                    return false;
                }
                d1.b bVar2 = (d1.b) aVar;
                cVar = bVar2.D;
                if ((cVar != null || !((Boolean) cVar.invoke(cVar4)).booleanValue()) && ((cVar2 = bVar2.C) == null || !((Boolean) cVar2.invoke(cVar4)).booleanValue())) {
                    if (arrayList == null) {
                        return false;
                    }
                    size = arrayList.size();
                    while (i9 < size) {
                        cVar3 = ((d1.b) ((d1.a) arrayList.get(i9))).C;
                        if (cVar3 != null || !((Boolean) cVar3.invoke(cVar4)).booleanValue()) {
                        }
                    }
                    return false;
                }
            } else if (!o(motionEvent) && isAttachedToWindow()) {
                if ((l(motionEvent) & 1) == 0) {
                    return false;
                }
            }
            return true;
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0105  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x011c, code lost:
    
        if (r3 == Integer.MIN_VALUE) goto L35;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int iX;
        boolean zDispatchGenericMotionEvent;
        i1.k kVar;
        g1.c1 c1VarB;
        g1.i0 i0VarQ;
        v4.d.m(motionEvent, "event");
        boolean z = this.C0;
        androidx.activity.b bVar = this.B0;
        if (z) {
            removeCallbacks(bVar);
            bVar.run();
        }
        if (o(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (!motionEvent.isFromSource(4098) || motionEvent.getToolType(0) != 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && p(motionEvent)) {
                    if (motionEvent.getToolType(0) != 3) {
                        MotionEvent motionEvent2 = this.f886w0;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.f886w0 = MotionEvent.obtainNoHistory(motionEvent);
                        this.C0 = true;
                        post(bVar);
                        return false;
                    }
                    if (motionEvent.getButtonState() != 0) {
                        return false;
                    }
                }
            } else if (!q(motionEvent)) {
                return false;
            }
            return (l(motionEvent) & 1) != 0;
        }
        h0 h0Var = this.C;
        h0Var.getClass();
        AccessibilityManager accessibilityManager = h0Var.f995f;
        if (!(accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled())) {
            return false;
        }
        int action = motionEvent.getAction();
        AndroidComposeView androidComposeView = h0Var.f993d;
        if (action != 7 && action != 9) {
            if (action != 10) {
                return false;
            }
            int i9 = h0Var.f994e;
            if (i9 == Integer.MIN_VALUE) {
                zDispatchGenericMotionEvent = androidComposeView.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                return zDispatchGenericMotionEvent;
            }
            if (i9 != Integer.MIN_VALUE) {
                h0Var.f994e = Integer.MIN_VALUE;
                h0.A(h0Var, Integer.MIN_VALUE, 128, null, 12);
                h0.A(h0Var, i9, 256, null, 12);
            }
            return true;
        }
        float x8 = motionEvent.getX();
        float y8 = motionEvent.getY();
        androidComposeView.s(true);
        g1.s sVar = new g1.s();
        g1.i0 root = androidComposeView.getRoot();
        long jF = s7.z.f(x8, y8);
        root.getClass();
        g1.x0 x0Var = root.P;
        x0Var.f4609c.n0(g1.c1.U, x0Var.f4609c.i0(jF), sVar, true, true);
        g1.q1 q1Var = (g1.q1) z6.o.K0(sVar);
        g1.q1 q1VarJ = (q1Var == null || (i0VarQ = g1.h.q(q1Var)) == null) ? null : s4.h.J(i0VarQ);
        if (q1VarJ == null || ((c1VarB = (kVar = new i1.k(q1VarJ, false, g1.h.q(q1VarJ))).b()) != null && c1VarB.q0())) {
            iX = Integer.MIN_VALUE;
        } else if (kVar.f5185f.b(i1.n.f5207m)) {
            iX = Integer.MIN_VALUE;
        } else {
            g1.i0 i0VarQ2 = g1.h.q(q1VarJ);
            a2.a.v(androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(i0VarQ2));
            iX = h0Var.x(i0VarQ2.f4515t);
        }
        zDispatchGenericMotionEvent = androidComposeView.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
        int i10 = h0Var.f994e;
        if (i10 != iX) {
            h0Var.f994e = iX;
            h0.A(h0Var, iX, 128, null, 12);
            h0.A(h0Var, i10, 256, null, 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:81:0x010e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Object obj;
        i7.c cVar;
        i7.c cVar2;
        int size;
        int i9;
        i7.c cVar3;
        int size2;
        v4.d.m(keyEvent, "event");
        if (!isFocused()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int metaState = keyEvent.getMetaState();
        this.f887x.getClass();
        q2.f1066b.a(new b1.x(metaState));
        q0.g gVar = (q0.g) getFocusOwner();
        gVar.getClass();
        q0.q qVarF = androidx.compose.ui.focus.a.f(gVar.f7350a);
        if (qVarF == null) {
            throw new IllegalStateException("Event can't be processed because we do not have an active focus target.".toString());
        }
        n0.n nVar = qVarF.f6639s;
        if (!nVar.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if ((nVar.f6641u & 9216) != 0) {
            obj = null;
            for (n0.n nVar2 = nVar.f6643w; nVar2 != null; nVar2 = nVar2.f6643w) {
                int i10 = nVar2.f6640t;
                if ((i10 & 9216) != 0) {
                    if ((i10 & 1024) != 0) {
                        break;
                    }
                    if (!(nVar2 instanceof z0.d)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    obj = nVar2;
                }
            }
        } else {
            obj = null;
        }
        z0.d dVar = (z0.d) obj;
        if (dVar == null) {
            n0.n nVarN = g1.h.n(qVarF, 8192);
            if (!(nVarN instanceof z0.d)) {
                nVarN = null;
            }
            dVar = (z0.d) nVarN;
        }
        if (dVar == null) {
            return false;
        }
        ArrayList arrayListF = g1.h.f(dVar, 8192);
        ArrayList arrayList = arrayListF instanceof List ? arrayListF : null;
        if (arrayList != null && (size2 = arrayList.size() - 1) >= 0) {
            while (true) {
                int i11 = size2 - 1;
                z0.c cVar4 = (z0.c) ((z0.d) arrayList.get(size2));
                cVar4.getClass();
                i7.c cVar5 = cVar4.D;
                if (cVar5 == null || !((Boolean) cVar5.invoke(new z0.b(keyEvent))).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    size2 = i11;
                }
            }
            z0.c cVar6 = (z0.c) dVar;
            cVar = cVar6.D;
            if (cVar != null) {
                if (arrayList == null) {
                    return false;
                }
                size = arrayList.size();
                for (i9 = 0; i9 < size; i9++) {
                    z0.c cVar7 = (z0.c) ((z0.d) arrayList.get(i9));
                    cVar7.getClass();
                    cVar3 = cVar7.C;
                    if (cVar3 != null) {
                    }
                }
                return false;
            }
            if (arrayList == null) {
                return false;
            }
            size = arrayList.size();
            while (i9 < size) {
                z0.c cVar8 = (z0.c) ((z0.d) arrayList.get(i9));
                cVar8.getClass();
                cVar3 = cVar8.C;
                if (cVar3 != null) {
                }
            }
            return false;
        }
        z0.c cVar9 = (z0.c) dVar;
        cVar = cVar9.D;
        if ((cVar != null || !((Boolean) cVar.invoke(new z0.b(keyEvent))).booleanValue()) && ((cVar2 = cVar9.C) == null || !((Boolean) cVar2.invoke(new z0.b(keyEvent))).booleanValue())) {
            if (arrayList == null) {
                return false;
            }
            size = arrayList.size();
            while (i9 < size) {
                z0.c cVar10 = (z0.c) ((z0.d) arrayList.get(i9));
                cVar10.getClass();
                cVar3 = cVar10.C;
                if (cVar3 != null || !((Boolean) cVar3.invoke(new z0.b(keyEvent))).booleanValue()) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        v4.d.m(motionEvent, "motionEvent");
        if (this.C0) {
            androidx.activity.b bVar = this.B0;
            removeCallbacks(bVar);
            MotionEvent motionEvent2 = this.f886w0;
            v4.d.j(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.C0 = false;
            } else {
                bVar.run();
            }
        }
        if (o(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !q(motionEvent)) {
            return false;
        }
        int iL = l(motionEvent);
        if ((iL & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (iL & 1) != 0;
    }

    public final View findViewByAccessibilityIdTraversal(int i9) throws IllegalAccessException, InvocationTargetException {
        View viewK = null;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i9));
                if (objInvoke instanceof View) {
                    viewK = (View) objInvoke;
                }
            } else {
                viewK = k(this, i9);
            }
        } catch (NoSuchMethodException unused) {
        }
        return viewK;
    }

    public final x0 getAndroidViewsHandler$ui_release() {
        if (this.Q == null) {
            Context context = getContext();
            v4.d.l(context, "context");
            x0 x0Var = new x0(context);
            this.Q = x0Var;
            addView(x0Var);
        }
        x0 x0Var2 = this.Q;
        v4.d.j(x0Var2);
        return x0Var2;
    }

    @Override // g1.j1
    public o0.b getAutofill() {
        return this.K;
    }

    @Override // g1.j1
    public o0.h getAutofillTree() {
        return this.D;
    }

    @Override // g1.j1
    public m getClipboardManager() {
        return this.M;
    }

    public final i7.c getConfigurationChangeObserver() {
        return this.J;
    }

    @Override // g1.j1
    public w1.b getDensity() {
        return this.f883v;
    }

    @Override // g1.j1
    public q0.e getFocusOwner() {
        return this.f885w;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        v4.d.m(rect, "rect");
        q0.q qVarF = androidx.compose.ui.focus.a.f(((q0.g) getFocusOwner()).f7350a);
        y6.l lVar = null;
        r0.d dVarJ = qVarF != null ? androidx.compose.ui.focus.a.j(qVarF) : null;
        if (dVarJ != null) {
            rect.left = i8.d.X(dVarJ.f7789a);
            rect.top = i8.d.X(dVarJ.f7790b);
            rect.right = i8.d.X(dVarJ.f7791c);
            rect.bottom = i8.d.X(dVarJ.f7792d);
            lVar = y6.l.f10897a;
        }
        if (lVar == null) {
            super.getFocusedRect(rect);
        }
    }

    @Override // g1.j1
    public p1.d getFontFamilyResolver() {
        return (p1.d) this.f874p0.getValue();
    }

    @Override // g1.j1
    public p1.c getFontLoader() {
        return this.f873o0;
    }

    @Override // g1.j1
    public x0.a getHapticFeedBack() {
        return this.f878s0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return !((g1.r1) this.U.f4593b.f2470e).isEmpty();
    }

    @Override // g1.j1
    public y0.b getInputModeManager() {
        return this.f880t0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f862d0;
    }

    @Override // android.view.View, android.view.ViewParent, g1.j1
    public w1.i getLayoutDirection() {
        return (w1.i) this.f876r0.getValue();
    }

    public long getMeasureIteration() {
        g1.t0 t0Var = this.U;
        if (t0Var.f4594c) {
            return t0Var.f4597f;
        }
        throw new IllegalArgumentException("measureIteration should be only used during the measure/layout pass".toString());
    }

    @Override // g1.j1
    public f1.e getModifierLocalManager() {
        return this.f882u0;
    }

    @Override // g1.j1
    public b1.o getPointerIconService() {
        return this.G0;
    }

    public g1.i0 getRoot() {
        return this.z;
    }

    public g1.p1 getRootForTest() {
        return this.A;
    }

    public i1.l getSemanticsOwner() {
        return this.B;
    }

    @Override // g1.j1
    public g1.k0 getSharedDrawScope() {
        return this.f881u;
    }

    @Override // g1.j1
    public boolean getShowLayoutBounds() {
        return this.P;
    }

    @Override // g1.j1
    public g1.l1 getSnapshotObserver() {
        return this.O;
    }

    public q1.z getTextInputForTests() {
        q1.p pVar = (q1.p) getPlatformTextInputPluginRegistry().f7408b.get(null);
        if ((pVar != null ? pVar.f7404a : null) == null) {
            return null;
        }
        throw new IllegalStateException("Text input service wrapper not set up! Did you use ComposeTestRule?".toString());
    }

    @Override // g1.j1
    public q1.a0 getTextInputService() {
        return this.f872n0;
    }

    @Override // g1.j1
    public e2 getTextToolbar() {
        return this.f884v0;
    }

    public View getView() {
        return this;
    }

    @Override // g1.j1
    public h2 getViewConfiguration() {
        return this.V;
    }

    public final r getViewTreeOwners() {
        return (r) this.f866h0.getValue();
    }

    @Override // g1.j1
    public p2 getWindowInfo() {
        return this.f887x;
    }

    @Override // androidx.lifecycle.f
    public final void h(androidx.lifecycle.v vVar) {
    }

    @Override // androidx.lifecycle.f
    public final void i(androidx.lifecycle.v vVar) {
    }

    @Override // androidx.lifecycle.f
    public final void j(androidx.lifecycle.v vVar) {
    }

    public final int l(MotionEvent motionEvent) {
        int actionMasked;
        float[] fArr = this.f860b0;
        removeCallbacks(this.A0);
        try {
            this.f862d0 = AnimationUtils.currentAnimationTimeMillis();
            this.E0.a(this, fArr);
            j1.p(fArr, this.f861c0);
            long jD = s0.z.d(fArr, s7.z.f(motionEvent.getX(), motionEvent.getY()));
            this.f864f0 = s7.z.f(motionEvent.getRawX() - r0.c.c(jD), motionEvent.getRawY() - r0.c.d(jD));
            boolean z = true;
            this.f863e0 = true;
            s(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.f886w0;
                boolean z8 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                if (motionEvent2 != null && (motionEvent2.getSource() != motionEvent.getSource() || motionEvent2.getToolType(0) != motionEvent.getToolType(0))) {
                    if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                        this.I.e();
                    } else if (motionEvent2.getActionMasked() != 10 && z8) {
                        F(motionEvent2, 10, motionEvent2.getEventTime(), true);
                    }
                }
                if (motionEvent.getToolType(0) != 3) {
                    z = false;
                }
                if (!z8 && z && actionMasked2 != 3 && actionMasked2 != 9 && p(motionEvent)) {
                    F(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.f886w0 = MotionEvent.obtainNoHistory(motionEvent);
                int iE = E(motionEvent);
                Trace.endSection();
                if (Build.VERSION.SDK_INT >= 24) {
                    k0.f1025a.a(this, null);
                }
                this.f863e0 = false;
                return iE;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            this.f863e0 = false;
            throw th2;
        }
    }

    public final void n(g1.i0 i0Var) {
        int i9 = 0;
        this.U.n(i0Var, false);
        d0.h hVarM = i0Var.m();
        int i10 = hVarM.f3809u;
        if (i10 > 0) {
            Object[] objArr = hVarM.f3807s;
            do {
                n((g1.i0) objArr[i9]);
                i9++;
            } while (i9 < i10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        androidx.lifecycle.v vVar;
        androidx.lifecycle.p lifecycle;
        androidx.lifecycle.v vVar2;
        o0.a aVar;
        super.onAttachedToWindow();
        n(getRoot());
        m(getRoot());
        l0.z zVar = getSnapshotObserver().f4544a;
        s.t tVar = zVar.f6249d;
        v4.d.m(tVar, "observer");
        g4.b bVar = l0.o.f6210a;
        l0.o.f(l0.n.f6208u);
        synchronized (l0.o.f6211b) {
            l0.o.f6215f.add(tVar);
        }
        zVar.f6252g = new l0.h(tVar, 0);
        if (a() && (aVar = this.K) != null) {
            o0.g.f6819a.a(aVar);
        }
        androidx.lifecycle.v vVar3 = (androidx.lifecycle.v) q7.i.z(q7.i.A(q7.j.y(this, androidx.lifecycle.n0.f1570u), androidx.lifecycle.n0.f1571v));
        t3.e eVar = (t3.e) q7.i.z(q7.i.A(q7.j.y(this, t3.f.f8796t), t3.f.f8797u));
        r viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (vVar3 != null && eVar != null && (vVar3 != (vVar2 = viewTreeOwners.f1068a) || eVar != vVar2))) {
            if (vVar3 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (eVar == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (vVar = viewTreeOwners.f1068a) != null && (lifecycle = vVar.getLifecycle()) != null) {
                lifecycle.b(this);
            }
            vVar3.getLifecycle().a(this);
            r rVar = new r(vVar3, eVar);
            setViewTreeOwners(rVar);
            i7.c cVar = this.f867i0;
            if (cVar != null) {
                cVar.invoke(rVar);
            }
            this.f867i0 = null;
        }
        y0.c cVar2 = this.f880t0;
        int i9 = isInTouchMode() ? 1 : 2;
        cVar2.getClass();
        cVar2.f10695a.a(new y0.a(i9));
        r viewTreeOwners2 = getViewTreeOwners();
        v4.d.j(viewTreeOwners2);
        viewTreeOwners2.f1068a.getLifecycle().a(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f868j0);
        getViewTreeObserver().addOnScrollChangedListener(this.f869k0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f870l0);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        q1.p pVar = (q1.p) getPlatformTextInputPluginRegistry().f7408b.get(null);
        return (pVar != null ? pVar.f7404a : null) != null;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        v4.d.m(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Context context = getContext();
        v4.d.l(context, "context");
        this.f883v = s4.h.a(context);
        int i9 = Build.VERSION.SDK_INT;
        if ((i9 >= 31 ? configuration.fontWeightAdjustment : 0) != this.f875q0) {
            this.f875q0 = i9 >= 31 ? configuration.fontWeightAdjustment : 0;
            Context context2 = getContext();
            v4.d.l(context2, "context");
            setFontFamilyResolver(a6.b.l(context2));
        }
        this.J.invoke(configuration);
    }

    /* JADX WARN: Code duplicated, block: B:83:0x012d  */
    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i9;
        int i10;
        int i11;
        v4.d.m(editorInfo, "outAttrs");
        q1.p pVar = (q1.p) getPlatformTextInputPluginRegistry().f7408b.get(null);
        q1.l lVar = pVar != null ? pVar.f7404a : null;
        if (lVar == null) {
            return null;
        }
        q1.c0 c0Var = ((q1.a) lVar).f7375b;
        c0Var.getClass();
        q1.i iVar = c0Var.f7384e;
        v4.d.m(iVar, "imeOptions");
        q1.y yVar = c0Var.f7383d;
        v4.d.m(yVar, "textFieldValue");
        int i12 = iVar.f7399e;
        boolean zA = q1.h.a(i12, 1);
        boolean z = iVar.f7395a;
        if (zA) {
            i9 = z ? 6 : 0;
        } else if (q1.h.a(i12, 0)) {
            i9 = 1;
        } else if (q1.h.a(i12, 2)) {
            i9 = 2;
        } else if (q1.h.a(i12, 6)) {
            i9 = 5;
        } else if (q1.h.a(i12, 5)) {
            i9 = 7;
        } else if (q1.h.a(i12, 3)) {
            i9 = 3;
        } else if (q1.h.a(i12, 4)) {
            i9 = 4;
        } else {
            if (!q1.h.a(i12, 7)) {
                throw new IllegalStateException("invalid ImeAction".toString());
            }
        }
        editorInfo.imeOptions = i9;
        int i13 = iVar.f7398d;
        if (s4.h.x(i13, 1)) {
            editorInfo.inputType = 1;
        } else if (s4.h.x(i13, 2)) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (s4.h.x(i13, 3)) {
            editorInfo.inputType = 2;
        } else if (s4.h.x(i13, 4)) {
            editorInfo.inputType = 3;
        } else {
            if (s4.h.x(i13, 5)) {
                i10 = 17;
            } else if (s4.h.x(i13, 6)) {
                i10 = 33;
            } else if (s4.h.x(i13, 7)) {
                i10 = 129;
            } else if (s4.h.x(i13, 8)) {
                i10 = 18;
            } else {
                if (!s4.h.x(i13, 9)) {
                    throw new IllegalStateException("Invalid Keyboard Type".toString());
                }
                i10 = 8194;
            }
            editorInfo.inputType = i10;
        }
        if (!z) {
            int i14 = editorInfo.inputType;
            if ((i14 & 1) == 1) {
                editorInfo.inputType = i14 | 131072;
                if (q1.h.a(i12, 1)) {
                    editorInfo.imeOptions |= 1073741824;
                }
            }
        }
        boolean z8 = (editorInfo.inputType & 1) == 1;
        boolean z9 = iVar.f7397c;
        if (z8) {
            int i15 = iVar.f7396b;
            if (q4.a.N(i15, 1)) {
                i11 = editorInfo.inputType | 4096;
            } else if (q4.a.N(i15, 2)) {
                i11 = editorInfo.inputType | 8192;
            } else if (q4.a.N(i15, 3)) {
                i11 = editorInfo.inputType | 16384;
            } else if (z9) {
                editorInfo.inputType |= 32768;
            }
            editorInfo.inputType = i11;
            if (z9) {
                editorInfo.inputType |= 32768;
            }
        }
        int i16 = k1.y.f5890c;
        long j5 = yVar.f7427b;
        editorInfo.initialSelStart = (int) (j5 >> 32);
        editorInfo.initialSelEnd = (int) (j5 & 4294967295L);
        u2.c.a(editorInfo, yVar.f7426a.f5765s);
        editorInfo.imeOptions |= 33554432;
        if (androidx.emoji2.text.l.c()) {
            androidx.emoji2.text.l lVarA = androidx.emoji2.text.l.a();
            if (lVarA.b() == 1) {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                lVarA.f1236e.C(editorInfo);
            }
        }
        q1.s sVar = new q1.s(yVar, new q1.b0(c0Var), z9);
        c0Var.f7385f.add(new WeakReference(sVar));
        return sVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        o0.a aVar;
        androidx.lifecycle.v vVar;
        androidx.lifecycle.p lifecycle;
        super.onDetachedFromWindow();
        g1.l1 snapshotObserver = getSnapshotObserver();
        l0.h hVar = snapshotObserver.f4544a.f6252g;
        if (hVar != null) {
            hVar.a();
        }
        l0.z zVar = snapshotObserver.f4544a;
        synchronized (zVar.f6251f) {
            d0.h hVar2 = zVar.f6251f;
            int i9 = hVar2.f3809u;
            if (i9 > 0) {
                Object[] objArr = hVar2.f3807s;
                int i10 = 0;
                do {
                    l0.y yVar = (l0.y) objArr[i10];
                    yVar.f6238e.b();
                    d0.b bVar = yVar.f6239f;
                    bVar.f3792a = 0;
                    z6.k.H((Object[]) bVar.f3793b);
                    z6.k.H((Object[]) bVar.f3794c);
                    yVar.f6244k.b();
                    yVar.f6245l.clear();
                    i10++;
                } while (i10 < i9);
            }
        }
        r viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null && (vVar = viewTreeOwners.f1068a) != null && (lifecycle = vVar.getLifecycle()) != null) {
            lifecycle.b(this);
        }
        if (a() && (aVar = this.K) != null) {
            o0.g.f6819a.b(aVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f868j0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f869k0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f870l0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        v4.d.m(canvas, "canvas");
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i9, Rect rect) {
        super.onFocusChanged(z, i9, rect);
        Log.d("Compose Focus", "Owner FocusChanged(" + z + ')');
        if (!z) {
            androidx.compose.ui.focus.a.d(((q0.g) getFocusOwner()).f7350a, true, true);
            return;
        }
        q0.q qVar = ((q0.g) getFocusOwner()).f7350a;
        if (qVar.C == q0.p.f7371v) {
            qVar.C = q0.p.f7368s;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        this.U.f(this.D0);
        this.S = null;
        G();
        if (this.Q != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i11 - i9, i12 - i10);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        g1.t0 t0Var = this.U;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                n(getRoot());
            }
            y6.e eVarG = g(i9);
            int iIntValue = ((Number) eVarG.f10885s).intValue();
            int iIntValue2 = ((Number) eVarG.f10886t).intValue();
            y6.e eVarG2 = g(i10);
            long jA = a6.b.a(iIntValue, iIntValue2, ((Number) eVarG2.f10885s).intValue(), ((Number) eVarG2.f10886t).intValue());
            w1.a aVar = this.S;
            if (aVar == null) {
                this.S = new w1.a(jA);
                this.T = false;
            } else if (!w1.a.b(aVar.f9599a, jA)) {
                this.T = true;
            }
            t0Var.o(jA);
            t0Var.g();
            setMeasuredDimension(getRoot().Q.f4573k.f4108s, getRoot().Q.f4573k.f4109t);
            if (this.Q != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().Q.f4573k.f4108s, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().Q.f4573k.f4109t, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i9) {
        o0.a aVar;
        if (!a() || viewStructure == null || (aVar = this.K) == null) {
            return;
        }
        o0.d dVar = o0.d.f6817a;
        o0.h hVar = aVar.f6815b;
        int iA = dVar.a(viewStructure, hVar.f6820a.size());
        for (Map.Entry entry : hVar.f6820a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            a2.a.v(entry.getValue());
            ViewStructure viewStructureB = dVar.b(viewStructure, iA);
            if (viewStructureB != null) {
                o0.f fVar = o0.f.f6818a;
                AutofillId autofillIdA = fVar.a(viewStructure);
                v4.d.j(autofillIdA);
                fVar.g(viewStructureB, autofillIdA, iIntValue);
                dVar.d(viewStructureB, iIntValue, aVar.f6814a.getContext().getPackageName(), null, null);
                fVar.h(viewStructureB, 1);
                throw null;
            }
            iA++;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i9) {
        if (this.f879t) {
            w1.i iVar = w1.i.f9613s;
            if (i9 != 0 && i9 == 1) {
                iVar = w1.i.f9614t;
            }
            setLayoutDirection(iVar);
            q0.g gVar = (q0.g) getFocusOwner();
            gVar.getClass();
            gVar.f7353d = iVar;
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zA;
        this.f887x.f1067a.a(Boolean.valueOf(z));
        this.F0 = true;
        super.onWindowFocusChanged(z);
        if (!z || getShowLayoutBounds() == (zA = n1.a())) {
            return;
        }
        setShowLayoutBounds(zA);
        m(getRoot());
    }

    public final boolean p(MotionEvent motionEvent) {
        float x8 = motionEvent.getX();
        float y8 = motionEvent.getY();
        return 0.0f <= x8 && x8 <= ((float) getWidth()) && 0.0f <= y8 && y8 <= ((float) getHeight());
    }

    public final boolean q(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f886w0) != null && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final long r(long j5) {
        z();
        long jD = s0.z.d(this.f860b0, j5);
        return s7.z.f(r0.c.c(this.f864f0) + r0.c.c(jD), r0.c.d(this.f864f0) + r0.c.d(jD));
    }

    public final void s(boolean z) {
        r.j0 j0Var;
        g1.t0 t0Var = this.U;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        if (z) {
            try {
                j0Var = this.D0;
            } finally {
                Trace.endSection();
            }
        } else {
            j0Var = null;
        }
        if (t0Var.f(j0Var)) {
            requestLayout();
        }
        t0Var.a(false);
    }

    public final void setConfigurationChangeObserver(i7.c cVar) {
        v4.d.m(cVar, "<set-?>");
        this.J = cVar;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j5) {
        this.f862d0 = j5;
    }

    public final void setOnViewTreeOwnersAvailable(i7.c cVar) {
        v4.d.m(cVar, "callback");
        r viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            cVar.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f867i0 = cVar;
    }

    @Override // g1.j1
    public void setShowLayoutBounds(boolean z) {
        this.P = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(g1.g1 g1Var, boolean z) {
        v4.d.m(g1Var, "layer");
        ArrayList arrayList = this.E;
        if (!z) {
            if (this.G) {
                return;
            }
            arrayList.remove(g1Var);
            ArrayList arrayList2 = this.F;
            if (arrayList2 != null) {
                arrayList2.remove(g1Var);
                return;
            }
            return;
        }
        if (!this.G) {
            arrayList.add(g1Var);
            return;
        }
        ArrayList arrayList3 = this.F;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.F = arrayList3;
        }
        arrayList3.add(g1Var);
    }

    public final void u() {
        if (this.L) {
            l0.z zVar = getSnapshotObserver().f4544a;
            zVar.getClass();
            synchronized (zVar.f6251f) {
                d0.h hVar = zVar.f6251f;
                int i9 = hVar.f3809u;
                if (i9 > 0) {
                    Object[] objArr = hVar.f3807s;
                    int i10 = 0;
                    do {
                        ((l0.y) objArr[i10]).d();
                        i10++;
                    } while (i10 < i9);
                }
            }
            this.L = false;
        }
        x0 x0Var = this.Q;
        if (x0Var != null) {
            e(x0Var);
        }
        while (this.f891z0.k()) {
            int i11 = this.f891z0.f3809u;
            for (int i12 = 0; i12 < i11; i12++) {
                Object[] objArr2 = this.f891z0.f3807s;
                i7.a aVar = (i7.a) objArr2[i12];
                objArr2[i12] = null;
                if (aVar != null) {
                    aVar.invoke();
                }
            }
            this.f891z0.n(0, i11);
        }
    }

    public final void v(g1.i0 i0Var) {
        v4.d.m(i0Var, "layoutNode");
        h0 h0Var = this.C;
        h0Var.getClass();
        h0Var.f1008s = true;
        if (h0Var.s()) {
            h0Var.t(i0Var);
        }
    }

    public final void w(g1.i0 i0Var, boolean z, boolean z8) {
        v4.d.m(i0Var, "layoutNode");
        g1.t0 t0Var = this.U;
        if (z) {
            if (!t0Var.l(i0Var, z8)) {
                return;
            }
        } else if (!t0Var.n(i0Var, z8)) {
            return;
        }
        C(i0Var);
    }

    public final void x(g1.i0 i0Var, boolean z, boolean z8) {
        v4.d.m(i0Var, "layoutNode");
        g1.t0 t0Var = this.U;
        if (z) {
            if (!t0Var.k(i0Var, z8)) {
                return;
            }
        } else if (!t0Var.m(i0Var, z8)) {
            return;
        }
        C(null);
    }

    public final void y() {
        h0 h0Var = this.C;
        h0Var.f1008s = true;
        if (!h0Var.s() || h0Var.C) {
            return;
        }
        h0Var.C = true;
        h0Var.f999j.post(h0Var.D);
    }

    public final void z() {
        if (this.f863e0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f862d0) {
            this.f862d0 = jCurrentAnimationTimeMillis;
            y0 y0Var = this.E0;
            float[] fArr = this.f860b0;
            y0Var.a(this, fArr);
            j1.p(fArr, this.f861c0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f859a0;
            view.getLocationOnScreen(iArr);
            float f9 = iArr[0];
            float f10 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f864f0 = s7.z.f(f9 - iArr[0], f10 - iArr[1]);
        }
    }

    @Override // g1.j1
    public l getAccessibilityManager() {
        return this.N;
    }

    @Override // g1.j1
    public q1.q getPlatformTextInputPluginRegistry() {
        return this.f871m0;
    }
}
