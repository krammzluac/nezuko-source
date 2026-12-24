package r;

/* JADX INFO: loaded from: classes.dex */
public final class d extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ e f7524s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(e eVar) {
        super(1);
        this.f7524s = eVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        long j5 = ((w1.h) obj).f9612a;
        long jG0 = q4.a.G0(j5);
        e eVar = this.f7524s;
        boolean z = !r0.f.a(jG0, eVar.f7550o);
        eVar.f7550o = q4.a.G0(j5);
        if (z) {
            int i9 = (int) (j5 >> 32);
            int i10 = (int) (j5 & 4294967295L);
            eVar.f7538c.setSize(i9, i10);
            eVar.f7539d.setSize(i9, i10);
            eVar.f7540e.setSize(i10, i9);
            eVar.f7541f.setSize(i10, i9);
            eVar.f7543h.setSize(i9, i10);
            eVar.f7544i.setSize(i9, i10);
            eVar.f7545j.setSize(i10, i9);
            eVar.f7546k.setSize(i10, i9);
        }
        if (z) {
            eVar.i();
            eVar.e();
        }
        return y6.l.f10897a;
    }
}
