package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h0 f945s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public o.c f946t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public u7.b f947u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public /* synthetic */ Object f948v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ h0 f949w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f950x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(h0 h0Var, c7.e eVar) {
        super(eVar);
        this.f949w = h0Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f948v = obj;
        this.f950x |= Integer.MIN_VALUE;
        return this.f949w.k(this);
    }
}
