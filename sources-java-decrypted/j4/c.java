package j4;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Thread {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final WeakReference f5683s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f5684t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CountDownLatch f5685u = new CountDownLatch(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5686v = false;

    public c(a aVar, long j5) {
        this.f5683s = new WeakReference(aVar);
        this.f5684t = j5;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        a aVar;
        WeakReference weakReference = this.f5683s;
        try {
            if (this.f5685u.await(this.f5684t, TimeUnit.MILLISECONDS) || (aVar = (a) weakReference.get()) == null) {
                return;
            }
            aVar.b();
            this.f5686v = true;
        } catch (InterruptedException unused) {
            a aVar2 = (a) weakReference.get();
            if (aVar2 != null) {
                aVar2.b();
                this.f5686v = true;
            }
        }
    }
}
