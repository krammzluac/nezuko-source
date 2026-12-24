package x1;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements z5.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final boolean f10561v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Logger f10562w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final i8.d f10563x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Object f10564y = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile Object f10565s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile d f10566t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile g f10567u;

    static {
        f10561v = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        f10562w = Logger.getLogger(h.class.getName());
        i8.d r8 = new e(AtomicReferenceFieldUpdater.newUpdater(g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(g.class, g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, g.class, "u"), AtomicReferenceFieldUpdater.newUpdater(h.class, d.class, "t"), AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "s"));     // Catch: Throwable -> L5
        th = null;
    L7:
        f10563x = r8;
        if (th == null) goto L10;
        f10562w.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
    L10:
        f10564y = new Object();
        return;
    L5:
        th = th;
        r8 = new f();
        goto L7
    }

    public static void d(h r8) {
    L2:
        g r9 = r8.f10567u;
        if (f10563x.k(r8, r9, g.f10558c) == false) goto L2;
    L4:
        d r10 = null;
        if (r9 == null) goto L10;
        Thread r11 = r9.f10559a;
        if (r11 == null) goto L9;
        r9.f10559a = null;
        LockSupport.unpark(r11);
    L9:
        r9 = r9.f10560b;
        goto L4
    L10:
        r8.c();
    L11:
        d r12 = r8.f10566t;
        if (f10563x.i(r8, r12, d.f10549d) == false) goto L11;
    L13:
        d r13 = r10;
        r10 = r12;
        if (r10 == null) goto L16;
        r12 = r10.f10552c;
        r10.f10552c = r13;
    L16:
        if (r13 == null) goto L18;
        d r14 = r13.f10552c;
        e(r13.f10550a, r13.f10551b);
        r13 = r14;
        goto L16
    }

    public static void e(Runnable r8, Executor r9) {
        r9.execute(r8);     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        f10562w.log(Level.SEVERE, "RuntimeException while executing runnable " + r8 + " with executor " + r9, e);
    }

    public static Object f(Object r8) {
        if ((r8 instanceof a) == false) goto L5;
        Throwable r9 = ((a) r8).f10546b;
        CancellationException r10 = new CancellationException("Task was cancelled.");
        r10.initCause(r9);
        throw r10;
    L5:
        if ((r8 instanceof c) == true) goto L11;
        if (r8 != f10564y) goto L14;
        return null;
    L14:
        return r8;
    L11:
        throw new ExecutionException(((c) r8).f10548a);
    }

    @Override // z5.a
    public final void a(j.j r8, d4.e r9) {
        d r10 = this.f10566t;
        d r11 = d.f10549d;
        if (r10 == r11) goto L10;
        d r12 = new d(r8, r9);
    L5:
        r12.f10552c = r10;
        if (f10563x.i(this, r10, r12) == true) goto L7;
        r10 = this.f10566t;
        if (r10 != r11) goto L5;
    L7:
        return;
    L10:
        e(r8, r9);
    }

    public final void b(StringBuilder r8) {
        String r9 = "]";
        boolean r10 = false;
    L25:
        Object r11 = get();     // Catch: Throwable -> L15 InterruptedException -> L24
    L4:
        if (r10 == false) goto L6;
        Thread.currentThread().interrupt();     // Catch: RuntimeException -> L11 ExecutionException -> L13 CancellationException -> L21
    L6:
        r8.append("SUCCESS, result=[");     // Catch: RuntimeException -> L11 ExecutionException -> L13 CancellationException -> L21
        if (r11 != this) goto L9;
        String r12 = "this future";
    L10:
        r8.append(r12);     // Catch: RuntimeException -> L11 ExecutionException -> L13 CancellationException -> L21
        r8.append("]");     // Catch: RuntimeException -> L11 ExecutionException -> L13 CancellationException -> L21
        return;
    L9:
        r12 = String.valueOf(r11);     // Catch: RuntimeException -> L11 ExecutionException -> L13 CancellationException -> L21
    L24:
        r10 = true;
    L15:
        th = move-exception;
        if (r10 == false) goto L18;
        Thread.currentThread().interrupt();     // Catch: RuntimeException -> L11 ExecutionException -> L13 CancellationException -> L21
    L18:
        throw th;     // Catch: RuntimeException -> L11 ExecutionException -> L13 CancellationException -> L21
    L21:
        r9 = "CANCELLED";
    L20:
        r8.append(r9);
        return;
    L11:
        e = move-exception;
        r8.append("UNKNOWN, cause=[");
        r8.append(e.getClass());
        r9 = " thrown from get()]";
    L13:
        e = move-exception;
        r8.append("FAILURE, cause=[");
        r8.append(e.getCause());
        goto L20
    }

    public void c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r8) {
        Object r9 = this.f10565s;
        if (r9 != null) goto L5;
        boolean r10 = true;
    L6:
        if (r10 == true) goto L8;
    L16:
        return false;
    L8:
        if (f10561v == false) goto L10;
        a r11 = new a(new CancellationException("Future.cancel() was called."), r8);
    L14:
        if (f10563x.j(this, r9, r11) == false) goto L16;
        d(this);
        return true;
    L10:
        if (r8 == false) goto L12;
        r11 = a.f10543c;
        goto L14
    L12:
        r11 = a.f10544d;
        goto L14
    L5:
        r10 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if ((this instanceof ScheduledFuture) == true) goto L5;
        return null;
    L5:
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        if (Thread.interrupted() == true) goto L34;
        Object r8 = this.f10565s;
        if (r8 == null) goto L7;
        boolean r9 = true;
    L9:
        if ((r9 & true) == true) goto L11;
        g r10 = this.f10567u;
        g r11 = g.f10558c;
        if (r10 == r11) goto L32;
        g r12 = new g();
    L15:
        i8.d r13 = f10563x;
        r13.S(r12, r10);
        if (r13.k(this, r10, r12) == true) goto L17;
        r10 = this.f10567u;
        if (r10 != r11) goto L15;
    L17:
        LockSupport.park(this);
        if (Thread.interrupted() == true) goto L27;
        Object r14 = this.f10565s;
        if (r14 == null) goto L22;
        boolean r15 = true;
    L24:
        if ((r15 & true) == false) goto L17;
        return f(r14);
    L22:
        r15 = false;
        goto L24
    L27:
        h(r12);
        throw new InterruptedException();
    L32:
        return f(this.f10565s);
    L11:
        return f(r8);
    L7:
        r9 = false;
        goto L9
    L34:
        throw new InterruptedException();
    }

    public final void h(g r8) {
        r8.f10559a = null;
    L3:
        g r9 = this.f10567u;
        if (r9 == g.f10558c) goto L5;
        g r10 = null;
    L7:
        if (r9 == null) goto L19;
        g r11 = r9.f10560b;
        if (r9.f10559a == null) goto L11;
        r10 = r9;
    L18:
        r9 = r11;
        goto L7
    L11:
        if (r10 == null) goto L16;
        r10.f10560b = r11;
        if (r10.f10559a != null) goto L18;
    L16:
        if (f10563x.k(this, r9, r11) == true) goto L18;
    L19:
        return;
    }

    public boolean i(Object r8) {
        if (r8 != null) goto L5;
        r8 = f10564y;
    L5:
        if (f10563x.j(this, null, r8) == false) goto L8;
        d(this);
        return true;
    L8:
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f10565s instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        if (this.f10565s == null) goto L5;
        boolean r8 = true;
    L7:
        return r8 & true;
    L5:
        r8 = false;
        goto L7
    }

    public boolean j(Throwable r8) {
        r8.getClass();
        c r9 = new c(r8);
        if (f10563x.j(this, null, r9) == false) goto L6;
        d(this);
        return true;
    L6:
        return false;
    }

    public final String toString() {
        StringBuilder r8 = new StringBuilder();
        r8.append(super.toString());
        r8.append("[status=");
        if ((this.f10565s instanceof a) == false) goto L7;
        String r9 = "CANCELLED";
    L5:
        r8.append(r9);
    L21:
        r8.append("]");
        return r8.toString();
    L7:
        if (isDone() == false) goto L23;
    L8:
        b(r8);
        goto L21
    L23:
        String r10 = g();     // Catch: RuntimeException -> L11
    L13:
        if (r10 == null) goto L18;
        if (r10.isEmpty() == true) goto L18;
        r8.append("PENDING, info=[");
        r8.append(r10);
        r8.append("]");
    L18:
        if (isDone() == true) goto L8;
        r9 = "PENDING";
    L11:
        e = move-exception;
        r10 = "Exception thrown from implementation: " + e.getClass();
        goto L13
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x009f -> B:36:0x006e). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    public final Object get(long r20, TimeUnit r22) {
        long r8 = r22.toNanos(r20);
        if (Thread.interrupted() == true) goto L83;
        Object r9 = this.f10565s;
        if (r9 == null) goto L7;
        boolean r10 = true;
    L9:
        if ((r10 & true) == false) goto L13;
        return f(r9);
    L13:
        if (r8 <= 0) goto L15;
        long r11 = System.nanoTime() + r8;
    L17:
        if (r8 < 1000) goto L43;
        g r12 = this.f10567u;
        g r15 = g.f10558c;
        if (r12 == r15) goto L42;
        g r13 = new g();
    L21:
        i8.d r14 = f10563x;
        r14.S(r13, r12);
        if (r14.k(this, r12, r13) == true) goto L23;
        r12 = this.f10567u;
        if (r12 != r15) goto L21;
    L23:
        LockSupport.parkNanos(this, r8);
        if (Thread.interrupted() == true) goto L37;
        Object r16 = this.f10565s;
        if (r16 == null) goto L28;
        boolean r17 = true;
    L30:
        if ((r17 & true) == true) goto L32;
        r8 = r11 - System.nanoTime();
        if (r8 >= 1000) goto L23;
        h(r13);
    L36:
        long r18 = 0;
    L45:
        if (r8 <= r18) goto L59;
        Object r19 = this.f10565s;
        if (r19 == null) goto L49;
        boolean r21 = true;
    L51:
        if ((r21 & true) == false) goto L55;
        return f(r19);
    L55:
        if (Thread.interrupted() == true) goto L58;
        r8 = r11 - System.nanoTime();
        goto L36
    L58:
        throw new InterruptedException();
    L49:
        r21 = false;
        goto L51
    L59:
        String r23 = toString();
        String r24 = r22.toString();
        Locale r25 = Locale.ROOT;
        String r26 = r24.toLowerCase(r25);
        String r27 = "Waited " + r20 + " " + r22.toString().toLowerCase(r25);
        if ((r8 + 1000) >= 0) goto L77;
        String r28 = a2.a.n(r27, " (plus ");
        long r29 = -r8;
        long r30 = r22.convert(r29, TimeUnit.NANOSECONDS);
        long r31 = r29 - r22.toNanos(r30);
        if (r30 != 0) goto L64;
    L67:
        boolean r110 = true;
    L68:
        if (r30 <= 0) goto L73;
        String r32 = r28 + r30 + " " + r26;
        if (r110 == false) goto L72;
        r32 = a2.a.n(r32, ",");
    L72:
        r28 = a2.a.n(r32, " ");
    L73:
        if (r110 == false) goto L75;
        r28 = r28 + r31 + " nanoseconds ";
    L75:
        r27 = a2.a.n(r28, "delay)");
        goto L77
    L64:
        if (r31 > 1000) goto L67;
        r110 = false;
    L77:
        if (isDone() == false) goto L81;
        throw new TimeoutException(a2.a.n(r27, " but future completed as timeout expired"));
    L81:
        throw new TimeoutException(r27 + " for " + r23);
    L32:
        return f(r16);
    L28:
        r17 = false;
        goto L30
    L37:
        h(r13);
        throw new InterruptedException();
    L42:
        return f(this.f10565s);
    L43:
        r18 = 0;
        goto L45
    L15:
        r11 = 0;
        goto L17
    L7:
        r10 = false;
        goto L9
    L83:
        throw new InterruptedException();
    }
}
