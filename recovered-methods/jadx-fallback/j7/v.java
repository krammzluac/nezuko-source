package j7;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static final x7.e a(c7.j r3) {
            x7.e r0 = new x7.e
            s7.v r1 = s7.v.f8670t
            c7.h r1 = r3.f(r1)
            if (r1 == 0) goto Lb
            goto L15
        Lb:
            s7.a1 r1 = new s7.a1
            r2 = 0
            r1.<init>(r2)
            c7.j r3 = r3.H(r1)
        L15:
            r0.<init>(r3)
            return r0
    }

    public static java.util.Collection b(java.util.AbstractCollection r1) {
            boolean r0 = r1 instanceof k7.a
            if (r0 == 0) goto L10
            boolean r0 = r1 instanceof k7.b
            if (r0 == 0) goto L9
            goto L10
        L9:
            java.lang.String r0 = "kotlin.collections.MutableCollection"
            v(r1, r0)
            r1 = 0
            throw r1
        L10:
            return r1
    }

    public static java.util.Map c(java.util.AbstractMap r1) {
            boolean r0 = r1 instanceof k7.a
            if (r0 == 0) goto L10
            boolean r0 = r1 instanceof k7.d
            if (r0 == 0) goto L9
            goto L10
        L9:
            java.lang.String r0 = "kotlin.collections.MutableMap"
            v(r1, r0)
            r1 = 0
            throw r1
        L10:
            return r1
    }

    public static s7.d0 d(x7.e r2, i7.e r3) {
            c7.k r0 = c7.k.f2744s
            c7.j r2 = v4.d.W(r2, r0)
            s7.d0 r0 = new s7.d0
            r1 = 1
            r0.<init>(r2, r1)
            r0.f0(r1, r0, r3)
            return r0
    }

    public static void e(int r2, java.lang.Object r3) {
            if (r3 == 0) goto L9e
            boolean r0 = r3 instanceof y6.a
            if (r0 == 0) goto L8b
            boolean r0 = r3 instanceof j7.f
            if (r0 == 0) goto L13
            r0 = r3
            j7.f r0 = (j7.f) r0
            int r0 = r0.getArity()
            goto L88
        L13:
            boolean r0 = r3 instanceof i7.a
            if (r0 == 0) goto L1a
            r0 = 0
            goto L88
        L1a:
            boolean r0 = r3 instanceof i7.c
            if (r0 == 0) goto L21
            r0 = 1
            goto L88
        L21:
            boolean r0 = r3 instanceof i7.e
            if (r0 == 0) goto L28
            r0 = 2
            goto L88
        L28:
            boolean r0 = r3 instanceof i7.f
            if (r0 == 0) goto L2f
            r0 = 3
            goto L88
        L2f:
            boolean r0 = r3 instanceof i7.g
            if (r0 == 0) goto L36
            r0 = 4
            goto L88
        L36:
            boolean r0 = r3 instanceof i7.h
            if (r0 == 0) goto L3c
            r0 = 5
            goto L88
        L3c:
            boolean r0 = r3 instanceof j0.a
            if (r0 == 0) goto L42
            r0 = 6
            goto L88
        L42:
            if (r0 == 0) goto L46
            r0 = 7
            goto L88
        L46:
            if (r0 == 0) goto L4b
            r0 = 8
            goto L88
        L4b:
            if (r0 == 0) goto L50
            r0 = 9
            goto L88
        L50:
            if (r0 == 0) goto L55
            r0 = 10
            goto L88
        L55:
            if (r0 == 0) goto L5a
            r0 = 11
            goto L88
        L5a:
            if (r0 == 0) goto L5f
            r0 = 13
            goto L88
        L5f:
            if (r0 == 0) goto L64
            r0 = 14
            goto L88
        L64:
            if (r0 == 0) goto L69
            r0 = 15
            goto L88
        L69:
            if (r0 == 0) goto L6e
            r0 = 16
            goto L88
        L6e:
            if (r0 == 0) goto L73
            r0 = 17
            goto L88
        L73:
            if (r0 == 0) goto L78
            r0 = 18
            goto L88
        L78:
            if (r0 == 0) goto L7d
            r0 = 19
            goto L88
        L7d:
            if (r0 == 0) goto L82
            r0 = 20
            goto L88
        L82:
            if (r0 == 0) goto L87
            r0 = 21
            goto L88
        L87:
            r0 = -1
        L88:
            if (r0 != r2) goto L8b
            goto L9e
        L8b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "kotlin.jvm.functions.Function"
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            v(r3, r2)
            r2 = 0
            throw r2
        L9e:
            return
    }

    public static void f(s7.y r3) {
            c7.j r0 = r3.l()
            s7.v r1 = s7.v.f8670t
            c7.h r0 = r0.f(r1)
            s7.x0 r0 = (s7.x0) r0
            if (r0 == 0) goto L13
            r3 = 0
            r0.a(r3)
            return
        L13:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Scope cannot be cancelled because it does not have a job: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final void g(u7.p r2, java.lang.Throwable r3) {
            r0 = 0
            if (r3 == 0) goto L16
            boolean r1 = r3 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto La
            r0 = r3
            java.util.concurrent.CancellationException r0 = (java.util.concurrent.CancellationException) r0
        La:
            if (r0 != 0) goto L16
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Channel was consumed, consumer had failed"
            r0.<init>(r1)
            r0.initCause(r3)
        L16:
            r2.a(r0)
            return
    }

    public static final java.lang.Object h(i7.e r2, c7.e r3) {
            x7.u r0 = new x7.u
            c7.j r1 = r3.getContext()
            r0.<init>(r3, r1)
            java.lang.Object r2 = s7.z.K(r0, r0, r2)
            return r2
    }

    public static final java.lang.Object i(v7.f r6, u7.n r7, boolean r8, c7.e r9) {
            boolean r0 = r9 instanceof v7.h
            if (r0 == 0) goto L13
            r0 = r9
            v7.h r0 = (v7.h) r0
            int r1 = r0.f9328x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9328x = r1
            goto L18
        L13:
            v7.h r0 = new v7.h
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f9327w
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f9328x
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            boolean r8 = r0.f9326v
            u7.b r6 = r0.f9325u
            u7.p r7 = r0.f9324t
            v7.f r2 = r0.f9323s
            w4.c6.w(r9)     // Catch: java.lang.Throwable -> L34
        L31:
            r9 = r6
            r6 = r2
            goto L53
        L34:
            r6 = move-exception
            goto L8e
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            boolean r8 = r0.f9326v
            u7.b r6 = r0.f9325u
            u7.p r7 = r0.f9324t
            v7.f r2 = r0.f9323s
            w4.c6.w(r9)     // Catch: java.lang.Throwable -> L34
            goto L68
        L4a:
            w4.c6.w(r9)
            u7.g r9 = r7.f9056v     // Catch: java.lang.Throwable -> L34
            u7.b r9 = r9.iterator()     // Catch: java.lang.Throwable -> L34
        L53:
            r0.f9323s = r6     // Catch: java.lang.Throwable -> L34
            r0.f9324t = r7     // Catch: java.lang.Throwable -> L34
            r0.f9325u = r9     // Catch: java.lang.Throwable -> L34
            r0.f9326v = r8     // Catch: java.lang.Throwable -> L34
            r0.f9328x = r4     // Catch: java.lang.Throwable -> L34
            java.lang.Object r2 = r9.b(r0)     // Catch: java.lang.Throwable -> L34
            if (r2 != r1) goto L64
            return r1
        L64:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L68:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L34
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L34
            if (r9 == 0) goto L85
            java.lang.Object r9 = r6.c()     // Catch: java.lang.Throwable -> L34
            r0.f9323s = r2     // Catch: java.lang.Throwable -> L34
            r0.f9324t = r7     // Catch: java.lang.Throwable -> L34
            r0.f9325u = r6     // Catch: java.lang.Throwable -> L34
            r0.f9326v = r8     // Catch: java.lang.Throwable -> L34
            r0.f9328x = r3     // Catch: java.lang.Throwable -> L34
            java.lang.Object r9 = r2.e(r9, r0)     // Catch: java.lang.Throwable -> L34
            if (r9 != r1) goto L31
            return r1
        L85:
            if (r8 == 0) goto L8b
            r6 = 0
            g(r7, r6)
        L8b:
            y6.l r6 = y6.l.f10897a
            return r6
        L8e:
            throw r6     // Catch: java.lang.Throwable -> L8f
        L8f:
            r9 = move-exception
            if (r8 == 0) goto L95
            g(r7, r6)
        L95:
            throw r9
    }

    public static final x7.v j(java.lang.Object r1) {
            androidx.emoji2.text.r r0 = x7.a.f10635b
            if (r1 == r0) goto L7
            x7.v r1 = (x7.v) r1
            return r1
        L7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Does not contain segment"
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public static final boolean k(s7.y r1) {
            c7.j r1 = r1.l()
            s7.v r0 = s7.v.f8670t
            c7.h r1 = r1.f(r0)
            s7.x0 r1 = (s7.x0) r1
            if (r1 == 0) goto L13
            boolean r1 = r1.b()
            goto L14
        L13:
            r1 = 1
        L14:
            return r1
    }

    public static final boolean l(java.lang.AssertionError r1) {
            java.util.logging.Logger r0 = m8.l.f6577a
            java.lang.Throwable r0 = r1.getCause()
            if (r0 == 0) goto L18
            java.lang.String r1 = r1.getMessage()
            if (r1 == 0) goto L18
            java.lang.String r0 = "getsockname failed"
            boolean r1 = r7.i.A0(r1, r0)
            if (r1 == 0) goto L18
            r1 = 1
            goto L19
        L18:
            r1 = 0
        L19:
            return r1
    }

    public static final boolean m(int r2) {
            r0 = 1
            if (r2 == r0) goto L8
            r1 = 2
            if (r2 != r1) goto L7
            goto L8
        L7:
            r0 = 0
        L8:
            return r0
    }

    public static final boolean n(java.lang.Object r1) {
            androidx.emoji2.text.r r0 = x7.a.f10635b
            if (r1 != r0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            return r1
    }

    public static s7.n1 o(s7.y r2, t7.c r3, int r4, i7.e r5, int r6) {
            r0 = r6 & 1
            if (r0 == 0) goto L6
            c7.k r3 = c7.k.f2744s
        L6:
            r0 = 2
            r6 = r6 & r0
            r1 = 1
            if (r6 == 0) goto Lc
            r4 = 1
        Lc:
            c7.j r2 = v4.d.W(r2, r3)
            if (r4 != r0) goto L18
            s7.h1 r3 = new s7.h1
            r3.<init>(r2, r5)
            goto L1d
        L18:
            s7.n1 r3 = new s7.n1
            r3.<init>(r2, r1)
        L1d:
            r3.f0(r4, r3, r5)
            return r3
    }

    public static final java.lang.Object p(java.lang.Object r2, java.lang.Object r3) {
            if (r2 != 0) goto L4
            r2 = r3
            goto L1c
        L4:
            boolean r0 = r2 instanceof java.util.ArrayList
            if (r0 == 0) goto Lf
            r0 = r2
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r3)
            goto L1c
        Lf:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 4
            r0.<init>(r1)
            r0.add(r2)
            r0.add(r3)
            r2 = r0
        L1c:
            return r2
    }

    public static final java.lang.Object q(java.lang.Object r1) {
            boolean r0 = r1 instanceof s7.p
            if (r0 == 0) goto Lc
            s7.p r1 = (s7.p) r1
            java.lang.Throwable r1 = r1.f8648a
            y6.f r1 = w4.c6.i(r1)
        Lc:
            return r1
    }

    public static final void r(s7.g0 r2, c7.e r3, boolean r4) {
            java.lang.Object r0 = r2.h()
            java.lang.Throwable r1 = r2.e(r0)
            if (r1 == 0) goto Lf
            y6.f r2 = w4.c6.i(r1)
            goto L13
        Lf:
            java.lang.Object r2 = r2.f(r0)
        L13:
            if (r4 == 0) goto L4e
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>"
            v4.d.k(r3, r4)
            x7.h r3 = (x7.h) r3
            c7.e r4 = r3.f10650w
            c7.j r0 = r4.getContext()
            java.lang.Object r3 = r3.f10652y
            java.lang.Object r3 = x7.a.e(r0, r3)
            androidx.emoji2.text.r r1 = x7.a.f10639f
            if (r3 == r1) goto L31
            s7.t1 r1 = v4.d.w0(r4, r0, r3)
            goto L32
        L31:
            r1 = 0
        L32:
            r4.resumeWith(r2)     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L3d
            boolean r2 = r1.g0()
            if (r2 == 0) goto L51
        L3d:
            x7.a.b(r0, r3)
            goto L51
        L41:
            r2 = move-exception
            if (r1 == 0) goto L4a
            boolean r4 = r1.g0()
            if (r4 == 0) goto L4d
        L4a:
            x7.a.b(r0, r3)
        L4d:
            throw r2
        L4e:
            r3.resumeWith(r2)
        L51:
            return
    }

    public static final java.lang.Object s(s7.i1 r6, i7.e r7) {
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            c7.f r1 = c7.f.f2742s
            c7.h r2 = r6.f(r1)
            c7.g r2 = (c7.g) r2
            c7.k r3 = c7.k.f2744s
            r4 = 1
            if (r2 != 0) goto L2c
            s7.p0 r2 = s7.q1.a()
            c7.j r6 = w4.c6.u(r6, r2)
            c7.j r6 = v4.d.G(r3, r6, r4)
            y7.d r3 = s7.h0.f8626a
            if (r6 == r3) goto L49
            c7.h r1 = r6.f(r1)
            if (r1 != 0) goto L49
        L27:
            c7.j r6 = r6.H(r3)
            goto L49
        L2c:
            boolean r5 = r2 instanceof s7.p0
            if (r5 == 0) goto L32
            s7.p0 r2 = (s7.p0) r2
        L32:
            java.lang.ThreadLocal r2 = s7.q1.f8655a
            java.lang.Object r2 = r2.get()
            s7.p0 r2 = (s7.p0) r2
            c7.j r6 = v4.d.G(r3, r6, r4)
            y7.d r3 = s7.h0.f8626a
            if (r6 == r3) goto L49
            c7.h r1 = r6.f(r1)
            if (r1 != 0) goto L49
            goto L27
        L49:
            s7.c r1 = new s7.c
            r1.<init>(r6, r0, r2)
            r1.f0(r4, r1, r7)
            r6 = 0
            s7.p0 r7 = r1.f8604w
            if (r7 == 0) goto L5b
            int r0 = s7.p0.f8649x
            r7.N(r6)
        L5b:
            boolean r0 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L68
            if (r0 != 0) goto L9a
            if (r7 == 0) goto L6a
            long r2 = r7.P()     // Catch: java.lang.Throwable -> L68
            goto L6f
        L68:
            r0 = move-exception
            goto La3
        L6a:
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L6f:
            java.lang.Object r0 = r1.M()     // Catch: java.lang.Throwable -> L68
            boolean r0 = r0 instanceof s7.u0     // Catch: java.lang.Throwable -> L68
            r0 = r0 ^ r4
            if (r0 != 0) goto L7c
            java.util.concurrent.locks.LockSupport.parkNanos(r1, r2)     // Catch: java.lang.Throwable -> L68
            goto L5b
        L7c:
            if (r7 == 0) goto L83
            int r0 = s7.p0.f8649x
            r7.K(r6)
        L83:
            java.lang.Object r6 = r1.M()
            java.lang.Object r6 = s7.z.M(r6)
            boolean r7 = r6 instanceof s7.p
            if (r7 == 0) goto L93
            r7 = r6
            s7.p r7 = (s7.p) r7
            goto L94
        L93:
            r7 = 0
        L94:
            if (r7 != 0) goto L97
            return r6
        L97:
            java.lang.Throwable r6 = r7.f8648a
            throw r6
        L9a:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException     // Catch: java.lang.Throwable -> L68
            r0.<init>()     // Catch: java.lang.Throwable -> L68
            r1.r(r0)     // Catch: java.lang.Throwable -> L68
            throw r0     // Catch: java.lang.Throwable -> L68
        La3:
            if (r7 == 0) goto Laa
            int r1 = s7.p0.f8649x
            r7.K(r6)
        Laa:
            throw r0
    }

    public static final m8.b t(java.net.Socket r3) {
            java.util.logging.Logger r0 = m8.l.f6577a
            e8.h r0 = new e8.h
            r0.<init>(r3)
            m8.b r1 = new m8.b
            java.io.OutputStream r3 = r3.getOutputStream()
            java.lang.String r2 = "getOutputStream()"
            v4.d.l(r3, r2)
            r1.<init>(r3, r0)
            m8.b r3 = new m8.b
            r3.<init>(r0, r1)
            return r3
    }

    public static final m8.c u(java.net.Socket r3) {
            java.util.logging.Logger r0 = m8.l.f6577a
            e8.h r0 = new e8.h
            r0.<init>(r3)
            m8.c r1 = new m8.c
            java.io.InputStream r3 = r3.getInputStream()
            java.lang.String r2 = "getInputStream()"
            v4.d.l(r3, r2)
            r1.<init>(r3, r0)
            m8.c r3 = new m8.c
            r3.<init>(r0, r1)
            return r3
    }

    public static void v(java.lang.Object r1, java.lang.String r2) {
            if (r1 != 0) goto L5
            java.lang.String r1 = "null"
            goto Ld
        L5:
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = " cannot be cast to "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = r0.toString()
            java.lang.ClassCastException r2 = new java.lang.ClassCastException
            r2.<init>(r1)
            java.lang.Class<j7.v> r1 = j7.v.class
            java.lang.String r1 = r1.getName()
            v4.d.i0(r1, r2)
            throw r2
    }

    public static final java.lang.Object w(c7.h r4, i7.e r5, c7.e r6) {
            c7.j r0 = r6.getContext()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            s7.r r2 = s7.r.f8657u
            java.lang.Object r1 = r4.y(r1, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r2 = 0
            if (r1 != 0) goto L1a
            c7.j r4 = r0.H(r4)
            goto L1e
        L1a:
            c7.j r4 = v4.d.G(r0, r4, r2)
        L1e:
            s7.z.y(r4)
            if (r4 != r0) goto L2d
            x7.u r0 = new x7.u
            r0.<init>(r6, r4)
            java.lang.Object r4 = s7.z.K(r0, r0, r5)
            goto L91
        L2d:
            c7.f r1 = c7.f.f2742s
            c7.h r3 = r4.f(r1)
            c7.h r0 = r0.f(r1)
            boolean r0 = v4.d.c(r3, r0)
            if (r0 == 0) goto L57
            s7.t1 r0 = new s7.t1
            r0.<init>(r6, r4)
            r4 = 0
            c7.j r6 = r0.f8598u
            java.lang.Object r4 = x7.a.e(r6, r4)
            java.lang.Object r5 = s7.z.K(r0, r0, r5)     // Catch: java.lang.Throwable -> L52
            x7.a.b(r6, r4)
            r4 = r5
            goto L91
        L52:
            r5 = move-exception
            x7.a.b(r6, r4)
            throw r5
        L57:
            s7.f0 r0 = new s7.f0
            r0.<init>(r6, r4)
            v4.d.k0(r5, r0, r0)
        L5f:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = s7.f0.f8614w
            int r5 = r4.get(r0)
            if (r5 == 0) goto L88
            r4 = 2
            if (r5 != r4) goto L7c
            java.lang.Object r4 = r0.M()
            java.lang.Object r4 = s7.z.M(r4)
            boolean r5 = r4 instanceof s7.p
            if (r5 != 0) goto L77
            goto L91
        L77:
            s7.p r4 = (s7.p) r4
            java.lang.Throwable r4 = r4.f8648a
            throw r4
        L7c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Already suspended"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L88:
            r5 = 1
            boolean r4 = r4.compareAndSet(r0, r2, r5)
            if (r4 == 0) goto L5f
            d7.a r4 = d7.a.f4017s
        L91:
            return r4
    }
}
