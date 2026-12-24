package y7;

import androidx.emoji2.text.r;
import androidx.fragment.app.n0;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import s7.z;
import x7.t;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Executor, Closeable {
    private volatile int _isTerminated;
    private volatile long controlState;
    private volatile long parkedWorkersStack;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f10907s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f10908t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f10909u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f10910v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final e f10911w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final e f10912x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final t f10913y;
    public static final AtomicLongFieldUpdater z = AtomicLongFieldUpdater.newUpdater(b.class, "parkedWorkersStack");
    public static final AtomicLongFieldUpdater A = AtomicLongFieldUpdater.newUpdater(b.class, "controlState");
    public static final AtomicIntegerFieldUpdater B = AtomicIntegerFieldUpdater.newUpdater(b.class, "_isTerminated");
    public static final r C = new r(1, "NOT_IN_STACK");

    public b(int i9, int i10, long j5, String str) {
        this.f10907s = i9;
        this.f10908t = i10;
        this.f10909u = j5;
        this.f10910v = str;
        if (i9 < 1) {
            throw new IllegalArgumentException(a2.a.l("Core pool size ", i9, " should be at least 1").toString());
        }
        if (i10 < i9) {
            throw new IllegalArgumentException(a2.a.m("Max pool size ", i10, " should be greater than or equals to core pool size ", i9).toString());
        }
        if (i10 > 2097150) {
            throw new IllegalArgumentException(a2.a.l("Max pool size ", i10, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j5 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j5 + " must be positive").toString());
        }
        this.f10911w = new e();
        this.f10912x = new e();
        this.f10913y = new t((i9 + 1) * 2);
        this.controlState = ((long) i9) << 42;
        this._isTerminated = 0;
    }

    public static /* synthetic */ void e(b bVar, Runnable runnable, boolean z8, int i9) {
        n0 n0Var = (i9 & 2) != 0 ? j.f10928g : null;
        if ((i9 & 4) != 0) {
            z8 = false;
        }
        bVar.b(runnable, n0Var, z8);
    }

    public final int a() {
        synchronized (this.f10913y) {
            try {
                if (B.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = A;
                long j5 = atomicLongFieldUpdater.get(this);
                int i9 = (int) (j5 & 2097151);
                int i10 = i9 - ((int) ((j5 & 4398044413952L) >> 21));
                if (i10 < 0) {
                    i10 = 0;
                }
                if (i10 >= this.f10907s) {
                    return 0;
                }
                if (i9 >= this.f10908t) {
                    return 0;
                }
                int i11 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.f10913y.b(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                a aVar = new a(this, i11);
                this.f10913y.c(i11, aVar);
                if (i11 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i12 = i10 + 1;
                aVar.start();
                return i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, n0 n0Var, boolean z8) {
        h iVar;
        int i9;
        j.f10927f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof h) {
            iVar = (h) runnable;
            iVar.f10919s = jNanoTime;
            iVar.f10920t = n0Var;
        } else {
            iVar = new i(runnable, jNanoTime, n0Var);
        }
        boolean z9 = false;
        boolean z10 = iVar.f10920t.f1419s == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = A;
        long jAddAndGet = z10 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
        if (aVar == null || !v4.d.c(aVar.z, this)) {
            aVar = null;
        }
        if (aVar != null && (i9 = aVar.f10902u) != 5 && (iVar.f10920t.f1419s != 0 || i9 != 2)) {
            aVar.f10906y = true;
            l lVar = aVar.f10900s;
            if (z8) {
                iVar = lVar.a(iVar);
            } else {
                lVar.getClass();
                h hVar = (h) l.f10931b.getAndSet(lVar, iVar);
                iVar = hVar == null ? null : lVar.a(hVar);
            }
        }
        if (iVar != null) {
            if (!(iVar.f10920t.f1419s == 1 ? this.f10912x : this.f10911w).a(iVar)) {
                throw new RejectedExecutionException(a2.a.q(new StringBuilder(), this.f10910v, " was terminated"));
            }
        }
        if (z8 && aVar != null) {
            z9 = true;
        }
        if (z10) {
            if (z9 || k() || g(jAddAndGet)) {
                return;
            }
            k();
            return;
        }
        if (z9 || k() || g(atomicLongFieldUpdater.get(this))) {
            return;
        }
        k();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i9;
        h hVarA;
        if (B.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
            if (aVar == null || !v4.d.c(aVar.z, this)) {
                aVar = null;
            }
            synchronized (this.f10913y) {
                i9 = (int) (A.get(this) & 2097151);
            }
            if (1 <= i9) {
                int i10 = 1;
                while (true) {
                    Object objB = this.f10913y.b(i10);
                    v4.d.j(objB);
                    a aVar2 = (a) objB;
                    if (aVar2 != aVar) {
                        while (aVar2.isAlive()) {
                            LockSupport.unpark(aVar2);
                            aVar2.join(10000L);
                        }
                        l lVar = aVar2.f10900s;
                        e eVar = this.f10912x;
                        lVar.getClass();
                        h hVar = (h) l.f10931b.getAndSet(lVar, null);
                        if (hVar != null) {
                            eVar.a(hVar);
                        }
                        while (true) {
                            h hVarB = lVar.b();
                            if (hVarB == null) {
                                break;
                            } else {
                                eVar.a(hVarB);
                            }
                        }
                    }
                    if (i10 == i9) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.f10912x.b();
            this.f10911w.b();
            while (true) {
                if (aVar != null) {
                    hVarA = aVar.a(true);
                    if (hVarA == null) {
                        hVarA = (h) this.f10911w.d();
                        if (hVarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    hVarA = (h) this.f10911w.d();
                    if (hVarA == null && (hVarA = (h) this.f10912x.d()) == null) {
                        break;
                    }
                }
                try {
                    hVarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (aVar != null) {
                aVar.h(5);
            }
            z.set(this, 0L);
            A.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        e(this, runnable, false, 6);
    }

    public final void f(a aVar, int i9, int i10) {
        while (true) {
            long j5 = z.get(this);
            int iB = (int) (2097151 & j5);
            long j9 = (2097152 + j5) & (-2097152);
            if (iB == i9) {
                if (i10 == 0) {
                    Object objC = aVar.c();
                    while (true) {
                        if (objC == C) {
                            iB = -1;
                            break;
                        }
                        if (objC == null) {
                            iB = 0;
                            break;
                        }
                        a aVar2 = (a) objC;
                        iB = aVar2.b();
                        if (iB != 0) {
                            break;
                        } else {
                            objC = aVar2.c();
                        }
                    }
                } else {
                    iB = i10;
                }
            }
            if (iB >= 0 && z.compareAndSet(this, j5, j9 | ((long) iB))) {
                return;
            }
        }
    }

    public final boolean g(long j5) {
        int i9 = ((int) (2097151 & j5)) - ((int) ((j5 & 4398044413952L) >> 21));
        if (i9 < 0) {
            i9 = 0;
        }
        int i10 = this.f10907s;
        if (i9 < i10) {
            int iA = a();
            if (iA == 1 && i10 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean k() {
        r rVar;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = z;
            long j5 = atomicLongFieldUpdater.get(this);
            a aVar = (a) this.f10913y.b((int) (2097151 & j5));
            if (aVar == null) {
                aVar = null;
            } else {
                long j9 = (2097152 + j5) & (-2097152);
                Object objC = aVar.c();
                while (true) {
                    rVar = C;
                    if (objC == rVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    a aVar2 = (a) objC;
                    iB = aVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = aVar2.c();
                }
                if (iB >= 0 && atomicLongFieldUpdater.compareAndSet(this, j5, j9 | ((long) iB))) {
                    aVar.g(rVar);
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.A.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    public final String toString() {
        StringBuilder sb;
        char c9;
        ArrayList arrayList = new ArrayList();
        t tVar = this.f10913y;
        int iA = tVar.a();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 1; i14 < iA; i14++) {
            a aVar = (a) tVar.b(i14);
            if (aVar != null) {
                l lVar = aVar.f10900s;
                lVar.getClass();
                int i15 = l.f10931b.get(lVar) != null ? (l.f10932c.get(lVar) - l.f10933d.get(lVar)) + 1 : l.f10932c.get(lVar) - l.f10933d.get(lVar);
                int iE = q.i.e(aVar.f10902u);
                if (iE == 0) {
                    i9++;
                    sb = new StringBuilder();
                    sb.append(i15);
                    c9 = 'c';
                } else if (iE == 1) {
                    i10++;
                    sb = new StringBuilder();
                    sb.append(i15);
                    c9 = 'b';
                } else if (iE == 2) {
                    i11++;
                } else if (iE == 3) {
                    i12++;
                    if (i15 > 0) {
                        sb = new StringBuilder();
                        sb.append(i15);
                        c9 = 'd';
                    }
                } else if (iE == 4) {
                    i13++;
                }
                sb.append(c9);
                arrayList.add(sb.toString());
            }
        }
        long j5 = A.get(this);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f10910v);
        sb2.append('@');
        sb2.append(z.B(this));
        sb2.append("[Pool Size {core = ");
        int i16 = this.f10907s;
        sb2.append(i16);
        sb2.append(", max = ");
        sb2.append(this.f10908t);
        sb2.append("}, Worker States {CPU = ");
        sb2.append(i9);
        sb2.append(", blocking = ");
        sb2.append(i10);
        sb2.append(", parked = ");
        sb2.append(i11);
        sb2.append(", dormant = ");
        sb2.append(i12);
        sb2.append(", terminated = ");
        sb2.append(i13);
        sb2.append("}, running workers queues = ");
        sb2.append(arrayList);
        sb2.append(", global CPU queue size = ");
        sb2.append(this.f10911w.c());
        sb2.append(", global blocking queue size = ");
        sb2.append(this.f10912x.c());
        sb2.append(", Control State {created workers= ");
        sb2.append((int) (2097151 & j5));
        sb2.append(", blocking tasks = ");
        sb2.append((int) ((4398044413952L & j5) >> 21));
        sb2.append(", CPUs acquired = ");
        sb2.append(i16 - ((int) ((j5 & 9223367638808264704L) >> 42)));
        sb2.append("}]");
        return sb2.toString();
    }
}
