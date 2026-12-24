package t0;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f8742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f8743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f8744g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f8745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f8746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f8747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f8748d;

    static {
        p pVar = e.f8720c;
        v4.d.m(pVar, "source");
        f8742e = new f(pVar, pVar, 1);
        l lVar = e.f8737t;
        f8743f = new h(pVar, lVar, 0);
        f8744g = new h(lVar, pVar, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(d dVar, d dVar2, int i9) {
        long j5 = dVar.f8716b;
        long j9 = c.f8710a;
        d dVarI = c.a(j5, j9) ? q4.a.i(dVar) : dVar;
        d dVarI2 = c.a(dVar2.f8716b, j9) ? q4.a.i(dVar2) : dVar2;
        float[] fArr = null;
        if (i9 == 3) {
            boolean zA = c.a(dVar.f8716b, j9);
            boolean zA2 = c.a(dVar2.f8716b, j9);
            if ((!zA || !zA2) && (zA || zA2)) {
                dVar = zA ? dVar : dVar2;
                float[] fArrA = j.f8753e;
                r rVar = ((p) dVar).f8765d;
                float[] fArrA2 = zA ? rVar.a() : fArrA;
                fArrA = zA2 ? rVar.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            }
        }
        this(dVar2, dVarI, dVarI2, fArr);
    }

    public long a(float f9, float f10, float f11, float f12) {
        d dVar = this.f8746b;
        long jD = dVar.d(f9, f10, f11);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE = dVar.e(f9, f10, f11);
        float[] fArr = this.f8748d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE *= fArr[2];
        }
        float f13 = fIntBitsToFloat2;
        float f14 = fIntBitsToFloat;
        return this.f8747c.f(f14, f13, fE, f12, this.f8745a);
    }

    public h(d dVar, d dVar2, d dVar3, float[] fArr) {
        this.f8745a = dVar;
        this.f8746b = dVar2;
        this.f8747c = dVar3;
        this.f8748d = fArr;
    }
}
