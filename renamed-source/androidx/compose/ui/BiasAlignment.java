// [reconstructed] Original obfuscated name: n0.g
// [reconstructed] Recovered name: androidx.compose.ui.BiasAlignment (confidence: Tinggi)
// [reconstructed] Evidence: toString `BiasAlignment(horizontalBias=, verticalBias=`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.ui;

/* JADX INFO: loaded from: classes.dex */
public final class BiasAlignment implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6632c;

    public BiasAlignment(float f9, float f10) {
        this.f6631b = f9;
        this.f6632c = f10;
    }

    public final long a(long j5, long j9, androidx.compose.ui.unit.LayoutDirection iVar) {
        recovered.v4.DiDalamnyaXLong.m(iVar, "layoutDirection");
        float f9 = (((int) (j9 >> 32)) - ((int) (j5 >> 32))) / 2.0f;
        float f10 = (((int) (j9 & 4294967295L)) - ((int) (j5 & 4294967295L))) / 2.0f;
        androidx.compose.ui.unit.LayoutDirection iVar2 = androidx.compose.ui.unit.LayoutDirection.f9613s;
        float f11 = this.f6631b;
        if (iVar != iVar2) {
            f11 *= -1;
        }
        float f12 = 1;
        return recovered.a6.OkHttpHeadersComposeText.c(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X((f11 + f12) * f9), recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X((f12 + this.f6632c) * f10));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f6631b, gVar.f6631b) == 0 && Float.compare(this.f6632c, gVar.f6632c) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f6632c) + (Float.floatToIntBits(this.f6631b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.f6631b);
        sb.append(", verticalBias=");
        return recovered.a2.StringBuilderConstraintLayoutCompose.p(sb, this.f6632c, ')');
    }
}
