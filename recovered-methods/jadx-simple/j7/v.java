package j7;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Logger;
import s7.a1;
import s7.d0;
import s7.f0;
import s7.g0;
import s7.h0;
import s7.h1;
import s7.i1;
import s7.n1;
import s7.p0;
import s7.q1;
import s7.t1;
import s7.u0;
import s7.x0;
import s7.y;
import s7.z;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static final x7.e a(c7.j r8) {
        if (r8.f(s7.v.f8670t) != null) goto L7;
        r8 = r8.H(new a1(null));
    L7:
        return new x7.e(r8);
    }

    public static Collection b(AbstractCollection r8) {
        if ((r8 instanceof k7.a) == true) goto L5;
    L9:
        return r8;
    L5:
        if ((r8 instanceof k7.b) == true) goto L9;
        v(r8, "kotlin.collections.MutableCollection");
        throw null;
    }

    public static Map c(AbstractMap r8) {
        if ((r8 instanceof k7.a) == true) goto L5;
    L9:
        return r8;
    L5:
        if ((r8 instanceof k7.d) == true) goto L9;
        v(r8, "kotlin.collections.MutableMap");
        throw null;
    }

    public static d0 d(x7.e r8, i7.e r9) {
        d0 r10 = new d0(v4.d.W(r8, c7.k.f2744s), true);
        r10.f0(1, r10, r9);
        return r10;
    }

    public static void e(int r8, Object r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        if ((r9 instanceof y6.a) == true) goto L6;
    L60:
        v(r9, "kotlin.jvm.functions.Function" + r8);
        throw null;
    L6:
        if ((r9 instanceof f) == false) goto L9;
        int r10 = ((f) r9).getArity();
    L58:
        if (r10 != r8) goto L60;
        return;
    L9:
        if ((r9 instanceof i7.a) == false) goto L12;
        r10 = 0;
        goto L58
    L12:
        if ((r9 instanceof i7.c) == false) goto L15;
        r10 = 1;
        goto L58
    L15:
        if ((r9 instanceof i7.e) == false) goto L18;
        r10 = 2;
        goto L58
    L18:
        if ((r9 instanceof i7.f) == false) goto L21;
        r10 = 3;
        goto L58
    L21:
        if ((r9 instanceof i7.g) == false) goto L24;
        r10 = 4;
        goto L58
    L24:
        if ((r9 instanceof i7.h) == false) goto L26;
        r10 = 5;
        goto L58
    L26:
        boolean r11 = r9 instanceof j0.a;
        if (r11 == false) goto L29;
        r10 = 6;
        goto L58
    L29:
        if (r11 == false) goto L31;
        r10 = 7;
        goto L58
    L31:
        if (r11 == false) goto L33;
        r10 = 8;
        goto L58
    L33:
        if (r11 == false) goto L35;
        r10 = 9;
        goto L58
    L35:
        if (r11 == false) goto L37;
        r10 = 10;
        goto L58
    L37:
        if (r11 == false) goto L39;
        r10 = 11;
        goto L58
    L39:
        if (r11 == false) goto L41;
        r10 = 13;
        goto L58
    L41:
        if (r11 == false) goto L43;
        r10 = 14;
        goto L58
    L43:
        if (r11 == false) goto L45;
        r10 = 15;
        goto L58
    L45:
        if (r11 == false) goto L47;
        r10 = 16;
        goto L58
    L47:
        if (r11 == false) goto L49;
        r10 = 17;
        goto L58
    L49:
        if (r11 == false) goto L51;
        r10 = 18;
        goto L58
    L51:
        if (r11 == false) goto L53;
        r10 = 19;
        goto L58
    L53:
        if (r11 == false) goto L55;
        r10 = 20;
        goto L58
    L55:
        if (r11 == false) goto L57;
        r10 = 21;
        goto L58
    L57:
        r10 = -1;
        goto L58
    }

    public static void f(y r8) {
        x0 r9 = (x0) r8.l().f(s7.v.f8670t);
        if (r9 == null) goto L7;
        r9.a(null);
        return;
    L7:
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + r8).toString());
    }

    public static final void g(u7.p r8, Throwable r9) {
        CancellationException r10 = null;
        if (r9 != null) goto L5;
    L9:
        r8.a(r10);
        return;
    L5:
        if ((r9 instanceof CancellationException) == false) goto L7;
        r10 = (CancellationException) r9;
    L7:
        if (r10 != null) goto L9;
        r10 = new CancellationException("Channel was consumed, consumer had failed");
        r10.initCause(r9);
        goto L9
    }

    public static final Object h(i7.e r8, c7.e r9) {
        x7.u r10 = new x7.u(r9, r9.getContext());
        return z.K(r10, r10, r8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0082 -> B:14:0x0031). Please report as a decompilation issue!!! */
    public static final Object i(v7.f r8, u7.n r9, boolean r10, c7.e r11) {
        if ((r11 instanceof v7.h) == false) goto L7;
        v7.h r12 = (v7.h) r11;
        int r13 = r12.f9328x;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L7;
        r12.f9328x = r13 - Integer.MIN_VALUE;
    L8:
        Object r14 = r12.f9327w;
        d7.a r15 = d7.a.f4017s;
        int r16 = r12.f9328x;
        if (r16 == 0) goto L22;
        if (r16 == 1) goto L19;
        if (r16 != 2) goto L18;
        r10 = r12.f9326v;
        u7.b r17 = r12.f9325u;
        u7.p r18 = r12.f9324t;
        v7.f r19 = r12.f9323s;
        c6.w(r14);     // Catch: Throwable -> L15
        ?? r20 = r18;
    L14:
        u7.b r21 = r17;
        r8 = r19;
        r9 = r20;
    L24:
        r12.f9323s = r8;     // Catch: Throwable -> L15
        r12.f9324t = r9;     // Catch: Throwable -> L15
        r12.f9325u = r21;     // Catch: Throwable -> L15
        r12.f9326v = r10;     // Catch: Throwable -> L15
        r12.f9328x = 1;     // Catch: Throwable -> L15
        Object r22 = r21.b(r12);     // Catch: Throwable -> L15
        if (r22 != r15) goto L27;
        return r15;
    L27:
        r19 = r8;
        r17 = r21;
        r14 = r22;
        u7.p r23 = r9;
    L29:
        if (((Boolean) r14).booleanValue() == false) goto L33;
        Object r24 = r17.c();     // Catch: Throwable -> L15
        r12.f9323s = r19;     // Catch: Throwable -> L15
        r12.f9324t = r23;     // Catch: Throwable -> L15
        r12.f9325u = r17;     // Catch: Throwable -> L15
        r12.f9326v = r10;     // Catch: Throwable -> L15
        r12.f9328x = 2;     // Catch: Throwable -> L15
        r20 = r23;
        if (r19.e(r24, r12) != r15) goto L14;
        return r15;
    L33:
        if (r10 == false) goto L36;
        g(r23, null);
    L36:
        return y6.l.f10897a;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        r10 = r12.f9326v;
        r17 = r12.f9325u;
        u7.p r25 = r12.f9324t;
        r19 = r12.f9323s;
        c6.w(r14);     // Catch: Throwable -> L15
        r23 = r25;
        goto L29
    L22:
        c6.w(r14);
        r21 = r9.f9056v.iterator();     // Catch: Throwable -> L15
        r9 = r9;
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        if (r10 == false) goto L41;
        g(r9, th);
    L41:
        throw th;
    L7:
        r12 = new v7.h(r11);
        goto L8
    }

    public static final x7.v j(Object r8) {
        if (r8 == x7.a.f10635b) goto L7;
        return (x7.v) r8;
    L7:
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static final boolean k(y r8) {
        x0 r9 = (x0) r8.l().f(s7.v.f8670t);
        if (r9 != null) goto L7;
        return true;
    L7:
        return r9.b();
    }

    public static final boolean l(AssertionError r8) {
        Logger r9 = m8.l.f6577a;
        if (r8.getCause() == null) goto L9;
        String r10 = r8.getMessage();
        if (r10 == null) goto L9;
        if (r7.i.A0(r10, "getsockname failed") == false) goto L9;
        return true;
    L9:
        return false;
    }

    public static final boolean m(int r8) {
        if (r8 != 1) goto L5;
        return true;
    L5:
        if (r8 == 2) goto L10;
        return false;
    L10:
        return true;
    }

    public static final boolean n(Object r8) {
        if (r8 != x7.a.f10635b) goto L5;
        return true;
    L5:
        return false;
    }

    public static n1 o(y r8, t7.c r9, int r10, i7.e r11, int r12) {
        c7.j r13 = r9;
        if ((r12 & 1) == 0) goto L6;
        r13 = c7.k.f2744s;
    L6:
        if ((r12 & 2) == 0) goto L8;
        r10 = 1;
    L8:
        c7.j r14 = v4.d.W(r8, r13);
        if (r10 != 2) goto L11;
        n1 r15 = new h1(r14, r11);
    L12:
        r15.f0(r10, r15, r11);
        return r15;
    L11:
        r15 = new n1(r14, true);
        goto L12
    }

    public static final Object p(Object r8, Object r9) {
        if (r8 != null) goto L5;
        return r9;
    L5:
        if ((r8 instanceof ArrayList) == false) goto L7;
        ((ArrayList) r8).add(r9);
        return r8;
    L7:
        ArrayList r10 = new ArrayList(4);
        r10.add(r8);
        r10.add(r9);
        return r10;
    }

    public static final Object q(Object r8) {
        if ((r8 instanceof s7.p) == true) goto L5;
        return r8;
    L5:
        return c6.i(((s7.p) r8).f8648a);
    }

    public static final void r(g0 r8, c7.e r9, boolean r10) {
        Object r11 = r8.h();
        Throwable r12 = r8.e(r11);
        if (r12 == null) goto L5;
        Object r13 = c6.i(r12);
    L6:
        if (r10 == false) goto L22;
        v4.d.k(r9, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        x7.h r14 = (x7.h) r9;
        c7.e r15 = r14.f10650w;
        c7.j r16 = r15.getContext();
        Object r17 = x7.a.e(r16, r14.f10652y);
        if (r17 == x7.a.f10639f) goto L10;
        t1 r18 = v4.d.w0(r15, r16, r17);
    L24:
        r15.resumeWith(r13);     // Catch: Throwable -> L16
        if (r18 != null) goto L14;
    L15:
        x7.a.b(r16, r17);
        return;
    L14:
        if (r18.g0() == true) goto L15;
        return;
    L16:
        th = move-exception;
        if (r18 != null) goto L19;
    L20:
        x7.a.b(r16, r17);
    L21:
        throw th;
    L19:
        if (r18.g0() == false) goto L21;
    L10:
        r18 = null;
        goto L24
    L22:
        r9.resumeWith(r13);
        return;
    L5:
        r13 = r8.f(r11);
        goto L6
    }

    public static final Object s(i1 r8, i7.e r9) {
        Thread r10 = Thread.currentThread();
        c7.f r11 = c7.f.f2742s;
        c7.g r12 = (c7.g) r8.f(r11);
        c7.k r13 = c7.k.f2744s;
        if (r12 != null) goto L10;
        p0 r14 = q1.a();
        c7.j r15 = v4.d.G(r13, c6.u(r8, r14), true);
        y7.d r16 = h0.f8626a;
        if (r15 != r16) goto L7;
    L17:
        s7.c r17 = new s7.c(r15, r10, r14);
        r17.f0(1, r17, r9);
        p0 r18 = r17.f8604w;
        if (r18 == null) goto L46;
        int r19 = p0.f8649x;
        r18.N(false);
    L46:
    L24:
        th = move-exception;
        if (r18 == null) goto L45;
        int r20 = p0.f8649x;
        r18.K(false);
    L45:
        throw th;
    L21:
        if (Thread.interrupted() == true) goto L41;
        if (r18 == null) goto L26;
        long r21 = r18.P();     // Catch: Throwable -> L24
    L28:
        if ((!(r17.M() instanceof u0)) == true) goto L31;
        LockSupport.parkNanos(r17, r21);     // Catch: Throwable -> L24
        goto L46
    L31:
        if (r18 == null) goto L33;
        int r22 = p0.f8649x;
        r18.K(false);
    L33:
        Object r23 = z.M(r17.M());
        if ((r23 instanceof s7.p) == false) goto L36;
        s7.p r24 = (s7.p) r23;
    L37:
        if (r24 != null) goto L40;
        return r23;
    L40:
        throw r24.f8648a;
    L36:
        r24 = null;
        goto L37
    L26:
        r21 = Long.MAX_VALUE;
        goto L28
    L41:
        InterruptedException r25 = new InterruptedException();     // Catch: Throwable -> L24
        r17.r(r25);     // Catch: Throwable -> L24
        throw r25;     // Catch: Throwable -> L24
    L7:
        if (r15.f(r11) != null) goto L17;
    L8:
        r15 = r15.H(r16);
        goto L17
    L10:
        if ((r12 instanceof p0) == false) goto L12;
        p0 r26 = (p0) r12;
    L12:
        r14 = (p0) q1.f8655a.get();
        r15 = v4.d.G(r13, r8, true);
        r16 = h0.f8626a;
        if (r15 == r16) goto L17;
        if (r15.f(r11) != null) goto L17;
        goto L17
    }

    public static final m8.b t(Socket r8) {
        Logger r9 = m8.l.f6577a;
        e8.h r10 = new e8.h(r8);
        OutputStream r11 = r8.getOutputStream();
        v4.d.l(r11, "getOutputStream()");
        return new m8.b(r10, new m8.b(r11, r10));
    }

    public static final m8.c u(Socket r8) {
        Logger r9 = m8.l.f6577a;
        e8.h r10 = new e8.h(r8);
        InputStream r11 = r8.getInputStream();
        v4.d.l(r11, "getInputStream()");
        return new m8.c(r10, new m8.c(r11, r10));
    }

    public static void v(Object r8, String r9) {
        if (r8 != null) goto L4;
        String r10 = "null";
    L5:
        ClassCastException r11 = new ClassCastException(r10 + " cannot be cast to " + r9);
        v4.d.i0(v.class.getName(), r11);
        throw r11;
    L4:
        r10 = r8.getClass().getName();
        goto L5
    }

    public static final Object w(c7.h r8, i7.e r9, c7.e r10) {
        c7.j r11 = r10.getContext();
        if (((Boolean) r8.y(Boolean.FALSE, s7.r.f8657u)).booleanValue() == true) goto L5;
        c7.j r12 = r11.H(r8);
    L6:
        z.y(r12);
        if (r12 != r11) goto L9;
        x7.u r13 = new x7.u(r10, r12);
        return z.K(r13, r13, r9);
    L9:
        c7.f r14 = c7.f.f2742s;
        if (v4.d.c(r12.f(r14), r11.f(r14)) == false) goto L17;
        t1 r15 = new t1(r10, r12);
        c7.j r16 = r15.f8598u;
        Object r17 = x7.a.e(r16, null);
        Object r18 = z.K(r15, r15, r9);     // Catch: Throwable -> L14
        x7.a.b(r16, r17);
        return r18;
    L14:
        th = move-exception;
        x7.a.b(r16, r17);
        throw th;
    L17:
        f0 r19 = new f0(r10, r12);
        v4.d.k0(r9, r19, r19);
    L18:
        AtomicIntegerFieldUpdater r20 = f0.f8614w;
        int r21 = r20.get(r19);
        if (r21 != 0) goto L21;
        if (r20.compareAndSet(r19, 0, 1) == false) goto L18;
        return d7.a.f4017s;
    L21:
        if (r21 != 2) goto L28;
        Object r22 = z.M(r19.M());
        if ((r22 instanceof s7.p) == true) goto L26;
        return r22;
    L26:
        throw ((s7.p) r22).f8648a;
    L28:
        throw new IllegalStateException("Already suspended".toString());
    L5:
        r12 = v4.d.G(r11, r8, false);
        goto L6
    }
}
