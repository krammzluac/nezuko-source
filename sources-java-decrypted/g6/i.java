package g6;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public final class i extends x1.h implements ScheduledFuture {
    public static final /* synthetic */ int A = 0;
    public final ScheduledFuture z;

    public i(h hVar) {
        this.z = hVar.a(new z(23, this));
    }

    @Override // x1.h
    public final void c() {
        ScheduledFuture scheduledFuture = this.z;
        Object obj = this.f10565s;
        scheduledFuture.cancel((obj instanceof x1.a) && ((x1.a) obj).f10545a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.z.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.z.getDelay(timeUnit);
    }
}
