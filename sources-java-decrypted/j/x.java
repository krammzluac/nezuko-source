package j;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f5560b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static x f5561c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u2 f5562a;

    public static synchronized x a() {
        try {
            if (f5561c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5561c;
    }

    public static synchronized PorterDuffColorFilter c(int i9, PorterDuff.Mode mode) {
        return u2.h(i9, mode);
    }

    public static synchronized void d() {
        if (f5561c == null) {
            x xVar = new x();
            f5561c = xVar;
            xVar.f5562a = u2.d();
            f5561c.f5562a.l(new w());
        }
    }

    public static void e(Drawable drawable, t3 t3Var, int[] iArr) {
        PorterDuff.Mode mode = u2.f5511h;
        int[] state = drawable.getState();
        int[] iArr2 = t1.f5500a;
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = t3Var.f5504b;
        if (z || t3Var.f5503a) {
            PorterDuffColorFilter porterDuffColorFilterH = null;
            ColorStateList colorStateList = z ? (ColorStateList) t3Var.f5505c : null;
            PorterDuff.Mode mode2 = t3Var.f5503a ? (PorterDuff.Mode) t3Var.f5506d : u2.f5511h;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilterH = u2.h(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilterH);
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    public final synchronized Drawable b(Context context, int i9) {
        return this.f5562a.f(context, i9);
    }
}
