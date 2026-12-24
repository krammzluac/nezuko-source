/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a2.a
 *  d4.e
 *  i8.d
 *  j.j
 *  x1.a
 *  x1.c
 *  x1.d
 *  x1.e
 *  x1.g
 *  z5.a
 */
package x1;

import j.j;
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
import x1.a;
import x1.c;
import x1.d;
import x1.e;
import x1.g;

public abstract class h
implements z5.a {
    public static final boolean v;
    public static final Logger w;
    public static final i8.d x;
    public static final Object y;
    public volatile Object s;
    public volatile d t;
    public volatile g u;

    static {
        Object var0_1;
        Object object;
        v = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        w = Logger.getLogger(h.class.getName());
        try {
            object = new e(AtomicReferenceFieldUpdater.newUpdater(g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(g.class, g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, g.class, "u"), AtomicReferenceFieldUpdater.newUpdater(h.class, d.class, "t"), AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "s"));
            var0_1 = null;
        }
        catch (Throwable throwable) {
            object = new Object();
        }
        x = object;
        if (var0_1 != null) {
            w.log(Level.SEVERE, "SafeAtomicHelper is broken!", (Throwable)var0_1);
        }
        y = new Object();
    }

    public static void d(h object) {
        Object object2;
        Object var3_3;
        Object object3;
        while (!x.k((h)object, object3 = ((h)object).u, g.c)) {
        }
        while (true) {
            var3_3 = null;
            if (object3 == null) break;
            object2 = object3.a;
            if (object2 != null) {
                object3.a = null;
                LockSupport.unpark((Thread)object2);
            }
            object3 = object3.b;
        }
        ((h)object).c();
        while (!x.i((h)object, (d)(object2 = ((h)object).t), d.d)) {
        }
        object3 = var3_3;
        object = object2;
        while (true) {
            object2 = object;
            object = object3;
            if (object2 == null) break;
            object = ((d)object2).c;
            ((d)object2).c = object3;
            object3 = object2;
        }
        while (object != null) {
            object3 = ((d)object).c;
            h.e(((d)object).a, ((d)object).b);
            object = object3;
        }
    }

    public static void e(Runnable object, Executor executor) {
        try {
            executor.execute((Runnable)object);
        }
        catch (RuntimeException runtimeException) {
            Level level = Level.SEVERE;
            StringBuilder stringBuilder = new StringBuilder("RuntimeException while executing runnable ");
            stringBuilder.append(object);
            stringBuilder.append(" with executor ");
            stringBuilder.append(executor);
            object = stringBuilder.toString();
            w.log(level, (String)object, runtimeException);
        }
    }

    public static Object f(Object object) {
        if (!(object instanceof a)) {
            if (!(object instanceof c)) {
                Object object2 = object;
                if (object == y) {
                    object2 = null;
                }
                return object2;
            }
            throw new ExecutionException(((c)object).a);
        }
        object = ((a)object).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause((Throwable)object);
        throw cancellationException;
    }

    public final void a(j j2, d4.e e2) {
        d d2 = this.t;
        d d3 = d.d;
        if (d2 != d3) {
            d d4;
            d d5 = new d(j2, e2);
            do {
                d5.c = d2;
                if (x.i(this, d2, d5)) {
                    return;
                }
                d2 = d4 = this.t;
            } while (d4 != d3);
        }
        h.e((Runnable)j2, (Executor)e2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(StringBuilder var1_1) {
        block12: {
            block11: {
                var4_2 = "]";
                var2_3 = false;
                while (true) {
                    try {
                        var3_5 = this.get();
                        if (var2_3) {
                            break;
                        }
                        ** GOTO lbl14
                    }
                    catch (InterruptedException var3_4) {
                        var2_3 = true;
                        continue;
                    }
                    break;
                }
                try {
                    Thread.currentThread().interrupt();
lbl14:
                    // 2 sources

                    var1_1.append("SUCCESS, result=[");
                    var3_5 = var3_5 == this ? "this future" : String.valueOf(var3_5);
                }
                catch (RuntimeException var3_6) {
                    break block11;
                }
                catch (ExecutionException var3_7) {
                    break block12;
                }
lbl21:
                // 3 sources

                while (true) {
                    var1_1.append(var3_9);
                    return;
                }
                catch (CancellationException var3_10) {
                    var3_9 = "CANCELLED";
                }
                var1_1.append((String)var3_5);
                var1_1.append("]");
                return;
                catch (Throwable var3_8) {
                    if (var2_3 == false) throw var3_8;
                    Thread.currentThread().interrupt();
                    throw var3_8;
                }
            }
            var1_1.append("UNKNOWN, cause=[");
            var1_1.append(var3_6.getClass());
            var3_9 = " thrown from get()]";
            ** GOTO lbl21
        }
        var1_1.append("FAILURE, cause=[");
        var1_1.append(var3_7.getCause());
        var3_9 = var4_2;
        ** while (true)
    }

    public void c() {
    }

    public final boolean cancel(boolean bl) {
        a a2;
        Object object = this.s;
        boolean bl2 = true;
        boolean bl3 = object == null;
        if (bl3 && x.j(this, object, (Object)(a2 = v ? new a((Throwable)new CancellationException("Future.cancel() was called."), bl) : (bl ? a.c : a.d)))) {
            h.d(this);
            bl = bl2;
        } else {
            bl = false;
        }
        return bl;
    }

    public String g() {
        if (this instanceof ScheduledFuture) {
            StringBuilder stringBuilder = new StringBuilder("remaining delay=[");
            stringBuilder.append(((ScheduledFuture)((Object)this)).getDelay(TimeUnit.MILLISECONDS));
            stringBuilder.append(" ms]");
            return stringBuilder.toString();
        }
        return null;
    }

    public final Object get() {
        if (!Thread.interrupted()) {
            Object object = this.s;
            boolean bl = object != null;
            if (bl & true) {
                return h.f(object);
            }
            object = this.u;
            g g2 = g.c;
            if (object != g2) {
                i8.d d2;
                g g3 = new g();
                do {
                    d2 = x;
                    d2.S(g3, (g)object);
                    if (d2.k(this, (g)object, g3)) {
                        block6: {
                            do {
                                LockSupport.park(this);
                                if (Thread.interrupted()) break block6;
                            } while (!((bl = (object = this.s) != null) & true));
                            return h.f(object);
                        }
                        this.h(g3);
                        throw new InterruptedException();
                    }
                    d2 = this.u;
                    object = d2;
                } while (d2 != g2);
            }
            return h.f(this.s);
        }
        throw new InterruptedException();
    }

    public final Object get(long l, TimeUnit object) {
        long l2 = ((TimeUnit)((Object)object)).toNanos(l);
        if (!Thread.interrupted()) {
            long l3;
            Object object2;
            String string;
            Object object3;
            long l4;
            boolean bl;
            Object object4;
            block17: {
                object4 = this.s;
                bl = object4 != null;
                if (bl & true) {
                    return h.f(object4);
                }
                l4 = l2 > 0L ? System.nanoTime() + l2 : 0L;
                if (l2 >= 1000L) {
                    object4 = this.u;
                    object3 = g.c;
                    if (object4 != object3) {
                        string = new g();
                        do {
                            object2 = x;
                            object2.S((g)string, (g)object4);
                            if (object2.k(this, (g)object4, (g)string)) {
                                block16: {
                                    l3 = l2;
                                    do {
                                        LockSupport.parkNanos(this, l3);
                                        if (Thread.interrupted()) break block16;
                                        object4 = this.s;
                                        bl = object4 != null;
                                        if (bl & true) {
                                            return h.f(object4);
                                        }
                                        l3 = l2 = l4 - System.nanoTime();
                                    } while (l2 >= 1000L);
                                    this.h((g)string);
                                    l3 = l4;
                                    l4 = l2;
                                    break block17;
                                }
                                this.h((g)string);
                                throw new InterruptedException();
                            }
                            object4 = object2 = this.u;
                        } while (object2 != object3);
                    }
                    return h.f(this.s);
                }
                l3 = l4;
                l4 = l2;
            }
            while (l4 > 0L) {
                object4 = this.s;
                bl = object4 != null;
                if (bl & true) {
                    return h.f(object4);
                }
                if (!Thread.interrupted()) {
                    l4 = l3 - System.nanoTime();
                    continue;
                }
                throw new InterruptedException();
            }
            string = this.toString();
            object2 = object.toString();
            object4 = Locale.ROOT;
            object3 = ((String)object2).toLowerCase((Locale)object4);
            object2 = new StringBuilder("Waited ");
            ((StringBuilder)object2).append(l);
            ((StringBuilder)object2).append(" ");
            ((StringBuilder)object2).append(object.toString().toLowerCase((Locale)object4));
            object4 = object2 = ((StringBuilder)object2).toString();
            if (l4 + 1000L < 0L) {
                object4 = a2.a.n((String)object2, (String)" (plus ");
                l4 = -l4;
                l = ((TimeUnit)((Object)object)).convert(l4, TimeUnit.NANOSECONDS);
                long l5 = l - 0L;
                long l6 = l5 == 0L ? 0 : (l5 < 0L ? -1 : 1);
                bl = l6 == false || (l4 -= ((TimeUnit)((Object)object)).toNanos(l)) > 1000L;
                object = object4;
                if (l6 > 0) {
                    object = new StringBuilder();
                    ((StringBuilder)object).append((String)object4);
                    ((StringBuilder)object).append(l);
                    ((StringBuilder)object).append(" ");
                    ((StringBuilder)object).append((String)object3);
                    object = object4 = ((StringBuilder)object).toString();
                    if (bl) {
                        object = a2.a.n((String)object4, (String)",");
                    }
                    object = a2.a.n((String)object, (String)" ");
                }
                object4 = object;
                if (bl) {
                    object4 = new StringBuilder();
                    ((StringBuilder)object4).append((String)object);
                    ((StringBuilder)object4).append(l4);
                    ((StringBuilder)object4).append(" nanoseconds ");
                    object4 = ((StringBuilder)object4).toString();
                }
                object4 = a2.a.n((String)object4, (String)"delay)");
            }
            if (this.isDone()) {
                throw new TimeoutException(a2.a.n((String)object4, (String)" but future completed as timeout expired"));
            }
            object = new StringBuilder();
            ((StringBuilder)object).append((String)object4);
            ((StringBuilder)object).append(" for ");
            ((StringBuilder)object).append(string);
            throw new TimeoutException(((StringBuilder)object).toString());
        }
        throw new InterruptedException();
    }

    /*
     * Unable to fully structure code
     */
    public final void h(g var1_1) {
        var1_1.a = null;
        block0: while (true) {
            if ((var1_1 = this.u) == g.c) {
                return;
            }
            var3_3 = null;
            while (var1_1 != null) {
                var4_4 = var1_1.b;
                if (var1_1.a != null) {
                    var2_2 = var1_1;
                } else if (var3_3 != null) {
                    var3_3.b = var4_4;
                    var2_2 = var3_3;
                    if (var3_3.a == null) {
                        continue block0;
                    }
                } else {
                    var2_2 = var3_3;
                    if (h.x.k(this, var1_1, var4_4)) ** break;
                    continue block0;
                }
                var1_1 = var4_4;
                var3_3 = var2_2;
            }
            break;
        }
    }

    public boolean i(Object object) {
        Object object2 = object;
        if (object == null) {
            object2 = y;
        }
        if (x.j(this, null, object2)) {
            h.d(this);
            return true;
        }
        return false;
    }

    public final boolean isCancelled() {
        return this.s instanceof a;
    }

    public final boolean isDone() {
        boolean bl = this.s != null;
        return bl & true;
    }

    public boolean j(Throwable throwable) {
        throwable.getClass();
        throwable = new c(throwable);
        if (x.j(this, null, (Object)throwable)) {
            h.d(this);
            return true;
        }
        return false;
    }

    /*
     * Unable to fully structure code
     */
    public final String toString() {
        block8: {
            var2_1 = new StringBuilder();
            var2_1.append(super.toString());
            var2_1.append("[status=");
            if (this.s instanceof a) {
                var1_2 = "CANCELLED";
lbl8:
                // 2 sources

                while (true) {
                    var2_1.append(var1_2);
                    break block8;
                    break;
                }
            }
            if (this.isDone()) {
                while (true) {
                    this.b(var2_1);
                    break block8;
                    break;
                }
            }
            try {
                var1_2 = this.g();
            }
            catch (RuntimeException var1_3) {
                var3_4 = new StringBuilder("Exception thrown from implementation: ");
                var3_4.append(var1_3.getClass());
                var1_2 = var3_4.toString();
            }
            if (var1_2 != null && !var1_2.isEmpty()) {
                var2_1.append("PENDING, info=[");
                var2_1.append(var1_2);
                var2_1.append("]");
            } else {
                if (this.isDone()) ** continue;
                var1_2 = "PENDING";
                ** continue;
            }
        }
        var2_1.append("]");
        return var2_1.toString();
    }
}
