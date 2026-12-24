package c0;

/* JADX INFO: loaded from: classes.dex */
public final class y extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2661s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f2662t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f2663u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(int i9, int i10, int i11) {
        super(3);
        this.f2661s = i9;
        this.f2662t = i10;
        this.f2663u = i11;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        e eVar = (e) obj;
        v4.d.m(eVar, "applier");
        v4.d.m((l2) obj2, "<anonymous parameter 1>");
        v4.d.m((i0) obj3, "<anonymous parameter 2>");
        eVar.h(this.f2661s, this.f2662t, this.f2663u);
        return y6.l.f10897a;
    }
}
