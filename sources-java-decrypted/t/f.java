package t;

import c0.j1;
import c0.n2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f implements v7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8691s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ List f8692t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ j1 f8693u;

    public /* synthetic */ f(ArrayList arrayList, j1 j1Var, int i9) {
        this.f8691s = i9;
        this.f8692t = arrayList;
        this.f8693u = j1Var;
    }

    public final Object c(k kVar) {
        o oVar;
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f8691s;
        j1 j1Var = this.f8693u;
        List list = this.f8692t;
        switch (i9) {
            case 0:
                if (kVar instanceof d) {
                    list.add(kVar);
                } else if (kVar instanceof e) {
                    list.remove(((e) kVar).f8690a);
                }
                ((n2) j1Var).a(Boolean.valueOf(!list.isEmpty()));
                break;
            case 1:
                if (kVar instanceof h) {
                    list.add(kVar);
                } else if (kVar instanceof i) {
                    list.remove(((i) kVar).f8697a);
                }
                ((n2) j1Var).a(Boolean.valueOf(!list.isEmpty()));
                break;
            default:
                if (kVar instanceof o) {
                    list.add(kVar);
                } else {
                    if (kVar instanceof p) {
                        oVar = ((p) kVar).f8704a;
                    } else if (kVar instanceof n) {
                        oVar = ((n) kVar).f8702a;
                    }
                    list.remove(oVar);
                }
                ((n2) j1Var).a(Boolean.valueOf(!list.isEmpty()));
                break;
        }
        return lVar;
    }

    @Override // v7.f
    public final /* bridge */ /* synthetic */ Object e(Object obj, c7.e eVar) {
        int i9 = this.f8691s;
        y6.l lVar = y6.l.f10897a;
        switch (i9) {
            case 0:
                c((k) obj);
                break;
            case 1:
                c((k) obj);
                break;
            default:
                c((k) obj);
                break;
        }
        return lVar;
    }
}
