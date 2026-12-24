package s;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ c1.c f8047s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ u7.q f8048t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f8049u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(c1.c cVar, u7.g gVar, boolean z) {
        super(1);
        this.f8047s = cVar;
        this.f8048t = gVar;
        this.f8049u = z;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        b1.q qVar = (b1.q) obj;
        v4.d.m(qVar, "event");
        q4.a.j(this.f8047s, qVar);
        if (!s4.h.k(qVar)) {
            long jW = s4.h.W(qVar, false);
            qVar.a();
            if (this.f8049u) {
                jW = r0.c.g(-1.0f, jW);
            }
            this.f8048t.k(new n(jW));
        }
        return y6.l.f10897a;
    }
}
