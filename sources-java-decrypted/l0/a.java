package l0;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6145s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i7.c f6146t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ i7.c f6147u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(i7.c cVar, i7.c cVar2, int i9) {
        super(1);
        this.f6145s = i9;
        this.f6146t = cVar;
        this.f6147u = cVar2;
    }

    public final void a(Object obj) {
        int i9 = this.f6145s;
        i7.c cVar = this.f6147u;
        i7.c cVar2 = this.f6146t;
        switch (i9) {
            case 1:
                v4.d.m(obj, "state");
                cVar2.invoke(obj);
                cVar.invoke(obj);
                break;
            case 2:
                v4.d.m(obj, "state");
                cVar2.invoke(obj);
                cVar.invoke(obj);
                break;
            default:
                v4.d.m(obj, "state");
                cVar2.invoke(obj);
                cVar.invoke(obj);
                break;
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        int i9;
        switch (this.f6145s) {
            case 0:
                m mVar = (m) obj;
                v4.d.m(mVar, "invalid");
                synchronized (o.f6211b) {
                    i9 = o.f6213d;
                    o.f6213d = i9 + 1;
                }
                return new c(i9, mVar, this.f6146t, this.f6147u);
            case 1:
                a(obj);
                return y6.l.f10897a;
            case 2:
                a(obj);
                return y6.l.f10897a;
            default:
                a(obj);
                return y6.l.f10897a;
        }
    }
}
