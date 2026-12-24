package x1;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements z5.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final boolean f10561v = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Logger f10562w = Logger.getLogger(h.class.getName());

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final i8.d f10563x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Object f10564y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile Object f10565s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile d f10566t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile g f10567u;

    static {
        i8.d fVar;
        try {
            fVar = new e(AtomicReferenceFieldUpdater.newUpdater(g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(g.class, g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, g.class, "u"), AtomicReferenceFieldUpdater.newUpdater(h.class, d.class, "t"), AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "s"));
            th = null;
        } catch (Throwable th) {
            th = th;
            fVar = new f();
        }
        f10563x = fVar;
        if (th != null) {
            f10562w.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f10564y = new Object();
    }

    public static void d(h hVar) {
        g gVar;
        d dVar;
        d dVar2;
        d dVar3;
        do {
            gVar = hVar.f10567u;
        } while (!f10563x.k(hVar, gVar, g.f10558c));
        while (true) {
            dVar = null;
            if (gVar == null) {
                break;
            }
            Thread thread = gVar.f10559a;
            if (thread != null) {
                gVar.f10559a = null;
                LockSupport.unpark(thread);
            }
            gVar = gVar.f10560b;
        }
        hVar.c();
        do {
            dVar2 = hVar.f10566t;
        } while (!f10563x.i(hVar, dVar2, d.f10549d));
        while (true) {
            dVar3 = dVar;
            dVar = dVar2;
            if (dVar == null) {
                break;
            }
            dVar2 = dVar.f10552c;
            dVar.f10552c = dVar3;
        }
        while (dVar3 != null) {
            d dVar4 = dVar3.f10552c;
            e(dVar3.f10550a, dVar3.f10551b);
            dVar3 = dVar4;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e9) {
            f10562w.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e9);
        }
    }

    public static Object f(Object obj) throws ExecutionException {
        if (obj instanceof a) {
            Throwable th = ((a) obj).f10546b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof c) {
            throw new ExecutionException(((c) obj).f10548a);
        }
        if (obj == f10564y) {
            return null;
        }
        return obj;
    }

    @Override // z5.a
    public final void a(j.j jVar, d4.e eVar) {
        d dVar = this.f10566t;
        d dVar2 = d.f10549d;
        if (dVar != dVar2) {
            d dVar3 = new d(jVar, eVar);
            do {
                dVar3.f10552c = dVar;
                if (f10563x.i(this, dVar, dVar3)) {
                    return;
                } else {
                    dVar = this.f10566t;
                }
            } while (dVar != dVar2);
        }
        e(jVar, eVar);
    }

    public final void b(StringBuilder sb) {
        Object obj;
        String str = "]";
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                str = "CANCELLED";
                sb.append(str);
                return;
            } catch (RuntimeException e9) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e9.getClass());
                str = " thrown from get()]";
                sb.append(str);
                return;
            } catch (ExecutionException e10) {
                sb.append("FAILURE, cause=[");
                sb.append(e10.getCause());
                sb.append(str);
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    public void c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        a aVar;
        Object obj = this.f10565s;
        if (obj == null) {
            if (f10561v) {
                aVar = new a(new CancellationException("Future.cancel() was called."), z);
            } else {
                aVar = z ? a.f10543c : a.f10544d;
            }
            if (f10563x.j(this, obj, aVar)) {
                d(this);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f10565s;
        if ((obj2 != null) && true) {
            return f(obj2);
        }
        g gVar = this.f10567u;
        g gVar2 = g.f10558c;
        if (gVar != gVar2) {
            g gVar3 = new g();
            do {
                i8.d dVar = f10563x;
                dVar.S(gVar3, gVar);
                if (dVar.k(this, gVar, gVar3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            h(gVar3);
                            throw new InterruptedException();
                        }
                        obj = this.f10565s;
                    } while (!((obj != null) & true));
                    return f(obj);
                }
                gVar = this.f10567u;
            } while (gVar != gVar2);
        }
        return f(this.f10565s);
    }

    public final void h(g gVar) {
        gVar.f10559a = null;
        while (true) {
            g gVar2 = this.f10567u;
            if (gVar2 == g.f10558c) {
                return;
            }
            g gVar3 = null;
            while (gVar2 != null) {
                g gVar4 = gVar2.f10560b;
                if (gVar2.f10559a != null) {
                    gVar3 = gVar2;
                } else if (gVar3 != null) {
                    gVar3.f10560b = gVar4;
                    if (gVar3.f10559a == null) {
                    }
                } else if (!f10563x.k(this, gVar2, gVar4)) {
                }
                gVar2 = gVar4;
            }
            return;
        }
    }

    public boolean i(Object obj) {
        if (obj == null) {
            obj = f10564y;
        }
        if (!f10563x.j(this, null, obj)) {
            return false;
        }
        d(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f10565s instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (this.f10565s != null) & true;
    }

    public boolean j(Throwable th) {
        th.getClass();
        if (!f10563x.j(this, null, new c(th))) {
            return false;
        }
        d(this);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    public final String toString() {
        String strG;
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (!(this.f10565s instanceof a)) {
            if (isDone()) {
                b(sb);
            } else {
                try {
                    strG = g();
                } catch (RuntimeException e9) {
                    strG = "Exception thrown from implementation: " + e9.getClass();
                }
                if (strG != null && !strG.isEmpty()) {
                    sb.append("PENDING, info=[");
                    sb.append(strG);
                    sb.append("]");
                } else if (isDone()) {
                    b(sb);
                } else {
                    str = "PENDING";
                }
            }
            sb.append("]");
            return sb.toString();
        }
        str = "CANCELLED";
        sb.append(str);
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f A[EDGE_INSN: B:56:0x009f->B:36:0x006e BREAK  A[LOOP:0: B:21:0x003e->B:86:?]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:69:0x0103  */
    /* JADX WARN: Code duplicated, block: B:71:0x011a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0126  */
    /* JADX WARN: Code duplicated, block: B:78:0x0146  */
    /* JADX WARN: Code duplicated, block: B:80:0x0152  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x009f -> B:36:0x006e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.h.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }
}
