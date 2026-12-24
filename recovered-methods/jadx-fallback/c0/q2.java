package c0;

/* JADX INFO: loaded from: classes.dex */
public final class q2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public java.util.Set f2596s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i7.c f2597t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public u7.g f2598u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public l0.f f2599v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public java.lang.Object f2600w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2601x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2602y;
    public final /* synthetic */ i7.a z;

    public q2(i7.a r1, c7.e r2) {
            r0 = this;
            r0.z = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // e7.a
    public final c7.e create(java.lang.Object r3, c7.e r4) {
            r2 = this;
            c0.q2 r0 = new c0.q2
            i7.a r1 = r2.z
            r0.<init>(r1, r4)
            r0.f2602y = r3
            return r0
    }

    @Override // i7.e
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            v7.f r1 = (v7.f) r1
            c7.e r2 = (c7.e) r2
            c7.e r1 = r0.create(r1, r2)
            c0.q2 r1 = (c0.q2) r1
            y6.l r2 = y6.l.f10897a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            r16 = this;
            r1 = r16
            d7.a r0 = d7.a.f4017s
            int r2 = r1.f2601x
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 3
            r7 = 1
            if (r2 == 0) goto L5a
            if (r2 == r7) goto L48
            if (r2 == r5) goto L32
            if (r2 != r6) goto L2a
            java.lang.Object r2 = r1.f2600w
            l0.f r8 = r1.f2599v
            u7.g r9 = r1.f2598u
            i7.c r10 = r1.f2597t
            java.util.Set r11 = r1.f2596s
            java.lang.Object r12 = r1.f2602y
            v7.f r12 = (v7.f) r12
            w4.c6.w(r17)     // Catch: java.lang.Throwable -> L27
            r13 = r1
            goto L164
        L27:
            r0 = move-exception
            goto L180
        L2a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L32:
            java.lang.Object r2 = r1.f2600w
            l0.f r8 = r1.f2599v
            u7.g r9 = r1.f2598u
            i7.c r10 = r1.f2597t
            java.util.Set r11 = r1.f2596s
            java.lang.Object r12 = r1.f2602y
            v7.f r12 = (v7.f) r12
            w4.c6.w(r17)     // Catch: java.lang.Throwable -> L27
            r14 = r17
            r13 = r1
            goto Ld2
        L48:
            java.lang.Object r2 = r1.f2600w
            l0.f r8 = r1.f2599v
            u7.g r9 = r1.f2598u
            i7.c r10 = r1.f2597t
            java.util.Set r11 = r1.f2596s
            java.lang.Object r12 = r1.f2602y
            v7.f r12 = (v7.f) r12
            w4.c6.w(r17)     // Catch: java.lang.Throwable -> L27
            goto Lbc
        L5a:
            w4.c6.w(r17)
            java.lang.Object r2 = r1.f2602y
            r12 = r2
            v7.f r12 = (v7.f) r12
            java.util.LinkedHashSet r11 = new java.util.LinkedHashSet
            r11.<init>()
            c0.p0 r10 = new c0.p0
            r10.<init>(r6, r11)
            r2 = 2147483647(0x7fffffff, float:NaN)
            r8 = 6
            u7.c r9 = s7.z.b(r2, r3, r8)
            c0.y1 r2 = new c0.y1
            r2.<init>(r7, r9)
            g4.b r8 = l0.o.f6210a
            l0.n r8 = l0.n.f6208u
            l0.o.f(r8)
            java.lang.Object r8 = l0.o.f6211b
            monitor-enter(r8)
            java.util.ArrayList r13 = l0.o.f6215f     // Catch: java.lang.Throwable -> L186
            r13.add(r2)     // Catch: java.lang.Throwable -> L186
            monitor-exit(r8)
            l0.h r8 = new l0.h
            r8.<init>(r2, r4)
            l0.i r2 = l0.o.i()     // Catch: java.lang.Throwable -> L27
            l0.i r2 = r2.r(r10)     // Catch: java.lang.Throwable -> L27
            i7.a r13 = r1.z     // Catch: java.lang.Throwable -> L27
            l0.i r14 = r2.i()     // Catch: java.lang.Throwable -> L17b
            java.lang.Object r13 = r13.invoke()     // Catch: java.lang.Throwable -> L175
            l0.i.o(r14)     // Catch: java.lang.Throwable -> L17b
            r2.c()     // Catch: java.lang.Throwable -> L27
            r1.f2602y = r12     // Catch: java.lang.Throwable -> L27
            r1.f2596s = r11     // Catch: java.lang.Throwable -> L27
            r1.f2597t = r10     // Catch: java.lang.Throwable -> L27
            r1.f2598u = r9     // Catch: java.lang.Throwable -> L27
            r1.f2599v = r8     // Catch: java.lang.Throwable -> L27
            r1.f2600w = r13     // Catch: java.lang.Throwable -> L27
            r1.f2601x = r7     // Catch: java.lang.Throwable -> L27
            java.lang.Object r2 = r12.e(r13, r1)     // Catch: java.lang.Throwable -> L27
            if (r2 != r0) goto Lbb
            return r0
        Lbb:
            r2 = r13
        Lbc:
            r13 = r1
        Lbd:
            r13.f2602y = r12     // Catch: java.lang.Throwable -> L27
            r13.f2596s = r11     // Catch: java.lang.Throwable -> L27
            r13.f2597t = r10     // Catch: java.lang.Throwable -> L27
            r13.f2598u = r9     // Catch: java.lang.Throwable -> L27
            r13.f2599v = r8     // Catch: java.lang.Throwable -> L27
            r13.f2600w = r2     // Catch: java.lang.Throwable -> L27
            r13.f2601x = r5     // Catch: java.lang.Throwable -> L27
            java.lang.Object r14 = r9.d(r13)     // Catch: java.lang.Throwable -> L27
            if (r14 != r0) goto Ld2
            return r0
        Ld2:
            java.util.Set r14 = (java.util.Set) r14     // Catch: java.lang.Throwable -> L27
            r15 = 0
        Ld5:
            if (r15 != 0) goto L11b
            int r15 = r11.size()     // Catch: java.lang.Throwable -> L27
            int r3 = r14.size()     // Catch: java.lang.Throwable -> L27
            if (r15 >= r3) goto Lfd
            boolean r3 = r11.isEmpty()     // Catch: java.lang.Throwable -> L27
            if (r3 == 0) goto Le8
            goto L119
        Le8:
            java.util.Iterator r3 = r11.iterator()     // Catch: java.lang.Throwable -> L27
        Lec:
            boolean r15 = r3.hasNext()     // Catch: java.lang.Throwable -> L27
            if (r15 == 0) goto L119
            java.lang.Object r15 = r3.next()     // Catch: java.lang.Throwable -> L27
            boolean r15 = r14.contains(r15)     // Catch: java.lang.Throwable -> L27
            if (r15 == 0) goto Lec
            goto L11b
        Lfd:
            boolean r3 = r14.isEmpty()     // Catch: java.lang.Throwable -> L27
            if (r3 == 0) goto L104
            goto L119
        L104:
            java.util.Iterator r3 = r14.iterator()     // Catch: java.lang.Throwable -> L27
        L108:
            boolean r14 = r3.hasNext()     // Catch: java.lang.Throwable -> L27
            if (r14 == 0) goto L119
            java.lang.Object r14 = r3.next()     // Catch: java.lang.Throwable -> L27
            boolean r14 = r11.contains(r14)     // Catch: java.lang.Throwable -> L27
            if (r14 == 0) goto L108
            goto L11b
        L119:
            r15 = 0
            goto L11c
        L11b:
            r15 = 1
        L11c:
            java.lang.Object r3 = r9.i()     // Catch: java.lang.Throwable -> L27
            boolean r14 = r3 instanceof u7.i     // Catch: java.lang.Throwable -> L27
            if (r14 != 0) goto L125
            goto L126
        L125:
            r3 = 0
        L126:
            r14 = r3
            java.util.Set r14 = (java.util.Set) r14     // Catch: java.lang.Throwable -> L27
            if (r14 != 0) goto L172
            if (r15 == 0) goto L164
            r11.clear()     // Catch: java.lang.Throwable -> L27
            l0.i r3 = l0.o.i()     // Catch: java.lang.Throwable -> L27
            l0.i r3 = r3.r(r10)     // Catch: java.lang.Throwable -> L27
            i7.a r14 = r13.z     // Catch: java.lang.Throwable -> L27
            l0.i r15 = r3.i()     // Catch: java.lang.Throwable -> L16d
            java.lang.Object r14 = r14.invoke()     // Catch: java.lang.Throwable -> L167
            l0.i.o(r15)     // Catch: java.lang.Throwable -> L16d
            r3.c()     // Catch: java.lang.Throwable -> L27
            boolean r3 = v4.d.c(r14, r2)     // Catch: java.lang.Throwable -> L27
            if (r3 != 0) goto L164
            r13.f2602y = r12     // Catch: java.lang.Throwable -> L27
            r13.f2596s = r11     // Catch: java.lang.Throwable -> L27
            r13.f2597t = r10     // Catch: java.lang.Throwable -> L27
            r13.f2598u = r9     // Catch: java.lang.Throwable -> L27
            r13.f2599v = r8     // Catch: java.lang.Throwable -> L27
            r13.f2600w = r14     // Catch: java.lang.Throwable -> L27
            r13.f2601x = r6     // Catch: java.lang.Throwable -> L27
            java.lang.Object r2 = r12.e(r14, r13)     // Catch: java.lang.Throwable -> L27
            if (r2 != r0) goto L163
            return r0
        L163:
            r2 = r14
        L164:
            r3 = 0
            goto Lbd
        L167:
            r0 = move-exception
            r2 = r0
            l0.i.o(r15)     // Catch: java.lang.Throwable -> L16d
            throw r2     // Catch: java.lang.Throwable -> L16d
        L16d:
            r0 = move-exception
            r3.c()     // Catch: java.lang.Throwable -> L27
            throw r0     // Catch: java.lang.Throwable -> L27
        L172:
            r3 = 0
            goto Ld5
        L175:
            r0 = move-exception
            r3 = r0
            l0.i.o(r14)     // Catch: java.lang.Throwable -> L17b
            throw r3     // Catch: java.lang.Throwable -> L17b
        L17b:
            r0 = move-exception
            r2.c()     // Catch: java.lang.Throwable -> L27
            throw r0     // Catch: java.lang.Throwable -> L27
        L180:
            l0.h r8 = (l0.h) r8
            r8.a()
            throw r0
        L186:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
    }
}
