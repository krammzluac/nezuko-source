/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.app.UiModeManager
 *  android.content.ComponentName
 *  android.content.Context
 *  android.content.ContextWrapper
 *  android.content.pm.ActivityInfo
 *  android.content.pm.PackageManager$NameNotFoundException
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.content.res.Resources$Theme
 *  android.content.res.TypedArray
 *  android.graphics.Rect
 *  android.graphics.drawable.Drawable
 *  android.location.LocationManager
 *  android.media.AudioManager
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Handler
 *  android.text.TextUtils
 *  android.util.AndroidRuntimeException
 *  android.util.AttributeSet
 *  android.util.DisplayMetrics
 *  android.util.Log
 *  android.util.TypedValue
 *  android.view.KeyCharacterMap
 *  android.view.KeyEvent
 *  android.view.LayoutInflater
 *  android.view.LayoutInflater$Factory2
 *  android.view.Menu
 *  android.view.MenuItem
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewConfiguration
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewGroup$MarginLayoutParams
 *  android.view.Window
 *  android.view.Window$Callback
 *  android.view.WindowManager
 *  android.view.WindowManager$LayoutParams
 *  android.widget.AdapterView$OnItemClickListener
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ListAdapter
 *  android.widget.PopupWindow
 *  android.widget.TextView
 *  androidx.appcompat.view.menu.ExpandedMenuView
 *  androidx.appcompat.widget.ActionBarContextView
 *  androidx.appcompat.widget.ActionBarOverlayLayout
 *  androidx.appcompat.widget.ContentFrameLayout
 *  androidx.appcompat.widget.ViewStubCompat
 *  androidx.lifecycle.o
 *  androidx.lifecycle.v
 *  androidx.lifecycle.x
 *  c.a
 *  d.a0
 *  d.b
 *  d.b0
 *  d.e
 *  d.e0
 *  d.f0
 *  d.k0
 *  d.m
 *  d.p
 *  d.p0
 *  d.q
 *  d.r
 *  d.s
 *  d.t
 *  d.u
 *  d.v
 *  d.w
 *  d.x
 *  d.z
 *  h.b
 *  h.c
 *  h.f
 *  h.l
 *  h2.g
 *  i.c0
 *  i.j
 *  i.k
 *  i.m
 *  i.o
 *  i2.h
 *  i8.d
 *  i8.l
 *  j.a0
 *  j.c0
 *  j.d0
 *  j.e4
 *  j.g4
 *  j.i0
 *  j.k0
 *  j.n1
 *  j.o1
 *  j.p1
 *  j.u
 *  j.v0
 *  j.x
 *  j.y
 *  j.z3
 *  o.c
 *  o.k
 *  q4.a
 *  r2.d0
 *  r2.g0
 *  r2.h0
 *  r2.i1
 *  r2.i2
 *  r2.j1
 *  r2.k0
 *  r2.l
 *  r2.l0
 *  r2.n0
 *  r2.y
 *  r2.y0
 */
package d;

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
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import d.a0;
import d.b;
import d.b0;
import d.e;
import d.e0;
import d.f0;
import d.k0;
import d.m;
import d.p;
import d.p0;
import d.q;
import d.r;
import d.s;
import d.t;
import d.u;
import d.v;
import d.w;
import d.x;
import d.z;
import h.c;
import h.f;
import h2.g;
import i.j;
import i.k;
import i.o;
import i2.h;
import i8.d;
import j.e4;
import j.g4;
import j.i0;
import j.n1;
import j.o1;
import j.p1;
import j.v0;
import j.y;
import j.z3;
import java.lang.ref.WeakReference;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.WeakHashMap;
import q4.a;
import r2.d0;
import r2.g0;
import r2.h0;
import r2.i1;
import r2.i2;
import r2.j1;
import r2.l;
import r2.l0;
import r2.n0;
import r2.y0;

public final class c0
extends r
implements i.m,
LayoutInflater.Factory2 {
    public static final o.k q0 = new o.k();
    public static final int[] r0 = new int[]{16842836};
    public static final boolean s0 = "robolectric".equals(Build.FINGERPRINT) ^ true;
    public static final boolean t0 = true;
    public h.l A;
    public CharSequence B;
    public p1 C;
    public t D;
    public t E;
    public c F;
    public ActionBarContextView G;
    public PopupWindow H;
    public s I;
    public i1 J = null;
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
    public boolean a0;
    public boolean b0;
    public Configuration c0;
    public final int d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public x h0;
    public x i0;
    public boolean j0;
    public int k0;
    public final s l0 = new s(this, 0);
    public boolean m0;
    public Rect n0;
    public Rect o0;
    public f0 p0;
    public final Object u;
    public final Context v;
    public Window w;
    public w x;
    public final q y;
    public b z;

    public c0(Context object, Window window, q q2, Object object2) {
        this.d0 = -100;
        this.v = object;
        this.y = q2;
        this.u = object2;
        if (object2 instanceof Dialog) {
            block6: {
                while (object != null) {
                    if (object instanceof p) {
                        object = (p)object;
                        break block6;
                    }
                    if (!(object instanceof ContextWrapper)) break;
                    object = ((ContextWrapper)object).getBaseContext();
                }
                object = null;
            }
            if (object != null) {
                this.d0 = ((c0)object.getDelegate()).d0;
            }
        }
        if (this.d0 == -100 && (object = (Integer)(q2 = q0).getOrDefault((Object)this.u.getClass().getName(), null)) != null) {
            this.d0 = (Integer)object;
            q2.remove((Object)this.u.getClass().getName());
        }
        if (window != null) {
            this.o(window);
        }
        j.x.d();
    }

    public static Configuration s(Context context, int n, Configuration configuration, boolean bl) {
        n = n != 1 ? (n != 2 ? (bl ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 0x30) : 32) : 16;
        context = new Configuration();
        context.fontScale = 0.0f;
        if (configuration != null) {
            context.setTo(configuration);
        }
        context.uiMode = n | context.uiMode & 0xFFFFFFCF;
        return context;
    }

    public final void A(int n) {
        this.k0 = 1 << n | this.k0;
        if (!this.j0) {
            View view = this.w.getDecorView();
            WeakHashMap weakHashMap = y0.a;
            r2.h0.m((View)view, (Runnable)this.l0);
            this.j0 = true;
        }
    }

    public final int B(Context context, int n) {
        if (n != -100) {
            if (n != -1) {
                if (n != 0) {
                    if (n != 1 && n != 2) {
                        if (n == 3) {
                            if (this.i0 == null) {
                                this.i0 = new x(this, context);
                            }
                            return this.i0.d();
                        }
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager)context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                        return -1;
                    }
                    return this.x(context).d();
                }
            }
            return n;
        }
        return -1;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final void C(b0 b02, KeyEvent object) {
        block29: {
            Window.Callback callback;
            int n;
            block26: {
                block25: {
                    void var2_25;
                    Context context;
                    block30: {
                        block28: {
                            block27: {
                                a0 a02;
                                block24: {
                                    ViewGroup.LayoutParams layoutParams;
                                    if (b02.m) return;
                                    if (this.b0) {
                                        return;
                                    }
                                    n = b02.a;
                                    context = this.v;
                                    if (n == 0 && (context.getResources().getConfiguration().screenLayout & 0xF) == 4) {
                                        return;
                                    }
                                    callback = this.w.getCallback();
                                    if (callback != null && !callback.onMenuOpened(n, (Menu)b02.h)) {
                                        this.r(b02, true);
                                        return;
                                    }
                                    callback = (WindowManager)context.getSystemService("window");
                                    if (callback == null) {
                                        return;
                                    }
                                    if (!this.E(b02, (KeyEvent)object)) {
                                        return;
                                    }
                                    a02 = b02.e;
                                    if (a02 == null || b02.n) break block24;
                                    View view = b02.g;
                                    if (view == null || (layoutParams = view.getLayoutParams()) == null || layoutParams.width != -1) break block25;
                                    n = -1;
                                    break block26;
                                }
                                if (a02 == null) {
                                    void var2_11;
                                    void var2_9;
                                    this.z();
                                    b b2 = this.z;
                                    if (b2 != null) {
                                        Context context2 = b2.e();
                                    } else {
                                        Object var2_8 = null;
                                    }
                                    if (var2_9 == null) {
                                        Context context3 = context;
                                    }
                                    TypedValue typedValue = new TypedValue();
                                    context = var2_11.getResources().newTheme();
                                    context.setTo(var2_11.getTheme());
                                    context.resolveAttribute(2130903045, typedValue, true);
                                    n = typedValue.resourceId;
                                    if (n != 0) {
                                        context.applyStyle(n, true);
                                    }
                                    context.resolveAttribute(2130903915, typedValue, true);
                                    n = typedValue.resourceId;
                                    if (n == 0) {
                                        n = 2131952136;
                                    }
                                    context.applyStyle(n, true);
                                    f f2 = new f((Context)var2_11, 0);
                                    f2.getTheme().setTo((Resources.Theme)context);
                                    b02.j = f2;
                                    TypedArray typedArray = f2.obtainStyledAttributes(c.a.j);
                                    b02.b = typedArray.getResourceId(86, 0);
                                    b02.d = typedArray.getResourceId(1, 0);
                                    typedArray.recycle();
                                    b02.e = new a0(this, b02.j);
                                    b02.c = 81;
                                } else if (b02.n && a02.getChildCount() > 0) {
                                    b02.e.removeAllViews();
                                }
                                View view = b02.g;
                                if (view == null) break block27;
                                b02.f = view;
                                break block28;
                            }
                            if (b02.h == null) break block29;
                            if (this.E == null) {
                                this.E = new t(this, 5);
                            }
                            context = this.E;
                            if (b02.i == null) {
                                k k2;
                                b02.i = k2 = new k((Context)b02.j);
                                k2.w = context;
                                context = b02.h;
                                context.b((i.c0)k2, context.a);
                            }
                            context = b02.i;
                            a0 a03 = b02.e;
                            if (context.v == null) {
                                context.v = (ExpandedMenuView)context.t.inflate(2131492877, (ViewGroup)a03, false);
                                if (context.x == null) {
                                    context.x = new j((k)context);
                                }
                                context.v.setAdapter((ListAdapter)context.x);
                                context.v.setOnItemClickListener((AdapterView.OnItemClickListener)context);
                            }
                            ExpandedMenuView expandedMenuView = context.v;
                            b02.f = expandedMenuView;
                            if (expandedMenuView == null) break block29;
                        }
                        if (b02.f == null) break block29;
                        if (b02.g != null) break block30;
                        k k3 = b02.i;
                        if (k3.x == null) {
                            k3.x = new j(k3);
                        }
                        if (k3.x.getCount() <= 0) break block29;
                    }
                    Context context4 = context = b02.f.getLayoutParams();
                    if (context == null) {
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
                    }
                    n = b02.b;
                    b02.e.setBackgroundResource(n);
                    context = b02.f.getParent();
                    if (context instanceof ViewGroup) {
                        ((ViewGroup)context).removeView(b02.f);
                    }
                    b02.e.addView(b02.f, (ViewGroup.LayoutParams)var2_25);
                    if (!b02.f.hasFocus()) {
                        b02.f.requestFocus();
                    }
                }
                n = -2;
            }
            b02.l = false;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(n, -2, 0, 0, 1002, 0x820000, -3);
            layoutParams.gravity = b02.c;
            layoutParams.windowAnimations = b02.d;
            callback.addView((View)b02.e, (ViewGroup.LayoutParams)layoutParams);
            b02.m = true;
            return;
        }
        b02.n = true;
    }

    public final boolean D(b0 b02, int n, KeyEvent keyEvent) {
        boolean bl;
        block6: {
            boolean bl2;
            block5: {
                bl = keyEvent.isSystem();
                bl2 = false;
                if (bl) {
                    return false;
                }
                if (b02.k) break block5;
                bl = bl2;
                if (!this.E(b02, keyEvent)) break block6;
            }
            b02 = b02.h;
            bl = bl2;
            if (b02 != null) {
                bl = b02.performShortcut(n, keyEvent, 1);
            }
        }
        return bl;
    }

    public final boolean E(b0 b02, KeyEvent keyEvent) {
        block27: {
            int n;
            Window.Callback callback;
            b0 b03;
            block28: {
                o o2;
                Context context;
                int n2;
                block29: {
                    block31: {
                        block30: {
                            if (this.b0) {
                                return false;
                            }
                            if (b02.k) {
                                return true;
                            }
                            b03 = this.X;
                            if (b03 != null && b03 != b02) {
                                this.r(b03, false);
                            }
                            callback = this.w.getCallback();
                            n2 = b02.a;
                            if (callback != null) {
                                b02.g = callback.onCreatePanelView(n2);
                            }
                            n = n2 != 0 && n2 != 108 ? 0 : 1;
                            if (n != 0 && (b03 = this.C) != null) {
                                b03 = (ActionBarOverlayLayout)b03;
                                b03.k();
                                ((z3)b03.w).l = true;
                            }
                            if (b02.g != null || n != 0 && this.z instanceof k0) break block27;
                            b03 = b02.h;
                            if (b03 != null && !b02.o) break block28;
                            if (b03 != null) break block29;
                            context = this.v;
                            if (n2 == 0) break block30;
                            b03 = context;
                            if (n2 != 108) break block31;
                        }
                        b03 = context;
                        if (this.C != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(2130903052, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                b03 = context.getResources().newTheme();
                                b03.setTo(theme);
                                b03.applyStyle(typedValue.resourceId, true);
                                b03.resolveAttribute(2130903053, typedValue, true);
                            } else {
                                theme.resolveAttribute(2130903053, typedValue, true);
                                b03 = null;
                            }
                            o2 = b03;
                            if (typedValue.resourceId != 0) {
                                o2 = b03;
                                if (b03 == null) {
                                    o2 = context.getResources().newTheme();
                                    o2.setTo(theme);
                                }
                                o2.applyStyle(typedValue.resourceId, true);
                            }
                            b03 = context;
                            if (o2 != null) {
                                b03 = new f(context, 0);
                                b03.getTheme().setTo((Resources.Theme)o2);
                            }
                        }
                    }
                    b03 = new o((Context)b03);
                    b03.e = this;
                    o2 = b02.h;
                    if (b03 != o2) {
                        if (o2 != null) {
                            o2.r((i.c0)b02.i);
                        }
                        b02.h = b03;
                        o2 = b02.i;
                        if (o2 != null) {
                            b03.b((i.c0)o2, b03.a);
                        }
                    }
                    if (b02.h == null) {
                        return false;
                    }
                }
                if (n != 0 && (context = this.C) != null) {
                    if (this.D == null) {
                        this.D = new t(this, 4);
                    }
                    o2 = b02.h;
                    b03 = this.D;
                    ((ActionBarOverlayLayout)context).l(o2, (t)b03);
                }
                b02.h.w();
                if (!callback.onCreatePanelMenu(n2, (Menu)b02.h)) {
                    keyEvent = b02.h;
                    if (keyEvent != null) {
                        if (keyEvent != null) {
                            keyEvent.r((i.c0)b02.i);
                        }
                        b02.h = null;
                    }
                    if (n != 0 && (b02 = this.C) != null) {
                        keyEvent = this.D;
                        ((ActionBarOverlayLayout)b02).l(null, (t)keyEvent);
                    }
                    return false;
                }
                b02.o = false;
            }
            b02.h.w();
            b03 = b02.p;
            if (b03 != null) {
                b02.h.s((Bundle)b03);
                b02.p = null;
            }
            if (!callback.onPreparePanel(0, b02.g, (Menu)b02.h)) {
                if (n != 0 && (b03 = this.C) != null) {
                    keyEvent = this.D;
                    ((ActionBarOverlayLayout)b03).l(null, (t)keyEvent);
                }
                b02.h.v();
                return false;
            }
            n = keyEvent != null ? keyEvent.getDeviceId() : -1;
            boolean bl = KeyCharacterMap.load((int)n).getKeyboardType() != 1;
            b02.h.setQwertyMode(bl);
            b02.h.v();
        }
        b02.k = true;
        b02.l = false;
        this.X = b02;
        return true;
    }

    public final void F() {
        if (!this.K) {
            return;
        }
        throw new AndroidRuntimeException("Window feature must be requested before adding content");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int G(i2 i22, Rect object) {
        int n;
        int n2;
        int n3 = 0;
        int n4 = i22 != null ? i22.d() : (object != null ? ((Rect)object).top : 0);
        ActionBarContextView actionBarContextView = this.G;
        if (actionBarContextView != null && actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int n5;
            actionBarContextView = (ViewGroup.MarginLayoutParams)this.G.getLayoutParams();
            boolean bl = this.G.isShown();
            int n6 = 1;
            n2 = 1;
            if (bl) {
                if (this.n0 == null) {
                    this.n0 = new Rect();
                    this.o0 = new Rect();
                }
                Rect rect = this.n0;
                Rect rect2 = this.o0;
                if (i22 == null) {
                    rect.set((Rect)object);
                } else {
                    rect.set(i22.b(), i22.d(), i22.c(), i22.a());
                }
                i22 = this.L;
                object = g4.a;
                if (object != null) {
                    try {
                        ((Method)object).invoke((Object)i22, rect, rect2);
                    }
                    catch (Exception exception) {
                        Log.d((String)"ViewUtils", (String)"Could not invoke computeFitSystemWindows", (Throwable)exception);
                    }
                }
                int n7 = rect.top;
                int n8 = rect.left;
                n5 = rect.right;
                i22 = y0.h((View)this.L);
                n6 = i22 == null ? 0 : i22.b();
                n = i22 == null ? 0 : i22.c();
                if (actionBarContextView.topMargin == n7 && actionBarContextView.leftMargin == n8 && actionBarContextView.rightMargin == n5) {
                    n5 = 0;
                } else {
                    actionBarContextView.topMargin = n7;
                    actionBarContextView.leftMargin = n8;
                    actionBarContextView.rightMargin = n5;
                    n5 = 1;
                }
                i22 = this.v;
                if (n7 > 0 && this.N == null) {
                    object = new View((Context)i22);
                    this.N = object;
                    object.setVisibility(8);
                    object = new FrameLayout.LayoutParams(-1, actionBarContextView.topMargin, 51);
                    ((FrameLayout.LayoutParams)object).leftMargin = n6;
                    ((FrameLayout.LayoutParams)object).rightMargin = n;
                    this.L.addView(this.N, -1, (ViewGroup.LayoutParams)object);
                } else {
                    object = this.N;
                    if (object != null) {
                        object = (ViewGroup.MarginLayoutParams)object.getLayoutParams();
                        n8 = ((ViewGroup.MarginLayoutParams)object).height;
                        n7 = actionBarContextView.topMargin;
                        if (n8 != n7 || ((ViewGroup.MarginLayoutParams)object).leftMargin != n6 || ((ViewGroup.MarginLayoutParams)object).rightMargin != n) {
                            ((ViewGroup.MarginLayoutParams)object).height = n7;
                            ((ViewGroup.MarginLayoutParams)object).leftMargin = n6;
                            ((ViewGroup.MarginLayoutParams)object).rightMargin = n;
                            this.N.setLayoutParams((ViewGroup.LayoutParams)object);
                        }
                    }
                }
                object = this.N;
                n6 = object != null ? n2 : 0;
                if (n6 != 0 && object.getVisibility() != 0) {
                    object = this.N;
                    n = (r2.h0.g((View)object) & 0x2000) != 0 ? 2131034118 : 2131034117;
                    n = h.b((Context)i22, (int)n);
                    object.setBackgroundColor(n);
                }
                n = n4;
                if (!this.S) {
                    n = n4;
                    if (n6 != 0) {
                        n = 0;
                    }
                }
                n2 = n6;
                n4 = n;
                n6 = n5;
                n5 = n2;
            } else if (actionBarContextView.topMargin != 0) {
                actionBarContextView.topMargin = 0;
                n5 = 0;
            } else {
                n5 = 0;
                n6 = 0;
            }
            n = n4;
            n2 = n5;
            if (n6 != 0) {
                this.G.setLayoutParams((ViewGroup.LayoutParams)actionBarContextView);
                n = n4;
                n2 = n5;
            }
        } else {
            n2 = 0;
            n = n4;
        }
        if ((i22 = this.N) != null) {
            n4 = n2 != 0 ? n3 : 8;
            i22.setVisibility(n4);
        }
        return n;
    }

    public final void a() {
        LayoutInflater layoutInflater = LayoutInflater.from((Context)this.v);
        if (layoutInflater.getFactory() == null) {
            layoutInflater.setFactory2((LayoutInflater.Factory2)this);
        } else if (!(layoutInflater.getFactory2() instanceof c0)) {
            Log.i((String)"AppCompatDelegate", (String)"The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b(o o2) {
        block6: {
            o o3;
            block7: {
                o2 = this.C;
                if (o2 == null) break block6;
                o2 = (ActionBarOverlayLayout)o2;
                o2.k();
                o2 = ((z3)o2.w).a;
                if (o2.getVisibility() != 0 || (o2 = o2.s) == null || !o2.K) break block6;
                if (!ViewConfiguration.get((Context)this.v).hasPermanentMenuKey()) break block7;
                o2 = (ActionBarOverlayLayout)this.C;
                o2.k();
                o2 = ((z3)o2.w).a.s;
                if (o2 == null || (o2 = o2.L) == null || o2.M == null && !o2.k()) break block6;
            }
            o2 = this.w.getCallback();
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout)this.C;
            actionBarOverlayLayout.k();
            if (((z3)actionBarOverlayLayout.w).a.q()) {
                actionBarOverlayLayout = (ActionBarOverlayLayout)this.C;
                actionBarOverlayLayout.k();
                actionBarOverlayLayout = ((z3)actionBarOverlayLayout.w).a.s;
                if (actionBarOverlayLayout != null && (actionBarOverlayLayout = actionBarOverlayLayout.L) != null) {
                    actionBarOverlayLayout.i();
                }
                if (this.b0) return;
                o2.onPanelClosed(108, (Menu)this.y((int)0).h);
                return;
            }
            if (o2 == null) return;
            if (this.b0) return;
            if (this.j0 && (1 & this.k0) != 0) {
                actionBarOverlayLayout = this.w.getDecorView();
                o3 = this.l0;
                actionBarOverlayLayout.removeCallbacks((Runnable)o3);
                o3.run();
            }
            actionBarOverlayLayout = this.y(0);
            o3 = actionBarOverlayLayout.h;
            if (o3 == null) return;
            if (actionBarOverlayLayout.o) return;
            if (!o2.onPreparePanel(0, actionBarOverlayLayout.g, (Menu)o3)) return;
            o2.onMenuOpened(108, (Menu)actionBarOverlayLayout.h);
            o2 = (ActionBarOverlayLayout)this.C;
            o2.k();
            ((z3)o2.w).a.w();
            return;
        }
        o2 = this.y(0);
        o2.n = true;
        this.r((b0)o2, false);
        this.C((b0)o2, null);
    }

    public final void c() {
        if (this.z != null) {
            this.z();
            if (!this.z.f()) {
                this.A(0);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void d() {
        this.Z = true;
        this.n(false);
        this.w();
        Object object = this.u;
        if (object instanceof Activity) {
            try {
                object = (Activity)object;
                try {
                    object = a.V((Context)object, (ComponentName)object.getComponentName());
                }
                catch (PackageManager.NameNotFoundException nameNotFoundException) {
                    object = new IllegalArgumentException(nameNotFoundException);
                    throw object;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                object = null;
            }
            if (object != null) {
                object = this.z;
                if (object == null) {
                    this.m0 = true;
                } else {
                    object.l(true);
                }
            }
            object = r.t;
            synchronized (object) {
                r.f((r)this);
                o.c c2 = r.s;
                WeakReference<c0> weakReference = new WeakReference<c0>(this);
                c2.add(weakReference);
            }
        }
        this.c0 = new Configuration(this.v.getResources().getConfiguration());
        this.a0 = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void e() {
        Object object;
        if (this.u instanceof Activity) {
            object = r.t;
            synchronized (object) {
                r.f((r)this);
            }
        }
        if (this.j0) {
            this.w.getDecorView().removeCallbacks((Runnable)this.l0);
        }
        this.b0 = true;
        if (this.d0 != -100 && (object = this.u) instanceof Activity && ((Activity)object).isChangingConfigurations()) {
            q0.put((Object)this.u.getClass().getName(), (Object)this.d0);
        } else {
            q0.remove((Object)this.u.getClass().getName());
        }
        object = this.z;
        if (object != null) {
            object.h();
        }
        if ((object = this.h0) != null) {
            object.a();
        }
        if ((object = this.i0) != null) {
            object.a();
        }
    }

    public final boolean g(int n) {
        int n2;
        if (n == 8) {
            Log.i((String)"AppCompatDelegate", (String)"You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            n2 = 108;
        } else {
            n2 = n;
            if (n == 9) {
                Log.i((String)"AppCompatDelegate", (String)"You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
                n2 = 109;
            }
        }
        if (this.U && n2 == 108) {
            return false;
        }
        if (this.Q && n2 == 1) {
            this.Q = false;
        }
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 5) {
                    if (n2 != 10) {
                        if (n2 != 108) {
                            if (n2 != 109) {
                                return this.w.requestFeature(n2);
                            }
                            this.F();
                            this.R = true;
                            return true;
                        }
                        this.F();
                        this.Q = true;
                        return true;
                    }
                    this.F();
                    this.S = true;
                    return true;
                }
                this.F();
                this.P = true;
                return true;
            }
            this.F();
            this.O = true;
            return true;
        }
        this.F();
        this.U = true;
        return true;
    }

    public final void h(int n) {
        this.v();
        ViewGroup viewGroup = (ViewGroup)this.L.findViewById(0x1020002);
        viewGroup.removeAllViews();
        LayoutInflater.from((Context)this.v).inflate(n, viewGroup);
        this.x.a(this.w.getCallback());
    }

    public final void i(View view) {
        this.v();
        ViewGroup viewGroup = (ViewGroup)this.L.findViewById(0x1020002);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.x.a(this.w.getCallback());
    }

    public final void j(View view, ViewGroup.LayoutParams layoutParams) {
        this.v();
        ViewGroup viewGroup = (ViewGroup)this.L.findViewById(0x1020002);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.x.a(this.w.getCallback());
    }

    public final void k(CharSequence charSequence) {
        this.B = charSequence;
        p1 p12 = this.C;
        if (p12 != null) {
            p12.setWindowTitle(charSequence);
        } else {
            p12 = this.z;
            if (p12 != null) {
                p12.n(charSequence);
            } else {
                p12 = this.M;
                if (p12 != null) {
                    p12.setText(charSequence);
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final c l(h.b var1_1) {
        block23: {
            block24: {
                block26: {
                    block27: {
                        block25: {
                            block22: {
                                if (var1_1 /* !! */  == null) break block23;
                                var4_3 /* !! */  = this.F;
                                if (var4_3 /* !! */  != null) {
                                    var4_3 /* !! */ .a();
                                }
                                var6_4 = new v(this, var1_1 /* !! */ );
                                this.z();
                                var1_1 /* !! */  = this.z;
                                var5_5 = this.y;
                                if (var1_1 /* !! */  != null) {
                                    var1_1 /* !! */  = var1_1 /* !! */ .o(var6_4);
                                    this.F = var1_1 /* !! */ ;
                                    if (var1_1 /* !! */  != null && var5_5 != null) {
                                        var5_5.onSupportActionModeStarted((c)var1_1 /* !! */ );
                                    }
                                }
                                if (this.F != null) break block24;
                                var1_1 /* !! */  = this.J;
                                if (var1_1 /* !! */  != null) {
                                    var1_1 /* !! */ .b();
                                }
                                if ((var1_1 /* !! */  = this.F) != null) {
                                    var1_1 /* !! */ .a();
                                }
                                if (var5_5 != null && !this.b0) {
                                    try {
                                        var1_1 /* !! */  = var5_5.onWindowStartingSupportActionMode((h.b)var6_4);
                                        break block22;
                                    }
                                    catch (AbstractMethodError var1_2) {
                                        // empty catch block
                                    }
                                }
                                var1_1 /* !! */  = null;
                            }
                            if (var1_1 /* !! */  == null) break block25;
                            this.F = var1_1 /* !! */ ;
                            break block26;
                        }
                        if (this.G == null) {
                            var3_6 = this.T;
                            var4_3 /* !! */  = this.v;
                            if (var3_6) {
                                var7_7 = new TypedValue();
                                var9_8 = var4_3 /* !! */ .getTheme();
                                var9_8.resolveAttribute(2130903052, var7_7, true);
                                var1_1 /* !! */  = var4_3 /* !! */ ;
                                if (var7_7.resourceId != 0) {
                                    var8_9 = var4_3 /* !! */ .getResources().newTheme();
                                    var8_9.setTo(var9_8);
                                    var8_9.applyStyle(var7_7.resourceId, true);
                                    var1_1 /* !! */  = new f((Context)var4_3 /* !! */ , 0);
                                    var1_1 /* !! */ .getTheme().setTo(var8_9);
                                }
                                this.G = new ActionBarContextView((Context)var1_1 /* !! */ , null);
                                var4_3 /* !! */  = new PopupWindow((Context)var1_1 /* !! */ , null, 2130903067);
                                this.H = var4_3 /* !! */ ;
                                i8.l.E((PopupWindow)var4_3 /* !! */ , (int)2);
                                this.H.setContentView((View)this.G);
                                this.H.setWidth(-1);
                                var1_1 /* !! */ .getTheme().resolveAttribute(2130903046, var7_7, true);
                                var2_10 = TypedValue.complexToDimensionPixelSize((int)var7_7.data, (DisplayMetrics)var1_1 /* !! */ .getResources().getDisplayMetrics());
                                this.G.setContentHeight(var2_10);
                                this.H.setHeight(-2);
                                this.I = new s(this, 1);
                            } else {
                                var7_7 = (ViewStubCompat)this.L.findViewById(2131296321);
                                if (var7_7 != null) {
                                    this.z();
                                    var1_1 /* !! */  = this.z;
                                    var1_1 /* !! */  = var1_1 /* !! */  != null ? var1_1 /* !! */ .e() : null;
                                    if (var1_1 /* !! */  != null) {
                                        var4_3 /* !! */  = var1_1 /* !! */ ;
                                    }
                                    var7_7.setLayoutInflater(LayoutInflater.from((Context)var4_3 /* !! */ ));
                                    this.G = (ActionBarContextView)var7_7.a();
                                }
                            }
                        }
                        if (this.G == null) break block26;
                        var1_1 /* !! */  = this.J;
                        if (var1_1 /* !! */  != null) {
                            var1_1 /* !! */ .b();
                        }
                        this.G.e();
                        var4_3 /* !! */  = this.G.getContext();
                        var7_7 = this.G;
                        var1_1 /* !! */  = new Object();
                        var1_1 /* !! */ .u = var4_3 /* !! */ ;
                        var1_1 /* !! */ .v = var7_7;
                        var1_1 /* !! */ .w = var6_4;
                        var4_3 /* !! */  = new o(var7_7.getContext());
                        var4_3 /* !! */ .l = 1;
                        var1_1 /* !! */ .z = var4_3 /* !! */ ;
                        var4_3 /* !! */ .e = var1_1 /* !! */ ;
                        if (!var6_4.a.d((c)var1_1 /* !! */ , (o)var4_3 /* !! */ )) break block27;
                        var1_1 /* !! */ .h();
                        this.G.c((c)var1_1 /* !! */ );
                        this.F = var1_1 /* !! */ ;
                        if (!this.K || (var1_1 /* !! */  = this.L) == null) ** GOTO lbl-1000
                        var4_3 /* !! */  = y0.a;
                        if (r2.k0.c((View)var1_1 /* !! */ )) {
                            var2_10 = 1;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var2_10 = 0;
                        }
                        if (var2_10 != 0) {
                            this.G.setAlpha(0.0f);
                            var1_1 /* !! */  = y0.a((View)this.G);
                            var1_1 /* !! */ .a(1.0f);
                            this.J = var1_1 /* !! */ ;
                            var1_1 /* !! */ .d((j1)new u(1, (Object)this));
                        } else {
                            this.G.setAlpha(1.0f);
                            this.G.setVisibility(0);
                            if (this.G.getParent() instanceof View) {
                                var1_1 /* !! */  = (View)this.G.getParent();
                                var4_3 /* !! */  = y0.a;
                                r2.l0.c((View)var1_1 /* !! */ );
                            }
                        }
                        if (this.H != null) {
                            this.w.getDecorView().post((Runnable)this.I);
                        }
                        break block26;
                    }
                    this.F = null;
                }
                var1_1 /* !! */  = this.F;
                if (var1_1 /* !! */  != null && var5_5 != null) {
                    var5_5.onSupportActionModeStarted((c)var1_1 /* !! */ );
                }
                this.F = this.F;
            }
            return this.F;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    public final boolean m(o o2, MenuItem menuItem) {
        Window.Callback callback = this.w.getCallback();
        if (callback != null && !this.b0) {
            block4: {
                o o3 = o2.k();
                b0[] b0Array = this.W;
                int n = b0Array != null ? b0Array.length : 0;
                for (int i = 0; i < n; ++i) {
                    o2 = b0Array[i];
                    if (o2 == null || o2.h != o3) {
                        continue;
                    }
                    break block4;
                }
                o2 = null;
            }
            if (o2 != null) {
                return callback.onMenuItemSelected(o2.a, menuItem);
            }
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean n(boolean bl) {
        Object object;
        Object object2;
        int n;
        Context context;
        int n2;
        block64: {
            boolean bl2;
            block61: {
                boolean bl3;
                Configuration configuration;
                block66: {
                    block65: {
                        boolean bl4;
                        int n3;
                        block62: {
                            Object object3;
                            block63: {
                                int n4;
                                int n5;
                                Object var13_8;
                                block59: {
                                    boolean bl5;
                                    block60: {
                                        block58: {
                                            block56: {
                                                PackageManager.NameNotFoundException nameNotFoundException2;
                                                block54: {
                                                    block57: {
                                                        bl2 = this.b0;
                                                        bl5 = false;
                                                        if (bl2) {
                                                            return false;
                                                        }
                                                        n3 = this.d0;
                                                        n2 = -100;
                                                        if (n3 != -100) {
                                                            n2 = n3;
                                                        }
                                                        context = this.v;
                                                        n = this.B(context, n2);
                                                        var13_8 = null;
                                                        configuration = d.c0.s(context, n, null, false);
                                                        bl2 = this.g0;
                                                        bl3 = true;
                                                        object2 = this.u;
                                                        if (bl2 || !(object2 instanceof Activity)) break block56;
                                                        object3 = context.getPackageManager();
                                                        if (object3 != null) break block57;
                                                        bl4 = false;
                                                        break block58;
                                                    }
                                                    try {
                                                        n3 = Build.VERSION.SDK_INT;
                                                        n3 = n3 >= 29 ? 0x100C0000 : (n3 >= 24 ? 786432 : 0);
                                                        object = new ComponentName(context, object2.getClass());
                                                        object = object3.getActivityInfo((ComponentName)object, n3);
                                                        bl2 = object != null && (((ActivityInfo)object).configChanges & 0x200) != 0;
                                                    }
                                                    catch (PackageManager.NameNotFoundException nameNotFoundException2) {
                                                        break block54;
                                                    }
                                                    this.f0 = bl2;
                                                    break block56;
                                                }
                                                Log.d((String)"AppCompatDelegate", (String)"Exception while getting ActivityInfo", (Throwable)nameNotFoundException2);
                                                this.f0 = false;
                                            }
                                            this.g0 = true;
                                            bl4 = this.f0;
                                        }
                                        object = object3 = this.c0;
                                        if (object3 == null) {
                                            object = context.getResources().getConfiguration();
                                        }
                                        n5 = ((Configuration)object).uiMode & 0x30;
                                        n4 = configuration.uiMode & 0x30;
                                        bl2 = bl5;
                                        if (n5 == n4) break block59;
                                        bl2 = bl5;
                                        if (!bl) break block59;
                                        bl2 = bl5;
                                        if (bl4) break block59;
                                        bl2 = bl5;
                                        if (!this.Z) break block59;
                                        if (s0) break block60;
                                        bl2 = bl5;
                                        if (!this.a0) break block59;
                                    }
                                    bl2 = bl5;
                                    if (object2 instanceof Activity) {
                                        object = (Activity)object2;
                                        bl2 = bl5;
                                        if (!object.isChild()) {
                                            n3 = g.b;
                                            if (Build.VERSION.SDK_INT >= 28) {
                                                object.recreate();
                                            } else {
                                                new Handler(object.getMainLooper()).post((Runnable)new androidx.activity.b(9, object));
                                            }
                                            bl2 = true;
                                        }
                                    }
                                }
                                if (bl2 || n5 == n4) break block61;
                                object = context.getResources();
                                configuration = new Configuration(object.getConfiguration());
                                configuration.uiMode = object.getConfiguration().uiMode & 0xFFFFFFCF | n4;
                                object.updateConfiguration(configuration, null);
                                n3 = Build.VERSION.SDK_INT;
                                if (n3 >= 26 || n3 >= 28) break block62;
                                if (n3 < 24) break block63;
                                if (!a.j) {
                                    try {
                                        object3 = Resources.class.getDeclaredField("mResourcesImpl");
                                        a.i = object3;
                                        ((AccessibleObject)object3).setAccessible(true);
                                    }
                                    catch (NoSuchFieldException noSuchFieldException) {
                                        Log.e((String)"ResourcesFlusher", (String)"Could not retrieve Resources#mResourcesImpl field", (Throwable)noSuchFieldException);
                                    }
                                    a.j = true;
                                }
                                if ((object3 = a.i) == null) break block62;
                                try {
                                    object = ((Field)object3).get(object);
                                }
                                catch (IllegalAccessException illegalAccessException) {
                                    Log.e((String)"ResourcesFlusher", (String)"Could not retrieve value from Resources#mResourcesImpl", (Throwable)illegalAccessException);
                                    object = null;
                                }
                                if (object != null) {
                                    if (!a.d) {
                                        try {
                                            a.c = object3 = object.getClass().getDeclaredField("mDrawableCache");
                                            ((AccessibleObject)object3).setAccessible(true);
                                        }
                                        catch (NoSuchFieldException noSuchFieldException) {
                                            Log.e((String)"ResourcesFlusher", (String)"Could not retrieve ResourcesImpl#mDrawableCache field", (Throwable)noSuchFieldException);
                                        }
                                        a.d = true;
                                    }
                                    Field field = a.c;
                                    object3 = var13_8;
                                    if (field != null) {
                                        try {
                                            object3 = field.get(object);
                                        }
                                        catch (IllegalAccessException illegalAccessException) {
                                            Log.e((String)"ResourcesFlusher", (String)"Could not retrieve value from ResourcesImpl#mDrawableCache", (Throwable)illegalAccessException);
                                            object3 = var13_8;
                                        }
                                    }
                                    if (object3 != null) {
                                        a.P((Object)object3);
                                    }
                                }
                                break block62;
                            }
                            if (n3 >= 23) {
                                block55: {
                                    if (!a.d) {
                                        try {
                                            a.c = object3 = Resources.class.getDeclaredField("mDrawableCache");
                                            ((AccessibleObject)object3).setAccessible(true);
                                        }
                                        catch (NoSuchFieldException noSuchFieldException) {
                                            Log.e((String)"ResourcesFlusher", (String)"Could not retrieve Resources#mDrawableCache field", (Throwable)noSuchFieldException);
                                        }
                                        a.d = true;
                                    }
                                    if ((object3 = a.c) != null) {
                                        try {
                                            object = ((Field)object3).get(object);
                                            break block55;
                                        }
                                        catch (IllegalAccessException illegalAccessException) {
                                            Log.e((String)"ResourcesFlusher", (String)"Could not retrieve value from Resources#mDrawableCache", (Throwable)illegalAccessException);
                                        }
                                    }
                                    object = null;
                                }
                                if (object != null) {
                                    a.P((Object)object);
                                }
                            } else {
                                if (!a.d) {
                                    try {
                                        a.c = object3 = Resources.class.getDeclaredField("mDrawableCache");
                                        ((AccessibleObject)object3).setAccessible(true);
                                    }
                                    catch (NoSuchFieldException noSuchFieldException) {
                                        Log.e((String)"ResourcesFlusher", (String)"Could not retrieve Resources#mDrawableCache field", (Throwable)noSuchFieldException);
                                    }
                                    a.d = true;
                                }
                                if ((object3 = a.c) != null) {
                                    try {
                                        object = (Map)((Field)object3).get(object);
                                    }
                                    catch (IllegalAccessException illegalAccessException) {
                                        Log.e((String)"ResourcesFlusher", (String)"Could not retrieve value from Resources#mDrawableCache", (Throwable)illegalAccessException);
                                        object = null;
                                    }
                                    if (object != null) {
                                        object.clear();
                                    }
                                }
                            }
                        }
                        if ((n3 = this.e0) != 0) {
                            context.setTheme(n3);
                            if (Build.VERSION.SDK_INT >= 23) {
                                context.getTheme().applyStyle(this.e0, true);
                            }
                        }
                        bl = bl3;
                        if (!bl4) break block64;
                        bl = bl3;
                        if (!(object2 instanceof Activity)) break block64;
                        object = (Activity)object2;
                        if (!(object instanceof androidx.lifecycle.v)) break block65;
                        bl = bl3;
                        if (((androidx.lifecycle.x)((androidx.lifecycle.v)object).getLifecycle()).c.compareTo(androidx.lifecycle.o.u) < 0) break block64;
                        break block66;
                    }
                    bl = bl3;
                    if (!this.a0) break block64;
                    bl = bl3;
                    if (this.b0) break block64;
                }
                object.onConfigurationChanged(configuration);
                bl = bl3;
                break block64;
            }
            bl = bl2;
        }
        if (bl && object2 instanceof p) {
            ((p)object2).onNightModeChanged(n);
        }
        if (n2 == 0) {
            this.x(context).g();
        } else {
            object = this.h0;
            if (object != null) {
                object.a();
            }
        }
        if (n2 != 3) {
            object = this.i0;
            if (object == null) return bl;
            object.a();
            return bl;
        }
        if (this.i0 == null) {
            this.i0 = new x(this, context);
        }
        this.i0.g();
        return bl;
    }

    public final void o(Window window) {
        if (this.w == null) {
            Object object = window.getCallback();
            if (!(object instanceof w)) {
                object = new w(this, object);
                this.x = object;
                window.setCallback(object);
                object = r0;
                Context context = this.v;
                j.x x2 = null;
                TypedArray typedArray = context.obtainStyledAttributes(null, (int[])object);
                object = x2;
                if (typedArray.hasValue(0)) {
                    int n = typedArray.getResourceId(0, 0);
                    object = x2;
                    if (n != 0) {
                        x2 = j.x.a();
                        synchronized (x2) {
                            object = x2.a.g(context, n, true);
                        }
                    }
                }
                if (object != null) {
                    window.setBackgroundDrawable((Drawable)object);
                }
                typedArray.recycle();
                this.w = window;
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final View onCreateView(View var1_1, String var2_4, Context var3_5, AttributeSet var4_6) {
        block76: {
            block74: {
                block75: {
                    block73: {
                        block72: {
                            if (this.p0 == null) {
                                var1_1 = c.a.j;
                                var8_7 = this.v;
                                if ((var1_1 = var8_7.obtainStyledAttributes((int[])var1_1).getString(116)) == null) {
                                    var1_1 = new f0();
lbl6:
                                    // 2 sources

                                    while (true) {
                                        this.p0 = var1_1;
                                        break block72;
                                        break;
                                    }
                                }
                                try {
                                    this.p0 = (f0)var8_7.getClassLoader().loadClass((String)var1_1).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                                }
                                catch (Throwable var9_8) {
                                    var8_7 = new StringBuilder("Failed to instantiate custom view inflater ");
                                    var8_7.append((String)var1_1);
                                    var8_7.append(". Falling back to default.");
                                    Log.i((String)"AppCompatDelegate", (String)var8_7.toString(), (Throwable)var9_8);
                                    var1_1 = new f0();
                                    ** continue;
                                }
                            }
                        }
                        var11_10 = this.p0;
                        var5_11 = e4.a;
                        var11_10.getClass();
                        var1_1 = var3_5.obtainStyledAttributes(var4_6, c.a.z, 0, 0);
                        var5_11 = 4;
                        var6_12 = var1_1.getResourceId(4, 0);
                        if (var6_12 != 0) {
                            Log.i((String)"AppCompatViewInflater", (String)"app:theme is now deprecated. Please move to using android:theme instead.");
                        }
                        var1_1.recycle();
                        var8_7 = var6_12 != 0 && (var3_5 instanceof f == false || ((f)var3_5).a != var6_12) ? new f((Context)var3_5, var6_12) : var3_5;
                        var2_4.getClass();
                        tmp = -1;
                        switch (var2_4.hashCode()) {
                            case 2001146706: {
                                if (var2_4.equals("Button")) {
                                    tmp = 1;
                                    ** break;
                                }
                            }
lbl43:
                            // 30 sources

                            default: {
                                break;
                            }
                            case 1666676343: {
                                if (!var2_4.equals("EditText")) ** GOTO lbl43
                                tmp = 2;
                                ** break;
                            }
                            case 1601505219: {
                                if (!var2_4.equals("CheckBox")) ** GOTO lbl43
                                tmp = 3;
                                ** break;
                            }
                            case 1413872058: {
                                if (!var2_4.equals("AutoCompleteTextView")) ** GOTO lbl43
                                tmp = 4;
                                ** break;
                            }
                            case 1125864064: {
                                if (!var2_4.equals("ImageView")) ** GOTO lbl43
                                tmp = 5;
                                ** break;
                            }
                            case 799298502: {
                                if (!var2_4.equals("ToggleButton")) ** GOTO lbl43
                                tmp = 6;
                                ** break;
                            }
                            case 776382189: {
                                if (!var2_4.equals("RadioButton")) ** GOTO lbl43
                                tmp = 7;
                                ** break;
                            }
                            case -339785223: {
                                if (!var2_4.equals("Spinner")) ** GOTO lbl43
                                tmp = 8;
                                ** break;
                            }
                            case -658531749: {
                                if (!var2_4.equals("SeekBar")) ** GOTO lbl43
                                tmp = 9;
                                ** break;
                            }
                            case -937446323: {
                                if (!var2_4.equals("ImageButton")) ** GOTO lbl43
                                tmp = 10;
                                ** break;
                            }
                            case -938935918: {
                                if (!var2_4.equals("TextView")) ** GOTO lbl43
                                tmp = 11;
                                ** break;
                            }
                            case -1346021293: {
                                if (!var2_4.equals("MultiAutoCompleteTextView")) ** GOTO lbl43
                                tmp = 12;
                                ** break;
                            }
                            case -1455429095: {
                                if (!var2_4.equals("CheckedTextView")) ** GOTO lbl43
                                tmp = 13;
                                ** break;
                            }
                            case -1946472170: {
                                if (!var2_4.equals("RatingBar")) ** GOTO lbl43
                                tmp = 14;
                                ** break;
                            }
                        }
                        switch (tmp) {
                            default: {
                                var5_11 = -1;
                                break;
                            }
                            case 1: {
                                var5_11 = 13;
                                break;
                            }
                            case 2: {
                                var5_11 = 12;
                                break;
                            }
                            case 3: {
                                var5_11 = 11;
                                break;
                            }
                            case 4: {
                                var5_11 = 10;
                                break;
                            }
                            case 5: {
                                var5_11 = 9;
                                break;
                            }
                            case 6: {
                                var5_11 = 8;
                                break;
                            }
                            case 7: {
                                var5_11 = 7;
                                break;
                            }
                            case 8: {
                                var5_11 = 6;
                                break;
                            }
                            case 9: {
                                var5_11 = 5;
                                break;
                            }
                            case 11: {
                                var5_11 = 3;
                                break;
                            }
                            case 12: {
                                var5_11 = 2;
                                break;
                            }
                            case 13: {
                                var5_11 = 1;
                                break;
                            }
                            case 14: {
                                var5_11 = 0;
                                break;
                            }
                            case 10: 
                        }
                        var10_13 = null;
                        block35 : switch (var5_11) {
                            default: {
                                var1_1 = null;
                                break;
                            }
                            case 13: {
                                var1_1 = var11_10.b((Context)var8_7, var4_6);
lbl148:
                                // 5 sources

                                while (true) {
                                    var11_10.g((TextView)var1_1, (String)var2_4);
                                    break block35;
                                    break;
                                }
                            }
                            case 12: {
                                var1_1 = new y((Context)var8_7, var4_6);
                                break;
                            }
                            case 11: {
                                var1_1 = var11_10.c((Context)var8_7, var4_6);
                                ** GOTO lbl148
                            }
                            case 10: {
                                var1_1 = var11_10.a((Context)var8_7, var4_6);
                                ** GOTO lbl148
                            }
                            case 9: {
                                var1_1 = new j.c0((Context)var8_7, var4_6, 0);
                                break;
                            }
                            case 8: {
                                var1_1 = new n1((Context)var8_7, var4_6);
                                break;
                            }
                            case 7: {
                                var1_1 = var11_10.d((Context)var8_7, var4_6);
                                ** GOTO lbl148
                            }
                            case 6: {
                                var1_1 = new v0((Context)var8_7, var4_6);
                                break;
                            }
                            case 5: {
                                var1_1 = new j.k0((Context)var8_7, var4_6);
                                break;
                            }
                            case 4: {
                                var1_1 = new j.a0((Context)var8_7, var4_6, 2130903605);
                                break;
                            }
                            case 3: {
                                var1_1 = var11_10.e((Context)var8_7, var4_6);
                                ** continue;
                            }
                            case 2: {
                                var1_1 = new j.d0((Context)var8_7, var4_6);
                                break;
                            }
                            case 1: {
                                var1_1 = new j.u((Context)var8_7, var4_6);
                                break;
                            }
                            case 0: {
                                var1_1 = new i0((Context)var8_7, var4_6);
                            }
                        }
                        var9_9 /* !! */  = var1_1;
                        if (var1_1 != null) break block76;
                        var9_9 /* !! */  = var1_1;
                        if (var3_5 == var8_7) break block76;
                        var3_5 = var11_10.a;
                        var1_1 = var2_4;
                        if (var2_4.equals("view")) {
                            var1_1 = var4_6.getAttributeValue(null, "class");
                        }
                        var3_5[0] = var8_7;
                        var3_5[1] = var4_6;
                        try {
                            if (-1 == var1_1.indexOf(46)) {
                                var5_11 = 0;
                                while (true) {
                                    var2_4 = d.f0.g;
                                    if (var5_11 >= 3) break block73;
                                    if ((var2_4 = var11_10.f((Context)var8_7, (String)var1_1, (String)var2_4[var5_11])) != null) {
                                        var3_5[0] = null;
                                        var3_5[1] = null;
                                        var1_1 = var2_4;
                                        break block74;
                                    }
                                    ++var5_11;
                                }
                            }
                            ** GOTO lbl-1000
                        }
                        catch (Throwable var1_2) {
                            break block75;
                        }
                        catch (Exception var1_3) {
                            var3_5[0] = null;
                            var3_5[1] = null;
                            var1_1 = var10_13;
                            break block74;
                        }
                    }
                    var3_5[0] = null;
                    var3_5[1] = null;
                    var1_1 = var10_13;
                    break block74;
lbl-1000:
                    // 1 sources

                    {
                        var1_1 = var11_10.f((Context)var8_7, (String)var1_1, null);
                        var3_5[0] = null;
                        var3_5[1] = null;
                        break block74;
                    }
                }
                var3_5[0] = null;
                var3_5[1] = null;
                throw var1_2;
            }
            var9_9 /* !! */  = var1_1;
        }
        if (var9_9 /* !! */  == null) return var9_9 /* !! */ ;
        var1_1 = var9_9 /* !! */ .getContext();
        if (var1_1 instanceof ContextWrapper) {
            var2_4 = y0.a;
            if (r2.g0.a((View)var9_9 /* !! */ )) {
                var2_4 = (var1_1 = var1_1.obtainStyledAttributes(var4_6, d.f0.c)).getString(0);
                if (var2_4 != null) {
                    var9_9 /* !! */ .setOnClickListener((View.OnClickListener)new e0(var9_9 /* !! */ , (String)var2_4));
                }
                var1_1.recycle();
            }
        }
        if (Build.VERSION.SDK_INT > 28) {
            return var9_9 /* !! */ ;
        }
        var1_1 = var8_7.obtainStyledAttributes(var4_6, d.f0.d);
        if (var1_1.hasValue(0)) {
            var7_14 = var1_1.getBoolean(0, false);
            var2_4 = y0.a;
            new d0(2131296863, 3).b(var9_9 /* !! */ , (Object)var7_14);
        }
        var1_1.recycle();
        var1_1 = var8_7.obtainStyledAttributes(var4_6, d.f0.e);
        if (var1_1.hasValue(0)) {
            y0.q((View)var9_9 /* !! */ , (CharSequence)var1_1.getString(0));
        }
        var1_1.recycle();
        var2_4 = var8_7.obtainStyledAttributes(var4_6, d.f0.f);
        if (var2_4.hasValue(0)) {
            var7_14 = var2_4.getBoolean(0, false);
            var1_1 = y0.a;
            new d0(2131296868, 0).b(var9_9 /* !! */ , (Object)var7_14);
        }
        var2_4.recycle();
        return var9_9 /* !! */ ;
    }

    public final View onCreateView(String string, Context context, AttributeSet attributeSet) {
        return this.onCreateView(null, string, context, attributeSet);
    }

    public final void p(int n, b0 b02, o callback) {
        b0 b03 = b02;
        Window.Callback callback2 = callback;
        if (callback == null) {
            b0 b04 = b02;
            if (b02 == null) {
                b04 = b02;
                if (n >= 0) {
                    callback2 = this.W;
                    b04 = b02;
                    if (n < ((Window.Callback)callback2).length) {
                        b04 = callback2[n];
                    }
                }
            }
            b03 = b04;
            callback2 = callback;
            if (b04 != null) {
                callback2 = b04.h;
                b03 = b04;
            }
        }
        if (b03 != null && !b03.m) {
            return;
        }
        if (!this.b0) {
            b02 = this.x;
            callback = this.w.getCallback();
            b02.getClass();
            try {
                b02.w = true;
                callback.onPanelClosed(n, (Menu)callback2);
            }
            finally {
                b02.w = false;
            }
        }
    }

    public final void q(o o2) {
        if (this.V) {
            return;
        }
        this.V = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout)this.C;
        actionBarOverlayLayout.k();
        actionBarOverlayLayout = ((z3)actionBarOverlayLayout.w).a.s;
        if (actionBarOverlayLayout != null && (actionBarOverlayLayout = actionBarOverlayLayout.L) != null) {
            actionBarOverlayLayout.i();
            actionBarOverlayLayout = actionBarOverlayLayout.L;
            if (actionBarOverlayLayout != null && actionBarOverlayLayout.b()) {
                actionBarOverlayLayout.j.dismiss();
            }
        }
        if ((actionBarOverlayLayout = this.w.getCallback()) != null && !this.b0) {
            actionBarOverlayLayout.onPanelClosed(108, (Menu)o2);
        }
        this.V = false;
    }

    public final void r(b0 b02, boolean bl) {
        a0 a02;
        p1 p12;
        if (bl && b02.a == 0 && (p12 = this.C) != null) {
            p12 = (ActionBarOverlayLayout)p12;
            p12.k();
            if (((z3)p12.w).a.q()) {
                this.q(b02.h);
                return;
            }
        }
        if ((p12 = (WindowManager)this.v.getSystemService("window")) != null && b02.m && (a02 = b02.e) != null) {
            p12.removeView((View)a02);
            if (bl) {
                this.p(b02.a, b02, null);
            }
        }
        b02.k = false;
        b02.l = false;
        b02.m = false;
        b02.f = null;
        b02.n = true;
        if (this.X == b02) {
            this.X = null;
        }
    }

    /*
     * Unable to fully structure code
     */
    public final boolean t(KeyEvent var1_1) {
        block20: {
            block24: {
                block29: {
                    block28: {
                        block30: {
                            block31: {
                                block26: {
                                    block27: {
                                        block25: {
                                            block21: {
                                                block23: {
                                                    block22: {
                                                        var6_3 = this.u;
                                                        var4_4 = var6_3 instanceof l;
                                                        var5_5 = true;
                                                        var3_6 = true;
                                                        if ((var4_4 || var6_3 instanceof m) && (var6_3 = this.w.getDecorView()) != null && d.t((View)var6_3, (KeyEvent)var1_1)) {
                                                            return true;
                                                        }
                                                        if (var1_1.getKeyCode() == 82) {
                                                            var6_3 = this.x;
                                                            var7_7 = this.w.getCallback();
                                                            var6_3.getClass();
                                                            try {
                                                                var6_3.v = true;
                                                                var4_4 = var7_7.dispatchKeyEvent(var1_1);
                                                                if (var4_4) {
                                                                    return true;
                                                                }
                                                            }
                                                            finally {
                                                                var6_3.v = false;
                                                            }
                                                        }
                                                        var2_8 = var1_1.getKeyCode();
                                                        if (var1_1.getAction() != 0) break block21;
                                                        if (var2_8 == 4) break block22;
                                                        if (var2_8 != 82) break block23;
                                                        var3_6 = var5_5;
                                                        if (var1_1.getRepeatCount() == 0) {
                                                            var6_3 = this.y(0);
                                                            var3_6 = var5_5;
                                                            if (!var6_3.m) {
                                                                this.E((b0)var6_3, var1_1);
                                                                var3_6 = var5_5;
                                                            }
                                                        }
                                                        break block20;
                                                    }
                                                    if ((var1_1.getFlags() & 128) == 0) {
                                                        var3_6 = false;
                                                    }
                                                    this.Y = var3_6;
                                                }
lbl40:
                                                // 3 sources

                                                while (true) {
                                                    var3_6 = false;
                                                    break block20;
                                                    break;
                                                }
                                            }
                                            if (var2_8 == 4) break block24;
                                            if (var2_8 != 82) ** GOTO lbl40
                                            if (this.F == null) break block25;
                                            var3_6 = var5_5;
                                            break block20;
                                        }
                                        var7_7 = this.y(0);
                                        var8_9 = this.C;
                                        var6_3 = this.v;
                                        if (var8_9 == null) break block26;
                                        var8_9 = (ActionBarOverlayLayout)var8_9;
                                        var8_9.k();
                                        var8_9 = ((z3)var8_9.w).a;
                                        if (var8_9.getVisibility() != 0 || (var8_9 = var8_9.s) == null || !var8_9.K || ViewConfiguration.get((Context)var6_3).hasPermanentMenuKey()) break block26;
                                        var8_9 = (ActionBarOverlayLayout)this.C;
                                        var8_9.k();
                                        if (((z3)var8_9.w).a.q()) break block27;
                                        var3_6 = var5_5;
                                        if (this.b0) break block20;
                                        var3_6 = var5_5;
                                        if (!this.E((b0)var7_7, var1_1)) break block20;
                                        var1_1 = (ActionBarOverlayLayout)this.C;
                                        var1_1.k();
                                        var4_4 = ((z3)var1_1.w).a.w();
                                        break block28;
                                    }
                                    var1_1 = (ActionBarOverlayLayout)this.C;
                                    var1_1.k();
                                    var1_1 = ((z3)var1_1.w).a.s;
                                    var3_6 = var5_5;
                                    if (var1_1 == null) break block20;
                                    var1_1 = var1_1.L;
                                    var3_6 = var5_5;
                                    if (var1_1 == null) break block20;
                                    var3_6 = var5_5;
                                    if (!var1_1.i()) break block20;
                                    break block29;
                                }
                                if ((var4_4 = var7_7.m) || var7_7.l) break block30;
                                var3_6 = var5_5;
                                if (!var7_7.k) break block20;
                                if (!var7_7.o) break block31;
                                var7_7.k = false;
                                var3_6 = var5_5;
                                if (!this.E((b0)var7_7, var1_1)) break block20;
                            }
                            this.C((b0)var7_7, var1_1);
                            break block29;
                        }
                        this.r((b0)var7_7, true);
                    }
                    var3_6 = var5_5;
                    if (!var4_4) break block20;
                }
                var1_1 = (AudioManager)var6_3.getApplicationContext().getSystemService("audio");
                if (var1_1 != null) {
                    var1_1.playSoundEffect(0);
                    var3_6 = var5_5;
                } else {
                    Log.w((String)"AppCompatDelegate", (String)"Couldn't get audio manager");
                    var3_6 = var5_5;
                }
                break block20;
            }
            var4_4 = this.Y;
            this.Y = false;
            var1_1 = this.y(0);
            if (var1_1.m) {
                var3_6 = var5_5;
                if (!var4_4) {
                    this.r((b0)var1_1, true);
                    var3_6 = var5_5;
                }
            } else {
                var1_1 = this.F;
                if (var1_1 != null) {
                    var1_1.a();
                    var3_6 = var5_5;
                } else {
                    this.z();
                    var1_1 = this.z;
                    if (var1_1 != null && var1_1.b()) ** break;
                    ** continue;
                    var3_6 = var5_5;
                }
            }
        }
        return var3_6;
    }

    public final void u(int n) {
        b0 b02 = this.y(n);
        if (b02.h != null) {
            Bundle bundle = new Bundle();
            b02.h.t(bundle);
            if (bundle.size() > 0) {
                b02.p = bundle;
            }
            b02.h.w();
            b02.h.clear();
        }
        b02.o = true;
        b02.n = true;
        if ((n == 108 || n == 0) && this.C != null) {
            b02 = this.y(0);
            b02.k = false;
            this.E(b02, null);
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void v() {
        WeakHashMap weakHashMap;
        int n;
        Object object;
        Object object2;
        int[] nArray;
        Context context;
        block32: {
            block31: {
                block35: {
                    block33: {
                        block34: {
                            if (this.K) return;
                            context = this.v;
                            nArray = c.a.j;
                            object2 = context.obtainStyledAttributes(nArray);
                            if (!object2.hasValue(117)) {
                                object2.recycle();
                                throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
                            }
                            if (object2.getBoolean(126, false)) {
                                this.g(1);
                            } else if (object2.getBoolean(117, false)) {
                                this.g(108);
                            }
                            if (object2.getBoolean(118, false)) {
                                this.g(109);
                            }
                            if (object2.getBoolean(119, false)) {
                                this.g(10);
                            }
                            this.T = object2.getBoolean(0, false);
                            object2.recycle();
                            this.w();
                            this.w.getDecorView();
                            object2 = LayoutInflater.from((Context)context);
                            if (this.U) break block33;
                            if (!this.T) break block34;
                            object2 = (ViewGroup)object2.inflate(2131492876, null);
                            this.R = false;
                            this.Q = false;
                            break block35;
                        }
                        if (this.Q) {
                            object2 = new TypedValue();
                            context.getTheme().resolveAttribute(2130903052, (TypedValue)object2, true);
                            object2 = ((TypedValue)object2).resourceId != 0 ? new f(context, ((TypedValue)object2).resourceId) : context;
                            object = (ViewGroup)LayoutInflater.from((Context)object2).inflate(2131492887, null);
                            object2 = (p1)object.findViewById(2131296443);
                            this.C = object2;
                            object2.setWindowCallback(this.w.getCallback());
                            if (this.R) {
                                ((ActionBarOverlayLayout)this.C).j(109);
                            }
                            if (this.O) {
                                ((ActionBarOverlayLayout)this.C).j(2);
                            }
                            object2 = object;
                            if (this.P) {
                                ((ActionBarOverlayLayout)this.C).j(5);
                                object2 = object;
                            }
                            break block35;
                        } else {
                            object2 = null;
                        }
                        break block35;
                    }
                    n = this.S ? 2131492886 : 2131492885;
                    object2 = (ViewGroup)object2.inflate(n, null);
                }
                if (object2 == null) {
                    object2 = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
                    ((StringBuilder)object2).append(this.Q);
                    ((StringBuilder)object2).append(", windowActionBarOverlay: ");
                    ((StringBuilder)object2).append(this.R);
                    ((StringBuilder)object2).append(", android:windowIsFloating: ");
                    ((StringBuilder)object2).append(this.T);
                    ((StringBuilder)object2).append(", windowActionModeOverlay: ");
                    ((StringBuilder)object2).append(this.S);
                    ((StringBuilder)object2).append(", windowNoTitle: ");
                    ((StringBuilder)object2).append(this.U);
                    ((StringBuilder)object2).append(" }");
                    throw new IllegalArgumentException(((StringBuilder)object2).toString());
                }
                object = new t(this, 0);
                weakHashMap = y0.a;
                r2.n0.u((View)object2, (r2.y)object);
                if (this.C == null) {
                    this.M = (TextView)object2.findViewById(2131296893);
                }
                object = g4.a;
                try {
                    object = object2.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
                    if (((AccessibleObject)object).isAccessible()) break block31;
                    ((AccessibleObject)object).setAccessible(true);
                }
                catch (IllegalAccessException illegalAccessException) {
                }
                catch (InvocationTargetException invocationTargetException) {
                }
            }
            ((Method)object).invoke(object2, new Object[0]);
            break block32;
            catch (NoSuchMethodException noSuchMethodException) {
                Log.d((String)"ViewUtils", (String)"Could not find method makeOptionalFitsSystemWindows. Oh well...");
                break block32;
            }
            Log.d((String)"ViewUtils", (String)"Could not invoke makeOptionalFitsSystemWindows", (Throwable)object);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout)object2.findViewById(2131296308);
        weakHashMap = (ViewGroup)this.w.findViewById(0x1020002);
        if (weakHashMap != null) {
            while (weakHashMap.getChildCount() > 0) {
                object = weakHashMap.getChildAt(0);
                weakHashMap.removeViewAt(0);
                contentFrameLayout.addView((View)object);
            }
            weakHashMap.setId(-1);
            contentFrameLayout.setId(0x1020002);
            if (weakHashMap instanceof FrameLayout) {
                ((FrameLayout)weakHashMap).setForeground(null);
            }
        }
        this.w.setContentView((View)object2);
        contentFrameLayout.setAttachListener((o1)new t(this, 2));
        this.L = object2;
        object2 = this.u;
        object2 = object2 instanceof Activity ? ((Activity)object2).getTitle() : this.B;
        if (!TextUtils.isEmpty((CharSequence)object2)) {
            object = this.C;
            if (object != null) {
                object.setWindowTitle((CharSequence)object2);
            } else {
                object = this.z;
                if (object != null) {
                    object.n((CharSequence)object2);
                } else {
                    object = this.M;
                    if (object != null) {
                        object.setText((CharSequence)object2);
                    }
                }
            }
        }
        object2 = (ContentFrameLayout)this.L.findViewById(0x1020002);
        object = this.w.getDecorView();
        int n2 = object.getPaddingLeft();
        int n3 = object.getPaddingTop();
        n = object.getPaddingRight();
        int n4 = object.getPaddingBottom();
        ((ContentFrameLayout)object2).y.set(n2, n3, n, n4);
        object = y0.a;
        if (r2.k0.c((View)object2)) {
            object2.requestLayout();
        }
        object = context.obtainStyledAttributes(nArray);
        object.getValue(124, object2.getMinWidthMajor());
        object.getValue(125, object2.getMinWidthMinor());
        if (object.hasValue(122)) {
            object.getValue(122, object2.getFixedWidthMajor());
        }
        if (object.hasValue(123)) {
            object.getValue(123, object2.getFixedWidthMinor());
        }
        if (object.hasValue(120)) {
            object.getValue(120, object2.getFixedHeightMajor());
        }
        if (object.hasValue(121)) {
            object.getValue(121, object2.getFixedHeightMinor());
        }
        object.recycle();
        object2.requestLayout();
        this.K = true;
        object2 = this.y(0);
        if (this.b0) return;
        if (((b0)object2).h != null) return;
        this.A(108);
    }

    public final void w() {
        Object object;
        if (this.w == null && (object = this.u) instanceof Activity) {
            this.o(((Activity)object).getWindow());
        }
        if (this.w != null) {
            return;
        }
        throw new IllegalStateException("We have not been given a Window");
    }

    public final z x(Context context) {
        if (this.h0 == null) {
            if (e.w == null) {
                context = context.getApplicationContext();
                e.w = new e(context, (LocationManager)context.getSystemService("location"));
            }
            this.h0 = new x(this, e.w);
        }
        return this.h0;
    }

    public final b0 y(int n) {
        b0 b02;
        b0 b03;
        Object object;
        block6: {
            block5: {
                object = this.W;
                if (object == null) break block5;
                b03 = object;
                if (((b0[])object).length > n) break block6;
            }
            b03 = new b0[n + 1];
            if (object != null) {
                System.arraycopy(object, 0, b03, 0, ((b0)object).length);
            }
            this.W = b03;
        }
        object = b02 = b03[n];
        if (b02 == null) {
            object = new Object();
            object.a = n;
            object.n = false;
            b03[n] = object;
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void z() {
        Object object;
        block6: {
            block5: {
                block4: {
                    this.v();
                    if (!this.Q) return;
                    if (this.z != null) {
                        return;
                    }
                    object = this.u;
                    if (!(object instanceof Activity)) break block4;
                    object = new p0((Activity)object, this.R);
                    break block5;
                }
                if (!(object instanceof Dialog)) break block6;
                object = new p0((Dialog)object);
            }
            this.z = object;
        }
        object = this.z;
        if (object == null) return;
        object.l(this.m0);
    }
}
