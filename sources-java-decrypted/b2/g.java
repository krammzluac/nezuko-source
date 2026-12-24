package b2;

/* JADX INFO: loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2279m;

    public g(p pVar) {
        super(pVar);
        this.f2271e = pVar instanceof k ? 2 : 3;
    }

    @Override // b2.f
    public final void d(int i9) {
        if (this.f2276j) {
            return;
        }
        this.f2276j = true;
        this.f2273g = i9;
        for (d dVar : this.f2277k) {
            dVar.a(dVar);
        }
    }
}
