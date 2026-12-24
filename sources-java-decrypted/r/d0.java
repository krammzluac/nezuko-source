package r;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f7525s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7526t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7527u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f7528v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(boolean z, s7.y yVar, c0.j1 j1Var, t.m mVar) {
        super(1);
        this.f7525s = z;
        this.f7526t = yVar;
        this.f7527u = j1Var;
        this.f7528v = mVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        v4.d.m((c0.w0) obj, "$this$DisposableEffect");
        if (!this.f7525s) {
            j7.v.o((s7.y) this.f7526t, null, 0, new s0((t.m) this.f7528v, (c0.j1) this.f7527u, null), 3);
        }
        return new t0();
    }
}
