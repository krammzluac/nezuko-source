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
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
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
    public static final o.k f3609q0 = null;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final int[] f3610r0 = null;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final boolean f3611s0 = false;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final boolean f3612t0 = false;
    public h.l A;
    public CharSequence B;
    public p1 C;
    public t D;
    public t E;
    public h.c F;
    public ActionBarContextView G;
    public PopupWindow H;
    public s I;
    public i1 J;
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

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final s f3624l0;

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

    static {
        f3609q0 = new o.k();
        f3610r0 = new int[]{R.attr.windowBackground};
        f3611s0 = !"robolectric".equals(Build.FINGERPRINT);
        f3612t0 = true;
    }

    public c0(Context r8, Window r9, q r10, Object r11) {
        this.J = null;
        this.f3616d0 = -100;
        this.f3624l0 = new s(this, 0);
        this.f3630v = r8;
        this.f3633y = r10;
        this.f3629u = r11;
        if ((r11 instanceof Dialog) == false) goto L15;
    L4:
        if (r8 == null) goto L11;
        if ((r8 instanceof p) == true) goto L7;
        if ((r8 instanceof ContextWrapper) == false) goto L11;
        r8 = ((ContextWrapper) r8).getBaseContext();
        goto L4
    L7:
        p r12 = (p) r8;
    L12:
        if (r12 == null) goto L15;
        this.f3616d0 = ((c0) r12.getDelegate()).f3616d0;
    L11:
        r12 = null;
    L15:
        if (this.f3616d0 != (-100)) goto L19;
        o.k r13 = f3609q0;
        Integer r14 = (Integer) r13.getOrDefault(this.f3629u.getClass().getName(), null);
        if (r14 == null) goto L19;
        this.f3616d0 = r14.intValue();
        r13.remove(this.f3629u.getClass().getName());
    L19:
        if (r9 == null) goto L21;
        o(r9);
    L21:
        j.x.d();
    }

    public static Configuration s(Context r8, int r9, Configuration r10, boolean r11) {
        if (r9 != 1) goto L5;
        int r12 = 16;
    L11:
        Configuration r13 = new Configuration();
        r13.fontScale = 0.0f;
        if (r10 == null) goto L14;
        r13.setTo(r10);
    L14:
        r13.uiMode = r12 | (r13.uiMode & (-49));
        return r13;
    L5:
        if (r9 == 2) goto L9;
        if (r11 == false) goto L8;
        r12 = 0;
        goto L11
    L8:
        r12 = r8.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        goto L11
    L9:
        r12 = 32;
        goto L11
    }

    public final void A(int r8) {
        int r9 = 1 << r8;
        this.f3623k0 = r9 | this.f3623k0;
        if (this.f3622j0 == true) goto L6;
        View r10 = this.f3631w.getDecorView();
        WeakHashMap r11 = y0.f7923a;
        r2.h0.m(r10, this.f3624l0);
        this.f3622j0 = true;
        return;
    }

    public final int B(Context r8, int r9) {
        if (r9 == (-100)) goto L27;
        if (r9 == (-1)) goto L26;
        if (r9 == 0) goto L20;
        if (r9 == 1) goto L26;
        if (r9 == 2) goto L26;
        if (r9 != 3) goto L18;
        if (this.f3621i0 != null) goto L16;
        this.f3621i0 = new x(this, r8);
    L16:
        return d();
    L18:
        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
    L20:
        if (Build.VERSION.SDK_INT < 23) goto L25;
        if (((UiModeManager) r8.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) goto L25;
        return -1;
    L25:
        return x(r8).d();
    L26:
        return r9;
    L27:
        return -1;
    }

    public final void C(b0 r14, KeyEvent r15) {
        if (r14.f3605m == false) goto L5;
        return;
    L5:
        if (this.f3614b0 == true) goto L103;
        int r8 = r14.f3593a;
        Context r9 = this.f3630v;
        if (r8 == 0) goto L10;
    L12:
        Window.Callback r10 = this.f3631w.getCallback();
        if (r10 != null) goto L15;
    L18:
        WindowManager r11 = (WindowManager) r9.getSystemService("window");
        if (r11 != null) goto L22;
        return;
    L22:
        if (E(r14, r15) == true) goto L24;
        return;
    L24:
        a0 r16 = r14.f3597e;
        if (r16 != null) goto L27;
    L36:
        if (r16 != null) goto L53;
        z();
        b r17 = this.z;
        if (r17 == null) goto L40;
        Context r18 = r17.e();
    L41:
        if (r18 == null) goto L44;
        r9 = r18;
    L44:
        TypedValue r19 = new TypedValue();
        Resources.Theme r12 = r9.getResources().newTheme();
        r12.setTo(r9.getTheme());
        r12.resolveAttribute(com.nezukosamp.game.R.attr.actionBarPopupTheme, r19, true);
        int r13 = r19.resourceId;
        if (r13 == 0) goto L47;
        r12.applyStyle(r13, true);
    L47:
        r12.resolveAttribute(com.nezukosamp.game.R.attr.panelMenuListTheme, r19, true);
        int r110 = r19.resourceId;
        if (r110 == 0) goto L50;
    L49:
        r12.applyStyle(r110, true);
        h.f r111 = new h.f(r9, 0);
        r111.getTheme().setTo(r12);
        r14.f3602j = r111;
        TypedArray r112 = r111.obtainStyledAttributes(c.a.f2362j);
        r14.f3594b = r112.getResourceId(86, 0);
        r14.f3596d = r112.getResourceId(1, 0);
        r112.recycle();
        r14.f3597e = new a0(this, r14.f3602j);
        r14.f3595c = 81;
    L57:
        View r113 = r14.f3599g;
        if (r113 == null) goto L61;
        r14.f3598f = r113;
    L78:
        if (r14.f3598f != null) goto L81;
    L100:
        r14.f3606n = true;
        return;
    L81:
        if (r14.f3599g != null) goto L88;
        i.k r114 = r14.f3601i;
        if (r114.f5069x != null) goto L87;
        r114.f5069x = new i.j(r114);
    L87:
        if (r114.f5069x.getCount() <= 0) goto L100;
    L88:
        ViewGroup.LayoutParams r115 = r14.f3598f.getLayoutParams();
        if (r115 != null) goto L91;
        r115 = new ViewGroup.LayoutParams(-2, -2);
    L91:
        int r20 = r14.f3594b;
        r14.f3597e.setBackgroundResource(r20);
        ViewParent r21 = r14.f3598f.getParent();
        if ((r21 instanceof ViewGroup) == false) goto L94;
        ((ViewGroup) r21).removeView(r14.f3598f);
    L94:
        r14.f3597e.addView(r14.f3598f, r115);
        if (r14.f3598f.hasFocus() == true) goto L97;
        r14.f3598f.requestFocus();
    L97:
        int r22 = -2;
    L98:
        r14.f3604l = false;
        WindowManager.LayoutParams r116 = new WindowManager.LayoutParams(r22, -2, 0, 0, 1002, 8519680, -3);
        r116.gravity = r14.f3595c;
        r116.windowAnimations = r14.f3596d;
        r11.addView(r14.f3597e, r116);
        r14.f3605m = true;
        return;
    L61:
        if (r14.f3600h == null) goto L100;
        if (this.E != null) goto L66;
        this.E = new t(this, 5);
    L66:
        t r117 = this.E;
        if (r14.f3601i != null) goto L69;
        i.k r23 = new i.k(r14.f3602j);
        r14.f3601i = r23;
        r23.f5068w = r117;
        i.o r118 = r14.f3600h;
        r118.b(r23, r118.f5077a);
    L69:
        i.k r119 = r14.f3601i;
        a0 r24 = r14.f3597e;
        if (r119.f5067v != null) goto L75;
        r119.f5067v = (ExpandedMenuView) r119.f5065t.inflate(com.nezukosamp.game.R.layout.abc_expanded_menu_layout, r24, false);
        if (r119.f5069x != null) goto L74;
        r119.f5069x = new i.j(r119);
    L74:
        r119.f5067v.setAdapter(r119.f5069x);
        r119.f5067v.setOnItemClickListener(r119);
    L75:
        ExpandedMenuView r120 = r119.f5067v;
        r14.f3598f = r120;
        if (r120 == null) goto L100;
    L50:
        r110 = com.nezukosamp.game.R.style.Theme_AppCompat_CompactMenu;
        goto L49
    L40:
        r18 = null;
        goto L41
    L53:
        if (r14.f3606n == false) goto L57;
        if (r16.getChildCount() <= 0) goto L57;
        r14.f3597e.removeAllViews();
        goto L57
    L27:
        if (r14.f3606n == true) goto L36;
        View r121 = r14.f3599g;
        if (r121 == null) goto L97;
        ViewGroup.LayoutParams r122 = r121.getLayoutParams();
        if (r122 == null) goto L97;
        if (r122.width != (-1)) goto L97;
        r22 = -1;
        goto L98
    L15:
        if (r10.onMenuOpened(r8, r14.f3600h) == true) goto L18;
        r(r14, true);
        return;
    L10:
        if ((r9.getResources().getConfiguration().screenLayout & 15) != 4) goto L12;
        return;
    }

    public final boolean D(b0 r8, int r9, KeyEvent r10) {
        if (r10.isSystem() == false) goto L6;
        return false;
    L6:
        if (r8.f3603k == false) goto L8;
    L9:
        i.o r11 = r8.f3600h;
        if (r11 != null) goto L12;
        return false;
    L12:
        return r11.performShortcut(r9, r10, 1);
    L8:
        if (E(r8, r10) == true) goto L9;
        return false;
    }

    public final boolean E(b0 r13, KeyEvent r14) {
        if (this.f3614b0 == false) goto L6;
        return false;
    L6:
        if (r13.f3603k == false) goto L8;
        return true;
    L8:
        b0 r8 = this.X;
        if (r8 == null) goto L12;
        if (r8 == r13) goto L12;
        r(r8, false);
    L12:
        Window.Callback r9 = this.f3631w.getCallback();
        int r10 = r13.f3593a;
        if (r9 == null) goto L16;
        r13.f3599g = r9.onCreatePanelView(r10);
    L16:
        if (r10 == 0) goto L20;
        if (r10 == 108) goto L20;
        boolean r11 = false;
    L21:
        if (r11 == false) goto L26;
        p1 r12 = this.C;
        if (r12 == null) goto L26;
        ActionBarOverlayLayout r15 = (ActionBarOverlayLayout) r12;
        r15.k();
        ((z3) r15.f638w).f5605l = true;
    L26:
        if (r13.f3599g != null) goto L102;
        if (r11 == true) goto L29;
    L30:
        i.o r16 = r13.f3600h;
        if (r16 != null) goto L33;
    L34:
        if (r16 != null) goto L62;
        Context r17 = this.f3630v;
        if (r10 == 0) goto L39;
        if (r10 == 108) goto L39;
    L51:
        i.o r18 = new i.o(r17);
        r18.f5081e = this;
        i.o r19 = r13.f3600h;
        if (r18 == r19) goto L60;
        if (r19 == null) goto L56;
        r19.r(r13.f3601i);
    L56:
        r13.f3600h = r18;
        i.k r20 = r13.f3601i;
        if (r20 == null) goto L60;
        r18.b(r20, r18.f5077a);
    L60:
        if (r13.f3600h != null) goto L62;
        return false;
    L39:
        if (this.C == null) goto L51;
        TypedValue r21 = new TypedValue();
        Resources.Theme r22 = r17.getTheme();
        r22.resolveAttribute(com.nezukosamp.game.R.attr.actionBarTheme, r21, true);
        if (r21.resourceId == 0) goto L43;
        Resources.Theme r23 = r17.getResources().newTheme();
        r23.setTo(r22);
        r23.applyStyle(r21.resourceId, true);
        r23.resolveAttribute(com.nezukosamp.game.R.attr.actionBarWidgetTheme, r21, true);
    L45:
        if (r21.resourceId == 0) goto L49;
        if (r23 != null) goto L48;
        r23 = r17.getResources().newTheme();
        r23.setTo(r22);
    L48:
        r23.applyStyle(r21.resourceId, true);
    L49:
        if (r23 == null) goto L51;
        h.f r24 = new h.f(r17, 0);
        r24.getTheme().setTo(r23);
        r17 = r24;
        goto L51
    L43:
        r22.resolveAttribute(com.nezukosamp.game.R.attr.actionBarWidgetTheme, r21, true);
        r23 = null;
    L62:
        if (r11 == false) goto L69;
        p1 r25 = this.C;
        if (r25 == null) goto L69;
        if (this.D != null) goto L68;
        this.D = new t(this, 4);
    L68:
        ((ActionBarOverlayLayout) r25).l(r13.f3600h, this.D);
    L69:
        r13.f3600h.w();
        if (r9.onCreatePanelMenu(r10, r13.f3600h) == true) goto L82;
        i.o r110 = r13.f3600h;
        if (r110 == null) goto L77;
        if (r110 == null) goto L76;
        r110.r(r13.f3601i);
    L76:
        r13.f3600h = null;
    L77:
        if (r11 == false) goto L81;
        p1 r111 = this.C;
        if (r111 == null) goto L81;
        ((ActionBarOverlayLayout) r111).l(null, this.D);
    L81:
        return false;
    L82:
        r13.f3607o = false;
    L83:
        r13.f3600h.w();
        Bundle r26 = r13.f3608p;
        if (r26 == null) goto L87;
        r13.f3600h.s(r26);
        r13.f3608p = null;
    L87:
        if (r9.onPreparePanel(0, r13.f3599g, r13.f3600h) == true) goto L94;
        if (r11 == false) goto L92;
        p1 r112 = this.C;
        if (r112 == null) goto L92;
        ((ActionBarOverlayLayout) r112).l(null, this.D);
    L92:
        r13.f3600h.v();
        return false;
    L94:
        if (r14 == null) goto L96;
        int r113 = r14.getDeviceId();
    L98:
        if (KeyCharacterMap.load(r113).getKeyboardType() == 1) goto L100;
        boolean r114 = true;
    L101:
        r13.f3600h.setQwertyMode(r114);
        r13.f3600h.v();
        goto L102
    L100:
        r114 = false;
        goto L101
    L96:
        r113 = -1;
        goto L98
    L33:
        if (r13.f3607o == false) goto L83;
    L29:
        if ((this.z instanceof k0) == false) goto L30;
    L102:
        r13.f3603k = true;
        r13.f3604l = false;
        this.X = r13;
        return true;
    L20:
        r11 = true;
        goto L21
    }

    public final void F() {
        if (this.K == true) goto L6;
        return;
    L6:
        throw new AndroidRuntimeException("Window feature must be requested before adding content");
    }

    public final int G(i2 r12, Rect r13) {
        int r8 = 0;
        if (r12 == null) goto L5;
        int r9 = r12.d();
    L8:
        ActionBarContextView r10 = this.G;
        if (r10 != null) goto L11;
    L82:
        boolean r14 = false;
    L83:
        View r15 = this.N;
        if (r15 == null) goto L89;
        if (r14 == true) goto L88;
        r8 = 8;
    L88:
        r15.setVisibility(r8);
    L89:
        return r9;
    L11:
        if ((r10.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L82;
        ViewGroup.MarginLayoutParams r11 = (ViewGroup.MarginLayoutParams) getLayoutParams();
        boolean r16 = true;
        if (isShown() == false) goto L77;
        if (this.f3626n0 != null) goto L17;
        this.f3626n0 = new Rect();
        this.f3627o0 = new Rect();
    L17:
        Rect r17 = this.f3626n0;
        Rect r18 = this.f3627o0;
        if (r12 != null) goto L20;
        r17.set(r13);
    L21:
        ViewGroup r19 = this.L;
        Method r110 = g4.f5358a;
        if (r110 != null) goto L90;
    L28:
        int r111 = r17.top;
        int r112 = r17.left;
        int r20 = r17.right;
        i2 r21 = y0.h(this.L);
        if (r21 != null) goto L31;
        int r22 = 0;
    L32:
        if (r21 != null) goto L34;
        int r23 = 0;
    L36:
        if (r11.topMargin == r111) goto L38;
    L43:
        r11.topMargin = r111;
        r11.leftMargin = r112;
        r11.rightMargin = r20;
        boolean r113 = true;
    L44:
        Context r24 = this.f3630v;
        if (r111 > 0) goto L47;
    L49:
        View r114 = this.N;
        if (r114 == null) goto L58;
        ViewGroup.MarginLayoutParams r115 = (ViewGroup.MarginLayoutParams) r114.getLayoutParams();
        int r25 = r115.height;
        int r26 = r11.topMargin;
        if (r25 == r26) goto L54;
    L57:
        r115.height = r26;
        r115.leftMargin = r22;
        r115.rightMargin = r23;
        this.N.setLayoutParams(r115);
        goto L58
    L54:
        if (r115.leftMargin != r22) goto L57;
        if (r115.rightMargin != r23) goto L57;
    L58:
        View r116 = this.N;
        if (r116 != null) goto L62;
        r16 = false;
    L62:
        if (r16 == false) goto L72;
        if (r116.getVisibility() == 0) goto L72;
        View r117 = this.N;
        if ((r2.h0.g(r117) & 8192) == 0) goto L69;
        int r27 = com.nezukosamp.game.R.color.abc_decor_view_status_guard_light;
    L70:
        r117.setBackgroundColor(i2.h.b(r24, r27));
        goto L72
    L69:
        r27 = com.nezukosamp.game.R.color.abc_decor_view_status_guard;
    L72:
        if (this.S == true) goto L75;
        if (r16 == false) goto L75;
        r9 = 0;
    L75:
        r14 = r16;
        r16 = r113;
    L80:
        if (r16 == false) goto L83;
        setLayoutParams(r11);
        goto L83
    L47:
        if (this.N != null) goto L49;
        View r118 = new View(r24);
        this.N = r118;
        r118.setVisibility(8);
        FrameLayout.LayoutParams r119 = new FrameLayout.LayoutParams(-1, r11.topMargin, 51);
        r119.leftMargin = r22;
        r119.rightMargin = r23;
        this.L.addView(this.N, -1, r119);
        goto L58
    L38:
        if (r11.leftMargin != r112) goto L43;
        if (r11.rightMargin != r20) goto L43;
        r113 = false;
        goto L44
    L34:
        r23 = r21.c();
        goto L36
    L31:
        r22 = r21.b();
        goto L32
    L90:
        r110.invoke(r19, new Object[]{r17, r18});     // Catch: Exception -> L26
    L26:
        e = move-exception;
        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
        goto L28
    L20:
        r17.set(r12.b(), r12.d(), r12.c(), r12.a());
        goto L21
    L77:
        if (r11.topMargin == 0) goto L79;
        r11.topMargin = 0;
        r14 = false;
        goto L80
    L79:
        r14 = false;
        r16 = false;
        goto L80
    L5:
        if (r13 == null) goto L7;
        r9 = r13.top;
        goto L8
    L7:
        r9 = 0;
        goto L8
    }

    @Override // d.r
    public final void a() {
        LayoutInflater r8 = LayoutInflater.from(this.f3630v);
        if (r8.getFactory() != null) goto L6;
        r8.setFactory2(this);
        return;
    L6:
        if ((r8.getFactory2() instanceof c0) == true) goto L10;
        Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        return;
    }

    @Override // i.m
    public final void b(i.o r8) {
        p1 r9 = this.C;
        if (r9 == null) goto L45;
        ActionBarOverlayLayout r10 = (ActionBarOverlayLayout) r9;
        r10.k();
        Toolbar r11 = ((z3) r10.f638w).f5594a;
        if (r11.getVisibility() != 0) goto L45;
        ActionMenuView r12 = r11.f694s;
        if (r12 == null) goto L45;
        if (r12.K == false) goto L45;
        if (ViewConfiguration.get(this.f3630v).hasPermanentMenuKey() == false) goto L20;
        ActionBarOverlayLayout r13 = (ActionBarOverlayLayout) this.C;
        r13.k();
        ActionMenuView r14 = ((z3) r13.f638w).f5594a.f694s;
        if (r14 == null) goto L45;
        j.m r15 = r14.L;
        if (r15 == null) goto L45;
        if (r15.M != null) goto L20;
        if (r15.k() == false) goto L45;
    L20:
        Window.Callback r16 = this.f3631w.getCallback();
        ActionBarOverlayLayout r17 = (ActionBarOverlayLayout) this.C;
        r17.k();
        if (((z3) r17.f638w).f5594a.q() == false) goto L30;
        ActionBarOverlayLayout r18 = (ActionBarOverlayLayout) this.C;
        r18.k();
        ActionMenuView r19 = ((z3) r18.f638w).f5594a.f694s;
        if (r19 == null) goto L28;
        j.m r20 = r19.L;
        if (r20 == null) goto L28;
        r20.i();
    L28:
        if (this.f3614b0 == true) goto L47;
        r16.onPanelClosed(108, y(0).f3600h);
        return;
    L47:
        return;
    L30:
        if (r16 != null) goto L32;
        return;
    L32:
        if (this.f3614b0 == false) goto L34;
        return;
    L34:
        if (this.f3622j0 == true) goto L36;
    L38:
        b0 r21 = y(0);
        i.o r22 = r21.f3600h;
        if (r22 != null) goto L41;
        return;
    L41:
        if (r21.f3607o == false) goto L43;
        return;
    L43:
        if (r16.onPreparePanel(0, r21.f3599g, r22) == false) goto L53;
        r16.onMenuOpened(108, r21.f3600h);
        ActionBarOverlayLayout r23 = (ActionBarOverlayLayout) this.C;
        r23.k();
        ((z3) r23.f638w).f5594a.w();
        return;
    L53:
        return;
    L36:
        if ((1 & this.f3623k0) == 0) goto L38;
        View r24 = this.f3631w.getDecorView();
        s r25 = this.f3624l0;
        r24.removeCallbacks(r25);
        r25.run();
    L45:
        b0 r26 = y(0);
        r26.f3606n = true;
        r(r26, false);
        C(r26, null);
    }

    @Override // d.r
    public final void c() {
        if (this.z == null) goto L9;
        z();
        if (f() == true) goto L10;
        A(0);
        return;
    L10:
        return;
    }

    @Override // d.r
    public final void d() {
        this.Z = true;
        n(false);
        w();
        Object r8 = this.f3629u;
        if ((r8 instanceof Activity) == true) goto L26;
    L24:
        this.f3615c0 = new Configuration(this.f3630v.getResources().getConfiguration());
        this.f3613a0 = true;
        return;
    L26:
        Activity r9 = (Activity) r8;     // Catch: IllegalArgumentException -> L10
        String r10 = q4.a.V(r9, r9.getComponentName());     // Catch: PackageManager.NameNotFoundException -> L7 IllegalArgumentException -> L10
    L11:
        if (r10 == null) goto L16;
        b r11 = this.z;
        if (r11 != null) goto L15;
        this.f3625m0 = true;
        goto L16
    L15:
        r11.l(true);
    L16:
        Object r12 = r.f3767t;
        monitor-enter(r12);
        r.f(this);     // Catch: Throwable -> L21
        r.f3766s.add(new WeakReference(this));     // Catch: Throwable -> L21
        monitor-exit(r12);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L7:
        e = move-exception;
        throw new IllegalArgumentException(e);     // Catch: IllegalArgumentException -> L10
    L10:
        r10 = null;
        goto L11
    }

    @Override // d.r
    public final void e() {
        if ((this.f3629u instanceof Activity) == false) goto L13;
        Object r8 = r.f3767t;
        monitor-enter(r8);
        r.f(this);     // Catch: Throwable -> L9
        monitor-exit(r8);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L13:
        if (this.f3622j0 == false) goto L15;
        this.f3631w.getDecorView().removeCallbacks(this.f3624l0);
    L15:
        this.f3614b0 = true;
        if (this.f3616d0 == (-100)) goto L22;
        Object r9 = this.f3629u;
        if ((r9 instanceof Activity) == false) goto L22;
        if (((Activity) r9).isChangingConfigurations() == false) goto L22;
        f3609q0.put(this.f3629u.getClass().getName(), Integer.valueOf(this.f3616d0));
    L23:
        b r10 = this.z;
        if (r10 == null) goto L26;
        r10.h();
    L26:
        x r11 = this.f3620h0;
        if (r11 == null) goto L29;
        r11.a();
    L29:
        x r12 = this.f3621i0;
        if (r12 == null) goto L35;
        r12.a();
        return;
    L35:
        return;
    L22:
        f3609q0.remove(this.f3629u.getClass().getName());
        goto L23
    }

    @Override // d.r
    public final boolean g(int r8) {
        if (r8 != 8) goto L6;
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
        r8 = 108;
    L9:
        if (this.U == false) goto L13;
        if (r8 != 108) goto L13;
        return false;
    L13:
        if (this.Q == false) goto L16;
        if (r8 != 1) goto L16;
        this.Q = false;
    L16:
        if (r8 != 1) goto L18;
        F();
        this.U = true;
        return true;
    L18:
        if (r8 != 2) goto L20;
        F();
        this.O = true;
        return true;
    L20:
        if (r8 != 5) goto L22;
        F();
        this.P = true;
        return true;
    L22:
        if (r8 == 10) goto L31;
        if (r8 == 108) goto L29;
        if (r8 != 109) goto L26;
        F();
        this.R = true;
        return true;
    L26:
        return this.f3631w.requestFeature(r8);
    L29:
        F();
        this.Q = true;
        return true;
    L31:
        F();
        this.S = true;
        return true;
    L6:
        if (r8 != 9) goto L9;
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        r8 = 109;
        goto L9
    }

    @Override // d.r
    public final void h(int r8) {
        v();
        ViewGroup r9 = (ViewGroup) this.L.findViewById(R.id.content);
        r9.removeAllViews();
        LayoutInflater.from(this.f3630v).inflate(r8, r9);
        a(this.f3631w.getCallback());
    }

    @Override // d.r
    public final void i(View r8) {
        v();
        ViewGroup r9 = (ViewGroup) this.L.findViewById(R.id.content);
        r9.removeAllViews();
        r9.addView(r8);
        a(this.f3631w.getCallback());
    }

    @Override // d.r
    public final void j(View r8, ViewGroup.LayoutParams r9) {
        v();
        ViewGroup r10 = (ViewGroup) this.L.findViewById(R.id.content);
        r10.removeAllViews();
        r10.addView(r8, r9);
        a(this.f3631w.getCallback());
    }

    @Override // d.r
    public final void k(CharSequence r8) {
        this.B = r8;
        p1 r9 = this.C;
        if (r9 == null) goto L5;
        r9.setWindowTitle(r8);
        return;
    L5:
        b r10 = this.z;
        if (r10 == null) goto L8;
        r10.n(r8);
        return;
    L8:
        TextView r11 = this.M;
        if (r11 == null) goto L14;
        r11.setText(r8);
        return;
    }

    @Override // d.r
    public final h.c l(h.b r9) {
        if (r9 == null) goto L81;
        h.c r8 = this.F;
        if (r8 == null) goto L6;
        r8.a();
    L6:
        v r10 = new v(this, r9);
        z();
        b r11 = this.z;
        q r12 = this.f3633y;
        if (r11 == null) goto L13;
        h.c r13 = r11.o(r10);
        this.F = r13;
        if (r13 == null) goto L13;
        if (r12 == null) goto L13;
        r12.onSupportActionModeStarted(r13);
    L13:
        if (this.F != null) goto L79;
        i1 r14 = this.J;
        if (r14 == null) goto L17;
        r14.b();
    L17:
        h.c r15 = this.F;
        if (r15 == null) goto L21;
        r15.a();
    L21:
        if (r12 != null) goto L23;
    L27:
        h.c r16 = null;
    L28:
        if (r16 == null) goto L30;
        this.F = r16;
    L73:
        h.c r17 = this.F;
        if (r17 == null) goto L77;
        if (r12 == null) goto L77;
        r12.onSupportActionModeStarted(r17);
    L77:
        this.F = this.F;
        goto L79
    L30:
        int r18 = 1;
        if (this.G != null) goto L49;
        boolean r19 = this.T;
        Context r20 = this.f3630v;
        if (r19 == false) goto L38;
        TypedValue r21 = new TypedValue();
        Resources.Theme r22 = r20.getTheme();
        r22.resolveAttribute(com.nezukosamp.game.R.attr.actionBarTheme, r21, true);
        if (r21.resourceId == 0) goto L37;
        Resources.Theme r23 = r20.getResources().newTheme();
        r23.setTo(r22);
        r23.applyStyle(r21.resourceId, true);
        h.f r24 = new h.f(r20, 0);
        r24.getTheme().setTo(r23);
        r20 = r24;
    L37:
        this.G = new ActionBarContextView(r20, null);
        PopupWindow r25 = new PopupWindow(r20, null, com.nezukosamp.game.R.attr.actionModePopupWindowStyle);
        this.H = r25;
        i8.l.E(r25, 2);
        this.H.setContentView(this.G);
        this.H.setWidth(-1);
        r20.getTheme().resolveAttribute(com.nezukosamp.game.R.attr.actionBarSize, r21, true);
        setContentHeight(TypedValue.complexToDimensionPixelSize(r21.data, r20.getResources().getDisplayMetrics()));
        this.H.setHeight(-2);
        this.I = new s(this, r18);
        goto L49
    L38:
        ViewStubCompat r26 = (ViewStubCompat) this.L.findViewById(com.nezukosamp.game.R.id.action_mode_bar_stub);
        if (r26 == null) goto L49;
        z();
        b r27 = this.z;
        if (r27 == null) goto L43;
        Context r28 = r27.e();
    L44:
        if (r28 == null) goto L47;
        r20 = r28;
    L47:
        r26.setLayoutInflater(LayoutInflater.from(r20));
        this.G = (ActionBarContextView) r26.a();
        goto L49
    L43:
        r28 = null;
    L49:
        if (this.G == null) goto L73;
        i1 r29 = this.J;
        if (r29 == null) goto L53;
        r29.b();
    L53:
        e();
        Context r30 = getContext();
        ActionBarContextView r31 = this.G;
        h.g r32 = new h.g();
        r32.f4727u = r30;
        r32.f4728v = r31;
        r32.f4729w = r10;
        i.o r33 = new i.o(r31.getContext());
        r33.f5088l = 1;
        r32.z = r33;
        r33.f5081e = r32;
        if (r10.f3774a.d(r32, r33) == false) goto L72;
        r32.h();
        c(r32);
        this.F = r32;
        if (this.K == false) goto L62;
        ViewGroup r34 = this.L;
        if (r34 == null) goto L62;
        WeakHashMap r35 = y0.f7923a;
        if (r2.k0.c(r34) == false) goto L62;
        boolean r36 = true;
    L64:
        if (r36 == false) goto L66;
        setAlpha(0.0f);
        i1 r37 = y0.a(this.G);
        r37.a(1.0f);
        this.J = r37;
        r37.d(new u(r18, this));
    L70:
        if (this.H == null) goto L73;
        this.f3631w.getDecorView().post(this.I);
        goto L73
    L66:
        setAlpha(1.0f);
        setVisibility(0);
        if ((getParent() instanceof View) == false) goto L70;
        View r38 = (View) getParent();
        WeakHashMap r39 = y0.f7923a;
        r2.l0.c(r38);
    L62:
        r36 = false;
        goto L64
    L72:
        this.F = null;
        goto L73
    L23:
        if (this.f3614b0 == true) goto L27;
        r16 = r12.onWindowStartingSupportActionMode(r10);     // Catch: AbstractMethodError -> L26
    L79:
        return this.F;
    L81:
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    @Override // i.m
    public final boolean m(i.o r8, MenuItem r9) {
        Window.Callback r10 = this.f3631w.getCallback();
        if (r10 != null) goto L5;
    L22:
        return false;
    L5:
        if (this.f3614b0 == true) goto L22;
        i.o r11 = r8.k();
        b0[] r12 = this.W;
        if (r12 == null) goto L9;
        int r13 = r12.length;
    L10:
        int r14 = 0;
    L11:
        if (r14 >= r13) goto L18;
        b0 r15 = r12[r14];
        if (r15 == null) goto L17;
        if (r15.f3600h != r11) goto L17;
    L19:
        if (r15 == null) goto L22;
        return r10.onMenuItemSelected(r15.f3593a, r9);
    L17:
        r14 = r14 + 1;
        goto L11
    L18:
        r15 = null;
        goto L19
    L9:
        r13 = 0;
        goto L10
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean n(boolean r17) {
        boolean r8 = false;
        if (this.f3614b0 == false) goto L5;
        return false;
    L5:
        int r9 = this.f3616d0;
        int r10 = -100;
        if (r9 == (-100)) goto L8;
        r10 = r9;
    L8:
        Context r11 = this.f3630v;
        int r12 = B(r11, r10);
        Object r13 = null;
        Configuration r14 = s(r11, r12, null, false);
        boolean r15 = this.f3619g0;
        boolean r16 = true;
        Object r18 = this.f3629u;
        if (r15 == false) goto L11;
    L32:
        this.f3619g0 = true;
        boolean r19 = this.f3618f0;
    L33:
        Configuration r20 = this.f3615c0;
        if (r20 != null) goto L36;
        r20 = r11.getResources().getConfiguration();
    L36:
        int r21 = r20.uiMode & 48;
        int r22 = r14.uiMode & 48;
        if (r21 == r22) goto L55;
        if (r17 == false) goto L55;
        if (r19 == true) goto L55;
        if (this.Z == false) goto L55;
        if (f3611s0 == true) goto L47;
        if (this.f3613a0 == false) goto L55;
    L47:
        if ((r18 instanceof Activity) == false) goto L55;
        Activity r110 = (Activity) r18;
        if (r110.isChild() == true) goto L55;
        int r23 = h2.g.f4794b;
        if (Build.VERSION.SDK_INT < 28) goto L53;
        r110.recreate();
    L54:
        r8 = true;
        goto L55
    L53:
        new Handler(r110.getMainLooper()).post(new androidx.activity.b(9, r110));
    L55:
        if (r8 == true) goto L146;
        if (r21 == r22) goto L146;
        Resources r24 = r11.getResources();
        Configuration r111 = new Configuration(r24.getConfiguration());
        r111.uiMode = (r24.getConfiguration().uiMode & (-49)) | r22;
        r24.updateConfiguration(r111, null);
        int r25 = Build.VERSION.SDK_INT;
        if (r25 >= 26) goto L128;
        if (r25 >= 28) goto L128;
        if (r25 < 24) goto L95;
        if (q4.a.f7442j == false) goto L180;
    L70:
        Field r26 = q4.a.f7441i;
        if (r26 == null) goto L128;
        Object r27 = r26.get(r24);     // Catch: IllegalAccessException -> L75
    L77:
        if (r27 == null) goto L128;
        if (q4.a.f7436d == false) goto L178;
    L86:
        Field r28 = q4.a.f7435c;
        if (r28 != null) goto L176;
    L92:
        if (r13 == null) goto L128;
        q4.a.P(r13);
        goto L128
    L176:
        r13 = r28.get(r27);     // Catch: IllegalAccessException -> L90
    L90:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e);
        goto L92
    L178:
        Field r29 = r27.getClass().getDeclaredField("mDrawableCache");     // Catch: NoSuchFieldException -> L83
        q4.a.f7435c = r29;     // Catch: NoSuchFieldException -> L83
        r29.setAccessible(true);     // Catch: NoSuchFieldException -> L83
    L85:
        q4.a.f7436d = true;
    L83:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e);
    L75:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e);
        r27 = null;
        goto L77
    L180:
        Field r30 = Resources.class.getDeclaredField("mResourcesImpl");     // Catch: NoSuchFieldException -> L67
        q4.a.f7441i = r30;     // Catch: NoSuchFieldException -> L67
        r30.setAccessible(true);     // Catch: NoSuchFieldException -> L67
    L69:
        q4.a.f7442j = true;
    L67:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
        goto L69
    L95:
        if (r25 < 23) goto L114;
        if (q4.a.f7436d == false) goto L182;
    L103:
        Field r31 = q4.a.f7435c;
        if (r31 != null) goto L174;
    L109:
        Object r32 = null;
    L110:
        if (r32 == null) goto L128;
        q4.a.P(r32);
        goto L128
    L174:
        r32 = r31.get(r24);     // Catch: IllegalAccessException -> L107
    L107:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e);
        goto L109
    L182:
        Field r33 = Resources.class.getDeclaredField("mDrawableCache");     // Catch: NoSuchFieldException -> L100
        q4.a.f7435c = r33;     // Catch: NoSuchFieldException -> L100
        r33.setAccessible(true);     // Catch: NoSuchFieldException -> L100
    L102:
        q4.a.f7436d = true;
    L100:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
        goto L102
    L114:
        if (q4.a.f7436d == false) goto L172;
    L120:
        Field r34 = q4.a.f7435c;
        if (r34 == null) goto L128;
        Map r35 = (Map) r34.get(r24);     // Catch: IllegalAccessException -> L124
    L126:
        if (r35 == null) goto L128;
        r35.clear();
    L124:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e);
        r35 = null;
        goto L126
    L172:
        Field r36 = Resources.class.getDeclaredField("mDrawableCache");     // Catch: NoSuchFieldException -> L117
        q4.a.f7435c = r36;     // Catch: NoSuchFieldException -> L117
        r36.setAccessible(true);     // Catch: NoSuchFieldException -> L117
    L119:
        q4.a.f7436d = true;
    L117:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
    L128:
        int r37 = this.f3617e0;
        if (r37 == 0) goto L133;
        r11.setTheme(r37);
        if (Build.VERSION.SDK_INT < 23) goto L133;
        r11.getTheme().applyStyle(this.f3617e0, true);
    L133:
        if (r19 == true) goto L135;
    L147:
        if (r16 == true) goto L149;
    L151:
        if (r10 != 0) goto L153;
        x(r11).g();
    L157:
        if (r10 == 3) goto L159;
        x r38 = this.f3621i0;
        if (r38 == null) goto L165;
        r38.a();
    L165:
        return r16;
    L159:
        if (this.f3621i0 != null) goto L161;
        this.f3621i0 = new x(this, r11);
    L161:
        g();
        goto L165
    L153:
        x r39 = this.f3620h0;
        if (r39 == null) goto L157;
        r39.a();
        goto L157
    L149:
        if ((r18 instanceof p) == false) goto L151;
        ((p) r18).onNightModeChanged(r12);
        goto L151
    L135:
        if ((r18 instanceof Activity) == false) goto L147;
        Activity r40 = (Activity) r18;
        if ((r40 instanceof androidx.lifecycle.v) == false) goto L142;
        if (((androidx.lifecycle.x) ((androidx.lifecycle.v) r40).getLifecycle()).f1608c.compareTo(androidx.lifecycle.o.f1575u) < 0) goto L147;
    L140:
        r40.onConfigurationChanged(r111);
        goto L147
    L142:
        if (this.f3613a0 == false) goto L147;
        if (this.f3614b0 == true) goto L147;
    L146:
        r16 = r8;
        goto L147
    L11:
        if ((r18 instanceof Activity) == false) goto L32;
        PackageManager r41 = r11.getPackageManager();
        if (r41 != null) goto L168;
        r19 = false;
        goto L33
    L168:
        int r112 = Build.VERSION.SDK_INT;     // Catch: PackageManager.NameNotFoundException -> L26
        if (r112 < 29) goto L18;
        int r113 = 269221888;
    L21:
        ActivityInfo r42 = r41.getActivityInfo(new ComponentName(r11, r18.getClass()), r113);     // Catch: PackageManager.NameNotFoundException -> L26
        if (r42 != null) goto L24;
    L28:
        boolean r43 = false;
    L29:
        this.f3618f0 = r43;     // Catch: PackageManager.NameNotFoundException -> L26
        goto L32
    L24:
        if ((r42.configChanges & 512) == 0) goto L28;
        r43 = true;
        goto L29
    L18:
        if (r112 < 24) goto L20;
        r113 = 786432;
        goto L21
    L20:
        r113 = 0;
    L26:
        e = move-exception;
        Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
        this.f3618f0 = false;
        goto L32
    }

    public final void o(Window r8) {
        if (this.f3631w != null) goto L25;
        Window.Callback r9 = r8.getCallback();
        if ((r9 instanceof w) == true) goto L23;
        w r10 = new w(this, r9);
        this.f3632x = r10;
        r8.setCallback(r10);
        int[] r11 = f3610r0;
        Context r12 = this.f3630v;
        Drawable r13 = null;
        TypedArray r14 = r12.obtainStyledAttributes(null, r11);
        if (r14.hasValue(0) == false) goto L18;
        int r15 = r14.getResourceId(0, 0);
        if (r15 == 0) goto L18;
        j.x r16 = j.x.a();
        monitor-enter(r16);
        Drawable r17 = r16.f5562a.g(r12, r15, true);     // Catch: Throwable -> L15
        monitor-exit(r16);
        r13 = r17;
    L15:
        th = move-exception;
        throw th;
    L18:
        if (r13 == null) goto L20;
        r8.setBackgroundDrawable(r13);
    L20:
        r14.recycle();
        this.f3631w = r8;
        return;
    L23:
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    L25:
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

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
    public final View onCreateView(View r9, String r10, Context r11, AttributeSet r12) {
        if (this.f3628p0 != null) goto L12;
        int[] r13 = c.a.f2362j;
        Context r8 = this.f3630v;
        String r14 = r8.obtainStyledAttributes(r13).getString(116);
        if (r14 != null) goto L146;
        f0 r15 = new f0();
    L7:
        this.f3628p0 = r15;
        goto L12
    L146:
        this.f3628p0 = (f0) r8.getClassLoader().loadClass(r14).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + r14 + ". Falling back to default.", th);
        r15 = new f0();
    L12:
        f0 r16 = this.f3628p0;
        int r17 = e4.f5348a;
        r16.getClass();
        TypedArray r18 = r11.obtainStyledAttributes(r12, c.a.z, 0, 0);
        byte r19 = 4;
        int r20 = r18.getResourceId(4, 0);
        if (r20 == 0) goto L15;
        Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
    L15:
        r18.recycle();
        if (r20 != 0) goto L18;
    L22:
        Context r21 = r11;
    L23:
        r10.getClass();
        switch(r10.hashCode()) {
            case -1946472170: goto L78;
            case -1455429095: goto L74;
            case -1346021293: goto L70;
            case -938935918: goto L66;
            case -937446323: goto L63;
            case -658531749: goto L59;
            case -339785223: goto L55;
            case 776382189: goto L51;
            case 799298502: goto L47;
            case 1125864064: goto L43;
            case 1413872058: goto L39;
            case 1601505219: goto L35;
            case 1666676343: goto L31;
            case 2001146706: goto L27;
            default: goto L25;
        };
    L25:
        r19 = -1;
    L81:
        View r22 = null;
        switch(r19) {
            case 0: goto L98;
            case 1: goto L97;
            case 2: goto L96;
            case 3: goto L95;
            case 4: goto L94;
            case 5: goto L93;
            case 6: goto L92;
            case 7: goto L91;
            case 8: goto L90;
            case 9: goto L89;
            case 10: goto L88;
            case 11: goto L87;
            case 12: goto L86;
            case 13: goto L84;
            default: goto L83;
        };
    L83:
        View r23 = null;
    L99:
        if (r23 != null) goto L122;
        if (r11 == r21) goto L122;
        Object[] r110 = r16.f3657a;
        if (r10.equals("view") == false) goto L148;
        r10 = r12.getAttributeValue(null, "class");
    L148:
        r110[0] = r21;     // Catch: Throwable -> L113 Exception -> L120
        r110[1] = r12;     // Catch: Throwable -> L113 Exception -> L120
        if ((-1) != r10.indexOf(46)) goto L116;
        int r24 = 0;
    L107:
        String[] r25 = f0.f3655g;     // Catch: Throwable -> L113 Exception -> L120
        if (r24 >= 3) goto L115;
        View r26 = r16.f(r21, r10, r25[r24]);     // Catch: Throwable -> L113 Exception -> L120
        if (r26 != null) goto L111;
        r24 = r24 + 1;
        goto L107
    L111:
        r110[0] = null;
        r110[1] = null;
        r22 = r26;
    L121:
        r23 = r22;
        goto L122
    L115:
        r110[0] = null;
        r110[1] = null;
        goto L121
    L116:
        View r27 = r16.f(r21, r10, null);     // Catch: Throwable -> L113 Exception -> L120
        r110[0] = null;
        r110[1] = null;
        r22 = r27;
    L120:
        r110[0] = null;
        r110[1] = null;
    L113:
        th = move-exception;
        r110[0] = null;
        r110[1] = null;
        throw th;
    L122:
        if (r23 == null) goto L145;
        Context r28 = r23.getContext();
        if ((r28 instanceof ContextWrapper) == false) goto L133;
        WeakHashMap r111 = y0.f7923a;
        if (r2.g0.a(r23) == false) goto L133;
        TypedArray r29 = r28.obtainStyledAttributes(r12, f0.f3651c);
        String r112 = r29.getString(0);
        if (r112 == null) goto L131;
        r23.setOnClickListener(new e0(r23, r112));
    L131:
        r29.recycle();
    L133:
        if (Build.VERSION.SDK_INT > 28) goto L145;
        TypedArray r30 = r21.obtainStyledAttributes(r12, f0.f3652d);
        if (r30.hasValue(0) == false) goto L138;
        boolean r113 = r30.getBoolean(0, false);
        WeakHashMap r114 = y0.f7923a;
        new r2.d0(com.nezukosamp.game.R.id.tag_accessibility_heading, 3).b(r23, Boolean.valueOf(r113));
    L138:
        r30.recycle();
        TypedArray r31 = r21.obtainStyledAttributes(r12, f0.f3653e);
        if (r31.hasValue(0) == false) goto L141;
        y0.q(r23, r31.getString(0));
    L141:
        r31.recycle();
        TypedArray r32 = r21.obtainStyledAttributes(r12, f0.f3654f);
        if (r32.hasValue(0) == false) goto L144;
        boolean r115 = r32.getBoolean(0, false);
        WeakHashMap r116 = y0.f7923a;
        new r2.d0(com.nezukosamp.game.R.id.tag_screen_reader_focusable, 0).b(r23, Boolean.valueOf(r115));
    L144:
        r32.recycle();
    L145:
        return r23;
    L84:
        TextView r33 = r16.b(r21, r12);
    L85:
        r16.g(r33, r10);
        r23 = r33;
        goto L99
    L86:
        r23 = new j.y(r21, r12);
        goto L99
    L87:
        r33 = r16.c(r21, r12);
        goto L85
    L88:
        r33 = r16.a(r21, r12);
        goto L85
    L89:
        r23 = new j.c0(r21, r12, 0);
        goto L99
    L90:
        r23 = new n1(r21, r12);
        goto L99
    L91:
        r33 = r16.d(r21, r12);
        goto L85
    L92:
        r23 = new v0(r21, r12);
        goto L99
    L93:
        r23 = new j.k0(r21, r12);
        goto L99
    L94:
        r23 = new j.a0(r21, r12, com.nezukosamp.game.R.attr.imageButtonStyle);
        goto L99
    L95:
        r33 = r16.e(r21, r12);
        goto L85
    L96:
        r23 = new j.d0(r21, r12);
        goto L99
    L97:
        r23 = new j.u(r21, r12);
        goto L99
    L98:
        r23 = new j.i0(r21, r12);
        goto L99
    L27:
        if (r10.equals("Button") == false) goto L25;
        r19 = 13;
        goto L81
    L31:
        if (r10.equals("EditText") == false) goto L25;
        r19 = 12;
        goto L81
    L35:
        if (r10.equals("CheckBox") == false) goto L25;
        r19 = 11;
        goto L81
    L39:
        if (r10.equals("AutoCompleteTextView") == false) goto L25;
        r19 = 10;
        goto L81
    L43:
        if (r10.equals("ImageView") == false) goto L25;
        r19 = 9;
        goto L81
    L47:
        if (r10.equals("ToggleButton") == false) goto L25;
        r19 = 8;
        goto L81
    L51:
        if (r10.equals("RadioButton") == false) goto L25;
        r19 = 7;
        goto L81
    L55:
        if (r10.equals("Spinner") == false) goto L25;
        r19 = 6;
        goto L81
    L59:
        if (r10.equals("SeekBar") == false) goto L25;
        r19 = 5;
        goto L81
    L63:
        if (r10.equals("ImageButton") == true) goto L81;
    L66:
        if (r10.equals("TextView") == false) goto L25;
        r19 = 3;
        goto L81
    L70:
        if (r10.equals("MultiAutoCompleteTextView") == false) goto L25;
        r19 = 2;
        goto L81
    L74:
        if (r10.equals("CheckedTextView") == false) goto L25;
        r19 = 1;
        goto L81
    L78:
        if (r10.equals("RatingBar") == false) goto L25;
        r19 = 0;
        goto L81
    L18:
        if ((r11 instanceof h.f) == true) goto L20;
    L21:
        r21 = new h.f(r11, r20);
        goto L23
    L20:
        if (((h.f) r11).f4722a == r20) goto L22;
        goto L21
    }

    public final void p(int r8, b0 r9, i.o r10) {
        if (r10 != null) goto L10;
        if (r9 != null) goto L8;
        if (r8 < 0) goto L8;
        b0[] r11 = this.W;
        if (r8 >= r11.length) goto L8;
        r9 = r11[r8];
    L8:
        if (r9 == null) goto L10;
        r10 = r9.f3600h;
    L10:
        if (r9 == null) goto L15;
        if (r9.f3605m == true) goto L15;
        return;
    L15:
        if (this.f3614b0 == true) goto L22;
        w r12 = this.f3632x;
        Window.Callback r13 = this.f3631w.getCallback();
        r12.getClass();
        r12.f3780w = true;     // Catch: Throwable -> L19
        r13.onPanelClosed(r8, r10);     // Catch: Throwable -> L19
        r12.f3780w = false;
        return;
    L19:
        th = move-exception;
        r12.f3780w = false;
        throw th;
    }

    public final void q(i.o r8) {
        if (this.V == false) goto L5;
        return;
    L5:
        this.V = true;
        ActionBarOverlayLayout r9 = (ActionBarOverlayLayout) this.C;
        r9.k();
        ActionMenuView r10 = ((z3) r9.f638w).f5594a.f694s;
        if (r10 == null) goto L14;
        j.m r11 = r10.L;
        if (r11 == null) goto L14;
        r11.i();
        j.h r12 = r11.L;
        if (r12 == null) goto L14;
        if (r12.b() == false) goto L14;
        r12.f5031j.dismiss();
    L14:
        Window.Callback r13 = this.f3631w.getCallback();
        if (r13 != null) goto L17;
    L19:
        this.V = false;
        return;
    L17:
        if (this.f3614b0 == true) goto L19;
        r13.onPanelClosed(108, r8);
        goto L19
    }

    public final void r(b0 r8, boolean r9) {
        if (r9 == true) goto L4;
    L11:
        WindowManager r10 = (WindowManager) this.f3630v.getSystemService("window");
        if (r10 != null) goto L14;
    L20:
        r8.f3603k = false;
        r8.f3604l = false;
        r8.f3605m = false;
        r8.f3598f = null;
        r8.f3606n = true;
        if (this.X != r8) goto L24;
        this.X = null;
        return;
    L24:
        return;
    L14:
        if (r8.f3605m == false) goto L20;
        a0 r11 = r8.f3597e;
        if (r11 == null) goto L20;
        r10.removeView(r11);
        if (r9 == false) goto L20;
        p(r8.f3593a, r8, null);
        goto L20
    L4:
        if (r8.f3593a != 0) goto L11;
        p1 r12 = this.C;
        if (r12 == null) goto L11;
        ActionBarOverlayLayout r13 = (ActionBarOverlayLayout) r12;
        r13.k();
        if (((z3) r13.f638w).f5594a.q() == false) goto L11;
        q(r8.f3600h);
    }

    public final boolean t(KeyEvent r8) {
        Object r9 = this.f3629u;
        boolean r10 = true;
        if ((r9 instanceof r2.l) == false) goto L5;
    L6:
        View r11 = this.f3631w.getDecorView();
        if (r11 != null) goto L9;
    L12:
        if (r8.getKeyCode() != 82) goto L21;
        w r12 = this.f3632x;
        Window.Callback r13 = this.f3631w.getCallback();
        r12.getClass();
        r12.f3779v = true;     // Catch: Throwable -> L18
        boolean r14 = r13.dispatchKeyEvent(r8);     // Catch: Throwable -> L18
        r12.f3779v = false;
        if (r14 == false) goto L21;
        return true;
    L18:
        th = move-exception;
        r12.f3779v = false;
        throw th;
    L21:
        int r15 = r8.getKeyCode();
        if (r8.getAction() != 0) goto L37;
        if (r15 == 4) goto L32;
        if (r15 == 82) goto L27;
    L36:
        return false;
    L27:
        if (r8.getRepeatCount() != 0) goto L96;
        b0 r16 = y(0);
        if (r16.f3605m == true) goto L99;
        E(r16, r8);
        return true;
    L99:
        return true;
    L96:
        return true;
    L32:
        if ((r8.getFlags() & 128) != 0) goto L35;
        r10 = false;
    L35:
        this.Y = r10;
        goto L36
    L37:
        if (r15 == 4) goto L85;
        if (r15 != 82) goto L36;
        if (this.F != null) goto L116;
        b0 r17 = y(0);
        p1 r18 = this.C;
        Context r19 = this.f3630v;
        if (r18 == null) goto L67;
        ActionBarOverlayLayout r20 = (ActionBarOverlayLayout) r18;
        r20.k();
        Toolbar r21 = ((z3) r20.f638w).f5594a;
        if (r21.getVisibility() != 0) goto L67;
        ActionMenuView r22 = r21.f694s;
        if (r22 == null) goto L67;
        if (r22.K == false) goto L67;
        if (ViewConfiguration.get(r19).hasPermanentMenuKey() == true) goto L67;
        ActionBarOverlayLayout r23 = (ActionBarOverlayLayout) this.C;
        r23.k();
        if (((z3) r23.f638w).f5594a.q() == false) goto L56;
        ActionBarOverlayLayout r24 = (ActionBarOverlayLayout) this.C;
        r24.k();
        ActionMenuView r25 = ((z3) r24.f638w).f5594a.f694s;
        if (r25 == null) goto L104;
        j.m r26 = r25.L;
        if (r26 != null) goto L65;
        return true;
    L65:
        if (r26.i() == false) goto L106;
    L81:
        AudioManager r27 = (AudioManager) r19.getApplicationContext().getSystemService("audio");
        if (r27 == null) goto L84;
        r27.playSoundEffect(0);
        return true;
    L84:
        Log.w("AppCompatDelegate", "Couldn't get audio manager");
        return true;
    L106:
        return true;
    L104:
        return true;
    L56:
        if (this.f3614b0 == false) goto L58;
        return true;
    L58:
        if (E(r17, r8) == false) goto L103;
        ActionBarOverlayLayout r28 = (ActionBarOverlayLayout) this.C;
        r28.k();
        boolean r29 = ((z3) r28.f638w).f5594a.w();
    L80:
        if (r29 == true) goto L81;
        return true;
    L103:
        return true;
    L67:
        boolean r30 = r17.f3605m;
        if (r30 == false) goto L70;
    L79:
        r(r17, true);
        r29 = r30;
        goto L80
    L70:
        if (r17.f3604l == true) goto L79;
        if (r17.f3603k == true) goto L75;
        return true;
    L75:
        if (r17.f3607o == false) goto L78;
        r17.f3603k = false;
        if (E(r17, r8) == true) goto L78;
        return true;
    L78:
        C(r17, r8);
        goto L81
    L116:
        return true;
    L85:
        boolean r31 = this.Y;
        this.Y = false;
        b0 r32 = y(0);
        if (r32.f3605m == false) goto L89;
        if (r31 == true) goto L112;
        r(r32, true);
        return true;
    L112:
        return true;
    L89:
        h.c r33 = this.F;
        if (r33 == null) goto L92;
        r33.a();
        return true;
    L92:
        z();
        b r34 = this.z;
        if (r34 == null) goto L36;
        if (r34.b() == false) goto L36;
        return true;
    L9:
        if (i8.d.t(r11, r8) == false) goto L12;
        return true;
    L5:
        if ((r9 instanceof m) == false) goto L12;
        goto L6
    }

    public final void u(int r8) {
        b0 r9 = y(r8);
        if (r9.f3600h == null) goto L8;
        Bundle r10 = new Bundle();
        r9.f3600h.t(r10);
        if (r10.size() <= 0) goto L7;
        r9.f3608p = r10;
    L7:
        r9.f3600h.w();
        r9.f3600h.clear();
    L8:
        r9.f3607o = true;
        r9.f3606n = true;
        if (r8 == 108) goto L12;
        if (r8 == 0) goto L12;
        return;
    L12:
        if (this.C == null) goto L16;
        b0 r11 = y(0);
        r11.f3603k = false;
        E(r11, null);
        return;
    }

    public final void v() {
        if (this.K == true) goto L107;
        int[] r8 = c.a.f2362j;
        Context r9 = this.f3630v;
        TypedArray r10 = r9.obtainStyledAttributes(r8);
        if (r10.hasValue(117) == false) goto L105;
        int r11 = 0;
        if (r10.getBoolean(126, false) == false) goto L10;
        g(1);
    L13:
        if (r10.getBoolean(118, false) == false) goto L16;
        g(109);
    L16:
        if (r10.getBoolean(119, false) == false) goto L18;
        g(10);
    L18:
        this.T = r10.getBoolean(0, false);
        r10.recycle();
        w();
        this.f3631w.getDecorView();
        LayoutInflater r12 = LayoutInflater.from(r9);
        int r13 = 2;
        if (this.U == true) goto L40;
        if (this.T == false) goto L24;
        ViewGroup r14 = (ViewGroup) r12.inflate(com.nezukosamp.game.R.layout.abc_dialog_title_material, null);
        this.R = false;
        this.Q = false;
    L44:
        if (r14 == null) goto L104;
        t r15 = new t(this, r11);
        WeakHashMap r16 = y0.f7923a;
        r2.n0.u(r14, r15);
        if (this.C != null) goto L48;
        this.M = (TextView) r14.findViewById(com.nezukosamp.game.R.id.title);
    L48:
        Method r17 = g4.f5358a;
        Method r18 = r14.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);     // Catch: IllegalAccessException -> L52 InvocationTargetException -> L54 NoSuchMethodException -> L59
        if (r18.isAccessible() == true) goto L56;
        r18.setAccessible(true);     // Catch: IllegalAccessException -> L52 InvocationTargetException -> L54 NoSuchMethodException -> L59
    L56:
        r18.invoke(r14, new Object[0]);     // Catch: IllegalAccessException -> L52 InvocationTargetException -> L54 NoSuchMethodException -> L59
    L60:
        ContentFrameLayout r19 = (ContentFrameLayout) r14.findViewById(com.nezukosamp.game.R.id.action_bar_activity_content);
        ViewGroup r20 = (ViewGroup) this.f3631w.findViewById(R.id.content);
        if (r20 != null) goto L63;
    L68:
        this.f3631w.setContentView(r14);
        r19.setAttachListener(new t(this, r13));
        this.L = r14;
        Object r21 = this.f3629u;
        if ((r21 instanceof Activity) == false) goto L71;
        CharSequence r22 = ((Activity) r21).getTitle();
    L73:
        if (TextUtils.isEmpty(r22) == true) goto L83;
        p1 r23 = this.C;
        if (r23 == null) goto L77;
        r23.setWindowTitle(r22);
        goto L83
    L77:
        b r24 = this.z;
        if (r24 == null) goto L80;
        r24.n(r22);
        goto L83
    L80:
        TextView r25 = this.M;
        if (r25 == null) goto L83;
        r25.setText(r22);
    L83:
        ContentFrameLayout r26 = (ContentFrameLayout) this.L.findViewById(R.id.content);
        View r27 = this.f3631w.getDecorView();
        r26.f651y.set(r27.getPaddingLeft(), r27.getPaddingTop(), r27.getPaddingRight(), r27.getPaddingBottom());
        WeakHashMap r28 = y0.f7923a;
        if (r2.k0.c(r26) == false) goto L86;
        r26.requestLayout();
    L86:
        TypedArray r29 = r9.obtainStyledAttributes(r8);
        r29.getValue(124, r26.getMinWidthMajor());
        r29.getValue(125, r26.getMinWidthMinor());
        if (r29.hasValue(122) == false) goto L90;
        r29.getValue(122, r26.getFixedWidthMajor());
    L90:
        if (r29.hasValue(123) == false) goto L93;
        r29.getValue(123, r26.getFixedWidthMinor());
    L93:
        if (r29.hasValue(120) == false) goto L96;
        r29.getValue(120, r26.getFixedHeightMajor());
    L96:
        if (r29.hasValue(121) == false) goto L98;
        r29.getValue(121, r26.getFixedHeightMinor());
    L98:
        r29.recycle();
        r26.requestLayout();
        this.K = true;
        b0 r30 = y(0);
        if (this.f3614b0 == false) goto L101;
        return;
    L101:
        if (r30.f3600h != null) goto L112;
        A(108);
        return;
    L112:
        return;
    L71:
        r22 = this.B;
    L63:
        if (r20.getChildCount() <= 0) goto L65;
        View r110 = r20.getChildAt(0);
        r20.removeViewAt(0);
        r19.addView(r110);
        goto L63
    L65:
        r20.setId(-1);
        r19.setId(R.id.content);
        if ((r20 instanceof FrameLayout) == false) goto L68;
        ((FrameLayout) r20).setForeground(null);
        goto L68
    L52:
        e = e;
    L58:
        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
    L59:
        Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
    L54:
        e = e;
        goto L58
    L104:
        throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.Q + ", windowActionBarOverlay: " + this.R + ", android:windowIsFloating: " + this.T + ", windowActionModeOverlay: " + this.S + ", windowNoTitle: " + this.U + " }");
    L24:
        if (this.Q == false) goto L38;
        TypedValue r31 = new TypedValue();
        r9.getTheme().resolveAttribute(com.nezukosamp.game.R.attr.actionBarTheme, r31, true);
        if (r31.resourceId == 0) goto L28;
        Context r32 = new h.f(r9, r31.resourceId);
    L29:
        r14 = (ViewGroup) LayoutInflater.from(r32).inflate(com.nezukosamp.game.R.layout.abc_screen_toolbar, null);
        p1 r33 = (p1) r14.findViewById(com.nezukosamp.game.R.id.decor_content_parent);
        this.C = r33;
        r33.setWindowCallback(this.f3631w.getCallback());
        if (this.R == false) goto L33;
        ((ActionBarOverlayLayout) this.C).j(109);
    L33:
        if (this.O == false) goto L36;
        ((ActionBarOverlayLayout) this.C).j(2);
    L36:
        if (this.P == false) goto L44;
        ((ActionBarOverlayLayout) this.C).j(5);
        goto L44
    L28:
        r32 = r9;
        goto L29
    L38:
        r14 = null;
        goto L44
    L40:
        if (this.S == false) goto L43;
        int r34 = com.nezukosamp.game.R.layout.abc_screen_simple_overlay_action_mode;
    L42:
        r14 = (ViewGroup) r12.inflate(r34, null);
        goto L44
    L43:
        r34 = com.nezukosamp.game.R.layout.abc_screen_simple;
        goto L42
    L10:
        if (r10.getBoolean(117, false) == false) goto L13;
        g(108);
        goto L13
    L105:
        r10.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    public final void w() {
        if (this.f3631w != null) goto L8;
        Object r8 = this.f3629u;
        if ((r8 instanceof Activity) == false) goto L8;
        o(((Activity) r8).getWindow());
    L8:
        if (this.f3631w == null) goto L11;
        return;
    L11:
        throw new IllegalStateException("We have not been given a Window");
    }

    public final z x(Context r8) {
        if (this.f3620h0 != null) goto L9;
        if (e.f3637w != null) goto L7;
        Context r9 = r8.getApplicationContext();
        e.f3637w = new e(r9, (LocationManager) r9.getSystemService("location"));
    L7:
        this.f3620h0 = new x(this, e.f3637w);
    L9:
        return this.f3620h0;
    }

    public final b0 y(int r8) {
        b0[] r9 = this.W;
        if (r9 != null) goto L5;
    L6:
        b0[] r10 = new b0[r8 + 1];
        if (r9 == null) goto L9;
        System.arraycopy(r9, 0, r10, 0, r9.length);
    L9:
        this.W = r10;
        r9 = r10;
    L10:
        b0 r11 = r9[r8];
        if (r11 != null) goto L14;
        b0 r12 = new b0();
        r12.f3593a = r8;
        r12.f3606n = false;
        r9[r8] = r12;
        return r12;
    L14:
        return r11;
    L5:
        if (r9.length > r8) goto L10;
        goto L6
    }

    public final void z() {
        v();
        if (this.Q == true) goto L5;
        return;
    L5:
        if (this.z != null) goto L20;
        Object r8 = this.f3629u;
        if ((r8 instanceof Activity) == false) goto L12;
        p0 r9 = new p0((Activity) r8, this.R);
    L10:
        this.z = r9;
    L14:
        b r10 = this.z;
        if (r10 == null) goto L19;
        r10.l(this.f3625m0);
        return;
    L19:
        return;
    L12:
        if ((r8 instanceof Dialog) == false) goto L14;
        r9 = new p0((Dialog) r8);
        goto L10
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String r8, Context r9, AttributeSet r10) {
        return onCreateView(null, r8, r9, r10);
    }
}
