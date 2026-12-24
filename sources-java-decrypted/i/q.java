package i;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q implements m2.b {
    public r A;
    public MenuItem.OnActionExpandListener B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f5108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f5109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f5110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f5111h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f5113j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f5115l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final o f5117n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public i0 f5118o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f5119p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f5120q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f5121r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5128y;
    public View z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5112i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5114k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5116m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f5122s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f5123t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5124u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5125v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5126w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5127x = 16;
    public boolean C = false;

    public q(o oVar, int i9, int i10, int i11, int i12, CharSequence charSequence, int i13) {
        this.f5117n = oVar;
        this.f5104a = i10;
        this.f5105b = i9;
        this.f5106c = i11;
        this.f5107d = i12;
        this.f5108e = charSequence;
        this.f5128y = i13;
    }

    public static void c(StringBuilder sb, int i9, int i10, String str) {
        if ((i9 & i10) == i10) {
            sb.append(str);
        }
    }

    @Override // m2.b
    public final m2.b a(r rVar) {
        r rVar2 = this.A;
        if (rVar2 != null) {
            rVar2.getClass();
        }
        this.z = null;
        this.A = rVar;
        this.f5117n.p(true);
        r rVar3 = this.A;
        if (rVar3 != null) {
            rVar3.d(new d.g0(3, this));
        }
        return this;
    }

    @Override // m2.b
    public final r b() {
        return this.A;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f5128y & 8) == 0) {
            return false;
        }
        if (this.z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f5117n.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f5126w && (this.f5124u || this.f5125v)) {
            drawable = s4.h.s0(drawable).mutate();
            if (this.f5124u) {
                l2.b.h(drawable, this.f5122s);
            }
            if (this.f5125v) {
                l2.b.i(drawable, this.f5123t);
            }
            this.f5126w = false;
        }
        return drawable;
    }

    public final boolean e() {
        r rVar;
        if ((this.f5128y & 8) == 0) {
            return false;
        }
        if (this.z == null && (rVar = this.A) != null) {
            this.z = rVar.b(this);
        }
        return this.z != null;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f5117n.f(this);
        }
        return false;
    }

    public final boolean f() {
        return (this.f5127x & 32) == 32;
    }

    public final void g(boolean z) {
        this.f5127x = z ? this.f5127x | 32 : this.f5127x & (-33);
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.z;
        if (view != null) {
            return view;
        }
        r rVar = this.A;
        if (rVar == null) {
            return null;
        }
        View viewB = rVar.b(this);
        this.z = viewB;
        return viewB;
    }

    @Override // m2.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f5114k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f5113j;
    }

    @Override // m2.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f5120q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f5105b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f5115l;
        if (drawable != null) {
            return d(drawable);
        }
        int i9 = this.f5116m;
        if (i9 == 0) {
            return null;
        }
        Drawable drawableN = j7.h.n(this.f5117n.f5077a, i9);
        this.f5116m = 0;
        this.f5115l = drawableN;
        return d(drawableN);
    }

    @Override // m2.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f5122s;
    }

    @Override // m2.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f5123t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f5110g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f5104a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // m2.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f5112i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f5111h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f5106c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f5118o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f5108e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f5109f;
        return charSequence != null ? charSequence : this.f5108e;
    }

    @Override // m2.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f5121r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f5118o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f5127x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f5127x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f5127x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        r rVar = this.A;
        if (rVar == null || !rVar.c()) {
            return (this.f5127x & 8) == 0;
        }
        return (this.f5127x & 8) == 0 && this.A.a();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i9) {
        int i10;
        Context context = this.f5117n.f5077a;
        View viewInflate = LayoutInflater.from(context).inflate(i9, (ViewGroup) new LinearLayout(context), false);
        this.z = viewInflate;
        this.A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i10 = this.f5104a) > 0) {
            viewInflate.setId(i10);
        }
        o oVar = this.f5117n;
        oVar.f5087k = true;
        oVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c9) {
        if (this.f5113j == c9) {
            return this;
        }
        this.f5113j = Character.toLowerCase(c9);
        this.f5117n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        int i9 = this.f5127x;
        int i10 = (z ? 1 : 0) | (i9 & (-2));
        this.f5127x = i10;
        if (i9 != i10) {
            this.f5117n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        int i9 = this.f5127x;
        if ((i9 & 4) != 0) {
            o oVar = this.f5117n;
            oVar.getClass();
            ArrayList arrayList = oVar.f5082f;
            int size = arrayList.size();
            oVar.w();
            for (int i10 = 0; i10 < size; i10++) {
                q qVar = (q) arrayList.get(i10);
                if (qVar.f5105b == this.f5105b && (qVar.f5127x & 4) != 0 && qVar.isCheckable()) {
                    boolean z8 = qVar == this;
                    int i11 = qVar.f5127x;
                    int i12 = (z8 ? 2 : 0) | (i11 & (-3));
                    qVar.f5127x = i12;
                    if (i11 != i12) {
                        qVar.f5117n.p(false);
                    }
                }
            }
            oVar.v();
        } else {
            int i13 = (i9 & (-3)) | (z ? 2 : 0);
            this.f5127x = i13;
            if (i9 != i13) {
                this.f5117n.p(false);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        this.f5127x = z ? this.f5127x | 16 : this.f5127x & (-17);
        this.f5117n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i9) {
        this.f5115l = null;
        this.f5116m = i9;
        this.f5126w = true;
        this.f5117n.p(false);
        return this;
    }

    @Override // m2.b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f5122s = colorStateList;
        this.f5124u = true;
        this.f5126w = true;
        this.f5117n.p(false);
        return this;
    }

    @Override // m2.b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f5123t = mode;
        this.f5125v = true;
        this.f5126w = true;
        this.f5117n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f5110g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c9) {
        if (this.f5111h == c9) {
            return this;
        }
        this.f5111h = c9;
        this.f5117n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f5119p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c9, char c10) {
        this.f5111h = c9;
        this.f5113j = Character.toLowerCase(c10);
        this.f5117n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i9) {
        int i10 = i9 & 3;
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f5128y = i9;
        o oVar = this.f5117n;
        oVar.f5087k = true;
        oVar.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i9) {
        setShowAsAction(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i9) {
        setTitle(this.f5117n.f5077a.getString(i9));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f5109f = charSequence;
        this.f5117n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        int i9 = this.f5127x;
        int i10 = (z ? 0 : 8) | (i9 & (-9));
        this.f5127x = i10;
        if (i9 != i10) {
            o oVar = this.f5117n;
            oVar.f5084h = true;
            oVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f5108e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // m2.b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c9, int i9) {
        if (this.f5113j == c9 && this.f5114k == i9) {
            return this;
        }
        this.f5113j = Character.toLowerCase(c9);
        this.f5114k = KeyEvent.normalizeMetaState(i9);
        this.f5117n.p(false);
        return this;
    }

    @Override // m2.b, android.view.MenuItem
    public final m2.b setContentDescription(CharSequence charSequence) {
        this.f5120q = charSequence;
        this.f5117n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f5116m = 0;
        this.f5115l = drawable;
        this.f5126w = true;
        this.f5117n.p(false);
        return this;
    }

    @Override // m2.b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c9, int i9) {
        if (this.f5111h == c9 && this.f5112i == i9) {
            return this;
        }
        this.f5111h = c9;
        this.f5112i = KeyEvent.normalizeMetaState(i9);
        this.f5117n.p(false);
        return this;
    }

    @Override // m2.b, android.view.MenuItem
    public final MenuItem setShortcut(char c9, char c10, int i9, int i10) {
        this.f5111h = c9;
        this.f5112i = KeyEvent.normalizeMetaState(i9);
        this.f5113j = Character.toLowerCase(c10);
        this.f5114k = KeyEvent.normalizeMetaState(i10);
        this.f5117n.p(false);
        return this;
    }

    @Override // m2.b, android.view.MenuItem
    public final m2.b setTooltipText(CharSequence charSequence) {
        this.f5121r = charSequence;
        this.f5117n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f5108e = charSequence;
        this.f5117n.p(false);
        i0 i0Var = this.f5118o;
        if (i0Var != null) {
            i0Var.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i9;
        this.z = view;
        this.A = null;
        if (view != null && view.getId() == -1 && (i9 = this.f5104a) > 0) {
            view.setId(i9);
        }
        o oVar = this.f5117n;
        oVar.f5087k = true;
        oVar.p(true);
        return this;
    }
}
