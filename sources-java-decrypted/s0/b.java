package s0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f8356a = c.f8366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f8357b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f8358c = new Rect();

    @Override // s0.p
    public final void a() {
        this.f8356a.restore();
    }

    @Override // s0.p
    public final void b(float f9, float f10, float f11, float f12, float f13, float f14, e eVar) {
        this.f8356a.drawRoundRect(f9, f10, f11, f12, f13, f14, eVar.f8372a);
    }

    @Override // s0.p
    public final void c(r0.d dVar, e eVar) {
        v4.d.m(eVar, "paint");
        h(dVar.f7789a, dVar.f7790b, dVar.f7791c, dVar.f7792d, eVar);
    }

    @Override // s0.p
    public final void d(float f9, long j5, e eVar) {
        this.f8356a.drawCircle(r0.c.c(j5), r0.c.d(j5), f9, eVar.f8372a);
    }

    @Override // s0.p
    public final void e() {
        this.f8356a.save();
    }

    @Override // s0.p
    public final void f(x xVar, e eVar) {
        v4.d.m(xVar, "path");
        Canvas canvas = this.f8356a;
        if (!(xVar instanceof g)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((g) xVar).f8379a, eVar.f8372a);
    }

    @Override // s0.p
    public final void g() {
        z.a(this.f8356a, false);
    }

    @Override // s0.p
    public final void h(float f9, float f10, float f11, float f12, e eVar) {
        v4.d.m(eVar, "paint");
        this.f8356a.drawRect(f9, f10, f11, f12, eVar.f8372a);
    }

    @Override // s0.p
    public final void i(r0.d dVar, int i9) {
        n(dVar.f7789a, dVar.f7790b, dVar.f7791c, dVar.f7792d, i9);
    }

    @Override // s0.p
    public final void j(d dVar, long j5, long j9, long j10, long j11, e eVar) {
        v4.d.m(dVar, "image");
        Canvas canvas = this.f8356a;
        int i9 = w1.g.f9610c;
        int i10 = (int) (j5 >> 32);
        Rect rect = this.f8357b;
        rect.left = i10;
        int i11 = (int) (j5 & 4294967295L);
        rect.top = i11;
        rect.right = i10 + ((int) (j9 >> 32));
        rect.bottom = i11 + ((int) (j9 & 4294967295L));
        int i12 = (int) (j10 >> 32);
        Rect rect2 = this.f8358c;
        rect2.left = i12;
        int i13 = (int) (j10 & 4294967295L);
        rect2.top = i13;
        rect2.right = i12 + ((int) (j11 >> 32));
        rect2.bottom = i13 + ((int) (j11 & 4294967295L));
        canvas.drawBitmap(dVar.f8371a, rect, rect2, eVar.f8372a);
    }

    @Override // s0.p
    public final void k(float[] fArr) {
        int i9 = 0;
        while (i9 < 4) {
            int i10 = 0;
            while (i10 < 4) {
                if (fArr[(i9 * 4) + i10] != (i9 == i10 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    float f9 = fArr[2];
                    if (f9 == 0.0f) {
                        float f10 = fArr[6];
                        if (f10 == 0.0f && fArr[10] == 1.0f && fArr[14] == 0.0f) {
                            float f11 = fArr[8];
                            if (f11 == 0.0f && fArr[9] == 0.0f && fArr[11] == 0.0f) {
                                float f12 = fArr[0];
                                float f13 = fArr[1];
                                float f14 = fArr[3];
                                float f15 = fArr[4];
                                float f16 = fArr[5];
                                float f17 = fArr[7];
                                float f18 = fArr[12];
                                float f19 = fArr[13];
                                float f20 = fArr[15];
                                fArr[0] = f12;
                                fArr[1] = f15;
                                fArr[2] = f18;
                                fArr[3] = f13;
                                fArr[4] = f16;
                                fArr[5] = f19;
                                fArr[6] = f14;
                                fArr[7] = f17;
                                fArr[8] = f20;
                                matrix.setValues(fArr);
                                fArr[0] = f12;
                                fArr[1] = f13;
                                fArr[2] = f9;
                                fArr[3] = f14;
                                fArr[4] = f15;
                                fArr[5] = f16;
                                fArr[6] = f10;
                                fArr[7] = f17;
                                fArr[8] = f11;
                                this.f8356a.concat(matrix);
                                return;
                            }
                        }
                    }
                    throw new IllegalArgumentException("Android does not support arbitrary transforms".toString());
                }
                i10++;
            }
            i9++;
        }
    }

    @Override // s0.p
    public final void l() {
        this.f8356a.scale(-1.0f, 1.0f);
    }

    @Override // s0.p
    public final void m() {
        z.a(this.f8356a, true);
    }

    @Override // s0.p
    public final void n(float f9, float f10, float f11, float f12, int i9) {
        this.f8356a.clipRect(f9, f10, f11, f12, i9 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // s0.p
    public final void o(float f9, float f10) {
        this.f8356a.translate(f9, f10);
    }

    @Override // s0.p
    public final void p(x xVar, int i9) {
        v4.d.m(xVar, "path");
        Canvas canvas = this.f8356a;
        if (!(xVar instanceof g)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((g) xVar).f8379a, i9 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    public final Canvas q() {
        return this.f8356a;
    }

    public final void r(Canvas canvas) {
        v4.d.m(canvas, "<set-?>");
        this.f8356a = canvas;
    }
}
