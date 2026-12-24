package k1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5786s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i f5787t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(i iVar, int i9) {
        super(0);
        this.f5786s = i9;
        this.f5787t = iVar;
    }

    public final Float a() {
        l lVar;
        l lVar2;
        int i9 = this.f5786s;
        float fC = 0.0f;
        Object obj = null;
        i iVar = this.f5787t;
        int i10 = 1;
        switch (i9) {
            case 0:
                ArrayList arrayList = iVar.f5792e;
                if (!arrayList.isEmpty()) {
                    Object obj2 = arrayList.get(0);
                    float fC2 = ((k) obj2).f5800a.c();
                    int iK = v4.d.K(arrayList);
                    if (1 <= iK) {
                        while (true) {
                            Object obj3 = arrayList.get(i10);
                            float fC3 = ((k) obj3).f5800a.c();
                            if (Float.compare(fC2, fC3) < 0) {
                                obj2 = obj3;
                                fC2 = fC3;
                            }
                            if (i10 != iK) {
                                i10++;
                            }
                        }
                    }
                    obj = obj2;
                }
                k kVar = (k) obj;
                if (kVar != null && (lVar = kVar.f5800a) != null) {
                    fC = lVar.c();
                }
                return Float.valueOf(fC);
            default:
                ArrayList arrayList2 = iVar.f5792e;
                if (!arrayList2.isEmpty()) {
                    Object obj4 = arrayList2.get(0);
                    float fA = ((k) obj4).f5800a.a();
                    int iK2 = v4.d.K(arrayList2);
                    if (1 <= iK2) {
                        while (true) {
                            Object obj5 = arrayList2.get(i10);
                            float fA2 = ((k) obj5).f5800a.a();
                            if (Float.compare(fA, fA2) < 0) {
                                obj4 = obj5;
                                fA = fA2;
                            }
                            if (i10 != iK2) {
                                i10++;
                            }
                        }
                    }
                    obj = obj4;
                }
                k kVar2 = (k) obj;
                if (kVar2 != null && (lVar2 = kVar2.f5800a) != null) {
                    fC = lVar2.a();
                }
                return Float.valueOf(fC);
        }
    }

    @Override // i7.a
    public final /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f5786s) {
            case 0:
                break;
        }
        return a();
    }
}
