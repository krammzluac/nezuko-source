package n5;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f6710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f6711b;

    public abstract void a(Canvas canvas, Paint paint, float f9, float f10, int i9);

    public abstract void b(Canvas canvas, Paint paint);

    public final void c(Canvas canvas, Rect rect, float f9) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        this.f6710a.a();
        l lVar = (l) this;
        lVar.f6712c = rect.width();
        p pVar = (p) lVar.f6710a;
        float f10 = pVar.f6695a;
        canvas.translate((rect.width() / 2.0f) + rect.left, Math.max(0.0f, (rect.height() - pVar.f6695a) / 2.0f) + (rect.height() / 2.0f) + rect.top);
        if (pVar.f6738i) {
            canvas.scale(-1.0f, 1.0f);
        }
        ValueAnimator valueAnimator3 = lVar.f6711b.f6706v;
        if ((valueAnimator3 != null && valueAnimator3.isRunning() && pVar.f6699e == 1) || ((valueAnimator = lVar.f6711b.f6707w) != null && valueAnimator.isRunning() && pVar.f6700f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        ValueAnimator valueAnimator4 = lVar.f6711b.f6706v;
        if ((valueAnimator4 != null && valueAnimator4.isRunning()) || ((valueAnimator2 = lVar.f6711b.f6707w) != null && valueAnimator2.isRunning())) {
            canvas.translate(0.0f, ((f9 - 1.0f) * pVar.f6695a) / 2.0f);
        }
        float f11 = lVar.f6712c;
        canvas.clipRect((-f11) / 2.0f, (-f10) / 2.0f, f11 / 2.0f, f10 / 2.0f);
        lVar.f6713d = pVar.f6695a * f9;
        lVar.f6714e = pVar.f6696b * f9;
    }
}
