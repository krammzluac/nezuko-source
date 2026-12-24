package s7;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Thread f8603v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final p0 f8604w;

    public c(c7.j jVar, Thread thread, p0 p0Var) {
        super(jVar, true);
        this.f8603v = thread;
        this.f8604w = p0Var;
    }

    @Override // s7.g1
    public final void o(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f8603v;
        if (v4.d.c(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
