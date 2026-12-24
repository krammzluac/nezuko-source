package s7;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends q0 implements e0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Executor f8659u;

    public r0(Executor executor) {
        Method method;
        this.f8659u = executor;
        Method method2 = x7.c.f10643a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = x7.c.f10643a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // s7.u
    public final void I(c7.j jVar, Runnable runnable) {
        try {
            this.f8659u.execute(runnable);
        } catch (RejectedExecutionException e9) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e9);
            z.s(jVar, cancellationException);
            h0.f8627b.I(jVar, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f8659u;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof r0) && ((r0) obj).f8659u == this.f8659u;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f8659u);
    }

    @Override // s7.e0
    public final void k(long j5, h hVar) {
        Executor executor = this.f8659u;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(new j.j(this, hVar, 28), j5, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e9) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e9);
                z.s(hVar.f8625w, cancellationException);
            }
        }
        if (scheduledFutureSchedule != null) {
            hVar.n(new e(0, scheduledFutureSchedule));
        } else {
            a0.B.k(j5, hVar);
        }
    }

    @Override // s7.u
    public final String toString() {
        return this.f8659u.toString();
    }
}
