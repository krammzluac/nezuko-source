package x7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10661s = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_next");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10662t = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_prev");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10663u = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    public final l e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f10662t;
            l lVar = (l) atomicReferenceFieldUpdater2.get(this);
            l lVar2 = lVar;
            while (true) {
                l lVar3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f10661s;
                    obj = atomicReferenceFieldUpdater.get(lVar2);
                    if (obj == this) {
                        if (lVar == lVar2) {
                            return lVar2;
                        }
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, lVar, lVar2)) {
                            if (atomicReferenceFieldUpdater2.get(this) != lVar) {
                                break;
                            }
                        }
                        return lVar2;
                    }
                    if (j()) {
                        return null;
                    }
                    if (obj == null) {
                        return lVar2;
                    }
                    if (obj instanceof r) {
                        ((r) obj).a(lVar2);
                        break;
                    }
                    if (!(obj instanceof s)) {
                        v4.d.k(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        lVar3 = lVar2;
                        lVar2 = (l) obj;
                    } else {
                        if (lVar3 != null) {
                            break;
                        }
                        lVar2 = (l) atomicReferenceFieldUpdater2.get(lVar2);
                    }
                }
                l lVar4 = ((s) obj).f10674a;
                while (!atomicReferenceFieldUpdater.compareAndSet(lVar3, lVar2, lVar4)) {
                    if (atomicReferenceFieldUpdater.get(lVar3) != lVar2) {
                        break;
                    }
                }
                lVar2 = lVar3;
            }
        }
    }

    public final void f(l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10662t;
            l lVar2 = (l) atomicReferenceFieldUpdater.get(lVar);
            if (g() != lVar) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(lVar, lVar2, this)) {
                    if (j()) {
                        lVar.e();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(lVar) == lVar2);
        }
    }

    public final Object g() {
        while (true) {
            Object obj = f10661s.get(this);
            if (!(obj instanceof r)) {
                return obj;
            }
            ((r) obj).a(this);
        }
    }

    public final l h() {
        l lVar;
        Object objG = g();
        s sVar = objG instanceof s ? (s) objG : null;
        if (sVar != null && (lVar = sVar.f10674a) != null) {
            return lVar;
        }
        v4.d.k(objG, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (l) objG;
    }

    public boolean j() {
        return g() instanceof s;
    }

    public String toString() {
        return new k(this, s7.z.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;") + '@' + s7.z.B(this);
    }
}
