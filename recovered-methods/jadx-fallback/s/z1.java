package s;

/* JADX INFO: loaded from: classes.dex */
public final class z1 extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f8352t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8353u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f8354v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ b1.q f8355w;

    public z1(b1.q r1, c7.e r2) {
            r0 = this;
            r0.f8355w = r1
            r0.<init>(r2)
            return
    }

    @Override // e7.a
    public final c7.e create(java.lang.Object r3, c7.e r4) {
            r2 = this;
            s.z1 r0 = new s.z1
            b1.q r1 = r2.f8355w
            r0.<init>(r1, r4)
            r0.f8354v = r3
            return r0
    }

    @Override // i7.e
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            b1.c0 r1 = (b1.c0) r1
            c7.e r2 = (c7.e) r2
            c7.e r1 = r0.create(r1, r2)
            s.z1 r1 = (s.z1) r1
            y6.l r2 = y6.l.f10897a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            d7.a r0 = d7.a.f4017s
            int r1 = r10.f8353u
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            long r3 = r10.f8352t
            java.lang.Object r1 = r10.f8354v
            b1.c0 r1 = (b1.c0) r1
            w4.c6.w(r11)
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r10
            goto L4b
        L17:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1f:
            w4.c6.w(r11)
            java.lang.Object r11 = r10.f8354v
            b1.c0 r11 = (b1.c0) r11
            b1.q r1 = r10.f8355w
            long r3 = r1.f2215b
            b1.d0 r1 = r11.f2159x
            androidx.compose.ui.platform.h2 r1 = r1.f2164t
            r1.c()
            r5 = 40
            long r5 = r5 + r3
            r1 = r11
            r3 = r5
            r11 = r10
        L37:
            r11.f8354v = r1
            r11.f8352t = r3
            r11.f8353u = r2
            r5 = 3
            java.lang.Object r5 = s.w2.c(r1, r11, r5)
            if (r5 != r0) goto L45
            return r0
        L45:
            r9 = r0
            r0 = r11
            r11 = r5
            r4 = r3
            r3 = r1
            r1 = r9
        L4b:
            b1.q r11 = (b1.q) r11
            long r6 = r11.f2215b
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 < 0) goto L54
            return r11
        L54:
            r11 = r0
            r0 = r1
            r1 = r3
            r3 = r4
            goto L37
    }
}
