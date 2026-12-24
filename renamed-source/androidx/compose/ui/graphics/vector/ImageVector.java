// [reconstructed] Original obfuscated name: w0.e
// [reconstructed] Recovered name: androidx.compose.ui.graphics.vector.ImageVector (confidence: Tinggi)
// [reconstructed] Evidence: field name/defaultWidth/Height/viewport; tipe `icon` NezukoSidebarTab/DisplaySubTab
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes.dex */
public final class ImageVector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a1 f9469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f9470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f9472i;

    public ImageVector(String str, float f9, float f10, float f11, float f12, a1 a1Var, long j5, int i9, boolean z) {
        this.f9464a = str;
        this.f9465b = f9;
        this.f9466c = f10;
        this.f9467d = f11;
        this.f9468e = f12;
        this.f9469f = a1Var;
        this.f9470g = j5;
        this.f9471h = i9;
        this.f9472i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return recovered.v4.DiDalamnyaXLong.c(this.f9464a, eVar.f9464a) && w1.d.a(this.f9465b, eVar.f9465b) && w1.d.a(this.f9466c, eVar.f9466c) && this.f9467d == eVar.f9467d && this.f9468e == eVar.f9468e && recovered.v4.DiDalamnyaXLong.c(this.f9469f, eVar.f9469f) && recovered.s0.AndroidxComposeUiGraphics.c(this.f9470g, eVar.f9470g) && s0.k.a(this.f9471h, eVar.f9471h) && this.f9472i == eVar.f9472i;
    }

    public final int hashCode() {
        int iHashCode = (this.f9469f.hashCode() + recovered.a2.StringBuilderConstraintLayoutCompose.i(this.f9468e, recovered.a2.StringBuilderConstraintLayoutCompose.i(this.f9467d, recovered.a2.StringBuilderConstraintLayoutCompose.i(this.f9466c, recovered.a2.StringBuilderConstraintLayoutCompose.i(this.f9465b, this.f9464a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i9 = recovered.s0.AndroidxComposeUiGraphics.f8403h;
        return ((((y6.j.a(this.f9470g) + iHashCode) * 31) + this.f9471h) * 31) + (this.f9472i ? 1231 : 1237);
    }
}
