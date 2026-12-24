package n5;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import j.n3;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends Drawable implements Animatable {
    public static final n3 C = new n3(Float.class, "growFraction", 12);
    public int B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Context f6703s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e f6704t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ValueAnimator f6706v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ValueAnimator f6707w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ArrayList f6708x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f6709y;
    public float z;
    public final Paint A = new Paint();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f6705u = new a();

    public i(Context context, p pVar) {
        this.f6703s = context;
        this.f6704t = pVar;
        setAlpha(255);
    }

    public final float b() {
        e eVar = this.f6704t;
        if (eVar.f6699e == 0 && eVar.f6700f == 0) {
            return 1.0f;
        }
        return this.z;
    }

    public final boolean c(boolean z, boolean z8, boolean z9) {
        a aVar = this.f6705u;
        ContentResolver contentResolver = this.f6703s.getContentResolver();
        aVar.getClass();
        return d(z, z8, z9 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean d(boolean z, boolean z8, boolean z9) {
        ValueAnimator valueAnimator = this.f6706v;
        n3 n3Var = C;
        Object[] objArr = 0;
        if (valueAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, n3Var, 0.0f, 1.0f);
            this.f6706v = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f6706v.setInterpolator(z4.a.f11080b);
            ValueAnimator valueAnimator2 = this.f6706v;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.f6706v = valueAnimator2;
            valueAnimator2.addListener(new h(this, objArr == true ? 1 : 0));
        }
        int i9 = 1;
        if (this.f6707w == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, n3Var, 1.0f, 0.0f);
            this.f6707w = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f6707w.setInterpolator(z4.a.f11080b);
            ValueAnimator valueAnimator3 = this.f6707w;
            if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.f6707w = valueAnimator3;
            valueAnimator3.addListener(new h(this, i9));
        }
        if (!isVisible() && !z) {
            return false;
        }
        ValueAnimator valueAnimator4 = z ? this.f6706v : this.f6707w;
        ValueAnimator valueAnimator5 = z ? this.f6707w : this.f6706v;
        if (!z9) {
            if (valueAnimator5.isRunning()) {
                boolean z10 = this.f6709y;
                this.f6709y = true;
                valueAnimator5.cancel();
                this.f6709y = z10;
            }
            if (valueAnimator4.isRunning()) {
                valueAnimator4.end();
            } else {
                boolean z11 = this.f6709y;
                this.f6709y = true;
                valueAnimator4.end();
                this.f6709y = z11;
            }
            return super.setVisible(z, false);
        }
        if (z9 && valueAnimator4.isRunning()) {
            return false;
        }
        boolean z12 = !z || super.setVisible(z, false);
        e eVar = this.f6704t;
        if (!z ? eVar.f6700f != 0 : eVar.f6699e != 0) {
            boolean z13 = this.f6709y;
            this.f6709y = true;
            valueAnimator4.end();
            this.f6709y = z13;
            return z12;
        }
        if (z8 || !valueAnimator4.isPaused()) {
            valueAnimator4.start();
        } else {
            valueAnimator4.resume();
        }
        return z12;
    }

    public final void e(c cVar) {
        ArrayList arrayList = this.f6708x;
        if (arrayList == null || !arrayList.contains(cVar)) {
            return;
        }
        this.f6708x.remove(cVar);
        if (this.f6708x.isEmpty()) {
            this.f6708x = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.B;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.f6706v;
        return (valueAnimator2 != null && valueAnimator2.isRunning()) || ((valueAnimator = this.f6707w) != null && valueAnimator.isRunning());
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        this.B = i9;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.A.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z8) {
        return c(z, z8, true);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        d(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        d(false, true, false);
    }
}
