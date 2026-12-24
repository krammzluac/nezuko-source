package s5;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class q extends s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RectF f8578h = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8584g;

    public q(float f9, float f10, float f11, float f12) {
        this.f8579b = f9;
        this.f8580c = f10;
        this.f8581d = f11;
        this.f8582e = f12;
    }

    @Override // s5.s
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f8587a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF = f8578h;
        rectF.set(this.f8579b, this.f8580c, this.f8581d, this.f8582e);
        path.arcTo(rectF, this.f8583f, this.f8584g, false);
        path.transform(matrix);
    }
}
