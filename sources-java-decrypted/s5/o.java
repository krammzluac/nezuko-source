package s5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class o extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f8574c;

    public o(q qVar) {
        this.f8574c = qVar;
    }

    @Override // s5.t
    public final void a(Matrix matrix, r5.a aVar, int i9, Canvas canvas) {
        q qVar = this.f8574c;
        float f9 = qVar.f8583f;
        float f10 = qVar.f8584g;
        RectF rectF = new RectF(qVar.f8579b, qVar.f8580c, qVar.f8581d, qVar.f8582e);
        aVar.getClass();
        boolean z = f10 < 0.0f;
        Path path = aVar.f7986g;
        int[] iArr = r5.a.f7978k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = aVar.f7985f;
            iArr[2] = aVar.f7984e;
            iArr[3] = aVar.f7983d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f9, f10);
            path.close();
            float f11 = -i9;
            rectF.inset(f11, f11);
            iArr[0] = 0;
            iArr[1] = aVar.f7983d;
            iArr[2] = aVar.f7984e;
            iArr[3] = aVar.f7985f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f12 = 1.0f - (i9 / fWidth);
        float[] fArr = r5.a.f7979l;
        fArr[1] = f12;
        fArr[2] = ((1.0f - f12) / 2.0f) + f12;
        RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP);
        Paint paint = aVar.f7981b;
        paint.setShader(radialGradient);
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, aVar.f7987h);
        }
        canvas.drawArc(rectF, f9, f10, true, paint);
        canvas.restore();
    }
}
