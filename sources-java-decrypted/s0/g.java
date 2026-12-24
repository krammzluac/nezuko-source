package s0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class g implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f8379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f8380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f8381c;

    public g(Path path) {
        v4.d.m(path, "internalPath");
        this.f8379a = path;
        this.f8380b = new RectF();
        this.f8381c = new float[8];
        new Matrix();
    }

    public final void a(r0.e eVar) {
        v4.d.m(eVar, "roundRect");
        RectF rectF = this.f8380b;
        rectF.set(eVar.f7793a, eVar.f7794b, eVar.f7795c, eVar.f7796d);
        long j5 = eVar.f7797e;
        float fB = r0.a.b(j5);
        float[] fArr = this.f8381c;
        fArr[0] = fB;
        fArr[1] = r0.a.c(j5);
        long j9 = eVar.f7798f;
        fArr[2] = r0.a.b(j9);
        fArr[3] = r0.a.c(j9);
        long j10 = eVar.f7799g;
        fArr[4] = r0.a.b(j10);
        fArr[5] = r0.a.c(j10);
        long j11 = eVar.f7800h;
        fArr[6] = r0.a.b(j11);
        fArr[7] = r0.a.c(j11);
        this.f8379a.addRoundRect(rectF, fArr, Path.Direction.CCW);
    }

    public final boolean b(x xVar, x xVar2, int i9) {
        Path.Op op;
        if (i9 == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i9 == 1) {
            op = Path.Op.INTERSECT;
        } else if (i9 == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i9 == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(xVar instanceof g)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        g gVar = (g) xVar;
        if (xVar2 instanceof g) {
            return this.f8379a.op(gVar.f8379a, ((g) xVar2).f8379a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void c() {
        this.f8379a.reset();
    }
}
