package y7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10931b = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "lastScheduledTask");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f10932c = AtomicIntegerFieldUpdater.newUpdater(l.class, "producerIndex");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f10933d = AtomicIntegerFieldUpdater.newUpdater(l.class, "consumerIndex");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f10934e = AtomicIntegerFieldUpdater.newUpdater(l.class, "blockingTasksInBuffer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceArray f10935a = new AtomicReferenceArray(128);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    public final h a(h hVar) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f10932c;
        if (atomicIntegerFieldUpdater.get(this) - f10933d.get(this) == 127) {
            return hVar;
        }
        if (hVar.f10920t.f1419s == 1) {
            f10934e.incrementAndGet(this);
        }
        int i9 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f10935a;
            if (atomicReferenceArray.get(i9) == null) {
                atomicReferenceArray.lazySet(i9, hVar);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final h b() {
        h hVar;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f10933d;
            int i9 = atomicIntegerFieldUpdater.get(this);
            if (i9 - f10932c.get(this) == 0) {
                return null;
            }
            int i10 = i9 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i9, i9 + 1) && (hVar = (h) this.f10935a.getAndSet(i10, null)) != null) {
                if (hVar.f10920t.f1419s == 1) {
                    f10934e.decrementAndGet(this);
                }
                return hVar;
            }
        }
    }

    public final h c(int i9, boolean z) {
        int i10 = i9 & 127;
        AtomicReferenceArray atomicReferenceArray = this.f10935a;
        h hVar = (h) atomicReferenceArray.get(i10);
        if (hVar != null) {
            if ((hVar.f10920t.f1419s == 1) == z) {
                while (!atomicReferenceArray.compareAndSet(i10, hVar, null)) {
                    if (atomicReferenceArray.get(i10) != hVar) {
                    }
                }
                if (z) {
                    f10934e.decrementAndGet(this);
                }
                return hVar;
            }
        }
        return null;
    }
}
