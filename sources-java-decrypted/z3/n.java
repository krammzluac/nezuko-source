package z3;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Matrix f11044p = new Matrix();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f11045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f11046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f11047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Paint f11048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f11049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PathMeasure f11050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f11051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11053i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f11055k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11056l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f11057m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Boolean f11058n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final o.b f11059o;

    public n() {
        this.f11047c = new Matrix();
        this.f11052h = 0.0f;
        this.f11053i = 0.0f;
        this.f11054j = 0.0f;
        this.f11055k = 0.0f;
        this.f11056l = 255;
        this.f11057m = null;
        this.f11058n = null;
        this.f11059o = new o.b();
        this.f11051g = new k();
        this.f11045a = new Path();
        this.f11046b = new Path();
    }

    public final void a(k kVar, Matrix matrix, Canvas canvas, int i9, int i10) {
        int i11;
        float f9;
        kVar.f11028a.set(matrix);
        Matrix matrix2 = kVar.f11028a;
        matrix2.preConcat(kVar.f11037j);
        canvas.save();
        char c9 = 0;
        int i12 = 0;
        while (true) {
            ArrayList arrayList = kVar.f11029b;
            if (i12 >= arrayList.size()) {
                canvas.restore();
                return;
            }
            l lVar = (l) arrayList.get(i12);
            if (lVar instanceof k) {
                a((k) lVar, matrix2, canvas, i9, i10);
            } else {
                if (lVar instanceof m) {
                    m mVar = (m) lVar;
                    float f10 = i9 / this.f11054j;
                    float f11 = i10 / this.f11055k;
                    float fMin = Math.min(f10, f11);
                    Matrix matrix3 = this.f11047c;
                    matrix3.set(matrix2);
                    matrix3.postScale(f10, f11);
                    float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                    matrix2.mapVectors(fArr);
                    float fHypot = (float) Math.hypot(fArr[c9], fArr[1]);
                    i11 = i12;
                    float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f12 = (fArr[0] * fArr[3]) - (fArr[1] * fArr[2]);
                    float fMax = Math.max(fHypot, fHypot2);
                    float fAbs = fMax > 0.0f ? Math.abs(f12) / fMax : 0.0f;
                    if (fAbs != 0.0f) {
                        mVar.getClass();
                        Path path = this.f11045a;
                        path.reset();
                        k2.f[] fVarArr = mVar.f11040a;
                        if (fVarArr != null) {
                            k2.f.b(fVarArr, path);
                        }
                        Path path2 = this.f11046b;
                        path2.reset();
                        if (mVar instanceof i) {
                            path2.setFillType(mVar.f11042c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            path2.addPath(path, matrix3);
                            canvas.clipPath(path2);
                        } else {
                            j jVar = (j) mVar;
                            float f13 = jVar.f11022j;
                            if (f13 != 0.0f || jVar.f11023k != 1.0f) {
                                float f14 = jVar.f11024l;
                                float f15 = (f13 + f14) % 1.0f;
                                float f16 = (jVar.f11023k + f14) % 1.0f;
                                if (this.f11050f == null) {
                                    this.f11050f = new PathMeasure();
                                }
                                this.f11050f.setPath(path, false);
                                float length = this.f11050f.getLength();
                                float f17 = f15 * length;
                                float f18 = f16 * length;
                                path.reset();
                                if (f17 > f18) {
                                    this.f11050f.getSegment(f17, length, path, true);
                                    f9 = 0.0f;
                                    this.f11050f.getSegment(0.0f, f18, path, true);
                                } else {
                                    f9 = 0.0f;
                                    this.f11050f.getSegment(f17, f18, path, true);
                                }
                                path.rLineTo(f9, f9);
                            }
                            path2.addPath(path, matrix3);
                            d0.b bVar = jVar.f11019g;
                            if ((((Shader) bVar.f3793b) == null && bVar.f3792a == 0) ? false : true) {
                                if (this.f11049e == null) {
                                    Paint paint = new Paint(1);
                                    this.f11049e = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                }
                                Paint paint2 = this.f11049e;
                                Object obj = bVar.f3793b;
                                if (((Shader) obj) != null) {
                                    Shader shader = (Shader) obj;
                                    shader.setLocalMatrix(matrix3);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(jVar.f11021i * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(255);
                                    int i13 = bVar.f3792a;
                                    float f19 = jVar.f11021i;
                                    PorterDuff.Mode mode = q.B;
                                    paint2.setColor((i13 & 16777215) | (((int) (Color.alpha(i13) * f19)) << 24));
                                }
                                paint2.setColorFilter(null);
                                path2.setFillType(jVar.f11042c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                canvas.drawPath(path2, paint2);
                            }
                            d0.b bVar2 = jVar.f11017e;
                            if (((Shader) bVar2.f3793b) != null || bVar2.f3792a != 0) {
                                if (this.f11048d == null) {
                                    Paint paint3 = new Paint(1);
                                    this.f11048d = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = this.f11048d;
                                Paint.Join join = jVar.f11026n;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = jVar.f11025m;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(jVar.f11027o);
                                Object obj2 = bVar2.f3793b;
                                if (((Shader) obj2) != null) {
                                    Shader shader2 = (Shader) obj2;
                                    shader2.setLocalMatrix(matrix3);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(jVar.f11020h * 255.0f));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(255);
                                    int i14 = bVar2.f3792a;
                                    float f20 = jVar.f11020h;
                                    PorterDuff.Mode mode2 = q.B;
                                    paint4.setColor((i14 & 16777215) | (((int) (Color.alpha(i14) * f20)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(jVar.f11018f * fAbs * fMin);
                                canvas.drawPath(path2, paint4);
                            }
                        }
                    }
                }
                i12 = i11 + 1;
                c9 = 0;
            }
            i11 = i12;
            i12 = i11 + 1;
            c9 = 0;
        }
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f11056l;
    }

    public void setAlpha(float f9) {
        setRootAlpha((int) (f9 * 255.0f));
    }

    public void setRootAlpha(int i9) {
        this.f11056l = i9;
    }

    public n(n nVar) {
        this.f11047c = new Matrix();
        this.f11052h = 0.0f;
        this.f11053i = 0.0f;
        this.f11054j = 0.0f;
        this.f11055k = 0.0f;
        this.f11056l = 255;
        this.f11057m = null;
        this.f11058n = null;
        o.b bVar = new o.b();
        this.f11059o = bVar;
        this.f11051g = new k(nVar.f11051g, bVar);
        this.f11045a = new Path(nVar.f11045a);
        this.f11046b = new Path(nVar.f11046b);
        this.f11052h = nVar.f11052h;
        this.f11053i = nVar.f11053i;
        this.f11054j = nVar.f11054j;
        this.f11055k = nVar.f11055k;
        this.f11056l = nVar.f11056l;
        this.f11057m = nVar.f11057m;
        String str = nVar.f11057m;
        if (str != null) {
            bVar.put(str, this);
        }
        this.f11058n = nVar.f11058n;
    }
}
