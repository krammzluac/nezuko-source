package k3;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6026s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ a0 f6027t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(a0 a0Var, int i9) {
        super(1);
        this.f6026s = i9;
        this.f6027t = a0Var;
    }

    public final Boolean a(w wVar) {
        int i9 = this.f6026s;
        a0 a0Var = this.f6027t;
        switch (i9) {
            case 0:
                v4.d.m(wVar, "destination");
                break;
            default:
                v4.d.m(wVar, "destination");
                break;
        }
        return Boolean.valueOf(!a0Var.f5926k.containsKey(Integer.valueOf(wVar.z)));
    }

    @Override // i7.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f6026s) {
            case 0:
                break;
        }
        return a((w) obj);
    }
}
