package y7;

import androidx.fragment.app.n0;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class i extends h {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Runnable f10921u;

    public i(Runnable runnable, long j5, n0 n0Var) {
        super(j5, n0Var);
        this.f10921u = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f10921u.run();
        } finally {
            this.f10920t.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f10921u;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(z.B(runnable));
        sb.append(", ");
        sb.append(this.f10919s);
        sb.append(", ");
        sb.append(this.f10920t);
        sb.append(']');
        return sb.toString();
    }
}
