package k1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f5789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y6.c f5790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y6.c f5791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f5792e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.ArrayList] */
    public i(c cVar, z zVar, List list, w1.b bVar, p1.d dVar) {
        String strSubstring;
        ?? arrayList;
        int i9;
        int i10;
        c cVar2 = cVar;
        v4.d.m(cVar2, "annotatedString");
        v4.d.m(list, "placeholders");
        v4.d.m(bVar, "density");
        v4.d.m(dVar, "fontFamilyResolver");
        this.f5788a = cVar2;
        this.f5789b = list;
        this.f5790c = v4.d.R(new h(this, 1));
        this.f5791d = v4.d.R(new h(this, 0));
        int i11 = d.f5770a;
        m mVar = zVar.f5894b;
        v4.d.m(mVar, "defaultParagraphStyle");
        String str = cVar2.f5765s;
        int length = str.length();
        z6.q qVar = z6.q.f11103s;
        List list2 = cVar2.f5767u;
        list2 = list2 == null ? qVar : list2;
        ArrayList arrayList2 = new ArrayList();
        int size = list2.size();
        int i12 = 0;
        int i13 = 0;
        while (i12 < size) {
            b bVar2 = (b) list2.get(i12);
            m mVar2 = (m) bVar2.f5760a;
            List list3 = list2;
            int i14 = bVar2.f5761b;
            int i15 = size;
            if (i14 != i13) {
                arrayList2.add(new b(i13, i14, mVar));
            }
            m mVarA = mVar.a(mVar2);
            i13 = bVar2.f5762c;
            arrayList2.add(new b(i14, i13, mVarA));
            i12++;
            list2 = list3;
            size = i15;
        }
        if (i13 != length) {
            arrayList2.add(new b(i13, length, mVar));
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new b(0, 0, mVar));
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        int i16 = 0;
        while (i16 < size2) {
            b bVar3 = (b) arrayList2.get(i16);
            int i17 = bVar3.f5761b;
            int i18 = bVar3.f5762c;
            if (i17 != i18) {
                strSubstring = str.substring(i17, i18);
                v4.d.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = "";
            }
            if (i17 == i18 || (arrayList = cVar2.f5766t) == 0) {
                arrayList = 0;
            } else if (i17 != 0 || i18 < str.length()) {
                ArrayList arrayList4 = new ArrayList(arrayList.size());
                int size3 = arrayList.size();
                int i19 = 0;
                ?? r8 = arrayList;
                while (i19 < size3) {
                    int i20 = size3;
                    Object obj = r8.get(i19);
                    ?? r20 = r8;
                    b bVar4 = (b) obj;
                    if (d.b(i17, i18, bVar4.f5761b, bVar4.f5762c)) {
                        arrayList4.add(obj);
                    }
                    i19++;
                    size3 = i20;
                    r8 = r20;
                }
                arrayList = new ArrayList(arrayList4.size());
                int i21 = 0;
                for (int size4 = arrayList4.size(); i21 < size4; size4 = size4) {
                    b bVar5 = (b) arrayList4.get(i21);
                    arrayList.add(new b(v4.d.u(bVar5.f5761b, i17, i18) - i17, v4.d.u(bVar5.f5762c, i17, i18) - i17, bVar5.f5760a));
                    i21++;
                    arrayList4 = arrayList4;
                }
            }
            m mVar3 = (m) bVar3.f5760a;
            if (mVar3.f5804b == null) {
                mVar3 = new m(mVar3.f5803a, mVar.f5804b, mVar3.f5805c, mVar3.f5806d, mVar3.f5807e, mVar3.f5808f, mVar3.f5809g, mVar3.f5810h, mVar3.f5811i);
            }
            z zVar2 = new z(zVar.f5893a, mVar.a(mVar3));
            ?? r10 = arrayList == 0 ? qVar : arrayList;
            List list4 = this.f5789b;
            ArrayList arrayList5 = new ArrayList(list4.size());
            int size5 = list4.size();
            int i22 = 0;
            while (true) {
                i9 = bVar3.f5761b;
                if (i22 >= size5) {
                    break;
                }
                Object obj2 = list4.get(i22);
                b bVar6 = (b) obj2;
                if (d.b(i9, i18, bVar6.f5761b, bVar6.f5762c)) {
                    arrayList5.add(obj2);
                }
                i22++;
            }
            ArrayList arrayList6 = new ArrayList(arrayList5.size());
            int size6 = arrayList5.size();
            for (int i23 = 0; i23 < size6; i23++) {
                b bVar7 = (b) arrayList5.get(i23);
                int i24 = bVar7.f5761b;
                if (i9 > i24 || (i10 = bVar7.f5762c) > i18) {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.".toString());
                }
                arrayList6.add(new b(i24 - i9, i10 - i9, bVar7.f5760a));
            }
            ArrayList arrayList7 = arrayList3;
            arrayList7.add(new k(new s1.c(zVar2, dVar, bVar, strSubstring, r10, arrayList6), i9, i18));
            i16++;
            arrayList3 = arrayList7;
            size2 = size2;
            arrayList2 = arrayList2;
            str = str;
            qVar = qVar;
            cVar2 = cVar;
        }
        this.f5792e = arrayList3;
    }

    @Override // k1.l
    public final float a() {
        return ((Number) this.f5790c.getValue()).floatValue();
    }

    @Override // k1.l
    public final boolean b() {
        ArrayList arrayList = this.f5792e;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (((k) arrayList.get(i9)).f5800a.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // k1.l
    public final float c() {
        return ((Number) this.f5791d.getValue()).floatValue();
    }
}
