package p;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class d implements e1.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6897a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6898b;

    public d(l lVar) {
        v4.d.m(lVar, "scope");
        this.f6898b = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0272 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0136  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:81:0x020f  */
    /* JADX WARN: Code duplicated, block: B:83:0x021f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0227  */
    /* JADX WARN: Code duplicated, block: B:86:0x0269  */
    /* JADX WARN: Code duplicated, block: B:88:0x026f  */
    /* JADX WARN: Code duplicated, block: B:92:0x02c7  */
    @Override // e1.v
    public final e1.w a(e1.y yVar, List list, long j5) {
        Object obj;
        Object obj2;
        k1.x xVar;
        x.l lVar;
        long j9;
        k1.x xVar2;
        k1.x xVar3;
        x.l lVar2;
        int size;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size2;
        int i9;
        r0.d dVar;
        y6.e eVar;
        k1.x xVar4;
        int i10 = this.f6897a;
        Object obj3 = this.f6898b;
        switch (i10) {
            case 0:
                v4.d.m(yVar, "$this$measure");
                List list2 = list;
                ArrayList arrayList3 = new ArrayList(r7.e.y0(list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((e1.u) it.next()).a(j5));
                }
                if (arrayList3.isEmpty()) {
                    obj = null;
                } else {
                    obj = arrayList3.get(0);
                    int i11 = ((e1.i0) obj).f4108s;
                    int iK = v4.d.K(arrayList3);
                    if (1 <= iK) {
                        int i12 = 1;
                        while (true) {
                            Object obj4 = arrayList3.get(i12);
                            int i13 = ((e1.i0) obj4).f4108s;
                            if (i11 < i13) {
                                obj = obj4;
                                i11 = i13;
                            }
                            if (i12 != iK) {
                                i12++;
                            }
                        }
                    }
                }
                e1.i0 i0Var = (e1.i0) obj;
                int i14 = i0Var != null ? i0Var.f4108s : 0;
                if (arrayList3.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList3.get(0);
                    int i15 = ((e1.i0) obj5).f4109t;
                    int iK2 = v4.d.K(arrayList3);
                    if (1 <= iK2) {
                        int i16 = 1;
                        while (true) {
                            Object obj6 = arrayList3.get(i16);
                            int i17 = ((e1.i0) obj6).f4109t;
                            if (i15 < i17) {
                                obj5 = obj6;
                                i15 = i17;
                            }
                            if (i16 != iK2) {
                                i16++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                e1.i0 i0Var2 = (e1.i0) obj2;
                int i18 = i0Var2 != null ? i0Var2.f4109t : 0;
                ((l) obj3).f6940a.a(new w1.h(q4.a.e(i14, i18)));
                return yVar.f(i14, i18, z6.r.f11104s, new c(0, arrayList3));
            default:
                v4.d.m(yVar, "$this$measure");
                x.i iVar = (x.i) obj3;
                iVar.f10521a.f10542e.getValue();
                x.l lVar3 = iVar.f10521a;
                k1.x xVar5 = lVar3.f10540c;
                x.j jVar = lVar3.f10539b;
                w1.i layoutDirection = yVar.getLayoutDirection();
                jVar.getClass();
                v4.d.m(layoutDirection, "layoutDirection");
                int i19 = jVar.f10531f;
                boolean z = jVar.f10530e;
                int i20 = jVar.f10528c;
                if (xVar5 != null) {
                    k1.c cVar = jVar.f10526a;
                    v4.d.m(cVar, "text");
                    k1.z zVar = jVar.f10527b;
                    v4.d.m(zVar, "style");
                    List list3 = jVar.f10534i;
                    v4.d.m(list3, "placeholders");
                    w1.b bVar = jVar.f10532g;
                    v4.d.m(bVar, "density");
                    p1.d dVar2 = jVar.f10533h;
                    v4.d.m(dVar2, "fontFamilyResolver");
                    k1.g gVar = xVar5.f5884b;
                    if (gVar.f5778a.b()) {
                        j9 = j5;
                        xVar = xVar5;
                        lVar = lVar3;
                    } else {
                        k1.w wVar = xVar5.f5883a;
                        if (v4.d.c(wVar.f5873a, cVar)) {
                            k1.z zVar2 = wVar.f5874b;
                            zVar2.getClass();
                            if (zVar2 != zVar) {
                                xVar4 = xVar5;
                                if (v4.d.c(zVar2.f5894b, zVar.f5894b) && zVar2.f5893a.a(zVar.f5893a)) {
                                }
                                j9 = j5;
                                lVar = lVar3;
                                xVar = xVar4;
                            } else {
                                xVar4 = xVar5;
                            }
                            if (v4.d.c(wVar.f5875c, list3) && wVar.f5876d == i20 && wVar.f5877e == z && s4.h.y(wVar.f5878f, i19) && v4.d.c(wVar.f5879g, bVar) && wVar.f5880h == layoutDirection && v4.d.c(wVar.f5881i, dVar2)) {
                                int iH = w1.a.h(j5);
                                long j10 = wVar.f5882j;
                                if (iH == w1.a.h(j10) && ((!z && !s4.h.y(i19, 2)) || (w1.a.f(j5) == w1.a.f(j10) && w1.a.e(j5) == w1.a.e(j10)))) {
                                    xVar = xVar4;
                                    lVar = lVar3;
                                    xVar2 = new k1.x(new k1.w(wVar.f5873a, jVar.f10527b, wVar.f5875c, wVar.f5876d, wVar.f5877e, wVar.f5878f, wVar.f5879g, wVar.f5880h, wVar.f5881i, j5), gVar, a6.b.h(j5, q4.a.e(s7.z.t(gVar.f5781d), s7.z.t(gVar.f5782e))));
                                }
                            }
                            j9 = j5;
                            lVar = lVar3;
                            xVar = xVar4;
                        } else {
                            j9 = j5;
                            xVar = xVar5;
                            lVar = lVar3;
                        }
                    }
                    xVar3 = xVar;
                    if (v4.d.c(xVar3, xVar2)) {
                        lVar2 = lVar;
                    } else {
                        lVar2 = lVar;
                        lVar2.f10538a.invoke(xVar2);
                        if (xVar3 != null) {
                            v4.d.c(xVar3.f5883a.f5873a, xVar2.f5883a.f5873a);
                        }
                    }
                    lVar2.f10541d.a(y6.l.f10897a);
                    lVar2.f10540c = xVar2;
                    size = list.size();
                    arrayList = xVar2.f5888f;
                    if (size >= arrayList.size()) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    arrayList2 = new ArrayList(arrayList.size());
                    size2 = arrayList.size();
                    for (i9 = 0; i9 < size2; i9++) {
                        dVar = (r0.d) arrayList.get(i9);
                        if (dVar != null) {
                            eVar = new y6.e(((e1.u) list.get(i9)).a(a6.b.b((int) Math.floor(dVar.c()), (int) Math.floor(dVar.b()), 5)), new w1.g(a6.b.c(i8.d.X(dVar.f7789a), i8.d.X(dVar.f7790b))));
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            arrayList2.add(eVar);
                        }
                    }
                    long j11 = xVar2.f5885c;
                    int i21 = (int) (j11 >> 32);
                    int i22 = (int) (j11 & 4294967295L);
                    y6.e[] eVarArr = {new y6.e(e1.d.f4093a, Integer.valueOf(i8.d.X(xVar2.f5886d))), new y6.e(e1.d.f4094b, Integer.valueOf(i8.d.X(xVar2.f5887e)))};
                    LinkedHashMap linkedHashMap = new LinkedHashMap(c6.s(2));
                    z6.k.K(linkedHashMap, eVarArr);
                    return yVar.f(i21, i22, linkedHashMap, new x.g(1, arrayList2));
                }
                xVar = xVar5;
                lVar = lVar3;
                j9 = j5;
                jVar.a(layoutDirection);
                int iH2 = w1.a.h(j5);
                int iF = ((z || s4.h.y(i19, 2)) && w1.a.d(j5)) ? w1.a.f(j5) : Integer.MAX_VALUE;
                int i23 = (z || !s4.h.y(i19, 2)) ? i20 : 1;
                if (iH2 != iF) {
                    k1.i iVar2 = jVar.f10535j;
                    if (iVar2 == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    iF = v4.d.u(s7.z.t(iVar2.c()), iH2, iF);
                }
                k1.i iVar3 = jVar.f10535j;
                if (iVar3 == null) {
                    throw new IllegalStateException("layoutIntrinsics must be called first");
                }
                k1.g gVar2 = new k1.g(iVar3, a6.b.b(iF, w1.a.e(j5), 5), i23, s4.h.y(i19, 2));
                xVar2 = new k1.x(new k1.w(jVar.f10526a, jVar.f10527b, jVar.f10534i, jVar.f10528c, jVar.f10530e, jVar.f10531f, jVar.f10532g, layoutDirection, jVar.f10533h, j5), gVar2, a6.b.h(j9, q4.a.e(s7.z.t(gVar2.f5781d), s7.z.t(gVar2.f5782e))));
                xVar3 = xVar;
                if (v4.d.c(xVar3, xVar2)) {
                    lVar2 = lVar;
                    lVar2.f10538a.invoke(xVar2);
                    if (xVar3 != null) {
                        v4.d.c(xVar3.f5883a.f5873a, xVar2.f5883a.f5873a);
                    }
                } else {
                    lVar2 = lVar;
                }
                lVar2.f10541d.a(y6.l.f10897a);
                lVar2.f10540c = xVar2;
                size = list.size();
                arrayList = xVar2.f5888f;
                if (size >= arrayList.size()) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                arrayList2 = new ArrayList(arrayList.size());
                size2 = arrayList.size();
                while (i9 < size2) {
                    dVar = (r0.d) arrayList.get(i9);
                    if (dVar != null) {
                        eVar = new y6.e(((e1.u) list.get(i9)).a(a6.b.b((int) Math.floor(dVar.c()), (int) Math.floor(dVar.b()), 5)), new w1.g(a6.b.c(i8.d.X(dVar.f7789a), i8.d.X(dVar.f7790b))));
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        arrayList2.add(eVar);
                    }
                }
                long j12 = xVar2.f5885c;
                int i24 = (int) (j12 >> 32);
                int i25 = (int) (j12 & 4294967295L);
                y6.e[] eVarArr2 = {new y6.e(e1.d.f4093a, Integer.valueOf(i8.d.X(xVar2.f5886d))), new y6.e(e1.d.f4094b, Integer.valueOf(i8.d.X(xVar2.f5887e)))};
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(c6.s(2));
                z6.k.K(linkedHashMap2, eVarArr2);
                return yVar.f(i24, i25, linkedHashMap2, new x.g(1, arrayList2));
        }
    }

    public d(x.i iVar) {
        this.f6898b = iVar;
    }
}
