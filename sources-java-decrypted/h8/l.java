package h8;

/* JADX INFO: loaded from: classes.dex */
public final class l extends d8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f4944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j7.s f4945f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, p pVar, j7.s sVar) {
        super(str, true);
        this.f4944e = pVar;
        this.f4945f = sVar;
    }

    @Override // d8.a
    public final long a() {
        u uVar = this.f4944e.f4955t;
        uVar.f4971t.a(uVar, (f0) this.f4945f.f5715s);
        return -1L;
    }
}
