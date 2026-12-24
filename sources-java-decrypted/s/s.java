package s;

/* JADX INFO: loaded from: classes.dex */
public final class s extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8226s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i7.e f8227t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(i7.e eVar, int i9) {
        super(1);
        this.f8226s = i9;
        this.f8227t = eVar;
    }

    public final void a(b1.q qVar) {
        int i9 = this.f8226s;
        i7.e eVar = this.f8227t;
        switch (i9) {
            case 0:
                v4.d.m(qVar, "it");
                eVar.invoke(qVar, new r0.c(s4.h.W(qVar, false)));
                qVar.a();
                break;
            default:
                v4.d.m(qVar, "it");
                eVar.invoke(qVar, Float.valueOf(r0.c.c(s4.h.W(qVar, false))));
                qVar.a();
                break;
        }
    }

    @Override // i7.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f8226s) {
            case 0:
                a((b1.q) obj);
                break;
            default:
                a((b1.q) obj);
                break;
        }
        return lVar;
    }
}
