package s;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends e7.h implements i7.e {
    public final /* synthetic */ c0.s2 A;
    public final /* synthetic */ c0.s2 B;
    public final /* synthetic */ s.r0 C;
    public final /* synthetic */ u7.g D;
    public final /* synthetic */ boolean E;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c1.c f8096t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public u7.g f8097u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public s7.y f8098v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f8099w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8100x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f8101y;
    public final /* synthetic */ s7.y z;

    public h0(s7.y r1, c0.s2 r2, c0.s2 r3, s.r0 r4, u7.g r5, boolean r6, c7.e r7) {
            r0 = this;
            r0.z = r1
            r0.A = r2
            r0.B = r3
            r0.C = r4
            r0.D = r5
            r0.E = r6
            r0.<init>(r7)
            return
    }

    @Override // e7.a
    public final c7.e create(java.lang.Object r10, c7.e r11) {
            r9 = this;
            s.h0 r8 = new s.h0
            s7.y r1 = r9.z
            c0.s2 r2 = r9.A
            c0.s2 r3 = r9.B
            s.r0 r4 = r9.C
            u7.g r5 = r9.D
            boolean r6 = r9.E
            r0 = r8
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f8101y = r10
            return r8
    }

    @Override // i7.e
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            b1.c0 r1 = (b1.c0) r1
            c7.e r2 = (c7.e) r2
            c7.e r1 = r0.create(r1, r2)
            s.h0 r1 = (s.h0) r1
            y6.l r2 = y6.l.f10897a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            r20 = this;
            r1 = r20
            d7.a r2 = d7.a.f4017s
            int r0 = r1.f8100x
            s.m r3 = s.m.f8168c
            r4 = 2
            r5 = 1
            if (r0 == 0) goto L43
            if (r0 == r5) goto L34
            if (r0 != r4) goto L2c
            boolean r0 = r1.f8099w
            s7.y r6 = r1.f8098v
            u7.g r7 = r1.f8097u
            c1.c r8 = r1.f8096t
            java.lang.Object r9 = r1.f8101y
            b1.c0 r9 = (b1.c0) r9
            w4.c6.w(r21)     // Catch: java.lang.Throwable -> L25 java.util.concurrent.CancellationException -> L28
            r14 = r1
            r4 = r7
            r7 = r21
            goto Lc1
        L25:
            r0 = move-exception
            goto L135
        L28:
            r0 = move-exception
            r14 = r1
            goto L127
        L2c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L34:
            c1.c r0 = r1.f8096t
            java.lang.Object r6 = r1.f8101y
            b1.c0 r6 = (b1.c0) r6
            w4.c6.w(r21)
            r14 = r1
            r15 = r2
            r2 = r6
            r6 = r21
            goto L77
        L43:
            w4.c6.w(r21)
            java.lang.Object r0 = r1.f8101y
            b1.c0 r0 = (b1.c0) r0
            r12 = r1
        L4b:
            s7.y r6 = r12.z
            boolean r6 = j7.v.k(r6)
            if (r6 == 0) goto L141
            c1.c r13 = new c1.c
            r13.<init>()
            c0.s2 r7 = r12.A
            c0.s2 r8 = r12.B
            s.r0 r10 = r12.C
            r12.f8101y = r0
            r12.f8096t = r13
            r6 = 0
            r12.f8097u = r6
            r12.f8098v = r6
            r12.f8100x = r5
            r6 = r0
            r9 = r13
            r11 = r12
            java.io.Serializable r6 = j7.h.e(r6, r7, r8, r9, r10, r11)
            if (r6 != r2) goto L73
            return r2
        L73:
            r15 = r2
            r14 = r12
            r2 = r0
            r0 = r13
        L77:
            y6.e r6 = (y6.e) r6
            if (r6 == 0) goto L139
            u7.g r13 = r14.D
            boolean r12 = r14.E
            s.r0 r11 = r14.C
            s7.y r9 = r14.z
            java.lang.Object r7 = r6.f10885s     // Catch: java.lang.Throwable -> L10f java.util.concurrent.CancellationException -> L11f
            r8 = r7
            b1.q r8 = (b1.q) r8     // Catch: java.lang.Throwable -> L10f java.util.concurrent.CancellationException -> L113
            java.lang.Object r6 = r6.f10886t     // Catch: java.lang.Throwable -> L10f java.util.concurrent.CancellationException -> L11f
            r0.c r6 = (r0.c) r6     // Catch: java.lang.Throwable -> L10f java.util.concurrent.CancellationException -> L113
            long r6 = r6.f7787a     // Catch: java.lang.Throwable -> L10f java.util.concurrent.CancellationException -> L11f
            r14.f8101y = r2     // Catch: java.lang.Throwable -> L10f java.util.concurrent.CancellationException -> L113
            r14.f8096t = r0     // Catch: java.lang.Throwable -> L10f java.util.concurrent.CancellationException -> L11f
            r14.f8097u = r13     // Catch: java.lang.Throwable -> L10f java.util.concurrent.CancellationException -> L11f
            r14.f8098v = r9     // Catch: java.lang.Throwable -> L10f java.util.concurrent.CancellationException -> L11f
            r14.f8099w = r12     // Catch: java.lang.Throwable -> L10f java.util.concurrent.CancellationException -> L113
            r14.f8100x = r4     // Catch: java.lang.Throwable -> L10f java.util.concurrent.CancellationException -> L113
            r16 = r6
            r7 = r2
            r6 = r9
            r9 = r16
            r16 = r11
            r11 = r0
            r17 = r12
            r12 = r13
            r18 = r13
            r13 = r17
            r19 = r14
            r14 = r16
            r4 = r15
            r15 = r19
            java.lang.Object r7 = j7.h.f(r7, r8, r9, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L103 java.util.concurrent.CancellationException -> L107
            if (r7 != r4) goto Lb8
            return r4
        Lb8:
            r8 = r0
            r9 = r2
            r2 = r4
            r0 = r17
            r4 = r18
            r14 = r19
        Lc1:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> Lfd java.util.concurrent.CancellationException -> L100
            boolean r6 = r7.booleanValue()     // Catch: java.lang.Throwable -> Lfd java.util.concurrent.CancellationException -> L100
            if (r6 == 0) goto Lf6
            c1.b r6 = r8.f2688a
            float r6 = r6.b()
            c1.b r7 = r8.f2689b
            float r7 = r7.b()
            long r6 = a6.b.d(r6, r7)
            s.p r8 = new s.p
            if (r0 == 0) goto Le0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto Le2
        Le0:
            r0 = 1065353216(0x3f800000, float:1.0)
        Le2:
            float r10 = w1.l.b(r6)
            float r10 = r10 * r0
            float r6 = w1.l.c(r6)
            float r6 = r6 * r0
            long r6 = a6.b.d(r10, r6)
            r8.<init>(r6)
            goto Lf7
        Lf6:
            r8 = r3
        Lf7:
            r4.k(r8)
        Lfa:
            r0 = r9
            r12 = r14
            goto L131
        Lfd:
            r0 = move-exception
            r7 = r4
            goto L135
        L100:
            r0 = move-exception
            r7 = r4
            goto L127
        L103:
            r0 = move-exception
        L104:
            r7 = r18
            goto L135
        L107:
            r0 = move-exception
        L108:
            r9 = r2
            r2 = r4
            r7 = r18
            r14 = r19
            goto L127
        L10f:
            r0 = move-exception
            r18 = r13
            goto L104
        L113:
            r0 = move-exception
            r6 = r9
            r18 = r13
            r19 = r14
            r4 = r15
            r9 = r2
            r2 = r4
            r7 = r18
            goto L127
        L11f:
            r0 = move-exception
            r6 = r9
            r18 = r13
            r19 = r14
            r4 = r15
            goto L108
        L127:
            boolean r4 = j7.v.k(r6)     // Catch: java.lang.Throwable -> L25
            if (r4 == 0) goto L134
            r7.k(r3)
            goto Lfa
        L131:
            r4 = 2
            goto L4b
        L134:
            throw r0     // Catch: java.lang.Throwable -> L25
        L135:
            r7.k(r3)
            throw r0
        L139:
            r19 = r14
            r4 = r15
            r0 = r2
            r2 = r4
            r12 = r19
            goto L131
        L141:
            y6.l r0 = y6.l.f10897a
            return r0
    }
}
