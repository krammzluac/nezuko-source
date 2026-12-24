package n2;

import android.os.OutcomeReceiver;
import java.util.concurrent.atomic.AtomicBoolean;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AtomicBoolean implements OutcomeReceiver {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c7.e f6681s;

    public e(s7.h hVar) {
        super(false);
        this.f6681s = hVar;
    }

    @Override // android.os.OutcomeReceiver
    public final void onError(Throwable th) {
        v4.d.m(th, "error");
        if (compareAndSet(false, true)) {
            this.f6681s.resumeWith(c6.i(th));
        }
    }

    @Override // android.os.OutcomeReceiver
    public final void onResult(Object obj) {
        if (compareAndSet(false, true)) {
            this.f6681s.resumeWith(obj);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public final String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
