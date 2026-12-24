package u;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n implements e1.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f8909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n0.d f8910b;

    public n(n0.d dVar, boolean z) {
        this.f8909a = z;
        this.f8910b = dVar;
    }

    @Override // e1.v
    public final e1.w a(e1.y yVar, List list, long j5) {
        v4.d.m(yVar, "$this$MeasurePolicy");
        boolean zIsEmpty = list.isEmpty();
        z6.r rVar = z6.r.f11104s;
        if (zIsEmpty) {
            return yVar.f(w1.a.h(j5), w1.a.g(j5), rVar, j.f8882u);
        }
        long jA = this.f8909a ? j5 : w1.a.a(j5, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            e1.u uVar = (e1.u) list.get(0);
            uVar.n();
            e1.i0 i0VarA = uVar.a(jA);
            int iMax = Math.max(w1.a.h(j5), i0VarA.f4108s);
            int iMax2 = Math.max(w1.a.g(j5), i0VarA.f4109t);
            return yVar.f(iMax, iMax2, rVar, new l(i0VarA, uVar, yVar, iMax, iMax2, this.f8910b));
        }
        e1.i0[] i0VarArr = new e1.i0[list.size()];
        j7.q qVar = new j7.q();
        qVar.f5713s = w1.a.h(j5);
        j7.q qVar2 = new j7.q();
        qVar2.f5713s = w1.a.g(j5);
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            e1.u uVar2 = (e1.u) list.get(i9);
            uVar2.n();
            e1.i0 i0VarA2 = uVar2.a(jA);
            i0VarArr[i9] = i0VarA2;
            qVar.f5713s = Math.max(qVar.f5713s, i0VarA2.f4108s);
            qVar2.f5713s = Math.max(qVar2.f5713s, i0VarA2.f4109t);
        }
        return yVar.f(qVar.f5713s, qVar2.f5713s, rVar, new m(i0VarArr, list, yVar, qVar, qVar2, this.f8910b, 0));
    }
}
