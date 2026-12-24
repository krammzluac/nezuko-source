package z3;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable.ConstantState f11008a;

    public e(Drawable.ConstantState constantState) {
        this.f11008a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f11008a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f11008a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        f fVar = new f(null);
        Drawable drawableNewDrawable = this.f11008a.newDrawable();
        fVar.f11016s = drawableNewDrawable;
        drawableNewDrawable.setCallback(fVar.f11014x);
        return fVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        f fVar = new f(null);
        Drawable drawableNewDrawable = this.f11008a.newDrawable(resources);
        fVar.f11016s = drawableNewDrawable;
        drawableNewDrawable.setCallback(fVar.f11014x);
        return fVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        f fVar = new f(null);
        Drawable drawableNewDrawable = this.f11008a.newDrawable(resources, theme);
        fVar.f11016s = drawableNewDrawable;
        drawableNewDrawable.setCallback(fVar.f11014x);
        return fVar;
    }
}
