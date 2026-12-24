package s;

/* JADX INFO: loaded from: classes.dex */
public abstract class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s.e0 f8300a = null;

    static {
            s.e0 r0 = new s.e0
            r1 = 0
            r2 = 2
            r0.<init>(r2, r1)
            s.w2.f8300a = r0
            return
    }

    public static final java.lang.Object a(b1.c0 r8, c7.e r9) {
            boolean r0 = r9 instanceof s.a2
            if (r0 == 0) goto L13
            r0 = r9
            s.a2 r0 = (s.a2) r0
            int r1 = r0.f8015u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8015u = r1
            goto L18
        L13:
            s.a2 r0 = new s.a2
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f8014t
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f8015u
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            b1.c0 r8 = r0.f8013s
            w4.c6.w(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            w4.c6.w(r9)
        L34:
            r0.f8013s = r8
            r0.f8015u = r3
            b1.j r9 = b1.j.f2202t
            java.lang.Object r9 = r8.a(r9, r0)
            if (r9 != r1) goto L41
            goto L71
        L41:
            b1.i r9 = (b1.i) r9
            java.util.List r2 = r9.f2199a
            int r4 = r2.size()
            r5 = 0
            r6 = 0
        L4b:
            if (r6 >= r4) goto L59
            java.lang.Object r7 = r2.get(r6)
            b1.q r7 = (b1.q) r7
            r7.a()
            int r6 = r6 + 1
            goto L4b
        L59:
            java.util.List r9 = r9.f2199a
            int r2 = r9.size()
        L5f:
            if (r5 >= r2) goto L6f
            java.lang.Object r4 = r9.get(r5)
            b1.q r4 = (b1.q) r4
            boolean r4 = r4.f2217d
            if (r4 == 0) goto L6c
            goto L34
        L6c:
            int r5 = r5 + 1
            goto L5f
        L6f:
            y6.l r1 = y6.l.f10897a
        L71:
            return r1
    }

    public static final java.lang.Object b(b1.c0 r10, boolean r11, b1.j r12, c7.e r13) {
            boolean r0 = r13 instanceof s.y1
            if (r0 == 0) goto L13
            r0 = r13
            s.y1 r0 = (s.y1) r0
            int r1 = r0.f8335w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8335w = r1
            goto L18
        L13:
            s.y1 r0 = new s.y1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f8334v
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f8335w
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            boolean r10 = r0.f8333u
            b1.j r11 = r0.f8332t
            b1.c0 r12 = r0.f8331s
            w4.c6.w(r13)
            r9 = r11
            r11 = r10
            r10 = r12
            r12 = r9
            goto L4b
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L39:
            w4.c6.w(r13)
        L3c:
            r0.f8331s = r10
            r0.f8332t = r12
            r0.f8333u = r11
            r0.f8335w = r3
            java.lang.Object r13 = r10.a(r12, r0)
            if (r13 != r1) goto L4b
            return r1
        L4b:
            b1.i r13 = (b1.i) r13
            java.util.List r2 = r13.f2199a
            int r4 = r2.size()
            r5 = 0
            r6 = 0
        L55:
            if (r6 >= r4) goto L7d
            java.lang.Object r7 = r2.get(r6)
            b1.q r7 = (b1.q) r7
            if (r11 == 0) goto L73
            java.lang.String r8 = "<this>"
            v4.d.m(r7, r8)
            boolean r8 = r7.b()
            if (r8 != 0) goto L3c
            boolean r8 = r7.f2220g
            if (r8 != 0) goto L3c
            boolean r7 = r7.f2217d
            if (r7 == 0) goto L3c
            goto L7a
        L73:
            boolean r7 = s4.h.j(r7)
            if (r7 != 0) goto L7a
            goto L3c
        L7a:
            int r6 = r6 + 1
            goto L55
        L7d:
            java.util.List r10 = r13.f2199a
            java.lang.Object r10 = r10.get(r5)
            return r10
    }

    public static /* synthetic */ java.lang.Object c(b1.c0 r1, c7.e r2, int r3) {
            r0 = r3 & 1
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            r3 = r3 & 2
            if (r3 == 0) goto Le
            b1.j r3 = b1.j.f2202t
            goto Lf
        Le:
            r3 = 0
        Lf:
            java.lang.Object r1 = b(r1, r0, r3, r2)
            return r1
    }

    public static final java.lang.Object d(b1.c0 r17, b1.j r18, c7.e r19) {
            r0 = r19
            boolean r1 = r0 instanceof s.v2
            if (r1 == 0) goto L15
            r1 = r0
            s.v2 r1 = (s.v2) r1
            int r2 = r1.f8288v
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f8288v = r2
            goto L1a
        L15:
            s.v2 r1 = new s.v2
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f8287u
            d7.a r2 = d7.a.f4017s
            int r3 = r1.f8288v
            r4 = 1
            r5 = 0
            r6 = 2
            if (r3 == 0) goto L46
            if (r3 == r4) goto L3e
            if (r3 != r6) goto L36
            b1.j r3 = r1.f8286t
            b1.c0 r8 = r1.f8285s
            w4.c6.w(r0)
        L30:
            r15 = r2
            r2 = r1
            r1 = r3
            r3 = r15
            goto Lc5
        L36:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3e:
            b1.j r3 = r1.f8286t
            b1.c0 r8 = r1.f8285s
            w4.c6.w(r0)
            goto L65
        L46:
            w4.c6.w(r0)
            r0 = r17
            r3 = r2
            r2 = r1
            r1 = r18
        L4f:
            r2.f8285s = r0
            r2.f8286t = r1
            r2.f8288v = r4
            java.lang.Object r8 = r0.a(r1, r2)
            if (r8 != r3) goto L5c
            return r3
        L5c:
            r15 = r8
            r8 = r0
            r0 = r15
            r16 = r3
            r3 = r1
            r1 = r2
            r2 = r16
        L65:
            b1.i r0 = (b1.i) r0
            java.util.List r9 = r0.f2199a
            int r10 = r9.size()
            r11 = 0
        L6e:
            java.util.List r12 = r0.f2199a
            if (r11 >= r10) goto Le3
            java.lang.Object r13 = r9.get(r11)
            b1.q r13 = (b1.q) r13
            java.lang.String r14 = "<this>"
            v4.d.m(r13, r14)
            boolean r14 = r13.b()
            if (r14 != 0) goto L8e
            boolean r14 = r13.f2220g
            if (r14 == 0) goto L8e
            boolean r13 = r13.f2217d
            if (r13 != 0) goto L8e
            int r11 = r11 + 1
            goto L6e
        L8e:
            int r0 = r12.size()
            r9 = 0
        L93:
            if (r9 >= r0) goto Lb5
            java.lang.Object r10 = r12.get(r9)
            b1.q r10 = (b1.q) r10
            boolean r11 = r10.b()
            if (r11 != 0) goto Lb4
            b1.d0 r11 = r8.f2159x
            long r13 = r11.z
            long r6 = r8.b()
            boolean r6 = s4.h.R(r10, r13, r6)
            if (r6 == 0) goto Lb0
            goto Lb4
        Lb0:
            int r9 = r9 + 1
            r6 = 2
            goto L93
        Lb4:
            return r5
        Lb5:
            b1.j r0 = b1.j.f2203u
            r1.f8285s = r8
            r1.f8286t = r3
            r6 = 2
            r1.f8288v = r6
            java.lang.Object r0 = r8.a(r0, r1)
            if (r0 != r2) goto L30
            return r2
        Lc5:
            b1.i r0 = (b1.i) r0
            java.util.List r0 = r0.f2199a
            int r7 = r0.size()
            r9 = 0
        Lce:
            if (r9 >= r7) goto Le0
            java.lang.Object r10 = r0.get(r9)
            b1.q r10 = (b1.q) r10
            boolean r10 = r10.b()
            if (r10 == 0) goto Ldd
            return r5
        Ldd:
            int r9 = r9 + 1
            goto Lce
        Le0:
            r0 = r8
            goto L4f
        Le3:
            r0 = 0
            java.lang.Object r0 = r12.get(r0)
            return r0
    }
}
