package x7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10642a = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_consensus");
    private volatile Object _consensus = a.f10634a;

    @Override // x7.r
    public final Object a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10642a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        androidx.emoji2.text.r rVar = a.f10634a;
        if (obj2 == rVar) {
            androidx.emoji2.text.r rVarC = c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == rVar) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, rVar, rVarC)) {
                    if (atomicReferenceFieldUpdater.get(this) != rVar) {
                        obj2 = atomicReferenceFieldUpdater.get(this);
                    }
                }
                obj2 = rVarC;
            }
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(Object obj, Object obj2);

    public abstract androidx.emoji2.text.r c(Object obj);
}
