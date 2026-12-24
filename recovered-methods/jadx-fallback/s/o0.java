package s;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8189t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f8190u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ c7.j f8191v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i7.e f8192w;

    public o0(c7.j r1, i7.e r2, c7.e r3) {
            r0 = this;
            r0.f8191v = r1
            r0.f8192w = r2
            r0.<init>(r3)
            return
    }

    @Override // e7.a
    public final c7.e create(java.lang.Object r4, c7.e r5) {
            r3 = this;
            s.o0 r0 = new s.o0
            c7.j r1 = r3.f8191v
            i7.e r2 = r3.f8192w
            r0.<init>(r1, r2, r5)
            r0.f8190u = r4
            return r0
    }

    @Override // i7.e
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            b1.c0 r1 = (b1.c0) r1
            c7.e r2 = (c7.e) r2
            c7.e r1 = r0.create(r1, r2)
            s.o0 r1 = (s.o0) r1
            y6.l r2 = y6.l.f10897a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            d7.a r0 = d7.a.f4017s
            int r1 = r8.f8189t
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L35
            if (r1 == r4) goto L2c
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r1 = r8.f8190u
            b1.c0 r1 = (b1.c0) r1
            w4.c6.w(r9)
            goto L26
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1f:
            java.lang.Object r1 = r8.f8190u
            b1.c0 r1 = (b1.c0) r1
            w4.c6.w(r9)     // Catch: java.util.concurrent.CancellationException -> L28
        L26:
            r9 = r1
            goto L3c
        L28:
            r9 = move-exception
            r5 = r1
            r1 = r8
            goto L6e
        L2c:
            java.lang.Object r1 = r8.f8190u
            b1.c0 r1 = (b1.c0) r1
            w4.c6.w(r9)     // Catch: java.util.concurrent.CancellationException -> L28
            r9 = r8
            goto L55
        L35:
            w4.c6.w(r9)
            java.lang.Object r9 = r8.f8190u
            b1.c0 r9 = (b1.c0) r9
        L3c:
            r1 = r8
        L3d:
            c7.j r5 = r1.f8191v
            boolean r5 = s7.z.F(r5)
            if (r5 == 0) goto L84
            i7.e r5 = r1.f8192w     // Catch: java.util.concurrent.CancellationException -> L6a
            r1.f8190u = r9     // Catch: java.util.concurrent.CancellationException -> L6a
            r1.f8189t = r4     // Catch: java.util.concurrent.CancellationException -> L6a
            java.lang.Object r5 = r5.invoke(r9, r1)     // Catch: java.util.concurrent.CancellationException -> L6a
            if (r5 != r0) goto L52
            return r0
        L52:
            r7 = r1
            r1 = r9
            r9 = r7
        L55:
            r9.f8190u = r1     // Catch: java.util.concurrent.CancellationException -> L64
            r9.f8189t = r3     // Catch: java.util.concurrent.CancellationException -> L64
            java.lang.Object r5 = s7.z.m(r1, r9)     // Catch: java.util.concurrent.CancellationException -> L64
            if (r5 != r0) goto L60
            return r0
        L60:
            r7 = r1
            r1 = r9
            r9 = r7
            goto L3d
        L64:
            r5 = move-exception
            r7 = r1
            r1 = r9
            r9 = r5
            r5 = r7
            goto L6e
        L6a:
            r5 = move-exception
            r7 = r5
            r5 = r9
            r9 = r7
        L6e:
            c7.j r6 = r1.f8191v
            boolean r6 = s7.z.F(r6)
            if (r6 == 0) goto L83
            r1.f8190u = r5
            r1.f8189t = r2
            java.lang.Object r9 = s7.z.m(r5, r1)
            if (r9 != r0) goto L81
            return r0
        L81:
            r9 = r5
            goto L3d
        L83:
            throw r9
        L84:
            y6.l r9 = y6.l.f10897a
            return r9
    }
}
