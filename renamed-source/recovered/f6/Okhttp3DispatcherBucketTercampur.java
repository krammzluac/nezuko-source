// [reconstructed] Original obfuscated name: f6.b
// [reconstructed] Recovered name: recovered.f6.Okhttp3DispatcherBucketTercampur (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `Dispatcher`, `Call wasn't in-flight!`, `readyAsyncCalls.iterator()`, `executor rejected`; field client `f482s`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.f6;

import java.io.InterruptedIOException;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class Okhttp3DispatcherBucketTercampur {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractCollection f4367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractCollection f4368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f4369f;

    public Okhttp3DispatcherBucketTercampur() {
        this.f4364a = 64;
        this.f4365b = 5;
        this.f4367d = new ArrayDeque();
        this.f4368e = new ArrayDeque();
        this.f4369f = new ArrayDeque();
    }

    public final void a(l lVar) {
        if (!(!((Set) this.f4366c).contains(lVar.f4393a))) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        ((Set) this.f4367d).add(lVar);
    }

    public final c Okhttp3DispatcherBucketTercampur() {
        if (((f) this.f4369f) != null) {
            return new c(null, new HashSet((Set) this.f4366c), new HashSet((Set) this.f4367d), this.f4364a, this.f4365b, (f) this.f4369f, (Set) this.f4368e);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public final synchronized ExecutorService c() {
        ExecutorService executorService;
        try {
            if (((ExecutorService) this.f4366c) == null) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                SynchronousQueue synchronousQueue = new SynchronousQueue();
                String str = b8.c.f2352g + " Dispatcher";
                recovered.v4.DiDalamnyaXLong.m(str, "name");
                this.f4366c = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new b8.b(str, false));
            }
            executorService = (ExecutorService) this.f4366c;
            recovered.v4.DiDalamnyaXLong.j(executorService);
        } catch (Throwable th) {
            throw th;
        }
        return executorService;
    }

    public final okhttp3.internal.connection.RealCall_AsyncCall d(String str) {
        for (okhttp3.internal.connection.RealCall_AsyncCall fVar : (ArrayDeque) this.f4368e) {
            if (recovered.v4.DiDalamnyaXLong.c(((okhttp3.HttpUrl) fVar.f4249u.I.f5544c).f473e, str)) {
                return fVar;
            }
        }
        for (okhttp3.internal.connection.RealCall_AsyncCall fVar2 : (ArrayDeque) this.f4367d) {
            if (recovered.v4.DiDalamnyaXLong.c(((okhttp3.HttpUrl) fVar2.f4249u.I.f5544c).f473e, str)) {
                return fVar2;
            }
        }
        return null;
    }

    public final void e(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        g();
    }

    public final void f(okhttp3.internal.connection.RealCall_AsyncCall fVar) {
        recovered.v4.DiDalamnyaXLong.m(fVar, "call");
        fVar.f4247s.decrementAndGet();
        e((ArrayDeque) this.f4368e, fVar);
    }

    public final void g() {
        byte[] bArr = b8.c.f2346a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.f4367d).iterator();
                recovered.v4.DiDalamnyaXLong.l(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    okhttp3.internal.connection.RealCall_AsyncCall fVar = (okhttp3.internal.connection.RealCall_AsyncCall) it.next();
                    if (((ArrayDeque) this.f4368e).size() >= this.f4364a) {
                        break;
                    }
                    if (fVar.f4247s.get() < this.f4365b) {
                        it.remove();
                        fVar.f4247s.incrementAndGet();
                        arrayList.add(fVar);
                        ((ArrayDeque) this.f4368e).add(fVar);
                    }
                }
                h();
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            okhttp3.internal.connection.RealCall_AsyncCall fVar2 = (okhttp3.internal.connection.RealCall_AsyncCall) arrayList.get(i9);
            ExecutorService executorServiceC = c();
            fVar2.getClass();
            okhttp3.internal.connection.RealCall iVar = fVar2.f4249u;
            b bVar = iVar.H.f482s;
            byte[] bArr2 = b8.c.f2346a;
            try {
                try {
                    executorServiceC.execute(fVar2);
                } catch (RejectedExecutionException e9) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e9);
                    iVar.h(interruptedIOException);
                    ((com.nezukosamp.recovered.UpdateCheckCallback) fVar2.f4248t).a();
                    iVar.H.f482s.f(fVar2);
                }
            } catch (Throwable th2) {
                iVar.H.f482s.f(fVar2);
                throw th2;
            }
        }
    }

    public final synchronized int h() {
        return ((ArrayDeque) this.f4368e).size() + ((ArrayDeque) this.f4369f).size();
    }

    public Okhttp3DispatcherBucketTercampur(t tVar, t[] tVarArr) {
        this.f4366c = new HashSet();
        this.f4367d = new HashSet();
        this.f4364a = 0;
        this.f4365b = 0;
        this.f4368e = new HashSet();
        ((Set) this.f4366c).add(tVar);
        for (t tVar2 : tVarArr) {
            if (tVar2 == null) {
                throw new NullPointerException("Null interface");
            }
        }
        Collections.addAll((Set) this.f4366c, tVarArr);
    }

    public Okhttp3DispatcherBucketTercampur(Class cls, Class[] clsArr) {
        this.f4366c = new HashSet();
        this.f4367d = new HashSet();
        this.f4364a = 0;
        this.f4365b = 0;
        this.f4368e = new HashSet();
        ((Set) this.f4366c).add(t.a(cls));
        for (Class cls2 : clsArr) {
            if (cls2 == null) {
                throw new NullPointerException("Null interface");
            }
            ((Set) this.f4366c).add(t.a(cls2));
        }
    }
}
