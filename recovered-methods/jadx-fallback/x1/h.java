package x1;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements z5.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final boolean f10561v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final java.util.logging.Logger f10562w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final i8.d f10563x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final java.lang.Object f10564y = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile java.lang.Object f10565s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile x1.d f10566t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile x1.g f10567u;

    static {
            java.lang.Class<x1.g> r0 = x1.g.class
            java.lang.String r1 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r2 = "false"
            java.lang.String r1 = java.lang.System.getProperty(r1, r2)
            boolean r1 = java.lang.Boolean.parseBoolean(r1)
            x1.h.f10561v = r1
            java.lang.Class<x1.h> r1 = x1.h.class
            java.lang.String r2 = r1.getName()
            java.util.logging.Logger r2 = java.util.logging.Logger.getLogger(r2)
            x1.h.f10562w = r2
            x1.e r2 = new x1.e     // Catch: java.lang.Throwable -> L48
            java.lang.Class<java.lang.Thread> r3 = java.lang.Thread.class
            java.lang.String r4 = "a"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r0, r3, r4)     // Catch: java.lang.Throwable -> L48
            java.lang.String r3 = "b"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r0, r0, r3)     // Catch: java.lang.Throwable -> L48
            java.lang.String r3 = "u"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r3)     // Catch: java.lang.Throwable -> L48
            java.lang.Class<x1.d> r0 = x1.d.class
            java.lang.String r3 = "t"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r3)     // Catch: java.lang.Throwable -> L48
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r3 = "s"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r3)     // Catch: java.lang.Throwable -> L48
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L48
            r0 = 0
            goto L4e
        L48:
            r0 = move-exception
            x1.f r2 = new x1.f
            r2.<init>()
        L4e:
            x1.h.f10563x = r2
            if (r0 == 0) goto L5b
            java.util.logging.Logger r1 = x1.h.f10562w
            java.util.logging.Level r2 = java.util.logging.Level.SEVERE
            java.lang.String r3 = "SafeAtomicHelper is broken!"
            r1.log(r2, r3, r0)
        L5b:
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            x1.h.f10564y = r0
            return
    }

    public static void d(x1.h r4) {
        L0:
            x1.g r0 = r4.f10567u
            i8.d r1 = x1.h.f10563x
            x1.g r2 = x1.g.f10558c
            boolean r1 = r1.k(r4, r0, r2)
            if (r1 == 0) goto L0
        Lc:
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.Thread r2 = r0.f10559a
            if (r2 == 0) goto L18
            r0.f10559a = r1
            java.util.concurrent.locks.LockSupport.unpark(r2)
        L18:
            x1.g r0 = r0.f10560b
            goto Lc
        L1b:
            r4.c()
        L1e:
            x1.d r0 = r4.f10566t
            i8.d r2 = x1.h.f10563x
            x1.d r3 = x1.d.f10549d
            boolean r2 = r2.i(r4, r0, r3)
            if (r2 == 0) goto L1e
        L2a:
            r4 = r1
            r1 = r0
            if (r1 == 0) goto L33
            x1.d r0 = r1.f10552c
            r1.f10552c = r4
            goto L2a
        L33:
            if (r4 == 0) goto L40
            x1.d r0 = r4.f10552c
            java.lang.Runnable r1 = r4.f10550a
            java.util.concurrent.Executor r4 = r4.f10551b
            e(r1, r4)
            r4 = r0
            goto L33
        L40:
            return
    }

    public static void e(java.lang.Runnable r4, java.util.concurrent.Executor r5) {
            r5.execute(r4)     // Catch: java.lang.RuntimeException -> L4
            goto L22
        L4:
            r0 = move-exception
            java.util.logging.Level r1 = java.util.logging.Level.SEVERE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "RuntimeException while executing runnable "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r4 = " with executor "
            r2.append(r4)
            r2.append(r5)
            java.lang.String r4 = r2.toString()
            java.util.logging.Logger r5 = x1.h.f10562w
            r5.log(r1, r4, r0)
        L22:
            return
    }

    public static java.lang.Object f(java.lang.Object r2) {
            boolean r0 = r2 instanceof x1.a
            if (r0 != 0) goto L18
            boolean r0 = r2 instanceof x1.c
            if (r0 != 0) goto Le
            java.lang.Object r0 = x1.h.f10564y
            if (r2 != r0) goto Ld
            r2 = 0
        Ld:
            return r2
        Le:
            java.util.concurrent.ExecutionException r0 = new java.util.concurrent.ExecutionException
            x1.c r2 = (x1.c) r2
            java.lang.Throwable r2 = r2.f10548a
            r0.<init>(r2)
            throw r0
        L18:
            x1.a r2 = (x1.a) r2
            java.lang.Throwable r2 = r2.f10546b
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Task was cancelled."
            r0.<init>(r1)
            r0.initCause(r2)
            throw r0
    }

    @Override // z5.a
    public final void a(j.j r5, d4.e r6) {
            r4 = this;
            x1.d r0 = r4.f10566t
            x1.d r1 = x1.d.f10549d
            if (r0 == r1) goto L1a
            x1.d r2 = new x1.d
            r2.<init>(r5, r6)
        Lb:
            r2.f10552c = r0
            i8.d r3 = x1.h.f10563x
            boolean r0 = r3.i(r4, r0, r2)
            if (r0 == 0) goto L16
            return
        L16:
            x1.d r0 = r4.f10566t
            if (r0 != r1) goto Lb
        L1a:
            e(r5, r6)
            return
    }

    public final void b(java.lang.StringBuilder r4) {
            r3 = this;
            java.lang.String r0 = "]"
            r1 = 0
        L3:
            java.lang.Object r2 = r3.get()     // Catch: java.lang.Throwable -> L29 java.lang.InterruptedException -> L57
            if (r1 == 0) goto L10
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.RuntimeException -> L25 java.util.concurrent.ExecutionException -> L27 java.util.concurrent.CancellationException -> L46
            r1.interrupt()     // Catch: java.lang.RuntimeException -> L25 java.util.concurrent.ExecutionException -> L27 java.util.concurrent.CancellationException -> L46
        L10:
            java.lang.String r1 = "SUCCESS, result=["
            r4.append(r1)     // Catch: java.lang.RuntimeException -> L25 java.util.concurrent.ExecutionException -> L27 java.util.concurrent.CancellationException -> L46
            if (r2 != r3) goto L1a
            java.lang.String r1 = "this future"
            goto L1e
        L1a:
            java.lang.String r1 = java.lang.String.valueOf(r2)     // Catch: java.lang.RuntimeException -> L25 java.util.concurrent.ExecutionException -> L27 java.util.concurrent.CancellationException -> L46
        L1e:
            r4.append(r1)     // Catch: java.lang.RuntimeException -> L25 java.util.concurrent.ExecutionException -> L27 java.util.concurrent.CancellationException -> L46
            r4.append(r0)     // Catch: java.lang.RuntimeException -> L25 java.util.concurrent.ExecutionException -> L27 java.util.concurrent.CancellationException -> L46
            goto L56
        L25:
            r0 = move-exception
            goto L34
        L27:
            r1 = move-exception
            goto L49
        L29:
            r2 = move-exception
            if (r1 == 0) goto L33
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.RuntimeException -> L25 java.util.concurrent.ExecutionException -> L27 java.util.concurrent.CancellationException -> L46
            r1.interrupt()     // Catch: java.lang.RuntimeException -> L25 java.util.concurrent.ExecutionException -> L27 java.util.concurrent.CancellationException -> L46
        L33:
            throw r2     // Catch: java.lang.RuntimeException -> L25 java.util.concurrent.ExecutionException -> L27 java.util.concurrent.CancellationException -> L46
        L34:
            java.lang.String r1 = "UNKNOWN, cause=["
            r4.append(r1)
            java.lang.Class r0 = r0.getClass()
            r4.append(r0)
            java.lang.String r0 = " thrown from get()]"
        L42:
            r4.append(r0)
            goto L56
        L46:
            java.lang.String r0 = "CANCELLED"
            goto L42
        L49:
            java.lang.String r2 = "FAILURE, cause=["
            r4.append(r2)
            java.lang.Throwable r1 = r1.getCause()
            r4.append(r1)
            goto L42
        L56:
            return
        L57:
            r1 = 1
            goto L3
    }

    public void c() {
            r0 = this;
            return
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r7) {
            r6 = this;
            java.lang.Object r0 = r6.f10565s
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L8
            r3 = 1
            goto L9
        L8:
            r3 = 0
        L9:
            if (r3 == 0) goto L2f
            boolean r3 = x1.h.f10561v
            if (r3 == 0) goto L1c
            x1.a r3 = new x1.a
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r3.<init>(r4, r7)
            goto L23
        L1c:
            if (r7 == 0) goto L21
            x1.a r3 = x1.a.f10543c
            goto L23
        L21:
            x1.a r3 = x1.a.f10544d
        L23:
            i8.d r7 = x1.h.f10563x
            boolean r7 = r7.j(r6, r0, r3)
            if (r7 == 0) goto L2f
            d(r6)
            goto L30
        L2f:
            r1 = 0
        L30:
            return r1
    }

    public java.lang.String g() {
            r3 = this;
            boolean r0 = r3 instanceof java.util.concurrent.ScheduledFuture
            if (r0 == 0) goto L21
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "remaining delay=["
            r0.<init>(r1)
            r1 = r3
            java.util.concurrent.ScheduledFuture r1 = (java.util.concurrent.ScheduledFuture) r1
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r1 = r1.getDelay(r2)
            r0.append(r1)
            java.lang.String r1 = " ms]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L21:
            r0 = 0
            return r0
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() {
            r6 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L59
            java.lang.Object r0 = r6.f10565s
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Le
            r3 = 1
            goto Lf
        Le:
            r3 = 0
        Lf:
            r3 = r3 & r2
            if (r3 == 0) goto L17
            java.lang.Object r0 = f(r0)
            return r0
        L17:
            x1.g r0 = r6.f10567u
            x1.g r3 = x1.g.f10558c
            if (r0 == r3) goto L52
            x1.g r4 = new x1.g
            r4.<init>()
        L22:
            i8.d r5 = x1.h.f10563x
            r5.S(r4, r0)
            boolean r0 = r5.k(r6, r0, r4)
            if (r0 == 0) goto L4e
        L2d:
            java.util.concurrent.locks.LockSupport.park(r6)
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L45
            java.lang.Object r0 = r6.f10565s
            if (r0 == 0) goto L3c
            r3 = 1
            goto L3d
        L3c:
            r3 = 0
        L3d:
            r3 = r3 & r2
            if (r3 == 0) goto L2d
            java.lang.Object r0 = f(r0)
            return r0
        L45:
            r6.h(r4)
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        L4e:
            x1.g r0 = r6.f10567u
            if (r0 != r3) goto L22
        L52:
            java.lang.Object r0 = r6.f10565s
            java.lang.Object r0 = f(r0)
            return r0
        L59:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r22
            long r4 = r3.toNanos(r1)
            boolean r6 = java.lang.Thread.interrupted()
            if (r6 != 0) goto L16c
            java.lang.Object r6 = r0.f10565s
            r8 = 1
            if (r6 == 0) goto L17
            r9 = 1
            goto L18
        L17:
            r9 = 0
        L18:
            r9 = r9 & r8
            if (r9 == 0) goto L20
            java.lang.Object r1 = f(r6)
            return r1
        L20:
            r9 = 0
            int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r6 <= 0) goto L2c
            long r11 = java.lang.System.nanoTime()
            long r11 = r11 + r4
            goto L2d
        L2c:
            r11 = r9
        L2d:
            r13 = 1000(0x3e8, double:4.94E-321)
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 < 0) goto L85
            x1.g r6 = r0.f10567u
            x1.g r15 = x1.g.f10558c
            if (r6 == r15) goto L7e
            x1.g r7 = new x1.g
            r7.<init>()
        L3e:
            i8.d r9 = x1.h.f10563x
            r9.S(r7, r6)
            boolean r6 = r9.k(r0, r6, r7)
            if (r6 == 0) goto L7a
        L49:
            java.util.concurrent.locks.LockSupport.parkNanos(r0, r4)
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L71
            java.lang.Object r4 = r0.f10565s
            if (r4 == 0) goto L58
            r5 = 1
            goto L59
        L58:
            r5 = 0
        L59:
            r5 = r5 & r8
            if (r5 == 0) goto L61
            java.lang.Object r1 = f(r4)
            return r1
        L61:
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 >= 0) goto L49
            r0.h(r7)
        L6e:
            r6 = 0
            goto L86
        L71:
            r0.h(r7)
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        L7a:
            x1.g r6 = r0.f10567u
            if (r6 != r15) goto L3e
        L7e:
            java.lang.Object r1 = r0.f10565s
            java.lang.Object r1 = f(r1)
            return r1
        L85:
            r6 = r9
        L86:
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto Lac
            java.lang.Object r4 = r0.f10565s
            if (r4 == 0) goto L90
            r5 = 1
            goto L91
        L90:
            r5 = 0
        L91:
            r5 = r5 & r8
            if (r5 == 0) goto L99
            java.lang.Object r1 = f(r4)
            return r1
        L99:
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto La6
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            goto L6e
        La6:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        Lac:
            java.lang.String r6 = r19.toString()
            java.lang.String r7 = r22.toString()
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r9)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Waited "
            r10.<init>(r11)
            r10.append(r1)
            java.lang.String r1 = " "
            r10.append(r1)
            java.lang.String r2 = r22.toString()
            java.lang.String r2 = r2.toLowerCase(r9)
            r10.append(r2)
            java.lang.String r2 = r10.toString()
            long r9 = r4 + r13
            r11 = 0
            int r15 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r15 >= 0) goto L140
            java.lang.String r9 = " (plus "
            java.lang.String r2 = a2.a.n(r2, r9)
            long r4 = -r4
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r9 = r3.convert(r4, r9)
            long r17 = r3.toNanos(r9)
            long r4 = r4 - r17
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 == 0) goto Lff
            int r11 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r11 <= 0) goto Lfc
            goto Lff
        Lfc:
            r16 = 0
            goto L101
        Lff:
            r16 = 1
        L101:
            if (r3 <= 0) goto L124
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r3.append(r9)
            r3.append(r1)
            r3.append(r7)
            java.lang.String r2 = r3.toString()
            if (r16 == 0) goto L120
            java.lang.String r3 = ","
            java.lang.String r2 = a2.a.n(r2, r3)
        L120:
            java.lang.String r2 = a2.a.n(r2, r1)
        L124:
            if (r16 == 0) goto L13a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = " nanoseconds "
            r1.append(r2)
            java.lang.String r2 = r1.toString()
        L13a:
            java.lang.String r1 = "delay)"
            java.lang.String r2 = a2.a.n(r2, r1)
        L140:
            boolean r1 = r19.isDone()
            if (r1 == 0) goto L152
            java.util.concurrent.TimeoutException r1 = new java.util.concurrent.TimeoutException
            java.lang.String r3 = " but future completed as timeout expired"
            java.lang.String r2 = a2.a.n(r2, r3)
            r1.<init>(r2)
            throw r1
        L152:
            java.util.concurrent.TimeoutException r1 = new java.util.concurrent.TimeoutException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " for "
            r3.append(r2)
            r3.append(r6)
            java.lang.String r2 = r3.toString()
            r1.<init>(r2)
            throw r1
        L16c:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
    }

    public final void h(x1.g r5) {
            r4 = this;
            r0 = 0
            r5.f10559a = r0
        L3:
            x1.g r5 = r4.f10567u
            x1.g r1 = x1.g.f10558c
            if (r5 != r1) goto La
            return
        La:
            r1 = r0
        Lb:
            if (r5 == 0) goto L29
            x1.g r2 = r5.f10560b
            java.lang.Thread r3 = r5.f10559a
            if (r3 == 0) goto L15
            r1 = r5
            goto L27
        L15:
            if (r1 == 0) goto L1e
            r1.f10560b = r2
            java.lang.Thread r5 = r1.f10559a
            if (r5 != 0) goto L27
            goto L3
        L1e:
            i8.d r3 = x1.h.f10563x
            boolean r5 = r3.k(r4, r5, r2)
            if (r5 != 0) goto L27
            goto L3
        L27:
            r5 = r2
            goto Lb
        L29:
            return
    }

    public boolean i(java.lang.Object r3) {
            r2 = this;
            if (r3 != 0) goto L4
            java.lang.Object r3 = x1.h.f10564y
        L4:
            i8.d r0 = x1.h.f10563x
            r1 = 0
            boolean r3 = r0.j(r2, r1, r3)
            if (r3 == 0) goto L12
            d(r2)
            r3 = 1
            return r3
        L12:
            r3 = 0
            return r3
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
            r1 = this;
            java.lang.Object r0 = r1.f10565s
            boolean r0 = r0 instanceof x1.a
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
            r2 = this;
            java.lang.Object r0 = r2.f10565s
            r1 = 1
            if (r0 == 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            r0 = r0 & r1
            return r0
    }

    public boolean j(java.lang.Throwable r3) {
            r2 = this;
            x1.c r0 = new x1.c
            r3.getClass()
            r0.<init>(r3)
            i8.d r3 = x1.h.f10563x
            r1 = 0
            boolean r3 = r3.j(r2, r1, r0)
            if (r3 == 0) goto L16
            d(r2)
            r3 = 1
            return r3
        L16:
            r3 = 0
            return r3
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            java.lang.Object r1 = r5.f10565s
            boolean r1 = r1 instanceof x1.a
            java.lang.String r2 = "]"
            if (r1 == 0) goto L1f
            java.lang.String r1 = "CANCELLED"
        L1b:
            r0.append(r1)
            goto L5f
        L1f:
            boolean r1 = r5.isDone()
            if (r1 == 0) goto L29
        L25:
            r5.b(r0)
            goto L5f
        L29:
            java.lang.String r1 = r5.g()     // Catch: java.lang.RuntimeException -> L2e
            goto L41
        L2e:
            r1 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Exception thrown from implementation: "
            r3.<init>(r4)
            java.lang.Class r1 = r1.getClass()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
        L41:
            if (r1 == 0) goto L55
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L55
            java.lang.String r3 = "PENDING, info=["
            r0.append(r3)
            r0.append(r1)
            r0.append(r2)
            goto L5f
        L55:
            boolean r1 = r5.isDone()
            if (r1 == 0) goto L5c
            goto L25
        L5c:
            java.lang.String r1 = "PENDING"
            goto L1b
        L5f:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
