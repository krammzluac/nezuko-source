package d;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import j.e4;
import j.g4;
import j.n1;
import j.p1;
import j.v0;
import j.z3;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.WeakHashMap;
import r2.i1;
import r2.i2;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends r implements i.m, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final o.k f3609q0 = new o.k();

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final int[] f3610r0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final boolean f3611s0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final boolean f3612t0 = true;
    public h.l A;
    public CharSequence B;
    public p1 C;
    public t D;
    public t E;
    public h.c F;
    public ActionBarContextView G;
    public PopupWindow H;
    public s I;
    public boolean K;
    public ViewGroup L;
    public TextView M;
    public View N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public b0[] W;
    public b0 X;
    public boolean Y;
    public boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f3613a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f3614b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Configuration f3615c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f3616d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f3617e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f3618f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f3619g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public x f3620h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public x f3621i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f3622j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f3623k0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f3625m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Rect f3626n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public Rect f3627o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public f0 f3628p0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f3629u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Context f3630v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Window f3631w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public w f3632x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final q f3633y;
    public b z;
    public i1 J = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final s f3624l0 = new s(this, 0);

    public c0(Context context, Window window, q qVar, Object obj) {
        p pVar;
        this.f3616d0 = -100;
        this.f3630v = context;
        this.f3633y = qVar;
        this.f3629u = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (context instanceof p) {
                        pVar = (p) context;
                        break;
                    } else if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                pVar = null;
                break;
            }
            if (pVar != null) {
                this.f3616d0 = ((c0) pVar.getDelegate()).f3616d0;
            }
        }
        if (this.f3616d0 == -100) {
            o.k kVar = f3609q0;
            Integer num = (Integer) kVar.getOrDefault(this.f3629u.getClass().getName(), null);
            if (num != null) {
                this.f3616d0 = num.intValue();
                kVar.remove(this.f3629u.getClass().getName());
            }
        }
        if (window != null) {
            o(window);
        }
        j.x.d();
    }

    public static Configuration s(Context context, int i9, Configuration configuration, boolean z) {
        int i10;
        if (i9 == 1) {
            i10 = 16;
        } else if (i9 != 2) {
            i10 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i10 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i10 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    public final void A(int i9) {
        this.f3623k0 = (1 << i9) | this.f3623k0;
        if (this.f3622j0) {
            return;
        }
        View decorView = this.f3631w.getDecorView();
        WeakHashMap weakHashMap = y0.f7923a;
        r2.h0.m(decorView, this.f3624l0);
        this.f3622j0 = true;
    }

    public final int B(Context context, int i9) {
        if (i9 == -100) {
            return -1;
        }
        if (i9 != -1) {
            if (i9 == 0) {
                if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return x(context).d();
                }
                return -1;
            }
            if (i9 != 1 && i9 != 2) {
                if (i9 != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.f3621i0 == null) {
                    this.f3621i0 = new x(this, context);
                }
                return this.f3621i0.d();
            }
        }
        return i9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x016d, code lost:
    
        if (r15.f5069x.getCount() > 0) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(b0 b0Var, KeyEvent keyEvent) {
        int i9;
        ViewGroup.LayoutParams layoutParams;
        if (b0Var.f3605m || this.f3614b0) {
            return;
        }
        int i10 = b0Var.f3593a;
        Context context = this.f3630v;
        if (i10 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f3631w.getCallback();
        if (callback != null && !callback.onMenuOpened(i10, b0Var.f3600h)) {
            r(b0Var, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && E(b0Var, keyEvent)) {
            a0 a0Var = b0Var.f3597e;
            if (a0Var != null && !b0Var.f3606n) {
                View view = b0Var.f3599g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i9 = -1;
                }
                b0Var.f3604l = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i9, -2, 0, 0, 1002, 8519680, -3);
                layoutParams2.gravity = b0Var.f3595c;
                layoutParams2.windowAnimations = b0Var.f3596d;
                windowManager.addView(b0Var.f3597e, layoutParams2);
                b0Var.f3605m = true;
            }
            if (a0Var == null) {
                z();
                b bVar = this.z;
                Context contextE = bVar != null ? bVar.e() : null;
                if (contextE != null) {
                    context = contextE;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(context.getTheme());
                themeNewTheme.resolveAttribute(com.nezukosamp.game.R.attr.actionBarPopupTheme, typedValue, true);
                int i11 = typedValue.resourceId;
                if (i11 != 0) {
                    themeNewTheme.applyStyle(i11, true);
                }
                themeNewTheme.resolveAttribute(com.nezukosamp.game.R.attr.panelMenuListTheme, typedValue, true);
                int i12 = typedValue.resourceId;
                if (i12 == 0) {
                    i12 = com.nezukosamp.game.R.style.Theme_AppCompat_CompactMenu;
                }
                themeNewTheme.applyStyle(i12, true);
                h.f fVar = new h.f(context, 0);
                fVar.getTheme().setTo(themeNewTheme);
                b0Var.f3602j = fVar;
                TypedArray typedArrayObtainStyledAttributes = fVar.obtainStyledAttributes(c.a.f2362j);
                b0Var.f3594b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
                b0Var.f3596d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                typedArrayObtainStyledAttributes.recycle();
                b0Var.f3597e = new a0(this, b0Var.f3602j);
                b0Var.f3595c = 81;
            } else if (b0Var.f3606n && a0Var.getChildCount() > 0) {
                b0Var.f3597e.removeAllViews();
            }
            View view2 = b0Var.f3599g;
            if (view2 == null) {
                if (b0Var.f3600h != null) {
                    if (this.E == null) {
                        this.E = new t(this, 5);
                    }
                    t tVar = this.E;
                    if (b0Var.f3601i == null) {
                        i.k kVar = new i.k(b0Var.f3602j);
                        b0Var.f3601i = kVar;
                        kVar.f5068w = tVar;
                        i.o oVar = b0Var.f3600h;
                        oVar.b(kVar, oVar.f5077a);
                    }
                    i.k kVar2 = b0Var.f3601i;
                    a0 a0Var2 = b0Var.f3597e;
                    if (kVar2.f5067v == null) {
                        kVar2.f5067v = (ExpandedMenuView) kVar2.f5065t.inflate(com.nezukosamp.game.R.layout.abc_expanded_menu_layout, (ViewGroup) a0Var2, false);
                        if (kVar2.f5069x == null) {
                            kVar2.f5069x = new i.j(kVar2);
                        }
                        kVar2.f5067v.setAdapter((ListAdapter) kVar2.f5069x);
                        kVar2.f5067v.setOnItemClickListener(kVar2);
                    }
                    ExpandedMenuView expandedMenuView = kVar2.f5067v;
                    b0Var.f3598f = expandedMenuView;
                    if (expandedMenuView != null) {
                    }
                }
                b0Var.f3606n = true;
                return;
            }
            b0Var.f3598f = view2;
            if (b0Var.f3598f != null) {
                if (b0Var.f3599g == null) {
                    i.k kVar3 = b0Var.f3601i;
                    if (kVar3.f5069x == null) {
                        kVar3.f5069x = new i.j(kVar3);
                    }
                }
                ViewGroup.LayoutParams layoutParams3 = b0Var.f3598f.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                }
                b0Var.f3597e.setBackgroundResource(b0Var.f3594b);
                ViewParent parent = b0Var.f3598f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(b0Var.f3598f);
                }
                b0Var.f3597e.addView(b0Var.f3598f, layoutParams3);
                if (!b0Var.f3598f.hasFocus()) {
                    b0Var.f3598f.requestFocus();
                }
            }
            b0Var.f3606n = true;
            return;
            i9 = -2;
            b0Var.f3604l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i9, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = b0Var.f3595c;
            layoutParams4.windowAnimations = b0Var.f3596d;
            windowManager.addView(b0Var.f3597e, layoutParams4);
            b0Var.f3605m = true;
        }
    }

    public final boolean D(b0 b0Var, int i9, KeyEvent keyEvent) {
        i.o oVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((b0Var.f3603k || E(b0Var, keyEvent)) && (oVar = b0Var.f3600h) != null) {
            return oVar.performShortcut(i9, keyEvent, 1);
        }
        return false;
    }

    public final boolean E(b0 b0Var, KeyEvent keyEvent) {
        p1 p1Var;
        p1 p1Var2;
        Resources.Theme themeNewTheme;
        p1 p1Var3;
        p1 p1Var4;
        if (this.f3614b0) {
            return false;
        }
        if (b0Var.f3603k) {
            return true;
        }
        b0 b0Var2 = this.X;
        if (b0Var2 != null && b0Var2 != b0Var) {
            r(b0Var2, false);
        }
        Window.Callback callback = this.f3631w.getCallback();
        int i9 = b0Var.f3593a;
        if (callback != null) {
            b0Var.f3599g = callback.onCreatePanelView(i9);
        }
        boolean z = i9 == 0 || i9 == 108;
        if (z && (p1Var4 = this.C) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) p1Var4;
            actionBarOverlayLayout.k();
            ((z3) actionBarOverlayLayout.f638w).f5605l = true;
        }
        if (b0Var.f3599g == null && (!z || !(this.z instanceof k0))) {
            i.o oVar = b0Var.f3600h;
            if (oVar == null || b0Var.f3607o) {
                if (oVar == null) {
                    Context context = this.f3630v;
                    if ((i9 == 0 || i9 == 108) && this.C != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.nezukosamp.game.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(com.nezukosamp.game.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(com.nezukosamp.game.R.attr.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            h.f fVar = new h.f(context, 0);
                            fVar.getTheme().setTo(themeNewTheme);
                            context = fVar;
                        }
                    }
                    i.o oVar2 = new i.o(context);
                    oVar2.f5081e = this;
                    i.o oVar3 = b0Var.f3600h;
                    if (oVar2 != oVar3) {
                        if (oVar3 != null) {
                            oVar3.r(b0Var.f3601i);
                        }
                        b0Var.f3600h = oVar2;
                        i.k kVar = b0Var.f3601i;
                        if (kVar != null) {
                            oVar2.b(kVar, oVar2.f5077a);
                        }
                    }
                    if (b0Var.f3600h == null) {
                        return false;
                    }
                }
                if (z && (p1Var2 = this.C) != null) {
                    if (this.D == null) {
                        this.D = new t(this, 4);
                    }
                    ((ActionBarOverlayLayout) p1Var2).l(b0Var.f3600h, this.D);
                }
                b0Var.f3600h.w();
                if (!callback.onCreatePanelMenu(i9, b0Var.f3600h)) {
                    i.o oVar4 = b0Var.f3600h;
                    if (oVar4 != null) {
                        if (oVar4 != null) {
                            oVar4.r(b0Var.f3601i);
                        }
                        b0Var.f3600h = null;
                    }
                    if (z && (p1Var = this.C) != null) {
                        ((ActionBarOverlayLayout) p1Var).l(null, this.D);
                    }
                    return false;
                }
                b0Var.f3607o = false;
            }
            b0Var.f3600h.w();
            Bundle bundle = b0Var.f3608p;
            if (bundle != null) {
                b0Var.f3600h.s(bundle);
                b0Var.f3608p = null;
            }
            if (!callback.onPreparePanel(0, b0Var.f3599g, b0Var.f3600h)) {
                if (z && (p1Var3 = this.C) != null) {
                    ((ActionBarOverlayLayout) p1Var3).l(null, this.D);
                }
                b0Var.f3600h.v();
                return false;
            }
            b0Var.f3600h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            b0Var.f3600h.v();
        }
        b0Var.f3603k = true;
        b0Var.f3604l = false;
        this.X = b0Var;
        return true;
    }

    public final void F() {
        if (this.K) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final int G(i2 i2Var, Rect rect) {
        int iD;
        boolean z;
        boolean z8;
        if (i2Var != null) {
            iD = i2Var.d();
        } else {
            iD = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.G;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.G.getLayoutParams();
            boolean z9 = true;
            if (this.G.isShown()) {
                if (this.f3626n0 == null) {
                    this.f3626n0 = new Rect();
                    this.f3627o0 = new Rect();
                }
                Rect rect2 = this.f3626n0;
                Rect rect3 = this.f3627o0;
                if (i2Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(i2Var.b(), i2Var.d(), i2Var.c(), i2Var.a());
                }
                ViewGroup viewGroup = this.L;
                Method method = g4.f5358a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect2, rect3);
                    } catch (Exception e9) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e9);
                    }
                }
                int i9 = rect2.top;
                int i10 = rect2.left;
                int i11 = rect2.right;
                i2 i2VarH = y0.h(this.L);
                int iB = i2VarH == null ? 0 : i2VarH.b();
                int iC = i2VarH == null ? 0 : i2VarH.c();
                if (marginLayoutParams.topMargin == i9 && marginLayoutParams.leftMargin == i10 && marginLayoutParams.rightMargin == i11) {
                    z8 = false;
                } else {
                    marginLayoutParams.topMargin = i9;
                    marginLayoutParams.leftMargin = i10;
                    marginLayoutParams.rightMargin = i11;
                    z8 = true;
                }
                Context context = this.f3630v;
                if (i9 <= 0 || this.N != null) {
                    View view = this.N;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i12 = marginLayoutParams2.height;
                        int i13 = marginLayoutParams.topMargin;
                        if (i12 != i13 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i13;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            this.N.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(context);
                    this.N = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    this.L.addView(this.N, -1, layoutParams);
                }
                View view3 = this.N;
                z9 = view3 != null;
                if (z9 && view3.getVisibility() != 0) {
                    View view4 = this.N;
                    view4.setBackgroundColor(i2.h.b(context, (r2.h0.g(view4) & 8192) != 0 ? com.nezukosamp.game.R.color.abc_decor_view_status_guard_light : com.nezukosamp.game.R.color.abc_decor_view_status_guard));
                }
                if (!this.S && z9) {
                    iD = 0;
                }
                z = z9;
                z9 = z8;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z9 = false;
            }
            if (z9) {
                this.G.setLayoutParams(marginLayoutParams);
            }
        }
        View view5 = this.N;
        if (view5 != null) {
            view5.setVisibility(z ? 0 : 8);
        }
        return iD;
    }

    @Override // d.r
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f3630v);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof c0) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.k() != false) goto L20;
     */
    @Override // i.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(i.o oVar) {
        ActionMenuView actionMenuView;
        j.m mVar;
        p1 p1Var = this.C;
        if (p1Var != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) p1Var;
            actionBarOverlayLayout.k();
            Toolbar toolbar = ((z3) actionBarOverlayLayout.f638w).f5594a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f694s) != null && actionMenuView.K) {
                if (ViewConfiguration.get(this.f3630v).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.C;
                    actionBarOverlayLayout2.k();
                    ActionMenuView actionMenuView2 = ((z3) actionBarOverlayLayout2.f638w).f5594a.f694s;
                    if (actionMenuView2 != null) {
                        j.m mVar2 = actionMenuView2.L;
                        if (mVar2 != null) {
                            if (mVar2.M == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f3631w.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.C;
                actionBarOverlayLayout3.k();
                if (((z3) actionBarOverlayLayout3.f638w).f5594a.q()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.C;
                    actionBarOverlayLayout4.k();
                    ActionMenuView actionMenuView3 = ((z3) actionBarOverlayLayout4.f638w).f5594a.f694s;
                    if (actionMenuView3 != null && (mVar = actionMenuView3.L) != null) {
                        mVar.i();
                    }
                    if (this.f3614b0) {
                        return;
                    }
                    callback.onPanelClosed(108, y(0).f3600h);
                    return;
                }
                if (callback == null || this.f3614b0) {
                    return;
                }
                if (this.f3622j0 && (1 & this.f3623k0) != 0) {
                    View decorView = this.f3631w.getDecorView();
                    s sVar = this.f3624l0;
                    decorView.removeCallbacks(sVar);
                    sVar.run();
                }
                b0 b0VarY = y(0);
                i.o oVar2 = b0VarY.f3600h;
                if (oVar2 == null || b0VarY.f3607o || !callback.onPreparePanel(0, b0VarY.f3599g, oVar2)) {
                    return;
                }
                callback.onMenuOpened(108, b0VarY.f3600h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) this.C;
                actionBarOverlayLayout5.k();
                ((z3) actionBarOverlayLayout5.f638w).f5594a.w();
                return;
            }
        }
        b0 b0VarY2 = y(0);
        b0VarY2.f3606n = true;
        r(b0VarY2, false);
        C(b0VarY2, null);
    }

    @Override // d.r
    public final void c() {
        if (this.z != null) {
            z();
            if (this.z.f()) {
                return;
            }
            A(0);
        }
    }

    @Override // d.r
    public final void d() {
        String strV;
        this.Z = true;
        n(false);
        w();
        Object obj = this.f3629u;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strV = q4.a.V(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e9) {
                    throw new IllegalArgumentException(e9);
                }
            } catch (IllegalArgumentException unused) {
                strV = null;
            }
            if (strV != null) {
                b bVar = this.z;
                if (bVar == null) {
                    this.f3625m0 = true;
                } else {
                    bVar.l(true);
                }
            }
            synchronized (r.f3767t) {
                r.f(this);
                r.f3766s.add(new WeakReference(this));
            }
        }
        this.f3615c0 = new Configuration(this.f3630v.getResources().getConfiguration());
        this.f3613a0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // d.r
    public final void e() {
        if (this.f3629u instanceof Activity) {
            synchronized (r.f3767t) {
                r.f(this);
            }
        }
        if (this.f3622j0) {
            this.f3631w.getDecorView().removeCallbacks(this.f3624l0);
        }
        this.f3614b0 = true;
        if (this.f3616d0 != -100) {
            Object obj = this.f3629u;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f3609q0.put(this.f3629u.getClass().getName(), Integer.valueOf(this.f3616d0));
            } else {
                f3609q0.remove(this.f3629u.getClass().getName());
            }
        } else {
            f3609q0.remove(this.f3629u.getClass().getName());
        }
        b bVar = this.z;
        if (bVar != null) {
            bVar.h();
        }
        x xVar = this.f3620h0;
        if (xVar != null) {
            xVar.a();
        }
        x xVar2 = this.f3621i0;
        if (xVar2 != null) {
            xVar2.a();
        }
    }

    @Override // d.r
    public final boolean g(int i9) {
        if (i9 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i9 = 108;
        } else if (i9 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i9 = 109;
        }
        if (this.U && i9 == 108) {
            return false;
        }
        if (this.Q && i9 == 1) {
            this.Q = false;
        }
        if (i9 == 1) {
            F();
            this.U = true;
            return true;
        }
        if (i9 == 2) {
            F();
            this.O = true;
            return true;
        }
        if (i9 == 5) {
            F();
            this.P = true;
            return true;
        }
        if (i9 == 10) {
            F();
            this.S = true;
            return true;
        }
        if (i9 == 108) {
            F();
            this.Q = true;
            return true;
        }
        if (i9 != 109) {
            return this.f3631w.requestFeature(i9);
        }
        F();
        this.R = true;
        return true;
    }

    @Override // d.r
    public final void h(int i9) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.L.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f3630v).inflate(i9, viewGroup);
        this.f3632x.a(this.f3631w.getCallback());
    }

    @Override // d.r
    public final void i(View view) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.L.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f3632x.a(this.f3631w.getCallback());
    }

    @Override // d.r
    public final void j(View view, ViewGroup.LayoutParams layoutParams) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.L.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f3632x.a(this.f3631w.getCallback());
    }

    @Override // d.r
    public final void k(CharSequence charSequence) {
        this.B = charSequence;
        p1 p1Var = this.C;
        if (p1Var != null) {
            p1Var.setWindowTitle(charSequence);
            return;
        }
        b bVar = this.z;
        if (bVar != null) {
            bVar.n(charSequence);
            return;
        }
        TextView textView = this.M;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0156  */
    @Override // d.r
    public final h.c l(h.b bVar) {
        h.c cVarOnWindowStartingSupportActionMode;
        boolean z;
        ViewGroup viewGroup;
        if (bVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        h.c cVar = this.F;
        if (cVar != null) {
            cVar.a();
        }
        v vVar = new v(this, bVar);
        z();
        b bVar2 = this.z;
        q qVar = this.f3633y;
        if (bVar2 != null) {
            h.c cVarO = bVar2.o(vVar);
            this.F = cVarO;
            if (cVarO != null && qVar != null) {
                qVar.onSupportActionModeStarted(cVarO);
            }
        }
        if (this.F == null) {
            i1 i1Var = this.J;
            if (i1Var != null) {
                i1Var.b();
            }
            h.c cVar2 = this.F;
            if (cVar2 != null) {
                cVar2.a();
            }
            if (qVar == null || this.f3614b0) {
                cVarOnWindowStartingSupportActionMode = null;
            } else {
                try {
                    cVarOnWindowStartingSupportActionMode = qVar.onWindowStartingSupportActionMode(vVar);
                } catch (AbstractMethodError unused) {
                    cVarOnWindowStartingSupportActionMode = null;
                }
            }
            if (cVarOnWindowStartingSupportActionMode != null) {
                this.F = cVarOnWindowStartingSupportActionMode;
            } else {
                int i9 = 1;
                if (this.G == null) {
                    boolean z8 = this.T;
                    Context context = this.f3630v;
                    if (z8) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.nezukosamp.game.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            h.f fVar = new h.f(context, 0);
                            fVar.getTheme().setTo(themeNewTheme);
                            context = fVar;
                        }
                        this.G = new ActionBarContextView(context, null);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, com.nezukosamp.game.R.attr.actionModePopupWindowStyle);
                        this.H = popupWindow;
                        i8.l.E(popupWindow, 2);
                        this.H.setContentView(this.G);
                        this.H.setWidth(-1);
                        context.getTheme().resolveAttribute(com.nezukosamp.game.R.attr.actionBarSize, typedValue, true);
                        this.G.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.H.setHeight(-2);
                        this.I = new s(this, i9);
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.L.findViewById(com.nezukosamp.game.R.id.action_mode_bar_stub);
                        if (viewStubCompat != null) {
                            z();
                            b bVar3 = this.z;
                            Context contextE = bVar3 != null ? bVar3.e() : null;
                            if (contextE != null) {
                                context = contextE;
                            }
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                            this.G = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (this.G != null) {
                    i1 i1Var2 = this.J;
                    if (i1Var2 != null) {
                        i1Var2.b();
                    }
                    this.G.e();
                    Context context2 = this.G.getContext();
                    ActionBarContextView actionBarContextView = this.G;
                    h.g gVar = new h.g();
                    gVar.f4727u = context2;
                    gVar.f4728v = actionBarContextView;
                    gVar.f4729w = vVar;
                    i.o oVar = new i.o(actionBarContextView.getContext());
                    oVar.f5088l = 1;
                    gVar.z = oVar;
                    oVar.f5081e = gVar;
                    if (vVar.f3774a.d(gVar, oVar)) {
                        gVar.h();
                        this.G.c(gVar);
                        this.F = gVar;
                        if (!this.K || (viewGroup = this.L) == null) {
                            z = false;
                        } else {
                            WeakHashMap weakHashMap = y0.f7923a;
                            if (r2.k0.c(viewGroup)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (z) {
                            this.G.setAlpha(0.0f);
                            i1 i1VarA = y0.a(this.G);
                            i1VarA.a(1.0f);
                            this.J = i1VarA;
                            i1VarA.d(new u(i9, this));
                        } else {
                            this.G.setAlpha(1.0f);
                            this.G.setVisibility(0);
                            if (this.G.getParent() instanceof View) {
                                View view = (View) this.G.getParent();
                                WeakHashMap weakHashMap2 = y0.f7923a;
                                r2.l0.c(view);
                            }
                        }
                        if (this.H != null) {
                            this.f3631w.getDecorView().post(this.I);
                        }
                    } else {
                        this.F = null;
                    }
                }
            }
            h.c cVar3 = this.F;
            if (cVar3 != null && qVar != null) {
                qVar.onSupportActionModeStarted(cVar3);
            }
            this.F = this.F;
        }
        return this.F;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // i.m
    public final boolean m(i.o oVar, MenuItem menuItem) {
        b0 b0Var;
        Window.Callback callback = this.f3631w.getCallback();
        if (callback != null && !this.f3614b0) {
            i.o oVarK = oVar.k();
            b0[] b0VarArr = this.W;
            int length = b0VarArr != null ? b0VarArr.length : 0;
            for (int i9 = 0; i9 < length; i9++) {
                b0Var = b0VarArr[i9];
                if (b0Var != null && b0Var.f3600h == oVarK) {
                    if (b0Var != null) {
                        return callback.onMenuItemSelected(b0Var.f3593a, menuItem);
                    }
                }
            }
            b0Var = null;
            if (b0Var != null) {
                return callback.onMenuItemSelected(b0Var.f3593a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean n(boolean z) {
        boolean z8;
        Map map;
        Object obj;
        Object obj2;
        int i9;
        boolean z9 = false;
        if (this.f3614b0) {
            return false;
        }
        int i10 = this.f3616d0;
        int i11 = i10 != -100 ? i10 : -100;
        Context context = this.f3630v;
        int iB = B(context, i11);
        Object obj3 = null;
        Configuration configurationS = s(context, iB, null, false);
        boolean z10 = this.f3619g0;
        boolean z11 = true;
        Object obj4 = this.f3629u;
        if (z10 || !(obj4 instanceof Activity)) {
            this.f3619g0 = true;
            z8 = this.f3618f0;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                z8 = false;
            } else {
                try {
                    int i12 = Build.VERSION.SDK_INT;
                    if (i12 >= 29) {
                        i9 = 269221888;
                    } else {
                        i9 = i12 >= 24 ? 786432 : 0;
                    }
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj4.getClass()), i9);
                    this.f3618f0 = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
                } catch (PackageManager.NameNotFoundException e9) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e9);
                    this.f3618f0 = false;
                }
                this.f3619g0 = true;
                z8 = this.f3618f0;
            }
        }
        Configuration configuration = this.f3615c0;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i13 = configuration.uiMode & 48;
        int i14 = configurationS.uiMode & 48;
        if (i13 != i14 && z && !z8 && this.Z && ((f3611s0 || this.f3613a0) && (obj4 instanceof Activity))) {
            Activity activity = (Activity) obj4;
            if (!activity.isChild()) {
                int i15 = h2.g.f4794b;
                if (Build.VERSION.SDK_INT >= 28) {
                    activity.recreate();
                } else {
                    new Handler(activity.getMainLooper()).post(new androidx.activity.b(9, activity));
                }
                z9 = true;
            }
        }
        if (z9 || i13 == i14) {
            z11 = z9;
        } else {
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i14;
            resources.updateConfiguration(configuration2, null);
            int i16 = Build.VERSION.SDK_INT;
            if (i16 < 26 && i16 < 28) {
                if (i16 >= 24) {
                    if (!q4.a.f7442j) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            q4.a.f7441i = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e10) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e10);
                        }
                        q4.a.f7442j = true;
                    }
                    Field field = q4.a.f7441i;
                    if (field != null) {
                        try {
                            obj2 = field.get(resources);
                        } catch (IllegalAccessException e11) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e11);
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            if (!q4.a.f7436d) {
                                try {
                                    Field declaredField2 = obj2.getClass().getDeclaredField("mDrawableCache");
                                    q4.a.f7435c = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e12) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e12);
                                }
                                q4.a.f7436d = true;
                            }
                            Field field2 = q4.a.f7435c;
                            if (field2 != null) {
                                try {
                                    obj3 = field2.get(obj2);
                                } catch (IllegalAccessException e13) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e13);
                                }
                            }
                            if (obj3 != null) {
                                q4.a.P(obj3);
                            }
                        }
                    }
                } else if (i16 >= 23) {
                    if (!q4.a.f7436d) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            q4.a.f7435c = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e14) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e14);
                        }
                        q4.a.f7436d = true;
                    }
                    Field field3 = q4.a.f7435c;
                    if (field3 != null) {
                        try {
                            obj = field3.get(resources);
                        } catch (IllegalAccessException e15) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e15);
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    if (obj != null) {
                        q4.a.P(obj);
                    }
                } else {
                    if (!q4.a.f7436d) {
                        try {
                            Field declaredField4 = Resources.class.getDeclaredField("mDrawableCache");
                            q4.a.f7435c = declaredField4;
                            declaredField4.setAccessible(true);
                        } catch (NoSuchFieldException e16) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e16);
                        }
                        q4.a.f7436d = true;
                    }
                    Field field4 = q4.a.f7435c;
                    if (field4 != null) {
                        try {
                            map = (Map) field4.get(resources);
                        } catch (IllegalAccessException e17) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e17);
                            map = null;
                        }
                        if (map != null) {
                            map.clear();
                        }
                    }
                }
            }
            int i17 = this.f3617e0;
            if (i17 != 0) {
                context.setTheme(i17);
                if (Build.VERSION.SDK_INT >= 23) {
                    context.getTheme().applyStyle(this.f3617e0, true);
                }
            }
            if (z8 && (obj4 instanceof Activity)) {
                Activity activity2 = (Activity) obj4;
                if (!(activity2 instanceof androidx.lifecycle.v) ? !(!this.f3613a0 || this.f3614b0) : ((androidx.lifecycle.x) ((androidx.lifecycle.v) activity2).getLifecycle()).f1608c.compareTo(androidx.lifecycle.o.f1575u) >= 0) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (z11 && (obj4 instanceof p)) {
            ((p) obj4).onNightModeChanged(iB);
        }
        if (i11 == 0) {
            x(context).g();
        } else {
            x xVar = this.f3620h0;
            if (xVar != null) {
                xVar.a();
            }
        }
        if (i11 == 3) {
            if (this.f3621i0 == null) {
                this.f3621i0 = new x(this, context);
            }
            this.f3621i0.g();
        } else {
            x xVar2 = this.f3621i0;
            if (xVar2 != null) {
                xVar2.a();
            }
        }
        return z11;
    }

    public final void o(Window window) {
        int resourceId;
        Drawable drawableG;
        if (this.f3631w != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof w) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        w wVar = new w(this, callback);
        this.f3632x = wVar;
        window.setCallback(wVar);
        int[] iArr = f3610r0;
        Context context = this.f3630v;
        Drawable drawable = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
            j.x xVarA = j.x.a();
            synchronized (xVarA) {
                drawableG = xVarA.f5562a.g(context, resourceId, true);
            }
            drawable = drawableG;
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f3631w = window;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        TextView textViewE;
        View i0Var;
        f0 f0Var;
        if (this.f3628p0 == null) {
            int[] iArr = c.a.f2362j;
            Context context2 = this.f3630v;
            String string = context2.obtainStyledAttributes(iArr).getString(116);
            if (string == null) {
                f0Var = new f0();
            } else {
                try {
                    this.f3628p0 = (f0) context2.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    f0Var = new f0();
                    this.f3628p0 = f0Var;
                }
            }
            this.f3628p0 = f0Var;
        }
        f0 f0Var2 = this.f3628p0;
        int i9 = e4.f5348a;
        f0Var2.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.z, 0, 0);
        byte b9 = 4;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        Context fVar = (resourceId == 0 || ((context instanceof h.f) && ((h.f) context).f4722a == resourceId)) ? context : new h.f(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                if (!str.equals("RatingBar")) {
                    b9 = -1;
                } else {
                    b9 = 0;
                }
                break;
            case -1455429095:
                if (!str.equals("CheckedTextView")) {
                    b9 = -1;
                } else {
                    b9 = 1;
                }
                break;
            case -1346021293:
                if (!str.equals("MultiAutoCompleteTextView")) {
                    b9 = -1;
                } else {
                    b9 = 2;
                }
                break;
            case -938935918:
                if (!str.equals("TextView")) {
                    b9 = -1;
                } else {
                    b9 = 3;
                }
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b9 = -1;
                }
                break;
            case -658531749:
                if (!str.equals("SeekBar")) {
                    b9 = -1;
                } else {
                    b9 = 5;
                }
                break;
            case -339785223:
                if (!str.equals("Spinner")) {
                    b9 = -1;
                } else {
                    b9 = 6;
                }
                break;
            case 776382189:
                if (!str.equals("RadioButton")) {
                    b9 = -1;
                } else {
                    b9 = 7;
                }
                break;
            case 799298502:
                if (!str.equals("ToggleButton")) {
                    b9 = -1;
                } else {
                    b9 = 8;
                }
                break;
            case 1125864064:
                if (!str.equals("ImageView")) {
                    b9 = -1;
                } else {
                    b9 = 9;
                }
                break;
            case 1413872058:
                if (!str.equals("AutoCompleteTextView")) {
                    b9 = -1;
                } else {
                    b9 = 10;
                }
                break;
            case 1601505219:
                if (!str.equals("CheckBox")) {
                    b9 = -1;
                } else {
                    b9 = 11;
                }
                break;
            case 1666676343:
                if (!str.equals("EditText")) {
                    b9 = -1;
                } else {
                    b9 = 12;
                }
                break;
            case 2001146706:
                if (!str.equals("Button")) {
                    b9 = -1;
                } else {
                    b9 = 13;
                }
                break;
            default:
                b9 = -1;
                break;
        }
        View view2 = null;
        switch (b9) {
            case 0:
                i0Var = new j.i0(fVar, attributeSet);
                break;
            case 1:
                i0Var = new j.u(fVar, attributeSet);
                break;
            case 2:
                i0Var = new j.d0(fVar, attributeSet);
                break;
            case 3:
                textViewE = f0Var2.e(fVar, attributeSet);
                f0Var2.g(textViewE, str);
                i0Var = textViewE;
                break;
            case 4:
                i0Var = new j.a0(fVar, attributeSet, com.nezukosamp.game.R.attr.imageButtonStyle);
                break;
            case 5:
                i0Var = new j.k0(fVar, attributeSet);
                break;
            case 6:
                i0Var = new v0(fVar, attributeSet);
                break;
            case 7:
                textViewE = f0Var2.d(fVar, attributeSet);
                f0Var2.g(textViewE, str);
                i0Var = textViewE;
                break;
            case NezukoMenu.$stable /* 8 */:
                i0Var = new n1(fVar, attributeSet);
                break;
            case 9:
                i0Var = new j.c0(fVar, attributeSet, 0);
                break;
            case 10:
                textViewE = f0Var2.a(fVar, attributeSet);
                f0Var2.g(textViewE, str);
                i0Var = textViewE;
                break;
            case 11:
                textViewE = f0Var2.c(fVar, attributeSet);
                f0Var2.g(textViewE, str);
                i0Var = textViewE;
                break;
            case 12:
                i0Var = new j.y(fVar, attributeSet);
                break;
            case 13:
                textViewE = f0Var2.b(fVar, attributeSet);
                f0Var2.g(textViewE, str);
                i0Var = textViewE;
                break;
            default:
                i0Var = null;
                break;
        }
        if (i0Var == null && context != fVar) {
            Object[] objArr = f0Var2.f3657a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = fVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i10 = 0;
                    while (true) {
                        String[] strArr = f0.f3655g;
                        if (i10 < 3) {
                            View viewF = f0Var2.f(fVar, str, strArr[i10]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i10++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = f0Var2.f(fVar, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            i0Var = view2;
        }
        if (i0Var != null) {
            Context context3 = i0Var.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = y0.f7923a;
                if (r2.g0.a(i0Var)) {
                    TypedArray typedArrayObtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, f0.f3651c);
                    String string2 = typedArrayObtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        i0Var.setOnClickListener(new e0(i0Var, string2));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes3 = fVar.obtainStyledAttributes(attributeSet, f0.f3652d);
                if (typedArrayObtainStyledAttributes3.hasValue(0)) {
                    boolean z = typedArrayObtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = y0.f7923a;
                    new r2.d0(com.nezukosamp.game.R.id.tag_accessibility_heading, 3).b(i0Var, Boolean.valueOf(z));
                }
                typedArrayObtainStyledAttributes3.recycle();
                TypedArray typedArrayObtainStyledAttributes4 = fVar.obtainStyledAttributes(attributeSet, f0.f3653e);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    y0.q(i0Var, typedArrayObtainStyledAttributes4.getString(0));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = fVar.obtainStyledAttributes(attributeSet, f0.f3654f);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    boolean z8 = typedArrayObtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = y0.f7923a;
                    new r2.d0(com.nezukosamp.game.R.id.tag_screen_reader_focusable, 0).b(i0Var, Boolean.valueOf(z8));
                }
                typedArrayObtainStyledAttributes5.recycle();
            }
        }
        return i0Var;
    }

    public final void p(int i9, b0 b0Var, i.o oVar) {
        if (oVar == null) {
            if (b0Var == null && i9 >= 0) {
                b0[] b0VarArr = this.W;
                if (i9 < b0VarArr.length) {
                    b0Var = b0VarArr[i9];
                }
            }
            if (b0Var != null) {
                oVar = b0Var.f3600h;
            }
        }
        if ((b0Var == null || b0Var.f3605m) && !this.f3614b0) {
            w wVar = this.f3632x;
            Window.Callback callback = this.f3631w.getCallback();
            wVar.getClass();
            try {
                wVar.f3780w = true;
                callback.onPanelClosed(i9, oVar);
            } finally {
                wVar.f3780w = false;
            }
        }
    }

    public final void q(i.o oVar) {
        j.m mVar;
        if (this.V) {
            return;
        }
        this.V = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.C;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((z3) actionBarOverlayLayout.f638w).f5594a.f694s;
        if (actionMenuView != null && (mVar = actionMenuView.L) != null) {
            mVar.i();
            j.h hVar = mVar.L;
            if (hVar != null && hVar.b()) {
                hVar.f5031j.dismiss();
            }
        }
        Window.Callback callback = this.f3631w.getCallback();
        if (callback != null && !this.f3614b0) {
            callback.onPanelClosed(108, oVar);
        }
        this.V = false;
    }

    public final void r(b0 b0Var, boolean z) {
        a0 a0Var;
        p1 p1Var;
        if (z && b0Var.f3593a == 0 && (p1Var = this.C) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) p1Var;
            actionBarOverlayLayout.k();
            if (((z3) actionBarOverlayLayout.f638w).f5594a.q()) {
                q(b0Var.f3600h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f3630v.getSystemService("window");
        if (windowManager != null && b0Var.f3605m && (a0Var = b0Var.f3597e) != null) {
            windowManager.removeView(a0Var);
            if (z) {
                p(b0Var.f3593a, b0Var, null);
            }
        }
        b0Var.f3603k = false;
        b0Var.f3604l = false;
        b0Var.f3605m = false;
        b0Var.f3598f = null;
        b0Var.f3606n = true;
        if (this.X == b0Var) {
            this.X = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    public final boolean t(KeyEvent keyEvent) {
        View decorView;
        boolean z;
        boolean zW;
        ActionMenuView actionMenuView;
        j.m mVar;
        Object obj = this.f3629u;
        if (((obj instanceof r2.l) || (obj instanceof m)) && (decorView = this.f3631w.getDecorView()) != null && i8.d.t(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82) {
            w wVar = this.f3632x;
            Window.Callback callback = this.f3631w.getCallback();
            wVar.getClass();
            try {
                wVar.f3779v = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                wVar.f3779v = false;
                if (zDispatchKeyEvent) {
                    return true;
                }
            } catch (Throwable th) {
                wVar.f3779v = false;
                throw th;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.Y = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                b0 b0VarY = y(0);
                if (b0VarY.f3605m) {
                    return true;
                }
                E(b0VarY, keyEvent);
                return true;
            }
        } else if (keyCode == 4) {
            boolean z8 = this.Y;
            this.Y = false;
            b0 b0VarY2 = y(0);
            if (b0VarY2.f3605m) {
                if (z8) {
                    return true;
                }
                r(b0VarY2, true);
                return true;
            }
            h.c cVar = this.F;
            if (cVar != null) {
                cVar.a();
                return true;
            }
            z();
            b bVar = this.z;
            if (bVar != null && bVar.b()) {
                return true;
            }
        } else if (keyCode == 82) {
            if (this.F != null) {
                return true;
            }
            b0 b0VarY3 = y(0);
            p1 p1Var = this.C;
            Context context = this.f3630v;
            if (p1Var != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) p1Var;
                actionBarOverlayLayout.k();
                Toolbar toolbar = ((z3) actionBarOverlayLayout.f638w).f5594a;
                if (toolbar.getVisibility() != 0 || (actionMenuView = toolbar.f694s) == null || !actionMenuView.K || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    z = b0VarY3.f3605m;
                    if (!z || b0VarY3.f3604l) {
                        r(b0VarY3, true);
                        zW = z;
                        if (!zW) {
                            return true;
                        }
                    } else {
                        if (!b0VarY3.f3603k) {
                            return true;
                        }
                        if (b0VarY3.f3607o) {
                            b0VarY3.f3603k = false;
                            if (!E(b0VarY3, keyEvent)) {
                                return true;
                            }
                        }
                        C(b0VarY3, keyEvent);
                    }
                } else {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.C;
                    actionBarOverlayLayout2.k();
                    if (((z3) actionBarOverlayLayout2.f638w).f5594a.q()) {
                        ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.C;
                        actionBarOverlayLayout3.k();
                        ActionMenuView actionMenuView2 = ((z3) actionBarOverlayLayout3.f638w).f5594a.f694s;
                        if (actionMenuView2 == null || (mVar = actionMenuView2.L) == null || !mVar.i()) {
                            return true;
                        }
                    } else {
                        if (this.f3614b0 || !E(b0VarY3, keyEvent)) {
                            return true;
                        }
                        ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.C;
                        actionBarOverlayLayout4.k();
                        zW = ((z3) actionBarOverlayLayout4.f638w).f5594a.w();
                        if (!zW) {
                            return true;
                        }
                    }
                }
            } else {
                z = b0VarY3.f3605m;
                if (z) {
                }
                r(b0VarY3, true);
                zW = z;
                if (!zW) {
                    return true;
                }
            }
            AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return true;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
            return true;
        }
        return false;
    }

    public final void u(int i9) {
        b0 b0VarY = y(i9);
        if (b0VarY.f3600h != null) {
            Bundle bundle = new Bundle();
            b0VarY.f3600h.t(bundle);
            if (bundle.size() > 0) {
                b0VarY.f3608p = bundle;
            }
            b0VarY.f3600h.w();
            b0VarY.f3600h.clear();
        }
        b0VarY.f3607o = true;
        b0VarY.f3606n = true;
        if ((i9 == 108 || i9 == 0) && this.C != null) {
            b0 b0VarY2 = y(0);
            b0VarY2.f3603k = false;
            E(b0VarY2, null);
        }
    }

    public final void v() {
        ViewGroup viewGroup;
        if (this.K) {
            return;
        }
        int[] iArr = c.a.f2362j;
        Context context = this.f3630v;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        int i9 = 0;
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            g(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            g(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            g(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            g(10);
        }
        this.T = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        w();
        this.f3631w.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i10 = 2;
        if (this.U) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(this.S ? com.nezukosamp.game.R.layout.abc_screen_simple_overlay_action_mode : com.nezukosamp.game.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.T) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.nezukosamp.game.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.R = false;
            this.Q = false;
        } else if (this.Q) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.nezukosamp.game.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new h.f(context, typedValue.resourceId) : context).inflate(com.nezukosamp.game.R.layout.abc_screen_toolbar, (ViewGroup) null);
            p1 p1Var = (p1) viewGroup.findViewById(com.nezukosamp.game.R.id.decor_content_parent);
            this.C = p1Var;
            p1Var.setWindowCallback(this.f3631w.getCallback());
            if (this.R) {
                ((ActionBarOverlayLayout) this.C).j(109);
            }
            if (this.O) {
                ((ActionBarOverlayLayout) this.C).j(2);
            }
            if (this.P) {
                ((ActionBarOverlayLayout) this.C).j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.Q + ", windowActionBarOverlay: " + this.R + ", android:windowIsFloating: " + this.T + ", windowActionModeOverlay: " + this.S + ", windowNoTitle: " + this.U + " }");
        }
        t tVar = new t(this, i9);
        WeakHashMap weakHashMap = y0.f7923a;
        r2.n0.u(viewGroup, tVar);
        if (this.C == null) {
            this.M = (TextView) viewGroup.findViewById(com.nezukosamp.game.R.id.title);
        }
        Method method = g4.f5358a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException e9) {
            e = e9;
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e10) {
            e = e10;
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.nezukosamp.game.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f3631w.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f3631w.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new t(this, i10));
        this.L = viewGroup;
        Object obj = this.f3629u;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.B;
        if (!TextUtils.isEmpty(title)) {
            p1 p1Var2 = this.C;
            if (p1Var2 != null) {
                p1Var2.setWindowTitle(title);
            } else {
                b bVar = this.z;
                if (bVar != null) {
                    bVar.n(title);
                } else {
                    TextView textView = this.M;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.L.findViewById(R.id.content);
        View decorView = this.f3631w.getDecorView();
        contentFrameLayout2.f651y.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = y0.f7923a;
        if (r2.k0.c(contentFrameLayout2)) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.K = true;
        b0 b0VarY = y(0);
        if (this.f3614b0 || b0VarY.f3600h != null) {
            return;
        }
        A(108);
    }

    public final void w() {
        if (this.f3631w == null) {
            Object obj = this.f3629u;
            if (obj instanceof Activity) {
                o(((Activity) obj).getWindow());
            }
        }
        if (this.f3631w == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final z x(Context context) {
        if (this.f3620h0 == null) {
            if (e.f3637w == null) {
                Context applicationContext = context.getApplicationContext();
                e.f3637w = new e(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f3620h0 = new x(this, e.f3637w);
        }
        return this.f3620h0;
    }

    public final b0 y(int i9) {
        b0[] b0VarArr = this.W;
        if (b0VarArr == null || b0VarArr.length <= i9) {
            b0[] b0VarArr2 = new b0[i9 + 1];
            if (b0VarArr != null) {
                System.arraycopy(b0VarArr, 0, b0VarArr2, 0, b0VarArr.length);
            }
            this.W = b0VarArr2;
            b0VarArr = b0VarArr2;
        }
        b0 b0Var = b0VarArr[i9];
        if (b0Var != null) {
            return b0Var;
        }
        b0 b0Var2 = new b0();
        b0Var2.f3593a = i9;
        b0Var2.f3606n = false;
        b0VarArr[i9] = b0Var2;
        return b0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public final void z() {
        p0 p0Var;
        b bVar;
        v();
        if (this.Q && this.z == null) {
            Object obj = this.f3629u;
            if (!(obj instanceof Activity)) {
                if (obj instanceof Dialog) {
                    p0Var = new p0((Dialog) obj);
                }
                bVar = this.z;
                if (bVar != null) {
                    bVar.l(this.f3625m0);
                }
            }
            p0Var = new p0((Activity) obj, this.R);
            this.z = p0Var;
            bVar = this.z;
            if (bVar != null) {
                bVar.l(this.f3625m0);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
