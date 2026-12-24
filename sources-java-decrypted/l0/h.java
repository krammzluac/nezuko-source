package l0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y6.a f6179b;

    public /* synthetic */ h(j7.i iVar, int i9) {
        this.f6178a = i9;
        this.f6179b = iVar;
    }

    private final void b() {
        i7.e eVar = (i7.e) this.f6179b;
        synchronized (o.f6211b) {
            o.f6215f.remove(eVar);
        }
    }

    public final void a() {
        switch (this.f6178a) {
            case 0:
                b();
                return;
            default:
                i7.c cVar = (i7.c) this.f6179b;
                synchronized (o.f6211b) {
                    o.f6216g.remove(cVar);
                }
                o.a();
                return;
        }
    }
}
