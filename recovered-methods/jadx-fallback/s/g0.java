package s;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j7.s f8081s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j7.s f8082t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8083u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f8084v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ u7.g f8085w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ s.a1 f8086x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8087y;
    public final /* synthetic */ s.r0 z;

    public g0(u7.g r1, s.a1 r2, c0.s2 r3, s.r0 r4, c7.e r5) {
            r0 = this;
            r0.f8085w = r1
            r0.f8086x = r2
            r0.f8087y = r3
            r0.z = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // e7.a
    public final c7.e create(java.lang.Object r8, c7.e r9) {
            r7 = this;
            s.g0 r6 = new s.g0
            u7.g r1 = r7.f8085w
            s.a1 r2 = r7.f8086x
            c0.s2 r3 = r7.f8087y
            s.r0 r4 = r7.z
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f8084v = r8
            return r6
    }

    @Override // i7.e
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            s7.y r1 = (s7.y) r1
            c7.e r2 = (c7.e) r2
            c7.e r1 = r0.create(r1, r2)
            s.g0 r1 = (s.g0) r1
            y6.l r2 = y6.l.f10897a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            d7.a r0 = d7.a.f4017s
            int r1 = r12.f8083u
            y6.l r2 = y6.l.f10897a
            r3 = 2
            r4 = 0
            switch(r1) {
                case 0: goto L64;
                case 1: goto L55;
                case 2: goto L47;
                case 3: goto L35;
                case 4: goto L2a;
                case 5: goto L1e;
                case 6: goto L13;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L13:
            java.lang.Object r1 = r12.f8084v
            s7.y r1 = (s7.y) r1
            w4.c6.w(r13)
            r5 = r0
            r13 = r1
            r1 = r12
            goto L6d
        L1e:
            java.lang.Object r1 = r12.f8084v
            s7.y r1 = (s7.y) r1
            w4.c6.w(r13)     // Catch: java.util.concurrent.CancellationException -> L26
            goto L31
        L26:
            r5 = r12
            r8 = r0
            goto L12a
        L2a:
            java.lang.Object r1 = r12.f8084v
            s7.y r1 = (s7.y) r1
            w4.c6.w(r13)     // Catch: java.util.concurrent.CancellationException -> L26
        L31:
            r13 = r12
            r8 = r0
            goto L10b
        L35:
            j7.s r1 = r12.f8081s
            java.lang.Object r5 = r12.f8084v
            s7.y r5 = (s7.y) r5
            w4.c6.w(r13)     // Catch: java.util.concurrent.CancellationException -> L42
            r13 = r12
            r8 = r0
            goto Le7
        L42:
            r8 = r0
            r1 = r5
            r5 = r12
            goto L12a
        L47:
            j7.s r1 = r12.f8081s
            java.lang.Object r5 = r12.f8084v
            s7.y r5 = (s7.y) r5
            w4.c6.w(r13)
            r8 = r0
            r6 = r5
            r5 = r12
            goto Lb9
        L55:
            j7.s r1 = r12.f8082t
            j7.s r5 = r12.f8081s
            java.lang.Object r6 = r12.f8084v
            s7.y r6 = (s7.y) r6
            w4.c6.w(r13)
            r8 = r0
            r7 = r5
            r5 = r12
            goto L90
        L64:
            w4.c6.w(r13)
            java.lang.Object r13 = r12.f8084v
            s7.y r13 = (s7.y) r13
            r1 = r12
            r5 = r0
        L6d:
            boolean r6 = j7.v.k(r13)
            if (r6 == 0) goto L148
            j7.s r6 = new j7.s
            r6.<init>()
            r1.f8084v = r13
            r1.f8081s = r6
            r1.f8082t = r6
            r7 = 1
            r1.f8083u = r7
            u7.g r7 = r1.f8085w
            java.lang.Object r7 = r7.d(r1)
            if (r7 != r5) goto L8a
            return r5
        L8a:
            r8 = r5
            r5 = r1
            r1 = r6
            r6 = r13
            r13 = r7
            r7 = r1
        L90:
            r1.f5715s = r13
            java.lang.Object r13 = r7.f5715s
            boolean r13 = r13 instanceof s.o
            if (r13 == 0) goto L143
            c0.s2 r13 = r5.f8087y
            java.lang.Object r13 = r13.getValue()
            s.a0 r13 = (s.a0) r13
            java.lang.Object r1 = r7.f5715s
            java.lang.String r9 = "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStarted"
            v4.d.k(r1, r9)
            s.o r1 = (s.o) r1
            r5.f8084v = r6
            r5.f8081s = r7
            r5.f8082t = r4
            r5.f8083u = r3
            java.lang.Object r13 = r13.b(r6, r1, r5)
            if (r13 != r8) goto Lb8
            return r8
        Lb8:
            r1 = r7
        Lb9:
            s.a1 r13 = r5.f8086x     // Catch: java.util.concurrent.CancellationException -> L129
            s.f0 r7 = new s.f0     // Catch: java.util.concurrent.CancellationException -> L129
            u7.g r9 = r5.f8085w     // Catch: java.util.concurrent.CancellationException -> L129
            s.r0 r10 = r5.z     // Catch: java.util.concurrent.CancellationException -> L129
            r7.<init>(r1, r9, r10, r4)     // Catch: java.util.concurrent.CancellationException -> L129
            r5.f8084v = r6     // Catch: java.util.concurrent.CancellationException -> L129
            r5.f8081s = r1     // Catch: java.util.concurrent.CancellationException -> L129
            r9 = 3
            r5.f8083u = r9     // Catch: java.util.concurrent.CancellationException -> L129
            c0.s2 r9 = r13.f8011a     // Catch: java.util.concurrent.CancellationException -> L129
            java.lang.Object r9 = r9.getValue()     // Catch: java.util.concurrent.CancellationException -> L129
            s.x1 r9 = (s.x1) r9     // Catch: java.util.concurrent.CancellationException -> L129
            s.r1 r9 = r9.f8313d     // Catch: java.util.concurrent.CancellationException -> L129
            s.z0 r10 = new s.z0     // Catch: java.util.concurrent.CancellationException -> L129
            r10.<init>(r13, r7, r4)     // Catch: java.util.concurrent.CancellationException -> L129
            java.lang.Object r13 = r9.d(r3, r10, r5)     // Catch: java.util.concurrent.CancellationException -> L129
            if (r13 != r0) goto Le1
            goto Le2
        Le1:
            r13 = r2
        Le2:
            if (r13 != r8) goto Le5
            return r8
        Le5:
            r13 = r5
            r5 = r6
        Le7:
            c0.s2 r6 = r13.f8087y     // Catch: java.util.concurrent.CancellationException -> L111
            java.lang.Object r6 = r6.getValue()     // Catch: java.util.concurrent.CancellationException -> L111
            s.a0 r6 = (s.a0) r6     // Catch: java.util.concurrent.CancellationException -> L111
            java.lang.Object r1 = r1.f5715s     // Catch: java.util.concurrent.CancellationException -> L111
            boolean r7 = r1 instanceof s.p     // Catch: java.util.concurrent.CancellationException -> L111
            if (r7 == 0) goto L114
            java.lang.String r7 = "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped"
            v4.d.k(r1, r7)     // Catch: java.util.concurrent.CancellationException -> L111
            s.p r1 = (s.p) r1     // Catch: java.util.concurrent.CancellationException -> L111
            r13.f8084v = r5     // Catch: java.util.concurrent.CancellationException -> L111
            r13.f8081s = r4     // Catch: java.util.concurrent.CancellationException -> L111
            r7 = 4
            r13.f8083u = r7     // Catch: java.util.concurrent.CancellationException -> L111
            java.lang.Object r1 = r6.c(r5, r1, r13)     // Catch: java.util.concurrent.CancellationException -> L111
            if (r1 != r8) goto L10a
            return r8
        L10a:
            r1 = r5
        L10b:
            r5 = r8
            r11 = r1
            r1 = r13
            r13 = r11
            goto L6d
        L111:
            r1 = r5
            r5 = r13
            goto L12a
        L114:
            boolean r1 = r1 instanceof s.m     // Catch: java.util.concurrent.CancellationException -> L111
            if (r1 == 0) goto L126
            r13.f8084v = r5     // Catch: java.util.concurrent.CancellationException -> L111
            r13.f8081s = r4     // Catch: java.util.concurrent.CancellationException -> L111
            r1 = 5
            r13.f8083u = r1     // Catch: java.util.concurrent.CancellationException -> L111
            java.lang.Object r1 = r6.a(r5, r13)     // Catch: java.util.concurrent.CancellationException -> L111
            if (r1 != r8) goto L10a
            return r8
        L126:
            r1 = r13
            r13 = r5
            goto L145
        L129:
            r1 = r6
        L12a:
            c0.s2 r13 = r5.f8087y
            java.lang.Object r13 = r13.getValue()
            s.a0 r13 = (s.a0) r13
            r5.f8084v = r1
            r5.f8081s = r4
            r6 = 6
            r5.f8083u = r6
            java.lang.Object r13 = r13.a(r1, r5)
            if (r13 != r8) goto L140
            return r8
        L140:
            r13 = r1
            r1 = r5
            goto L145
        L143:
            r1 = r5
            r13 = r6
        L145:
            r5 = r8
            goto L6d
        L148:
            return r2
    }
}
