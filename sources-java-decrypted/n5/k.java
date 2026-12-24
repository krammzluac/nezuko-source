package n5;

import android.content.ContentResolver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i {
    public j D;
    public i.d E;

    @Override // n5.i
    public final boolean d(boolean z, boolean z8, boolean z9) {
        boolean zD = super.d(z, z8, z9);
        if (!isRunning()) {
            this.E.c();
        }
        a aVar = this.f6705u;
        ContentResolver contentResolver = this.f6703s.getContentResolver();
        aVar.getClass();
        float f9 = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (z && (z9 || (Build.VERSION.SDK_INT <= 22 && f9 > 0.0f))) {
            this.E.s();
        }
        return zD;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        this.D.c(canvas, getBounds(), b());
        j jVar = this.D;
        Paint paint = this.A;
        jVar.b(canvas, paint);
        int i9 = 0;
        while (true) {
            i.d dVar = this.E;
            Object obj = dVar.f5036c;
            if (i9 >= ((int[]) obj).length) {
                canvas.restore();
                return;
            }
            j jVar2 = this.D;
            Object obj2 = dVar.f5035b;
            int i10 = i9 * 2;
            jVar2.a(canvas, paint, ((float[]) obj2)[i10], ((float[]) obj2)[i10 + 1], ((int[]) obj)[i9]);
            i9++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((p) ((l) this.D).f6710a).f6695a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        this.D.getClass();
        return -1;
    }
}
