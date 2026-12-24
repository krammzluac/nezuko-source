package e;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends Drawable implements Drawable.Callback {
    public static final /* synthetic */ int E = 0;
    public androidx.activity.f A;
    public long B;
    public long C;
    public f D;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public g f4081s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Rect f4082t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Drawable f4083u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f4084v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4085w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4086x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4087y;
    public boolean z;

    public final void a(boolean z) {
        boolean z8;
        boolean z9 = true;
        this.f4086x = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable = this.f4083u;
        if (drawable != null) {
            long j5 = this.B;
            if (j5 == 0) {
                z8 = false;
            } else if (j5 <= jUptimeMillis) {
                drawable.setAlpha(this.f4085w);
                this.B = 0L;
                z8 = false;
            } else {
                drawable.setAlpha(((255 - (((int) ((j5 - jUptimeMillis) * 255)) / this.f4081s.f4080y)) * this.f4085w) / 255);
                z8 = true;
            }
        } else {
            this.B = 0L;
            z8 = false;
        }
        Drawable drawable2 = this.f4084v;
        if (drawable2 != null) {
            long j9 = this.C;
            if (j9 == 0) {
                z9 = z8;
            } else if (j9 <= jUptimeMillis) {
                drawable2.setVisible(false, false);
                this.f4084v = null;
                this.C = 0L;
                z9 = z8;
            } else {
                drawable2.setAlpha(((((int) ((j9 - jUptimeMillis) * 255)) / this.f4081s.z) * this.f4085w) / 255);
            }
        } else {
            this.C = 0L;
            z9 = z8;
        }
        if (z && z9) {
            scheduleSelf(this.A, jUptimeMillis + 16);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        g gVar = this.f4081s;
        if (theme == null) {
            gVar.getClass();
            return;
        }
        gVar.c();
        int i9 = gVar.f4063h;
        Drawable[] drawableArr = gVar.f4062g;
        for (int i10 = 0; i10 < i9; i10++) {
            Drawable drawable = drawableArr[i10];
            if (drawable != null && l2.b.b(drawable)) {
                l2.b.a(drawableArr[i10], theme);
                gVar.f4060e |= drawableArr[i10].getChangingConfigurations();
            }
        }
        Resources resources = theme.getResources();
        if (resources != null) {
            gVar.f4057b = resources;
            int i11 = resources.getDisplayMetrics().densityDpi;
            if (i11 == 0) {
                i11 = 160;
            }
            int i12 = gVar.f4058c;
            gVar.f4058c = i11;
            if (i12 != i11) {
                gVar.f4068m = false;
                gVar.f4065j = false;
            }
        }
    }

    public final void b(Drawable drawable) {
        if (this.D == null) {
            this.D = new f();
        }
        f fVar = this.D;
        fVar.f4055t = drawable.getCallback();
        drawable.setCallback(fVar);
        try {
            if (this.f4081s.f4080y <= 0 && this.f4086x) {
                drawable.setAlpha(this.f4085w);
            }
            g gVar = this.f4081s;
            if (gVar.C) {
                drawable.setColorFilter(gVar.B);
            } else {
                if (gVar.F) {
                    l2.b.h(drawable, gVar.D);
                }
                g gVar2 = this.f4081s;
                if (gVar2.G) {
                    l2.b.i(drawable, gVar2.E);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f4081s.f4078w);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                s4.h.i0(drawable, s4.h.F(this));
            }
            l2.a.e(drawable, this.f4081s.A);
            Rect rect = this.f4082t;
            if (rect != null) {
                l2.b.f(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            f fVar2 = this.D;
            Drawable.Callback callback = (Drawable.Callback) fVar2.f4055t;
            fVar2.f4055t = null;
            drawable.setCallback(callback);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    public final boolean c(int i9) {
        if (i9 == this.f4087y) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f4081s.z > 0) {
            Drawable drawable = this.f4084v;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f4083u;
            if (drawable2 != null) {
                this.f4084v = drawable2;
                this.C = ((long) this.f4081s.z) + jUptimeMillis;
            } else {
                this.f4084v = null;
                this.C = 0L;
            }
        } else {
            Drawable drawable3 = this.f4083u;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i9 >= 0) {
            g gVar = this.f4081s;
            if (i9 < gVar.f4063h) {
                Drawable drawableD = gVar.d(i9);
                this.f4083u = drawableD;
                this.f4087y = i9;
                if (drawableD != null) {
                    int i10 = this.f4081s.f4080y;
                    if (i10 > 0) {
                        this.B = jUptimeMillis + ((long) i10);
                    }
                    b(drawableD);
                }
            } else {
                this.f4083u = null;
                this.f4087y = -1;
            }
        } else {
            this.f4083u = null;
            this.f4087y = -1;
        }
        if (this.B != 0 || this.C != 0) {
            androidx.activity.f fVar = this.A;
            if (fVar == null) {
                this.A = new androidx.activity.f(2, this);
            } else {
                unscheduleSelf(fVar);
            }
            a(true);
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        return this.f4081s.canApplyTheme();
    }

    public abstract void d(b bVar);

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f4083u;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f4084v;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f4085w;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f4081s.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        g gVar = this.f4081s;
        if (!gVar.f4076u) {
            gVar.c();
            gVar.f4076u = true;
            int i9 = gVar.f4063h;
            Drawable[] drawableArr = gVar.f4062g;
            for (int i10 = 0; i10 < i9; i10++) {
                if (drawableArr[i10].getConstantState() == null) {
                    gVar.f4077v = false;
                    return null;
                }
            }
            gVar.f4077v = true;
        } else if (!gVar.f4077v) {
            return null;
        }
        this.f4081s.f4059d = getChangingConfigurations();
        return this.f4081s;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f4083u;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f4082t;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        g gVar = this.f4081s;
        if (gVar.f4067l) {
            if (!gVar.f4068m) {
                gVar.b();
            }
            return gVar.f4070o;
        }
        Drawable drawable = this.f4083u;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        g gVar = this.f4081s;
        if (gVar.f4067l) {
            if (!gVar.f4068m) {
                gVar.b();
            }
            return gVar.f4069n;
        }
        Drawable drawable = this.f4083u;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        g gVar = this.f4081s;
        if (gVar.f4067l) {
            if (!gVar.f4068m) {
                gVar.b();
            }
            return gVar.f4072q;
        }
        Drawable drawable = this.f4083u;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        g gVar = this.f4081s;
        if (gVar.f4067l) {
            if (!gVar.f4068m) {
                gVar.b();
            }
            return gVar.f4071p;
        }
        Drawable drawable = this.f4083u;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f4083u;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        g gVar = this.f4081s;
        if (gVar.f4073r) {
            return gVar.f4074s;
        }
        gVar.c();
        int i9 = gVar.f4063h;
        Drawable[] drawableArr = gVar.f4062g;
        int opacity = i9 > 0 ? drawableArr[0].getOpacity() : -2;
        for (int i10 = 1; i10 < i9; i10++) {
            opacity = Drawable.resolveOpacity(opacity, drawableArr[i10].getOpacity());
        }
        gVar.f4074s = opacity;
        gVar.f4073r = true;
        return opacity;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Drawable drawable = this.f4083u;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        g gVar = this.f4081s;
        boolean padding = false;
        Rect rect2 = null;
        if (!gVar.f4064i) {
            Rect rect3 = gVar.f4066k;
            if (rect3 != null || gVar.f4065j) {
                rect2 = rect3;
            } else {
                gVar.c();
                Rect rect4 = new Rect();
                int i9 = gVar.f4063h;
                Drawable[] drawableArr = gVar.f4062g;
                for (int i10 = 0; i10 < i9; i10++) {
                    if (drawableArr[i10].getPadding(rect4)) {
                        if (rect2 == null) {
                            rect2 = new Rect(0, 0, 0, 0);
                        }
                        int i11 = rect4.left;
                        if (i11 > rect2.left) {
                            rect2.left = i11;
                        }
                        int i12 = rect4.top;
                        if (i12 > rect2.top) {
                            rect2.top = i12;
                        }
                        int i13 = rect4.right;
                        if (i13 > rect2.right) {
                            rect2.right = i13;
                        }
                        int i14 = rect4.bottom;
                        if (i14 > rect2.bottom) {
                            rect2.bottom = i14;
                        }
                    }
                }
                gVar.f4065j = true;
                gVar.f4066k = rect2;
            }
        }
        if (rect2 != null) {
            rect.set(rect2);
            if ((rect2.left | rect2.top | rect2.bottom | rect2.right) != 0) {
                padding = true;
            }
        } else {
            Drawable drawable = this.f4083u;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (this.f4081s.A && s4.h.F(this) == 1) {
            int i15 = rect.left;
            rect.left = rect.right;
            rect.right = i15;
        }
        return padding;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        g gVar = this.f4081s;
        if (gVar != null) {
            gVar.f4073r = false;
            gVar.f4075t = false;
        }
        if (drawable != this.f4083u || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.f4081s.A;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.f4084v;
        boolean z8 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f4084v = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.f4083u;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f4086x) {
                this.f4083u.setAlpha(this.f4085w);
            }
        }
        if (this.C != 0) {
            this.C = 0L;
        } else {
            z8 = z;
        }
        if (this.B != 0) {
            this.B = 0L;
        } else if (!z8) {
            return;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.z && super.mutate() == this) {
            e eVar = (e) this;
            b bVar = new b(eVar.H, eVar, null);
            bVar.I = bVar.I.clone();
            bVar.J = bVar.J.clone();
            d(bVar);
            this.z = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f4084v;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f4083u;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i9) {
        g gVar = this.f4081s;
        int i10 = this.f4087y;
        int i11 = gVar.f4063h;
        Drawable[] drawableArr = gVar.f4062g;
        boolean z = false;
        for (int i12 = 0; i12 < i11; i12++) {
            Drawable drawable = drawableArr[i12];
            if (drawable != null) {
                boolean zI0 = Build.VERSION.SDK_INT >= 23 ? s4.h.i0(drawable, i9) : false;
                if (i12 == i10) {
                    z = zI0;
                }
            }
        }
        gVar.f4079x = i9;
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i9) {
        Drawable drawable = this.f4084v;
        if (drawable != null) {
            return drawable.setLevel(i9);
        }
        Drawable drawable2 = this.f4083u;
        if (drawable2 != null) {
            return drawable2.setLevel(i9);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        if (drawable != this.f4083u || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j5);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        if (this.f4086x && this.f4085w == i9) {
            return;
        }
        this.f4086x = true;
        this.f4085w = i9;
        Drawable drawable = this.f4083u;
        if (drawable != null) {
            if (this.B == 0) {
                drawable.setAlpha(i9);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        g gVar = this.f4081s;
        if (gVar.A != z) {
            gVar.A = z;
            Drawable drawable = this.f4083u;
            if (drawable != null) {
                l2.a.e(drawable, z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        g gVar = this.f4081s;
        gVar.C = true;
        if (gVar.B != colorFilter) {
            gVar.B = colorFilter;
            Drawable drawable = this.f4083u;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z) {
        g gVar = this.f4081s;
        if (gVar.f4078w != z) {
            gVar.f4078w = z;
            Drawable drawable = this.f4083u;
            if (drawable != null) {
                drawable.setDither(z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f9, float f10) {
        Drawable drawable = this.f4083u;
        if (drawable != null) {
            l2.b.e(drawable, f9, f10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i9, int i10, int i11, int i12) {
        Rect rect = this.f4082t;
        if (rect == null) {
            this.f4082t = new Rect(i9, i10, i11, i12);
        } else {
            rect.set(i9, i10, i11, i12);
        }
        Drawable drawable = this.f4083u;
        if (drawable != null) {
            l2.b.f(drawable, i9, i10, i11, i12);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i9) {
        setTintList(ColorStateList.valueOf(i9));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        g gVar = this.f4081s;
        gVar.F = true;
        if (gVar.D != colorStateList) {
            gVar.D = colorStateList;
            s4.h.m0(this.f4083u, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        g gVar = this.f4081s;
        gVar.G = true;
        if (gVar.E != mode) {
            gVar.E = mode;
            s4.h.n0(this.f4083u, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z8) {
        boolean visible = super.setVisible(z, z8);
        Drawable drawable = this.f4084v;
        if (drawable != null) {
            drawable.setVisible(z, z8);
        }
        Drawable drawable2 = this.f4083u;
        if (drawable2 != null) {
            drawable2.setVisible(z, z8);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f4083u || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
