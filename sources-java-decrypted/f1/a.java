package f1;

/* JADX INFO: loaded from: classes.dex */
public final class a extends q4.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public g f4324n;

    @Override // q4.a
    public final boolean H(c cVar) {
        v4.d.m(cVar, "key");
        return cVar == this.f4324n.getKey();
    }

    @Override // q4.a
    public final Object Q(i iVar) {
        v4.d.m(iVar, "key");
        if (iVar == this.f4324n.getKey()) {
            return this.f4324n.getValue();
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
