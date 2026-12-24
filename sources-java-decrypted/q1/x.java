package q1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class x extends j7.i implements i7.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final x f7422t = new x(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final x f7423u = new x(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final x f7424v = new x(2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7425s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(int i9) {
        super(1);
        this.f7425s = i9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f7425s) {
            case 0:
                v4.d.m(obj, "it");
                List list = (List) obj;
                Object obj2 = list.get(0);
                k0.k kVar = k1.s.f5833a;
                Boolean bool = Boolean.FALSE;
                k1.c cVar = (v4.d.c(obj2, bool) || obj2 == null) ? null : (k1.c) kVar.f5752b.invoke(obj2);
                v4.d.j(cVar);
                Object obj3 = list.get(1);
                int i9 = k1.y.f5890c;
                k1.y yVar = (v4.d.c(obj3, bool) || obj3 == null) ? null : (k1.y) k1.s.f5845m.f5752b.invoke(obj3);
                v4.d.j(yVar);
                return new y(cVar, yVar.f5891a, null);
            case 1:
                v4.d.m((List) obj, "it");
                return lVar;
            default:
                int i10 = ((h) obj).f7393a;
                return lVar;
        }
    }
}
