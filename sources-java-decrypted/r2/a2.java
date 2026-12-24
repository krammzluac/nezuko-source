package r2;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class a2 extends f2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f7814h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f7815i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Class f7816j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Field f7817k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f7818l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f7819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k2.c[] f7820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k2.c f7821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i2 f7822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k2.c f7823g;

    public a2(i2 i2Var, WindowInsets windowInsets) {
        super(i2Var);
        this.f7821e = null;
        this.f7819c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private k2.c r(int i9, boolean z) {
        k2.c cVarA = k2.c.f5897e;
        for (int i10 = 1; i10 <= 256; i10 <<= 1) {
            if ((i9 & i10) != 0) {
                cVarA = k2.c.a(cVarA, s(i10, z));
            }
        }
        return cVarA;
    }

    private k2.c t() {
        i2 i2Var = this.f7822f;
        return i2Var != null ? i2Var.f7859a.h() : k2.c.f5897e;
    }

    private k2.c u(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f7814h) {
            v();
        }
        Method method = f7815i;
        if (method != null && f7816j != null && f7817k != null) {
            try {
                Object objInvoke = method.invoke(view, new Object[0]);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f7817k.get(f7818l.get(objInvoke));
                if (rect != null) {
                    return k2.c.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e9) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e9.getMessage(), e9);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void v() {
        try {
            f7815i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f7816j = cls;
            f7817k = cls.getDeclaredField("mVisibleInsets");
            f7818l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f7817k.setAccessible(true);
            f7818l.setAccessible(true);
        } catch (ReflectiveOperationException e9) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e9.getMessage(), e9);
        }
        f7814h = true;
    }

    @Override // r2.f2
    public void d(View view) {
        k2.c cVarU = u(view);
        if (cVarU == null) {
            cVarU = k2.c.f5897e;
        }
        w(cVarU);
    }

    @Override // r2.f2
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f7823g, ((a2) obj).f7823g);
        }
        return false;
    }

    @Override // r2.f2
    public k2.c f(int i9) {
        return r(i9, false);
    }

    @Override // r2.f2
    public final k2.c j() {
        if (this.f7821e == null) {
            WindowInsets windowInsets = this.f7819c;
            this.f7821e = k2.c.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f7821e;
    }

    @Override // r2.f2
    public i2 l(int i9, int i10, int i11, int i12) {
        z1 x1Var;
        i2 i2VarG = i2.g(null, this.f7819c);
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 30) {
            x1Var = new y1(i2VarG);
        } else {
            x1Var = i13 >= 29 ? new x1(i2VarG) : new w1(i2VarG);
        }
        x1Var.g(i2.e(j(), i9, i10, i11, i12));
        x1Var.e(i2.e(h(), i9, i10, i11, i12));
        return x1Var.b();
    }

    @Override // r2.f2
    public boolean n() {
        return this.f7819c.isRound();
    }

    @Override // r2.f2
    public void o(k2.c[] cVarArr) {
        this.f7820d = cVarArr;
    }

    @Override // r2.f2
    public void p(i2 i2Var) {
        this.f7822f = i2Var;
    }

    public k2.c s(int i9, boolean z) {
        k2.c cVarH;
        int i10;
        if (i9 == 1) {
            return z ? k2.c.b(0, Math.max(t().f5899b, j().f5899b), 0, 0) : k2.c.b(0, j().f5899b, 0, 0);
        }
        if (i9 == 2) {
            if (z) {
                k2.c cVarT = t();
                k2.c cVarH2 = h();
                return k2.c.b(Math.max(cVarT.f5898a, cVarH2.f5898a), 0, Math.max(cVarT.f5900c, cVarH2.f5900c), Math.max(cVarT.f5901d, cVarH2.f5901d));
            }
            k2.c cVarJ = j();
            i2 i2Var = this.f7822f;
            cVarH = i2Var != null ? i2Var.f7859a.h() : null;
            int iMin = cVarJ.f5901d;
            if (cVarH != null) {
                iMin = Math.min(iMin, cVarH.f5901d);
            }
            return k2.c.b(cVarJ.f5898a, 0, cVarJ.f5900c, iMin);
        }
        k2.c cVar = k2.c.f5897e;
        if (i9 == 8) {
            k2.c[] cVarArr = this.f7820d;
            cVarH = cVarArr != null ? cVarArr[s4.h.O(8)] : null;
            if (cVarH != null) {
                return cVarH;
            }
            k2.c cVarJ2 = j();
            k2.c cVarT2 = t();
            int i11 = cVarJ2.f5901d;
            if (i11 > cVarT2.f5901d) {
                return k2.c.b(0, 0, 0, i11);
            }
            k2.c cVar2 = this.f7823g;
            return (cVar2 == null || cVar2.equals(cVar) || (i10 = this.f7823g.f5901d) <= cVarT2.f5901d) ? cVar : k2.c.b(0, 0, 0, i10);
        }
        if (i9 == 16) {
            return i();
        }
        if (i9 == 32) {
            return g();
        }
        if (i9 == 64) {
            return k();
        }
        if (i9 != 128) {
            return cVar;
        }
        i2 i2Var2 = this.f7822f;
        j jVarE = i2Var2 != null ? i2Var2.f7859a.e() : e();
        if (jVarE == null) {
            return cVar;
        }
        int i12 = Build.VERSION.SDK_INT;
        DisplayCutout displayCutout = jVarE.f7860a;
        return k2.c.b(i12 >= 28 ? i.d(displayCutout) : 0, i12 >= 28 ? i.f(displayCutout) : 0, i12 >= 28 ? i.e(displayCutout) : 0, i12 >= 28 ? i.c(displayCutout) : 0);
    }

    public void w(k2.c cVar) {
        this.f7823g = cVar;
    }
}
