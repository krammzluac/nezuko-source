package s;

/* JADX INFO: loaded from: classes.dex */
public final class y2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q.n f8336e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q.m1 f8337f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f8338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q.n f8339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8341d;

    static {
            q.n r0 = new q.n
            r1 = 0
            r0.<init>(r1)
            s.y2.f8336e = r0
            r0 = 7
            r2 = 0
            q.m0 r0 = i8.d.Y(r1, r2, r0)
            q.g1 r1 = q.h1.f7191a
            java.lang.String r3 = "converter"
            v4.d.m(r1, r3)
            q.m1 r3 = new q.m1
            java.lang.Object r4 = r0.f7250c
            if (r4 != 0) goto L1c
            goto L25
        L1c:
            i7.c r1 = r1.f7187a
            java.lang.Object r1 = r1.invoke(r4)
            r2 = r1
            q.q r2 = (q.q) r2
        L25:
            float r1 = r0.f7248a
            float r0 = r0.f7249b
            r3.<init>(r1, r0, r2)
            s.y2.f8337f = r3
            return
    }

    public final java.lang.Object a(p.v r18, r.j0 r19, c7.e r20) {
            r17 = this;
            r1 = r17
            r0 = r20
            boolean r2 = r0 instanceof s.x2
            if (r2 == 0) goto L17
            r2 = r0
            s.x2 r2 = (s.x2) r2
            int r3 = r2.f8323y
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f8323y = r3
            goto L1c
        L17:
            s.x2 r2 = new s.x2
            r2.<init>(r1, r0)
        L1c:
            java.lang.Object r0 = r2.f8321w
            d7.a r3 = d7.a.f4017s
            int r4 = r2.f8323y
            q.n r5 = s.y2.f8336e
            r6 = 0
            r7 = -9223372036854775808
            r9 = 0
            r10 = 2
            r11 = 1
            if (r4 == 0) goto L5e
            if (r4 == r11) goto L46
            if (r4 != r10) goto L3e
            y6.a r3 = r2.f8318t
            i7.a r3 = (i7.a) r3
            s.y2 r2 = r2.f8317s
            w4.c6.w(r0)     // Catch: java.lang.Throwable -> L3b
            goto Le7
        L3b:
            r0 = move-exception
            goto Lf5
        L3e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L46:
            float r4 = r2.f8320v
            i7.a r12 = r2.f8319u
            y6.a r13 = r2.f8318t
            i7.c r13 = (i7.c) r13
            s.y2 r14 = r2.f8317s
            w4.c6.w(r0)     // Catch: java.lang.Throwable -> L5a
            r0 = r13
            r13 = r4
            r4 = r2
            r2 = r12
            r12 = r3
            r3 = r14
            goto Lb6
        L5a:
            r0 = move-exception
            r2 = r14
            goto Lf5
        L5e:
            w4.c6.w(r0)
            boolean r0 = r1.f8340c
            r0 = r0 ^ r11
            if (r0 == 0) goto Lfc
            c7.j r0 = r2.getContext()
            n0.a r4 = n0.a.A
            c7.h r0 = r0.f(r4)
            n0.p r0 = (n0.p) r0
            if (r0 == 0) goto L79
            float r0 = r0.t()
            goto L7b
        L79:
            r0 = 1065353216(0x3f800000, float:1.0)
        L7b:
            r1.f8340c = r11
            r13 = r0
            r4 = r2
            r12 = r3
            r0 = r18
            r2 = r19
            r3 = r1
        L85:
            float r14 = r3.f8341d     // Catch: java.lang.Throwable -> Lf3
            float r14 = java.lang.Math.abs(r14)     // Catch: java.lang.Throwable -> Lf3
            r15 = 1008981770(0x3c23d70a, float:0.01)
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            if (r14 >= 0) goto L98
        L92:
            r16 = r3
            r3 = r2
            r2 = r16
            goto Lbe
        L98:
            r.n r14 = new r.n     // Catch: java.lang.Throwable -> Lf3
            r14.<init>(r3, r13, r0)     // Catch: java.lang.Throwable -> Lf3
            r4.f8317s = r3     // Catch: java.lang.Throwable -> Lf3
            r4.f8318t = r0     // Catch: java.lang.Throwable -> Lf3
            r4.f8319u = r2     // Catch: java.lang.Throwable -> Lf3
            r4.f8320v = r13     // Catch: java.lang.Throwable -> Lf3
            r4.f8323y = r11     // Catch: java.lang.Throwable -> Lf3
            c7.j r15 = r4.getContext()     // Catch: java.lang.Throwable -> Lf3
            c0.h1 r15 = c0.e0.v(r15)     // Catch: java.lang.Throwable -> Lf3
            java.lang.Object r14 = r15.G(r14, r4)     // Catch: java.lang.Throwable -> Lf3
            if (r14 != r12) goto Lb6
            return r12
        Lb6:
            r2.invoke()     // Catch: java.lang.Throwable -> Lf3
            int r14 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r14 != 0) goto L85
            goto L92
        Lbe:
            float r11 = r2.f8341d     // Catch: java.lang.Throwable -> L3b
            float r11 = java.lang.Math.abs(r11)     // Catch: java.lang.Throwable -> L3b
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 != 0) goto Lc9
            goto Lea
        Lc9:
            r.p r9 = new r.p     // Catch: java.lang.Throwable -> L3b
            r11 = 6
            r9.<init>(r2, r11, r0)     // Catch: java.lang.Throwable -> L3b
            r4.f8317s = r2     // Catch: java.lang.Throwable -> L3b
            r4.f8318t = r3     // Catch: java.lang.Throwable -> L3b
            r0 = 0
            r4.f8319u = r0     // Catch: java.lang.Throwable -> L3b
            r4.f8323y = r10     // Catch: java.lang.Throwable -> L3b
            c7.j r0 = r4.getContext()     // Catch: java.lang.Throwable -> L3b
            c0.h1 r0 = c0.e0.v(r0)     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r0 = r0.G(r9, r4)     // Catch: java.lang.Throwable -> L3b
            if (r0 != r12) goto Le7
            return r12
        Le7:
            r3.invoke()     // Catch: java.lang.Throwable -> L3b
        Lea:
            r2.f8338a = r7
            r2.f8339b = r5
            r2.f8340c = r6
            y6.l r0 = y6.l.f10897a
            return r0
        Lf3:
            r0 = move-exception
            r2 = r3
        Lf5:
            r2.f8338a = r7
            r2.f8339b = r5
            r2.f8340c = r6
            throw r0
        Lfc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Check failed."
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
    }
}
