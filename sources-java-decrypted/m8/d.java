package m8;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class d extends v {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f6555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f6556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static d f6557j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f6559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6560g;

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f6555h = millis;
        f6556i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void h() {
        long jC;
        d dVar;
        if (!(!this.f6558e)) {
            throw new IllegalStateException("Unbalanced enter/exit".toString());
        }
        long j5 = this.f6601c;
        boolean z = this.f6599a;
        if (j5 != 0 || z) {
            this.f6558e = true;
            synchronized (d.class) {
                try {
                    if (f6557j == null) {
                        f6557j = new d();
                        new s4.g().start();
                    }
                    long jNanoTime = System.nanoTime();
                    if (j5 != 0 && z) {
                        jC = Math.min(j5, c() - jNanoTime) + jNanoTime;
                    } else if (j5 != 0) {
                        jC = j5 + jNanoTime;
                    } else {
                        if (!z) {
                            throw new AssertionError();
                        }
                        jC = c();
                    }
                    this.f6560g = jC;
                    long j9 = this.f6560g - jNanoTime;
                    d dVar2 = f6557j;
                    v4.d.j(dVar2);
                    while (true) {
                        dVar = dVar2.f6559f;
                        if (dVar == null || j9 < dVar.f6560g - jNanoTime) {
                            break;
                            break;
                        }
                        dVar2 = dVar;
                    }
                    this.f6559f = dVar;
                    dVar2.f6559f = this;
                    if (dVar2 == f6557j) {
                        d.class.notify();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final boolean i() {
        if (!this.f6558e) {
            return false;
        }
        this.f6558e = false;
        synchronized (d.class) {
            d dVar = f6557j;
            while (dVar != null) {
                d dVar2 = dVar.f6559f;
                if (dVar2 == this) {
                    dVar.f6559f = this.f6559f;
                    this.f6559f = null;
                    return false;
                }
                dVar = dVar2;
            }
            return true;
        }
    }

    public InterruptedIOException j(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void k() {
    }
}
