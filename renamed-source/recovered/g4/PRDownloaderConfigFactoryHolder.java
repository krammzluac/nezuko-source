// [reconstructed] Original obfuscated name: g4.a
// [reconstructed] Recovered name: recovered.g4.PRDownloaderConfigFactoryHolder (confidence: Sedang)
// [reconstructed] Evidence: `a()->e4.b`, `b()->f4.a`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.g4;

import v1.s;

/* JADX INFO: loaded from: classes.dex */
public final class PRDownloaderConfigFactoryHolder {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f4632f = new PRDownloaderConfigFactoryHolder();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public recovered.f4.PRDownloaderDownloadRequestBuilder f4636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e4.b f4637e;

    public final e4.b PRDownloaderConfigFactoryHolder() {
        if (this.f4637e == null) {
            synchronized (a.class) {
                try {
                    if (this.f4637e == null) {
                        this.f4637e = new s();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f4637e;
    }

    public final recovered.f4.PRDownloaderDownloadRequestBuilder b() {
        if (this.f4636d == null) {
            synchronized (a.class) {
                try {
                    if (this.f4636d == null) {
                        this.f4636d = new recovered.f4.PRDownloaderDownloadRequestBuilder();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f4636d.getClass();
        return new recovered.f4.PRDownloaderDownloadRequestBuilder();
    }
}
