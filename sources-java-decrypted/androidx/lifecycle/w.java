package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f1604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f1605b;

    public final void a(v vVar, n nVar) {
        o oVarA = nVar.a();
        o oVar = this.f1604a;
        v4.d.m(oVar, "state1");
        if (oVarA.compareTo(oVar) < 0) {
            oVar = oVarA;
        }
        this.f1604a = oVar;
        this.f1605b.f(vVar, nVar);
        this.f1604a = oVarA;
    }
}
