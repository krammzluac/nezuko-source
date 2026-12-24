package s7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0 extends p0 implements e0 {
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f8646y = AtomicReferenceFieldUpdater.newUpdater(o0.class, Object.class, "_queue");
    public static final AtomicReferenceFieldUpdater z = AtomicReferenceFieldUpdater.newUpdater(o0.class, Object.class, "_delayed");
    public static final AtomicIntegerFieldUpdater A = AtomicIntegerFieldUpdater.newUpdater(o0.class, "_isCompleted");

    @Override // s7.u
    public final void I(c7.j jVar, Runnable runnable) {
        S(runnable);
    }

    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    @Override // s7.p0
    public final long P() {
        n0 n0Var;
        m0 m0VarB;
        m0 m0VarD;
        if (Q()) {
            return 0L;
        }
        n0 n0Var2 = (n0) z.get(this);
        Runnable runnable = null;
        if (n0Var2 != null && x7.z.f10684b.get(n0Var2) != 0) {
            long jNanoTime = System.nanoTime();
            do {
                synchronized (n0Var2) {
                    m0[] m0VarArr = n0Var2.f10685a;
                    m0 m0Var = m0VarArr != null ? m0VarArr[0] : null;
                    if (m0Var == null) {
                        m0VarD = null;
                    } else {
                        m0VarD = (jNanoTime - m0Var.f8638s < 0 || !T(m0Var)) ? null : n0Var2.d(0);
                    }
                }
            } while (m0VarD != null);
        }
        loop1: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8646y;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                break;
            }
            if (obj instanceof x7.o) {
                x7.o oVar = (x7.o) obj;
                Object objD = oVar.d();
                if (objD != x7.o.f10668g) {
                    runnable = (Runnable) objD;
                    break;
                }
                x7.o oVarC = oVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else {
                if (obj == z.f8680c) {
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        runnable = (Runnable) obj;
                        break loop1;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        z6.j jVar = this.f8652w;
        long jNanoTime2 = Long.MAX_VALUE;
        if (((jVar == null || jVar.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = f8646y.get(this);
        if (obj2 == null) {
            n0Var = (n0) z.get(this);
            if (n0Var != null && (m0VarB = n0Var.b()) != null) {
                jNanoTime2 = m0VarB.f8638s - System.nanoTime();
                if (jNanoTime2 < 0) {
                    return 0L;
                }
            }
        } else if (obj2 instanceof x7.o) {
            long j5 = x7.o.f10667f.get((x7.o) obj2);
            if (((int) (1073741823 & j5)) != ((int) ((j5 & 1152921503533105152L) >> 30))) {
                return 0L;
            }
            n0Var = (n0) z.get(this);
            if (n0Var != null) {
                jNanoTime2 = m0VarB.f8638s - System.nanoTime();
                if (jNanoTime2 < 0) {
                    return 0L;
                }
            }
        } else if (obj2 != z.f8680c) {
            return 0L;
        }
        return jNanoTime2;
    }

    public void S(Runnable runnable) {
        if (!T(runnable)) {
            a0.B.S(runnable);
            return;
        }
        Thread threadM = M();
        if (Thread.currentThread() != threadM) {
            LockSupport.unpark(threadM);
        }
    }

    public final boolean T(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8646y;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (A.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof x7.o)) {
                if (obj == z.f8680c) {
                    return false;
                }
                x7.o oVar = new x7.o(8, true);
                oVar.a((Runnable) obj);
                oVar.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            x7.o oVar2 = (x7.o) obj;
            int iA = oVar2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                x7.o oVarC = oVar2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final boolean U() {
        z6.j jVar = this.f8652w;
        if (!(jVar != null ? jVar.isEmpty() : true)) {
            return false;
        }
        n0 n0Var = (n0) z.get(this);
        if (n0Var != null && x7.z.f10684b.get(n0Var) != 0) {
            return false;
        }
        Object obj = f8646y.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof x7.o) {
            long j5 = x7.o.f10667f.get((x7.o) obj);
            if (((int) (1073741823 & j5)) == ((int) ((j5 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == z.f8680c) {
            return true;
        }
        return false;
    }

    public final void V(long j5, m0 m0Var) {
        int iD;
        Thread threadM;
        boolean z8 = A.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = z;
        if (z8) {
            iD = 1;
        } else {
            n0 n0Var = (n0) atomicReferenceFieldUpdater.get(this);
            if (n0Var == null) {
                n0 n0Var2 = new n0();
                n0Var2.f8640c = j5;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, n0Var2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                v4.d.j(obj);
                n0Var = (n0) obj;
            }
            iD = m0Var.d(j5, n0Var, this);
        }
        if (iD != 0) {
            if (iD == 1) {
                R(j5, m0Var);
                return;
            } else {
                if (iD != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
        }
        n0 n0Var3 = (n0) atomicReferenceFieldUpdater.get(this);
        if ((n0Var3 != null ? n0Var3.b() : null) != m0Var || Thread.currentThread() == (threadM = M())) {
            return;
        }
        LockSupport.unpark(threadM);
    }

    @Override // s7.e0
    public final void k(long j5, h hVar) {
        long j9 = 0;
        if (j5 > 0) {
            j9 = j5 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j5;
        }
        if (j9 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            l0 l0Var = new l0(this, j9 + jNanoTime, hVar);
            V(jNanoTime, l0Var);
            hVar.n(new e(1, l0Var));
        }
    }

    @Override // s7.p0
    public void shutdown() {
        m0 m0VarD;
        ThreadLocal threadLocal = q1.f8655a;
        q1.f8655a.set(null);
        A.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8646y;
            Object obj = atomicReferenceFieldUpdater.get(this);
            androidx.emoji2.text.r rVar = z.f8680c;
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, rVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof x7.o) {
                ((x7.o) obj).b();
                break;
            } else {
                if (obj == rVar) {
                    break;
                }
                x7.o oVar = new x7.o(8, true);
                oVar.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (P() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            n0 n0Var = (n0) z.get(this);
            if (n0Var == null) {
                return;
            }
            synchronized (n0Var) {
                m0VarD = x7.z.f10684b.get(n0Var) > 0 ? n0Var.d(0) : null;
            }
            if (m0VarD == null) {
                return;
            } else {
                R(jNanoTime, m0VarD);
            }
        }
    }
}
