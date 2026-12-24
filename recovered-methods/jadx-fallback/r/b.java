package r;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7501t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7502u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ r.e f7503v;

    public b(r.e r1, c7.e r2) {
            r0 = this;
            r0.f7503v = r1
            r0.<init>(r2)
            return
    }

    @Override // e7.a
    public final c7.e create(java.lang.Object r3, c7.e r4) {
            r2 = this;
            r.b r0 = new r.b
            r.e r1 = r2.f7503v
            r0.<init>(r1, r4)
            r0.f7502u = r3
            return r0
    }

    @Override // i7.e
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            b1.c0 r1 = (b1.c0) r1
            c7.e r2 = (c7.e) r2
            c7.e r1 = r0.create(r1, r2)
            r.b r1 = (r.b) r1
            y6.l r2 = y6.l.f10897a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f7501t
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L2b
            if (r2 == r4) goto L21
            if (r2 != r3) goto L19
            java.lang.Object r2 = r0.f7502u
            b1.c0 r2 = (b1.c0) r2
            w4.c6.w(r18)
            r6 = r18
            r5 = r0
            goto L61
        L19:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L21:
            java.lang.Object r2 = r0.f7502u
            b1.c0 r2 = (b1.c0) r2
            w4.c6.w(r18)
            r5 = r18
            goto L3d
        L2b:
            w4.c6.w(r18)
            java.lang.Object r2 = r0.f7502u
            b1.c0 r2 = (b1.c0) r2
            r0.f7502u = r2
            r0.f7501t = r4
            java.lang.Object r5 = s.w2.c(r2, r0, r3)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            b1.q r5 = (b1.q) r5
            long r6 = r5.f2214a
            b1.p r8 = new b1.p
            r8.<init>(r6)
            r.e r6 = r0.f7503v
            r6.f7551p = r8
            r0.c r7 = new r0.c
            long r8 = r5.f2216c
            r7.<init>(r8)
            r6.f7537b = r7
            r5 = r0
        L54:
            r5.f7502u = r2
            r5.f7501t = r3
            b1.j r6 = b1.j.f2202t
            java.lang.Object r6 = r2.a(r6, r5)
            if (r6 != r1) goto L61
            return r1
        L61:
            b1.i r6 = (b1.i) r6
            java.util.List r6 = r6.f2199a
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = r6.size()
            r7.<init>(r8)
            int r8 = r6.size()
            r9 = 0
            r10 = 0
        L74:
            if (r10 >= r8) goto L87
            java.lang.Object r11 = r6.get(r10)
            r12 = r11
            b1.q r12 = (b1.q) r12
            boolean r12 = r12.f2217d
            if (r12 == 0) goto L84
            r7.add(r11)
        L84:
            int r10 = r10 + 1
            goto L74
        L87:
            int r6 = r7.size()
        L8b:
            r8 = 0
            r.e r10 = r5.f7503v
            if (r9 >= r6) goto La9
            java.lang.Object r11 = r7.get(r9)
            r12 = r11
            b1.q r12 = (b1.q) r12
            long r12 = r12.f2214a
            b1.p r14 = r10.f7551p
            boolean r15 = r14 instanceof b1.p
            if (r15 != 0) goto La0
            goto La6
        La0:
            long r14 = r14.f2213a
            int r16 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r16 == 0) goto Laa
        La6:
            int r9 = r9 + 1
            goto L8b
        La9:
            r11 = r8
        Laa:
            b1.q r11 = (b1.q) r11
            if (r11 != 0) goto Lb5
            java.lang.Object r6 = z6.o.F0(r7)
            r11 = r6
            b1.q r11 = (b1.q) r11
        Lb5:
            if (r11 == 0) goto Lc9
            b1.p r6 = new b1.p
            long r12 = r11.f2214a
            r6.<init>(r12)
            r10.f7551p = r6
            r0.c r6 = new r0.c
            long r11 = r11.f2216c
            r6.<init>(r11)
            r10.f7537b = r6
        Lc9:
            boolean r6 = r7.isEmpty()
            r6 = r6 ^ r4
            if (r6 != 0) goto L54
            r10.f7551p = r8
            y6.l r1 = y6.l.f10897a
            return r1
    }
}
