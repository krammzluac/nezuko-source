// [reconstructed] Original obfuscated name: s.q
// [reconstructed] Recovered name: recovered.s.SyntheticGestureVelocityOffset (confidence: Rendah)
// [reconstructed] Evidence: `a(float,float)->long`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.s;

/* JADX INFO: loaded from: classes.dex */
public final class SyntheticGestureVelocityOffset implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8207a;

    public /* synthetic */ SyntheticGestureVelocityOffset(int i9) {
        this.f8207a = i9;
    }

    public final long a(float f9, float f10) {
        switch (this.f8207a) {
            case 0:
                return recovered.s7.KBCoroutinesJobChannel.f(f9, f10);
            default:
                return recovered.s7.KBCoroutinesJobChannel.f(f10, f9);
        }
    }
}
