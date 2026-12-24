package k1;

import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5825s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final q f5819t = new q(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final q f5820u = new q(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final q f5821v = new q(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final q f5822w = new q(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final q f5823x = new q(4);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final q f5824y = new q(5);
    public static final q z = new q(6);
    public static final q A = new q(7);
    public static final q B = new q(8);
    public static final q C = new q(9);
    public static final q D = new q(10);
    public static final q E = new q(11);
    public static final q F = new q(12);
    public static final q G = new q(13);
    public static final q H = new q(14);
    public static final q I = new q(15);
    public static final q J = new q(16);
    public static final q K = new q(17);
    public static final q L = new q(18);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i9) {
        super(2);
        this.f5825s = i9;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        e eVar;
        Object obj3;
        k0.k kVar;
        int i9 = 0;
        switch (this.f5825s) {
            case 0:
                k0.b bVar = (k0.b) obj;
                c cVar = (c) obj2;
                v4.d.m(bVar, "$this$Saver");
                v4.d.m(cVar, "it");
                Object[] objArr = new Object[4];
                k0.k kVar2 = s.f5833a;
                objArr[0] = cVar.f5765s;
                List list = z6.q.f11103s;
                List list2 = cVar.f5766t;
                if (list2 == null) {
                    list2 = list;
                }
                k0.k kVar3 = s.f5834b;
                objArr[1] = s.a(list2, kVar3, bVar);
                List list3 = cVar.f5767u;
                if (list3 != null) {
                    list = list3;
                }
                objArr[2] = s.a(list, kVar3, bVar);
                objArr[3] = s.a(cVar.f5768v, kVar3, bVar);
                return v4.d.d(objArr);
            case 1:
                k0.b bVar2 = (k0.b) obj;
                List list4 = (List) obj2;
                v4.d.m(bVar2, "$this$Saver");
                v4.d.m(list4, "it");
                ArrayList arrayList = new ArrayList(list4.size());
                int size = list4.size();
                while (i9 < size) {
                    arrayList.add(s.a((b) list4.get(i9), s.f5835c, bVar2));
                    i9++;
                }
                return arrayList;
            case 2:
                k0.b bVar3 = (k0.b) obj;
                b bVar4 = (b) obj2;
                v4.d.m(bVar3, "$this$Saver");
                v4.d.m(bVar4, "it");
                Object objA = bVar4.f5760a;
                if (objA instanceof m) {
                    eVar = e.f5771s;
                } else if (objA instanceof t) {
                    eVar = e.f5772t;
                } else if (objA instanceof c0) {
                    eVar = e.f5773u;
                } else {
                    eVar = objA instanceof b0 ? e.f5774v : e.f5775w;
                }
                int iOrdinal = eVar.ordinal();
                if (iOrdinal == 0) {
                    v4.d.k(objA, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                    obj3 = (m) objA;
                    kVar = s.f5838f;
                } else if (iOrdinal == 1) {
                    v4.d.k(objA, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                    obj3 = (t) objA;
                    kVar = s.f5839g;
                } else {
                    if (iOrdinal != 2) {
                        if (iOrdinal == 3) {
                            v4.d.k(objA, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                            obj3 = (b0) objA;
                            kVar = s.f5837e;
                        } else {
                            if (iOrdinal != 4) {
                                throw new androidx.fragment.app.q();
                            }
                            k0.k kVar4 = s.f5833a;
                        }
                        return v4.d.d(eVar, objA, Integer.valueOf(bVar4.f5761b), Integer.valueOf(bVar4.f5762c), bVar4.f5763d);
                    }
                    v4.d.k(objA, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                    obj3 = (c0) objA;
                    kVar = s.f5836d;
                }
                objA = s.a(obj3, kVar, bVar3);
                return v4.d.d(eVar, objA, Integer.valueOf(bVar4.f5761b), Integer.valueOf(bVar4.f5762c), bVar4.f5763d);
            case 3:
                float f9 = ((v1.a) obj2).f9092a;
                v4.d.m((k0.b) obj, "$this$Saver");
                return Float.valueOf(f9);
            case 4:
                long j5 = ((s0.r) obj2).f8404a;
                v4.d.m((k0.b) obj, "$this$Saver");
                return new y6.j(j5);
            case 5:
                p1.l lVar = (p1.l) obj2;
                v4.d.m((k0.b) obj, "$this$Saver");
                v4.d.m(lVar, "it");
                return Integer.valueOf(lVar.f7035s);
            case 6:
                k0.b bVar5 = (k0.b) obj;
                r1.d dVar = (r1.d) obj2;
                v4.d.m(bVar5, "$this$Saver");
                v4.d.m(dVar, "it");
                List list5 = dVar.f7810s;
                ArrayList arrayList2 = new ArrayList(list5.size());
                int size2 = list5.size();
                while (i9 < size2) {
                    arrayList2.add(s.a((r1.c) list5.get(i9), s.f5851s, bVar5));
                    i9++;
                }
                return arrayList2;
            case 7:
                r1.c cVar2 = (r1.c) obj2;
                v4.d.m((k0.b) obj, "$this$Saver");
                v4.d.m(cVar2, "it");
                return cVar2.a();
            case NezukoMenu.$stable /* 8 */:
                long j9 = ((r0.c) obj2).f7787a;
                v4.d.m((k0.b) obj, "$this$Saver");
                if (r0.c.a(j9, r0.c.f7785d)) {
                    return Boolean.FALSE;
                }
                Float fValueOf = Float.valueOf(r0.c.c(j9));
                k0.k kVar5 = s.f5833a;
                return v4.d.d(fValueOf, Float.valueOf(r0.c.d(j9)));
            case 9:
                k0.b bVar6 = (k0.b) obj;
                m mVar = (m) obj2;
                v4.d.m(bVar6, "$this$Saver");
                v4.d.m(mVar, "it");
                k0.k kVar6 = s.f5833a;
                v1.r rVar = v1.r.f9119c;
                return v4.d.d(mVar.f5803a, mVar.f5804b, s.a(new w1.j(mVar.f5805c), s.f5848p, bVar6), s.a(mVar.f5806d, s.f5842j, bVar6));
            case 10:
                k0.b bVar7 = (k0.b) obj;
                s0.c0 c0Var = (s0.c0) obj2;
                v4.d.m(bVar7, "$this$Saver");
                v4.d.m(c0Var, "it");
                return v4.d.d(s.a(new s0.r(c0Var.f8368a), s.f5847o, bVar7), s.a(new r0.c(c0Var.f8369b), s.f5849q, bVar7), Float.valueOf(c0Var.f8370c));
            case 11:
                k0.b bVar8 = (k0.b) obj;
                t tVar = (t) obj2;
                v4.d.m(bVar8, "$this$Saver");
                v4.d.m(tVar, "it");
                s0.r rVar2 = new s0.r(tVar.f5852a.a());
                k0.k kVar7 = s.f5847o;
                w1.j jVar = new w1.j(tVar.f5853b);
                k0.k kVar8 = s.f5848p;
                p1.l lVar2 = p1.l.f7030t;
                k0.k kVar9 = s.f5843k;
                k0.k kVar10 = s.f5844l;
                k0.k kVar11 = s.f5841i;
                k0.k kVar12 = s.f5850r;
                k0.k kVar13 = s.f5840h;
                s0.c0 c0Var2 = s0.c0.f8367d;
                return v4.d.d(s.a(rVar2, kVar7, bVar8), s.a(jVar, kVar8, bVar8), s.a(tVar.f5854c, kVar9, bVar8), tVar.f5855d, tVar.f5856e, -1, tVar.f5858g, s.a(new w1.j(tVar.f5859h), kVar8, bVar8), s.a(tVar.f5860i, kVar10, bVar8), s.a(tVar.f5861j, kVar11, bVar8), s.a(tVar.f5862k, kVar12, bVar8), s.a(new s0.r(tVar.f5863l), kVar7, bVar8), s.a(tVar.f5864m, kVar13, bVar8), s.a(tVar.f5865n, s.f5846n, bVar8));
            case 12:
                v1.l lVar3 = (v1.l) obj2;
                v4.d.m((k0.b) obj, "$this$Saver");
                v4.d.m(lVar3, "it");
                return Integer.valueOf(lVar3.f9111a);
            case 13:
                v1.q qVar = (v1.q) obj2;
                v4.d.m((k0.b) obj, "$this$Saver");
                v4.d.m(qVar, "it");
                return v4.d.d(Float.valueOf(qVar.f9117a), Float.valueOf(qVar.f9118b));
            case 14:
                k0.b bVar9 = (k0.b) obj;
                v1.r rVar3 = (v1.r) obj2;
                v4.d.m(bVar9, "$this$Saver");
                v4.d.m(rVar3, "it");
                w1.j jVar2 = new w1.j(rVar3.f9120a);
                k0.k kVar14 = s.f5848p;
                return v4.d.d(s.a(jVar2, kVar14, bVar9), s.a(new w1.j(rVar3.f9121b), kVar14, bVar9));
            case 15:
                long j10 = ((y) obj2).f5891a;
                v4.d.m((k0.b) obj, "$this$Saver");
                int i10 = y.f5890c;
                Integer numValueOf = Integer.valueOf((int) (j10 >> 32));
                k0.k kVar15 = s.f5833a;
                return v4.d.d(numValueOf, Integer.valueOf((int) (j10 & 4294967295L)));
            case 16:
                long j11 = ((w1.j) obj2).f9618a;
                v4.d.m((k0.b) obj, "$this$Saver");
                Float fValueOf2 = Float.valueOf(w1.j.c(j11));
                k0.k kVar16 = s.f5833a;
                return v4.d.d(fValueOf2, new w1.k(w1.j.b(j11)));
            case 17:
                b0 b0Var = (b0) obj2;
                v4.d.m((k0.b) obj, "$this$Saver");
                v4.d.m(b0Var, "it");
                k0.k kVar17 = s.f5833a;
                return b0Var.f5764a;
            default:
                c0 c0Var3 = (c0) obj2;
                v4.d.m((k0.b) obj, "$this$Saver");
                v4.d.m(c0Var3, "it");
                k0.k kVar18 = s.f5833a;
                return c0Var3.f5769a;
        }
    }
}
