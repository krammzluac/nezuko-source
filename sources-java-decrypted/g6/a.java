package g6;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f4660e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f4661a = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StrictMode.ThreadPolicy f4664d;

    public a(String str, int i9, StrictMode.ThreadPolicy threadPolicy) {
        this.f4662b = str;
        this.f4663c = i9;
        this.f4664d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = f4660e.newThread(new q1.j(this, 8, runnable));
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f4662b, Long.valueOf(this.f4661a.getAndIncrement())));
        return threadNewThread;
    }
}
