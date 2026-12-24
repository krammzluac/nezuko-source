package t0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p f8739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f8740i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f8741j;

    public g(p pVar, p pVar2, int i9) {
        float[] fArrI0;
        super(pVar2, pVar, pVar2, null);
        this.f8739h = pVar;
        this.f8740i = pVar2;
        r rVar = pVar2.f8765d;
        r rVar2 = pVar.f8765d;
        boolean zB = q4.a.B(rVar2, rVar);
        float[] fArrI1 = pVar.f8770i;
        float[] fArrA0 = pVar2.f8771j;
        if (zB) {
            fArrI0 = q4.a.i0(fArrA0, fArrI1);
        } else {
            float[] fArrA = rVar2.a();
            r rVar3 = pVar2.f8765d;
            float[] fArrA2 = rVar3.a();
            r rVar4 = j.f8750b;
            boolean zB2 = q4.a.B(rVar2, rVar4);
            float[] fArr = j.f8753e;
            float[] fArr2 = b.f8708b.f8709a;
            if (!zB2) {
                float[] fArrCopyOf = Arrays.copyOf(fArr, 3);
                v4.d.l(fArrCopyOf, "copyOf(this, size)");
                fArrI1 = q4.a.i0(q4.a.z(fArr2, fArrA, fArrCopyOf), fArrI1);
            }
            if (!q4.a.B(rVar3, rVar4)) {
                float[] fArrCopyOf2 = Arrays.copyOf(fArr, 3);
                v4.d.l(fArrCopyOf2, "copyOf(this, size)");
                fArrA0 = q4.a.a0(q4.a.i0(q4.a.z(fArr2, fArrA2, fArrCopyOf2), pVar2.f8770i));
            }
            fArrI0 = q4.a.i0(fArrA0, i9 == 3 ? q4.a.j0(new float[]{fArrA[0] / fArrA2[0], fArrA[1] / fArrA2[1], fArrA[2] / fArrA2[2]}, fArrI1) : fArrI1);
        }
        this.f8741j = fArrI0;
    }

    @Override // t0.h
    public final long a(float f9, float f10, float f11, float f12) {
        p pVar = this.f8739h;
        float fC = (float) pVar.f8775n.c(f9);
        double d9 = f10;
        m mVar = pVar.f8775n;
        float fC2 = (float) mVar.c(d9);
        float fC3 = (float) mVar.c(f11);
        float[] fArr = this.f8741j;
        float fL0 = q4.a.l0(fArr, fC, fC2, fC3);
        float fM0 = q4.a.m0(fArr, fC, fC2, fC3);
        float fN0 = q4.a.n0(fArr, fC, fC2, fC3);
        p pVar2 = this.f8740i;
        float fC4 = (float) pVar2.f8773l.c(fL0);
        double d10 = fM0;
        m mVar2 = pVar2.f8773l;
        return androidx.compose.ui.graphics.a.a(fC4, (float) mVar2.c(d10), (float) mVar2.c(fN0), f12, pVar2);
    }
}
