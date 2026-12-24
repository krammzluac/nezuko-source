package s7;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements u0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f8633s;

    public k0(boolean z) {
        this.f8633s = z;
    }

    @Override // s7.u0
    public final boolean b() {
        return this.f8633s;
    }

    @Override // s7.u0
    public final j1 d() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f8633s ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
