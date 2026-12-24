package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
public final class l1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u7.p f1035s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public u7.b f1036t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1037u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ u7.g f1038v;

    public l1(u7.g r1, c7.e r2) {
            r0 = this;
            r0.f1038v = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // e7.a
    public final c7.e create(java.lang.Object r2, c7.e r3) {
            r1 = this;
            androidx.compose.ui.platform.l1 r2 = new androidx.compose.ui.platform.l1
            u7.g r0 = r1.f1038v
            r2.<init>(r0, r3)
            return r2
    }

    @Override // i7.e
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            s7.y r1 = (s7.y) r1
            c7.e r2 = (c7.e) r2
            c7.e r1 = r0.create(r1, r2)
            androidx.compose.ui.platform.l1 r1 = (androidx.compose.ui.platform.l1) r1
            y6.l r2 = y6.l.f10897a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            d7.a r0 = d7.a.f4017s
            int r1 = r8.f1037u
            r2 = 1
            if (r1 == 0) goto L20
            if (r1 != r2) goto L18
            u7.b r1 = r8.f1036t
            u7.p r3 = r8.f1035s
            w4.c6.w(r9)     // Catch: java.lang.Throwable -> L15
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r8
            goto L3e
        L15:
            r9 = move-exception
            goto L7f
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L20:
            w4.c6.w(r9)
            u7.g r3 = r8.f1038v
            u7.b r9 = r3.iterator()     // Catch: java.lang.Throwable -> L15
            r1 = r9
            r9 = r8
        L2b:
            r9.f1035s = r3     // Catch: java.lang.Throwable -> L15
            r9.f1036t = r1     // Catch: java.lang.Throwable -> L15
            r9.f1037u = r2     // Catch: java.lang.Throwable -> L15
            java.lang.Object r4 = r1.b(r9)     // Catch: java.lang.Throwable -> L15
            if (r4 != r0) goto L38
            return r0
        L38:
            r7 = r0
            r0 = r9
            r9 = r4
            r4 = r3
            r3 = r1
            r1 = r7
        L3e:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L76
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L76
            if (r9 == 0) goto L78
            java.lang.Object r9 = r3.c()     // Catch: java.lang.Throwable -> L76
            y6.l r9 = (y6.l) r9     // Catch: java.lang.Throwable -> L76
            java.lang.Object r9 = l0.o.f6211b     // Catch: java.lang.Throwable -> L76
            monitor-enter(r9)     // Catch: java.lang.Throwable -> L76
            java.util.concurrent.atomic.AtomicReference r5 = l0.o.f6217h     // Catch: java.lang.Throwable -> L65
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> L65
            l0.b r5 = (l0.b) r5     // Catch: java.lang.Throwable -> L65
            java.util.Set r5 = r5.f6157g     // Catch: java.lang.Throwable -> L65
            r6 = 0
            if (r5 == 0) goto L67
            boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L65
            r5 = r5 ^ r2
            if (r5 != r2) goto L67
            r6 = 1
            goto L67
        L65:
            r0 = move-exception
            goto L72
        L67:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L76
            if (r6 == 0) goto L6d
            l0.o.a()     // Catch: java.lang.Throwable -> L76
        L6d:
            r9 = r0
            r0 = r1
            r1 = r3
            r3 = r4
            goto L2b
        L72:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L76
            throw r0     // Catch: java.lang.Throwable -> L76
        L74:
            r3 = r4
            goto L7f
        L76:
            r9 = move-exception
            goto L74
        L78:
            r9 = 0
            j7.v.g(r4, r9)
            y6.l r9 = y6.l.f10897a
            return r9
        L7f:
            throw r9     // Catch: java.lang.Throwable -> L80
        L80:
            r0 = move-exception
            j7.v.g(r3, r9)
            throw r0
    }
}
