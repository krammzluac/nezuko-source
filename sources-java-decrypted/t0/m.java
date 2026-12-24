package t0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements i {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8758s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p f8759t;

    public /* synthetic */ m(p pVar, int i9) {
        this.f8758s = i9;
        this.f8759t = pVar;
    }

    @Override // t0.i
    public final double c(double d9) {
        int i9 = this.f8758s;
        p pVar = this.f8759t;
        switch (i9) {
            case 0:
                v4.d.m(pVar, "this$0");
                return v4.d.s(pVar.f8772k.c(d9), pVar.f8766e, pVar.f8767f);
            default:
                v4.d.m(pVar, "this$0");
                return pVar.f8774m.c(v4.d.s(d9, pVar.f8766e, pVar.f8767f));
        }
    }
}
