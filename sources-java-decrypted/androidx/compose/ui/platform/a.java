package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.nezukosamp.game.R;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public WeakReference f902s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public IBinder f903t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c0.f0 f904u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c0.g0 f905v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public v.o f906w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f907x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f908y;
    public boolean z;

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(c0.g0 g0Var) {
        if (this.f905v != g0Var) {
            this.f905v = g0Var;
            if (g0Var != null) {
                this.f902s = null;
            }
            c0.f0 f0Var = this.f904u;
            if (f0Var != null) {
                f0Var.a();
                this.f904u = null;
                if (isAttachedToWindow()) {
                    c();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f903t != iBinder) {
            this.f903t = iBinder;
            this.f902s = null;
        }
    }

    public abstract void a(c0.m mVar, int i9);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i9, layoutParams);
    }

    public final void b() {
        if (this.f908y) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.f904u == null) {
            try {
                this.f908y = true;
                this.f904u = h3.a(this, d(), q4.a.D(new s.t(6, this), true, -656146368));
            } finally {
                this.f908y = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [c0.g0] */
    /* JADX WARN: Type inference failed for: r0v1, types: [c0.g0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [c0.b2] */
    /* JADX WARN: Type inference failed for: r0v2, types: [c0.g0] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v37 */
    public final c0.g0 d() {
        c7.j jVar;
        final c0.o1 o1Var;
        c0.g0 g0Var;
        ?? B = this.f905v;
        if (B == 0) {
            B = b3.b(this);
            if (B == 0) {
                ViewParent parent = getParent();
                while (true) {
                    if (B != 0 || !(parent instanceof View)) {
                        B = B;
                        break;
                    }
                    B = B;
                    c0.g0 g0VarB = b3.b((View) parent);
                    parent = parent.getParent();
                    B = g0VarB;
                }
            }
            c0.v1 v1Var = c0.v1.f2639t;
            if (B != 0) {
                ?? r8 = (!(B instanceof c0.b2) || ((c0.v1) ((c0.b2) B).f2417o.getValue()).compareTo(v1Var) > 0) ? B : 0;
                if (r8 != 0) {
                    this.f902s = new WeakReference(r8);
                }
            } else {
                B = 0;
            }
            if (B == 0) {
                WeakReference weakReference = this.f902s;
                if (weakReference == null || (g0Var = (c0.g0) weakReference.get()) == null || ((g0Var instanceof c0.b2) && ((c0.v1) ((c0.b2) g0Var).f2417o.getValue()).compareTo(v1Var) <= 0)) {
                    B = g0Var;
                    B = g0Var;
                    B = 0;
                }
                if (B == 0) {
                    if (!isAttachedToWindow()) {
                        throw new IllegalStateException(("Cannot locate windowRecomposer; View " + this + " is not attached to a window").toString());
                    }
                    Object parent2 = getParent();
                    View view = this;
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    c0.g0 g0VarB2 = b3.b(view);
                    if (g0VarB2 == null) {
                        ((r2) ((s2) u2.f1127a.get())).getClass();
                        c7.j jVar2 = c7.k.f2744s;
                        c0.l lVar = c0.l.f2534t;
                        y6.i iVar = s0.E;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            jVar = (c7.j) s0.E.getValue();
                        } else {
                            jVar = (c7.j) s0.F.get();
                            if (jVar == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread".toString());
                            }
                        }
                        c7.j jVarH = jVar.H(jVar2);
                        c0.h1 h1Var = (c0.h1) jVarH.f(lVar);
                        if (h1Var != null) {
                            o1Var = new c0.o1(h1Var);
                            o1Var.c();
                        } else {
                            o1Var = null;
                        }
                        final j7.s sVar = new j7.s();
                        c7.j s1Var = (n0.p) jVarH.f(n0.a.A);
                        if (s1Var == null) {
                            s1Var = new s1();
                            sVar.f5715s = s1Var;
                        }
                        if (o1Var != null) {
                            jVar2 = o1Var;
                        }
                        c7.j jVarH2 = jVarH.H(jVar2).H(s1Var);
                        final c0.b2 b2Var = new c0.b2(jVarH2);
                        final x7.e eVarA = j7.v.a(jVarH2);
                        androidx.lifecycle.v vVar = (androidx.lifecycle.v) q7.i.z(q7.i.A(q7.j.y(view, androidx.lifecycle.n0.f1570u), androidx.lifecycle.n0.f1571v));
                        androidx.lifecycle.p lifecycle = vVar != null ? vVar.getLifecycle() : null;
                        if (lifecycle == null) {
                            throw new IllegalStateException(("ViewTreeLifecycleOwner not found from " + view).toString());
                        }
                        view.addOnAttachStateChangeListener(new v2(view, b2Var));
                        final View view3 = view;
                        lifecycle.a(new androidx.lifecycle.t() { // from class: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2
                            @Override // androidx.lifecycle.t
                            public final void f(androidx.lifecycle.v vVar2, androidx.lifecycle.n nVar) {
                                int i9 = w2.f1135a[nVar.ordinal()];
                                if (i9 == 1) {
                                    j7.v.o(eVarA, null, 4, new y2(sVar, b2Var, vVar2, this, view3, null), 1);
                                    return;
                                }
                                if (i9 != 2) {
                                    if (i9 != 3) {
                                        if (i9 != 4) {
                                            return;
                                        }
                                        b2Var.u();
                                        return;
                                    } else {
                                        c0.o1 o1Var2 = o1Var;
                                        if (o1Var2 != null) {
                                            o1Var2.c();
                                            return;
                                        }
                                        return;
                                    }
                                }
                                c0.o1 o1Var3 = o1Var;
                                if (o1Var3 != null) {
                                    c0.e1 e1Var = o1Var3.f2575t;
                                    synchronized (e1Var.f2468c) {
                                        try {
                                            if (!e1Var.b()) {
                                                List list = (List) e1Var.f2469d;
                                                e1Var.f2469d = (List) e1Var.f2470e;
                                                e1Var.f2470e = list;
                                                e1Var.f2467b = true;
                                                int size = list.size();
                                                for (int i10 = 0; i10 < size; i10++) {
                                                    ((c7.e) list.get(i10)).resumeWith(y6.l.f10897a);
                                                }
                                                list.clear();
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            }
                        });
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, b2Var);
                        s7.s0 s0Var = s7.s0.f8663s;
                        Handler handler = view.getHandler();
                        v4.d.l(handler, "rootView.handler");
                        int i9 = t7.e.f8837a;
                        view.addOnAttachStateChangeListener(new i.f(4, j7.v.o(s0Var, new t7.c(handler, "windowRecomposer cleanup", false).f8836x, 0, new t2(b2Var, view, null), 2)));
                        B = b2Var;
                    } else {
                        if (!(g0VarB2 instanceof c0.b2)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer".toString());
                        }
                        B = (c0.b2) g0VarB2;
                    }
                    ?? r9 = ((c0.v1) B.f2417o.getValue()).compareTo(v1Var) > 0 ? B : 0;
                    if (r9 != 0) {
                        this.f902s = new WeakReference(r9);
                    }
                }
            }
        }
        return B;
    }

    public final boolean getHasComposition() {
        return this.f904u != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f907x;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.z || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i11 - i9) - getPaddingRight(), (i12 - i10) - getPaddingBottom());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        c();
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i9, i10);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i9) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i9)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i10)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i9) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i9);
    }

    public final void setParentCompositionContext(c0.g0 g0Var) {
        setParentContext(g0Var);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.f907x = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((g1.j1) childAt).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.z = true;
    }

    public final void setViewCompositionStrategy(g2 g2Var) {
        v4.d.m(g2Var, "strategy");
        v.o oVar = this.f906w;
        if (oVar != null) {
            oVar.invoke();
        }
        i.f fVar = new i.f(3, this);
        addOnAttachStateChangeListener(fVar);
        n1 n1Var = new n1();
        a6.b.x(this).f10574a.add(n1Var);
        this.f906w = new v.o(this, fVar, n1Var, 4);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9) {
        b();
        super.addView(view, i9);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i9, ViewGroup.LayoutParams layoutParams, boolean z) {
        b();
        return super.addViewInLayout(view, i9, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, int i10) {
        b();
        super.addView(view, i9, i10);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i9, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }
}
