package n5;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class l extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Path f6715f;

    public l(p pVar) {
        this.f6710a = pVar;
        this.f6712c = 300.0f;
    }

    @Override // n5.j
    public final void a(Canvas canvas, Paint paint, float f9, float f10, int i9) {
        if (f9 == f10) {
            return;
        }
        float f11 = this.f6712c;
        float f12 = (-f11) / 2.0f;
        float f13 = ((f9 * f11) + f12) - (this.f6714e * 2.0f);
        float f14 = (f10 * f11) + f12;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i9);
        canvas.save();
        canvas.clipPath(this.f6715f);
        float f15 = this.f6713d;
        RectF rectF = new RectF(f13, (-f15) / 2.0f, f14, f15 / 2.0f);
        float f16 = this.f6714e;
        canvas.drawRoundRect(rectF, f16, f16, paint);
        canvas.restore();
    }

    @Override // n5.j
    public final void b(Canvas canvas, Paint paint) {
        int iM = i8.d.m(((p) this.f6710a).f6698d, this.f6711b.B);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(iM);
        Path path = new Path();
        this.f6715f = path;
        float f9 = this.f6712c;
        float f10 = this.f6713d;
        RectF rectF = new RectF((-f9) / 2.0f, (-f10) / 2.0f, f9 / 2.0f, f10 / 2.0f);
        float f11 = this.f6714e;
        path.addRoundRect(rectF, f11, f11, Path.Direction.CCW);
        canvas.drawPath(this.f6715f, paint);
    }
}
