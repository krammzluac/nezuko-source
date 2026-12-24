package v7;

/* JADX INFO: loaded from: classes.dex */
public class b0 extends w7.b implements v7.v, v7.e, w7.q {
    public long A;
    public long B;
    public int C;
    public int D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f9300w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f9301x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final u7.a f9302y;
    public java.lang.Object[] z;

    public b0(int r1, int r2, u7.a r3) {
            r0 = this;
            r0.<init>()
            r0.f9300w = r1
            r0.f9301x = r2
            r0.f9302y = r3
            return
    }

    public static d7.a m(v7.b0 r8, v7.f r9, c7.e r10) {
            boolean r0 = r10 instanceof v7.a0
            if (r0 == 0) goto L13
            r0 = r10
            v7.a0 r0 = (v7.a0) r0
            int r1 = r0.f9296y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9296y = r1
            goto L18
        L13:
            v7.a0 r0 = new v7.a0
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f9294w
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f9296y
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L5e
            r8 = 1
            if (r2 == r8) goto L4f
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            s7.x0 r8 = r0.f9293v
            v7.d0 r9 = r0.f9292u
            v7.f r2 = r0.f9291t
            v7.b0 r5 = r0.f9290s
            w4.c6.w(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L76
        L38:
            r8 = move-exception
            goto Lb6
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            s7.x0 r8 = r0.f9293v
            v7.d0 r9 = r0.f9292u
            v7.f r2 = r0.f9291t
            v7.b0 r5 = r0.f9290s
            w4.c6.w(r10)     // Catch: java.lang.Throwable -> L38
            goto L79
        L4f:
            v7.d0 r9 = r0.f9292u
            v7.f r8 = r0.f9291t
            v7.b0 r2 = r0.f9290s
            w4.c6.w(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r2
            goto L6a
        L5b:
            r8 = move-exception
            r5 = r2
            goto Lb6
        L5e:
            w4.c6.w(r10)
            w7.d r10 = r8.f()
            v7.d0 r10 = (v7.d0) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            c7.j r2 = r0.getContext()     // Catch: java.lang.Throwable -> Lb3
            s7.v r5 = s7.v.f8670t     // Catch: java.lang.Throwable -> Lb3
            c7.h r2 = r2.f(r5)     // Catch: java.lang.Throwable -> Lb3
            s7.x0 r2 = (s7.x0) r2     // Catch: java.lang.Throwable -> Lb3
        L76:
            r5 = r8
            r8 = r2
            r2 = r10
        L79:
            java.lang.Object r10 = r5.u(r9)     // Catch: java.lang.Throwable -> L38
            androidx.emoji2.text.r r6 = v7.c0.f9307a     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L92
            r0.f9290s = r5     // Catch: java.lang.Throwable -> L38
            r0.f9291t = r2     // Catch: java.lang.Throwable -> L38
            r0.f9292u = r9     // Catch: java.lang.Throwable -> L38
            r0.f9293v = r8     // Catch: java.lang.Throwable -> L38
            r0.f9296y = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r5.k(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L79
            return r1
        L92:
            if (r8 == 0) goto La2
            boolean r6 = r8.b()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L9b
            goto La2
        L9b:
            s7.g1 r8 = (s7.g1) r8     // Catch: java.lang.Throwable -> L38
            java.util.concurrent.CancellationException r8 = r8.E()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        La2:
            r0.f9290s = r5     // Catch: java.lang.Throwable -> L38
            r0.f9291t = r2     // Catch: java.lang.Throwable -> L38
            r0.f9292u = r9     // Catch: java.lang.Throwable -> L38
            r0.f9293v = r8     // Catch: java.lang.Throwable -> L38
            r0.f9296y = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.e(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L34
            return r1
        Lb3:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb6:
            r5.i(r9)
            throw r8
    }

    @Override // v7.v
    public final void a() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.q()     // Catch: java.lang.Throwable -> L28
            int r2 = r13.C     // Catch: java.lang.Throwable -> L28
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L28
            long r5 = r0 + r2
            long r7 = r13.B     // Catch: java.lang.Throwable -> L28
            long r0 = r13.q()     // Catch: java.lang.Throwable -> L28
            int r2 = r13.C     // Catch: java.lang.Throwable -> L28
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L28
            long r9 = r0 + r2
            long r0 = r13.q()     // Catch: java.lang.Throwable -> L28
            int r2 = r13.C     // Catch: java.lang.Throwable -> L28
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L28
            long r0 = r0 + r2
            int r2 = r13.D     // Catch: java.lang.Throwable -> L28
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L28
            long r11 = r0 + r2
            r4 = r13
            r4.v(r5, r7, r9, r11)     // Catch: java.lang.Throwable -> L28
            monitor-exit(r13)
            return
        L28:
            r0 = move-exception
            monitor-exit(r13)
            throw r0
    }

    @Override // v7.v
    public final boolean b(java.lang.Object r6) {
            r5 = this;
            c7.e[] r0 = w7.c.f10452a
            monitor-enter(r5)
            boolean r6 = r5.s(r6)     // Catch: java.lang.Throwable -> L10
            r1 = 0
            if (r6 == 0) goto L12
            c7.e[] r0 = r5.p(r0)     // Catch: java.lang.Throwable -> L10
            r6 = 1
            goto L13
        L10:
            r6 = move-exception
            goto L24
        L12:
            r6 = 0
        L13:
            monitor-exit(r5)
            int r2 = r0.length
        L15:
            if (r1 >= r2) goto L23
            r3 = r0[r1]
            if (r3 == 0) goto L20
            y6.l r4 = y6.l.f10897a
            r3.resumeWith(r4)
        L20:
            int r1 = r1 + 1
            goto L15
        L23:
            return r6
        L24:
            monitor-exit(r5)
            throw r6
    }

    @Override // v7.e
    public final java.lang.Object c(v7.f r1, c7.e r2) {
            r0 = this;
            d7.a r1 = m(r0, r1, r2)
            return r1
    }

    @Override // w7.q
    public final v7.e d(c7.j r1, int r2, u7.a r3) {
            r0 = this;
            v7.e r1 = v7.c0.d(r0, r1, r2, r3)
            return r1
    }

    @Override // v7.f
    public final java.lang.Object e(java.lang.Object r10, c7.e r11) {
            r9 = this;
            boolean r0 = r9.b(r10)
            if (r0 == 0) goto La
            y6.l r10 = y6.l.f10897a
            goto L7e
        La:
            s7.h r6 = new s7.h
            c7.e r11 = v4.d.N(r11)
            r7 = 1
            r6.<init>(r7, r11)
            r6.q()
            c7.e[] r11 = w7.c.f10452a
            monitor-enter(r9)
            boolean r0 = r9.s(r10)     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto L2d
            y6.l r10 = y6.l.f10897a     // Catch: java.lang.Throwable -> L2b
            r6.resumeWith(r10)     // Catch: java.lang.Throwable -> L2b
            c7.e[] r10 = r9.p(r11)     // Catch: java.lang.Throwable -> L2b
            r11 = 0
            goto L53
        L2b:
            r10 = move-exception
            goto L7f
        L2d:
            v7.z r8 = new v7.z     // Catch: java.lang.Throwable -> L2b
            long r0 = r9.q()     // Catch: java.lang.Throwable -> L2b
            int r2 = r9.C     // Catch: java.lang.Throwable -> L2b
            int r3 = r9.D     // Catch: java.lang.Throwable -> L2b
            int r2 = r2 + r3
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L2b
            long r2 = r2 + r0
            r0 = r8
            r1 = r9
            r4 = r10
            r5 = r6
            r0.<init>(r1, r2, r4, r5)     // Catch: java.lang.Throwable -> L2b
            r9.o(r8)     // Catch: java.lang.Throwable -> L2b
            int r10 = r9.D     // Catch: java.lang.Throwable -> L2b
            int r10 = r10 + r7
            r9.D = r10     // Catch: java.lang.Throwable -> L2b
            int r10 = r9.f9301x     // Catch: java.lang.Throwable -> L2b
            if (r10 != 0) goto L51
            c7.e[] r11 = r9.p(r11)     // Catch: java.lang.Throwable -> L2b
        L51:
            r10 = r11
            r11 = r8
        L53:
            monitor-exit(r9)
            if (r11 == 0) goto L5e
            s7.e r0 = new s7.e
            r0.<init>(r7, r11)
            r6.n(r0)
        L5e:
            int r11 = r10.length
            r0 = 0
        L60:
            if (r0 >= r11) goto L6e
            r1 = r10[r0]
            if (r1 == 0) goto L6b
            y6.l r2 = y6.l.f10897a
            r1.resumeWith(r2)
        L6b:
            int r0 = r0 + 1
            goto L60
        L6e:
            java.lang.Object r10 = r6.p()
            d7.a r11 = d7.a.f4017s
            if (r10 != r11) goto L77
            goto L79
        L77:
            y6.l r10 = y6.l.f10897a
        L79:
            if (r10 != r11) goto L7c
            goto L7e
        L7c:
            y6.l r10 = y6.l.f10897a
        L7e:
            return r10
        L7f:
            monitor-exit(r9)
            throw r10
    }

    @Override // w7.b
    public final w7.d g() {
            r3 = this;
            v7.d0 r0 = new v7.d0
            r0.<init>()
            r1 = -1
            r0.f9313a = r1
            return r0
    }

    @Override // w7.b
    public final w7.d[] h() {
            r1 = this;
            r0 = 2
            v7.d0[] r0 = new v7.d0[r0]
            return r0
    }

    public final java.lang.Object k(v7.d0 r6, v7.a0 r7) {
            r5 = this;
            s7.h r0 = new s7.h
            c7.e r7 = v4.d.N(r7)
            r1 = 1
            r0.<init>(r1, r7)
            r0.q()
            monitor-enter(r5)
            long r1 = r5.t(r6)     // Catch: java.lang.Throwable -> L2d
            r3 = 0
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 >= 0) goto L1b
            r6.f9314b = r0     // Catch: java.lang.Throwable -> L2d
            goto L20
        L1b:
            y6.l r6 = y6.l.f10897a     // Catch: java.lang.Throwable -> L2d
            r0.resumeWith(r6)     // Catch: java.lang.Throwable -> L2d
        L20:
            monitor-exit(r5)
            java.lang.Object r6 = r0.p()
            d7.a r7 = d7.a.f4017s
            if (r6 != r7) goto L2a
            return r6
        L2a:
            y6.l r6 = y6.l.f10897a
            return r6
        L2d:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
    }

    public final void l() {
            r8 = this;
            int r0 = r8.f9301x
            r1 = 1
            if (r0 != 0) goto La
            int r0 = r8.D
            if (r0 > r1) goto La
            return
        La:
            java.lang.Object[] r0 = r8.z
            v4.d.j(r0)
        Lf:
            int r2 = r8.D
            if (r2 <= 0) goto L3f
            long r2 = r8.q()
            int r4 = r8.C
            int r5 = r8.D
            int r4 = r4 + r5
            long r6 = (long) r4
            long r2 = r2 + r6
            r6 = 1
            long r2 = r2 - r6
            int r3 = (int) r2
            int r2 = r0.length
            int r2 = r2 - r1
            r2 = r2 & r3
            r2 = r0[r2]
            androidx.emoji2.text.r r3 = v7.c0.f9307a
            if (r2 != r3) goto L3f
            int r5 = r5 + (-1)
            r8.D = r5
            long r2 = r8.q()
            int r4 = r8.C
            int r5 = r8.D
            int r4 = r4 + r5
            long r4 = (long) r4
            long r2 = r2 + r4
            r4 = 0
            v7.c0.c(r0, r2, r4)
            goto Lf
        L3f:
            return
    }

    public final void n() {
            r11 = this;
            java.lang.Object[] r0 = r11.z
            v4.d.j(r0)
            long r1 = r11.q()
            r3 = 0
            v7.c0.c(r0, r1, r3)
            int r0 = r11.C
            int r0 = r0 + (-1)
            r11.C = r0
            long r0 = r11.q()
            r2 = 1
            long r0 = r0 + r2
            long r2 = r11.A
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 >= 0) goto L22
            r11.A = r0
        L22:
            long r2 = r11.B
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 >= 0) goto L4d
            int r2 = r11.f10449t
            if (r2 == 0) goto L4b
            w7.d[] r2 = r11.f10448s
            if (r2 == 0) goto L4b
            int r3 = r2.length
            r4 = 0
        L32:
            if (r4 >= r3) goto L4b
            r5 = r2[r4]
            if (r5 == 0) goto L48
            v7.d0 r5 = (v7.d0) r5
            long r6 = r5.f9313a
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 < 0) goto L48
            int r8 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r8 >= 0) goto L48
            r5.f9313a = r0
        L48:
            int r4 = r4 + 1
            goto L32
        L4b:
            r11.B = r0
        L4d:
            return
    }

    public final void o(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.C
            int r1 = r6.D
            int r0 = r0 + r1
            java.lang.Object[] r1 = r6.z
            r2 = 2
            if (r1 != 0) goto L11
            r1 = 0
            r3 = 0
            java.lang.Object[] r1 = r6.r(r3, r2, r1)
            goto L1b
        L11:
            int r3 = r1.length
            if (r0 < r3) goto L1b
            int r3 = r1.length
            int r3 = r3 * 2
            java.lang.Object[] r1 = r6.r(r0, r3, r1)
        L1b:
            long r2 = r6.q()
            long r4 = (long) r0
            long r2 = r2 + r4
            v7.c0.c(r1, r2, r7)
            return
    }

    public final c7.e[] p(c7.e[] r12) {
            r11 = this;
            int r0 = r12.length
            int r1 = r11.f10449t
            if (r1 == 0) goto L44
            w7.d[] r1 = r11.f10448s
            if (r1 == 0) goto L44
            int r2 = r1.length
            r3 = 0
        Lb:
            if (r3 >= r2) goto L44
            r4 = r1[r3]
            if (r4 == 0) goto L41
            v7.d0 r4 = (v7.d0) r4
            s7.h r5 = r4.f9314b
            if (r5 != 0) goto L18
            goto L41
        L18:
            long r6 = r11.t(r4)
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 < 0) goto L41
            int r6 = r12.length
            if (r0 < r6) goto L36
            int r6 = r12.length
            r7 = 2
            int r6 = r6 * 2
            int r6 = java.lang.Math.max(r7, r6)
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r6)
            java.lang.String r6 = "copyOf(this, newSize)"
            v4.d.l(r12, r6)
        L36:
            r6 = r12
            c7.e[] r6 = (c7.e[]) r6
            int r7 = r0 + 1
            r6[r0] = r5
            r0 = 0
            r4.f9314b = r0
            r0 = r7
        L41:
            int r3 = r3 + 1
            goto Lb
        L44:
            c7.e[] r12 = (c7.e[]) r12
            return r12
    }

    public final long q() {
            r4 = this;
            long r0 = r4.B
            long r2 = r4.A
            long r0 = java.lang.Math.min(r0, r2)
            return r0
    }

    public final java.lang.Object[] r(int r8, int r9, java.lang.Object[] r10) {
            r7 = this;
            if (r9 <= 0) goto L20
            java.lang.Object[] r9 = new java.lang.Object[r9]
            r7.z = r9
            if (r10 != 0) goto L9
            return r9
        L9:
            long r0 = r7.q()
            r2 = 0
        Le:
            if (r2 >= r8) goto L1f
            long r3 = (long) r2
            long r3 = r3 + r0
            int r5 = (int) r3
            int r6 = r10.length
            int r6 = r6 + (-1)
            r5 = r5 & r6
            r5 = r10[r5]
            v7.c0.c(r9, r3, r5)
            int r2 = r2 + 1
            goto Le
        L1f:
            return r9
        L20:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Buffer size overflow"
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
    }

    public final boolean s(java.lang.Object r13) {
            r12 = this;
            int r0 = r12.f10449t
            int r1 = r12.f9300w
            r9 = 1
            if (r0 != 0) goto L22
            if (r1 != 0) goto La
            goto L21
        La:
            r12.o(r13)
            int r0 = r12.C
            int r0 = r0 + r9
            r12.C = r0
            if (r0 <= r1) goto L17
            r12.n()
        L17:
            long r0 = r12.q()
            int r2 = r12.C
            long r2 = (long) r2
            long r0 = r0 + r2
            r12.B = r0
        L21:
            return r9
        L22:
            int r0 = r12.C
            int r2 = r12.f9301x
            if (r0 < r2) goto L3f
            long r3 = r12.B
            long r5 = r12.A
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 > 0) goto L3f
            u7.a r0 = r12.f9302y
            int r0 = r0.ordinal()
            if (r0 == 0) goto L3d
            r3 = 2
            if (r0 == r3) goto L3c
            goto L3f
        L3c:
            return r9
        L3d:
            r0 = 0
            return r0
        L3f:
            r12.o(r13)
            int r0 = r12.C
            int r0 = r0 + r9
            r12.C = r0
            if (r0 <= r2) goto L4c
            r12.n()
        L4c:
            long r2 = r12.q()
            int r0 = r12.C
            long r4 = (long) r0
            long r2 = r2 + r4
            long r4 = r12.A
            long r2 = r2 - r4
            int r0 = (int) r2
            if (r0 <= r1) goto L78
            r0 = 1
            long r1 = r4 + r0
            long r3 = r12.B
            long r5 = r12.q()
            int r0 = r12.C
            long r7 = (long) r0
            long r5 = r5 + r7
            long r7 = r12.q()
            int r0 = r12.C
            long r10 = (long) r0
            long r7 = r7 + r10
            int r0 = r12.D
            long r10 = (long) r0
            long r7 = r7 + r10
            r0 = r12
            r0.v(r1, r3, r5, r7)
        L78:
            return r9
    }

    public final long t(v7.d0 r7) {
            r6 = this;
            long r0 = r7.f9313a
            long r2 = r6.q()
            int r7 = r6.C
            long r4 = (long) r7
            long r2 = r2 + r4
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 >= 0) goto Lf
            return r0
        Lf:
            int r7 = r6.f9301x
            r2 = -1
            if (r7 <= 0) goto L16
            return r2
        L16:
            long r4 = r6.q()
            int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r7 <= 0) goto L1f
            return r2
        L1f:
            int r7 = r6.D
            if (r7 != 0) goto L24
            return r2
        L24:
            return r0
    }

    public final java.lang.Object u(v7.d0 r9) {
            r8 = this;
            c7.e[] r0 = w7.c.f10452a
            monitor-enter(r8)
            long r1 = r8.t(r9)     // Catch: java.lang.Throwable -> L44
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 >= 0) goto L10
            androidx.emoji2.text.r r9 = v7.c0.f9307a     // Catch: java.lang.Throwable -> L44
            goto L32
        L10:
            long r3 = r9.f9313a     // Catch: java.lang.Throwable -> L44
            java.lang.Object[] r0 = r8.z     // Catch: java.lang.Throwable -> L44
            v4.d.j(r0)     // Catch: java.lang.Throwable -> L44
            int r5 = (int) r1     // Catch: java.lang.Throwable -> L44
            int r6 = r0.length     // Catch: java.lang.Throwable -> L44
            int r6 = r6 + (-1)
            r5 = r5 & r6
            r0 = r0[r5]     // Catch: java.lang.Throwable -> L44
            boolean r5 = r0 instanceof v7.z     // Catch: java.lang.Throwable -> L44
            if (r5 == 0) goto L26
            v7.z r0 = (v7.z) r0     // Catch: java.lang.Throwable -> L44
            java.lang.Object r0 = r0.f9396u     // Catch: java.lang.Throwable -> L44
        L26:
            r5 = 1
            long r1 = r1 + r5
            r9.f9313a = r1     // Catch: java.lang.Throwable -> L44
            c7.e[] r9 = r8.w(r3)     // Catch: java.lang.Throwable -> L44
            r7 = r0
            r0 = r9
            r9 = r7
        L32:
            monitor-exit(r8)
            int r1 = r0.length
            r2 = 0
        L35:
            if (r2 >= r1) goto L43
            r3 = r0[r2]
            if (r3 == 0) goto L40
            y6.l r4 = y6.l.f10897a
            r3.resumeWith(r4)
        L40:
            int r2 = r2 + 1
            goto L35
        L43:
            return r9
        L44:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
    }

    public final void v(long r7, long r9, long r11, long r13) {
            r6 = this;
            long r0 = java.lang.Math.min(r9, r7)
            long r2 = r6.q()
        L8:
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 >= 0) goto L19
            java.lang.Object[] r4 = r6.z
            v4.d.j(r4)
            r5 = 0
            v7.c0.c(r4, r2, r5)
            r4 = 1
            long r2 = r2 + r4
            goto L8
        L19:
            r6.A = r7
            r6.B = r9
            long r7 = r11 - r0
            int r8 = (int) r7
            r6.C = r8
            long r13 = r13 - r11
            int r7 = (int) r13
            r6.D = r7
            return
    }

    public final c7.e[] w(long r24) {
            r23 = this;
            r9 = r23
            long r0 = r9.B
            c7.e[] r2 = w7.c.f10452a
            int r3 = (r24 > r0 ? 1 : (r24 == r0 ? 0 : -1))
            if (r3 <= 0) goto Lb
            return r2
        Lb:
            long r0 = r23.q()
            int r3 = r9.C
            long r3 = (long) r3
            long r3 = r3 + r0
            int r5 = r9.f9301x
            r6 = 1
            if (r5 != 0) goto L1e
            int r8 = r9.D
            if (r8 <= 0) goto L1e
            long r3 = r3 + r6
        L1e:
            int r8 = r9.f10449t
            if (r8 == 0) goto L40
            w7.d[] r8 = r9.f10448s
            if (r8 == 0) goto L40
            int r11 = r8.length
            r12 = 0
        L28:
            if (r12 >= r11) goto L40
            r13 = r8[r12]
            if (r13 == 0) goto L3d
            v7.d0 r13 = (v7.d0) r13
            long r13 = r13.f9313a
            r15 = 0
            int r17 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r17 < 0) goto L3d
            int r15 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r15 >= 0) goto L3d
            r3 = r13
        L3d:
            int r12 = r12 + 1
            goto L28
        L40:
            long r11 = r9.B
            int r8 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r8 > 0) goto L47
            return r2
        L47:
            long r11 = r23.q()
            int r8 = r9.C
            long r13 = (long) r8
            long r11 = r11 + r13
            int r8 = r9.f10449t
            if (r8 <= 0) goto L5f
            long r13 = r11 - r3
            int r8 = (int) r13
            int r13 = r9.D
            int r8 = r5 - r8
            int r8 = java.lang.Math.min(r13, r8)
            goto L61
        L5f:
            int r8 = r9.D
        L61:
            int r13 = r9.D
            long r13 = (long) r13
            long r13 = r13 + r11
            androidx.emoji2.text.r r15 = v7.c0.f9307a
            r16 = 1
            if (r8 <= 0) goto Lb5
            c7.e[] r2 = new c7.e[r8]
            java.lang.Object[] r10 = r9.z
            v4.d.j(r10)
            r6 = r11
            r18 = 0
        L75:
            int r19 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r19 >= 0) goto Lb0
            r19 = r3
            int r3 = (int) r11
            int r4 = r10.length
            int r4 = r4 + (-1)
            r3 = r3 & r4
            r3 = r10[r3]
            if (r3 == r15) goto La6
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter"
            v4.d.k(r3, r4)
            v7.z r3 = (v7.z) r3
            int r4 = r18 + 1
            r21 = r13
            c7.e r13 = r3.f9397v
            r2[r18] = r13
            v7.c0.c(r10, r11, r15)
            java.lang.Object r3 = r3.f9396u
            v7.c0.c(r10, r6, r3)
            r13 = 1
            long r6 = r6 + r13
            if (r4 >= r8) goto La3
            r18 = r4
            goto Laa
        La3:
            r10 = r2
            r11 = r6
            goto Lba
        La6:
            r21 = r13
            r13 = 1
        Laa:
            long r11 = r11 + r13
            r3 = r19
            r13 = r21
            goto L75
        Lb0:
            r19 = r3
            r21 = r13
            goto La3
        Lb5:
            r19 = r3
            r21 = r13
            r10 = r2
        Lba:
            long r0 = r11 - r0
            int r1 = (int) r0
            int r0 = r9.f10449t
            if (r0 != 0) goto Lc3
            r3 = r11
            goto Lc5
        Lc3:
            r3 = r19
        Lc5:
            long r6 = r9.A
            int r0 = r9.f9300w
            int r0 = java.lang.Math.min(r0, r1)
            long r0 = (long) r0
            long r0 = r11 - r0
            long r0 = java.lang.Math.max(r6, r0)
            if (r5 != 0) goto Lf0
            int r2 = (r0 > r21 ? 1 : (r0 == r21 ? 0 : -1))
            if (r2 >= 0) goto Lf0
            java.lang.Object[] r2 = r9.z
            v4.d.j(r2)
            int r5 = (int) r0
            int r6 = r2.length
            int r6 = r6 + (-1)
            r5 = r5 & r6
            r2 = r2[r5]
            boolean r2 = v4.d.c(r2, r15)
            if (r2 == 0) goto Lf0
            r5 = 1
            long r11 = r11 + r5
            long r0 = r0 + r5
        Lf0:
            r1 = r0
            r5 = r11
            r0 = r23
            r7 = r21
            r0.v(r1, r3, r5, r7)
            r23.l()
            int r0 = r10.length
            if (r0 != 0) goto L101
            r0 = 1
            goto L102
        L101:
            r0 = 0
        L102:
            r0 = r0 ^ 1
            if (r0 == 0) goto L10a
            c7.e[] r10 = r9.p(r10)
        L10a:
            return r10
    }
}
