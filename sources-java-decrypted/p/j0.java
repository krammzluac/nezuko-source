package p;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f6936s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(l0 l0Var, long j5) {
        super(1);
        this.f6936s = l0Var;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        t tVar = (t) obj;
        v4.d.m(tVar, "it");
        l0 l0Var = (l0) this.f6936s;
        l0Var.getClass();
        a2.a.v(l0Var.f6942t.getValue());
        long j5 = w1.g.f9609b;
        a2.a.v(l0Var.f6943u.getValue());
        int iOrdinal = tVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return new w1.g(j5);
        }
        throw new androidx.fragment.app.q();
    }
}
