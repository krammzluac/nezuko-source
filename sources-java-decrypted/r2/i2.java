package r2;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i2 f7858b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f2 f7859a;

    static {
        f7858b = Build.VERSION.SDK_INT >= 30 ? e2.f7838q : f2.f7850b;
    }

    public i2() {
        this.f7859a = new f2(this);
    }

    public static k2.c e(k2.c cVar, int i9, int i10, int i11, int i12) {
        int iMax = Math.max(0, cVar.f5898a - i9);
        int iMax2 = Math.max(0, cVar.f5899b - i10);
        int iMax3 = Math.max(0, cVar.f5900c - i11);
        int iMax4 = Math.max(0, cVar.f5901d - i12);
        return (iMax == i9 && iMax2 == i10 && iMax3 == i11 && iMax4 == i12) ? cVar : k2.c.b(iMax, iMax2, iMax3, iMax4);
    }

    public static i2 g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        i2 i2Var = new i2(windowInsets);
        if (view != null) {
            WeakHashMap weakHashMap = y0.f7923a;
            if (k0.b(view)) {
                i2 i2VarH = y0.h(view);
                f2 f2Var = i2Var.f7859a;
                f2Var.p(i2VarH);
                f2Var.d(view.getRootView());
            }
        }
        return i2Var;
    }

    public final int a() {
        return this.f7859a.j().f5901d;
    }

    public final int b() {
        return this.f7859a.j().f5898a;
    }

    public final int c() {
        return this.f7859a.j().f5900c;
    }

    public final int d() {
        return this.f7859a.j().f5899b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        return q2.b.a(this.f7859a, ((i2) obj).f7859a);
    }

    public final WindowInsets f() {
        f2 f2Var = this.f7859a;
        if (f2Var instanceof a2) {
            return ((a2) f2Var).f7819c;
        }
        return null;
    }

    public final int hashCode() {
        f2 f2Var = this.f7859a;
        if (f2Var == null) {
            return 0;
        }
        return f2Var.hashCode();
    }

    public i2(WindowInsets windowInsets) {
        int i9 = Build.VERSION.SDK_INT;
        this.f7859a = i9 >= 30 ? new e2(this, windowInsets) : i9 >= 29 ? new d2(this, windowInsets) : i9 >= 28 ? new c2(this, windowInsets) : new b2(this, windowInsets);
    }
}
