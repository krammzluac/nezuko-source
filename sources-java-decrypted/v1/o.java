package v1;

/* JADX INFO: loaded from: classes.dex */
public final class o extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9114s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p f9115t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(p pVar, int i9) {
        super(0);
        this.f9114s = i9;
        this.f9115t = pVar;
    }

    @Override // i7.a
    public final Object invoke() {
        int i9 = this.f9114s;
        p pVar = this.f9115t;
        switch (i9) {
            case 0:
                return Float.valueOf(pVar.c());
            default:
                return pVar;
        }
    }
}
