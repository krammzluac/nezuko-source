package q;

import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7278s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p0 f7272t = new p0(2);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final p0 f7273u = new p0(3);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p0 f7274v = new p0(4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final p0 f7275w = new p0(5);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p0 f7276x = new p0(6);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final p0 f7277y = new p0(7);
    public static final p0 z = new p0(8);
    public static final p0 A = new p0(9);
    public static final p0 B = new p0(10);
    public static final p0 C = new p0(11);
    public static final p0 D = new p0(12);
    public static final p0 E = new p0(13);
    public static final p0 F = new p0(14);
    public static final p0 G = new p0(15);
    public static final p0 H = new p0(16);
    public static final p0 I = new p0(17);
    public static final p0 J = new p0(18);
    public static final p0 K = new p0(19);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0(int i9) {
        super(1);
        this.f7278s = i9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f7278s;
        switch (i9) {
            case 0:
                k kVar = (k) obj;
                switch (i9) {
                    case 0:
                        v4.d.m(kVar, "$this$null");
                        return lVar;
                    default:
                        v4.d.m(kVar, "$this$null");
                        return lVar;
                }
            case 1:
                k kVar2 = (k) obj;
                switch (i9) {
                    case 0:
                        v4.d.m(kVar2, "$this$null");
                        return lVar;
                    default:
                        v4.d.m(kVar2, "$this$null");
                        return lVar;
                }
            case 2:
                long j5 = ((w1.e) obj).f9605a;
                long j9 = w1.e.f9603b;
                if (j5 == j9) {
                    throw new IllegalStateException("DpOffset is unspecified".toString());
                }
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
                if (j5 != j9) {
                    return new o(fIntBitsToFloat, Float.intBitsToFloat((int) (j5 & 4294967295L)));
                }
                throw new IllegalStateException("DpOffset is unspecified".toString());
            case 3:
                o oVar = (o) obj;
                v4.d.m(oVar, "it");
                return new w1.e(s4.h.b(oVar.f7259a, oVar.f7260b));
            case 4:
                return new n(((w1.d) obj).f9602s);
            case 5:
                n nVar = (n) obj;
                v4.d.m(nVar, "it");
                return new w1.d(nVar.f7252a);
            case 6:
                return new n(((Number) obj).floatValue());
            case 7:
                n nVar2 = (n) obj;
                v4.d.m(nVar2, "it");
                return Float.valueOf(nVar2.f7252a);
            case NezukoMenu.$stable /* 8 */:
                long j10 = ((w1.g) obj).f9611a;
                int i10 = w1.g.f9610c;
                return new o((int) (j10 >> 32), (int) (j10 & 4294967295L));
            case 9:
                o oVar2 = (o) obj;
                v4.d.m(oVar2, "it");
                return new w1.g(a6.b.c(i8.d.X(oVar2.f7259a), i8.d.X(oVar2.f7260b)));
            case 10:
                long j11 = ((w1.h) obj).f9612a;
                return new o((int) (j11 >> 32), (int) (j11 & 4294967295L));
            case 11:
                o oVar3 = (o) obj;
                v4.d.m(oVar3, "it");
                return new w1.h(q4.a.e(i8.d.X(oVar3.f7259a), i8.d.X(oVar3.f7260b)));
            case 12:
                return new n(((Number) obj).intValue());
            case 13:
                n nVar3 = (n) obj;
                v4.d.m(nVar3, "it");
                return Integer.valueOf((int) nVar3.f7252a);
            case 14:
                long j12 = ((r0.c) obj).f7787a;
                return new o(r0.c.c(j12), r0.c.d(j12));
            case 15:
                o oVar4 = (o) obj;
                v4.d.m(oVar4, "it");
                return new r0.c(s7.z.f(oVar4.f7259a, oVar4.f7260b));
            case 16:
                r0.d dVar = (r0.d) obj;
                v4.d.m(dVar, "it");
                return new p(dVar.f7789a, dVar.f7790b, dVar.f7791c, dVar.f7792d);
            case 17:
                p pVar = (p) obj;
                v4.d.m(pVar, "it");
                return new r0.d(pVar.f7268a, pVar.f7269b, pVar.f7270c, pVar.f7271d);
            case 18:
                long j13 = ((r0.f) obj).f7804a;
                return new o(r0.f.d(j13), r0.f.b(j13));
            default:
                o oVar5 = (o) obj;
                v4.d.m(oVar5, "it");
                return new r0.f(s7.z.i(oVar5.f7259a, oVar5.f7260b));
        }
    }
}
