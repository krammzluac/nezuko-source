package s7;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends o0 implements Runnable {
    public static final a0 B;
    public static final long C;
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    static {
        Long l9;
        a0 a0Var = new a0();
        B = a0Var;
        a0Var.N(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l9 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l9 = 1000L;
        }
        C = timeUnit.toNanos(l9.longValue());
    }

    @Override // s7.p0
    public final Thread M() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // s7.p0
    public final void R(long j5, m0 m0Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // s7.o0
    public final void S(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.S(runnable);
    }

    public final synchronized void W() {
        int i9 = debugStatus;
        if (i9 == 2 || i9 == 3) {
            debugStatus = 3;
            o0.f8646y.set(this, null);
            o0.z.set(this, null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        q1.f8655a.set(this);
        try {
            synchronized (this) {
                int i9 = debugStatus;
                if (i9 != 2 && i9 != 3) {
                    debugStatus = 1;
                    notifyAll();
                    long j5 = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long jP = P();
                        if (jP == Long.MAX_VALUE) {
                            long jNanoTime = System.nanoTime();
                            if (j5 == Long.MAX_VALUE) {
                                j5 = C + jNanoTime;
                            }
                            long j9 = j5 - jNanoTime;
                            if (j9 <= 0) {
                                _thread = null;
                                W();
                                if (U()) {
                                    return;
                                }
                                M();
                                return;
                            }
                            if (jP > j9) {
                                jP = j9;
                            }
                        } else {
                            j5 = Long.MAX_VALUE;
                        }
                        if (jP > 0) {
                            int i10 = debugStatus;
                            if (i10 == 2 || i10 == 3) {
                                break;
                                break;
                            }
                            LockSupport.parkNanos(this, jP);
                        }
                    }
                    _thread = null;
                    W();
                    if (U()) {
                        return;
                    }
                    M();
                    return;
                }
                _thread = null;
                W();
                if (U()) {
                    return;
                }
                M();
            }
        } catch (Throwable th) {
            _thread = null;
            W();
            if (!U()) {
                M();
            }
            throw th;
        }
    }

    @Override // s7.o0, s7.p0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
