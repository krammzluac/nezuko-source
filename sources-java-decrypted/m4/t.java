package m4;

/* JADX INFO: loaded from: classes.dex */
public final class t extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f6442g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(c cVar, int i9) {
        super(cVar, i9, null);
        this.f6442g = cVar;
    }

    @Override // m4.i
    public final void b(k4.b bVar) {
        c cVar = this.f6442g;
        cVar.getClass();
        cVar.f6392i.i(bVar);
        System.currentTimeMillis();
    }

    @Override // m4.i
    public final boolean c() {
        this.f6442g.f6392i.i(k4.b.f6074w);
        return true;
    }
}
