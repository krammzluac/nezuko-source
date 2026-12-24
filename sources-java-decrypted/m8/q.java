package m8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f6593a = new p(new byte[0], 0, 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f6595c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f6594b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i9 = 0; i9 < iHighestOneBit; i9++) {
            atomicReferenceArr[i9] = new AtomicReference();
        }
        f6595c = atomicReferenceArr;
    }

    public static final void a(p pVar) {
        if (pVar.f6591f != null || pVar.f6592g != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (pVar.f6589d) {
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        v4.d.l(threadCurrentThread, "Thread.currentThread()");
        AtomicReference atomicReference = f6595c[(int) (threadCurrentThread.getId() & (((long) f6594b) - 1))];
        p pVar2 = (p) atomicReference.get();
        if (pVar2 == f6593a) {
            return;
        }
        int i9 = pVar2 != null ? pVar2.f6588c : 0;
        if (i9 >= 65536) {
            return;
        }
        pVar.f6591f = pVar2;
        pVar.f6587b = 0;
        pVar.f6588c = i9 + 8192;
        while (!atomicReference.compareAndSet(pVar2, pVar)) {
            if (atomicReference.get() != pVar2) {
                pVar.f6591f = null;
                return;
            }
        }
    }

    public static final p b() {
        Thread threadCurrentThread = Thread.currentThread();
        v4.d.l(threadCurrentThread, "Thread.currentThread()");
        AtomicReference atomicReference = f6595c[(int) (threadCurrentThread.getId() & (((long) f6594b) - 1))];
        p pVar = f6593a;
        p pVar2 = (p) atomicReference.getAndSet(pVar);
        if (pVar2 == pVar) {
            return new p();
        }
        if (pVar2 == null) {
            atomicReference.set(null);
            return new p();
        }
        atomicReference.set(pVar2.f6591f);
        pVar2.f6591f = null;
        pVar2.f6588c = 0;
        return pVar2;
    }
}
