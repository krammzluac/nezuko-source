// [reconstructed] Original obfuscated name: e8.f
// [reconstructed] Recovered name: okhttp3.internal.connection.RealCall_AsyncCall (confidence: Tinggi)
// [reconstructed] Evidence: implements Runnable, string `OkHttp `, `Callback failure for`, `canceled due to`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package okhttp3.internal.connection;

import okhttp3.HttpUrl;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class RealCall_AsyncCall implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile AtomicInteger f4247s = new AtomicInteger(0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final a8.e f4248t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ i f4249u;

    public RealCall_AsyncCall(i iVar, com.nezukosamp.recovered.UpdateCheckCallback kVar) {
        this.f4249u = iVar;
        this.f4248t = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        recovered.f6.Okhttp3DispatcherBucketTercampur bVar;
        String str = "OkHttp " + ((r) this.f4249u.I.f5544c).f();
        Thread threadCurrentThread = Thread.currentThread();
        recovered.v4.DiDalamnyaXLong.l(threadCurrentThread, "currentThread");
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(str);
        try {
            this.f4249u.f4255recovered.u.AndroidxComposeFoundationLayout();
            boolean z = false;
            try {
                try {
                    try {
                        ((com.nezukosamp.recovered.UpdateCheckCallback) this.f4248t).b(this.f4249u.f());
                        bVar = this.f4249u.H.f482s;
                    } catch (IOException e9) {
                        e = e9;
                        z = true;
                        if (z) {
                            okhttp3.internal.platform.Platform nVar = okhttp3.internal.platform.Platform.f5268a;
                            okhttp3.internal.platform.Platform nVar2 = okhttp3.internal.platform.Platform.f5268a;
                            String str2 = "Callback failure for " + i.a(this.f4249u);
                            nVar2.getClass();
                            okhttp3.internal.platform.Platform.i(str2, 4, e);
                        } else {
                            ((com.nezukosamp.recovered.UpdateCheckCallback) this.f4248t).a();
                        }
                        bVar = this.f4249u.H.f482s;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        this.f4249u.d();
                        if (!z) {
                            recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.b(new IOException("canceled due to " + th), th);
                            ((com.nezukosamp.recovered.UpdateCheckCallback) this.f4248t).a();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.f4249u.H.f482s.f(this);
                    throw th2;
                }
            } catch (IOException e10) {
                e = e10;
            } catch (Throwable th3) {
                th = th3;
            }
            bVar.f(this);
            threadCurrentThread.setName(name);
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
