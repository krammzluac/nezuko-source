package x7;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10666e = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_next");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f10667f = AtomicLongFieldUpdater.newUpdater(o.class, "_state");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.emoji2.text.r f10668g = new androidx.emoji2.text.r(1, "REMOVE_FROZEN");
    private volatile Object _next;
    private volatile long _state;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReferenceArray f10672d;

    public o(int i9, boolean z) {
        this.f10669a = i9;
        this.f10670b = z;
        int i10 = i9 - 1;
        this.f10671c = i10;
        this.f10672d = new AtomicReferenceArray(i9);
        if (i10 > 1073741823) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if ((i9 & i10) != 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f10667f;
            long j5 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j5) != 0) {
                return (2305843009213693952L & j5) != 0 ? 2 : 1;
            }
            int i9 = (int) (1073741823 & j5);
            int i10 = (int) ((1152921503533105152L & j5) >> 30);
            int i11 = this.f10671c;
            if (((i10 + 2) & i11) == (i9 & i11)) {
                return 1;
            }
            boolean z = this.f10670b;
            AtomicReferenceArray atomicReferenceArray = this.f10672d;
            if (!z && atomicReferenceArray.get(i10 & i11) != null) {
                int i12 = this.f10669a;
                if (i12 < 1024 || ((i10 - i9) & 1073741823) > (i12 >> 1)) {
                    return 1;
                }
            } else if (f10667f.compareAndSet(this, j5, ((-1152921503533105153L) & j5) | (((long) ((i10 + 1) & 1073741823)) << 30))) {
                atomicReferenceArray.set(i10 & i11, obj);
                o oVarC = this;
                while ((atomicLongFieldUpdater.get(oVarC) & 1152921504606846976L) != 0) {
                    oVarC = oVarC.c();
                    AtomicReferenceArray atomicReferenceArray2 = oVarC.f10672d;
                    int i13 = oVarC.f10671c & i10;
                    Object obj2 = atomicReferenceArray2.get(i13);
                    if ((obj2 instanceof n) && ((n) obj2).f10665a == i10) {
                        atomicReferenceArray2.set(i13, obj);
                    } else {
                        oVarC = null;
                    }
                    if (oVarC == null) {
                        return 0;
                    }
                }
                return 0;
            }
        }
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j5;
        do {
            atomicLongFieldUpdater = f10667f;
            j5 = atomicLongFieldUpdater.get(this);
            if ((j5 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j5) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j5, 2305843009213693952L | j5));
        return true;
    }

    public final o c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j5;
        while (true) {
            atomicLongFieldUpdater = f10667f;
            j5 = atomicLongFieldUpdater.get(this);
            if ((j5 & 1152921504606846976L) != 0) {
                break;
            }
            long j9 = j5 | 1152921504606846976L;
            if (atomicLongFieldUpdater.compareAndSet(this, j5, j9)) {
                j5 = j9;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10666e;
            o oVar = (o) atomicReferenceFieldUpdater.get(this);
            if (oVar != null) {
                return oVar;
            }
            o oVar2 = new o(this.f10669a * 2, this.f10670b);
            int i9 = (int) (1073741823 & j5);
            int i10 = (int) ((1152921503533105152L & j5) >> 30);
            while (true) {
                int i11 = this.f10671c;
                int i12 = i9 & i11;
                if (i12 == (i11 & i10)) {
                    break;
                }
                Object nVar = this.f10672d.get(i12);
                if (nVar == null) {
                    nVar = new n(i9);
                }
                oVar2.f10672d.set(oVar2.f10671c & i9, nVar);
                i9++;
            }
            atomicLongFieldUpdater.set(oVar2, (-1152921504606846977L) & j5);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, oVar2) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object d() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f10667f;
            long j5 = atomicLongFieldUpdater.get(this);
            if ((j5 & 1152921504606846976L) != 0) {
                return f10668g;
            }
            int i9 = (int) (j5 & 1073741823);
            int i10 = (int) ((1152921503533105152L & j5) >> 30);
            int i11 = this.f10671c;
            int i12 = i9 & i11;
            if ((i10 & i11) == i12) {
                return null;
            }
            AtomicReferenceArray atomicReferenceArray = this.f10672d;
            Object obj = atomicReferenceArray.get(i12);
            boolean z = this.f10670b;
            if (obj == null) {
                if (z) {
                    return null;
                }
            } else {
                if (obj instanceof n) {
                    return null;
                }
                long j9 = (i9 + 1) & 1073741823;
                if (atomicLongFieldUpdater.compareAndSet(this, j5, (j5 & (-1073741824)) | j9)) {
                    atomicReferenceArray.set(i12, null);
                    return obj;
                }
                if (z) {
                    o oVarC = this;
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f10667f;
                        long j10 = atomicLongFieldUpdater2.get(oVarC);
                        int i13 = (int) (j10 & 1073741823);
                        if ((j10 & 1152921504606846976L) != 0) {
                            oVarC = oVarC.c();
                        } else {
                            if (atomicLongFieldUpdater2.compareAndSet(oVarC, j10, (j10 & (-1073741824)) | j9)) {
                                oVarC.f10672d.set(oVarC.f10671c & i13, null);
                                oVarC = null;
                            } else {
                                continue;
                            }
                        }
                        if (oVarC == null) {
                            return obj;
                        }
                    }
                }
            }
        }
    }
}
