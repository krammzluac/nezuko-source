package g6;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f4666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f4667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f4668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4669e;

    public /* synthetic */ b(g gVar, Object obj, long j5, TimeUnit timeUnit, int i9) {
        this.f4665a = i9;
        this.f4666b = gVar;
        this.f4669e = obj;
        this.f4667c = j5;
        this.f4668d = timeUnit;
    }

    @Override // g6.h
    public final ScheduledFuture a(final z zVar) {
        int i9 = this.f4665a;
        TimeUnit timeUnit = this.f4668d;
        long j5 = this.f4667c;
        final g gVar = this.f4666b;
        Object obj = this.f4669e;
        switch (i9) {
            case 0:
                final Callable callable = (Callable) obj;
                gVar.getClass();
                return gVar.f4687t.schedule(new Callable() { // from class: g6.e
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        g gVar2 = gVar;
                        gVar2.getClass();
                        return gVar2.f4686s.submit(new q1.j(callable, 9, zVar));
                    }
                }, j5, timeUnit);
            default:
                gVar.getClass();
                return gVar.f4687t.schedule(new d(gVar, (Runnable) obj, zVar, 2), j5, timeUnit);
        }
    }
}
