package v7;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends w7.b implements v7.w, v7.e, w7.q {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f9372x = null;
    private volatile java.lang.Object _state;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f9373w;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "_state"
            java.lang.Class<v7.p0> r2 = v7.p0.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            v7.p0.f9372x = r0
            return
    }

    public p0(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0._state = r1
            return
    }

    @Override // v7.v
    public final void a() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "MutableStateFlow.resetReplayCache is not supported"
            r0.<init>(r1)
            throw r0
    }

    @Override // v7.v
    public final boolean b(java.lang.Object r1) {
            r0 = this;
            r0.k(r1)
            r1 = 1
            return r1
    }

    @Override // v7.e
    public final java.lang.Object c(v7.f r19, c7.e r20) {
            r18 = this;
            r0 = r20
            boolean r1 = r0 instanceof v7.o0
            if (r1 == 0) goto L17
            r1 = r0
            v7.o0 r1 = (v7.o0) r1
            int r2 = r1.z
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.z = r2
            r2 = r18
            goto L1e
        L17:
            v7.o0 r1 = new v7.o0
            r2 = r18
            r1.<init>(r2, r0)
        L1e:
            java.lang.Object r0 = r1.f9365x
            d7.a r3 = d7.a.f4017s
            int r4 = r1.z
            r6 = 3
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L63
            if (r4 == r8) goto L59
            if (r4 == r7) goto L49
            if (r4 != r6) goto L41
            java.lang.Object r4 = r1.f9364w
            s7.x0 r9 = r1.f9363v
            v7.q0 r10 = r1.f9362u
            v7.f r11 = r1.f9361t
            v7.p0 r12 = r1.f9360s
            w4.c6.w(r0)     // Catch: java.lang.Throwable -> L3e
            r0 = r4
            goto L7f
        L3e:
            r0 = move-exception
            goto L108
        L41:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L49:
            java.lang.Object r4 = r1.f9364w
            s7.x0 r9 = r1.f9363v
            v7.q0 r10 = r1.f9362u
            v7.f r11 = r1.f9361t
            v7.p0 r12 = r1.f9360s
            w4.c6.w(r0)     // Catch: java.lang.Throwable -> L3e
            r0 = r3
            goto Lba
        L59:
            v7.q0 r10 = r1.f9362u
            v7.f r4 = r1.f9361t
            v7.p0 r12 = r1.f9360s
            w4.c6.w(r0)     // Catch: java.lang.Throwable -> L3e
            goto L70
        L63:
            w4.c6.w(r0)
            w7.d r0 = r18.f()
            v7.q0 r0 = (v7.q0) r0
            r4 = r19
            r10 = r0
            r12 = r2
        L70:
            c7.j r0 = r1.getContext()     // Catch: java.lang.Throwable -> L3e
            s7.v r9 = s7.v.f8670t     // Catch: java.lang.Throwable -> L3e
            c7.h r0 = r0.f(r9)     // Catch: java.lang.Throwable -> L3e
            s7.x0 r0 = (s7.x0) r0     // Catch: java.lang.Throwable -> L3e
            r9 = r0
            r11 = r4
            r0 = 0
        L7f:
            r4 = r3
        L80:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r13 = v7.p0.f9372x     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r13 = r13.get(r12)     // Catch: java.lang.Throwable -> L3e
            if (r9 == 0) goto L96
            boolean r14 = r9.b()     // Catch: java.lang.Throwable -> L3e
            if (r14 == 0) goto L8f
            goto L96
        L8f:
            s7.g1 r9 = (s7.g1) r9     // Catch: java.lang.Throwable -> L3e
            java.util.concurrent.CancellationException r0 = r9.E()     // Catch: java.lang.Throwable -> L3e
            throw r0     // Catch: java.lang.Throwable -> L3e
        L96:
            if (r0 == 0) goto L9e
            boolean r14 = v4.d.c(r0, r13)     // Catch: java.lang.Throwable -> L3e
            if (r14 != 0) goto Lbf
        L9e:
            androidx.emoji2.text.r r0 = w7.c.f10453b     // Catch: java.lang.Throwable -> L3e
            if (r13 != r0) goto La4
            r0 = 0
            goto La5
        La4:
            r0 = r13
        La5:
            r1.f9360s = r12     // Catch: java.lang.Throwable -> L3e
            r1.f9361t = r11     // Catch: java.lang.Throwable -> L3e
            r1.f9362u = r10     // Catch: java.lang.Throwable -> L3e
            r1.f9363v = r9     // Catch: java.lang.Throwable -> L3e
            r1.f9364w = r13     // Catch: java.lang.Throwable -> L3e
            r1.z = r7     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r0 = r11.e(r0, r1)     // Catch: java.lang.Throwable -> L3e
            if (r0 != r4) goto Lb8
            return r4
        Lb8:
            r0 = r4
            r4 = r13
        Lba:
            r17 = r4
            r4 = r0
            r0 = r17
        Lbf:
            r10.getClass()     // Catch: java.lang.Throwable -> L3e
            androidx.emoji2.text.r r13 = v7.c0.f9308b     // Catch: java.lang.Throwable -> L3e
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = v7.q0.f9376a     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r14 = r14.getAndSet(r10, r13)     // Catch: java.lang.Throwable -> L3e
            v4.d.j(r14)     // Catch: java.lang.Throwable -> L3e
            androidx.emoji2.text.r r15 = v7.c0.f9309c     // Catch: java.lang.Throwable -> L3e
            if (r14 != r15) goto Ld2
            goto L80
        Ld2:
            r1.f9360s = r12     // Catch: java.lang.Throwable -> L3e
            r1.f9361t = r11     // Catch: java.lang.Throwable -> L3e
            r1.f9362u = r10     // Catch: java.lang.Throwable -> L3e
            r1.f9363v = r9     // Catch: java.lang.Throwable -> L3e
            r1.f9364w = r0     // Catch: java.lang.Throwable -> L3e
            r1.z = r6     // Catch: java.lang.Throwable -> L3e
            s7.h r14 = new s7.h     // Catch: java.lang.Throwable -> L3e
            c7.e r15 = v4.d.N(r1)     // Catch: java.lang.Throwable -> L3e
            r14.<init>(r8, r15)     // Catch: java.lang.Throwable -> L3e
            r14.q()     // Catch: java.lang.Throwable -> L3e
        Lea:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r15 = v7.q0.f9376a     // Catch: java.lang.Throwable -> L3e
            boolean r16 = r15.compareAndSet(r10, r13, r14)     // Catch: java.lang.Throwable -> L3e
            y6.l r5 = y6.l.f10897a     // Catch: java.lang.Throwable -> L3e
            if (r16 == 0) goto Lf5
            goto Lfe
        Lf5:
            java.lang.Object r15 = r15.get(r10)     // Catch: java.lang.Throwable -> L3e
            if (r15 == r13) goto Lea
            r14.resumeWith(r5)     // Catch: java.lang.Throwable -> L3e
        Lfe:
            java.lang.Object r13 = r14.p()     // Catch: java.lang.Throwable -> L3e
            if (r13 != r3) goto L105
            r5 = r13
        L105:
            if (r5 != r4) goto L80
            return r4
        L108:
            r12.i(r10)
            throw r0
    }

    @Override // w7.q
    public final v7.e d(c7.j r2, int r3, u7.a r4) {
            r1 = this;
            if (r3 < 0) goto L6
            r0 = 2
            if (r3 >= r0) goto L6
            goto L9
        L6:
            r0 = -2
            if (r3 != r0) goto Lf
        L9:
            u7.a r0 = u7.a.f9017t
            if (r4 != r0) goto Lf
            r2 = r1
            goto L13
        Lf:
            v7.e r2 = v7.c0.d(r1, r2, r3, r4)
        L13:
            return r2
    }

    @Override // v7.f
    public final java.lang.Object e(java.lang.Object r1, c7.e r2) {
            r0 = this;
            r0.k(r1)
            y6.l r1 = y6.l.f10897a
            return r1
    }

    @Override // w7.b
    public final w7.d g() {
            r1 = this;
            v7.q0 r0 = new v7.q0
            r0.<init>()
            return r0
    }

    @Override // v7.n0
    public final java.lang.Object getValue() {
            r2 = this;
            androidx.emoji2.text.r r0 = w7.c.f10453b
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = v7.p0.f9372x
            java.lang.Object r1 = r1.get(r2)
            if (r1 != r0) goto Lb
            r1 = 0
        Lb:
            return r1
    }

    @Override // w7.b
    public final w7.d[] h() {
            r1 = this;
            r0 = 2
            v7.q0[] r0 = new v7.q0[r0]
            return r0
    }

    public final void k(java.lang.Object r2) {
            r1 = this;
            if (r2 != 0) goto L4
            androidx.emoji2.text.r r2 = w7.c.f10453b
        L4:
            r0 = 0
            r1.l(r0, r2)
            return
    }

    public final boolean l(java.lang.Object r11, java.lang.Object r12) {
            r10 = this;
            monitor-enter(r10)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = v7.p0.f9372x     // Catch: java.lang.Throwable -> L12
            java.lang.Object r1 = r0.get(r10)     // Catch: java.lang.Throwable -> L12
            r2 = 0
            if (r11 == 0) goto L15
            boolean r11 = v4.d.c(r1, r11)     // Catch: java.lang.Throwable -> L12
            if (r11 != 0) goto L15
            monitor-exit(r10)
            return r2
        L12:
            r11 = move-exception
            goto L8c
        L15:
            boolean r11 = v4.d.c(r1, r12)     // Catch: java.lang.Throwable -> L12
            r1 = 1
            if (r11 == 0) goto L1e
            monitor-exit(r10)
            return r1
        L1e:
            r0.set(r10, r12)     // Catch: java.lang.Throwable -> L12
            int r11 = r10.f9373w     // Catch: java.lang.Throwable -> L12
            r12 = r11 & 1
            if (r12 != 0) goto L86
            int r11 = r11 + r1
            r10.f9373w = r11     // Catch: java.lang.Throwable -> L12
            w7.d[] r12 = r10.f10448s     // Catch: java.lang.Throwable -> L12
            monitor-exit(r10)
        L2d:
            v7.q0[] r12 = (v7.q0[]) r12
            if (r12 == 0) goto L71
            int r0 = r12.length
            r3 = 0
        L33:
            if (r3 >= r0) goto L71
            r4 = r12[r3]
            if (r4 == 0) goto L6e
        L39:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = v7.q0.f9376a
            java.lang.Object r6 = r5.get(r4)
            if (r6 != 0) goto L42
            goto L6e
        L42:
            androidx.emoji2.text.r r7 = v7.c0.f9309c
            if (r6 != r7) goto L47
            goto L6e
        L47:
            androidx.emoji2.text.r r8 = v7.c0.f9308b
            if (r6 != r8) goto L59
        L4b:
            boolean r8 = r5.compareAndSet(r4, r6, r7)
            if (r8 == 0) goto L52
            goto L6e
        L52:
            java.lang.Object r8 = r5.get(r4)
            if (r8 == r6) goto L4b
            goto L39
        L59:
            boolean r7 = r5.compareAndSet(r4, r6, r8)
            if (r7 == 0) goto L67
            s7.h r6 = (s7.h) r6
            y6.l r4 = y6.l.f10897a
            r6.resumeWith(r4)
            goto L6e
        L67:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r6) goto L59
            goto L39
        L6e:
            int r3 = r3 + 1
            goto L33
        L71:
            monitor-enter(r10)
            int r12 = r10.f9373w     // Catch: java.lang.Throwable -> L7b
            if (r12 != r11) goto L7d
            int r11 = r11 + r1
            r10.f9373w = r11     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r10)
            return r1
        L7b:
            r11 = move-exception
            goto L84
        L7d:
            w7.d[] r11 = r10.f10448s     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r10)
            r9 = r12
            r12 = r11
            r11 = r9
            goto L2d
        L84:
            monitor-exit(r10)
            throw r11
        L86:
            int r11 = r11 + 2
            r10.f9373w = r11     // Catch: java.lang.Throwable -> L12
            monitor-exit(r10)
            return r1
        L8c:
            monitor-exit(r10)
            throw r11
    }
}
