package d;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import j.q1;
import j.v3;
import j.z3;
import java.util.ArrayList;
import java.util.WeakHashMap;
import r2.h1;
import r2.i1;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends b implements j.f {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final AccelerateInterpolator f3741y = new AccelerateInterpolator();
    public static final DecelerateInterpolator z = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f3742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f3743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f3744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f3745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q1 f3746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionBarContextView f3747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f3748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o0 f3750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o0 f3751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h.b f3752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f3754m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3755n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3756o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3757p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3758q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3759r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h.n f3760s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3761t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3762u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final n0 f3763v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final n0 f3764w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final g0 f3765x;

    public p0(Activity activity, boolean z8) {
        new ArrayList();
        this.f3754m = new ArrayList();
        this.f3755n = 0;
        this.f3756o = true;
        this.f3759r = true;
        this.f3763v = new n0(this, 0);
        this.f3764w = new n0(this, 1);
        this.f3765x = new g0(1, this);
        View decorView = activity.getWindow().getDecorView();
        q(decorView);
        if (z8) {
            return;
        }
        this.f3748g = decorView.findViewById(R.id.content);
    }

    @Override // d.b
    public final boolean b() {
        v3 v3Var;
        q1 q1Var = this.f3746e;
        if (q1Var == null || (v3Var = ((z3) q1Var).f5594a.f689h0) == null || v3Var.f5540t == null) {
            return false;
        }
        v3 v3Var2 = ((z3) q1Var).f5594a.f689h0;
        i.q qVar = v3Var2 == null ? null : v3Var2.f5540t;
        if (qVar == null) {
            return true;
        }
        qVar.collapseActionView();
        return true;
    }

    @Override // d.b
    public final void c(boolean z8) {
        if (z8 == this.f3753l) {
            return;
        }
        this.f3753l = z8;
        ArrayList arrayList = this.f3754m;
        if (arrayList.size() <= 0) {
            return;
        }
        a2.a.v(arrayList.get(0));
        throw null;
    }

    @Override // d.b
    public final int d() {
        return ((z3) this.f3746e).f5595b;
    }

    @Override // d.b
    public final Context e() {
        if (this.f3743b == null) {
            TypedValue typedValue = new TypedValue();
            this.f3742a.getTheme().resolveAttribute(com.nezukosamp.game.R.attr.actionBarWidgetTheme, typedValue, true);
            int i9 = typedValue.resourceId;
            if (i9 != 0) {
                this.f3743b = new ContextThemeWrapper(this.f3742a, i9);
            } else {
                this.f3743b = this.f3742a;
            }
        }
        return this.f3743b;
    }

    @Override // d.b
    public final void g() {
        r(this.f3742a.getResources().getBoolean(com.nezukosamp.game.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // d.b
    public final boolean i(int i9, KeyEvent keyEvent) {
        i.o oVar;
        o0 o0Var = this.f3750i;
        if (o0Var == null || (oVar = o0Var.f3737v) == null) {
            return false;
        }
        oVar.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return oVar.performShortcut(i9, keyEvent, 0);
    }

    @Override // d.b
    public final void l(boolean z8) {
        if (this.f3749h) {
            return;
        }
        int i9 = z8 ? 4 : 0;
        z3 z3Var = (z3) this.f3746e;
        int i10 = z3Var.f5595b;
        this.f3749h = true;
        z3Var.a((i9 & 4) | (i10 & (-5)));
    }

    @Override // d.b
    public final void m(boolean z8) {
        h.n nVar;
        this.f3761t = z8;
        if (z8 || (nVar = this.f3760s) == null) {
            return;
        }
        nVar.a();
    }

    @Override // d.b
    public final void n(CharSequence charSequence) {
        z3 z3Var = (z3) this.f3746e;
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

    @Override // d.b
    public final h.c o(v vVar) {
        o0 o0Var = this.f3750i;
        if (o0Var != null) {
            o0Var.a();
        }
        this.f3744c.setHideOnContentScrollEnabled(false);
        this.f3747f.e();
        o0 o0Var2 = new o0(this, this.f3747f.getContext(), vVar);
        i.o oVar = o0Var2.f3737v;
        oVar.w();
        try {
            boolean zD = o0Var2.f3738w.d(o0Var2, oVar);
            oVar.v();
            if (!zD) {
                return null;
            }
            this.f3750i = o0Var2;
            o0Var2.h();
            this.f3747f.c(o0Var2);
            p(true);
            return o0Var2;
        } catch (Throwable th) {
            oVar.v();
            throw th;
        }
    }

    public final void p(boolean z8) {
        i1 i1VarL;
        i1 i1VarL2;
        if (z8) {
            if (!this.f3758q) {
                this.f3758q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f3744c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                s(false);
            }
        } else if (this.f3758q) {
            this.f3758q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f3744c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            s(false);
        }
        ActionBarContainer actionBarContainer = this.f3745d;
        WeakHashMap weakHashMap = y0.f7923a;
        if (!r2.k0.c(actionBarContainer)) {
            if (z8) {
                ((z3) this.f3746e).f5594a.setVisibility(4);
                this.f3747f.setVisibility(0);
                return;
            } else {
                ((z3) this.f3746e).f5594a.setVisibility(0);
                this.f3747f.setVisibility(8);
                return;
            }
        }
        if (z8) {
            z3 z3Var = (z3) this.f3746e;
            i1VarL = y0.a(z3Var.f5594a);
            i1VarL.a(0.0f);
            i1VarL.c(100L);
            i1VarL.d(new h.m(z3Var, 4));
            i1VarL2 = this.f3747f.l(200L, 0);
        } else {
            z3 z3Var2 = (z3) this.f3746e;
            i1 i1VarA = y0.a(z3Var2.f5594a);
            i1VarA.a(1.0f);
            i1VarA.c(200L);
            i1VarA.d(new h.m(z3Var2, 0));
            i1VarL = this.f3747f.l(100L, 8);
            i1VarL2 = i1VarA;
        }
        h.n nVar = new h.n();
        ArrayList arrayList = nVar.f4777a;
        arrayList.add(i1VarL);
        View view = (View) i1VarL.f7857a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) i1VarL2.f7857a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(i1VarL2);
        nVar.b();
    }

    public final void q(View view) {
        q1 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.nezukosamp.game.R.id.decor_content_parent);
        this.f3744c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.nezukosamp.game.R.id.action_bar);
        if (callbackFindViewById instanceof q1) {
            wrapper = (q1) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f3746e = wrapper;
        this.f3747f = (ActionBarContextView) view.findViewById(com.nezukosamp.game.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.nezukosamp.game.R.id.action_bar_container);
        this.f3745d = actionBarContainer;
        q1 q1Var = this.f3746e;
        if (q1Var == null || this.f3747f == null || actionBarContainer == null) {
            throw new IllegalStateException(p0.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((z3) q1Var).f5594a.getContext();
        this.f3742a = context;
        if ((((z3) this.f3746e).f5595b & 4) != 0) {
            this.f3749h = true;
        }
        int i9 = context.getApplicationInfo().targetSdkVersion;
        this.f3746e.getClass();
        r(context.getResources().getBoolean(com.nezukosamp.game.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f3742a.obtainStyledAttributes(null, c.a.f2353a, com.nezukosamp.game.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f3744c;
            if (!actionBarOverlayLayout2.z) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f3762u = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f3745d;
            WeakHashMap weakHashMap = y0.f7923a;
            r2.n0.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void r(boolean z8) {
        if (z8) {
            this.f3745d.setTabContainer(null);
            ((z3) this.f3746e).getClass();
        } else {
            ((z3) this.f3746e).getClass();
            this.f3745d.setTabContainer(null);
        }
        this.f3746e.getClass();
        ((z3) this.f3746e).f5594a.setCollapsible(false);
        this.f3744c.setHasNonEmbeddedTabs(false);
    }

    public final void s(boolean z8) {
        boolean z9 = this.f3758q || !this.f3757p;
        final g0 g0Var = this.f3765x;
        View view = this.f3748g;
        if (!z9) {
            if (this.f3759r) {
                this.f3759r = false;
                h.n nVar = this.f3760s;
                if (nVar != null) {
                    nVar.a();
                }
                int i9 = this.f3755n;
                n0 n0Var = this.f3763v;
                if (i9 != 0 || (!this.f3761t && !z8)) {
                    n0Var.a();
                    return;
                }
                this.f3745d.setAlpha(1.0f);
                this.f3745d.setTransitioning(true);
                h.n nVar2 = new h.n();
                float f9 = -this.f3745d.getHeight();
                if (z8) {
                    int[] iArr = {0, 0};
                    this.f3745d.getLocationInWindow(iArr);
                    f9 -= iArr[1];
                }
                i1 i1VarA = y0.a(this.f3745d);
                i1VarA.e(f9);
                final View view2 = (View) i1VarA.f7857a.get();
                if (view2 != null) {
                    h1.a(view2.animate(), g0Var != null ? new ValueAnimator.AnimatorUpdateListener(view2) { // from class: r2.f1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ((View) ((d.p0) this.f7849a.f3661t).f3745d.getParent()).invalidate();
                        }
                    } : null);
                }
                boolean z10 = nVar2.f4781e;
                ArrayList arrayList = nVar2.f4777a;
                if (!z10) {
                    arrayList.add(i1VarA);
                }
                if (this.f3756o && view != null) {
                    i1 i1VarA2 = y0.a(view);
                    i1VarA2.e(f9);
                    if (!nVar2.f4781e) {
                        arrayList.add(i1VarA2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f3741y;
                boolean z11 = nVar2.f4781e;
                if (!z11) {
                    nVar2.f4779c = accelerateInterpolator;
                }
                if (!z11) {
                    nVar2.f4778b = 250L;
                }
                if (!z11) {
                    nVar2.f4780d = n0Var;
                }
                this.f3760s = nVar2;
                nVar2.b();
                return;
            }
            return;
        }
        if (this.f3759r) {
            return;
        }
        this.f3759r = true;
        h.n nVar3 = this.f3760s;
        if (nVar3 != null) {
            nVar3.a();
        }
        this.f3745d.setVisibility(0);
        int i10 = this.f3755n;
        n0 n0Var2 = this.f3764w;
        if (i10 == 0 && (this.f3761t || z8)) {
            this.f3745d.setTranslationY(0.0f);
            float f10 = -this.f3745d.getHeight();
            if (z8) {
                int[] iArr2 = {0, 0};
                this.f3745d.getLocationInWindow(iArr2);
                f10 -= iArr2[1];
            }
            this.f3745d.setTranslationY(f10);
            h.n nVar4 = new h.n();
            i1 i1VarA3 = y0.a(this.f3745d);
            i1VarA3.e(0.0f);
            final View view3 = (View) i1VarA3.f7857a.get();
            if (view3 != null) {
                h1.a(view3.animate(), g0Var != null ? new ValueAnimator.AnimatorUpdateListener(view3) { // from class: r2.f1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ((View) ((d.p0) this.f7849a.f3661t).f3745d.getParent()).invalidate();
                    }
                } : null);
            }
            boolean z12 = nVar4.f4781e;
            ArrayList arrayList2 = nVar4.f4777a;
            if (!z12) {
                arrayList2.add(i1VarA3);
            }
            if (this.f3756o && view != null) {
                view.setTranslationY(f10);
                i1 i1VarA4 = y0.a(view);
                i1VarA4.e(0.0f);
                if (!nVar4.f4781e) {
                    arrayList2.add(i1VarA4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = z;
            boolean z13 = nVar4.f4781e;
            if (!z13) {
                nVar4.f4779c = decelerateInterpolator;
            }
            if (!z13) {
                nVar4.f4778b = 250L;
            }
            if (!z13) {
                nVar4.f4780d = n0Var2;
            }
            this.f3760s = nVar4;
            nVar4.b();
        } else {
            this.f3745d.setAlpha(1.0f);
            this.f3745d.setTranslationY(0.0f);
            if (this.f3756o && view != null) {
                view.setTranslationY(0.0f);
            }
            n0Var2.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f3744c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = y0.f7923a;
            r2.l0.c(actionBarOverlayLayout);
        }
    }

    public p0(Dialog dialog) {
        new ArrayList();
        this.f3754m = new ArrayList();
        this.f3755n = 0;
        this.f3756o = true;
        this.f3759r = true;
        this.f3763v = new n0(this, 0);
        this.f3764w = new n0(this, 1);
        this.f3765x = new g0(1, this);
        q(dialog.getWindow().getDecorView());
    }
}
