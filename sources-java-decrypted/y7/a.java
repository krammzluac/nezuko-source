package y7;

import androidx.emoji2.text.r;
import j7.s;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {
    public static final AtomicIntegerFieldUpdater A = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final l f10900s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final s f10901t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10902u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f10903v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f10904w;
    private volatile int workerCtl;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f10905x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f10906y;
    public final /* synthetic */ b z;

    public a(b bVar, int i9) {
        this.z = bVar;
        setDaemon(true);
        this.f10900s = new l();
        this.f10901t = new s();
        this.f10902u = 4;
        this.nextParkedWorker = b.C;
        m7.d.f6546s.getClass();
        this.f10905x = m7.d.f6547t.a();
        f(i9);
    }

    public final h a(boolean z) {
        h hVarE;
        h hVarE2;
        long j5;
        int i9 = this.f10902u;
        b bVar = this.z;
        h hVar = null;
        l lVar = this.f10900s;
        if (i9 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b.A;
            do {
                j5 = atomicLongFieldUpdater.get(bVar);
                if (((int) ((9223367638808264704L & j5) >> 42)) == 0) {
                    lVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.f10931b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(lVar);
                        if (hVar2 == null || hVar2.f10920t.f1419s != 1) {
                            int i10 = l.f10933d.get(lVar);
                            int i11 = l.f10932c.get(lVar);
                            while (i10 != i11 && l.f10934e.get(lVar) != 0) {
                                i11--;
                                h hVarC = lVar.c(i11, true);
                                if (hVarC != null) {
                                    hVar = hVarC;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(lVar, hVar2, null)) {
                                hVar = hVar2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(lVar) == hVar2);
                    }
                    if (hVar != null) {
                        return hVar;
                    }
                    h hVar3 = (h) bVar.f10912x.d();
                    return hVar3 == null ? i(1) : hVar3;
                }
            } while (!b.A.compareAndSet(bVar, j5, j5 - 4398046511104L));
            this.f10902u = 1;
        }
        if (z) {
            boolean z8 = d(bVar.f10907s * 2) == 0;
            if (z8 && (hVarE2 = e()) != null) {
                return hVarE2;
            }
            lVar.getClass();
            h hVarB = (h) l.f10931b.getAndSet(lVar, null);
            if (hVarB == null) {
                hVarB = lVar.b();
            }
            if (hVarB != null) {
                return hVarB;
            }
            if (!z8 && (hVarE = e()) != null) {
                return hVarE;
            }
        } else {
            h hVarE3 = e();
            if (hVarE3 != null) {
                return hVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i9) {
        int i10 = this.f10905x;
        int i11 = i10 ^ (i10 << 13);
        int i12 = i11 ^ (i11 >> 17);
        int i13 = i12 ^ (i12 << 5);
        this.f10905x = i13;
        int i14 = i9 - 1;
        return (i14 & i9) == 0 ? i13 & i14 : (i13 & Integer.MAX_VALUE) % i9;
    }

    public final h e() {
        e eVar;
        int iD = d(2);
        b bVar = this.z;
        if (iD == 0) {
            h hVar = (h) bVar.f10911w.d();
            if (hVar != null) {
                return hVar;
            }
            eVar = bVar.f10912x;
        } else {
            h hVar2 = (h) bVar.f10912x.d();
            if (hVar2 != null) {
                return hVar2;
            }
            eVar = bVar.f10911w;
        }
        return (h) eVar.d();
    }

    public final void f(int i9) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.z.f10910v);
        sb.append("-worker-");
        sb.append(i9 == 0 ? "TERMINATED" : String.valueOf(i9));
        setName(sb.toString());
        this.indexInArray = i9;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i9) {
        int i10 = this.f10902u;
        boolean z = i10 == 1;
        if (z) {
            b.A.addAndGet(this.z, 4398046511104L);
        }
        if (i10 != i9) {
            this.f10902u = i9;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00df A[SYNTHETIC] */
    public final h i(int i9) {
        int i10;
        h hVarC;
        long j5;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.A;
        b bVar = this.z;
        int i11 = (int) (atomicLongFieldUpdater.get(bVar) & 2097151);
        h hVar = null;
        if (i11 < 2) {
            return null;
        }
        int iD = d(i11);
        int i12 = 0;
        long jMin = Long.MAX_VALUE;
        while (i12 < i11) {
            int i13 = iD + 1;
            if (i13 > i11) {
                i13 = 1;
            }
            a aVar = (a) bVar.f10913y.b(i13);
            if (aVar == null || aVar == this) {
                i10 = i13;
            } else {
                l lVar = aVar.f10900s;
                if (i9 != 3) {
                    lVar.getClass();
                    int i14 = l.f10933d.get(lVar);
                    int i15 = l.f10932c.get(lVar);
                    boolean z = i9 == 1;
                    while (true) {
                        if (i14 != i15 && (!z || l.f10934e.get(lVar) != 0)) {
                            int i16 = i14 + 1;
                            hVarC = lVar.c(i14, z);
                            if (hVarC != null) {
                                break;
                            }
                            i14 = i16;
                        } else {
                            hVarC = hVar;
                            break;
                        }
                    }
                } else {
                    hVarC = lVar.b();
                }
                s sVar = this.f10901t;
                if (hVarC != null) {
                    sVar.f5715s = hVarC;
                    i10 = i13;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.f10931b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(lVar);
                        if (hVar2 != null) {
                            if (((hVar2.f10920t.f1419s == 1 ? 1 : 2) & i9) != 0) {
                                j.f10927f.getClass();
                                i10 = i13;
                                long jNanoTime = System.nanoTime() - hVar2.f10919s;
                                long j9 = j.f10923b;
                                if (jNanoTime < j9) {
                                    j5 = j9 - jNanoTime;
                                    hVar = null;
                                    break;
                                }
                                while (true) {
                                    hVar = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(lVar, hVar2, null)) {
                                        sVar.f5715s = hVar2;
                                    } else if (atomicReferenceFieldUpdater.get(lVar) != hVar2) {
                                        i13 = i10;
                                        hVar = null;
                                    }
                                }
                            }
                        }
                        i10 = i13;
                        j5 = -2;
                        break;
                    }
                    if (j5 == -1) {
                        h hVar3 = (h) sVar.f5715s;
                        sVar.f5715s = hVar;
                        return hVar3;
                    }
                    if (j5 > 0) {
                        jMin = Math.min(jMin, j5);
                    }
                }
                j5 = -1;
                if (j5 == -1) {
                    h hVar4 = (h) sVar.f5715s;
                    sVar.f5715s = hVar;
                    return hVar4;
                }
                if (j5 > 0) {
                    jMin = Math.min(jMin, j5);
                }
            }
            i12++;
            iD = i10;
            hVar = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f10904w = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j5;
        int i9;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                b bVar = this.z;
                bVar.getClass();
                int i10 = 5;
                if (b.B.get(bVar) != 0 || this.f10902u == 5) {
                    break loop0;
                }
                h hVarA = a(this.f10906y);
                int i11 = 3;
                if (hVarA == null) {
                    this.f10906y = false;
                    if (this.f10904w == 0) {
                        Object obj = this.nextParkedWorker;
                        r rVar = b.C;
                        if (obj != rVar) {
                            A.set(this, -1);
                            while (this.nextParkedWorker != b.C) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = A;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                b bVar2 = this.z;
                                bVar2.getClass();
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = b.B;
                                if (atomicIntegerFieldUpdater2.get(bVar2) != 0 || this.f10902u == i10) {
                                    break;
                                }
                                h(i11);
                                Thread.interrupted();
                                if (this.f10903v == 0) {
                                    this.f10903v = System.nanoTime() + this.z.f10909u;
                                }
                                LockSupport.parkNanos(this.z.f10909u);
                                if (System.nanoTime() - this.f10903v >= 0) {
                                    this.f10903v = 0L;
                                    b bVar3 = this.z;
                                    synchronized (bVar3.f10913y) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(bVar3) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = b.A;
                                                if (((int) (atomicLongFieldUpdater2.get(bVar3) & 2097151)) > bVar3.f10907s && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                    int i12 = this.indexInArray;
                                                    f(0);
                                                    bVar3.f(this, i12, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(bVar3) & 2097151);
                                                    if (andDecrement != i12) {
                                                        Object objB = bVar3.f10913y.b(andDecrement);
                                                        v4.d.j(objB);
                                                        a aVar = (a) objB;
                                                        bVar3.f10913y.c(i12, aVar);
                                                        aVar.f(i12);
                                                        bVar3.f(aVar, andDecrement, i12);
                                                    }
                                                    bVar3.f10913y.c(andDecrement, null);
                                                    this.f10902u = 5;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                                i10 = 5;
                                i11 = 3;
                            }
                        } else {
                            b bVar4 = this.z;
                            bVar4.getClass();
                            if (this.nextParkedWorker == rVar) {
                                do {
                                    atomicLongFieldUpdater = b.z;
                                    j5 = atomicLongFieldUpdater.get(bVar4);
                                    i9 = this.indexInArray;
                                    this.nextParkedWorker = bVar4.f10913y.b((int) (j5 & 2097151));
                                } while (!atomicLongFieldUpdater.compareAndSet(bVar4, j5, ((j5 + 2097152) & (-2097152)) | ((long) i9)));
                            }
                        }
                    } else {
                        if (z) {
                            h(3);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f10904w);
                            this.f10904w = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    this.f10904w = 0L;
                    int i13 = hVarA.f10920t.f1419s;
                    this.f10903v = 0L;
                    if (this.f10902u == 3) {
                        this.f10902u = 2;
                    }
                    b bVar5 = this.z;
                    if (i13 != 0 && h(2) && !bVar5.k() && !bVar5.g(b.A.get(bVar5))) {
                        bVar5.k();
                    }
                    bVar5.getClass();
                    try {
                        hVarA.run();
                    } catch (Throwable th2) {
                        Thread threadCurrentThread = Thread.currentThread();
                        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                    }
                    if (i13 != 0) {
                        b.A.addAndGet(bVar5, -2097152L);
                        if (this.f10902u == 5) {
                            break;
                        }
                        this.f10902u = 4;
                        break;
                    }
                    break;
                }
            }
        }
        h(5);
    }
}
