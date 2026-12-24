package w0;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends j7.i implements i7.g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9511s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f9512t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g1(int i9, Object obj) {
        super(4);
        this.f9511s = i9;
        this.f9512t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0068  */
    @Override // i7.g
    public final Object z(Object obj, Object obj2, Object obj3, Object obj4) {
        int i9 = this.f9511s;
        Object obj5 = this.f9512t;
        switch (i9) {
            case 0:
                ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                c0.m mVar = (c0.m) obj3;
                if ((((Number) obj4).intValue() & 11) == 2) {
                    c0.d0 d0Var = (c0.d0) mVar;
                    if (d0Var.x()) {
                        d0Var.P();
                    } else {
                        q4.a.h(((e) obj5).f9469f, null, mVar, 0, 2);
                    }
                } else {
                    q4.a.h(((e) obj5).f9469f, null, mVar, 0, 2);
                }
                return y6.l.f10897a;
            default:
                p1.l lVar = (p1.l) obj2;
                int i10 = ((p1.j) obj3).f7028a;
                int i11 = ((p1.k) obj4).f7029a;
                v4.d.m(lVar, "fontWeight");
                s1.c cVar = (s1.c) obj5;
                p1.s sVarB = ((p1.f) cVar.f8426e).b((p1.e) obj, lVar, i10, i11);
                if (sVarB instanceof p1.r) {
                    Object obj6 = ((p1.r) sVarB).f7043s;
                    v4.d.k(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
                    return (Typeface) obj6;
                }
                d.e eVar = new d.e(sVarB, cVar.f8431j);
                cVar.f8431j = eVar;
                Object obj7 = eVar.f3641v;
                v4.d.k(obj7, "null cannot be cast to non-null type android.graphics.Typeface");
                return (Typeface) obj7;
        }
    }
}
