package q;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u7.b f7167s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7168t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7169u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ u7.g f7170v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ q.c f7171w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f7172x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f7173y;

    public f(u7.g r1, q.c r2, c0.s2 r3, c0.s2 r4, c7.e r5) {
            r0 = this;
            r0.f7170v = r1
            r0.f7171w = r2
            r0.f7172x = r3
            r0.f7173y = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // e7.a
    public final c7.e create(java.lang.Object r8, c7.e r9) {
            r7 = this;
            q.f r6 = new q.f
            u7.g r1 = r7.f7170v
            q.c r2 = r7.f7171w
            c0.s2 r3 = r7.f7172x
            c0.s2 r4 = r7.f7173y
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f7169u = r8
            return r6
    }

    @Override // i7.e
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            s7.y r1 = (s7.y) r1
            c7.e r2 = (c7.e) r2
            c7.e r1 = r0.create(r1, r2)
            q.f r1 = (q.f) r1
            y6.l r2 = y6.l.f10897a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f7168t
            r3 = 1
            if (r2 == 0) goto L20
            if (r2 != r3) goto L18
            u7.b r2 = r0.f7167s
            java.lang.Object r4 = r0.f7169u
            s7.y r4 = (s7.y) r4
            w4.c6.w(r18)
            r6 = r18
            r5 = r0
            goto L40
        L18:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L20:
            w4.c6.w(r18)
            java.lang.Object r2 = r0.f7169u
            s7.y r2 = (s7.y) r2
            u7.g r4 = r0.f7170v
            u7.b r4 = r4.iterator()
            r5 = r0
            r16 = r4
            r4 = r2
            r2 = r16
        L33:
            r5.f7169u = r4
            r5.f7167s = r2
            r5.f7168t = r3
            java.lang.Object r6 = r2.b(r5)
            if (r6 != r1) goto L40
            return r1
        L40:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L71
            java.lang.Object r6 = r2.c()
            u7.g r7 = r5.f7170v
            java.lang.Object r7 = r7.i()
            boolean r8 = r7 instanceof u7.i
            r9 = 0
            if (r8 != 0) goto L58
            goto L59
        L58:
            r7 = r9
        L59:
            if (r7 != 0) goto L5d
            r11 = r6
            goto L5e
        L5d:
            r11 = r7
        L5e:
            q.e r6 = new q.e
            q.c r12 = r5.f7171w
            c0.s2 r13 = r5.f7172x
            c0.s2 r14 = r5.f7173y
            r15 = 0
            r10 = r6
            r10.<init>(r11, r12, r13, r14, r15)
            r7 = 3
            r8 = 0
            j7.v.o(r4, r9, r8, r6, r7)
            goto L33
        L71:
            y6.l r1 = y6.l.f10897a
            return r1
    }
}
