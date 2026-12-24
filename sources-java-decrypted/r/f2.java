package r;

/* JADX INFO: loaded from: classes.dex */
public final class f2 extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ s7.y f7570s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f7571t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ j2 f7572u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(s7.y yVar, boolean z, j2 j2Var) {
        super(2);
        this.f7570s = yVar;
        this.f7571t = z;
        this.f7572u = j2Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        j7.v.o(this.f7570s, null, 0, new e2(this.f7571t, this.f7572u, ((Number) obj2).floatValue(), fFloatValue, null), 3);
        return Boolean.TRUE;
    }
}
