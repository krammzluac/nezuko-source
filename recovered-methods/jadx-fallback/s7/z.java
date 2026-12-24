package s7;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8678a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8679b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8680c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8681d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8682e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8683f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8684g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8685h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final s7.k0 f8686i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final s7.k0 f8687j = null;

    static {
            androidx.emoji2.text.r r0 = new androidx.emoji2.text.r
            java.lang.String r1 = "RESUME_TOKEN"
            r2 = 1
            r0.<init>(r2, r1)
            s7.z.f8678a = r0
            androidx.emoji2.text.r r0 = new androidx.emoji2.text.r
            r1 = 1
            java.lang.String r2 = "REMOVED_TASK"
            r0.<init>(r1, r2)
            s7.z.f8679b = r0
            androidx.emoji2.text.r r0 = new androidx.emoji2.text.r
            java.lang.String r2 = "CLOSED_EMPTY"
            r0.<init>(r1, r2)
            s7.z.f8680c = r0
            androidx.emoji2.text.r r0 = new androidx.emoji2.text.r
            r1 = 1
            java.lang.String r2 = "COMPLETING_ALREADY"
            r0.<init>(r1, r2)
            s7.z.f8681d = r0
            androidx.emoji2.text.r r0 = new androidx.emoji2.text.r
            java.lang.String r2 = "COMPLETING_WAITING_CHILDREN"
            r0.<init>(r1, r2)
            s7.z.f8682e = r0
            androidx.emoji2.text.r r0 = new androidx.emoji2.text.r
            java.lang.String r2 = "COMPLETING_RETRY"
            r0.<init>(r1, r2)
            s7.z.f8683f = r0
            androidx.emoji2.text.r r0 = new androidx.emoji2.text.r
            java.lang.String r2 = "TOO_LATE_TO_CANCEL"
            r0.<init>(r1, r2)
            s7.z.f8684g = r0
            androidx.emoji2.text.r r0 = new androidx.emoji2.text.r
            java.lang.String r2 = "SEALED"
            r0.<init>(r1, r2)
            s7.z.f8685h = r0
            s7.k0 r0 = new s7.k0
            r2 = 0
            r0.<init>(r2)
            s7.z.f8686i = r0
            s7.k0 r0 = new s7.k0
            r0.<init>(r1)
            s7.z.f8687j = r0
            return
    }

    public static final s7.e0 A(c7.j r1) {
            c7.f r0 = c7.f.f2742s
            c7.h r1 = r1.f(r0)
            boolean r0 = r1 instanceof s7.e0
            if (r0 == 0) goto Ld
            s7.e0 r1 = (s7.e0) r1
            goto Le
        Ld:
            r1 = 0
        Le:
            if (r1 != 0) goto L12
            s7.e0 r1 = s7.b0.f8601a
        L12:
            return r1
    }

    public static final java.lang.String B(java.lang.Object r0) {
            int r0 = java.lang.System.identityHashCode(r0)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            return r0
    }

    public static final s7.x0 C(c7.j r3) {
            s7.v r0 = s7.v.f8670t
            c7.h r0 = r3.f(r0)
            s7.x0 r0 = (s7.x0) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Current context doesn't contain Job in it: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final void D(c7.j r3, java.lang.Throwable r4) {
            s7.v r0 = s7.v.f8669s     // Catch: java.lang.Throwable -> Le
            c7.h r0 = r3.f(r0)     // Catch: java.lang.Throwable -> Le
            s7.w r0 = (s7.w) r0     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            r0.e(r3, r4)     // Catch: java.lang.Throwable -> Le
            return
        Le:
            r0 = move-exception
            goto L14
        L10:
            E(r3, r4)
            return
        L14:
            if (r4 != r0) goto L17
            goto L22
        L17:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Exception while trying to handle coroutine exception"
            r1.<init>(r2, r0)
            i8.d.b(r1, r4)
            r4 = r1
        L22:
            E(r3, r4)
            return
    }

    public static final void E(c7.j r4, java.lang.Throwable r5) {
            java.util.Collection r0 = x7.f.f10647a
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L31
            java.lang.Object r1 = r0.next()
            s7.w r1 = (s7.w) r1
            r1.e(r4, r5)     // Catch: java.lang.Throwable -> L16
            goto L6
        L16:
            r1 = move-exception
            if (r5 != r1) goto L1b
            r2 = r5
            goto L25
        L1b:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Exception while trying to handle coroutine exception"
            r2.<init>(r3, r1)
            i8.d.b(r2, r5)
        L25:
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r3 = r1.getUncaughtExceptionHandler()
            r3.uncaughtException(r1, r2)
            goto L6
        L31:
            x7.g r0 = new x7.g     // Catch: java.lang.Throwable -> L39
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L39
            i8.d.b(r5, r0)     // Catch: java.lang.Throwable -> L39
        L39:
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r0 = r4.getUncaughtExceptionHandler()
            r0.uncaughtException(r4, r5)
            return
    }

    public static final boolean F(c7.j r1) {
            s7.v r0 = s7.v.f8670t
            c7.h r1 = r1.f(r0)
            s7.x0 r1 = (s7.x0) r1
            if (r1 == 0) goto Lf
            boolean r1 = r1.b()
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
    }

    public static final n0.o G(n0.o r1, float r2) {
            java.lang.String r0 = "$this$padding"
            v4.d.m(r1, r0)
            u.e0 r0 = new u.e0
            r0.<init>(r2, r2, r2, r2)
            n0.o r1 = r1.c(r0)
            return r1
    }

    public static final n0.o H(n0.o r1, float r2, float r3) {
            java.lang.String r0 = "$this$padding"
            v4.d.m(r1, r0)
            u.e0 r0 = new u.e0
            r0.<init>(r2, r3, r2, r3)
            n0.o r1 = r1.c(r0)
            return r1
    }

    public static final int I(m8.r r4, int r5) {
            java.lang.String r0 = "$this$segment"
            v4.d.m(r4, r0)
            int r5 = r5 + 1
            byte[][] r0 = r4.f6596w
            int r0 = r0.length
            java.lang.String r1 = "$this$binarySearch"
            int[] r4 = r4.f6597x
            v4.d.m(r4, r1)
            int r0 = r0 + (-1)
            r1 = 0
        L14:
            if (r1 > r0) goto L28
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            r3 = r4[r2]
            if (r3 >= r5) goto L22
            int r2 = r2 + 1
            r1 = r2
            goto L14
        L22:
            if (r3 <= r5) goto L2b
            int r2 = r2 + (-1)
            r0 = r2
            goto L14
        L28:
            int r4 = -r1
            int r2 = r4 + (-1)
        L2b:
            if (r2 < 0) goto L2e
            goto L2f
        L2e:
            int r2 = ~r2
        L2f:
            return r2
    }

    public static final long J(float r2, long r3) {
            float r0 = r0.a.b(r3)
            float r0 = r0 - r2
            r1 = 0
            float r0 = java.lang.Math.max(r1, r0)
            float r3 = r0.a.c(r3)
            float r3 = r3 - r2
            float r2 = java.lang.Math.max(r1, r3)
            long r2 = c(r0, r2)
            return r2
    }

    public static final java.lang.Object K(x7.u r1, x7.u r2, i7.e r3) {
            r0 = 2
            j7.v.e(r0, r3)     // Catch: java.lang.Throwable -> L9
            java.lang.Object r2 = r3.invoke(r2, r1)     // Catch: java.lang.Throwable -> L9
            goto L11
        L9:
            r2 = move-exception
            s7.p r3 = new s7.p
            r0 = 0
            r3.<init>(r2, r0)
            r2 = r3
        L11:
            d7.a r3 = d7.a.f4017s
            if (r2 != r3) goto L16
            goto L27
        L16:
            java.lang.Object r1 = r1.T(r2)
            androidx.emoji2.text.r r2 = s7.z.f8682e
            if (r1 != r2) goto L1f
            goto L27
        L1f:
            boolean r2 = r1 instanceof s7.p
            if (r2 != 0) goto L28
            java.lang.Object r3 = M(r1)
        L27:
            return r3
        L28:
            s7.p r1 = (s7.p) r1
            java.lang.Throwable r1 = r1.f8648a
            throw r1
    }

    public static final java.lang.String L(c7.e r3) {
            boolean r0 = r3 instanceof x7.h
            if (r0 == 0) goto L9
            java.lang.String r3 = r3.toString()
            goto L4f
        L9:
            r0 = 64
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L22
            r1.<init>()     // Catch: java.lang.Throwable -> L22
            r1.append(r3)     // Catch: java.lang.Throwable -> L22
            r1.append(r0)     // Catch: java.lang.Throwable -> L22
            java.lang.String r2 = B(r3)     // Catch: java.lang.Throwable -> L22
            r1.append(r2)     // Catch: java.lang.Throwable -> L22
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L22
            goto L27
        L22:
            r1 = move-exception
            y6.f r1 = w4.c6.i(r1)
        L27:
            java.lang.Throwable r2 = y6.g.a(r1)
            if (r2 != 0) goto L2e
            goto L4c
        L2e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Class r2 = r3.getClass()
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            r1.append(r0)
            java.lang.String r3 = B(r3)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
        L4c:
            r3 = r1
            java.lang.String r3 = (java.lang.String) r3
        L4f:
            return r3
    }

    public static final java.lang.Object M(java.lang.Object r1) {
            boolean r0 = r1 instanceof s7.v0
            if (r0 == 0) goto L8
            r0 = r1
            s7.v0 r0 = (s7.v0) r0
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 == 0) goto L11
            s7.u0 r0 = r0.f8671a
            if (r0 != 0) goto L10
            goto L11
        L10:
            r1 = r0
        L11:
            return r1
    }

    public static final o.m N(o.l r2) {
            if (r2 == 0) goto L9
            o.m r0 = new o.m
            r1 = 0
            r0.<init>(r1, r2)
            return r0
        L9:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "receiver$0"
            java.lang.String r0 = v4.d.A(r0)
            r2.<init>(r0)
            java.lang.Class<v4.d> r0 = v4.d.class
            java.lang.String r0 = r0.getName()
            v4.d.i0(r0, r2)
            throw r2
    }

    public static final void a(java.lang.String r25, n0.o r26, k1.z r27, i7.c r28, int r29, boolean r30, int r31, int r32, c0.m r33, int r34, int r35) {
            r1 = r25
            r9 = r34
            r10 = r35
            java.lang.String r0 = "text"
            v4.d.m(r1, r0)
            r0 = r33
            c0.d0 r0 = (c0.d0) r0
            r2 = 1542716361(0x5bf3fbc9, float:1.3735052E17)
            r0.V(r2)
            r2 = r10 & 1
            if (r2 == 0) goto L1c
            r2 = r9 | 6
            goto L2c
        L1c:
            r2 = r9 & 14
            if (r2 != 0) goto L2b
            boolean r2 = r0.e(r1)
            if (r2 == 0) goto L28
            r2 = 4
            goto L29
        L28:
            r2 = 2
        L29:
            r2 = r2 | r9
            goto L2c
        L2b:
            r2 = r9
        L2c:
            r3 = r10 & 2
            if (r3 == 0) goto L35
            r2 = r2 | 48
        L32:
            r4 = r26
            goto L47
        L35:
            r4 = r9 & 112(0x70, float:1.57E-43)
            if (r4 != 0) goto L32
            r4 = r26
            boolean r5 = r0.e(r4)
            if (r5 == 0) goto L44
            r5 = 32
            goto L46
        L44:
            r5 = 16
        L46:
            r2 = r2 | r5
        L47:
            r5 = r10 & 4
            if (r5 == 0) goto L50
            r2 = r2 | 384(0x180, float:5.38E-43)
        L4d:
            r6 = r27
            goto L62
        L50:
            r6 = r9 & 896(0x380, float:1.256E-42)
            if (r6 != 0) goto L4d
            r6 = r27
            boolean r7 = r0.e(r6)
            if (r7 == 0) goto L5f
            r7 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r7 = 128(0x80, float:1.8E-43)
        L61:
            r2 = r2 | r7
        L62:
            r7 = r10 & 8
            if (r7 == 0) goto L6b
            r2 = r2 | 3072(0xc00, float:4.305E-42)
        L68:
            r8 = r28
            goto L7d
        L6b:
            r8 = r9 & 7168(0x1c00, float:1.0045E-41)
            if (r8 != 0) goto L68
            r8 = r28
            boolean r11 = r0.g(r8)
            if (r11 == 0) goto L7a
            r11 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r11 = 1024(0x400, float:1.435E-42)
        L7c:
            r2 = r2 | r11
        L7d:
            r11 = r10 & 16
            if (r11 == 0) goto L86
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
        L83:
            r12 = r29
            goto L9a
        L86:
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r9
            if (r12 != 0) goto L83
            r12 = r29
            boolean r13 = r0.c(r12)
            if (r13 == 0) goto L97
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L99
        L97:
            r13 = 8192(0x2000, float:1.148E-41)
        L99:
            r2 = r2 | r13
        L9a:
            r13 = r10 & 32
            if (r13 == 0) goto La4
            r14 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 | r14
        La1:
            r14 = r30
            goto Lb7
        La4:
            r14 = 458752(0x70000, float:6.42848E-40)
            r14 = r14 & r9
            if (r14 != 0) goto La1
            r14 = r30
            boolean r15 = r0.f(r14)
            if (r15 == 0) goto Lb4
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb6
        Lb4:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb6:
            r2 = r2 | r15
        Lb7:
            r15 = r10 & 64
            if (r15 == 0) goto Lc2
            r16 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 | r16
            r4 = r31
            goto Ld7
        Lc2:
            r16 = 3670016(0x380000, float:5.142788E-39)
            r16 = r9 & r16
            r4 = r31
            if (r16 != 0) goto Ld7
            boolean r16 = r0.c(r4)
            if (r16 == 0) goto Ld3
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld5
        Ld3:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld5:
            r2 = r2 | r16
        Ld7:
            r4 = r10 & 128(0x80, float:1.8E-43)
            if (r4 == 0) goto Le2
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r2 = r2 | r16
            r6 = r32
            goto Lf7
        Le2:
            r16 = 29360128(0x1c00000, float:7.052966E-38)
            r16 = r9 & r16
            r6 = r32
            if (r16 != 0) goto Lf7
            boolean r16 = r0.c(r6)
            if (r16 == 0) goto Lf3
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf5
        Lf3:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Lf5:
            r2 = r2 | r16
        Lf7:
            r16 = 23967451(0x16db6db, float:4.3661218E-38)
            r2 = r2 & r16
            r6 = 4793490(0x492492, float:6.71711E-39)
            if (r2 != r6) goto L118
            boolean r2 = r0.x()
            if (r2 != 0) goto L108
            goto L118
        L108:
            r0.P()
            r2 = r26
            r3 = r27
            r7 = r31
            r4 = r8
            r5 = r12
            r6 = r14
            r8 = r32
            goto L2ee
        L118:
            n0.l r2 = n0.l.f6638s
            if (r3 == 0) goto L11e
            r3 = r2
            goto L120
        L11e:
            r3 = r26
        L120:
            if (r5 == 0) goto L125
            k1.z r5 = k1.z.f5892d
            goto L127
        L125:
            r5 = r27
        L127:
            if (r7 == 0) goto L12c
            x.a r6 = x.a.f10500s
            goto L12d
        L12c:
            r6 = r8
        L12d:
            if (r11 == 0) goto L130
            r12 = 1
        L130:
            if (r13 == 0) goto L133
            r14 = 1
        L133:
            if (r15 == 0) goto L139
            r11 = 2147483647(0x7fffffff, float:NaN)
            goto L13b
        L139:
            r11 = r31
        L13b:
            if (r4 == 0) goto L13f
            r4 = 1
            goto L141
        L13f:
            r4 = r32
        L141:
            q4.a.J0(r4, r11)
            c0.x0 r13 = y.b.f10689a
            java.lang.Object r13 = r0.k(r13)
            a2.a.v(r13)
            c0.t2 r13 = androidx.compose.ui.platform.f1.f973e
            java.lang.Object r15 = r0.k(r13)
            w1.b r15 = (w1.b) r15
            c0.t2 r7 = androidx.compose.ui.platform.f1.f976h
            java.lang.Object r7 = r0.k(r7)
            p1.d r7 = (p1.d) r7
            r8 = 959238681(0x392cd219, float:1.6481466E-4)
            r0.U(r8)
            r8 = 0
            r0.q(r8)
            r8 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.U(r8)
            java.lang.Object r8 = r0.A()
            s5.e r9 = c0.l.f2533s
            if (r8 != r9) goto L1a2
            x.i r8 = new x.i
            x.l r9 = new x.l
            k1.c r10 = new k1.c
            r10.<init>(r1)
            r29 = r13
            x.j r13 = new x.j
            r16 = r13
            r17 = r10
            r18 = r5
            r19 = r11
            r20 = r4
            r21 = r14
            r22 = r12
            r23 = r15
            r24 = r7
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24)
            r9.<init>(r13)
            r8.<init>(r9)
            r0.e0(r8)
        L1a0:
            r9 = 0
            goto L1a5
        L1a2:
            r29 = r13
            goto L1a0
        L1a5:
            r0.q(r9)
            x.i r8 = (x.i) r8
            x.l r9 = r8.f10521a
            boolean r10 = r0.L
            if (r10 != 0) goto L233
            x.j r10 = r9.f10539b
            java.lang.String r13 = "current"
            v4.d.m(r10, r13)
            java.lang.String r13 = "style"
            v4.d.m(r5, r13)
            java.lang.String r13 = "density"
            v4.d.m(r15, r13)
            java.lang.String r13 = "fontFamilyResolver"
            v4.d.m(r7, r13)
            k1.c r13 = r10.f10526a
            java.lang.String r13 = r13.f5765s
            boolean r13 = v4.d.c(r13, r1)
            if (r13 == 0) goto L1f8
            k1.z r13 = r10.f10527b
            boolean r13 = v4.d.c(r13, r5)
            if (r13 == 0) goto L1f8
            boolean r13 = r10.f10530e
            if (r13 != r14) goto L1f8
            int r13 = r10.f10531f
            boolean r13 = s4.h.y(r13, r12)
            if (r13 == 0) goto L1f8
            int r13 = r10.f10528c
            if (r13 != r11) goto L1f8
            int r13 = r10.f10529d
            if (r13 != r4) goto L1f8
            w1.b r13 = r10.f10532g
            boolean r13 = v4.d.c(r13, r15)
            if (r13 == 0) goto L1f8
            p1.d r13 = r10.f10533h
            if (r13 == r7) goto L215
        L1f8:
            k1.c r10 = new k1.c
            r10.<init>(r1)
            x.j r13 = new x.j
            r16 = r13
            r17 = r10
            r18 = r5
            r19 = r11
            r20 = r4
            r21 = r14
            r22 = r12
            r23 = r15
            r24 = r7
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24)
            r10 = r13
        L215:
            x.j r7 = r9.f10539b
            if (r7 != r10) goto L21a
            goto L233
        L21a:
            y6.l r7 = y6.l.f10897a
            c0.m1 r13 = r9.f10542e
            r13.a(r7)
            r9.f10539b = r10
            r.p r7 = new r.p
            k1.c r10 = r10.f10526a
            r13 = 8
            r7.<init>(r10, r13, r8)
            r10 = 0
            n0.o r7 = q4.a.v0(r2, r10, r7)
            r8.f10524d = r7
        L233:
            r9.getClass()
            java.lang.String r7 = "<set-?>"
            v4.d.m(r6, r7)
            r9.f10538a = r6
            r8.f10525e = r2
            r2 = 959240076(0x392cd78c, float:1.6483496E-4)
            r0.U(r2)
            r2 = 0
            r0.q(r2)
            x.j r2 = r9.f10539b
            k1.z r7 = r2.f10527b
            java.lang.String r9 = "<this>"
            n0.o r10 = r8.f10523c
            v4.d.m(r10, r9)
            java.lang.String r9 = "textStyle"
            v4.d.m(r7, r9)
            androidx.compose.ui.platform.t r9 = androidx.compose.ui.platform.t.M
            x.f r13 = new x.f
            int r2 = r2.f10529d
            r15 = 2147483647(0x7fffffff, float:NaN)
            r13.<init>(r2, r15, r7)
            n0.o r2 = j7.h.m(r10, r9, r13)
            n0.o r7 = r8.f10524d
            n0.o r2 = r2.c(r7)
            n0.o r7 = r8.f10525e
            n0.o r2 = r2.c(r7)
            n0.o r2 = r3.c(r2)
            r7 = 544976794(0x207baf9a, float:2.1318629E-19)
            r0.U(r7)
            r7 = r29
            java.lang.Object r7 = r0.k(r7)
            w1.b r7 = (w1.b) r7
            c0.t2 r9 = androidx.compose.ui.platform.f1.f979k
            java.lang.Object r9 = r0.k(r9)
            w1.i r9 = (w1.i) r9
            c0.t2 r10 = androidx.compose.ui.platform.f1.f984p
            java.lang.Object r10 = r0.k(r10)
            androidx.compose.ui.platform.h2 r10 = (androidx.compose.ui.platform.h2) r10
            n0.o r2 = j7.h.r(r0, r2)
            g1.l r13 = g1.m.f4551k
            r13.getClass()
            g1.k r13 = g1.l.f4535b
            r15 = 1405779621(0x53ca7ea5, float:1.7394163E12)
            r0.U(r15)
            c0.e r15 = r0.f2429a
            boolean r15 = r15 instanceof c0.e
            if (r15 == 0) goto L304
            r0.W()
            boolean r15 = r0.L
            if (r15 == 0) goto L2be
            x.c r15 = new x.c
            r15.<init>(r13)
            r0.l(r15)
            goto L2c1
        L2be:
            r0.g0()
        L2c1:
            g1.j r13 = g1.l.f4538e
            p.d r8 = r8.f10522b
            c0.e0.G(r0, r8, r13)
            g1.j r8 = g1.l.f4537d
            c0.e0.G(r0, r7, r8)
            g1.j r7 = g1.l.f4539f
            c0.e0.G(r0, r9, r7)
            g1.j r7 = g1.l.f4540g
            c0.e0.G(r0, r10, r7)
            g1.j r7 = g1.l.f4536c
            c0.e0.G(r0, r2, r7)
            r2 = 1
            r0.q(r2)
            r2 = 0
            r0.q(r2)
            r0.q(r2)
            r2 = r3
            r8 = r4
            r3 = r5
            r4 = r6
            r7 = r11
            r5 = r12
            r6 = r14
        L2ee:
            c0.u1 r11 = r0.s()
            if (r11 != 0) goto L2f5
            goto L303
        L2f5:
            x.b r12 = new x.b
            r0 = r12
            r1 = r25
            r9 = r34
            r10 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f2632d = r12
        L303:
            return
        L304:
            c0.e0.w()
            r0 = 0
            throw r0
    }

    public static u7.c b(int r4, u7.a r5, int r6) {
            r0 = r6 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r4 = 0
        L6:
            r6 = r6 & 2
            u7.a r0 = u7.a.f9016s
            if (r6 == 0) goto Ld
            r5 = r0
        Ld:
            r6 = -2
            r2 = 1
            r3 = 0
            if (r4 == r6) goto L56
            r6 = -1
            if (r4 == r6) goto L40
            if (r4 == 0) goto L31
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r6) goto L2b
            if (r5 != r0) goto L24
            u7.c r5 = new u7.c
            r5.<init>(r3, r4)
            goto L6b
        L24:
            u7.m r6 = new u7.m
            r6.<init>(r4, r5, r3)
            r5 = r6
            goto L6b
        L2b:
            u7.c r5 = new u7.c
            r5.<init>(r3, r6)
            goto L6b
        L31:
            if (r5 != r0) goto L3a
            u7.c r4 = new u7.c
            r4.<init>(r3, r1)
        L38:
            r5 = r4
            goto L6b
        L3a:
            u7.m r4 = new u7.m
            r4.<init>(r2, r5, r3)
            goto L38
        L40:
            if (r5 != r0) goto L4a
            u7.m r5 = new u7.m
            u7.a r4 = u7.a.f9017t
            r5.<init>(r2, r4, r3)
            goto L6b
        L4a:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "CONFLATED capacity cannot be used with non-default onBufferOverflow"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L56:
            if (r5 != r0) goto L65
            u7.c r4 = new u7.c
            u7.f r5 = u7.g.f9051q
            r5.getClass()
            int r5 = u7.f.f9050b
            r4.<init>(r3, r5)
            goto L38
        L65:
            u7.m r4 = new u7.m
            r4.<init>(r2, r5, r3)
            goto L38
        L6b:
            return r5
    }

    public static final long c(float r4, float r5) {
            int r4 = java.lang.Float.floatToIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            int r0 = r0.a.f7778b
            return r4
    }

    public static final void d(n0.o r10, float r11, long r12, c0.m r14, int r15, int r16) {
            r5 = r15
            r0 = r14
            c0.d0 r0 = (c0.d0) r0
            r1 = 1562471785(0x5d216d69, float:7.270043E17)
            r0.V(r1)
            r1 = r16 & 1
            if (r1 == 0) goto L13
            r2 = r5 | 6
            r3 = r2
            r2 = r10
            goto L25
        L13:
            r2 = r5 & 14
            if (r2 != 0) goto L23
            r2 = r10
            boolean r3 = r0.e(r10)
            if (r3 == 0) goto L20
            r3 = 4
            goto L21
        L20:
            r3 = 2
        L21:
            r3 = r3 | r5
            goto L25
        L23:
            r2 = r10
            r3 = r5
        L25:
            r4 = r16 & 2
            if (r4 == 0) goto L2d
            r3 = r3 | 48
        L2b:
            r6 = r11
            goto L3e
        L2d:
            r6 = r5 & 112(0x70, float:1.57E-43)
            if (r6 != 0) goto L2b
            r6 = r11
            boolean r7 = r0.b(r11)
            if (r7 == 0) goto L3b
            r7 = 32
            goto L3d
        L3b:
            r7 = 16
        L3d:
            r3 = r3 | r7
        L3e:
            r7 = r5 & 896(0x380, float:1.256E-42)
            if (r7 != 0) goto L55
            r7 = r16 & 4
            if (r7 != 0) goto L50
            r7 = r12
            boolean r9 = r0.d(r12)
            if (r9 == 0) goto L51
            r9 = 256(0x100, float:3.59E-43)
            goto L53
        L50:
            r7 = r12
        L51:
            r9 = 128(0x80, float:1.8E-43)
        L53:
            r3 = r3 | r9
            goto L56
        L55:
            r7 = r12
        L56:
            r3 = r3 & 731(0x2db, float:1.024E-42)
            r9 = 146(0x92, float:2.05E-43)
            if (r3 != r9) goto L6b
            boolean r3 = r0.x()
            if (r3 != 0) goto L63
            goto L6b
        L63:
            r0.P()
            r1 = r2
            r2 = r6
        L68:
            r3 = r7
            goto Ldb
        L6b:
            r0.R()
            r3 = r5 & 1
            r9 = 0
            if (r3 == 0) goto L80
            boolean r3 = r0.w()
            if (r3 == 0) goto L7a
            goto L80
        L7a:
            r0.P()
            r1 = r2
            r2 = r6
            goto La4
        L80:
            if (r1 == 0) goto L85
            n0.l r1 = n0.l.f6638s
            goto L86
        L85:
            r1 = r2
        L86:
            if (r4 == 0) goto L8b
            float r2 = androidx.compose.material3.h.f778a
            goto L8c
        L8b:
            r2 = r6
        L8c:
            r3 = r16 & 4
            if (r3 == 0) goto La4
            float r3 = androidx.compose.material3.h.f778a
            r3 = 77461041(0x49df631, float:3.7136614E-36)
            r0.U(r3)
            float r3 = b0.c.f2032a
            r3 = 19
            long r3 = androidx.compose.material3.e.c(r3, r0)
            r0.q(r9)
            r7 = r3
        La4:
            r0.r()
            r3 = 1232935509(0x497d1a55, float:1036709.3)
            r0.U(r3)
            r3 = 0
            boolean r3 = w1.d.a(r2, r3)
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r3 == 0) goto Lc5
            c0.t2 r3 = androidx.compose.ui.platform.f1.f973e
            java.lang.Object r3 = r0.k(r3)
            w1.b r3 = (w1.b) r3
            float r3 = r3.getDensity()
            float r3 = r4 / r3
            goto Lc6
        Lc5:
            r3 = r2
        Lc6:
            r0.q(r9)
            n0.o r4 = u.k0.b(r1, r4)
            n0.o r3 = u.k0.c(r4, r3)
            r.l0 r4 = s0.z.f8414a
            n0.o r3 = j7.h.l(r3, r7, r4)
            u.o.a(r3, r0, r9)
            goto L68
        Ldb:
            c0.u1 r7 = r0.s()
            if (r7 != 0) goto Le2
            goto Led
        Le2:
            androidx.compose.material3.i r8 = new androidx.compose.material3.i
            r0 = r8
            r5 = r15
            r6 = r16
            r0.<init>(r1, r2, r3, r5, r6)
            r7.f2632d = r8
        Led:
            return
    }

    public static final void e(java.lang.String r19, float r20, float r21, float r22, float r23, float r24, float r25, float r26, java.util.List r27, i7.e r28, c0.m r29, int r30, int r31) {
            r10 = r28
            r11 = r30
            r12 = r31
            java.lang.String r0 = "content"
            v4.d.m(r10, r0)
            r0 = r29
            c0.d0 r0 = (c0.d0) r0
            r1 = -213417674(0xfffffffff3478136, float:-1.5806393E31)
            r0.V(r1)
            r1 = r12 & 1
            if (r1 == 0) goto L1f
            r2 = r11 | 6
            r3 = r2
            r2 = r19
            goto L33
        L1f:
            r2 = r11 & 14
            if (r2 != 0) goto L30
            r2 = r19
            boolean r3 = r0.e(r2)
            if (r3 == 0) goto L2d
            r3 = 4
            goto L2e
        L2d:
            r3 = 2
        L2e:
            r3 = r3 | r11
            goto L33
        L30:
            r2 = r19
            r3 = r11
        L33:
            r4 = r12 & 2
            if (r4 == 0) goto L3c
            r3 = r3 | 48
        L39:
            r5 = r20
            goto L4e
        L3c:
            r5 = r11 & 112(0x70, float:1.57E-43)
            if (r5 != 0) goto L39
            r5 = r20
            boolean r6 = r0.b(r5)
            if (r6 == 0) goto L4b
            r6 = 32
            goto L4d
        L4b:
            r6 = 16
        L4d:
            r3 = r3 | r6
        L4e:
            r6 = r12 & 4
            if (r6 == 0) goto L57
            r3 = r3 | 384(0x180, float:5.38E-43)
        L54:
            r8 = r21
            goto L69
        L57:
            r8 = r11 & 896(0x380, float:1.256E-42)
            if (r8 != 0) goto L54
            r8 = r21
            boolean r9 = r0.b(r8)
            if (r9 == 0) goto L66
            r9 = 256(0x100, float:3.59E-43)
            goto L68
        L66:
            r9 = 128(0x80, float:1.8E-43)
        L68:
            r3 = r3 | r9
        L69:
            r9 = r12 & 8
            if (r9 == 0) goto L72
            r3 = r3 | 3072(0xc00, float:4.305E-42)
        L6f:
            r13 = r22
            goto L84
        L72:
            r13 = r11 & 7168(0x1c00, float:1.0045E-41)
            if (r13 != 0) goto L6f
            r13 = r22
            boolean r14 = r0.b(r13)
            if (r14 == 0) goto L81
            r14 = 2048(0x800, float:2.87E-42)
            goto L83
        L81:
            r14 = 1024(0x400, float:1.435E-42)
        L83:
            r3 = r3 | r14
        L84:
            r14 = r12 & 16
            if (r14 == 0) goto L8d
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
        L8a:
            r15 = r23
            goto La2
        L8d:
            r15 = 57344(0xe000, float:8.0356E-41)
            r15 = r15 & r11
            if (r15 != 0) goto L8a
            r15 = r23
            boolean r16 = r0.b(r15)
            if (r16 == 0) goto L9e
            r16 = 16384(0x4000, float:2.2959E-41)
            goto La0
        L9e:
            r16 = 8192(0x2000, float:1.148E-41)
        La0:
            r3 = r3 | r16
        La2:
            r16 = r12 & 32
            if (r16 == 0) goto Lad
            r17 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 | r17
            r7 = r24
            goto Lc2
        Lad:
            r17 = 458752(0x70000, float:6.42848E-40)
            r17 = r11 & r17
            r7 = r24
            if (r17 != 0) goto Lc2
            boolean r17 = r0.b(r7)
            if (r17 == 0) goto Lbe
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lc0
        Lbe:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lc0:
            r3 = r3 | r17
        Lc2:
            r17 = r12 & 64
            if (r17 == 0) goto Lcd
            r18 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 | r18
            r2 = r25
            goto Le2
        Lcd:
            r18 = 3670016(0x380000, float:5.142788E-39)
            r18 = r11 & r18
            r2 = r25
            if (r18 != 0) goto Le2
            boolean r18 = r0.b(r2)
            if (r18 == 0) goto Lde
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Le0
        Lde:
            r18 = 524288(0x80000, float:7.34684E-40)
        Le0:
            r3 = r3 | r18
        Le2:
            r2 = r12 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto Led
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            r3 = r3 | r18
            r5 = r26
            goto L102
        Led:
            r18 = 29360128(0x1c00000, float:7.052966E-38)
            r18 = r11 & r18
            r5 = r26
            if (r18 != 0) goto L102
            boolean r18 = r0.b(r5)
            if (r18 == 0) goto Lfe
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto L100
        Lfe:
            r18 = 4194304(0x400000, float:5.877472E-39)
        L100:
            r3 = r3 | r18
        L102:
            r5 = r12 & 256(0x100, float:3.59E-43)
            if (r5 == 0) goto L10a
            r18 = 33554432(0x2000000, float:9.403955E-38)
            r3 = r3 | r18
        L10a:
            r7 = r12 & 512(0x200, float:7.17E-43)
            if (r7 == 0) goto L114
            r7 = 805306368(0x30000000, float:4.656613E-10)
        L110:
            r3 = r3 | r7
        L111:
            r7 = 256(0x100, float:3.59E-43)
            goto L125
        L114:
            r7 = 1879048192(0x70000000, float:1.5845633E29)
            r7 = r7 & r11
            if (r7 != 0) goto L111
            boolean r7 = r0.g(r10)
            if (r7 == 0) goto L122
            r7 = 536870912(0x20000000, float:1.0842022E-19)
            goto L110
        L122:
            r7 = 268435456(0x10000000, float:2.524355E-29)
            goto L110
        L125:
            if (r5 != r7) goto L14c
            r7 = 1533916891(0x5b6db6db, float:6.691062E16)
            r7 = r7 & r3
            r8 = 306783378(0x12492492, float:6.3469493E-28)
            if (r7 != r8) goto L14c
            boolean r7 = r0.x()
            if (r7 != 0) goto L137
            goto L14c
        L137:
            r0.P()
            r1 = r19
            r2 = r20
            r3 = r21
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            r4 = r13
            r5 = r15
            goto L22e
        L14c:
            r0.R()
            r7 = r11 & 1
            r8 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            if (r7 == 0) goto L172
            boolean r7 = r0.w()
            if (r7 == 0) goto L15d
            goto L172
        L15d:
            r0.P()
            if (r5 == 0) goto L163
            r3 = r3 & r8
        L163:
            r1 = r19
            r4 = r20
            r6 = r21
            r9 = r24
            r14 = r25
            r7 = r26
        L16f:
            r2 = r27
            goto L1a6
        L172:
            if (r1 == 0) goto L177
            java.lang.String r1 = ""
            goto L179
        L177:
            r1 = r19
        L179:
            r7 = 0
            if (r4 == 0) goto L17e
            r4 = 0
            goto L180
        L17e:
            r4 = r20
        L180:
            if (r6 == 0) goto L184
            r6 = 0
            goto L186
        L184:
            r6 = r21
        L186:
            if (r9 == 0) goto L189
            r13 = 0
        L189:
            r9 = 1065353216(0x3f800000, float:1.0)
            if (r14 == 0) goto L18f
            r15 = 1065353216(0x3f800000, float:1.0)
        L18f:
            if (r16 == 0) goto L192
            goto L194
        L192:
            r9 = r24
        L194:
            if (r17 == 0) goto L198
            r14 = 0
            goto L19a
        L198:
            r14 = r25
        L19a:
            if (r2 == 0) goto L19d
            goto L19f
        L19d:
            r7 = r26
        L19f:
            if (r5 == 0) goto L16f
            int r2 = w0.b1.f9434a
            z6.q r2 = z6.q.f11103s
            r3 = r3 & r8
        L1a6:
            r0.r()
            w0.y r5 = w0.y.f9587s
            r8 = -548224868(0xffffffffdf52c09c, float:-1.518631E19)
            r0.U(r8)
            c0.e r8 = r0.f2429a
            boolean r8 = r8 instanceof w0.w
            r11 = 0
            if (r8 == 0) goto L244
            r8 = 125(0x7d, float:1.75E-43)
            r12 = 1
            r0.Q(r8, r12, r11, r11)
            r0.f2445q = r12
            boolean r8 = r0.L
            if (r8 == 0) goto L1c8
            r0.l(r5)
            goto L1cb
        L1c8:
            r0.g0()
        L1cb:
            w0.z r5 = w0.z.f9595s
            c0.e0.G(r0, r1, r5)
            java.lang.Float r5 = java.lang.Float.valueOf(r4)
            w0.a0 r8 = w0.a0.f9409s
            c0.e0.G(r0, r5, r8)
            java.lang.Float r5 = java.lang.Float.valueOf(r6)
            w0.b0 r8 = w0.b0.f9433s
            c0.e0.G(r0, r5, r8)
            java.lang.Float r5 = java.lang.Float.valueOf(r13)
            w0.c0 r8 = w0.c0.f9445s
            c0.e0.G(r0, r5, r8)
            java.lang.Float r5 = java.lang.Float.valueOf(r15)
            w0.d0 r8 = w0.d0.f9457s
            c0.e0.G(r0, r5, r8)
            java.lang.Float r5 = java.lang.Float.valueOf(r9)
            w0.e0 r8 = w0.e0.f9473s
            c0.e0.G(r0, r5, r8)
            java.lang.Float r5 = java.lang.Float.valueOf(r14)
            w0.f0 r8 = w0.f0.f9484s
            c0.e0.G(r0, r5, r8)
            java.lang.Float r5 = java.lang.Float.valueOf(r7)
            w0.g0 r8 = w0.g0.f9510s
            c0.e0.G(r0, r5, r8)
            w0.h0 r5 = w0.h0.f9514s
            c0.e0.G(r0, r2, r5)
            int r3 = r3 >> 27
            r3 = r3 & 14
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r10.invoke(r0, r3)
            r0.q(r12)
            r3 = 0
            r0.q(r3)
            r3 = r6
            r8 = r7
            r6 = r9
            r7 = r14
            r5 = r15
            r9 = r2
            r2 = r4
            r4 = r13
        L22e:
            c0.u1 r13 = r0.s()
            if (r13 != 0) goto L235
            goto L243
        L235:
            w0.i0 r14 = new w0.i0
            r0 = r14
            r10 = r28
            r11 = r30
            r12 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f2632d = r14
        L243:
            return
        L244:
            c0.e0.w()
            throw r11
    }

    public static final long f(float r4, float r5) {
            int r4 = java.lang.Float.floatToIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            int r0 = r0.c.f7786e
            return r4
    }

    public static final void g(java.util.List r22, int r23, java.lang.String r24, s0.n r25, float r26, s0.n r27, float r28, float r29, int r30, int r31, float r32, float r33, float r34, float r35, c0.m r36, int r37, int r38, int r39) {
            r1 = r22
            r15 = r39
            java.lang.String r0 = "pathData"
            v4.d.m(r1, r0)
            r0 = r36
            c0.d0 r0 = (c0.d0) r0
            r2 = -1478270750(0xffffffffa7e360e2, float:-6.3110197E-15)
            r0.V(r2)
            r2 = r15 & 2
            if (r2 == 0) goto L1b
            int r2 = w0.b1.f9434a
            r2 = 0
            goto L1d
        L1b:
            r2 = r23
        L1d:
            r4 = r15 & 4
            if (r4 == 0) goto L24
            java.lang.String r4 = ""
            goto L26
        L24:
            r4 = r24
        L26:
            r5 = r15 & 8
            r6 = 0
            if (r5 == 0) goto L2d
            r5 = r6
            goto L2f
        L2d:
            r5 = r25
        L2f:
            r7 = r15 & 16
            if (r7 == 0) goto L36
            r7 = 1065353216(0x3f800000, float:1.0)
            goto L38
        L36:
            r7 = r26
        L38:
            r9 = r15 & 32
            if (r9 == 0) goto L3e
            r9 = r6
            goto L40
        L3e:
            r9 = r27
        L40:
            r10 = r15 & 64
            if (r10 == 0) goto L47
            r10 = 1065353216(0x3f800000, float:1.0)
            goto L49
        L47:
            r10 = r28
        L49:
            r11 = r15 & 128(0x80, float:1.8E-43)
            r12 = 0
            if (r11 == 0) goto L50
            r11 = 0
            goto L52
        L50:
            r11 = r29
        L52:
            r13 = r15 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L5a
            int r13 = w0.b1.f9434a
            r13 = 0
            goto L5c
        L5a:
            r13 = r30
        L5c:
            r14 = r15 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L64
            int r14 = w0.b1.f9434a
            r14 = 0
            goto L66
        L64:
            r14 = r31
        L66:
            r8 = r15 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L6f
            r8 = 1082130432(0x40800000, float:4.0)
            r16 = 1082130432(0x40800000, float:4.0)
            goto L71
        L6f:
            r16 = r32
        L71:
            r8 = r15 & 2048(0x800, float:2.87E-42)
            if (r8 == 0) goto L78
            r17 = 0
            goto L7a
        L78:
            r17 = r33
        L7a:
            r8 = r15 & 4096(0x1000, float:5.74E-42)
            if (r8 == 0) goto L81
            r18 = 1065353216(0x3f800000, float:1.0)
            goto L83
        L81:
            r18 = r34
        L83:
            r8 = r15 & 8192(0x2000, float:1.148E-41)
            if (r8 == 0) goto L8a
            r19 = 0
            goto L8c
        L8a:
            r19 = r35
        L8c:
            w0.j0 r8 = w0.j0.f9536s
            r12 = 1886828752(0x7076b8d0, float:3.0542695E29)
            r0.U(r12)
            c0.e r12 = r0.f2429a
            boolean r12 = r12 instanceof w0.w
            if (r12 == 0) goto L15e
            r12 = 125(0x7d, float:1.75E-43)
            r3 = 1
            r0.Q(r12, r3, r6, r6)
            r0.f2445q = r3
            boolean r6 = r0.L
            if (r6 == 0) goto Lb0
            r.e0 r6 = new r.e0
            r12 = 2
            r6.<init>(r8, r12)
            r0.l(r6)
            goto Lb3
        Lb0:
            r0.g0()
        Lb3:
            w0.p0 r6 = w0.p0.f9559s
            c0.e0.G(r0, r4, r6)
            w0.q0 r6 = w0.q0.f9564s
            c0.e0.G(r0, r1, r6)
            s0.y r6 = new s0.y
            r6.<init>(r2)
            w0.r0 r8 = w0.r0.f9566s
            c0.e0.G(r0, r6, r8)
            w0.s0 r6 = w0.s0.f9568s
            c0.e0.G(r0, r5, r6)
            java.lang.Float r6 = java.lang.Float.valueOf(r7)
            w0.t0 r8 = w0.t0.f9570s
            c0.e0.G(r0, r6, r8)
            w0.u0 r6 = w0.u0.f9573s
            c0.e0.G(r0, r9, r6)
            java.lang.Float r6 = java.lang.Float.valueOf(r10)
            w0.v0 r8 = w0.v0.f9575s
            c0.e0.G(r0, r6, r8)
            java.lang.Float r6 = java.lang.Float.valueOf(r11)
            w0.w0 r8 = w0.w0.f9576s
            c0.e0.G(r0, r6, r8)
            s0.i0 r6 = new s0.i0
            r6.<init>(r14)
            w0.x0 r8 = w0.x0.f9586s
            c0.e0.G(r0, r6, r8)
            s0.h0 r6 = new s0.h0
            r6.<init>(r13)
            w0.k0 r8 = w0.k0.f9539s
            c0.e0.G(r0, r6, r8)
            java.lang.Float r6 = java.lang.Float.valueOf(r16)
            w0.l0 r8 = w0.l0.f9542s
            c0.e0.G(r0, r6, r8)
            java.lang.Float r6 = java.lang.Float.valueOf(r17)
            w0.m0 r8 = w0.m0.f9547s
            c0.e0.G(r0, r6, r8)
            java.lang.Float r6 = java.lang.Float.valueOf(r18)
            w0.n0 r8 = w0.n0.f9554s
            c0.e0.G(r0, r6, r8)
            java.lang.Float r6 = java.lang.Float.valueOf(r19)
            w0.o0 r8 = w0.o0.f9556s
            c0.e0.G(r0, r6, r8)
            r0.q(r3)
            r3 = 0
            r0.q(r3)
            c0.u1 r12 = r0.s()
            if (r12 != 0) goto L132
            goto L15d
        L132:
            w0.y0 r8 = new w0.y0
            r0 = r8
            r1 = r22
            r3 = r4
            r4 = r5
            r5 = r7
            r6 = r9
            r7 = r10
            r10 = r8
            r8 = r11
            r9 = r13
            r13 = r10
            r10 = r14
            r11 = r16
            r14 = r12
            r12 = r17
            r20 = r13
            r13 = r18
            r21 = r14
            r14 = r19
            r15 = r37
            r16 = r38
            r17 = r39
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r1 = r20
            r0 = r21
            r0.f2632d = r1
        L15d:
            return
        L15e:
            c0.e0.w()
            throw r6
    }

    public static final void h(t.m r7, c0.j1 r8, java.util.Map r9, c0.m r10, int r11) {
            java.lang.String r0 = "interactionSource"
            v4.d.m(r7, r0)
            java.lang.String r0 = "pressedInteraction"
            v4.d.m(r8, r0)
            java.lang.String r0 = "currentKeyPressInteractions"
            v4.d.m(r9, r0)
            c0.d0 r10 = (c0.d0) r10
            r0 = 1297229208(0x4d522598, float:2.2035494E8)
            r10.V(r0)
            p.v r0 = new p.v
            r1 = 1
            r0.<init>(r8, r9, r7, r1)
            c0.e0.b(r7, r0, r10)
            c0.u1 r10 = r10.s()
            if (r10 != 0) goto L27
            goto L34
        L27:
            r.u r6 = new r.u
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r10.f2632d = r6
        L34:
            return
    }

    public static final long i(float r4, float r5) {
            int r4 = java.lang.Float.floatToIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            int r0 = r0.f.f7803d
            return r4
    }

    public static final void j(d8.a r4, d8.c r5, java.lang.String r6) {
            androidx.fragment.app.n0 r0 = d8.f.f4043j
            r0.getClass()
            java.util.logging.Logger r0 = d8.f.f4042i
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r5 = r5.f4038f
            r1.append(r5)
            r5 = 32
            r1.append(r5)
            r5 = 1
            java.lang.Object[] r2 = new java.lang.Object[r5]
            r3 = 0
            r2[r3] = r6
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r2, r5)
            java.lang.String r6 = "%-22s"
            java.lang.String r5 = java.lang.String.format(r6, r5)
            java.lang.String r6 = "java.lang.String.format(format, *args)"
            v4.d.l(r5, r6)
            r1.append(r5)
            java.lang.String r5 = ": "
            r1.append(r5)
            java.lang.String r4 = r4.f4029c
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.fine(r4)
            return
    }

    public static final int k(long r6) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r6
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L10
            r0 = 32
            long r6 = r6 >> r0
            goto L11
        L10:
            r0 = 0
        L11:
            r4 = 65535(0xffff, double:3.23786E-319)
            long r4 = r4 & r6
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L1e
            int r0 = r0 + 16
            r1 = 16
            long r6 = r6 >> r1
        L1e:
            r4 = 255(0xff, double:1.26E-321)
            long r4 = r4 & r6
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L2a
            int r0 = r0 + 8
            r1 = 8
            long r6 = r6 >> r1
        L2a:
            r4 = 15
            long r4 = r4 & r6
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L35
            int r0 = r0 + 4
            r1 = 4
            long r6 = r6 >> r1
        L35:
            r4 = 1
            long r4 = r4 & r6
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L3d
            goto L5c
        L3d:
            r4 = 2
            long r4 = r4 & r6
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L47
            int r0 = r0 + 1
            goto L5c
        L47:
            r4 = 4
            long r4 = r4 & r6
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L51
            int r0 = r0 + 2
            goto L5c
        L51:
            r4 = 8
            long r6 = r6 & r4
            int r1 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r1 == 0) goto L5b
            int r0 = r0 + 3
            goto L5c
        L5b:
            r0 = -1
        L5c:
            return r0
    }

    public static final boolean l(int r4, int r5, int r6, byte[] r7, byte[] r8) {
            java.lang.String r0 = "a"
            v4.d.m(r7, r0)
            java.lang.String r0 = "b"
            v4.d.m(r8, r0)
            r0 = 0
            r1 = 0
        Lc:
            if (r1 >= r6) goto L1c
            int r2 = r1 + r4
            r2 = r7[r2]
            int r3 = r1 + r5
            r3 = r8[r3]
            if (r2 == r3) goto L19
            return r0
        L19:
            int r1 = r1 + 1
            goto Lc
        L1c:
            r4 = 1
            return r4
    }

    public static final java.lang.Object m(b1.c0 r7, c7.e r8) {
            boolean r0 = r8 instanceof s.n0
            if (r0 == 0) goto L13
            r0 = r8
            s.n0 r0 = (s.n0) r0
            int r1 = r0.f8179u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8179u = r1
            goto L18
        L13:
            s.n0 r0 = new s.n0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f8178t
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f8179u
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            b1.c0 r7 = r0.f8177s
            w4.c6.w(r8)
            goto L67
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            w4.c6.w(r8)
            java.lang.String r8 = "<this>"
            v4.d.m(r7, r8)
            b1.d0 r8 = r7.f2159x
            b1.i r8 = r8.f2166v
            java.util.List r8 = r8.f2199a
            int r2 = r8.size()
            r5 = 0
        L45:
            if (r5 >= r2) goto L56
            java.lang.Object r6 = r8.get(r5)
            b1.q r6 = (b1.q) r6
            boolean r6 = r6.f2217d
            if (r6 == 0) goto L53
            r8 = 1
            goto L57
        L53:
            int r5 = r5 + 1
            goto L45
        L56:
            r8 = 0
        L57:
            r8 = r8 ^ r3
            if (r8 != 0) goto L80
        L5a:
            b1.j r8 = b1.j.f2203u
            r0.f8177s = r7
            r0.f8179u = r3
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L67
            return r1
        L67:
            b1.i r8 = (b1.i) r8
            java.util.List r8 = r8.f2199a
            int r2 = r8.size()
            r5 = 0
        L70:
            if (r5 >= r2) goto L80
            java.lang.Object r6 = r8.get(r5)
            b1.q r6 = (b1.q) r6
            boolean r6 = r6.f2217d
            if (r6 == 0) goto L7d
            goto L5a
        L7d:
            int r5 = r5 + 1
            goto L70
        L80:
            y6.l r7 = y6.l.f10897a
            return r7
    }

    public static final java.lang.Object n(b1.w r3, i7.e r4, c7.e r5) {
            c7.j r0 = r5.getContext()
            s.o0 r1 = new s.o0
            r2 = 0
            r1.<init>(r0, r4, r2)
            b1.d0 r3 = (b1.d0) r3
            java.lang.Object r3 = r3.i(r1, r5)
            d7.a r4 = d7.a.f4017s
            if (r3 != r4) goto L15
            return r3
        L15:
            y6.l r3 = y6.l.f10897a
            return r3
    }

    public static final int o(int[] r4, int r5) {
            int r0 = r4.length
            int r0 = r0 + (-1)
            r1 = 0
        L4:
            if (r1 > r0) goto L17
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            r3 = r4[r2]
            if (r5 <= r3) goto L11
            int r1 = r2 + 1
            goto L4
        L11:
            if (r5 >= r3) goto L16
            int r0 = r2 + (-1)
            goto L4
        L16:
            return r2
        L17:
            int r1 = r1 + 1
            int r4 = -r1
            return r4
    }

    public static final p.v p(i7.c r2, java.lang.Object r3, c7.j r4) {
            p.v r0 = new p.v
            r1 = 10
            r0.<init>(r2, r3, r4, r1)
            return r0
    }

    public static final n0.o q(n0.o r1, float r2, long r3, w.e r5) {
            java.lang.String r0 = "$this$border"
            v4.d.m(r1, r0)
            s0.g0 r0 = new s0.g0
            r0.<init>(r3)
            androidx.compose.ui.platform.t r3 = androidx.compose.ui.platform.t.M
            r.m r4 = new r.m
            r4.<init>(r2, r0, r5)
            n0.o r1 = j7.h.m(r1, r3, r4)
            return r1
    }

    public static final androidx.fragment.app.q r(i7.c r2, java.lang.Object r3, androidx.fragment.app.q r4) {
            r2.invoke(r3)     // Catch: java.lang.Throwable -> L4
            goto L10
        L4:
            r2 = move-exception
            if (r4 == 0) goto L11
            java.lang.Throwable r0 = r4.getCause()
            if (r0 == r2) goto L11
            i8.d.b(r4, r2)
        L10:
            return r4
        L11:
            androidx.fragment.app.q r4 = new androidx.fragment.app.q
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Exception in undelivered element handler for "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3, r2)
            return r4
    }

    public static final void s(c7.j r1, java.util.concurrent.CancellationException r2) {
            s7.v r0 = s7.v.f8670t
            c7.h r1 = r1.f(r0)
            s7.x0 r1 = (s7.x0) r1
            if (r1 == 0) goto Ld
            r1.a(r2)
        Ld:
            return
    }

    public static final int t(float r2) {
            double r0 = (double) r2
            double r0 = java.lang.Math.ceil(r0)
            float r2 = (float) r0
            int r2 = i8.d.X(r2)
            return r2
    }

    public static final void u(long r5, long r7, long r9) {
            long r0 = r7 | r9
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L13
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 > 0) goto L13
            long r0 = r5 - r7
            int r2 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r2 < 0) goto L13
            return
        L13:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "size="
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = " offset="
            r1.append(r5)
            r1.append(r7)
            java.lang.String r5 = " byteCount="
            r1.append(r5)
            r1.append(r9)
            java.lang.String r5 = r1.toString()
            r0.<init>(r5)
            throw r0
    }

    public static n0.o v(n0.o r7, t.m r8, a0.e r9, boolean r10, i1.c r11, i7.a r12, int r13) {
            r0 = r13 & 4
            if (r0 == 0) goto L7
            r10 = 1
            r6 = 1
            goto L8
        L7:
            r6 = r10
        L8:
            r4 = 0
            r10 = r13 & 16
            if (r10 == 0) goto Le
            r11 = 0
        Le:
            r3 = r11
            java.lang.String r10 = "$this$clickable"
            v4.d.m(r7, r10)
            java.lang.String r10 = "interactionSource"
            v4.d.m(r8, r10)
            java.lang.String r10 = "onClick"
            v4.d.m(r12, r10)
            androidx.compose.ui.platform.t r10 = androidx.compose.ui.platform.t.M
            r.b0 r11 = new r.b0
            r0 = r11
            r1 = r9
            r2 = r8
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            n0.o r7 = j7.h.m(r7, r10, r11)
            return r7
    }

    public static n0.o w(n0.o r4, i7.a r5) {
            java.lang.String r0 = "$this$clickable"
            v4.d.m(r4, r0)
            java.lang.String r0 = "onClick"
            v4.d.m(r5, r0)
            androidx.compose.ui.platform.t r0 = androidx.compose.ui.platform.t.M
            r.v r1 = new r.v
            r2 = 1
            r3 = 0
            r1.<init>(r2, r3, r3, r5)
            n0.o r4 = j7.h.m(r4, r0, r1)
            return r4
    }

    public static final java.lang.Object x(long r4, c7.e r6) {
            y6.l r0 = y6.l.f10897a
            r1 = 0
            int r3 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r3 > 0) goto L9
            return r0
        L9:
            s7.h r1 = new s7.h
            c7.e r6 = v4.d.N(r6)
            r2 = 1
            r1.<init>(r2, r6)
            r1.q()
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 >= 0) goto L28
            c7.j r6 = r1.f8625w
            s7.e0 r6 = A(r6)
            r6.k(r4, r1)
        L28:
            java.lang.Object r4 = r1.p()
            d7.a r5 = d7.a.f4017s
            if (r4 != r5) goto L31
            return r4
        L31:
            return r0
    }

    public static final void y(c7.j r1) {
            s7.v r0 = s7.v.f8670t
            c7.h r1 = r1.f(r0)
            s7.x0 r1 = (s7.x0) r1
            if (r1 == 0) goto L18
            boolean r0 = r1.b()
            if (r0 == 0) goto L11
            goto L18
        L11:
            s7.g1 r1 = (s7.g1) r1
            java.util.concurrent.CancellationException r1 = r1.E()
            throw r1
        L18:
            return
    }

    public static final java.lang.String z(long r12) {
            r0 = -999500000(0xffffffffc46cd720, float:-947.3613)
            long r0 = (long) r0
            java.lang.String r2 = " s "
            r3 = 1000000000(0x3b9aca00, float:0.0047237873)
            r4 = 500000000(0x1dcd6500, float:5.436748E-21)
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 > 0) goto L24
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r4 = (long) r4
            long r12 = r12 - r4
        L17:
            long r3 = (long) r3
            long r12 = r12 / r3
            r0.append(r12)
            r0.append(r2)
        L1f:
            java.lang.String r12 = r0.toString()
            goto L86
        L24:
            r0 = -999500(0xfffffffffff0bfb4, float:NaN)
            long r0 = (long) r0
            java.lang.String r5 = " ms"
            r6 = 1000000(0xf4240, float:1.401298E-39)
            r7 = 500000(0x7a120, float:7.00649E-40)
            int r8 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r8 > 0) goto L44
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r1 = (long) r7
            long r12 = r12 - r1
        L3b:
            long r1 = (long) r6
            long r12 = r12 / r1
            r0.append(r12)
            r0.append(r5)
            goto L1f
        L44:
            r0 = 0
            java.lang.String r8 = " µs"
            r9 = 1000(0x3e8, float:1.401E-42)
            r10 = 500(0x1f4, float:7.0E-43)
            int r11 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r11 > 0) goto L60
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r1 = (long) r10
            long r12 = r12 - r1
        L57:
            long r1 = (long) r9
            long r12 = r12 / r1
            r0.append(r12)
            r0.append(r8)
            goto L1f
        L60:
            r0 = 999500(0xf404c, float:1.400598E-39)
            long r0 = (long) r0
            int r11 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r11 >= 0) goto L70
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r1 = (long) r10
            long r12 = r12 + r1
            goto L57
        L70:
            r0 = 999500000(0x3b9328e0, float:0.0044909567)
            long r0 = (long) r0
            int r8 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            if (r8 >= 0) goto L80
            r0.<init>()
            long r1 = (long) r7
            long r12 = r12 + r1
            goto L3b
        L80:
            r0.<init>()
            long r4 = (long) r4
            long r12 = r12 + r4
            goto L17
        L86:
            r13 = 1
            java.lang.Object[] r0 = new java.lang.Object[r13]
            r1 = 0
            r0[r1] = r12
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r0, r13)
            java.lang.String r13 = "%6s"
            java.lang.String r12 = java.lang.String.format(r13, r12)
            java.lang.String r13 = "java.lang.String.format(format, *args)"
            v4.d.l(r12, r13)
            return r12
    }
}
