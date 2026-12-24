package z7;

import androidx.emoji2.text.r;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s7.z;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class d extends h implements a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f11112h = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "owner");
    private volatile Object owner;

    public d(boolean z) {
        super(z ? 1 : 0);
        this.owner = z ? null : e.f11113a;
    }

    public final boolean c() {
        return Math.max(h.f11118g.get(this), 0) == 0;
    }

    public final Object d(Object obj, c7.e eVar) {
        int i9;
        char c9;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h.f11118g;
            int i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = this.f11119a;
            if (i10 > i11) {
                do {
                    i9 = atomicIntegerFieldUpdater.get(this);
                    if (i9 <= i11) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, i11));
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11112h;
                if (i10 <= 0) {
                    if (obj != null) {
                        while (c()) {
                            Object obj2 = atomicReferenceFieldUpdater.get(this);
                            if (obj2 != e.f11113a) {
                                if (obj2 == obj) {
                                    c9 = 2;
                                    break;
                                }
                            }
                        }
                        if (c()) {
                        }
                    }
                    c9 = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 - 1)) {
                    atomicReferenceFieldUpdater.set(this, obj);
                    c9 = 0;
                    break;
                }
            }
        }
        l lVar = l.f10897a;
        if (c9 == 0) {
            return lVar;
        }
        if (c9 != 1) {
            if (c9 != 2) {
                throw new IllegalStateException("unexpected".toString());
            }
            throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
        }
        s7.h hVarM = v4.d.M(v4.d.N(eVar));
        try {
            a(new c(this, hVarM, obj));
            Object objP = hVarM.p();
            d7.a aVar = d7.a.f4017s;
            if (objP != aVar) {
                objP = lVar;
            }
            return objP == aVar ? objP : lVar;
        } catch (Throwable th) {
            hVarM.z();
            throw th;
        }
    }

    public final void e(Object obj) {
        while (c()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11112h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            r rVar = e.f11113a;
            if (obj2 != rVar) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, rVar)) {
                        b();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    public final String toString() {
        return "Mutex@" + z.B(this) + "[isLocked=" + c() + ",owner=" + f11112h.get(this) + ']';
    }
}
