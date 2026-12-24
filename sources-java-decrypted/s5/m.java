package s5;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u[] f8560a = new u[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix[] f8561b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix[] f8562c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f8563d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f8564e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f8565f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f8566g = new u();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f8567h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f8568i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f8569j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f8570k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f8571l = true;

    public m() {
        for (int i9 = 0; i9 < 4; i9++) {
            this.f8560a[i9] = new u();
            this.f8561b[i9] = new Matrix();
            this.f8562c[i9] = new Matrix();
        }
    }

    public final void a(k kVar, float f9, RectF rectF, z zVar, Path path) {
        int i9;
        Matrix[] matrixArr;
        float[] fArr;
        Matrix[] matrixArr2;
        u[] uVarArr;
        float fCenterX;
        float f10;
        e eVar;
        Path path2;
        c cVar;
        i8.l lVar;
        float f11;
        float f12;
        m mVar = this;
        Path path3 = path;
        path.rewind();
        Path path4 = mVar.f8564e;
        path4.rewind();
        Path path5 = mVar.f8565f;
        path5.rewind();
        path5.addRect(rectF, Path.Direction.CW);
        int i10 = 0;
        while (true) {
            matrixArr = mVar.f8562c;
            fArr = mVar.f8567h;
            matrixArr2 = mVar.f8561b;
            uVarArr = mVar.f8560a;
            if (i10 >= 4) {
                break;
            }
            if (i10 == 1) {
                cVar = kVar.f8553g;
            } else if (i10 != 2) {
                cVar = i10 != 3 ? kVar.f8552f : kVar.f8551e;
            } else {
                cVar = kVar.f8554h;
            }
            if (i10 == 1) {
                lVar = kVar.f8549c;
            } else if (i10 != 2) {
                lVar = i10 != 3 ? kVar.f8548b : kVar.f8547a;
            } else {
                lVar = kVar.f8550d;
            }
            u uVar = uVarArr[i10];
            lVar.getClass();
            lVar.k(f9, cVar.a(rectF), uVar);
            float f13 = ((i10 + 1) % 4) * 90;
            matrixArr2[i10].reset();
            PointF pointF = mVar.f8563d;
            if (i10 != 1) {
                if (i10 != 2) {
                    f11 = i10 != 3 ? rectF.right : rectF.left;
                    f12 = rectF.top;
                } else {
                    f11 = rectF.left;
                }
                pointF.set(f11, f12);
                matrixArr2[i10].setTranslate(pointF.x, pointF.y);
                matrixArr2[i10].preRotate(f13);
                u uVar2 = uVarArr[i10];
                fArr[0] = uVar2.f8592c;
                fArr[1] = uVar2.f8593d;
                matrixArr2[i10].mapPoints(fArr);
                matrixArr[i10].reset();
                matrixArr[i10].setTranslate(fArr[0], fArr[1]);
                matrixArr[i10].preRotate(f13);
                i10 = r10;
            } else {
                f11 = rectF.right;
            }
            f12 = rectF.bottom;
            pointF.set(f11, f12);
            matrixArr2[i10].setTranslate(pointF.x, pointF.y);
            matrixArr2[i10].preRotate(f13);
            u uVar3 = uVarArr[i10];
            fArr[0] = uVar3.f8592c;
            fArr[1] = uVar3.f8593d;
            matrixArr2[i10].mapPoints(fArr);
            matrixArr[i10].reset();
            matrixArr[i10].setTranslate(fArr[0], fArr[1]);
            matrixArr[i10].preRotate(f13);
            i10 = r10;
        }
        int i11 = 0;
        for (i9 = 4; i11 < i9; i9 = 4) {
            u uVar4 = uVarArr[i11];
            fArr[0] = uVar4.f8590a;
            fArr[1] = uVar4.f8591b;
            matrixArr2[i11].mapPoints(fArr);
            if (i11 == 0) {
                path3.moveTo(fArr[0], fArr[1]);
            } else {
                path3.lineTo(fArr[0], fArr[1]);
            }
            uVarArr[i11].b(matrixArr2[i11], path3);
            if (zVar != 0) {
                u uVar5 = uVarArr[i11];
                Matrix matrix = matrixArr2[i11];
                BitSet bitSet = ((g) zVar.f10818t).f8530v;
                uVar5.getClass();
                bitSet.set(i11, false);
                t[] tVarArr = ((g) zVar.f10818t).f8528t;
                uVar5.a(uVar5.f8595f);
                tVarArr[i11] = new n(new ArrayList(uVar5.f8597h), new Matrix(matrix));
            }
            int i12 = i11 + 1;
            int i13 = i12 % 4;
            u uVar6 = uVarArr[i11];
            fArr[0] = uVar6.f8592c;
            fArr[1] = uVar6.f8593d;
            matrixArr2[i11].mapPoints(fArr);
            u uVar7 = uVarArr[i13];
            float f14 = uVar7.f8590a;
            float[] fArr2 = mVar.f8568i;
            fArr2[0] = f14;
            fArr2[1] = uVar7.f8591b;
            matrixArr2[i13].mapPoints(fArr2);
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            u uVar8 = uVarArr[i11];
            fArr[0] = uVar8.f8592c;
            fArr[1] = uVar8.f8593d;
            matrixArr2[i11].mapPoints(fArr);
            if (i11 == 1 || i11 == 3) {
                fCenterX = rectF.centerX();
                f10 = fArr[0];
            } else {
                fCenterX = rectF.centerY();
                f10 = fArr[1];
            }
            Math.abs(fCenterX - f10);
            u uVar9 = mVar.f8566g;
            uVar9.d(0.0f, 270.0f, 0.0f);
            if (i11 == 1) {
                eVar = kVar.f8557k;
            } else if (i11 != 2) {
                eVar = i11 != 3 ? kVar.f8556j : kVar.f8555i;
            } else {
                eVar = kVar.f8558l;
            }
            eVar.getClass();
            uVar9.c(fMax, 0.0f);
            Path path6 = mVar.f8569j;
            path6.reset();
            uVar9.b(matrixArr[i11], path6);
            if (mVar.f8571l && (mVar.b(path6, i11) || mVar.b(path6, i13))) {
                path6.op(path6, path5, Path.Op.DIFFERENCE);
                fArr[0] = uVar9.f8590a;
                fArr[1] = uVar9.f8591b;
                matrixArr[i11].mapPoints(fArr);
                path4.moveTo(fArr[0], fArr[1]);
                uVar9.b(matrixArr[i11], path4);
                path2 = path;
            } else {
                path2 = path;
                uVar9.b(matrixArr[i11], path2);
            }
            if (zVar != 0) {
                Matrix matrix2 = matrixArr[i11];
                ((g) zVar.f10818t).f8530v.set(i11 + 4, false);
                t[] tVarArr2 = ((g) zVar.f10818t).f8529u;
                uVar9.a(uVar9.f8595f);
                tVarArr2[i11] = new n(new ArrayList(uVar9.f8597h), new Matrix(matrix2));
            }
            mVar = this;
            path3 = path2;
            i11 = i12;
        }
        Path path7 = path3;
        path.close();
        path4.close();
        if (path4.isEmpty()) {
            return;
        }
        path7.op(path4, Path.Op.UNION);
    }

    public final boolean b(Path path, int i9) {
        Path path2 = this.f8570k;
        path2.reset();
        this.f8560a[i9].b(this.f8561b[i9], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
