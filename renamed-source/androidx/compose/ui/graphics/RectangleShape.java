// [reconstructed] Original obfuscated name: r.l0
// [reconstructed] Recovered name: androidx.compose.ui.graphics.RectangleShape (confidence: Tinggi)
// [reconstructed] Evidence: toString persis `RectangleShape`; nilai `s0.z.f8414a`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class RectangleShape implements s0.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7654a;

    public /* synthetic */ RectangleShape(int i9) {
        this.f7654a = i9;
    }

    @Override // s0.d0
    public final recovered.s0.GraphicsShapeHolderCanvas a(long j5, androidx.compose.ui.unit.LayoutDirection iVar, androidx.compose.ui.unit.Density bVar) {
        switch (this.f7654a) {
            case 0:
                recovered.v4.DiDalamnyaXLong.m(iVar, "layoutDirection");
                recovered.v4.DiDalamnyaXLong.m(bVar, "density");
                float fG = bVar.g(m0.f7665a);
                return new s0.v(new r0.d(0.0f, -fG, r0.f.d(j5), r0.f.b(j5) + fG));
            case 1:
                recovered.v4.DiDalamnyaXLong.m(iVar, "layoutDirection");
                recovered.v4.DiDalamnyaXLong.m(bVar, "density");
                float fG2 = bVar.g(m0.f7665a);
                return new s0.v(new r0.d(-fG2, 0.0f, r0.f.d(j5) + fG2, r0.f.b(j5)));
            default:
                recovered.v4.DiDalamnyaXLong.m(iVar, "layoutDirection");
                recovered.v4.DiDalamnyaXLong.m(bVar, "density");
                return new s0.v(recovered.q4.KBComposeRuntimeAndroidX.g(r0.c.f7783b, j5));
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
