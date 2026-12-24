package h;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import i.r;
import i.w;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import r2.s;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ l E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Menu f4742a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f4752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f4753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4754m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public char f4755n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4756o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public char f4757p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4758q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4759r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4760s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4761t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4762u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4763v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4764w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f4765x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f4766y;
    public r z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4743b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4744c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4745d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4746e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4747f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4748g = true;

    public k(l lVar, Menu menu) {
        this.E = lVar;
        this.f4742a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.f4771c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e9) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e9);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z = false;
        menuItem.setChecked(this.f4760s).setVisible(this.f4761t).setEnabled(this.f4762u).setCheckable(this.f4759r >= 1).setTitleCondensed(this.f4753l).setIcon(this.f4754m);
        int i9 = this.f4763v;
        if (i9 >= 0) {
            menuItem.setShowAsAction(i9);
        }
        String str = this.f4766y;
        l lVar = this.E;
        if (str != null) {
            if (lVar.f4771c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (lVar.f4772d == null) {
                lVar.f4772d = l.a(lVar.f4771c);
            }
            Object obj = lVar.f4772d;
            String str2 = this.f4766y;
            j jVar = new j();
            jVar.f4740a = obj;
            Class<?> cls = obj.getClass();
            try {
                jVar.f4741b = cls.getMethod(str2, j.f4739c);
                menuItem.setOnMenuItemClickListener(jVar);
            } catch (Exception e9) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str2 + " in class " + cls.getName());
                inflateException.initCause(e9);
                throw inflateException;
            }
        }
        if (this.f4759r >= 2) {
            if (menuItem instanceof i.q) {
                i.q qVar = (i.q) menuItem;
                qVar.f5127x = (qVar.f5127x & (-5)) | 4;
            } else if (menuItem instanceof w) {
                w wVar = (w) menuItem;
                try {
                    Method method = wVar.f5138e;
                    m2.b bVar = wVar.f5137d;
                    if (method == null) {
                        wVar.f5138e = bVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    wVar.f5138e.invoke(bVar, Boolean.TRUE);
                } catch (Exception e10) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e10);
                }
            }
        }
        String str3 = this.f4765x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, l.f4767e, lVar.f4769a));
            z = true;
        }
        int i10 = this.f4764w;
        if (i10 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i10);
            }
        }
        r rVar = this.z;
        if (rVar != null) {
            if (menuItem instanceof m2.b) {
                ((m2.b) menuItem).a(rVar);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z8 = menuItem instanceof m2.b;
        if (z8) {
            ((m2.b) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            s.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z8) {
            ((m2.b) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            s.m(menuItem, charSequence2);
        }
        char c9 = this.f4755n;
        int i11 = this.f4756o;
        if (z8) {
            ((m2.b) menuItem).setAlphabeticShortcut(c9, i11);
        } else if (Build.VERSION.SDK_INT >= 26) {
            s.g(menuItem, c9, i11);
        }
        char c10 = this.f4757p;
        int i12 = this.f4758q;
        if (z8) {
            ((m2.b) menuItem).setNumericShortcut(c10, i12);
        } else if (Build.VERSION.SDK_INT >= 26) {
            s.k(menuItem, c10, i12);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z8) {
                ((m2.b) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                s.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z8) {
                ((m2.b) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                s.i(menuItem, colorStateList);
            }
        }
    }
}
