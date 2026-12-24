package androidx.activity;

/* JADX INFO: loaded from: classes.dex */
public final class r extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f565s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ v f566t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(v vVar, int i9) {
        super(0);
        this.f565s = i9;
        this.f566t = vVar;
    }

    @Override // i7.a
    public final Object invoke() {
        y6.l lVar = y6.l.f10897a;
        v vVar = this.f566t;
        int i9 = this.f565s;
        switch (i9) {
            case 0:
                switch (i9) {
                    case 0:
                        vVar.c();
                        break;
                    default:
                        vVar.b();
                        break;
                }
                break;
            default:
                switch (i9) {
                    case 0:
                        vVar.c();
                        break;
                    default:
                        vVar.b();
                        break;
                }
                break;
        }
        return lVar;
    }
}
