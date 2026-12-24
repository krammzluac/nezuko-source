package f1;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1.j1 f4327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0.h f4328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0.h f4329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0.h f4330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0.h f4331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4332f;

    public e(g1.j1 r4) {
            r3 = this;
            java.lang.String r0 = "owner"
            v4.d.m(r4, r0)
            r3.<init>()
            r3.f4327a = r4
            d0.h r4 = new d0.h
            r0 = 16
            g1.e[] r1 = new g1.e[r0]
            r4.<init>()
            r4.f3807s = r1
            r1 = 0
            r4.f3809u = r1
            r3.f4328b = r4
            d0.h r4 = new d0.h
            f1.c[] r2 = new f1.c[r0]
            r4.<init>()
            r4.f3807s = r2
            r4.f3809u = r1
            r3.f4329c = r4
            d0.h r4 = new d0.h
            g1.i0[] r2 = new g1.i0[r0]
            r4.<init>()
            r4.f3807s = r2
            r4.f3809u = r1
            r3.f4330d = r4
            d0.h r4 = new d0.h
            f1.c[] r0 = new f1.c[r0]
            r4.<init>()
            r4.f3807s = r0
            r4.f3809u = r1
            r3.f4331e = r4
            return
    }

    public static void b(n0.n r5, f1.c r6, java.util.HashSet r7) {
            n0.n r5 = r5.f6639s
            boolean r0 = r5.B
            if (r0 == 0) goto L6d
            d0.h r0 = new d0.h
            r1 = 16
            n0.n[] r1 = new n0.n[r1]
            r0.<init>()
            r0.f3807s = r1
            r1 = 0
            r0.f3809u = r1
            n0.n r1 = r5.f6643w
            if (r1 != 0) goto L1c
        L18:
            g1.h.b(r0, r5)
            goto L1f
        L1c:
            r0.b(r1)
        L1f:
            boolean r5 = r0.k()
            if (r5 == 0) goto L6c
            int r5 = r0.f3809u
            int r5 = r5 + (-1)
            java.lang.Object r5 = r0.m(r5)
            n0.n r5 = (n0.n) r5
            int r1 = r5.f6641u
            r1 = r1 & 32
            if (r1 == 0) goto L18
            r1 = r5
        L36:
            if (r1 == 0) goto L18
            int r2 = r1.f6640t
            r2 = r2 & 32
            if (r2 == 0) goto L69
            boolean r2 = r1 instanceof f1.f
            if (r2 == 0) goto L69
            r2 = r1
            f1.f r2 = (f1.f) r2
            boolean r3 = r2 instanceof g1.e
            if (r3 == 0) goto L5d
            r3 = r2
            g1.e r3 = (g1.e) r3
            n0.m r4 = r3.C
            boolean r4 = r4 instanceof f1.d
            if (r4 == 0) goto L5d
            java.util.HashSet r3 = r3.F
            boolean r3 = r3.contains(r6)
            if (r3 == 0) goto L5d
            r7.add(r2)
        L5d:
            q4.a r2 = r2.e()
            boolean r2 = r2.H(r6)
            r2 = r2 ^ 1
            if (r2 == 0) goto L1f
        L69:
            n0.n r1 = r1.f6643w
            goto L36
        L6c:
            return
        L6d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Check failed."
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }

    public final void a() {
            r2 = this;
            boolean r0 = r2.f4332f
            if (r0 != 0) goto L15
            r0 = 1
            r2.f4332f = r0
            r.j0 r0 = new r.j0
            r1 = 12
            r0.<init>(r1, r2)
            g1.j1 r1 = r2.f4327a
            androidx.compose.ui.platform.AndroidComposeView r1 = (androidx.compose.ui.platform.AndroidComposeView) r1
            r1.B(r0)
        L15:
            return
    }
}
