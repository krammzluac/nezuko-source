package d4;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f3981d = (Runtime.getRuntime().availableProcessors() * 2) + 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f3982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f3983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f3984c;

    public b() {
        f fVar = new f();
        int i9 = f3981d;
        this.f3982a = new c(i9, i9, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), fVar);
        this.f3983b = Executors.newSingleThreadExecutor();
        this.f3984c = new e();
    }
}
