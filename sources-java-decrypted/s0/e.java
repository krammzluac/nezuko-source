package s0;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f8372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Shader f8374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f8375d;

    public e(Paint paint) {
        v4.d.m(paint, "internalPaint");
        this.f8372a = paint;
        this.f8373b = 3;
    }

    public final void a(float f9) {
        Paint paint = this.f8372a;
        v4.d.m(paint, "<this>");
        paint.setAlpha((int) Math.rint(f9 * 255.0f));
    }

    public final void b(int i9) {
        if (k.a(this.f8373b, i9)) {
            return;
        }
        this.f8373b = i9;
        Paint paint = this.f8372a;
        v4.d.m(paint, "$this$setNativeBlendMode");
        if (Build.VERSION.SDK_INT >= 29) {
            k0.f8391a.a(paint, i9);
        } else {
            paint.setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.a.n(i9)));
        }
    }

    public final void c(long j5) {
        Paint paint = this.f8372a;
        v4.d.m(paint, "$this$setNativeColor");
        paint.setColor(androidx.compose.ui.graphics.a.l(j5));
    }

    public final void d(Shader shader) {
        this.f8374c = shader;
        Paint paint = this.f8372a;
        v4.d.m(paint, "<this>");
        paint.setShader(shader);
    }

    public final void e(int i9) {
        Paint.Cap cap;
        Paint paint = this.f8372a;
        v4.d.m(paint, "$this$setNativeStrokeCap");
        if (h0.a(i9, 2)) {
            cap = Paint.Cap.SQUARE;
        } else if (h0.a(i9, 1)) {
            cap = Paint.Cap.ROUND;
        } else {
            h0.a(i9, 0);
            cap = Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000e  */
    public final void f(int i9) {
        Paint.Join join;
        Paint paint = this.f8372a;
        v4.d.m(paint, "$this$setNativeStrokeJoin");
        if (i0.a(i9, 0)) {
            join = Paint.Join.MITER;
        } else if (i0.a(i9, 2)) {
            join = Paint.Join.BEVEL;
        } else if (i0.a(i9, 1)) {
            join = Paint.Join.ROUND;
        } else {
            join = Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    public final void g(int i9) {
        Paint paint = this.f8372a;
        v4.d.m(paint, "$this$setNativeStyle");
        paint.setStyle(i9 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
