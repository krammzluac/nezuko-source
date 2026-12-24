package androidx.lifecycle;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class q extends CancellationException {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1586s = 1;

    public q() {
        super("Child of the scoped flow was cancelled");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f1586s) {
            case 1:
                setStackTrace(new StackTraceElement[0]);
                return this;
            default:
                return super.fillInStackTrace();
        }
    }
}
