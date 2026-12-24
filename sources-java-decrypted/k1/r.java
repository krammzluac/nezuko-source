package k1;

import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5832s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final r f5826t = new r(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final r f5827u = new r(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final r f5828v = new r(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final r f5829w = new r(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final r f5830x = new r(4);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final r f5831y = new r(5);
    public static final r z = new r(6);
    public static final r A = new r(7);
    public static final r B = new r(8);
    public static final r C = new r(9);
    public static final r D = new r(10);
    public static final r E = new r(11);
    public static final r F = new r(12);
    public static final r G = new r(13);
    public static final r H = new r(14);
    public static final r I = new r(15);
    public static final r J = new r(16);
    public static final r K = new r(17);
    public static final r L = new r(18);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i9) {
        super(1);
        this.f5832s = i9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        List list;
        List list2;
        int i9 = 0;
        switch (this.f5832s) {
            case 0:
                v4.d.m(obj, "it");
                List list3 = (List) obj;
                Object obj2 = list3.get(1);
                k0.k kVar = s.f5834b;
                Boolean bool = Boolean.FALSE;
                List list4 = (v4.d.c(obj2, bool) || obj2 == null) ? null : (List) kVar.f5752b.invoke(obj2);
                Object obj3 = list3.get(2);
                List list5 = (v4.d.c(obj3, bool) || obj3 == null) ? null : (List) kVar.f5752b.invoke(obj3);
                Object obj4 = list3.get(0);
                String str = obj4 != null ? (String) obj4 : null;
                v4.d.j(str);
                if (list4 != null) {
                    List list6 = list4;
                    if (list6.isEmpty()) {
                        list6 = null;
                    }
                    list = list6;
                } else {
                    list = null;
                }
                if (list5 != null) {
                    List list7 = list5;
                    if (list7.isEmpty()) {
                        list7 = null;
                    }
                    list2 = list7;
                } else {
                    list2 = null;
                }
                Object obj5 = list3.get(3);
                return new c(str, list, list2, (v4.d.c(obj5, bool) || obj5 == null) ? null : (List) kVar.f5752b.invoke(obj5));
            case 1:
                v4.d.m(obj, "it");
                List list8 = (List) obj;
                ArrayList arrayList = new ArrayList(list8.size());
                int size = list8.size();
                while (i9 < size) {
                    Object obj6 = list8.get(i9);
                    b bVar = (v4.d.c(obj6, Boolean.FALSE) || obj6 == null) ? null : (b) s.f5835c.f5752b.invoke(obj6);
                    v4.d.j(bVar);
                    arrayList.add(bVar);
                    i9++;
                }
                return arrayList;
            case 2:
                v4.d.m(obj, "it");
                List list9 = (List) obj;
                Object obj7 = list9.get(0);
                e eVar = obj7 != null ? (e) obj7 : null;
                v4.d.j(eVar);
                Object obj8 = list9.get(2);
                Integer num = obj8 != null ? (Integer) obj8 : null;
                v4.d.j(num);
                int iIntValue = num.intValue();
                Object obj9 = list9.get(3);
                Integer num2 = obj9 != null ? (Integer) obj9 : null;
                v4.d.j(num2);
                int iIntValue2 = num2.intValue();
                Object obj10 = list9.get(4);
                String str2 = obj10 != null ? (String) obj10 : null;
                v4.d.j(str2);
                int iOrdinal = eVar.ordinal();
                if (iOrdinal == 0) {
                    Object obj11 = list9.get(1);
                    m mVar = (v4.d.c(obj11, Boolean.FALSE) || obj11 == null) ? null : (m) s.f5838f.f5752b.invoke(obj11);
                    v4.d.j(mVar);
                    return new b(mVar, iIntValue, iIntValue2, str2);
                }
                if (iOrdinal == 1) {
                    Object obj12 = list9.get(1);
                    t tVar = (v4.d.c(obj12, Boolean.FALSE) || obj12 == null) ? null : (t) s.f5839g.f5752b.invoke(obj12);
                    v4.d.j(tVar);
                    return new b(tVar, iIntValue, iIntValue2, str2);
                }
                if (iOrdinal == 2) {
                    Object obj13 = list9.get(1);
                    c0 c0Var = (v4.d.c(obj13, Boolean.FALSE) || obj13 == null) ? null : (c0) s.f5836d.f5752b.invoke(obj13);
                    v4.d.j(c0Var);
                    return new b(c0Var, iIntValue, iIntValue2, str2);
                }
                if (iOrdinal == 3) {
                    Object obj14 = list9.get(1);
                    b0 b0Var = (v4.d.c(obj14, Boolean.FALSE) || obj14 == null) ? null : (b0) s.f5837e.f5752b.invoke(obj14);
                    v4.d.j(b0Var);
                    return new b(b0Var, iIntValue, iIntValue2, str2);
                }
                if (iOrdinal != 4) {
                    throw new androidx.fragment.app.q();
                }
                Object obj15 = list9.get(1);
                String str3 = obj15 != null ? (String) obj15 : null;
                v4.d.j(str3);
                return new b(str3, iIntValue, iIntValue2, str2);
            case 3:
                v4.d.m(obj, "it");
                return new v1.a(((Float) obj).floatValue());
            case 4:
                v4.d.m(obj, "it");
                return new s0.r(((y6.j) obj).f10895s);
            case 5:
                v4.d.m(obj, "it");
                return new p1.l(((Integer) obj).intValue());
            case 6:
                v4.d.m(obj, "it");
                List list10 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list10.size());
                int size2 = list10.size();
                while (i9 < size2) {
                    Object obj16 = list10.get(i9);
                    r1.c cVar = (v4.d.c(obj16, Boolean.FALSE) || obj16 == null) ? null : (r1.c) s.f5851s.f5752b.invoke(obj16);
                    v4.d.j(cVar);
                    arrayList2.add(cVar);
                    i9++;
                }
                return new r1.d(arrayList2);
            case 7:
                v4.d.m(obj, "it");
                return new r1.c(r1.f.f7812a.b((String) obj));
            case NezukoMenu.$stable /* 8 */:
                v4.d.m(obj, "it");
                if (v4.d.c(obj, Boolean.FALSE)) {
                    return new r0.c(r0.c.f7785d);
                }
                List list11 = (List) obj;
                Object obj17 = list11.get(0);
                Float f9 = obj17 != null ? (Float) obj17 : null;
                v4.d.j(f9);
                float fFloatValue = f9.floatValue();
                Object obj18 = list11.get(1);
                Float f10 = obj18 != null ? (Float) obj18 : null;
                v4.d.j(f10);
                return new r0.c(s7.z.f(fFloatValue, f10.floatValue()));
            case 9:
                v4.d.m(obj, "it");
                List list12 = (List) obj;
                Object obj19 = list12.get(0);
                v1.k kVar2 = obj19 != null ? (v1.k) obj19 : null;
                Object obj20 = list12.get(1);
                v1.m mVar2 = obj20 != null ? (v1.m) obj20 : null;
                Object obj21 = list12.get(2);
                w1.k[] kVarArr = w1.j.f9616b;
                k0.k kVar3 = s.f5848p;
                Boolean bool2 = Boolean.FALSE;
                w1.j jVar = (v4.d.c(obj21, bool2) || obj21 == null) ? null : (w1.j) kVar3.f5752b.invoke(obj21);
                v4.d.j(jVar);
                long j5 = jVar.f9618a;
                Object obj22 = list12.get(3);
                v1.r rVar = v1.r.f9119c;
                return new m(kVar2, mVar2, j5, (v4.d.c(obj22, bool2) || obj22 == null) ? null : (v1.r) s.f5842j.f5752b.invoke(obj22), null, null, null, null, null);
            case 10:
                v4.d.m(obj, "it");
                List list13 = (List) obj;
                Object obj23 = list13.get(0);
                int i10 = s0.r.f8403h;
                k0.k kVar4 = s.f5847o;
                Boolean bool3 = Boolean.FALSE;
                s0.r rVar2 = (v4.d.c(obj23, bool3) || obj23 == null) ? null : (s0.r) kVar4.f5752b.invoke(obj23);
                v4.d.j(rVar2);
                long j9 = rVar2.f8404a;
                Object obj24 = list13.get(1);
                int i11 = r0.c.f7786e;
                r0.c cVar2 = (v4.d.c(obj24, bool3) || obj24 == null) ? null : (r0.c) s.f5849q.f5752b.invoke(obj24);
                v4.d.j(cVar2);
                long j10 = cVar2.f7787a;
                Object obj25 = list13.get(2);
                Float f11 = obj25 != null ? (Float) obj25 : null;
                v4.d.j(f11);
                return new s0.c0(j9, j10, f11.floatValue());
            case 11:
                v4.d.m(obj, "it");
                List list14 = (List) obj;
                Object obj26 = list14.get(0);
                int i12 = s0.r.f8403h;
                k0.k kVar5 = s.f5847o;
                Boolean bool4 = Boolean.FALSE;
                s0.r rVar3 = (v4.d.c(obj26, bool4) || obj26 == null) ? null : (s0.r) kVar5.f5752b.invoke(obj26);
                v4.d.j(rVar3);
                long j11 = rVar3.f8404a;
                Object obj27 = list14.get(1);
                w1.k[] kVarArr2 = w1.j.f9616b;
                k0.k kVar6 = s.f5848p;
                w1.j jVar2 = (v4.d.c(obj27, bool4) || obj27 == null) ? null : (w1.j) kVar6.f5752b.invoke(obj27);
                v4.d.j(jVar2);
                long j12 = jVar2.f9618a;
                Object obj28 = list14.get(2);
                p1.l lVar = p1.l.f7030t;
                p1.l lVar2 = (v4.d.c(obj28, bool4) || obj28 == null) ? null : (p1.l) s.f5843k.f5752b.invoke(obj28);
                Object obj29 = list14.get(3);
                p1.j jVar3 = obj29 != null ? (p1.j) obj29 : null;
                Object obj30 = list14.get(4);
                p1.k kVar7 = obj30 != null ? (p1.k) obj30 : null;
                Object obj31 = list14.get(6);
                String str4 = obj31 != null ? (String) obj31 : null;
                Object obj32 = list14.get(7);
                w1.j jVar4 = (v4.d.c(obj32, bool4) || obj32 == null) ? null : (w1.j) kVar6.f5752b.invoke(obj32);
                v4.d.j(jVar4);
                long j13 = jVar4.f9618a;
                Object obj33 = list14.get(8);
                v1.a aVar = (v4.d.c(obj33, bool4) || obj33 == null) ? null : (v1.a) s.f5844l.f5752b.invoke(obj33);
                Object obj34 = list14.get(9);
                v1.q qVar = (v4.d.c(obj34, bool4) || obj34 == null) ? null : (v1.q) s.f5841i.f5752b.invoke(obj34);
                Object obj35 = list14.get(10);
                r1.d dVar = (v4.d.c(obj35, bool4) || obj35 == null) ? null : (r1.d) s.f5850r.f5752b.invoke(obj35);
                Object obj36 = list14.get(11);
                s0.r rVar4 = (v4.d.c(obj36, bool4) || obj36 == null) ? null : (s0.r) kVar5.f5752b.invoke(obj36);
                v4.d.j(rVar4);
                long j14 = rVar4.f8404a;
                Object obj37 = list14.get(12);
                v1.l lVar3 = (v4.d.c(obj37, bool4) || obj37 == null) ? null : (v1.l) s.f5840h.f5752b.invoke(obj37);
                Object obj38 = list14.get(13);
                s0.c0 c0Var2 = s0.c0.f8367d;
                return new t(j11, j12, lVar2, jVar3, kVar7, (p1.e) null, str4, j13, aVar, qVar, dVar, j14, lVar3, (v4.d.c(obj38, bool4) || obj38 == null) ? null : (s0.c0) s.f5846n.f5752b.invoke(obj38), 32);
            case 12:
                v4.d.m(obj, "it");
                return new v1.l(((Integer) obj).intValue());
            case 13:
                v4.d.m(obj, "it");
                List list15 = (List) obj;
                return new v1.q(((Number) list15.get(0)).floatValue(), ((Number) list15.get(1)).floatValue());
            case 14:
                v4.d.m(obj, "it");
                List list16 = (List) obj;
                Object obj39 = list16.get(0);
                w1.k[] kVarArr3 = w1.j.f9616b;
                k0.k kVar8 = s.f5848p;
                Boolean bool5 = Boolean.FALSE;
                w1.j jVar5 = (v4.d.c(obj39, bool5) || obj39 == null) ? null : (w1.j) kVar8.f5752b.invoke(obj39);
                v4.d.j(jVar5);
                Object obj40 = list16.get(1);
                w1.j jVar6 = (v4.d.c(obj40, bool5) || obj40 == null) ? null : (w1.j) kVar8.f5752b.invoke(obj40);
                v4.d.j(jVar6);
                return new v1.r(jVar5.f9618a, jVar6.f9618a);
            case 15:
                v4.d.m(obj, "it");
                List list17 = (List) obj;
                Object obj41 = list17.get(0);
                Integer num3 = obj41 != null ? (Integer) obj41 : null;
                v4.d.j(num3);
                int iIntValue3 = num3.intValue();
                Object obj42 = list17.get(1);
                Integer num4 = obj42 != null ? (Integer) obj42 : null;
                v4.d.j(num4);
                return new y(s4.h.d(iIntValue3, num4.intValue()));
            case 16:
                v4.d.m(obj, "it");
                List list18 = (List) obj;
                Object obj43 = list18.get(0);
                Float f12 = obj43 != null ? (Float) obj43 : null;
                v4.d.j(f12);
                float fFloatValue2 = f12.floatValue();
                Object obj44 = list18.get(1);
                w1.k kVar9 = obj44 != null ? (w1.k) obj44 : null;
                v4.d.j(kVar9);
                return new w1.j(s4.h.U(fFloatValue2, kVar9.f9619a));
            case 17:
                v4.d.m(obj, "it");
                return new b0((String) obj);
            default:
                v4.d.m(obj, "it");
                return new c0((String) obj);
        }
    }
}
