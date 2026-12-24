package i;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends o implements SubMenu {
    public final q A;
    public final o z;

    public i0(Context context, o oVar, q qVar) {
        super(context);
        this.z = oVar;
        this.A = qVar;
    }

    @Override // i.o
    public final boolean d(q qVar) {
        return this.z.d(qVar);
    }

    @Override // i.o
    public final boolean e(o oVar, MenuItem menuItem) {
        return super.e(oVar, menuItem) || this.z.e(oVar, menuItem);
    }

    @Override // i.o
    public final boolean f(q qVar) {
        return this.z.f(qVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // i.o
    public final String j() {
        q qVar = this.A;
        int i9 = qVar != null ? qVar.f5104a : 0;
        if (i9 == 0) {
            return null;
        }
        return a2.a.k("android:menu:actionviewstates:", i9);
    }

    @Override // i.o
    public final o k() {
        return this.z.k();
    }

    @Override // i.o
    public final boolean m() {
        return this.z.m();
    }

    @Override // i.o
    public final boolean n() {
        return this.z.n();
    }

    @Override // i.o
    public final boolean o() {
        return this.z.o();
    }

    @Override // i.o, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i9) {
        u(0, null, i9, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i9) {
        u(i9, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i9) {
        this.A.setIcon(i9);
        return this;
    }

    @Override // i.o, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }
}
