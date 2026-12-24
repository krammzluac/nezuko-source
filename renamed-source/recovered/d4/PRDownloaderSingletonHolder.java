// [reconstructed] Original obfuscated name: d4.a
// [reconstructed] Recovered name: recovered.d4.PRDownloaderSingletonHolder (confidence: Rendah)
// [reconstructed] Evidence: `a()->a`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.d4;

/* JADX INFO: loaded from: classes.dex */
public final class PRDownloaderSingletonHolder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f3979b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3980a = new b();

    public static a PRDownloaderSingletonHolder() {
        if (f3979b == null) {
            synchronized (a.class) {
                try {
                    if (f3979b == null) {
                        f3979b = new PRDownloaderSingletonHolder();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f3979b;
    }
}
