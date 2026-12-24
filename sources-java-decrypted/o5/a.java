package o5;

import android.R;
import android.content.res.ColorStateList;
import i8.d;
import j.h0;
import v2.c;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[][] f6863y = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ColorStateList f6864w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f6865x;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f6864w == null) {
            int iA = d.A(this, com.nezukosamp.game.R.attr.colorControlActivated);
            int iA2 = d.A(this, com.nezukosamp.game.R.attr.colorOnSurface);
            int iA3 = d.A(this, com.nezukosamp.game.R.attr.colorSurface);
            this.f6864w = new ColorStateList(f6863y, new int[]{d.J(1.0f, iA3, iA), d.J(0.54f, iA3, iA2), d.J(0.38f, iA3, iA2), d.J(0.38f, iA3, iA2)});
        }
        return this.f6864w;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f6865x && c.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f6865x = z;
        c.c(this, z ? getMaterialThemeColorsTintList() : null);
    }
}
