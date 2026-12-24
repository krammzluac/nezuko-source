package s7;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends CancellationException {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final transient x0 f8677s;

    public y0(String str, Throwable th, x0 x0Var) {
        super(str);
        this.f8677s = x0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof y0) {
                y0 y0Var = (y0) obj;
                if (!v4.d.c(y0Var.getMessage(), getMessage()) || !v4.d.c(y0Var.f8677s, this.f8677s) || !v4.d.c(y0Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        v4.d.j(message);
        int iHashCode = (this.f8677s.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f8677s;
    }
}
