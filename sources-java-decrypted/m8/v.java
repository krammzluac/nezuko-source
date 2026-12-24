package m8;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f6598d = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6601c;

    public v a() {
        this.f6599a = false;
        return this;
    }

    public v b() {
        this.f6601c = 0L;
        return this;
    }

    public long c() {
        if (this.f6599a) {
            return this.f6600b;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public v d(long j5) {
        this.f6599a = true;
        this.f6600b = j5;
        return this;
    }

    public boolean e() {
        return this.f6599a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.f6599a && this.f6600b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public v g(long j5, TimeUnit timeUnit) {
        v4.d.m(timeUnit, "unit");
        if (j5 >= 0) {
            this.f6601c = timeUnit.toNanos(j5);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j5).toString());
    }
}
