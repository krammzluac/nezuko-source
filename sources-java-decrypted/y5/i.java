package y5;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final k f10866u;

    public i(k kVar, int i9) {
        super(kVar.size(), i9);
        this.f10866u = kVar;
    }

    @Override // y5.a
    public final Object b(int i9) {
        return this.f10866u.get(i9);
    }
}
