package e1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends g1.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f4117a = new l0();

    @Override // e1.v
    public final w a(y yVar, List list, long j5) {
        v4.d.m(yVar, "$this$measure");
        boolean zIsEmpty = list.isEmpty();
        z6.r rVar = z6.r.f11104s;
        if (zIsEmpty) {
            return yVar.f(w1.a.h(j5), w1.a.g(j5), rVar, j0.f4113u);
        }
        if (list.size() == 1) {
            i0 i0VarA = ((u) list.get(0)).a(j5);
            return yVar.f(v4.d.u(i0VarA.f4108s, w1.a.h(j5), w1.a.f(j5)), v4.d.u(i0VarA.f4109t, w1.a.g(j5), w1.a.e(j5)), rVar, new u.z(i0VarA, 3));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            arrayList.add(((u) list.get(i9)).a(j5));
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size2; i10++) {
            i0 i0Var = (i0) arrayList.get(i10);
            iMax = Math.max(i0Var.f4108s, iMax);
            iMax2 = Math.max(i0Var.f4109t, iMax2);
        }
        return yVar.f(v4.d.u(iMax, w1.a.h(j5), w1.a.f(j5)), v4.d.u(iMax2, w1.a.g(j5), w1.a.e(j5)), rVar, new p.c(2, arrayList));
    }
}
