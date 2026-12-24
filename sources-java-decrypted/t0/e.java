package t0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f8718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f8719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f8720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f8721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p f8722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p f8723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p f8724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p f8725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p f8726i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p f8727j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p f8728k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p f8729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p f8730m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p f8731n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final p f8732o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p f8733p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final s f8734q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final k f8735r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p f8736s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final l f8737t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final d[] f8738u;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f8718a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f8719b = fArr2;
        q qVar = new q(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        q qVar2 = new q(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        r rVar = j.f8752d;
        p pVar = new p("sRGB IEC61966-2.1", fArr, rVar, qVar, 0);
        f8720c = pVar;
        p pVar2 = new p("sRGB IEC61966-2.1 (Linear)", fArr, rVar, 1.0d, 0.0f, 1.0f, 1);
        f8721d = pVar2;
        p pVar3 = new p("scRGB-nl IEC 61966-2-2:2003", fArr, rVar, null, new g6.j(0), new g6.j(1), -0.799f, 2.399f, qVar, 2);
        f8722e = pVar3;
        p pVar4 = new p("scRGB IEC 61966-2-2:2003", fArr, rVar, 1.0d, -0.5f, 7.499f, 3);
        f8723f = pVar4;
        p pVar5 = new p("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, rVar, new q(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f8724g = pVar5;
        p pVar6 = new p("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, rVar, new q(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f8725h = pVar6;
        p pVar7 = new p("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new r(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f8726i = pVar7;
        p pVar8 = new p("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, rVar, qVar, 7);
        f8727j = pVar8;
        p pVar9 = new p("NTSC (1953)", fArr2, j.f8749a, new q(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        f8728k = pVar9;
        p pVar10 = new p("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, rVar, new q(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        f8729l = pVar10;
        p pVar11 = new p("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, rVar, 2.2d, 0.0f, 1.0f, 10);
        f8730m = pVar11;
        p pVar12 = new p("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, j.f8750b, new q(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        f8731n = pVar12;
        r rVar2 = j.f8751c;
        p pVar13 = new p("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, rVar2, 1.0d, -65504.0f, 65504.0f, 12);
        f8732o = pVar13;
        p pVar14 = new p("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, rVar2, 1.0d, -65504.0f, 65504.0f, 13);
        f8733p = pVar14;
        s sVar = new s("Generic XYZ", c.f8711b, 14);
        f8734q = sVar;
        long j5 = c.f8712c;
        k kVar = new k("Generic L*a*b*", j5, 15);
        f8735r = kVar;
        p pVar15 = new p("None", fArr, rVar, qVar2, 16);
        f8736s = pVar15;
        l lVar = new l("Oklab", j5, 17);
        f8737t = lVar;
        f8738u = new d[]{pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, pVar9, pVar10, pVar11, pVar12, pVar13, pVar14, sVar, kVar, pVar15, lVar};
    }
}
