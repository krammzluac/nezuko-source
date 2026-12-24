package c0;

/* JADX INFO: loaded from: classes.dex */
public final class t extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ d0 f2617s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f2618t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(d0 d0Var, int i9) {
        super(2);
        this.f2617s = d0Var;
        this.f2618t = i9;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        s sVar;
        int iIntValue = ((Number) obj).intValue();
        boolean z = obj2 instanceof d2;
        int i9 = this.f2618t;
        d0 d0Var = this.f2617s;
        if (!z) {
            if (obj2 instanceof u1) {
                u1 u1Var = (u1) obj2;
                j0 j0Var = u1Var.f2630b;
                if (j0Var != null) {
                    j0Var.F = true;
                    u1Var.f2630b = null;
                    u1Var.f2634f = null;
                    u1Var.f2635g = null;
                }
                d0Var.D.j(i9);
                sVar = new s(obj2, i9, iIntValue, 1);
            }
            return y6.l.f10897a;
        }
        d0Var.D.j(i9);
        sVar = new s(obj2, i9, iIntValue, 0);
        d0Var.D(false);
        d0Var.H(sVar);
        return y6.l.f10897a;
    }
}
