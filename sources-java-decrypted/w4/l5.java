package w4;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class l5 extends Thread {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f9976s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final BlockingQueue f9977t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f9978u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ j5 f9979v;

    public l5(j5 j5Var, String str, BlockingQueue blockingQueue) {
        this.f9979v = j5Var;
        q4.a.v(blockingQueue);
        this.f9976s = new Object();
        this.f9977t = blockingQueue;
        setName(str);
    }

    public final void a() {
        synchronized (this.f9976s) {
            this.f9976s.notifyAll();
        }
    }

    public final void b(InterruptedException interruptedException) {
        p4 p4VarE = this.f9979v.e();
        p4VarE.f10085i.c(interruptedException, a2.a.n(getName(), " was interrupted"));
    }

    public final void c() {
        synchronized (this.f9979v.f9922i) {
            try {
                if (!this.f9978u) {
                    this.f9979v.f9923j.release();
                    this.f9979v.f9922i.notifyAll();
                    j5 j5Var = this.f9979v;
                    if (this == j5Var.f9916c) {
                        j5Var.f9916c = null;
                    } else if (this == j5Var.f9917d) {
                        j5Var.f9917d = null;
                    } else {
                        j5Var.e().f10082f.d("Current scheduler thread is neither worker nor network");
                    }
                    this.f9978u = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.f9979v.f9923j.acquire();
                z = true;
            } catch (InterruptedException e9) {
                b(e9);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                m5 m5Var = (m5) this.f9977t.poll();
                if (m5Var != null) {
                    Process.setThreadPriority(m5Var.f10005t ? threadPriority : 10);
                    m5Var.run();
                } else {
                    synchronized (this.f9976s) {
                        if (this.f9977t.peek() == null) {
                            this.f9979v.getClass();
                            try {
                                this.f9976s.wait(30000L);
                            } catch (InterruptedException e10) {
                                b(e10);
                            }
                        }
                    }
                    synchronized (this.f9979v.f9922i) {
                        if (this.f9977t.peek() == null) {
                            c();
                            c();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            c();
            throw th;
        }
    }
}
