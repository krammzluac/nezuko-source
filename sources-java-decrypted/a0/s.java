package a0;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import java.lang.reflect.Method;
import r.j0;

/* JADX INFO: loaded from: classes.dex */
public final class s extends View {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f92x = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f93y = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public d0 f94s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Boolean f95t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Long f96u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.activity.b f97v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public i7.a f98w;

    private final void setRippleState(boolean z) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f97v;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l9 = this.f96u;
        long jLongValue = jCurrentAnimationTimeMillis - (l9 != null ? l9.longValue() : 0L);
        if (z || jLongValue >= 5) {
            int[] iArr = z ? f92x : f93y;
            d0 d0Var = this.f94s;
            if (d0Var != null) {
                d0Var.setState(iArr);
            }
        } else {
            androidx.activity.b bVar = new androidx.activity.b(5, this);
            this.f97v = bVar;
            postDelayed(bVar, 50L);
        }
        this.f96u = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(s sVar) {
        v4.d.m(sVar, "this$0");
        d0 d0Var = sVar.f94s;
        if (d0Var != null) {
            d0Var.setState(f93y);
        }
        sVar.f97v = null;
    }

    public final void b(t.o oVar, boolean z, long j5, int i9, long j9, float f9, j0 j0Var) {
        v4.d.m(oVar, "interaction");
        v4.d.m(j0Var, "onInvalidateRipple");
        if (this.f94s == null || !v4.d.c(Boolean.valueOf(z), this.f95t)) {
            d0 d0Var = new d0(z);
            setBackground(d0Var);
            this.f94s = d0Var;
            this.f95t = Boolean.valueOf(z);
        }
        d0 d0Var2 = this.f94s;
        v4.d.j(d0Var2);
        this.f98w = j0Var;
        e(j5, i9, j9, f9);
        if (z) {
            long j10 = oVar.f8703a;
            d0Var2.setHotspot(r0.c.c(j10), r0.c.d(j10));
        } else {
            d0Var2.setHotspot(d0Var2.getBounds().centerX(), d0Var2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.f98w = null;
        androidx.activity.b bVar = this.f97v;
        if (bVar != null) {
            removeCallbacks(bVar);
            androidx.activity.b bVar2 = this.f97v;
            v4.d.j(bVar2);
            bVar2.run();
        } else {
            d0 d0Var = this.f94s;
            if (d0Var != null) {
                d0Var.setState(f93y);
            }
        }
        d0 d0Var2 = this.f94s;
        if (d0Var2 == null) {
            return;
        }
        d0Var2.setVisible(false, false);
        unscheduleDrawable(d0Var2);
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(long j5, int i9, long j9, float f9) {
        d0 d0Var = this.f94s;
        if (d0Var == null) {
            return;
        }
        Integer num = d0Var.f42u;
        if (num == null || num.intValue() != i9) {
            d0Var.f42u = Integer.valueOf(i9);
            if (Build.VERSION.SDK_INT < 23) {
                try {
                    if (!d0.f39x) {
                        d0.f39x = true;
                        d0.f38w = RippleDrawable.class.getDeclaredMethod("setMaxRadius", Integer.TYPE);
                    }
                    Method method = d0.f38w;
                    if (method != null) {
                        method.invoke(d0Var, Integer.valueOf(i9));
                    }
                } catch (Exception unused) {
                }
            } else {
                c0.f36a.a(d0Var, i9);
            }
        }
        if (Build.VERSION.SDK_INT < 28) {
            f9 *= 2;
        }
        if (f9 > 1.0f) {
            f9 = 1.0f;
        }
        long jB = s0.r.b(j9, f9);
        s0.r rVar = d0Var.f41t;
        if (rVar == null || !s0.r.c(rVar.f8404a, jB)) {
            d0Var.f41t = new s0.r(jB);
            d0Var.setColor(ColorStateList.valueOf(androidx.compose.ui.graphics.a.l(jB)));
        }
        Rect rect = new Rect(0, 0, i8.d.X(r0.f.d(j5)), i8.d.X(r0.f.b(j5)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        d0Var.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        v4.d.m(drawable, "who");
        i7.a aVar = this.f98w;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }
}
