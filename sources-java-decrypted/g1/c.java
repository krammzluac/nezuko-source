package g1;

/* JADX INFO: loaded from: classes.dex */
public final class c extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4489s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ e f4490t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(e eVar, int i9) {
        super(0);
        this.f4489s = i9;
        this.f4490t = eVar;
    }

    @Override // i7.a
    public final Object invoke() {
        y6.l lVar = y6.l.f10897a;
        e eVar = this.f4490t;
        int i9 = this.f4489s;
        switch (i9) {
            case 0:
                switch (i9) {
                    case 0:
                        eVar.s();
                        break;
                    default:
                        n0.m mVar = eVar.C;
                        v4.d.k(mVar, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                        ((f1.d) mVar).j(eVar);
                        break;
                }
                break;
            default:
                switch (i9) {
                    case 0:
                        eVar.s();
                        break;
                    default:
                        n0.m mVar2 = eVar.C;
                        v4.d.k(mVar2, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                        ((f1.d) mVar2).j(eVar);
                        break;
                }
                break;
        }
        return lVar;
    }
}
