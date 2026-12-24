package d;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import j.o1;
import j.y1;
import java.util.WeakHashMap;
import r2.i2;
import r2.w1;
import r2.x1;
import r2.y0;
import r2.z1;

/* JADX INFO: loaded from: classes.dex */
public final class t implements r2.y, y1, o1, c, i.b0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3770s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c0 f3771t;

    public /* synthetic */ t(c0 c0Var, int i9) {
        this.f3770s = i9;
        this.f3771t = c0Var;
    }

    @Override // i.b0
    public final void a(i.o oVar, boolean z) {
        b0 b0Var;
        int i9 = this.f3770s;
        c0 c0Var = this.f3771t;
        switch (i9) {
            case 4:
                c0Var.q(oVar);
                break;
            default:
                i.o oVarK = oVar.k();
                int i10 = 0;
                boolean z8 = oVarK != oVar;
                if (z8) {
                    oVar = oVarK;
                }
                b0[] b0VarArr = c0Var.W;
                int length = b0VarArr != null ? b0VarArr.length : 0;
                while (true) {
                    if (i10 >= length) {
                        b0Var = null;
                    } else {
                        b0Var = b0VarArr[i10];
                        if (b0Var == null || b0Var.f3600h != oVar) {
                            i10++;
                        }
                    }
                }
                if (b0Var != null) {
                    if (!z8) {
                        c0Var.r(b0Var, z);
                    } else {
                        c0Var.p(b0Var.f3593a, b0Var, oVarK);
                        c0Var.r(b0Var, true);
                    }
                }
                break;
        }
    }

    @Override // i.b0
    public final boolean d(i.o oVar) {
        Window.Callback callback;
        int i9 = this.f3770s;
        c0 c0Var = this.f3771t;
        switch (i9) {
            case 4:
                Window.Callback callback2 = c0Var.f3631w.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, oVar);
                }
                break;
            default:
                if (oVar == oVar.k() && c0Var.Q && (callback = c0Var.f3631w.getCallback()) != null && !c0Var.f3614b0) {
                    callback.onMenuOpened(108, oVar);
                }
                break;
        }
        return true;
    }

    @Override // r2.y
    public final i2 f(View view, i2 i2Var) {
        z1 x1Var;
        int iD = i2Var.d();
        int iG = this.f3771t.G(i2Var, null);
        if (iD != iG) {
            int iB = i2Var.b();
            int iC = i2Var.c();
            int iA = i2Var.a();
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 30) {
                x1Var = new r2.y1(i2Var);
            } else {
                x1Var = i9 >= 29 ? new x1(i2Var) : new w1(i2Var);
            }
            x1Var.g(k2.c.b(iB, iG, iC, iA));
            i2Var = x1Var.b();
        }
        WeakHashMap weakHashMap = y0.f7923a;
        WindowInsets windowInsetsF = i2Var.f();
        if (windowInsetsF == null) {
            return i2Var;
        }
        WindowInsets windowInsetsB = r2.l0.b(view, windowInsetsF);
        return !windowInsetsB.equals(windowInsetsF) ? i2.g(view, windowInsetsB) : i2Var;
    }
}
