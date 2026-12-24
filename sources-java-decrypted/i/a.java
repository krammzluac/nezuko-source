package i;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a implements m2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f5006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f5007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Intent f5008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f5009d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char f5011f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f5013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f5014i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f5015j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f5016k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5010e = 4096;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5012g = 4096;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f5017l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f5018m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5019n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5020o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5021p = 16;

    public a(Context context, CharSequence charSequence) {
        this.f5014i = context;
        this.f5006a = charSequence;
    }

    @Override // m2.b
    public final m2.b a(r rVar) {
        throw new UnsupportedOperationException();
    }

    @Override // m2.b
    public final r b() {
        return null;
    }

    public final void c() {
        Drawable drawable = this.f5013h;
        if (drawable != null) {
            if (this.f5019n || this.f5020o) {
                Drawable drawableS0 = s4.h.s0(drawable);
                this.f5013h = drawableS0;
                Drawable drawableMutate = drawableS0.mutate();
                this.f5013h = drawableMutate;
                if (this.f5019n) {
                    l2.b.h(drawableMutate, this.f5017l);
                }
                if (this.f5020o) {
                    l2.b.i(this.f5013h, this.f5018m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // m2.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f5012g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f5011f;
    }

    @Override // m2.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f5015j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f5013h;
    }

    @Override // m2.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f5017l;
    }

    @Override // m2.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f5018m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f5008c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // m2.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f5010e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f5009d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f5006a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f5007b;
        return charSequence != null ? charSequence : this.f5006a;
    }

    @Override // m2.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f5016k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f5021p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f5021p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f5021p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f5021p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i9) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c9) {
        this.f5011f = Character.toLowerCase(c9);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        this.f5021p = (z ? 1 : 0) | (this.f5021p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        this.f5021p = (z ? 2 : 0) | (this.f5021p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f5015j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        this.f5021p = (z ? 16 : 0) | (this.f5021p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i9) {
        Context context = this.f5014i;
        Object obj = i2.h.f5223a;
        this.f5013h = i2.c.b(context, i9);
        c();
        return this;
    }

    @Override // m2.b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f5017l = colorStateList;
        this.f5019n = true;
        c();
        return this;
    }

    @Override // m2.b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f5018m = mode;
        this.f5020o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f5008c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c9) {
        this.f5009d = c9;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c9, char c10) {
        this.f5009d = c9;
        this.f5011f = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i9) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i9) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i9) {
        this.f5006a = this.f5014i.getResources().getString(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f5007b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f5016k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        this.f5021p = (this.f5021p & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // m2.b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c9, int i9) {
        this.f5011f = Character.toLowerCase(c9);
        this.f5012g = KeyEvent.normalizeMetaState(i9);
        return this;
    }

    @Override // m2.b, android.view.MenuItem
    public final m2.b setContentDescription(CharSequence charSequence) {
        this.f5015j = charSequence;
        return this;
    }

    @Override // m2.b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c9, int i9) {
        this.f5009d = c9;
        this.f5010e = KeyEvent.normalizeMetaState(i9);
        return this;
    }

    @Override // m2.b, android.view.MenuItem
    public final MenuItem setShortcut(char c9, char c10, int i9, int i10) {
        this.f5009d = c9;
        this.f5010e = KeyEvent.normalizeMetaState(i9);
        this.f5011f = Character.toLowerCase(c10);
        this.f5012g = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f5006a = charSequence;
        return this;
    }

    @Override // m2.b, android.view.MenuItem
    public final m2.b setTooltipText(CharSequence charSequence) {
        this.f5016k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f5013h = drawable;
        c();
        return this;
    }
}
