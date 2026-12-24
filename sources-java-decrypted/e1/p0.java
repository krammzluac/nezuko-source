package e1;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f4136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o0 f4137b = new o0(this, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o0 f4138c = new o0(this, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o0 f4139d = new o0(this, 1);

    public final s a() {
        s sVar = this.f4136a;
        if (sVar != null) {
            return sVar;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout".toString());
    }
}
