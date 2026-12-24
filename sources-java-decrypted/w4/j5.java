package w4;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class j5 extends w5 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicLong f9915k = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l5 f9916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l5 f9917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PriorityBlockingQueue f9918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedBlockingQueue f9919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k5 f9920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k5 f9921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f9922i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Semaphore f9923j;

    public j5(o5 o5Var) {
        super(o5Var);
        this.f9922i = new Object();
        this.f9923j = new Semaphore(2);
        this.f9918e = new PriorityBlockingQueue();
        this.f9919f = new LinkedBlockingQueue();
        this.f9920g = new k5(this, "Thread death: Uncaught exception on worker thread");
        this.f9921h = new k5(this, "Thread death: Uncaught exception on network thread");
    }

    public final void A() {
        if (Thread.currentThread() != this.f9917d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // p2.g
    public final void o() {
        if (Thread.currentThread() != this.f9916c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // w4.w5
    public final boolean r() {
        return false;
    }

    public final Object s(AtomicReference atomicReference, long j5, String str, Runnable runnable) {
        synchronized (atomicReference) {
            f().x(runnable);
            try {
                atomicReference.wait(j5);
            } catch (InterruptedException unused) {
                e().f10085i.d("Interrupted waiting for ".concat(str));
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            e().f10085i.d("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final m5 t(Callable callable) {
        p();
        m5 m5Var = new m5(this, callable, false);
        if (Thread.currentThread() == this.f9916c) {
            if (!this.f9918e.isEmpty()) {
                e().f10085i.d("Callable skipped the worker queue.");
            }
            m5Var.run();
        } else {
            u(m5Var);
        }
        return m5Var;
    }

    public final void u(m5 m5Var) {
        synchronized (this.f9922i) {
            try {
                this.f9918e.add(m5Var);
                l5 l5Var = this.f9916c;
                if (l5Var == null) {
                    l5 l5Var2 = new l5(this, "Measurement Worker", this.f9918e);
                    this.f9916c = l5Var2;
                    l5Var2.setUncaughtExceptionHandler(this.f9920g);
                    this.f9916c.start();
                } else {
                    l5Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v(Runnable runnable) {
        p();
        m5 m5Var = new m5(this, runnable, false, "Task exception on network thread");
        synchronized (this.f9922i) {
            try {
                this.f9919f.add(m5Var);
                l5 l5Var = this.f9917d;
                if (l5Var == null) {
                    l5 l5Var2 = new l5(this, "Measurement Network", this.f9919f);
                    this.f9917d = l5Var2;
                    l5Var2.setUncaughtExceptionHandler(this.f9921h);
                    this.f9917d.start();
                } else {
                    l5Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final m5 w(Callable callable) {
        p();
        m5 m5Var = new m5(this, callable, true);
        if (Thread.currentThread() == this.f9916c) {
            m5Var.run();
        } else {
            u(m5Var);
        }
        return m5Var;
    }

    public final void x(Runnable runnable) {
        p();
        q4.a.v(runnable);
        u(new m5(this, runnable, false, "Task exception on worker thread"));
    }

    public final void y(Runnable runnable) {
        p();
        u(new m5(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean z() {
        return Thread.currentThread() == this.f9916c;
    }
}
