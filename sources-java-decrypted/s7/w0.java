package s7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends z0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f8672x = AtomicIntegerFieldUpdater.newUpdater(w0.class, "_invoked");
    private volatile int _invoked;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final i7.c f8673w;

    public w0(i7.c cVar) {
        this.f8673w = cVar;
    }

    @Override // i7.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        l((Throwable) obj);
        return y6.l.f10897a;
    }

    @Override // s7.b1
    public final void l(Throwable th) {
        if (f8672x.compareAndSet(this, 0, 1)) {
            this.f8673w.invoke(th);
        }
    }
}
