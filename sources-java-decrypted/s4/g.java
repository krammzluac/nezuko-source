package s4;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Thread {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8487s = 1;

    public g() {
        super("Okio Watchdog");
        setDaemon(true);
    }

    private final void a() {
        Process.setThreadPriority(19);
        synchronized (this) {
            while (true) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        m8.d dVarE;
        switch (this.f8487s) {
            case 0:
                a();
                return;
        }
        while (true) {
            try {
                synchronized (m8.d.class) {
                    m8.d dVar = m8.d.f6557j;
                    dVarE = a6.b.e();
                    if (dVarE == m8.d.f6557j) {
                        m8.d.f6557j = null;
                        return;
                    }
                }
                if (dVarE != null) {
                    dVarE.k();
                }
            } catch (InterruptedException unused) {
            }
        }
    }

    public g(ThreadGroup threadGroup) {
        super(threadGroup, "GmsDynamite");
    }
}
