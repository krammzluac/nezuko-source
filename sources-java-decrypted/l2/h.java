package l2;

import android.content.res.ColorStateList;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class h extends g {
    public static Method z;

    public static void e() {
        if (z == null) {
            try {
                z = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);
            } catch (Exception e9) {
                Log.w("WrappedDrawableApi21", "Failed to retrieve Drawable#isProjected() method", e9);
            }
        }
    }

    @Override // l2.g
    public final boolean a() {
        if (Build.VERSION.SDK_INT != 21) {
            return false;
        }
        Drawable drawable = this.f6325x;
        return (drawable instanceof GradientDrawable) || (drawable instanceof DrawableContainer) || (drawable instanceof InsetDrawable) || (drawable instanceof RippleDrawable);
    }

    @Override // android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        return this.f6325x.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        this.f6325x.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isProjected() {
        Method method;
        Drawable drawable = this.f6325x;
        if (drawable != null && (method = z) != null) {
            try {
                return ((Boolean) method.invoke(drawable, new Object[0])).booleanValue();
            } catch (Exception e9) {
                Log.w("WrappedDrawableApi21", "Error calling Drawable#isProjected() method", e9);
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f9, float f10) {
        this.f6325x.setHotspot(f9, f10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i9, int i10, int i11, int i12) {
        this.f6325x.setHotspotBounds(i9, i10, i11, i12);
    }

    @Override // l2.g, android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        if (!super.setState(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // l2.g, android.graphics.drawable.Drawable
    public final void setTint(int i9) {
        if (a()) {
            super.setTint(i9);
        } else {
            this.f6325x.setTint(i9);
        }
    }

    @Override // l2.g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (a()) {
            super.setTintList(colorStateList);
        } else {
            this.f6325x.setTintList(colorStateList);
        }
    }

    @Override // l2.g, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (a()) {
            super.setTintMode(mode);
        } else {
            this.f6325x.setTintMode(mode);
        }
    }
}
