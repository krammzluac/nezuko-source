package p;

import androidx.compose.ui.platform.s1;
import c0.j1;
import c0.n2;

/* JADX INFO: loaded from: classes.dex */
public final class f implements v7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6910s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f6911t;

    public /* synthetic */ f(int i9, Object obj) {
        this.f6910s = i9;
        this.f6911t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    @Override // v7.f
    public final Object e(Object obj, c7.e eVar) {
        l0.s sVar;
        Object obj2;
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f6910s;
        Object obj3 = this.f6911t;
        switch (i9) {
            case 0:
                ((n2) ((j1) obj3)).a(Boolean.valueOf(((Boolean) obj).booleanValue()));
                break;
            case 1:
                t.k kVar = (t.k) obj;
                if (!(kVar instanceof t.h)) {
                    if (kVar instanceof t.i) {
                        sVar = (l0.s) obj3;
                        obj2 = ((t.i) kVar).f8697a;
                    } else if (kVar instanceof t.d) {
                        ((l0.s) obj3).add(kVar);
                        break;
                    } else if (kVar instanceof t.e) {
                        sVar = (l0.s) obj3;
                        obj2 = ((t.e) kVar).f8690a;
                    } else if (kVar instanceof t.o) {
                        ((l0.s) obj3).add(kVar);
                        break;
                    } else if (kVar instanceof t.p) {
                        sVar = (l0.s) obj3;
                        obj2 = ((t.p) kVar).f8704a;
                    } else if (kVar instanceof t.n) {
                        sVar = (l0.s) obj3;
                        obj2 = ((t.n) kVar).f8702a;
                    } else if (kVar instanceof t.b) {
                        ((l0.s) obj3).add(kVar);
                        break;
                    } else if (kVar instanceof t.c) {
                        sVar = (l0.s) obj3;
                        obj2 = ((t.c) kVar).f8689a;
                    } else if (kVar instanceof t.a) {
                        sVar = (l0.s) obj3;
                        obj2 = ((t.a) kVar).f8688a;
                    }
                    sVar.remove(obj2);
                } else {
                    ((l0.s) obj3).add(kVar);
                }
                break;
            default:
                ((s1) obj3).f1087s.a(Float.valueOf(((Number) obj).floatValue()));
                break;
        }
        return lVar;
    }
}
