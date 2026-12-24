package v7;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9329a;

    @Override // v7.g0
    public final e a(w7.z zVar) {
        switch (this.f9329a) {
            case 0:
                return new g();
            default:
                return new g(new j0(zVar, null));
        }
    }

    public final String toString() {
        switch (this.f9329a) {
            case 0:
                return "SharingStarted.Eagerly";
            default:
                return "SharingStarted.Lazily";
        }
    }
}
