package o2;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Thread {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f6855s;

    public i(Runnable runnable, String str, int i9) {
        super(runnable, str);
        this.f6855s = i9;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f6855s);
        super.run();
    }
}
