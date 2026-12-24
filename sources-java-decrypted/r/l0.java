package r;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements s0.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7654a;

    public /* synthetic */ l0(int i9) {
        this.f7654a = i9;
    }

    @Override // s0.d0
    public final s0.z a(long j5, w1.i iVar, w1.b bVar) {
        switch (this.f7654a) {
            case 0:
                v4.d.m(iVar, "layoutDirection");
                v4.d.m(bVar, "density");
                float fG = bVar.g(m0.f7665a);
                return new s0.v(new r0.d(0.0f, -fG, r0.f.d(j5), r0.f.b(j5) + fG));
            case 1:
                v4.d.m(iVar, "layoutDirection");
                v4.d.m(bVar, "density");
                float fG2 = bVar.g(m0.f7665a);
                return new s0.v(new r0.d(-fG2, 0.0f, r0.f.d(j5) + fG2, r0.f.b(j5)));
            default:
                v4.d.m(iVar, "layoutDirection");
                v4.d.m(bVar, "density");
                return new s0.v(q4.a.g(r0.c.f7783b, j5));
        }
    }

    public final String toString() {
        switch (this.f7654a) {
            case 2:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
