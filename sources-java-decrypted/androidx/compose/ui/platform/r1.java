package androidx.compose.ui.platform;

import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7.e f1071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Matrix f1072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Matrix f1073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f1074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f1075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1076f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1077g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1078h = true;

    public r1(c1 c1Var) {
        this.f1071a = c1Var;
    }

    public final float[] a(Object obj) {
        float[] fArr = this.f1075e;
        if (fArr == null) {
            fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
            this.f1075e = fArr;
        }
        if (this.f1077g) {
            this.f1078h = j1.p(b(obj), fArr);
            this.f1077g = false;
        }
        if (this.f1078h) {
            return fArr;
        }
        return null;
    }

    public final float[] b(Object obj) {
        float[] fArr = this.f1074d;
        if (fArr == null) {
            fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
            this.f1074d = fArr;
        }
        if (!this.f1076f) {
            return fArr;
        }
        Matrix matrix = this.f1072b;
        if (matrix == null) {
            matrix = new Matrix();
            this.f1072b = matrix;
        }
        this.f1071a.invoke(obj, matrix);
        Matrix matrix2 = this.f1073c;
        if (matrix2 == null || !v4.d.c(matrix, matrix2)) {
            androidx.compose.ui.graphics.a.j(matrix, fArr);
            this.f1072b = matrix2;
            this.f1073c = matrix;
        }
        this.f1076f = false;
        return fArr;
    }

    public final void c() {
        this.f1076f = true;
        this.f1077g = true;
    }
}
