package c0;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends e7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public java.util.List f2388s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public java.util.List f2389t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public java.util.List f2390u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public java.util.Set f2391v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public java.util.Set f2392w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2393x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public /* synthetic */ c0.h1 f2394y;
    public final /* synthetic */ c0.b2 z;

    public a2(c0.b2 r1, c7.e r2) {
            r0 = this;
            r0.z = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    public static final void d(java.util.List r0, java.util.List r1, java.util.List r2, java.util.Set r3, java.util.Set r4) {
            r0.clear()
            r1.clear()
            r2.clear()
            r3.clear()
            r4.clear()
            return
    }

    public static final void f(java.util.List r6, c0.b2 r7) {
            r6.clear()
            java.lang.Object r0 = r7.f2404b
            monitor-enter(r0)
            java.util.ArrayList r1 = r7.f2411i     // Catch: java.lang.Throwable -> L20
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L20
            r3 = 0
        Ld:
            if (r3 >= r2) goto L22
            java.lang.Object r4 = r1.get(r3)     // Catch: java.lang.Throwable -> L20
            a2.a.v(r4)     // Catch: java.lang.Throwable -> L20
            r4 = r6
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L20
            r5 = 0
            r4.add(r5)     // Catch: java.lang.Throwable -> L20
            int r3 = r3 + 1
            goto Ld
        L20:
            r6 = move-exception
            goto L29
        L22:
            java.util.ArrayList r6 = r7.f2411i     // Catch: java.lang.Throwable -> L20
            r6.clear()     // Catch: java.lang.Throwable -> L20
            monitor-exit(r0)
            return
        L29:
            monitor-exit(r0)
            throw r6
    }

    @Override // i7.f
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r1 = this;
            s7.y r2 = (s7.y) r2
            c0.h1 r3 = (c0.h1) r3
            c7.e r4 = (c7.e) r4
            c0.a2 r2 = new c0.a2
            c0.b2 r0 = r1.z
            r2.<init>(r0, r4)
            r2.f2394y = r3
            y6.l r3 = y6.l.f10897a
            java.lang.Object r2 = r2.invokeSuspend(r3)
            return r2
    }

    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            r19 = this;
            r1 = r19
            d7.a r0 = d7.a.f4017s
            int r2 = r1.f2393x
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L57
            if (r2 == r3) goto L3a
            if (r2 != r4) goto L32
            java.util.Set r2 = r1.f2392w
            java.util.Set r5 = r1.f2391v
            java.util.List r6 = r1.f2390u
            java.util.List r6 = (java.util.List) r6
            java.util.List r7 = r1.f2389t
            java.util.List r7 = (java.util.List) r7
            java.util.List r8 = r1.f2388s
            java.util.List r8 = (java.util.List) r8
            c0.h1 r9 = r1.f2394y
            w4.c6.w(r20)
            r10 = r1
            r1 = r5
            r5 = 2
            r17 = r9
            r9 = r2
            r2 = r17
            r18 = r7
            r7 = r6
            r6 = r18
            goto L11e
        L32:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L3a:
            java.util.Set r2 = r1.f2392w
            java.util.Set r5 = r1.f2391v
            java.util.List r6 = r1.f2390u
            java.util.List r6 = (java.util.List) r6
            java.util.List r7 = r1.f2389t
            java.util.List r7 = (java.util.List) r7
            java.util.List r8 = r1.f2388s
            java.util.List r8 = (java.util.List) r8
            c0.h1 r9 = r1.f2394y
            w4.c6.w(r20)
            r11 = r1
            r10 = r2
            r12 = r5
            r15 = r6
            r14 = r7
            r13 = r8
            r2 = r9
            goto La1
        L57:
            w4.c6.w(r20)
            c0.h1 r2 = r1.f2394y
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.LinkedHashSet r8 = new java.util.LinkedHashSet
            r8.<init>()
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r10 = r1
        L76:
            c0.b2 r11 = r10.z
            c0.b2.p(r11)
            c0.b2 r11 = r10.z
            r10.f2394y = r2
            r12 = r5
            java.util.List r12 = (java.util.List) r12
            r10.f2388s = r12
            r12 = r6
            java.util.List r12 = (java.util.List) r12
            r10.f2389t = r12
            r12 = r7
            java.util.List r12 = (java.util.List) r12
            r10.f2390u = r12
            r10.f2391v = r8
            r10.f2392w = r9
            r10.f2393x = r3
            java.lang.Object r11 = c0.b2.n(r11, r10)
            if (r11 != r0) goto L9b
            return r0
        L9b:
            r13 = r5
            r14 = r6
            r15 = r7
            r12 = r8
            r11 = r10
            r10 = r9
        La1:
            c0.b2 r5 = r11.z
            java.lang.Object r6 = r5.f2404b
            monitor-enter(r6)
            java.util.ArrayList r7 = r5.f2409g     // Catch: java.lang.Throwable -> Ld5
            boolean r7 = r7.isEmpty()     // Catch: java.lang.Throwable -> Ld5
            r7 = r7 ^ r3
            r8 = 0
            if (r7 != 0) goto Lbb
            c0.g r7 = r5.f2403a     // Catch: java.lang.Throwable -> Ld5
            boolean r7 = r7.d()     // Catch: java.lang.Throwable -> Ld5
            if (r7 == 0) goto Lb9
            goto Lbb
        Lb9:
            r7 = 0
            goto Lbc
        Lbb:
            r7 = 1
        Lbc:
            if (r7 != 0) goto Ld8
            c0.b2.r(r5)     // Catch: java.lang.Throwable -> Ld5
            java.util.ArrayList r7 = r5.f2409g     // Catch: java.lang.Throwable -> Ld5
            boolean r7 = r7.isEmpty()     // Catch: java.lang.Throwable -> Ld5
            r7 = r7 ^ r3
            if (r7 != 0) goto Ld8
            c0.g r5 = r5.f2403a     // Catch: java.lang.Throwable -> Ld5
            boolean r5 = r5.d()     // Catch: java.lang.Throwable -> Ld5
            if (r5 == 0) goto Ld3
            goto Ld8
        Ld3:
            r8 = 1
            goto Ld8
        Ld5:
            r0 = move-exception
            goto L12b
        Ld8:
            monitor-exit(r6)
            if (r8 == 0) goto Le2
            r9 = r10
            r10 = r11
            r8 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            goto L76
        Le2:
            u.m r9 = new u.m
            c0.b2 r6 = r11.z
            r16 = 1
            r5 = r9
            r7 = r13
            r8 = r14
            r3 = r9
            r9 = r12
            r20 = r10
            r10 = r15
            r4 = r11
            r11 = r20
            r1 = r12
            r12 = r16
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r4.f2394y = r2
            r5 = r13
            java.util.List r5 = (java.util.List) r5
            r4.f2388s = r5
            r5 = r14
            java.util.List r5 = (java.util.List) r5
            r4.f2389t = r5
            r5 = r15
            java.util.List r5 = (java.util.List) r5
            r4.f2390u = r5
            r4.f2391v = r1
            r9 = r20
            r4.f2392w = r9
            r5 = 2
            r4.f2393x = r5
            java.lang.Object r3 = r2.G(r3, r4)
            if (r3 != r0) goto L11a
            return r0
        L11a:
            r10 = r4
            r8 = r13
            r6 = r14
            r7 = r15
        L11e:
            c0.b2 r3 = r10.z
            c0.b2.o(r3)
            r5 = r8
            r3 = 1
            r4 = 2
            r8 = r1
            r1 = r19
            goto L76
        L12b:
            monitor-exit(r6)
            throw r0
    }
}
