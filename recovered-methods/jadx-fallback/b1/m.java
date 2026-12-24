package b1;

/* JADX INFO: loaded from: classes.dex */
public final class m extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2205t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2206u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f2207v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ b1.o f2208w;

    public m(boolean r1, b1.o r2, b1.l r3, c7.e r4) {
            r0 = this;
            r0.f2207v = r1
            r0.f2208w = r2
            r0.<init>(r4)
            return
    }

    @Override // e7.a
    public final c7.e create(java.lang.Object r5, c7.e r6) {
            r4 = this;
            b1.m r0 = new b1.m
            b1.o r1 = r4.f2208w
            r2 = 0
            boolean r3 = r4.f2207v
            r0.<init>(r3, r1, r2, r6)
            r0.f2206u = r5
            return r0
    }

    @Override // i7.e
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            b1.c0 r1 = (b1.c0) r1
            c7.e r2 = (c7.e) r2
            c7.e r1 = r0.create(r1, r2)
            b1.m r1 = (b1.m) r1
            y6.l r2 = y6.l.f10897a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            d7.a r0 = d7.a.f4017s
            int r1 = r11.f2205t
            r2 = 1
            if (r1 == 0) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r1 = r11.f2206u
            b1.c0 r1 = (b1.c0) r1
            w4.c6.w(r12)
            r3 = r1
            r1 = r0
            r0 = r11
            goto L3e
        L14:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1c:
            w4.c6.w(r12)
            java.lang.Object r12 = r11.f2206u
            b1.c0 r12 = (b1.c0) r12
            r1 = r12
            r12 = r11
        L25:
            boolean r3 = r12.f2207v
            if (r3 == 0) goto L2c
            b1.j r3 = b1.j.f2202t
            goto L2e
        L2c:
            b1.j r3 = b1.j.f2201s
        L2e:
            r12.f2206u = r1
            r12.f2205t = r2
            java.lang.Object r3 = r1.a(r3, r12)
            if (r3 != r0) goto L39
            return r0
        L39:
            r10 = r0
            r0 = r12
            r12 = r3
            r3 = r1
            r1 = r10
        L3e:
            b1.i r12 = (b1.i) r12
            int r4 = r12.f2200b
            r5 = 2
            boolean r4 = v4.d.E(r4, r5)
            r5 = 0
            if (r4 == 0) goto L5f
            java.util.List r4 = r12.f2199a
            java.lang.Object r4 = r4.get(r5)
            b1.q r4 = (b1.q) r4
            b1.d0 r6 = r3.f2159x
            long r6 = r6.z
            long r8 = r0.f.f7801b
            boolean r4 = s4.h.R(r4, r6, r8)
            if (r4 == 0) goto L5f
            r5 = 1
        L5f:
            int r12 = r12.f2200b
            r4 = 5
            boolean r12 = v4.d.E(r12, r4)
            if (r12 != 0) goto L7c
            if (r5 != 0) goto L7c
            b1.o r12 = r0.f2208w
            androidx.compose.ui.platform.u r12 = (androidx.compose.ui.platform.u) r12
            r12.getClass()
            r4 = 0
            java.lang.String r5 = "value"
            v4.d.m(r4, r5)
            androidx.compose.ui.platform.AndroidComposeView r12 = r12.f1118a
            r12.getClass()
        L7c:
            r12 = r0
            r0 = r1
            r1 = r3
            goto L25
    }
}
