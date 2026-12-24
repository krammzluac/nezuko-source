package a1;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f115s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ d f116t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f117u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, c7.e eVar) {
        super(eVar);
        this.f116t = dVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f115s = obj;
        this.f117u |= Integer.MIN_VALUE;
        return this.f116t.b(0L, this);
    }
}
