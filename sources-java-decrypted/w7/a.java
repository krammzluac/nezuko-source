package w7;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends CancellationException {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final transient v7.f f10444s;

    public a(v7.q qVar) {
        super("Flow was aborted, no more elements needed");
        this.f10444s = qVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
