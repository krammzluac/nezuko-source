package c0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class z extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2669s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f2670t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(int i9, int i10) {
        super(3);
        this.f2669s = i10;
        this.f2670t = i9;
    }

    public final void a(e eVar, l2 l2Var, i0 i0Var) {
        int i9 = this.f2669s;
        int i10 = this.f2670t;
        switch (i9) {
            case 0:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                l2Var.a(i10);
                return;
            case 1:
                v4.d.m(eVar, "applier");
                v4.d.m(l2Var, "<anonymous parameter 1>");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                for (int i11 = 0; i11 < i10; i11++) {
                    eVar.e();
                }
                return;
            default:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                if (!(l2Var.f2549m == 0)) {
                    e0.q("Cannot move a group while inserting".toString());
                    throw null;
                }
                if (!(i10 >= 0)) {
                    e0.q("Parameter offset is out of bounds".toString());
                    throw null;
                }
                if (i10 == 0) {
                    return;
                }
                int i12 = l2Var.f2554r;
                int i13 = l2Var.f2555s;
                int i14 = l2Var.f2543g;
                int iF = i12;
                while (i10 > 0) {
                    iF += e0.f(l2Var.f2538b, l2Var.p(iF));
                    if (iF > i14) {
                        e0.q("Parameter offset is out of bounds".toString());
                        throw null;
                    }
                    i10--;
                }
                int iF2 = e0.f(l2Var.f2538b, l2Var.p(iF));
                int i15 = l2Var.f2544h;
                int iG = l2Var.g(l2Var.f2538b, l2Var.p(iF));
                int i16 = iF + iF2;
                int iG2 = l2Var.g(l2Var.f2538b, l2Var.p(i16));
                int i17 = iG2 - iG;
                l2Var.t(i17, Math.max(l2Var.f2554r - 1, 0));
                l2Var.s(iF2);
                int[] iArr = l2Var.f2538b;
                int iP = l2Var.p(i16) * 5;
                z6.k.C(l2Var.p(i12) * 5, iP, (iF2 * 5) + iP, iArr, iArr);
                if (i17 > 0) {
                    Object[] objArr = l2Var.f2539c;
                    z6.k.D(i15, l2Var.h(iG + i17), l2Var.h(iG2 + i17), objArr, objArr);
                }
                int i18 = iG + i17;
                int i19 = i18 - i15;
                int i20 = l2Var.f2546j;
                int i21 = l2Var.f2547k;
                int length = l2Var.f2539c.length;
                int i22 = l2Var.f2548l;
                int i23 = i12 + iF2;
                int i24 = i12;
                while (i24 < i23) {
                    int iP2 = l2Var.p(i24);
                    int i25 = i23;
                    int i26 = i19;
                    iArr[(iP2 * 5) + 4] = l2.i(l2.i(l2Var.g(iArr, iP2) - i19, i22 < iP2 ? 0 : i20, i21, length), l2Var.f2546j, l2Var.f2547k, l2Var.f2539c.length);
                    i24++;
                    i19 = i26;
                    i23 = i25;
                    i20 = i20;
                    i21 = i21;
                }
                int i27 = i16 + iF2;
                int iO = l2Var.o();
                int iJ = e0.j(l2Var.f2540d, i16, iO);
                ArrayList arrayList = new ArrayList();
                if (iJ >= 0) {
                    while (iJ < l2Var.f2540d.size()) {
                        Object obj = l2Var.f2540d.get(iJ);
                        v4.d.l(obj, "anchors[index]");
                        d dVar = (d) obj;
                        int iC = l2Var.c(dVar);
                        if (iC >= i16 && iC < i27) {
                            arrayList.add(dVar);
                            l2Var.f2540d.remove(iJ);
                        }
                    }
                }
                int i28 = i12 - i16;
                int size = arrayList.size();
                for (int i29 = 0; i29 < size; i29++) {
                    d dVar2 = (d) arrayList.get(i29);
                    int iC2 = l2Var.c(dVar2) + i28;
                    if (iC2 >= l2Var.f2541e) {
                        dVar2.f2428a = -(iO - iC2);
                    } else {
                        dVar2.f2428a = iC2;
                    }
                    l2Var.f2540d.add(e0.j(l2Var.f2540d, iC2, iO), dVar2);
                }
                if (!(!l2Var.B(i16, iF2))) {
                    e0.q("Unexpectedly removed anchors".toString());
                    throw null;
                }
                l2Var.m(i13, l2Var.f2543g, i12);
                if (i17 > 0) {
                    l2Var.C(i18, i17, i16 - 1);
                    return;
                }
                return;
        }
    }

    @Override // i7.f
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f2669s) {
            case 0:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
            case 1:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
            default:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
        }
        return lVar;
    }
}
