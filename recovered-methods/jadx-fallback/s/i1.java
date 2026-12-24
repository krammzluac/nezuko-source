package s;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8117t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f8118u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ s.y0 f8119v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8120w;

    public i1(s.y0 r1, c0.s2 r2, c7.e r3) {
            r0 = this;
            r0.f8119v = r1
            r0.f8120w = r2
            r0.<init>(r3)
            return
    }

    @Override // e7.a
    public final c7.e create(java.lang.Object r4, c7.e r5) {
            r3 = this;
            s.i1 r0 = new s.i1
            s.y0 r1 = r3.f8119v
            c0.s2 r2 = r3.f8120w
            r0.<init>(r1, r2, r5)
            r0.f8118u = r4
            return r0
    }

    @Override // i7.e
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            b1.c0 r1 = (b1.c0) r1
            c7.e r2 = (c7.e) r2
            c7.e r1 = r0.create(r1, r2)
            s.i1 r1 = (s.i1) r1
            y6.l r2 = y6.l.f10897a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            d7.a r0 = d7.a.f4017s
            int r1 = r12.f8117t
            r2 = 1
            if (r1 == 0) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r1 = r12.f8118u
            b1.c0 r1 = (b1.c0) r1
            w4.c6.w(r13)
            r3 = r1
            r1 = r0
            r0 = r12
            goto L35
        L14:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1c:
            w4.c6.w(r13)
            java.lang.Object r13 = r12.f8118u
            b1.c0 r13 = (b1.c0) r13
            r1 = r13
            r13 = r12
        L25:
            r13.f8118u = r1
            r13.f8117t = r2
            java.lang.Object r3 = s.q1.a(r1, r13)
            if (r3 != r0) goto L30
            return r0
        L30:
            r11 = r0
            r0 = r13
            r13 = r3
            r3 = r1
            r1 = r11
        L35:
            b1.i r13 = (b1.i) r13
            java.util.List r4 = r13.f2199a
            int r5 = r4.size()
            r6 = 0
            r7 = 0
        L3f:
            if (r7 >= r5) goto L53
            java.lang.Object r8 = r4.get(r7)
            b1.q r8 = (b1.q) r8
            boolean r8 = r8.b()
            r8 = r8 ^ r2
            if (r8 != 0) goto L50
            goto Lc4
        L50:
            int r7 = r7 + 1
            goto L3f
        L53:
            b1.d0 r4 = r3.f2159x
            long r4 = r4.z
            s.y0 r4 = r0.f8119v
            s.a r4 = (s.a) r4
            r4.getClass()
            java.lang.String r4 = "$this$calculateMouseWheelScroll"
            v4.d.m(r3, r4)
            long r4 = r0.c.f7783b
            r0.c r7 = new r0.c
            r7.<init>(r4)
            java.util.List r13 = r13.f2199a
            int r4 = r13.size()
            r5 = 0
        L71:
            long r7 = r7.f7787a
            if (r5 >= r4) goto L8a
            java.lang.Object r9 = r13.get(r5)
            b1.q r9 = (b1.q) r9
            long r9 = r9.f2222i
            long r7 = r0.c.f(r7, r9)
            r0.c r9 = new r0.c
            r9.<init>(r7)
            int r5 = r5 + 1
            r7 = r9
            goto L71
        L8a:
            r4 = 64
            float r4 = (float) r4
            float r4 = r3.r(r4)
            float r4 = -r4
            long r4 = r0.c.g(r4, r7)
            c0.s2 r7 = r0.f8120w
            java.lang.Object r7 = r7.getValue()
            s.x1 r7 = (s.x1) r7
            float r4 = r7.e(r4)
            float r4 = r7.d(r4)
            s.r1 r5 = r7.f8313d
            float r4 = r5.b(r4)
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto Lb2
            goto Lc4
        Lb2:
            int r4 = r13.size()
        Lb6:
            if (r6 >= r4) goto Lc4
            java.lang.Object r5 = r13.get(r6)
            b1.q r5 = (b1.q) r5
            r5.a()
            int r6 = r6 + 1
            goto Lb6
        Lc4:
            r13 = r0
            r0 = r1
            r1 = r3
            goto L25
    }
}
