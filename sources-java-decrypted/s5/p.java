package s5;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class p extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f8575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8577e;

    public p(r rVar, float f9, float f10) {
        this.f8575c = rVar;
        this.f8576d = f9;
        this.f8577e = f10;
    }

    @Override // s5.t
    public final void a(Matrix matrix, r5.a aVar, int i9, Canvas canvas) {
        r rVar = this.f8575c;
        float f9 = rVar.f8586c;
        float f10 = this.f8577e;
        float f11 = rVar.f8585b;
        float f12 = this.f8576d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f9 - f10, f11 - f12), 0.0f);
        Matrix matrix2 = this.f8589a;
        matrix2.set(matrix);
        matrix2.preTranslate(f12, f10);
        matrix2.preRotate(b());
        aVar.getClass();
        rectF.bottom += i9;
        rectF.offset(0.0f, -i9);
        int[] iArr = r5.a.f7976i;
        iArr[0] = aVar.f7985f;
        iArr[1] = aVar.f7984e;
        iArr[2] = aVar.f7983d;
        Paint paint = aVar.f7982c;
        float f13 = rectF.left;
        paint.setShader(new LinearGradient(f13, rectF.top, f13, rectF.bottom, iArr, r5.a.f7977j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        r rVar = this.f8575c;
        return (float) Math.toDegrees(Math.atan((rVar.f8586c - this.f8577e) / (rVar.f8585b - this.f8576d)));
    }
}
