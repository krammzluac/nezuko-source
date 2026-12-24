package u7;

import j7.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s7.v1;
import s7.z;
import w4.c6;
import x7.w;

/* JADX INFO: loaded from: classes.dex */
public class c implements g {
    private volatile Object _closeCause;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;
    private volatile Object receiveSegment;
    private volatile long receivers;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f9028s;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final i7.c f9029t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f9023u = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f9024v = AtomicLongFieldUpdater.newUpdater(c.class, "receivers");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f9025w = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f9026x = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f9027y = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment");
    public static final AtomicReferenceFieldUpdater z = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment");
    public static final AtomicReferenceFieldUpdater A = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment");
    public static final AtomicReferenceFieldUpdater B = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause");
    public static final AtomicReferenceFieldUpdater C = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler");

    public c(i7.c cVar, int i9) {
        this.f9028s = i9;
        this.f9029t = cVar;
        if (i9 < 0) {
            throw new IllegalArgumentException(a2.a.l("Invalid channel capacity: ", i9, ", should be >=0").toString());
        }
        k kVar = e.f9030a;
        this.bufferEnd = i9 != 0 ? i9 != Integer.MAX_VALUE ? i9 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag = f9025w.get(this);
        k kVar2 = new k(0L, null, this, 3);
        this.sendSegment = kVar2;
        this.receiveSegment = kVar2;
        if (x()) {
            kVar2 = e.f9030a;
            v4.d.k(kVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = kVar2;
        this._closeCause = e.f9048s;
    }

    public static boolean C(Object obj) {
        if (obj instanceof s7.g) {
            v4.d.k(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return e.a((s7.g) obj, y6.l.f10897a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public static final k b(c cVar, long j5, k kVar) {
        Object objA;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j9;
        long j10;
        cVar.getClass();
        k kVar2 = e.f9030a;
        d dVar = d.A;
        loop0: while (true) {
            objA = x7.a.a(kVar, j5, dVar);
            if (!v.n(objA)) {
                x7.v vVarJ = v.j(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9027y;
                    x7.v vVar = (x7.v) atomicReferenceFieldUpdater.get(cVar);
                    if (vVar.f10677u >= vVarJ.f10677u) {
                        break loop0;
                    }
                    if (!vVarJ.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(cVar, vVar, vVarJ)) {
                            if (!vVar.e()) {
                                break loop0;
                            }
                            vVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(cVar) == vVar);
                    if (vVarJ.e()) {
                        vVarJ.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zN = v.n(objA);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f9024v;
        if (zN) {
            cVar.m();
            if (kVar.f10677u * ((long) e.f9031b) >= atomicLongFieldUpdater2.get(cVar)) {
                return null;
            }
        } else {
            kVar = (k) v.j(objA);
            long j11 = kVar.f10677u;
            if (j11 <= j5) {
                return kVar;
            }
            long j12 = ((long) e.f9031b) * j11;
            do {
                atomicLongFieldUpdater = f9023u;
                j9 = atomicLongFieldUpdater.get(cVar);
                j10 = 1152921504606846975L & j9;
                if (j10 >= j12) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j9, j10 + (((long) ((int) (j9 >> 60))) << 60)));
            if (j11 * ((long) e.f9031b) >= atomicLongFieldUpdater2.get(cVar)) {
                return null;
            }
        }
        kVar.a();
        return null;
    }

    public static final void c(c cVar, Object obj, s7.h hVar) {
        androidx.fragment.app.q qVarR;
        i7.c cVar2 = cVar.f9029t;
        if (cVar2 != null && (qVarR = z.r(cVar2, obj, null)) != null) {
            z.D(hVar.f8625w, qVarR);
        }
        hVar.resumeWith(c6.i(cVar.s()));
    }

    public static final int e(c cVar, k kVar, int i9, Object obj, long j5, Object obj2, boolean z8) {
        cVar.getClass();
        kVar.m(i9, obj);
        if (!z8) {
            Object objK = kVar.k(i9);
            if (objK == null) {
                if (cVar.f(j5)) {
                    if (kVar.j(null, i9, e.f9033d)) {
                        return 1;
                    }
                } else {
                    if (obj2 == null) {
                        return 3;
                    }
                    if (kVar.j(null, i9, obj2)) {
                        return 2;
                    }
                }
            } else if (objK instanceof v1) {
                kVar.m(i9, null);
                if (cVar.B(objK, obj)) {
                    kVar.n(i9, e.f9038i);
                    return 0;
                }
                androidx.emoji2.text.r rVar = e.f9040k;
                if (kVar.f9055x.getAndSet((i9 * 2) + 1, rVar) != rVar) {
                    kVar.l(i9, true);
                }
                return 5;
            }
        }
        return cVar.E(kVar, i9, obj, j5, obj2, z8);
    }

    public static void u(c cVar) {
        cVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9026x;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final void A(v1 v1Var, boolean z8) {
        if (v1Var instanceof s7.g) {
            ((c7.e) v1Var).resumeWith(c6.i(z8 ? r() : s()));
            return;
        }
        if (!(v1Var instanceof b)) {
            throw new IllegalStateException(("Unexpected waiter: " + v1Var).toString());
        }
        b bVar = (b) v1Var;
        s7.h hVar = bVar.f9021t;
        v4.d.j(hVar);
        bVar.f9021t = null;
        bVar.f9020s = e.f9041l;
        Throwable thQ = bVar.f9022u.q();
        hVar.resumeWith(thQ == null ? Boolean.FALSE : c6.i(thQ));
    }

    public final boolean B(Object obj, Object obj2) {
        if (!(obj instanceof b)) {
            if (!(obj instanceof s7.g)) {
                throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
            }
            v4.d.k(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            s7.g gVar = (s7.g) obj;
            i7.c cVar = this.f9029t;
            return e.a(gVar, obj2, cVar != null ? z.p(cVar, obj2, gVar.getContext()) : null);
        }
        v4.d.k(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        b bVar = (b) obj;
        s7.h hVar = bVar.f9021t;
        v4.d.j(hVar);
        bVar.f9021t = null;
        bVar.f9020s = obj2;
        Boolean bool = Boolean.TRUE;
        i7.c cVar2 = bVar.f9022u.f9029t;
        return e.a(hVar, bool, cVar2 != null ? z.p(cVar2, obj2, hVar.f8625w) : null);
    }

    public final Object D(k kVar, int i9, long j5, Object obj) {
        Object objK = kVar.k(i9);
        AtomicReferenceArray atomicReferenceArray = kVar.f9055x;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9023u;
        if (objK == null) {
            if (j5 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return e.f9043n;
                }
                if (kVar.j(objK, i9, obj)) {
                    o();
                    return e.f9042m;
                }
            }
        } else if (objK == e.f9033d && kVar.j(objK, i9, e.f9038i)) {
            o();
            Object obj2 = atomicReferenceArray.get(i9 * 2);
            kVar.m(i9, null);
            return obj2;
        }
        while (true) {
            Object objK2 = kVar.k(i9);
            if (objK2 != null && objK2 != e.f9034e) {
                if (objK2 != e.f9033d) {
                    androidx.emoji2.text.r rVar = e.f9039j;
                    if (objK2 == rVar || objK2 == e.f9037h) {
                        break;
                    }
                    if (objK2 == e.f9041l) {
                        o();
                        break;
                    }
                    if (objK2 != e.f9036g && kVar.j(objK2, i9, e.f9035f)) {
                        boolean z8 = objK2 instanceof r;
                        if (z8) {
                            objK2 = ((r) objK2).f9057a;
                        }
                        if (C(objK2)) {
                            kVar.n(i9, e.f9038i);
                            o();
                            Object obj3 = atomicReferenceArray.get(i9 * 2);
                            kVar.m(i9, null);
                            return obj3;
                        }
                        kVar.n(i9, rVar);
                        kVar.l(i9, false);
                        if (z8) {
                            o();
                        }
                        return e.f9044o;
                    }
                } else if (kVar.j(objK2, i9, e.f9038i)) {
                    o();
                    Object obj4 = atomicReferenceArray.get(i9 * 2);
                    kVar.m(i9, null);
                    return obj4;
                }
            } else if (j5 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (kVar.j(objK2, i9, e.f9037h)) {
                    o();
                    break;
                }
            } else {
                if (obj == null) {
                    return e.f9043n;
                }
                if (kVar.j(objK2, i9, obj)) {
                    o();
                    return e.f9042m;
                }
            }
        }
        return e.f9044o;
    }

    public final int E(k kVar, int i9, Object obj, long j5, Object obj2, boolean z8) {
        while (true) {
            Object objK = kVar.k(i9);
            if (objK == null) {
                if (!f(j5) || z8) {
                    if (z8) {
                        if (kVar.j(null, i9, e.f9039j)) {
                            kVar.l(i9, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (kVar.j(null, i9, obj2)) {
                            return 2;
                        }
                    }
                } else if (kVar.j(null, i9, e.f9033d)) {
                    return 1;
                }
            } else {
                if (objK != e.f9034e) {
                    androidx.emoji2.text.r rVar = e.f9040k;
                    if (objK == rVar) {
                        kVar.m(i9, null);
                        return 5;
                    }
                    if (objK == e.f9037h) {
                        kVar.m(i9, null);
                        return 5;
                    }
                    if (objK == e.f9041l) {
                        kVar.m(i9, null);
                        m();
                        return 4;
                    }
                    kVar.m(i9, null);
                    if (objK instanceof r) {
                        objK = ((r) objK).f9057a;
                    }
                    if (B(objK, obj)) {
                        kVar.n(i9, e.f9038i);
                        return 0;
                    }
                    if (kVar.f9055x.getAndSet((i9 * 2) + 1, rVar) != rVar) {
                        kVar.l(i9, true);
                    }
                    return 5;
                }
                if (kVar.j(objK, i9, e.f9033d)) {
                    return 1;
                }
            }
        }
    }

    public final void F(long j5) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j9;
        long j10;
        if (x()) {
            return;
        }
        do {
            atomicLongFieldUpdater = f9025w;
        } while (atomicLongFieldUpdater.get(this) <= j5);
        int i9 = e.f9032c;
        int i10 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f9026x;
            if (i10 >= i9) {
                do {
                    j9 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j9, 4611686018427387904L + (j9 & 4611686018427387903L)));
                while (true) {
                    long j11 = atomicLongFieldUpdater.get(this);
                    long j12 = atomicLongFieldUpdater2.get(this);
                    long j13 = j12 & 4611686018427387903L;
                    boolean z8 = (j12 & 4611686018427387904L) != 0;
                    if (j11 == j13 && j11 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z8) {
                        atomicLongFieldUpdater2.compareAndSet(this, j12, j13 + 4611686018427387904L);
                    }
                }
                do {
                    j10 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j10, j10 & 4611686018427387903L));
                return;
            }
            long j14 = atomicLongFieldUpdater.get(this);
            if (j14 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j14 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // u7.p
    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        g(cancellationException, true);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e3 A[Catch: all -> 0x008f, TryCatch #1 {all -> 0x008f, blocks: (B:26:0x0076, B:30:0x0083, B:32:0x008b, B:35:0x0092, B:36:0x0098, B:38:0x00a3, B:39:0x00b0, B:41:0x00c4, B:45:0x00ce, B:47:0x00df, B:48:0x00e3, B:50:0x00e7, B:52:0x00ef, B:54:0x00f5, B:56:0x00f9, B:58:0x00fe, B:60:0x0104, B:61:0x0108, B:62:0x0111, B:63:0x0112, B:65:0x0119), top: B:81:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7 A[Catch: all -> 0x008f, TryCatch #1 {all -> 0x008f, blocks: (B:26:0x0076, B:30:0x0083, B:32:0x008b, B:35:0x0092, B:36:0x0098, B:38:0x00a3, B:39:0x00b0, B:41:0x00c4, B:45:0x00ce, B:47:0x00df, B:48:0x00e3, B:50:0x00e7, B:52:0x00ef, B:54:0x00f5, B:56:0x00f9, B:58:0x00fe, B:60:0x0104, B:61:0x0108, B:62:0x0111, B:63:0x0112, B:65:0x0119), top: B:81:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef A[Catch: all -> 0x008f, TryCatch #1 {all -> 0x008f, blocks: (B:26:0x0076, B:30:0x0083, B:32:0x008b, B:35:0x0092, B:36:0x0098, B:38:0x00a3, B:39:0x00b0, B:41:0x00c4, B:45:0x00ce, B:47:0x00df, B:48:0x00e3, B:50:0x00e7, B:52:0x00ef, B:54:0x00f5, B:56:0x00f9, B:58:0x00fe, B:60:0x0104, B:61:0x0108, B:62:0x0111, B:63:0x0112, B:65:0x0119), top: B:81:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f9 A[Catch: all -> 0x008f, TryCatch #1 {all -> 0x008f, blocks: (B:26:0x0076, B:30:0x0083, B:32:0x008b, B:35:0x0092, B:36:0x0098, B:38:0x00a3, B:39:0x00b0, B:41:0x00c4, B:45:0x00ce, B:47:0x00df, B:48:0x00e3, B:50:0x00e7, B:52:0x00ef, B:54:0x00f5, B:56:0x00f9, B:58:0x00fe, B:60:0x0104, B:61:0x0108, B:62:0x0111, B:63:0x0112, B:65:0x0119), top: B:81:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00fe A[Catch: all -> 0x008f, TryCatch #1 {all -> 0x008f, blocks: (B:26:0x0076, B:30:0x0083, B:32:0x008b, B:35:0x0092, B:36:0x0098, B:38:0x00a3, B:39:0x00b0, B:41:0x00c4, B:45:0x00ce, B:47:0x00df, B:48:0x00e3, B:50:0x00e7, B:52:0x00ef, B:54:0x00f5, B:56:0x00f9, B:58:0x00fe, B:60:0x0104, B:61:0x0108, B:62:0x0111, B:63:0x0112, B:65:0x0119), top: B:81:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0103  */
    /* JADX WARN: Code duplicated, block: B:61:0x0108 A[Catch: all -> 0x008f, TryCatch #1 {all -> 0x008f, blocks: (B:26:0x0076, B:30:0x0083, B:32:0x008b, B:35:0x0092, B:36:0x0098, B:38:0x00a3, B:39:0x00b0, B:41:0x00c4, B:45:0x00ce, B:47:0x00df, B:48:0x00e3, B:50:0x00e7, B:52:0x00ef, B:54:0x00f5, B:56:0x00f9, B:58:0x00fe, B:60:0x0104, B:61:0x0108, B:62:0x0111, B:63:0x0112, B:65:0x0119), top: B:81:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [s7.h] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, u7.c] */
    @Override // u7.p
    public final Object d(e7.i iVar) throws Throwable {
        k kVar;
        ?? r10;
        s7.h hVar;
        p.v vVarP;
        c7.j jVar;
        i7.c cVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = z;
        k kVar2 = (k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f9023u;
            if (v(true, atomicLongFieldUpdater.get(this))) {
                Throwable thR = r();
                int i9 = w.f10678a;
                throw thR;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f9024v;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(this);
            long j5 = e.f9031b;
            long j9 = andIncrement / j5;
            int i10 = (int) (andIncrement % j5);
            if (kVar2.f10677u != j9) {
                k kVarP = p(j9, kVar2);
                if (kVarP == null) {
                    continue;
                } else {
                    kVar = kVarP;
                }
            } else {
                kVar = kVar2;
            }
            Object objD = D(kVar, i10, andIncrement, null);
            androidx.emoji2.text.r rVar = e.f9042m;
            if (objD == rVar) {
                throw new IllegalStateException("unexpected".toString());
            }
            androidx.emoji2.text.r rVar2 = e.f9044o;
            if (objD == rVar2) {
                if (andIncrement < t()) {
                    kVar.a();
                }
                kVar2 = kVar;
            } else {
                if (objD != e.f9043n) {
                    kVar.a();
                    return objD;
                }
                s7.h hVarM = v4.d.M(v4.d.N(iVar));
                androidx.emoji2.text.r rVar3 = rVar;
                try {
                    Object objD2 = D(kVar, i10, andIncrement, hVarM);
                    try {
                        if (objD2 != rVar3) {
                            hVar = hVarM;
                            i7.c cVar2 = this.f9029t;
                            c7.j jVar2 = hVar.f8625w;
                            if (objD2 == rVar2) {
                                if (andIncrement < t()) {
                                    kVar.a();
                                }
                                k kVar3 = (k) atomicReferenceFieldUpdater.get(this);
                                while (true) {
                                    if (v(true, atomicLongFieldUpdater.get(this))) {
                                        hVar.resumeWith(c6.i(r()));
                                        break;
                                    }
                                    long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(this);
                                    long j10 = e.f9031b;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater;
                                    long j11 = andIncrement2 / j10;
                                    int i11 = (int) (andIncrement2 % j10);
                                    if (kVar3.f10677u == j11) {
                                        jVar = jVar2;
                                        cVar = cVar2;
                                        objD2 = D(kVar3, i11, andIncrement2, hVar);
                                        if (objD2 == e.f9042m) {
                                            hVar.a(kVar3, i11);
                                            break;
                                        }
                                        if (objD2 == e.f9044o) {
                                            if (andIncrement2 < t()) {
                                                kVar3.a();
                                            }
                                            jVar2 = jVar;
                                            cVar2 = cVar;
                                            atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                        } else {
                                            if (objD2 != e.f9043n) {
                                                throw new IllegalStateException("unexpected".toString());
                                            }
                                            kVar3.a();
                                            if (cVar != null) {
                                                vVarP = z.p(cVar, objD2, jVar);
                                            } else {
                                                vVarP = null;
                                            }
                                        }
                                    } else {
                                        k kVarP2 = p(j11, kVar3);
                                        if (kVarP2 == null) {
                                            continue;
                                        } else {
                                            kVar3 = kVarP2;
                                            jVar = jVar2;
                                            cVar = cVar2;
                                            objD2 = D(kVar3, i11, andIncrement2, hVar);
                                            if (objD2 == e.f9042m) {
                                                hVar.a(kVar3, i11);
                                                break;
                                            }
                                            if (objD2 == e.f9044o) {
                                                if (andIncrement2 < t()) {
                                                    kVar3.a();
                                                }
                                                jVar2 = jVar;
                                                cVar2 = cVar;
                                            } else {
                                                if (objD2 != e.f9043n) {
                                                    throw new IllegalStateException("unexpected".toString());
                                                }
                                                kVar3.a();
                                                if (cVar != null) {
                                                    vVarP = z.p(cVar, objD2, jVar);
                                                } else {
                                                    vVarP = null;
                                                }
                                            }
                                        }
                                        atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                    }
                                }
                            } else {
                                kVar.a();
                                vVarP = cVar2 != null ? z.p(cVar2, objD2, jVar2) : null;
                            }
                            hVar.A(objD2, vVarP);
                            break;
                        }
                        hVar = hVarM;
                        hVar.a(kVar, i10);
                        return hVar.p();
                    } catch (Throwable th) {
                        th = th;
                        r10 = rVar3;
                        r10.z();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r10 = hVarM;
                }
            }
        }
    }

    public final boolean f(long j5) {
        return j5 < f9025w.get(this) || j5 < f9024v.get(this) + ((long) this.f9028s);
    }

    public final boolean g(Throwable th, boolean z8) {
        boolean z9;
        long j5;
        long j9;
        long j10;
        Object obj;
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9023u;
        if (z8) {
            do {
                j12 = atomicLongFieldUpdater.get(this);
                if (((int) (j12 >> 60)) != 0) {
                    break;
                }
                k kVar = e.f9030a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j12, (((long) 1) << 60) + (j12 & 1152921504606846975L)));
        }
        androidx.emoji2.text.r rVar = e.f9048s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = B;
            if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, th)) {
                z9 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != rVar) {
                z9 = false;
                break;
            }
        }
        if (z8) {
            do {
                j11 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j11, (((long) 3) << 60) + (j11 & 1152921504606846975L)));
        } else {
            do {
                j5 = atomicLongFieldUpdater.get(this);
                int i9 = (int) (j5 >> 60);
                if (i9 == 0) {
                    j9 = j5 & 1152921504606846975L;
                    j10 = 2;
                } else {
                    if (i9 != 1) {
                        break;
                    }
                    j9 = j5 & 1152921504606846975L;
                    j10 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (j10 << 60) + j9));
        }
        m();
        if (z9) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C;
                obj = atomicReferenceFieldUpdater2.get(this);
                androidx.emoji2.text.r rVar2 = obj == null ? e.f9046q : e.f9047r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, rVar2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                v.e(1, obj);
                ((i7.c) obj).invoke(q());
            }
        }
        return z9;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [s7.h] */
    @Override // u7.q
    public Object h(Object obj, c7.e eVar) throws Throwable {
        k kVar;
        Object objZ;
        ?? r8;
        s7.h hVar;
        k kVar2;
        k kVar3;
        s7.h hVar2;
        s7.h hVar3;
        Object obj2 = null;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9027y;
        k kVar4 = (k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f9023u;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = andIncrement & 1152921504606846975L;
            boolean zV = v(false, andIncrement);
            int i9 = e.f9031b;
            long j9 = i9;
            long j10 = j5 / j9;
            int i10 = (int) (j5 % j9);
            long j11 = kVar4.f10677u;
            y6.l lVar = y6.l.f10897a;
            d7.a aVar = d7.a.f4017s;
            if (j11 != j10) {
                k kVarB = b(this, j10, kVar4);
                if (kVarB != null) {
                    kVar = kVarB;
                } else if (zV) {
                    objZ = z(obj, eVar);
                    if (objZ == aVar) {
                        break;
                    }
                    return lVar;
                }
            } else {
                kVar = kVar4;
            }
            k kVar5 = kVar;
            int iE = e(this, kVar, i10, obj, j5, obj2, zV);
            if (iE == 0) {
                kVar5.a();
                return lVar;
            }
            if (iE == 1) {
                return lVar;
            }
            if (iE == 2) {
                if (!zV) {
                    return lVar;
                }
                kVar5.h();
                objZ = z(obj, eVar);
                if (objZ == aVar) {
                    break;
                }
                return lVar;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f9024v;
            if (iE == 3) {
                s7.h hVarM = v4.d.M(v4.d.N(eVar));
                k kVar6 = kVar5;
                try {
                    int iE2 = e(this, kVar6, i10, obj, j5, hVarM, false);
                    try {
                        if (iE2 != 0) {
                            if (iE2 == 1) {
                                hVar = hVarM;
                                hVar.resumeWith(lVar);
                            } else if (iE2 != 2) {
                                if (iE2 != 4) {
                                    if (iE2 != 5) {
                                        throw new IllegalStateException("unexpected".toString());
                                    }
                                    kVar5.a();
                                    k kVar7 = (k) atomicReferenceFieldUpdater.get(this);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j12 = andIncrement2 & 1152921504606846975L;
                                        boolean zV2 = v(false, andIncrement2);
                                        int i11 = e.f9031b;
                                        long j13 = i11;
                                        long j14 = j12 / j13;
                                        int i12 = (int) (j12 % j13);
                                        try {
                                            if (kVar7.f10677u != j14) {
                                                try {
                                                    k kVarB2 = b(this, j14, kVar7);
                                                    if (kVarB2 != null) {
                                                        kVar2 = kVarB2;
                                                    } else if (zV2) {
                                                        hVar3 = hVarM;
                                                        try {
                                                            c(this, obj, hVar3);
                                                            hVar = hVar3;
                                                            break;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            r8 = hVar3;
                                                            r8.z();
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    hVar3 = hVarM;
                                                }
                                            } else {
                                                kVar2 = kVar7;
                                            }
                                            int iE3 = e(this, kVar2, i12, obj, j12, hVar2, zV2);
                                            if (iE3 == 0) {
                                                hVar = hVar2;
                                                kVar3.a();
                                            } else {
                                                if (iE3 == 1) {
                                                    hVar = hVar2;
                                                    hVar.resumeWith(lVar);
                                                    break;
                                                }
                                                if (iE3 == 2) {
                                                    hVar = hVar2;
                                                    if (!zV2) {
                                                        hVar.a(kVar3, i12 + i11);
                                                        break;
                                                    }
                                                    kVar3.h();
                                                } else {
                                                    if (iE3 == 3) {
                                                        throw new IllegalStateException("unexpected".toString());
                                                    }
                                                    if (iE3 != 4) {
                                                        if (iE3 == 5) {
                                                            kVar3.a();
                                                        }
                                                        kVar7 = kVar3;
                                                        hVarM = hVar2;
                                                    } else {
                                                        if (j12 < atomicLongFieldUpdater2.get(this)) {
                                                            kVar3.a();
                                                        }
                                                        hVar = hVar2;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r8 = hVar2;
                                        }
                                        kVar3 = kVar2;
                                        hVar2 = hVarM;
                                    }
                                    r8.z();
                                    throw th;
                                }
                                hVar = hVarM;
                                if (j5 < atomicLongFieldUpdater2.get(this)) {
                                    kVar5.a();
                                }
                                c(this, obj, hVar);
                                break;
                            } else {
                                hVar = hVarM;
                                hVar.a(kVar5, i10 + i9);
                            }
                            objZ = hVar.p();
                            if (objZ != aVar) {
                                objZ = lVar;
                            }
                            if (objZ != aVar) {
                                break;
                            }
                            return lVar;
                        }
                        hVar = hVarM;
                        kVar5.a();
                        hVar.resumeWith(lVar);
                        objZ = hVar.p();
                        if (objZ != aVar) {
                            objZ = lVar;
                        }
                        if (objZ != aVar) {
                            break;
                        }
                        return lVar;
                    } catch (Throwable th4) {
                        th = th4;
                        r8 = kVar6;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    r8 = hVarM;
                }
            } else {
                if (iE == 4) {
                    if (j5 < atomicLongFieldUpdater2.get(this)) {
                        kVar5.a();
                    }
                    objZ = z(obj, eVar);
                    if (objZ == aVar) {
                        break;
                    }
                    return lVar;
                }
                if (iE == 5) {
                    kVar5.a();
                }
                kVar4 = kVar5;
                obj2 = null;
            }
        }
        return objZ;
    }

    @Override // u7.p
    public final Object i() {
        k kVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9024v;
        long j5 = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f9023u;
        long j9 = atomicLongFieldUpdater2.get(this);
        if (v(true, j9)) {
            return new h(q());
        }
        long j10 = j9 & 1152921504606846975L;
        Object obj = j.f9053a;
        if (j5 >= j10) {
            return obj;
        }
        Object obj2 = e.f9040k;
        k kVar2 = (k) z.get(this);
        while (!v(true, atomicLongFieldUpdater2.get(this))) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j11 = e.f9031b;
            long j12 = andIncrement / j11;
            int i9 = (int) (andIncrement % j11);
            if (kVar2.f10677u != j12) {
                k kVarP = p(j12, kVar2);
                if (kVarP == null) {
                    continue;
                } else {
                    kVar = kVarP;
                }
            } else {
                kVar = kVar2;
            }
            Object objD = D(kVar, i9, andIncrement, obj2);
            if (objD == e.f9042m) {
                v1 v1Var = obj2 instanceof v1 ? (v1) obj2 : null;
                if (v1Var != null) {
                    v1Var.a(kVar, i9);
                }
                F(andIncrement);
                kVar.h();
            } else if (objD == e.f9044o) {
                if (andIncrement < t()) {
                    kVar.a();
                }
                kVar2 = kVar;
            } else {
                if (objD == e.f9043n) {
                    throw new IllegalStateException("unexpected".toString());
                }
                kVar.a();
                obj = objD;
            }
            return obj;
        }
        return new h(q());
    }

    @Override // u7.p
    public final b iterator() {
        return new b(this);
    }

    @Override // u7.q
    public final boolean j(Throwable th) {
        return g(th, false);
    }

    @Override // u7.q
    public Object k(Object obj) {
        k kVar;
        k kVar2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9023u;
        long j5 = atomicLongFieldUpdater.get(this);
        boolean zV = v(false, j5);
        i iVar = j.f9053a;
        if (!zV && (!f(j5 & 1152921504606846975L))) {
            return iVar;
        }
        androidx.emoji2.text.q qVar = e.f9039j;
        k kVar3 = (k) f9027y.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j9 = andIncrement & 1152921504606846975L;
            boolean zV2 = v(false, andIncrement);
            int i9 = e.f9031b;
            long j10 = i9;
            long j11 = j9 / j10;
            int i10 = (int) (j9 % j10);
            if (kVar3.f10677u != j11) {
                k kVarB = b(this, j11, kVar3);
                if (kVarB != null) {
                    kVar = kVarB;
                } else if (zV2) {
                    return new h(s());
                }
            } else {
                kVar = kVar3;
            }
            k kVar4 = kVar;
            int iE = e(this, kVar, i10, obj, j9, qVar, zV2);
            y6.l lVar = y6.l.f10897a;
            if (iE == 0) {
                kVar4.a();
            } else if (iE != 1) {
                if (iE == 2) {
                    if (zV2) {
                        kVar4.h();
                        return new h(s());
                    }
                    v1 v1Var = qVar instanceof v1 ? (v1) qVar : null;
                    if (v1Var != null) {
                        kVar2 = kVar4;
                        v1Var.a(kVar2, i10 + i9);
                    } else {
                        kVar2 = kVar4;
                    }
                    kVar2.h();
                    return iVar;
                }
                if (iE == 3) {
                    throw new IllegalStateException("unexpected".toString());
                }
                if (iE == 4) {
                    if (j9 < f9024v.get(this)) {
                        kVar4.a();
                    }
                    return new h(s());
                }
                if (iE == 5) {
                    kVar4.a();
                }
                kVar3 = kVar4;
            }
            return lVar;
        }
    }

    public final k l(long j5) {
        Object objP;
        long j9;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = A.get(this);
        k kVar = (k) f9027y.get(this);
        if (kVar.f10677u > ((k) obj).f10677u) {
            obj = kVar;
        }
        k kVar2 = (k) z.get(this);
        if (kVar2.f10677u > ((k) obj).f10677u) {
            obj = kVar2;
        }
        x7.d dVar = (x7.d) obj;
        loop0: while (true) {
            dVar.getClass();
            Object obj2 = x7.d.f10644s.get(dVar);
            androidx.emoji2.text.r rVar = x7.a.f10635b;
            objP = null;
            if (obj2 == rVar) {
                break;
            }
            x7.d dVar2 = (x7.d) obj2;
            if (dVar2 == null) {
                do {
                    atomicReferenceFieldUpdater = x7.d.f10644s;
                    if (atomicReferenceFieldUpdater.compareAndSet(dVar, null, rVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(dVar) == null);
            } else {
                dVar = dVar2;
            }
        }
        k kVar3 = (k) dVar;
        if (w()) {
            k kVar4 = kVar3;
            loop2: while (true) {
                int i9 = e.f9031b - 1;
                while (true) {
                    if (-1 < i9) {
                        j9 = (kVar4.f10677u * ((long) e.f9031b)) + ((long) i9);
                        if (j9 >= f9024v.get(this)) {
                            while (true) {
                                Object objK = kVar4.k(i9);
                                if (objK != null && objK != e.f9034e) {
                                    if (objK != e.f9033d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (kVar4.j(objK, i9, e.f9041l)) {
                                    kVar4.h();
                                    break;
                                }
                            }
                            i9--;
                        }
                    } else {
                        kVar4 = (k) ((x7.d) x7.d.f10645t.get(kVar4));
                        if (kVar4 == null) {
                        }
                    }
                    j9 = -1;
                    break;
                }
            }
            if (j9 != -1) {
                n(j9);
            }
        }
        loop5: for (k kVar5 = kVar3; kVar5 != null; kVar5 = (k) ((x7.d) x7.d.f10645t.get(kVar5))) {
            for (int i10 = e.f9031b - 1; -1 < i10; i10--) {
                if ((kVar5.f10677u * ((long) e.f9031b)) + ((long) i10) < j5) {
                    break loop5;
                }
                while (true) {
                    Object objK2 = kVar5.k(i10);
                    if (objK2 != null && objK2 != e.f9034e) {
                        if (!(objK2 instanceof r)) {
                            if (!(objK2 instanceof v1)) {
                                break;
                            }
                            if (kVar5.j(objK2, i10, e.f9041l)) {
                                objP = v.p(objP, objK2);
                                kVar5.l(i10, true);
                                break;
                                break;
                            }
                        } else {
                            if (kVar5.j(objK2, i10, e.f9041l)) {
                                objK2 = ((r) objK2).f9057a;
                                objP = v.p(objP, objK2);
                                kVar5.l(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (kVar5.j(objK2, i10, e.f9041l)) {
                            kVar5.h();
                            break;
                        }
                    }
                }
            }
        }
        if (objP != null) {
            if (objP instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objP;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    A((v1) arrayList.get(size), true);
                }
            } else {
                A((v1) objP, true);
            }
        }
        return kVar3;
    }

    public final void m() {
        v(false, f9023u.get(this));
    }

    public final void n(long j5) {
        androidx.fragment.app.q qVarR;
        k kVar = (k) z.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f9024v;
            long j9 = atomicLongFieldUpdater.get(this);
            if (j5 < Math.max(((long) this.f9028s) + j9, f9025w.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j9, j9 + 1)) {
                long j10 = e.f9031b;
                long j11 = j9 / j10;
                int i9 = (int) (j9 % j10);
                if (kVar.f10677u != j11) {
                    k kVarP = p(j11, kVar);
                    if (kVarP == null) {
                        continue;
                    } else {
                        kVar = kVarP;
                    }
                }
                Object objD = D(kVar, i9, j9, null);
                if (objD != e.f9044o) {
                    kVar.a();
                    i7.c cVar = this.f9029t;
                    if (cVar != null && (qVarR = z.r(cVar, objD, null)) != null) {
                        throw qVarR;
                    }
                } else if (j9 < t()) {
                    kVar.a();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0012 A[SYNTHETIC] */
    public final void o() {
        Object objA;
        if (x()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f9025w.getAndIncrement(this);
            long j5 = andIncrement / ((long) e.f9031b);
            long jT = t();
            long j9 = kVar.f10677u;
            if (jT <= andIncrement) {
                if (j9 < j5 && kVar.b() != null) {
                    y(j5, kVar);
                }
                u(this);
                return;
            }
            if (j9 != j5) {
                d dVar = d.A;
                while (true) {
                    objA = x7.a.a(kVar, j5, dVar);
                    if (!v.n(objA)) {
                        x7.v vVarJ = v.j(objA);
                        while (true) {
                            x7.v vVar = (x7.v) atomicReferenceFieldUpdater.get(this);
                            if (vVar.f10677u >= vVarJ.f10677u) {
                                break;
                            }
                            if (!vVarJ.i()) {
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarJ)) {
                                    if (!vVar.e()) {
                                        break;
                                    }
                                    vVar.d();
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == vVar);
                            if (vVarJ.e()) {
                                vVarJ.d();
                            }
                        }
                    } else {
                        break;
                    }
                }
                k kVar2 = null;
                if (v.n(objA)) {
                    m();
                    y(j5, kVar);
                } else {
                    k kVar3 = (k) v.j(objA);
                    long j10 = kVar3.f10677u;
                    if (j10 > j5) {
                        long j11 = j10 * ((long) e.f9031b);
                        if (f9025w.compareAndSet(this, andIncrement + 1, j11)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f9026x;
                            if ((atomicLongFieldUpdater.addAndGet(this, j11 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        }
                    } else {
                        kVar2 = kVar3;
                    }
                    if (kVar2 == null) {
                        continue;
                    } else {
                        kVar = kVar2;
                    }
                }
                u(this);
                if (kVar2 == null) {
                    continue;
                } else {
                    kVar = kVar2;
                }
            }
            int i9 = (int) (andIncrement % ((long) e.f9031b));
            Object objK = kVar.k(i9);
            boolean z8 = objK instanceof v1;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f9024v;
            if (!z8 || andIncrement < atomicLongFieldUpdater2.get(this) || !kVar.j(objK, i9, e.f9036g)) {
                while (true) {
                    Object objK2 = kVar.k(i9);
                    if (objK2 instanceof v1) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (kVar.j(objK2, i9, new r((v1) objK2))) {
                                u(this);
                                return;
                            }
                        } else if (kVar.j(objK2, i9, e.f9036g)) {
                            if (!C(objK2)) {
                                kVar.n(i9, e.f9039j);
                                kVar.l(i9, false);
                                break;
                            } else {
                                kVar.n(i9, e.f9033d);
                                u(this);
                                return;
                            }
                        }
                    } else {
                        if (objK2 == e.f9039j) {
                            break;
                        }
                        if (objK2 == null) {
                            if (kVar.j(objK2, i9, e.f9034e)) {
                                u(this);
                                return;
                            }
                        } else if (objK2 == e.f9033d || objK2 == e.f9037h || objK2 == e.f9038i || objK2 == e.f9040k || objK2 == e.f9041l) {
                            u(this);
                            return;
                        } else if (objK2 != e.f9035f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objK2).toString());
                        }
                    }
                }
                u(this);
            } else if (C(objK)) {
                kVar.n(i9, e.f9033d);
                u(this);
                return;
            } else {
                kVar.n(i9, e.f9039j);
                kVar.l(i9, false);
                u(this);
            }
        }
    }

    public final k p(long j5, k kVar) {
        Object objA;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j9;
        k kVar2 = e.f9030a;
        d dVar = d.A;
        loop0: while (true) {
            objA = x7.a.a(kVar, j5, dVar);
            if (!v.n(objA)) {
                x7.v vVarJ = v.j(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = z;
                    x7.v vVar = (x7.v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.f10677u >= vVarJ.f10677u) {
                        break loop0;
                    }
                    if (!vVarJ.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarJ)) {
                            if (!vVar.e()) {
                                break loop0;
                            }
                            vVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == vVar);
                    if (vVarJ.e()) {
                        vVarJ.d();
                    }
                }
            } else {
                break;
            }
        }
        if (v.n(objA)) {
            m();
            if (kVar.f10677u * ((long) e.f9031b) >= t()) {
                return null;
            }
        } else {
            kVar = (k) v.j(objA);
            boolean zX = x();
            long j10 = kVar.f10677u;
            if (!zX && j5 <= f9025w.get(this) / ((long) e.f9031b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = A;
                    x7.v vVar2 = (x7.v) atomicReferenceFieldUpdater2.get(this);
                    if (vVar2.f10677u >= j10 || !kVar.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, vVar2, kVar)) {
                            if (!vVar2.e()) {
                                break loop3;
                            }
                            vVar2.d();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == vVar2);
                    if (kVar.e()) {
                        kVar.d();
                    }
                }
            }
            if (j10 <= j5) {
                return kVar;
            }
            long j11 = ((long) e.f9031b) * j10;
            do {
                atomicLongFieldUpdater = f9024v;
                j9 = atomicLongFieldUpdater.get(this);
                if (j9 >= j11) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j9, j11));
            if (j10 * ((long) e.f9031b) >= t()) {
                return null;
            }
        }
        kVar.a();
        return null;
    }

    public final Throwable q() {
        return (Throwable) B.get(this);
    }

    public final Throwable r() {
        Throwable thQ = q();
        return thQ == null ? new l("Channel was closed") : thQ;
    }

    public final Throwable s() {
        Throwable thQ = q();
        return thQ == null ? new x4.a("Channel was closed") : thQ;
    }

    public final long t() {
        return f9023u.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0088  */
    /* JADX WARN: Code duplicated, block: B:20:0x0093  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00be  */
    /* JADX WARN: Code duplicated, block: B:35:0x00df  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:46:0x010d  */
    /* JADX WARN: Code duplicated, block: B:51:0x011e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0160  */
    /* JADX WARN: Code duplicated, block: B:75:0x017d  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:92:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x00f9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x0160, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x017d, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        ArrayList arrayList;
        Iterator it;
        Object next;
        k kVar;
        long j5;
        long jT;
        int i9;
        int i10;
        long j9;
        Object objK;
        Object obj;
        String string;
        String str;
        long j10;
        Object next2;
        long j11;
        String str2;
        StringBuilder sb = new StringBuilder();
        int i11 = (int) (f9023u.get(this) >> 60);
        if (i11 != 2) {
            str2 = i11 == 3 ? "cancelled," : "closed,";
            sb.append("capacity=" + this.f9028s + ',');
            sb.append("data=[");
            List listU = v4.d.U(z.get(this), f9027y.get(this), A.get(this));
            arrayList = new ArrayList();
            for (Object obj2 : listU) {
                if (((k) obj2) != e.f9030a) {
                    arrayList.add(obj2);
                }
            }
            it = arrayList.iterator();
            if (it.hasNext()) {
                throw new NoSuchElementException();
            }
            next = it.next();
            if (it.hasNext()) {
                j10 = ((k) next).f10677u;
                do {
                    next2 = it.next();
                    j11 = ((k) next2).f10677u;
                    if (j10 > j11) {
                        next = next2;
                        j10 = j11;
                    }
                } while (it.hasNext());
            }
            kVar = (k) next;
            j5 = f9024v.get(this);
            jT = t();
            loop2: do {
                i9 = e.f9031b;
                for (i10 = 0; i10 < i9; i10++) {
                    j9 = (kVar.f10677u * ((long) e.f9031b)) + ((long) i10);
                    if (j9 < jT && j9 >= j5) {
                        break loop2;
                    }
                    objK = kVar.k(i10);
                    obj = kVar.f9055x.get(i10 * 2);
                    if (objK instanceof s7.g) {
                        if (j9 >= j5 && j9 >= jT) {
                            string = "receive";
                        } else if (j9 < jT || j9 < j5) {
                            string = "cont";
                        } else {
                            string = "send";
                        }
                    } else if (objK instanceof r) {
                        string = "EB(" + objK + ')';
                    } else if (v4.d.c(objK, e.f9035f) && !v4.d.c(objK, e.f9036g)) {
                        if (objK != null && !v4.d.c(objK, e.f9034e) && !v4.d.c(objK, e.f9038i) && !v4.d.c(objK, e.f9037h) && !v4.d.c(objK, e.f9040k) && !v4.d.c(objK, e.f9039j) && !v4.d.c(objK, e.f9041l)) {
                            string = objK.toString();
                        }
                    } else {
                        string = "resuming_sender";
                    }
                    if (obj != null) {
                        str = "(" + string + ',' + obj + "),";
                    } else {
                        str = string + ',';
                    }
                    sb.append(str);
                }
                kVar = (k) kVar.b();
            } while (kVar != null);
            if (sb.length() != 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (sb.charAt(r7.i.D0(sb)) == ',') {
                v4.d.l(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
            }
            sb.append("]");
            return sb.toString();
        }
        sb.append(str2);
        sb.append("capacity=" + this.f9028s + ',');
        sb.append("data=[");
        List listU2 = v4.d.U(z.get(this), f9027y.get(this), A.get(this));
        arrayList = new ArrayList();
        while (r2.hasNext()) {
            if (((k) obj2) != e.f9030a) {
                arrayList.add(obj2);
            }
        }
        it = arrayList.iterator();
        if (it.hasNext()) {
            throw new NoSuchElementException();
        }
        next = it.next();
        if (it.hasNext()) {
            j10 = ((k) next).f10677u;
            do {
                next2 = it.next();
                j11 = ((k) next2).f10677u;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        kVar = (k) next;
        j5 = f9024v.get(this);
        jT = t();
        loop2: do {
            i9 = e.f9031b;
            while (i10 < i9) {
                j9 = (kVar.f10677u * ((long) e.f9031b)) + ((long) i10);
                if (j9 < jT) {
                }
                objK = kVar.k(i10);
                obj = kVar.f9055x.get(i10 * 2);
                if (objK instanceof s7.g) {
                    if (j9 >= j5) {
                        if (j9 < jT) {
                            string = "cont";
                        } else {
                            string = "cont";
                        }
                    } else if (j9 < jT) {
                        string = "cont";
                    } else {
                        string = "cont";
                    }
                } else if (objK instanceof r) {
                    string = "EB(" + objK + ')';
                } else {
                    if (v4.d.c(objK, e.f9035f)) {
                        string = "resuming_sender";
                    } else if (objK != null) {
                        string = objK.toString();
                    }
                }
                if (obj != null) {
                    str = "(" + string + ',' + obj + "),";
                } else {
                    str = string + ',';
                }
                sb.append(str);
            }
            kVar = (k) kVar.b();
        } while (kVar != null);
        if (sb.length() != 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(r7.i.D0(sb)) == ',') {
            v4.d.l(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
        }
        sb.append("]");
        return sb.toString();
    }

    public final boolean v(boolean z8, long j5) {
        int i9 = (int) (j5 >> 60);
        if (i9 == 0 || i9 == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9024v;
        if (i9 == 2) {
            l(j5 & 1152921504606846975L);
            if (z8) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = z;
                    k kVarP = (k) atomicReferenceFieldUpdater.get(this);
                    long j9 = atomicLongFieldUpdater.get(this);
                    if (t() <= j9) {
                        break;
                    }
                    long j10 = e.f9031b;
                    long j11 = j9 / j10;
                    if (kVarP.f10677u != j11 && (kVarP = p(j11, kVarP)) == null) {
                        if (((k) atomicReferenceFieldUpdater.get(this)).f10677u < j11) {
                            break;
                        }
                    } else {
                        kVarP.a();
                        int i10 = (int) (j9 % j10);
                        while (true) {
                            Object objK = kVarP.k(i10);
                            if (objK != null && objK != e.f9034e) {
                                if (objK != e.f9033d) {
                                    if (objK != e.f9039j && objK != e.f9041l && objK != e.f9038i && objK != e.f9037h) {
                                        if (objK != e.f9036g) {
                                            if (objK == e.f9035f || j9 != atomicLongFieldUpdater.get(this)) {
                                                break;
                                                break;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    break;
                                    break;
                                    break;
                                    break;
                                }
                                return false;
                            }
                            if (kVarP.j(objK, i10, e.f9037h)) {
                                o();
                                break;
                            }
                        }
                        f9024v.compareAndSet(this, j9, 1 + j9);
                    }
                }
            }
        } else {
            if (i9 != 3) {
                throw new IllegalStateException(a2.a.k("unexpected close status: ", i9).toString());
            }
            k kVarL = l(j5 & 1152921504606846975L);
            androidx.fragment.app.q qVarR = null;
            Object objP = null;
            loop0: do {
                for (int i11 = e.f9031b - 1; -1 < i11; i11--) {
                    long j12 = (kVarL.f10677u * ((long) e.f9031b)) + ((long) i11);
                    while (true) {
                        Object objK2 = kVarL.k(i11);
                        if (objK2 == e.f9038i) {
                            break loop0;
                        }
                        androidx.emoji2.text.r rVar = e.f9033d;
                        AtomicReferenceArray atomicReferenceArray = kVarL.f9055x;
                        i7.c cVar = this.f9029t;
                        if (objK2 == rVar) {
                            if (j12 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (kVarL.j(objK2, i11, e.f9041l)) {
                                if (cVar != null) {
                                    qVarR = z.r(cVar, atomicReferenceArray.get(i11 * 2), qVarR);
                                }
                                kVarL.m(i11, null);
                                kVarL.h();
                            }
                        } else if (objK2 == e.f9034e || objK2 == null) {
                            if (kVarL.j(objK2, i11, e.f9041l)) {
                                kVarL.h();
                            }
                        } else if ((objK2 instanceof v1) || (objK2 instanceof r)) {
                            if (j12 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            v1 v1Var = objK2 instanceof r ? ((r) objK2).f9057a : (v1) objK2;
                            if (kVarL.j(objK2, i11, e.f9041l)) {
                                if (cVar != null) {
                                    qVarR = z.r(cVar, atomicReferenceArray.get(i11 * 2), qVarR);
                                }
                                objP = v.p(objP, v1Var);
                                kVarL.m(i11, null);
                                kVarL.h();
                            }
                        } else {
                            androidx.emoji2.text.r rVar2 = e.f9036g;
                            if (objK2 == rVar2 || objK2 == e.f9035f) {
                                break loop0;
                            }
                            if (objK2 != rVar2) {
                            }
                        }
                    }
                }
                kVarL = (k) ((x7.d) x7.d.f10645t.get(kVarL));
            } while (kVarL != null);
            if (objP != null) {
                if (objP instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objP;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        A((v1) arrayList.get(size), false);
                    }
                } else {
                    A((v1) objP, false);
                }
            }
            if (qVarR != null) {
                throw qVarR;
            }
        }
        return true;
    }

    public boolean w() {
        return false;
    }

    public final boolean x() {
        long j5 = f9025w.get(this);
        return j5 == 0 || j5 == Long.MAX_VALUE;
    }

    public final void y(long j5, k kVar) {
        k kVar2;
        k kVar3;
        while (kVar.f10677u < j5 && (kVar3 = (k) kVar.b()) != null) {
            kVar = kVar3;
        }
        while (true) {
            if (!kVar.c() || (kVar2 = (k) kVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A;
                    x7.v vVar = (x7.v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.f10677u >= kVar.f10677u) {
                        return;
                    }
                    if (!kVar.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, kVar)) {
                            if (vVar.e()) {
                                vVar.d();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == vVar);
                    if (kVar.e()) {
                        kVar.d();
                    }
                }
            } else {
                kVar = kVar2;
            }
        }
    }

    public final Object z(Object obj, c7.e eVar) {
        Throwable thS;
        s7.h hVar = new s7.h(1, v4.d.N(eVar));
        hVar.q();
        i7.c cVar = this.f9029t;
        if (cVar == null || (thS = z.r(cVar, obj, null)) == null) {
            thS = s();
        } else {
            i8.d.b(thS, s());
        }
        hVar.resumeWith(c6.i(thS));
        Object objP = hVar.p();
        return objP == d7.a.f4017s ? objP : y6.l.f10897a;
    }
}
