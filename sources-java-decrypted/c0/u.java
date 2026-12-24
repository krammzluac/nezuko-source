package c0;

/* JADX INFO: loaded from: classes.dex */
public final class u extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2625s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ d0 f2626t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(d0 d0Var, int i9) {
        super(1);
        this.f2625s = i9;
        this.f2626t = d0Var;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        d0 d0Var = this.f2626t;
        int i9 = this.f2625s;
        switch (i9) {
            case 0:
                s2 s2Var = (s2) obj;
                switch (i9) {
                    case 0:
                        v4.d.m(s2Var, "it");
                        d0Var.z++;
                        break;
                    default:
                        v4.d.m(s2Var, "it");
                        d0Var.z--;
                        break;
                }
                break;
            default:
                s2 s2Var2 = (s2) obj;
                switch (i9) {
                    case 0:
                        v4.d.m(s2Var2, "it");
                        d0Var.z++;
                        break;
                    default:
                        v4.d.m(s2Var2, "it");
                        d0Var.z--;
                        break;
                }
                break;
        }
        return lVar;
    }
}
