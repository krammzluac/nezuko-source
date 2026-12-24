package g6;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f4671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f4672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f4673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f4674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f4675f;

    public /* synthetic */ c(g gVar, Runnable runnable, long j5, long j9, TimeUnit timeUnit, int i9) {
        this.f4670a = i9;
        this.f4671b = gVar;
        this.f4672c = runnable;
        this.f4673d = j5;
        this.f4674e = j9;
        this.f4675f = timeUnit;
    }

    @Override // g6.h
    public final ScheduledFuture a(z zVar) {
        int i9 = this.f4670a;
        Runnable runnable = this.f4672c;
        g gVar = this.f4671b;
        switch (i9) {
            case 0:
                return gVar.f4687t.scheduleWithFixedDelay(new d(gVar, runnable, zVar, 1), this.f4673d, this.f4674e, this.f4675f);
            default:
                return gVar.f4687t.scheduleAtFixedRate(new d(gVar, runnable, zVar, 0), this.f4673d, this.f4674e, this.f4675f);
        }
    }
}
