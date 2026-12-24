package w3;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Drawable implements Animatable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d f9659s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f9660t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Resources f9661u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ValueAnimator f9662v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f9663w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f9664x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final LinearInterpolator f9658y = new LinearInterpolator();
    public static final f3.b z = new f3.b();
    public static final int[] A = {-16777216};

    public e(Context context) {
        context.getClass();
        this.f9661u = context.getResources();
        d dVar = new d();
        this.f9659s = dVar;
        dVar.f9645i = A;
        dVar.a(0);
        dVar.f9644h = 2.5f;
        dVar.f9638b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(this, dVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f9658y);
        valueAnimatorOfFloat.addListener(new c(this, dVar));
        this.f9662v = valueAnimatorOfFloat;
    }

    public static void d(float f9, d dVar) {
        int i9;
        if (f9 > 0.75f) {
            float f10 = (f9 - 0.75f) / 0.25f;
            int[] iArr = dVar.f9645i;
            int i10 = dVar.f9646j;
            int i11 = iArr[i10];
            int i12 = iArr[(i10 + 1) % iArr.length];
            int i13 = (i11 >> 24) & 255;
            int i14 = (i11 >> 16) & 255;
            int i15 = (i11 >> 8) & 255;
            int i16 = i11 & 255;
            i9 = ((i13 + ((int) ((((i12 >> 24) & 255) - i13) * f10))) << 24) | ((i14 + ((int) ((((i12 >> 16) & 255) - i14) * f10))) << 16) | ((i15 + ((int) ((((i12 >> 8) & 255) - i15) * f10))) << 8) | (i16 + ((int) (f10 * ((i12 & 255) - i16))));
        } else {
            i9 = dVar.f9645i[dVar.f9646j];
        }
        dVar.f9657u = i9;
    }

    public final void a(float f9, d dVar, boolean z8) {
        float interpolation;
        float interpolation2;
        if (this.f9664x) {
            d(f9, dVar);
            float fFloor = (float) (Math.floor(dVar.f9649m / 0.8f) + 1.0d);
            float f10 = dVar.f9647k;
            float f11 = dVar.f9648l;
            dVar.f9641e = (((f11 - 0.01f) - f10) * f9) + f10;
            dVar.f9642f = f11;
            float f12 = dVar.f9649m;
            dVar.f9643g = ((fFloor - f12) * f9) + f12;
            return;
        }
        if (f9 != 1.0f || z8) {
            float f13 = dVar.f9649m;
            f3.b bVar = z;
            if (f9 < 0.5f) {
                interpolation = dVar.f9647k;
                interpolation2 = (bVar.getInterpolation(f9 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f14 = dVar.f9647k + 0.79f;
                interpolation = f14 - (((1.0f - bVar.getInterpolation((f9 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = f14;
            }
            float f15 = (0.20999998f * f9) + f13;
            float f16 = (f9 + this.f9663w) * 216.0f;
            dVar.f9641e = interpolation;
            dVar.f9642f = interpolation2;
            dVar.f9643g = f15;
            this.f9660t = f16;
        }
    }

    public final void b(float f9, float f10, float f11, float f12) {
        float f13 = this.f9661u.getDisplayMetrics().density;
        float f14 = f10 * f13;
        d dVar = this.f9659s;
        dVar.f9644h = f14;
        dVar.f9638b.setStrokeWidth(f14);
        dVar.f9653q = f9 * f13;
        dVar.a(0);
        dVar.f9654r = (int) (f11 * f13);
        dVar.f9655s = (int) (f12 * f13);
    }

    public final void c(int i9) {
        float f9;
        float f10;
        float f11;
        float f12;
        if (i9 == 0) {
            f9 = 12.0f;
            f10 = 6.0f;
            f11 = 11.0f;
            f12 = 3.0f;
        } else {
            f9 = 10.0f;
            f10 = 5.0f;
            f11 = 7.5f;
            f12 = 2.5f;
        }
        b(f11, f12, f9, f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f9660t, bounds.exactCenterX(), bounds.exactCenterY());
        d dVar = this.f9659s;
        RectF rectF = dVar.f9637a;
        float f9 = dVar.f9653q;
        float fMin = (dVar.f9644h / 2.0f) + f9;
        if (f9 <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((dVar.f9654r * dVar.f9652p) / 2.0f, dVar.f9644h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f10 = dVar.f9641e;
        float f11 = dVar.f9643g;
        float f12 = (f10 + f11) * 360.0f;
        float f13 = ((dVar.f9642f + f11) * 360.0f) - f12;
        Paint paint = dVar.f9638b;
        paint.setColor(dVar.f9657u);
        paint.setAlpha(dVar.f9656t);
        float f14 = dVar.f9644h / 2.0f;
        rectF.inset(f14, f14);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, dVar.f9640d);
        float f15 = -f14;
        rectF.inset(f15, f15);
        canvas.drawArc(rectF, f12, f13, false, paint);
        if (dVar.f9650n) {
            Path path = dVar.f9651o;
            if (path == null) {
                Path path2 = new Path();
                dVar.f9651o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f16 = (dVar.f9654r * dVar.f9652p) / 2.0f;
            dVar.f9651o.moveTo(0.0f, 0.0f);
            dVar.f9651o.lineTo(dVar.f9654r * dVar.f9652p, 0.0f);
            Path path3 = dVar.f9651o;
            float f17 = dVar.f9654r;
            float f18 = dVar.f9652p;
            path3.lineTo((f17 * f18) / 2.0f, dVar.f9655s * f18);
            dVar.f9651o.offset((rectF.centerX() + fMin2) - f16, (dVar.f9644h / 2.0f) + rectF.centerY());
            dVar.f9651o.close();
            Paint paint2 = dVar.f9639c;
            paint2.setColor(dVar.f9657u);
            paint2.setAlpha(dVar.f9656t);
            canvas.save();
            canvas.rotate(f12 + f13, rectF.centerX(), rectF.centerY());
            canvas.drawPath(dVar.f9651o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f9659s.f9656t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f9662v.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        this.f9659s.f9656t = i9;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f9659s.f9638b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator;
        long j5;
        this.f9662v.cancel();
        d dVar = this.f9659s;
        float f9 = dVar.f9641e;
        dVar.f9647k = f9;
        float f10 = dVar.f9642f;
        dVar.f9648l = f10;
        dVar.f9649m = dVar.f9643g;
        if (f10 != f9) {
            this.f9664x = true;
            valueAnimator = this.f9662v;
            j5 = 666;
        } else {
            dVar.a(0);
            dVar.f9647k = 0.0f;
            dVar.f9648l = 0.0f;
            dVar.f9649m = 0.0f;
            dVar.f9641e = 0.0f;
            dVar.f9642f = 0.0f;
            dVar.f9643g = 0.0f;
            valueAnimator = this.f9662v;
            j5 = 1332;
        }
        valueAnimator.setDuration(j5);
        this.f9662v.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f9662v.cancel();
        this.f9660t = 0.0f;
        d dVar = this.f9659s;
        if (dVar.f9650n) {
            dVar.f9650n = false;
        }
        dVar.a(0);
        dVar.f9647k = 0.0f;
        dVar.f9648l = 0.0f;
        dVar.f9649m = 0.0f;
        dVar.f9641e = 0.0f;
        dVar.f9642f = 0.0f;
        dVar.f9643g = 0.0f;
        invalidateSelf();
    }
}
