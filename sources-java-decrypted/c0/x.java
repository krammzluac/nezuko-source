package c0;

/* JADX INFO: loaded from: classes.dex */
public final class x extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2654s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f2655t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(int i9, int i10) {
        super(3);
        this.f2654s = i9;
        this.f2655t = i10;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        e eVar = (e) obj;
        v4.d.m(eVar, "applier");
        v4.d.m((l2) obj2, "<anonymous parameter 1>");
        v4.d.m((i0) obj3, "<anonymous parameter 2>");
        eVar.i(this.f2654s, this.f2655t);
        return y6.l.f10897a;
    }
}
