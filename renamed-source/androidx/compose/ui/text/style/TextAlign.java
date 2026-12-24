// [reconstructed] Original obfuscated name: v1.k
// [reconstructed] Recovered name: androidx.compose.ui.text.style.TextAlign (confidence: Tinggi)
// [reconstructed] Evidence: constant `Left/Right/Center/Justify/Start/End/Invalid`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.ui.text.style;

/* JADX INFO: loaded from: classes.dex */
public final class TextAlign {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9107a;

    public static final boolean a(int i9, int i10) {
        return i9 == i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f9107a == ((k) obj).f9107a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9107a;
    }

    public final String toString() {
        int i9 = this.f9107a;
        if (a(i9, 1)) {
            return "Left";
        }
        if (a(i9, 2)) {
            return "Right";
        }
        if (a(i9, 3)) {
            return "Center";
        }
        if (a(i9, 4)) {
            return "Justify";
        }
        if (a(i9, 5)) {
            return "Start";
        }
        return a(i9, 6) ? "End" : "Invalid";
    }
}
