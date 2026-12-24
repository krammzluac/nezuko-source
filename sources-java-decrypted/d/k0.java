package d;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import j.v3;
import j.z3;
import java.util.ArrayList;
import java.util.WeakHashMap;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z3 f3689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Window.Callback f3690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0 f3691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f3695g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.activity.f f3696h = new androidx.activity.f(1, this);

    public k0(Toolbar toolbar, CharSequence charSequence, w wVar) {
        i0 i0Var = new i0(this);
        toolbar.getClass();
        z3 z3Var = new z3(toolbar, false);
        this.f3689a = z3Var;
        wVar.getClass();
        this.f3690b = wVar;
        z3Var.f5604k = wVar;
        toolbar.setOnMenuItemClickListener(i0Var);
        if (!z3Var.f5600g) {
            z3Var.f5601h = charSequence;
            if ((z3Var.f5595b & 8) != 0) {
                Toolbar toolbar2 = z3Var.f5594a;
                toolbar2.setTitle(charSequence);
                if (z3Var.f5600g) {
                    y0.q(toolbar2.getRootView(), charSequence);
                }
            }
        }
        this.f3691c = new i0(this);
    }

    @Override // d.b
    public final boolean a() {
        j.m mVar;
        ActionMenuView actionMenuView = this.f3689a.f5594a.f694s;
        return (actionMenuView == null || (mVar = actionMenuView.L) == null || !mVar.i()) ? false : true;
    }

    @Override // d.b
    public final boolean b() {
        i.q qVar;
        v3 v3Var = this.f3689a.f5594a.f689h0;
        if (v3Var == null || (qVar = v3Var.f5540t) == null) {
            return false;
        }
        if (v3Var == null) {
            qVar = null;
        }
        if (qVar == null) {
            return true;
        }
        qVar.collapseActionView();
        return true;
    }

    @Override // d.b
    public final void c(boolean z) {
        if (z == this.f3694f) {
            return;
        }
        this.f3694f = z;
        ArrayList arrayList = this.f3695g;
        if (arrayList.size() <= 0) {
            return;
        }
        a2.a.v(arrayList.get(0));
        throw null;
    }

    @Override // d.b
    public final int d() {
        return this.f3689a.f5595b;
    }

    @Override // d.b
    public final Context e() {
        return this.f3689a.f5594a.getContext();
    }

    @Override // d.b
    public final boolean f() {
        z3 z3Var = this.f3689a;
        Toolbar toolbar = z3Var.f5594a;
        androidx.activity.f fVar = this.f3696h;
        toolbar.removeCallbacks(fVar);
        Toolbar toolbar2 = z3Var.f5594a;
        WeakHashMap weakHashMap = y0.f7923a;
        r2.h0.m(toolbar2, fVar);
        return true;
    }

    @Override // d.b
    public final void g() {
    }

    @Override // d.b
    public final void h() {
        this.f3689a.f5594a.removeCallbacks(this.f3696h);
    }

    @Override // d.b
    public final boolean i(int i9, KeyEvent keyEvent) {
        Menu menuP = p();
        if (menuP == null) {
            return false;
        }
        menuP.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuP.performShortcut(i9, keyEvent, 0);
    }

    @Override // d.b
    public final boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            k();
        }
        return true;
    }

    @Override // d.b
    public final boolean k() {
        return this.f3689a.f5594a.w();
    }

    @Override // d.b
    public final void l(boolean z) {
    }

    @Override // d.b
    public final void m(boolean z) {
    }

    @Override // d.b
    public final void n(CharSequence charSequence) {
        z3 z3Var = this.f3689a;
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

    public final Menu p() {
        boolean z = this.f3693e;
        z3 z3Var = this.f3689a;
        if (!z) {
            j0 j0Var = new j0(this);
            i0 i0Var = new i0(this);
            Toolbar toolbar = z3Var.f5594a;
            toolbar.f690i0 = j0Var;
            toolbar.f691j0 = i0Var;
            ActionMenuView actionMenuView = toolbar.f694s;
            if (actionMenuView != null) {
                actionMenuView.M = j0Var;
                actionMenuView.N = i0Var;
            }
            this.f3693e = true;
        }
        return z3Var.f5594a.getMenu();
    }
}
