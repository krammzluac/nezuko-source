// [reconstructed] Original obfuscated name: n0.f
// [reconstructed] Recovered name: androidx.compose.ui.Alignment_Vertical (confidence: Tinggi)
// [reconstructed] Evidence: toString `Vertical(bias=`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.ui;

/* JADX INFO: loaded from: classes.dex */
public final class Alignment_Vertical implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6630a;

    public Alignment_Vertical(float f9) {
        this.f6630a = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Float.compare(this.f6630a, ((f) obj).f6630a) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f6630a);
    }

    public final String toString() {
        return recovered.a2.StringBuilderConstraintLayoutCompose.p(new StringBuilder("Vertical(bias="), this.f6630a, ')');
    }
}
