package r;

/* JADX INFO: loaded from: classes.dex */
public final class g extends j7.i implements i7.f {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final g f7573t = new g(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final g f7574u = new g(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7575s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i9) {
        super(3);
        this.f7575s = i9;
    }

    public final e1.w a(e1.y yVar, e1.u uVar, long j5) {
        z6.r rVar = z6.r.f11104s;
        switch (this.f7575s) {
            case 0:
                v4.d.m(yVar, "$this$layout");
                v4.d.m(uVar, "measurable");
                e1.i0 i0VarA = uVar.a(j5);
                int iG = yVar.g(m0.f7665a * 2);
                return yVar.f(i0VarA.J() - iG, i0VarA.I() - iG, rVar, new f(iG, 0, i0VarA));
            default:
                v4.d.m(yVar, "$this$layout");
                v4.d.m(uVar, "measurable");
                e1.i0 i0VarA2 = uVar.a(j5);
                int iG2 = yVar.g(m0.f7665a * 2);
                return yVar.f(i0VarA2.f4108s + iG2, i0VarA2.f4109t + iG2, rVar, new f(iG2, 1, i0VarA2));
        }
    }

    @Override // i7.f
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f7575s) {
            case 0:
                break;
        }
        return a((e1.y) obj, (e1.u) obj2, ((w1.a) obj3).f9599a);
    }
}
