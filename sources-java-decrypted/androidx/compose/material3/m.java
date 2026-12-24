package androidx.compose.material3;

/* JADX INFO: loaded from: classes.dex */
public final class m extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f803t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i9, String str) {
        super(1);
        this.f802s = i9;
        this.f803t = str;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f802s;
        String str = this.f803t;
        switch (i9) {
            case 0:
                i1.r rVar = (i1.r) obj;
                switch (i9) {
                    case 0:
                        v4.d.m(rVar, "$this$semantics");
                        p7.e[] eVarArr = i1.p.f5220a;
                        v4.d.m(str, "value");
                        ((i1.f) rVar).f(i1.n.f5195a, v4.d.T(str));
                        i1.p.a(rVar, 5);
                        return lVar;
                    default:
                        v4.d.m(rVar, "$this$fakeSemanticsNode");
                        p7.e[] eVarArr2 = i1.p.f5220a;
                        v4.d.m(str, "value");
                        ((i1.f) rVar).f(i1.n.f5195a, v4.d.T(str));
                        return lVar;
                }
            case 1:
                i1.r rVar2 = (i1.r) obj;
                switch (i9) {
                    case 0:
                        v4.d.m(rVar2, "$this$semantics");
                        p7.e[] eVarArr3 = i1.p.f5220a;
                        v4.d.m(str, "value");
                        ((i1.f) rVar2).f(i1.n.f5195a, v4.d.T(str));
                        i1.p.a(rVar2, 5);
                        return lVar;
                    default:
                        v4.d.m(rVar2, "$this$fakeSemanticsNode");
                        p7.e[] eVarArr4 = i1.p.f5220a;
                        v4.d.m(str, "value");
                        ((i1.f) rVar2).f(i1.n.f5195a, v4.d.T(str));
                        return lVar;
                }
            case 2:
                return Boolean.valueOf(v4.d.c((String) obj, str));
            default:
                String str2 = (String) obj;
                v4.d.m(str2, "line");
                return str + str2;
        }
    }
}
