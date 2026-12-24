// [reconstructed] Original obfuscated name: w.f
// [reconstructed] Recovered name: recovered.w.RoundedCornerShapeFactory (confidence: Tinggi)
// [reconstructed] Evidence: `f.a(float)->e` dipanggil `w.f.a(6f)` sebagai shape background/border; singleton `f9404a`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class RoundedCornerShapeFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f9404a;

    static {
        d dVar = new d(50);
        f9404a = new e(dVar, dVar, dVar, dVar);
    }

    public static final e a(float f9) {
        c cVar = new c(f9);
        return new e(cVar, cVar, cVar, cVar);
    }
}
