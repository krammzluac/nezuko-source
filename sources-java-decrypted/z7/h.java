package z7;

import androidx.emoji2.text.r;
import j7.v;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p.d0;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f11114c = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f11115d = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f11116e = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f11117f = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f11118g = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits");
    private volatile int _availablePermits;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11119a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f11120b;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    public h(int i9) {
        if (i9 < 0 || i9 > 1) {
            throw new IllegalArgumentException("The number of acquired permits should be in 0..1".toString());
        }
        j jVar = new j(0L, null, 2);
        this.head = jVar;
        this.tail = jVar;
        this._availablePermits = 1 - i9;
        this.f11120b = new d0(26, this);
    }

    public final void a(c cVar) {
        Object objA;
        l lVar;
        s7.h hVar;
        f fVar;
        long j5;
        while (true) {
            int andDecrement = f11118g.getAndDecrement(this);
            if (andDecrement <= this.f11119a) {
                int i9 = 0;
                l lVar2 = l.f10897a;
                s7.h hVar2 = cVar.f11109s;
                d dVar = cVar.f11111u;
                Object obj = cVar.f11110t;
                if (andDecrement > 0) {
                    d.f11112h.set(dVar, obj);
                    hVar2.A(lVar2, new b(dVar, cVar, i9));
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11116e;
                j jVar = (j) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f11117f.getAndIncrement(this);
                f fVar2 = f.A;
                long j9 = andIncrement / ((long) i.f11126f);
                while (true) {
                    objA = x7.a.a(jVar, j9, fVar2);
                    if (v.n(objA)) {
                        lVar = lVar2;
                        hVar = hVar2;
                        break;
                    }
                    x7.v vVarJ = v.j(objA);
                    while (true) {
                        x7.v vVar = (x7.v) atomicReferenceFieldUpdater.get(this);
                        fVar = fVar2;
                        j5 = j9;
                        lVar = lVar2;
                        hVar = hVar2;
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
                        lVar2 = lVar;
                        fVar2 = fVar;
                        j9 = j5;
                        hVar2 = hVar;
                    }
                    lVar2 = lVar;
                    fVar2 = fVar;
                    j9 = j5;
                    hVar2 = hVar;
                }
                j jVar2 = (j) v.j(objA);
                int i10 = (int) (andIncrement % ((long) i.f11126f));
                AtomicReferenceArray atomicReferenceArray = jVar2.f11127w;
                do {
                    if (atomicReferenceArray.compareAndSet(i10, null, cVar)) {
                        cVar.a(jVar2, i10);
                        return;
                    }
                } while (atomicReferenceArray.get(i10) == null);
                r rVar = i.f11122b;
                r rVar2 = i.f11123c;
                while (true) {
                    if (atomicReferenceArray.compareAndSet(i10, rVar, rVar2)) {
                        d.f11112h.set(dVar, obj);
                        hVar.A(lVar, new b(dVar, cVar, 0));
                        return;
                    } else {
                        s7.h hVar3 = hVar;
                        if (atomicReferenceArray.get(i10) != rVar) {
                            break;
                        } else {
                            hVar = hVar3;
                        }
                    }
                }
            }
        }
    }

    public final void b() {
        int i9;
        Object objA;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f11118g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i10 = this.f11119a;
            if (andIncrement >= i10) {
                do {
                    i9 = atomicIntegerFieldUpdater.get(this);
                    if (i9 <= i10) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, i10));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i10).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11114c;
            j jVar = (j) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f11115d.getAndIncrement(this);
            long j5 = andIncrement2 / ((long) i.f11126f);
            g gVar = g.A;
            while (true) {
                objA = x7.a.a(jVar, j5, gVar);
                if (v.n(objA)) {
                    break;
                }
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
            }
            j jVar2 = (j) v.j(objA);
            jVar2.a();
            if (jVar2.f10677u <= j5) {
                int i11 = (int) (andIncrement2 % ((long) i.f11126f));
                r rVar = i.f11122b;
                AtomicReferenceArray atomicReferenceArray = jVar2.f11127w;
                Object andSet = atomicReferenceArray.getAndSet(i11, rVar);
                if (andSet == null) {
                    int i12 = i.f11121a;
                    boolean z = false;
                    for (int i13 = 0; i13 < i12; i13++) {
                        if (atomicReferenceArray.get(i11) == i.f11123c) {
                            return;
                        }
                    }
                    r rVar2 = i.f11122b;
                    r rVar3 = i.f11124d;
                    do {
                        if (atomicReferenceArray.compareAndSet(i11, rVar2, rVar3)) {
                            z = true;
                            break;
                        }
                    } while (atomicReferenceArray.get(i11) == rVar2);
                    if (!z) {
                        return;
                    }
                } else if (andSet == i.f11125e) {
                    continue;
                } else {
                    if (!(andSet instanceof s7.g)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    s7.g gVar2 = (s7.g) andSet;
                    r rVarC = gVar2.c(l.f10897a, this.f11120b);
                    if (rVarC != null) {
                        gVar2.v(rVarC);
                        return;
                    }
                }
            }
        }
    }
}
