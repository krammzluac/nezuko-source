package l2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends Drawable implements Drawable.Callback, f, e {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final PorterDuff.Mode f6319y = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6320s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f6321t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f6322u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i f6323v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f6324w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Drawable f6325x;

    public g(Drawable drawable) {
        this.f6323v = b();
        c(drawable);
    }

    public abstract boolean a();

    public final i b() {
        i iVar = this.f6323v;
        i iVar2 = new i();
        iVar2.f6328c = null;
        iVar2.f6329d = f6319y;
        if (iVar != null) {
            iVar2.f6326a = iVar.f6326a;
            iVar2.f6327b = iVar.f6327b;
            iVar2.f6328c = iVar.f6328c;
            iVar2.f6329d = iVar.f6329d;
        }
        return iVar2;
    }

    public final void c(Drawable drawable) {
        Drawable drawable2 = this.f6325x;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f6325x = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            i iVar = this.f6323v;
            if (iVar != null) {
                iVar.f6327b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    public final boolean d(int[] iArr) {
        if (!a()) {
            return false;
        }
        i iVar = this.f6323v;
        ColorStateList colorStateList = iVar.f6328c;
        PorterDuff.Mode mode = iVar.f6329d;
        if (colorStateList == null || mode == null) {
            this.f6322u = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f6322u || colorForState != this.f6320s || mode != this.f6321t) {
                setColorFilter(colorForState, mode);
                this.f6320s = colorForState;
                this.f6321t = mode;
                this.f6322u = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f6325x.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        i iVar = this.f6323v;
        return changingConfigurations | (iVar != null ? iVar.getChangingConfigurations() : 0) | this.f6325x.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        i iVar = this.f6323v;
        if (iVar == null || iVar.f6327b == null) {
            return null;
        }
        iVar.f6326a = getChangingConfigurations();
        return this.f6323v;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f6325x.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f6325x.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f6325x.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getLayoutDirection() {
        return s4.h.F(this.f6325x);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return this.f6325x.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return this.f6325x.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f6325x.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        return this.f6325x.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final int[] getState() {
        return this.f6325x.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        return this.f6325x.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return a.d(this.f6325x);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        i iVar;
        ColorStateList colorStateList = (!a() || (iVar = this.f6323v) == null) ? null : iVar.f6328c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f6325x.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f6325x.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.f6324w && super.mutate() == this) {
            this.f6323v = b();
            Drawable drawable = this.f6325x;
            if (drawable != null) {
                drawable.mutate();
            }
            i iVar = this.f6323v;
            if (iVar != null) {
                Drawable drawable2 = this.f6325x;
                iVar.f6327b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f6324w = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6325x;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i9) {
        return s4.h.i0(this.f6325x, i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i9) {
        return this.f6325x.setLevel(i9);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        scheduleSelf(runnable, j5);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        this.f6325x.setAlpha(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        a.e(this.f6325x, z);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setChangingConfigurations(int i9) {
        this.f6325x.setChangingConfigurations(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f6325x.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z) {
        this.f6325x.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z) {
        this.f6325x.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return d(iArr) || this.f6325x.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i9) {
        setTintList(ColorStateList.valueOf(i9));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f6323v.f6328c = colorStateList;
        d(this.f6325x.getState());
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f6323v.f6329d = mode;
        d(this.f6325x.getState());
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z8) {
        return super.setVisible(z, z8) || this.f6325x.setVisible(z, z8);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    public g(i iVar, Resources resources) {
        Drawable.ConstantState constantState;
        this.f6323v = iVar;
        if (iVar == null || (constantState = iVar.f6327b) == null) {
            return;
        }
        c(constantState.newDrawable(resources));
    }
}
