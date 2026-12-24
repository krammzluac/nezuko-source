package c0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class r extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2603s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f2604t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i9, Object obj) {
        super(3);
        this.f2603s = i9;
        this.f2604t = obj;
    }

    public final void a(e eVar, l2 l2Var, i0 i0Var) {
        int i9 = this.f2603s;
        Object obj = this.f2604t;
        switch (i9) {
            case 0:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "<anonymous parameter 1>");
                v4.d.m(i0Var, "rememberManager");
                j jVar = (j) obj;
                v4.d.m(jVar, "instance");
                ArrayList arrayList = i0Var.f2508e;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    i0Var.f2508e = arrayList;
                }
                arrayList.add(jVar);
                break;
            case 1:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "<anonymous parameter 1>");
                v4.d.m(i0Var, "rememberManager");
                i0Var.e((d2) obj);
                break;
            default:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                l2Var.L(obj);
                break;
        }
    }

    @Override // i7.f
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f2603s) {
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
