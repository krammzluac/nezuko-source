package j7;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object[] f5708a = null;

    static {
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            j7.h.f5708a = r0
            return
    }

    public static final void a(n0.o r22, s0.d0 r23, androidx.compose.material3.a r24, androidx.compose.material3.b r25, r.s r26, i7.f r27, c0.m r28, int r29, int r30) {
            r6 = r27
            r7 = r29
            java.lang.String r0 = "content"
            v4.d.m(r6, r0)
            r0 = r28
            c0.d0 r0 = (c0.d0) r0
            r1 = 1179621553(0x464f98b1, float:13286.173)
            r0.V(r1)
            r1 = r30 & 1
            if (r1 == 0) goto L1d
            r2 = r7 | 6
            r3 = r2
            r2 = r22
            goto L31
        L1d:
            r2 = r7 & 14
            if (r2 != 0) goto L2e
            r2 = r22
            boolean r3 = r0.e(r2)
            if (r3 == 0) goto L2b
            r3 = 4
            goto L2c
        L2b:
            r3 = 2
        L2c:
            r3 = r3 | r7
            goto L31
        L2e:
            r2 = r22
            r3 = r7
        L31:
            r4 = r7 & 112(0x70, float:1.57E-43)
            if (r4 != 0) goto L4a
            r4 = r30 & 2
            if (r4 != 0) goto L44
            r4 = r23
            boolean r5 = r0.e(r4)
            if (r5 == 0) goto L46
            r5 = 32
            goto L48
        L44:
            r4 = r23
        L46:
            r5 = 16
        L48:
            r3 = r3 | r5
            goto L4c
        L4a:
            r4 = r23
        L4c:
            r5 = r7 & 896(0x380, float:1.256E-42)
            if (r5 != 0) goto L65
            r5 = r30 & 4
            if (r5 != 0) goto L5f
            r5 = r24
            boolean r8 = r0.e(r5)
            if (r8 == 0) goto L61
            r8 = 256(0x100, float:3.59E-43)
            goto L63
        L5f:
            r5 = r24
        L61:
            r8 = 128(0x80, float:1.8E-43)
        L63:
            r3 = r3 | r8
            goto L67
        L65:
            r5 = r24
        L67:
            r8 = r7 & 7168(0x1c00, float:1.0045E-41)
            if (r8 != 0) goto L80
            r8 = r30 & 8
            if (r8 != 0) goto L7a
            r8 = r25
            boolean r9 = r0.e(r8)
            if (r9 == 0) goto L7c
            r9 = 2048(0x800, float:2.87E-42)
            goto L7e
        L7a:
            r8 = r25
        L7c:
            r9 = 1024(0x400, float:1.435E-42)
        L7e:
            r3 = r3 | r9
            goto L82
        L80:
            r8 = r25
        L82:
            r9 = r30 & 16
            if (r9 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
        L88:
            r10 = r26
            goto L9f
        L8b:
            r10 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r7
            if (r10 != 0) goto L88
            r10 = r26
            boolean r11 = r0.e(r10)
            if (r11 == 0) goto L9c
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L9e
        L9c:
            r11 = 8192(0x2000, float:1.148E-41)
        L9e:
            r3 = r3 | r11
        L9f:
            r11 = r30 & 32
            if (r11 == 0) goto La7
            r11 = 196608(0x30000, float:2.75506E-40)
        La5:
            r3 = r3 | r11
            goto Lb8
        La7:
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r7
            if (r11 != 0) goto Lb8
            boolean r11 = r0.g(r6)
            if (r11 == 0) goto Lb5
            r11 = 131072(0x20000, float:1.83671E-40)
            goto La5
        Lb5:
            r11 = 65536(0x10000, float:9.1835E-41)
            goto La5
        Lb8:
            r11 = 374491(0x5b6db, float:5.24774E-40)
            r11 = r11 & r3
            r12 = 74898(0x12492, float:1.04954E-40)
            if (r11 != r12) goto Ld2
            boolean r11 = r0.x()
            if (r11 != 0) goto Lc8
            goto Ld2
        Lc8:
            r0.P()
            r1 = r2
            r2 = r4
            r3 = r5
            r4 = r8
            r5 = r10
            goto L245
        Ld2:
            r0.R()
            r11 = r7 & 1
            r12 = 0
            if (r11 == 0) goto L100
            boolean r11 = r0.w()
            if (r11 == 0) goto Le1
            goto L100
        Le1:
            r0.P()
            r1 = r30 & 2
            if (r1 == 0) goto Lea
            r3 = r3 & (-113(0xffffffffffffff8f, float:NaN))
        Lea:
            r1 = r30 & 4
            if (r1 == 0) goto Lf0
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        Lf0:
            r1 = r30 & 8
            if (r1 == 0) goto Lf6
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lf6:
            r1 = r2
            r2 = r4
            r4 = r5
        Lf9:
            r5 = r10
        Lfa:
            r21 = r8
            r8 = r3
            r3 = r21
            goto L155
        L100:
            if (r1 == 0) goto L105
            n0.l r1 = n0.l.f6638s
            goto L106
        L105:
            r1 = r2
        L106:
            r2 = r30 & 2
            if (r2 == 0) goto L11c
            r2 = 1266660211(0x4b7fb373, float:1.6757619E7)
            r0.U(r2)
            int r2 = b0.e.f2037b
            s0.d0 r2 = androidx.compose.material3.v.a(r2, r0)
            r0.q(r12)
            r3 = r3 & (-113(0xffffffffffffff8f, float:NaN))
            goto L11d
        L11c:
            r2 = r4
        L11d:
            r4 = r30 & 4
            if (r4 == 0) goto L12e
            r4 = 0
            r11 = 15
            r13 = 24576(0x6000, float:3.4438E-41)
            androidx.compose.material3.a r4 = androidx.compose.material3.g.b(r4, r0, r13, r11)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L12f
        L12e:
            r4 = r5
        L12f:
            r5 = r30 & 8
            if (r5 == 0) goto L151
            r5 = -574898487(0xffffffffddbbbec9, float:-1.6910589E18)
            r0.U(r5)
            float r14 = b0.e.f2036a
            float r15 = b0.e.f2043h
            float r16 = b0.e.f2041f
            float r17 = b0.e.f2042g
            float r18 = b0.e.f2040e
            float r19 = b0.e.f2039d
            androidx.compose.material3.b r5 = new androidx.compose.material3.b
            r13 = r5
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r0.q(r12)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            r8 = r5
        L151:
            if (r9 == 0) goto Lf9
            r5 = 0
            goto Lfa
        L155:
            r0.r()
            r4.getClass()
            r9 = -2116091914(0xffffffff81defff6, float:-8.1917207E-38)
            r0.U(r9)
            s0.r r9 = new s0.r
            long r10 = r4.f708a
            r9.<init>(r10)
            c0.j1 r9 = c0.e0.C(r9, r0)
            r0.q(r12)
            c0.n2 r9 = (c0.n2) r9
            java.lang.Object r9 = r9.getValue()
            s0.r r9 = (s0.r) r9
            long r10 = r9.f8404a
            r9 = 1779883118(0x6a16dc6e, float:4.5594956E25)
            r0.U(r9)
            s0.r r9 = new s0.r
            long r13 = r4.f709b
            r9.<init>(r13)
            c0.j1 r9 = c0.e0.C(r9, r0)
            r0.q(r12)
            c0.n2 r9 = (c0.n2) r9
            java.lang.Object r9 = r9.getValue()
            s0.r r9 = (s0.r) r9
            long r13 = r9.f8404a
            r3.getClass()
            r9 = 1757792649(0x68c5c989, float:7.472191E24)
            r0.U(r9)
            r9 = 603878391(0x23fe73f7, float:2.7587848E-17)
            r0.U(r9)
            r9 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.U(r9)
            java.lang.Object r15 = r0.A()
            s5.e r9 = c0.l.f2533s
            c0.v2 r12 = c0.v2.f2645a
            r23 = r4
            float r4 = r3.f713a
            if (r15 != r9) goto L1c6
            w1.d r15 = new w1.d
            r15.<init>(r4)
            c0.m1 r15 = c0.e0.z(r15, r12)
            r0.e0(r15)
        L1c6:
            r24 = r3
            r3 = 0
            r0.q(r3)
            c0.j1 r15 = (c0.j1) r15
            r0.q(r3)
            r0.q(r3)
            c0.n2 r15 = (c0.n2) r15
            java.lang.Object r3 = r15.getValue()
            w1.d r3 = (w1.d) r3
            float r3 = r3.f9602s
            r15 = -1763481333(0xffffffff96e3690b, float:-3.674012E-25)
            r0.U(r15)
            r15 = -1409180589(0xffffffffac019c53, float:-1.841878E-12)
            r0.U(r15)
            r15 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.U(r15)
            java.lang.Object r15 = r0.A()
            if (r15 != r9) goto L202
            w1.d r9 = new w1.d
            r9.<init>(r4)
            c0.m1 r15 = c0.e0.z(r9, r12)
            r0.e0(r15)
        L202:
            r4 = 0
            r0.q(r4)
            c0.j1 r15 = (c0.j1) r15
            r0.q(r4)
            r0.q(r4)
            c0.n2 r15 = (c0.n2) r15
            java.lang.Object r4 = r15.getValue()
            w1.d r4 = (w1.d) r4
            float r15 = r4.f9602s
            u.i r4 = new u.i
            r9 = 1
            r4.<init>(r8, r9, r6)
            r9 = 664103990(0x27956c36, float:4.147313E-15)
            j0.b r17 = q4.a.C(r0, r9, r4)
            r4 = 12582912(0xc00000, float:1.7632415E-38)
            r9 = r8 & 14
            r4 = r4 | r9
            r9 = r8 & 112(0x70, float:1.57E-43)
            r4 = r4 | r9
            r9 = 3670016(0x380000, float:5.142788E-39)
            int r8 = r8 << 6
            r8 = r8 & r9
            r19 = r4 | r8
            r20 = 0
            r8 = r1
            r9 = r2
            r12 = r13
            r14 = r3
            r16 = r5
            r18 = r0
            androidx.compose.material3.z.a(r8, r9, r10, r12, r14, r15, r16, r17, r18, r19, r20)
            r3 = r23
            r4 = r24
        L245:
            c0.u1 r9 = r0.s()
            if (r9 != 0) goto L24c
            goto L25a
        L24c:
            p.j r10 = new p.j
            r0 = r10
            r6 = r27
            r7 = r29
            r8 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f2632d = r10
        L25a:
            return
    }

    public static final void b(java.lang.Object r16, n0.o r17, q.z r18, java.lang.String r19, i7.f r20, c0.m r21, int r22, int r23) {
            r1 = r16
            r10 = r20
            r11 = r22
            java.lang.String r0 = "content"
            v4.d.m(r10, r0)
            r0 = r21
            c0.d0 r0 = (c0.d0) r0
            r2 = -310686752(0xffffffffed7b4be0, float:-4.860779E27)
            r0.V(r2)
            r2 = r23 & 1
            r3 = 4
            if (r2 == 0) goto L1d
            r2 = r11 | 6
            goto L2d
        L1d:
            r2 = r11 & 14
            if (r2 != 0) goto L2c
            boolean r2 = r0.e(r1)
            if (r2 == 0) goto L29
            r2 = 4
            goto L2a
        L29:
            r2 = 2
        L2a:
            r2 = r2 | r11
            goto L2d
        L2c:
            r2 = r11
        L2d:
            r4 = r23 & 2
            if (r4 == 0) goto L36
            r2 = r2 | 48
        L33:
            r5 = r17
            goto L48
        L36:
            r5 = r11 & 112(0x70, float:1.57E-43)
            if (r5 != 0) goto L33
            r5 = r17
            boolean r6 = r0.e(r5)
            if (r6 == 0) goto L45
            r6 = 32
            goto L47
        L45:
            r6 = 16
        L47:
            r2 = r2 | r6
        L48:
            r6 = r23 & 4
            if (r6 == 0) goto L4e
            r2 = r2 | 128(0x80, float:1.8E-43)
        L4e:
            r7 = r23 & 8
            if (r7 == 0) goto L57
            r2 = r2 | 3072(0xc00, float:4.305E-42)
        L54:
            r8 = r19
            goto L69
        L57:
            r8 = r11 & 7168(0x1c00, float:1.0045E-41)
            if (r8 != 0) goto L54
            r8 = r19
            boolean r9 = r0.e(r8)
            if (r9 == 0) goto L66
            r9 = 2048(0x800, float:2.87E-42)
            goto L68
        L66:
            r9 = 1024(0x400, float:1.435E-42)
        L68:
            r2 = r2 | r9
        L69:
            r9 = r23 & 16
            r12 = 57344(0xe000, float:8.0356E-41)
            if (r9 == 0) goto L73
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            goto L83
        L73:
            r9 = r11 & r12
            if (r9 != 0) goto L83
            boolean r9 = r0.e(r10)
            if (r9 == 0) goto L80
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L82
        L80:
            r9 = 8192(0x2000, float:1.148E-41)
        L82:
            r2 = r2 | r9
        L83:
            if (r6 != r3) goto L9d
            r3 = 46811(0xb6db, float:6.5596E-41)
            r3 = r3 & r2
            r9 = 9362(0x2492, float:1.3119E-41)
            if (r3 != r9) goto L9d
            boolean r3 = r0.x()
            if (r3 != 0) goto L94
            goto L9d
        L94:
            r0.P()
            r3 = r18
            r2 = r5
            r4 = r8
            goto L12e
        L9d:
            if (r4 == 0) goto La3
            n0.l r3 = n0.l.f6638s
            r13 = r3
            goto La4
        La3:
            r13 = r5
        La4:
            r3 = 0
            if (r6 == 0) goto Laf
            r4 = 7
            r5 = 0
            q.f1 r4 = i8.d.Z(r3, r5, r4)
            r14 = r4
            goto Lb1
        Laf:
            r14 = r18
        Lb1:
            if (r7 == 0) goto Lb7
            java.lang.String r4 = "Crossfade"
            r15 = r4
            goto Lb8
        Lb7:
            r15 = r8
        Lb8:
            r4 = r2 & 8
            r5 = r2 & 14
            r4 = r4 | r5
            int r5 = r2 >> 6
            r5 = r5 & 112(0x70, float:1.57E-43)
            r4 = r4 | r5
            r5 = 2029166765(0x78f2a0ad, float:3.9368585E34)
            r0.U(r5)
            r5 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.U(r5)
            java.lang.Object r5 = r0.A()
            s5.e r6 = c0.l.f2533s
            if (r5 != r6) goto Le3
            q.c1 r5 = new q.c1
            q.e0 r7 = new q.e0
            r7.<init>(r1)
            r5.<init>(r7, r15)
            r0.e0(r5)
        Le3:
            r0.q(r3)
            q.c1 r5 = (q.c1) r5
            r7 = r4 & 8
            r7 = r7 | 48
            r4 = r4 & 14
            r4 = r4 | r7
            r5.a(r1, r0, r4)
            r4 = 1157296644(0x44faf204, float:2007.563)
            r0.U(r4)
            boolean r4 = r0.e(r5)
            java.lang.Object r7 = r0.A()
            if (r4 != 0) goto L104
            if (r7 != r6) goto L10d
        L104:
            p.p r7 = new p.p
            r4 = 1
            r7.<init>(r5, r4)
            r0.e0(r7)
        L10d:
            r0.q(r3)
            i7.c r7 = (i7.c) r7
            c0.e0.b(r5, r7, r0)
            r0.q(r3)
            r6 = 0
            r3 = r2 & 112(0x70, float:1.57E-43)
            r3 = r3 | 512(0x200, float:7.17E-43)
            r2 = r2 & r12
            r8 = r3 | r2
            r9 = 4
            r2 = r5
            r3 = r13
            r4 = r14
            r5 = r6
            r6 = r20
            r7 = r0
            c(r2, r3, r4, r5, r6, r7, r8, r9)
            r2 = r13
            r3 = r14
            r4 = r15
        L12e:
            c0.u1 r9 = r0.s()
            if (r9 != 0) goto L135
            goto L146
        L135:
            p.n r12 = new p.n
            r8 = 0
            r0 = r12
            r1 = r16
            r5 = r20
            r6 = r22
            r7 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f2632d = r12
        L146:
            return
    }

    public static final void c(q.c1 r20, n0.o r21, q.z r22, i7.c r23, i7.f r24, c0.m r25, int r26, int r27) {
            r6 = r20
            r7 = r24
            r8 = r26
            java.lang.String r0 = "<this>"
            v4.d.m(r6, r0)
            java.lang.String r0 = "content"
            v4.d.m(r7, r0)
            r9 = r25
            c0.d0 r9 = (c0.d0) r9
            r0 = 679005231(0x2878cc2f, float:1.3811041E-14)
            r9.V(r0)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r27 & r0
            r10 = 2
            if (r0 == 0) goto L24
            r0 = r8 | 6
            goto L34
        L24:
            r0 = r8 & 14
            if (r0 != 0) goto L33
            boolean r0 = r9.e(r6)
            if (r0 == 0) goto L30
            r0 = 4
            goto L31
        L30:
            r0 = 2
        L31:
            r0 = r0 | r8
            goto L34
        L33:
            r0 = r8
        L34:
            r1 = r27 & 1
            if (r1 == 0) goto L3d
            r0 = r0 | 48
        L3a:
            r2 = r21
            goto L4f
        L3d:
            r2 = r8 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L3a
            r2 = r21
            boolean r3 = r9.e(r2)
            if (r3 == 0) goto L4c
            r3 = 32
            goto L4e
        L4c:
            r3 = 16
        L4e:
            r0 = r0 | r3
        L4f:
            r3 = r27 & 2
            if (r3 == 0) goto L55
            r0 = r0 | 128(0x80, float:1.8E-43)
        L55:
            r4 = r27 & 4
            if (r4 == 0) goto L5e
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L5b:
            r5 = r23
            goto L70
        L5e:
            r5 = r8 & 7168(0x1c00, float:1.0045E-41)
            if (r5 != 0) goto L5b
            r5 = r23
            boolean r11 = r9.e(r5)
            if (r11 == 0) goto L6d
            r11 = 2048(0x800, float:2.87E-42)
            goto L6f
        L6d:
            r11 = 1024(0x400, float:1.435E-42)
        L6f:
            r0 = r0 | r11
        L70:
            r11 = r27 & 8
            if (r11 == 0) goto L78
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L76:
            r11 = r0
            goto L8b
        L78:
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r8
            if (r11 != 0) goto L76
            boolean r11 = r9.e(r7)
            if (r11 == 0) goto L87
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L89
        L87:
            r11 = 8192(0x2000, float:1.148E-41)
        L89:
            r0 = r0 | r11
            goto L76
        L8b:
            if (r3 != r10) goto La4
            r0 = 46811(0xb6db, float:6.5596E-41)
            r0 = r0 & r11
            r12 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r12) goto La4
            boolean r0 = r9.x()
            if (r0 != 0) goto L9c
            goto La4
        L9c:
            r9.P()
            r3 = r22
            r4 = r5
            goto L31e
        La4:
            if (r1 == 0) goto Laa
            n0.l r0 = n0.l.f6638s
            r12 = r0
            goto Lab
        Laa:
            r12 = r2
        Lab:
            r13 = 0
            r14 = 0
            if (r3 == 0) goto Lb6
            r0 = 7
            q.f1 r0 = i8.d.Z(r14, r13, r0)
            r15 = r0
            goto Lb8
        Lb6:
            r15 = r22
        Lb8:
            if (r4 == 0) goto Lbd
            p.o r0 = p.o.f6958s
            r5 = r0
        Lbd:
            r0 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r9.U(r0)
            java.lang.Object r1 = r9.A()
            s5.e r2 = c0.l.f2533s
            if (r1 != r2) goto Ld9
            l0.s r1 = c0.e0.y()
            java.lang.Object r3 = r20.b()
            r1.add(r3)
            r9.e0(r1)
        Ld9:
            r9.q(r14)
            r4 = r1
            l0.s r4 = (l0.s) r4
            r9.U(r0)
            java.lang.Object r0 = r9.A()
            if (r0 != r2) goto Lf0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r9.e0(r0)
        Lf0:
            r9.q(r14)
            r3 = r0
            java.util.Map r3 = (java.util.Map) r3
            r0 = -1621449213(0xffffffff9f5aa603, float:-4.6300617E-20)
            r9.U(r0)
            java.lang.Object r0 = r20.b()
            c0.m1 r1 = r6.f7139c
            java.lang.Object r13 = r1.getValue()
            boolean r0 = v4.d.c(r0, r13)
            r13 = 1
            if (r0 == 0) goto L122
            int r0 = r4.size()
            if (r0 != r13) goto L125
            java.lang.Object r0 = r4.get(r14)
            java.lang.Object r10 = r1.getValue()
            boolean r0 = v4.d.c(r0, r10)
            if (r0 != 0) goto L122
            goto L125
        L122:
            r0 = 0
            goto L1c1
        L125:
            r0 = 1157296644(0x44faf204, float:2007.563)
            r9.U(r0)
            boolean r0 = r9.e(r6)
            java.lang.Object r10 = r9.A()
            if (r0 != 0) goto L137
            if (r10 != r2) goto L13f
        L137:
            p.p r10 = new p.p
            r10.<init>(r6, r14)
            r9.e0(r10)
        L13f:
            r9.q(r14)
            i7.c r10 = (i7.c) r10
            java.lang.String r0 = "predicate"
            v4.d.m(r10, r0)
            boolean r0 = r4 instanceof java.util.RandomAccess
            if (r0 != 0) goto L152
            z6.m.B0(r4, r10)
            goto L1bc
        L152:
            o7.e r0 = new o7.e
            int r2 = v4.d.K(r4)
            r0.<init>(r14, r2, r13)
            int r0 = r0.f6870t
            if (r0 < 0) goto L161
            r2 = 1
            goto L162
        L161:
            r2 = 0
        L162:
            if (r2 == 0) goto L167
            r16 = 0
            goto L169
        L167:
            r16 = r0
        L169:
            r14 = r16
            r17 = 0
        L16d:
            if (r2 == 0) goto L1a6
            if (r14 != r0) goto L17d
            if (r2 == 0) goto L177
            r18 = r14
            r2 = 0
            goto L17f
        L177:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L17d:
            int r18 = r14 + 1
        L17f:
            java.lang.Object r13 = r4.get(r14)
            java.lang.Object r19 = r10.invoke(r13)
            java.lang.Boolean r19 = (java.lang.Boolean) r19
            r23 = r0
            boolean r0 = r19.booleanValue()
            r19 = r2
            r2 = 1
            if (r0 != r2) goto L19c
        L194:
            r0 = r23
            r14 = r18
            r2 = r19
            r13 = 1
            goto L16d
        L19c:
            r0 = r17
            if (r0 == r14) goto L1a3
            r4.set(r0, r13)
        L1a3:
            int r17 = r0 + 1
            goto L194
        L1a6:
            r0 = r17
            int r2 = r4.size()
            if (r0 >= r2) goto L1bc
            int r2 = v4.d.K(r4)
            if (r0 > r2) goto L1bc
        L1b4:
            r4.remove(r2)
            if (r2 == r0) goto L1bc
            int r2 = r2 + (-1)
            goto L1b4
        L1bc:
            r3.clear()
            goto L122
        L1c1:
            r9.q(r0)
            java.lang.Object r0 = r1.getValue()
            boolean r0 = r3.containsKey(r0)
            if (r0 != 0) goto L240
            java.util.ListIterator r0 = r4.listIterator()
            r2 = 0
        L1d3:
            r10 = r0
            l0.a0 r10 = (l0.a0) r10
            boolean r13 = r10.hasNext()
            r14 = -1
            if (r13 == 0) goto L1f7
            java.lang.Object r10 = r10.next()
            java.lang.Object r10 = r5.invoke(r10)
            java.lang.Object r13 = r1.getValue()
            java.lang.Object r13 = r5.invoke(r13)
            boolean r10 = v4.d.c(r10, r13)
            if (r10 == 0) goto L1f4
            goto L1f8
        L1f4:
            int r2 = r2 + 1
            goto L1d3
        L1f7:
            r2 = -1
        L1f8:
            if (r2 != r14) goto L202
            java.lang.Object r0 = r1.getValue()
            r4.add(r0)
            goto L209
        L202:
            java.lang.Object r0 = r1.getValue()
            r4.set(r2, r0)
        L209:
            r3.clear()
            int r10 = r4.size()
            r13 = 0
        L211:
            if (r13 >= r10) goto L240
            java.lang.Object r14 = r4.get(r13)
            p.s r2 = new p.s
            r0 = r2
            r1 = r20
            r6 = r2
            r2 = r11
            r7 = r3
            r3 = r15
            r23 = r4
            r4 = r14
            r8 = r5
            r5 = r24
            r0.<init>(r1, r2, r3, r4, r5)
            r0 = -1426421288(0xffffffffaafa89d8, float:-4.450457E-13)
            j0.b r0 = q4.a.C(r9, r0, r6)
            r7.put(r14, r0)
            int r13 = r13 + 1
            r6 = r20
            r4 = r23
            r3 = r7
            r5 = r8
            r7 = r24
            r8 = r26
            goto L211
        L240:
            r7 = r3
            r23 = r4
            r8 = r5
            int r0 = r11 >> 3
            r0 = r0 & 14
            r1 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r9.U(r1)
            n0.g r1 = n0.a.f6621s
            r2 = 0
            e1.v r1 = u.o.b(r1, r2, r9)
            int r0 = r0 << 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r9.U(r2)
            c0.t2 r2 = androidx.compose.ui.platform.f1.f973e
            java.lang.Object r2 = r9.k(r2)
            w1.b r2 = (w1.b) r2
            c0.t2 r3 = androidx.compose.ui.platform.f1.f979k
            java.lang.Object r3 = r9.k(r3)
            w1.i r3 = (w1.i) r3
            c0.t2 r4 = androidx.compose.ui.platform.f1.f984p
            java.lang.Object r4 = r9.k(r4)
            androidx.compose.ui.platform.h2 r4 = (androidx.compose.ui.platform.h2) r4
            g1.l r5 = g1.m.f4551k
            r5.getClass()
            g1.k r5 = g1.l.f4535b
            j0.b r6 = androidx.compose.ui.layout.a.g(r12)
            int r0 = r0 << 9
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | 6
            c0.e r10 = r9.f2429a
            boolean r10 = r10 instanceof c0.e
            if (r10 == 0) goto L337
            r9.W()
            boolean r10 = r9.L
            if (r10 == 0) goto L29a
            r9.l(r5)
        L298:
            r5 = 0
            goto L29e
        L29a:
            r9.g0()
            goto L298
        L29e:
            r9.f2452x = r5
            g1.j r5 = g1.l.f4538e
            c0.e0.G(r9, r1, r5)
            g1.j r1 = g1.l.f4537d
            c0.e0.G(r9, r2, r1)
            g1.j r1 = g1.l.f4539f
            c0.e0.G(r9, r3, r1)
            g1.j r1 = g1.l.f4540g
            c0.g2 r1 = r.y1.h(r9, r4, r1, r9)
            int r2 = r0 >> 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r3 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r.y1.l(r2, r6, r1, r9, r3)
            int r0 = r0 >> 9
            r1 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r9.U(r1)
            r0 = r0 & 10
            r1 = 2
            if (r0 != r1) goto L2d9
            boolean r0 = r9.x()
            if (r0 != 0) goto L2d3
            goto L2d9
        L2d3:
            r9.P()
            r0 = 1
            r10 = 0
            goto L315
        L2d9:
            r0 = -1621447954(0xffffffff9f5aaaee, float:-4.6304685E-20)
            r9.U(r0)
            int r0 = r23.size()
            r1 = 0
        L2e4:
            if (r1 >= r0) goto L310
            r2 = r23
            java.lang.Object r3 = r2.get(r1)
            java.lang.Object r4 = r8.invoke(r3)
            r5 = -450541366(0xffffffffe52548ca, float:-4.8783324E22)
            r6 = 0
            r10 = 0
            r9.Q(r5, r10, r4, r6)
            java.lang.Object r3 = r7.get(r3)
            i7.e r3 = (i7.e) r3
            if (r3 != 0) goto L301
            goto L308
        L301:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)
            r3.invoke(r9, r4)
        L308:
            r9.q(r10)
            int r1 = r1 + 1
            r23 = r2
            goto L2e4
        L310:
            r10 = 0
            r9.q(r10)
            r0 = 1
        L315:
            a2.a.t(r9, r10, r10, r0, r10)
            r9.q(r10)
            r4 = r8
            r2 = r12
            r3 = r15
        L31e:
            c0.u1 r9 = r9.s()
            if (r9 != 0) goto L325
            goto L336
        L325:
            p.n r10 = new p.n
            r8 = 1
            r0 = r10
            r1 = r20
            r5 = r24
            r6 = r26
            r7 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f2632d = r10
        L336:
            return
        L337:
            c0.e0.w()
            r0 = 0
            throw r0
    }

    public static final void d(n0.o r6, c0.m r7) {
            java.lang.String r0 = "modifier"
            v4.d.m(r6, r0)
            c0.d0 r7 = (c0.d0) r7
            r0 = -72882467(0xfffffffffba7e6dd, float:-1.743592E36)
            r7.U(r0)
            u.m0 r0 = u.m0.f8908a
            r1 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r7.U(r1)
            c0.t2 r1 = androidx.compose.ui.platform.f1.f973e
            java.lang.Object r1 = r7.k(r1)
            w1.b r1 = (w1.b) r1
            c0.t2 r2 = androidx.compose.ui.platform.f1.f979k
            java.lang.Object r2 = r7.k(r2)
            w1.i r2 = (w1.i) r2
            c0.t2 r3 = androidx.compose.ui.platform.f1.f984p
            java.lang.Object r3 = r7.k(r3)
            androidx.compose.ui.platform.h2 r3 = (androidx.compose.ui.platform.h2) r3
            g1.l r4 = g1.m.f4551k
            r4.getClass()
            g1.k r4 = g1.l.f4535b
            j0.b r6 = androidx.compose.ui.layout.a.g(r6)
            c0.e r5 = r7.f2429a
            boolean r5 = r5 instanceof c0.e
            if (r5 == 0) goto L6f
            r7.W()
            boolean r5 = r7.L
            if (r5 == 0) goto L49
            r7.l(r4)
            goto L4c
        L49:
            r7.g0()
        L4c:
            r4 = 0
            r7.f2452x = r4
            g1.j r5 = g1.l.f4538e
            c0.e0.G(r7, r0, r5)
            g1.j r0 = g1.l.f4537d
            c0.e0.G(r7, r1, r0)
            g1.j r0 = g1.l.f4539f
            c0.e0.G(r7, r2, r0)
            g1.j r0 = g1.l.f4540g
            c0.g2 r0 = r.y1.h(r7, r3, r0, r7)
            r1 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r.y1.l(r4, r6, r0, r7, r1)
            r6 = 1
            a2.a.t(r7, r4, r6, r4, r4)
            return
        L6f:
            c0.e0.w()
            r6 = 0
            throw r6
    }

    public static final java.io.Serializable e(b1.c0 r19, c0.s2 r20, c0.s2 r21, c1.c r22, s.r0 r23, c7.e r24) {
            r0 = r19
            r1 = r24
            boolean r2 = r1 instanceof s.b0
            if (r2 == 0) goto L17
            r2 = r1
            s.b0 r2 = (s.b0) r2
            int r3 = r2.D
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.D = r3
            goto L1c
        L17:
            s.b0 r2 = new s.b0
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.C
            d7.a r3 = d7.a.f4017s
            int r4 = r2.D
            r5 = 2
            r6 = 1
            r7 = 4
            r8 = 3
            r10 = 0
            r11 = 0
            if (r4 == 0) goto Lbf
            if (r4 == r6) goto La2
            if (r4 == r5) goto L91
            if (r4 == r8) goto L64
            if (r4 != r7) goto L5c
            float r0 = r2.B
            float r4 = r2.A
            float r5 = r2.z
            int r6 = r2.f8023y
            b1.q r12 = r2.f8022x
            java.io.Serializable r13 = r2.f8021w
            j7.r r13 = (j7.r) r13
            java.lang.Object r14 = r2.f8020v
            s.s0 r14 = (s.s0) r14
            java.lang.Object r15 = r2.f8019u
            b1.c0 r15 = (b1.c0) r15
            java.lang.Object r9 = r2.f8018t
            i7.e r9 = (i7.e) r9
            java.lang.Object r7 = r2.f8017s
            j7.r r7 = (j7.r) r7
            w4.c6.w(r1)
            r1 = r5
            r11 = 4
            r5 = r4
            r4 = r13
            r13 = r9
            r9 = r7
            r7 = r15
            goto L2b3
        L5c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L64:
            float r0 = r2.B
            float r4 = r2.A
            float r5 = r2.z
            int r6 = r2.f8023y
            java.io.Serializable r7 = r2.f8021w
            j7.r r7 = (j7.r) r7
            java.lang.Object r9 = r2.f8020v
            s.s0 r9 = (s.s0) r9
            java.lang.Object r12 = r2.f8019u
            b1.c0 r12 = (b1.c0) r12
            java.lang.Object r13 = r2.f8018t
            i7.e r13 = (i7.e) r13
            java.lang.Object r14 = r2.f8017s
            j7.r r14 = (j7.r) r14
            w4.c6.w(r1)
            r17 = r6
            r6 = r4
            r4 = r7
            r7 = r17
            r18 = r13
            r13 = r9
            r9 = r14
            r14 = r18
            goto L1be
        L91:
            java.lang.Object r0 = r2.f8019u
            s.r0 r0 = (s.r0) r0
            java.lang.Object r4 = r2.f8018t
            c1.c r4 = (c1.c) r4
            java.lang.Object r7 = r2.f8017s
            b1.c0 r7 = (b1.c0) r7
            w4.c6.w(r1)
            goto L139
        La2:
            java.io.Serializable r0 = r2.f8021w
            s.r0 r0 = (s.r0) r0
            java.lang.Object r4 = r2.f8020v
            c1.c r4 = (c1.c) r4
            java.lang.Object r7 = r2.f8019u
            c0.s2 r7 = (c0.s2) r7
            java.lang.Object r9 = r2.f8018t
            c0.s2 r9 = (c0.s2) r9
            java.lang.Object r12 = r2.f8017s
            b1.c0 r12 = (b1.c0) r12
            w4.c6.w(r1)
            r17 = r9
            r9 = r4
            r4 = r17
            goto Le5
        Lbf:
            w4.c6.w(r1)
            b1.j r1 = b1.j.f2201s
            r2.f8017s = r0
            r4 = r20
            r2.f8018t = r4
            r7 = r21
            r2.f8019u = r7
            r9 = r22
            r2.f8020v = r9
            r12 = r23
            r2.f8021w = r12
            r2.D = r6
            java.lang.Object r1 = s.w2.b(r0, r10, r1, r2)
            if (r1 != r3) goto Le0
            goto L314
        Le0:
            r17 = r12
            r12 = r0
            r0 = r17
        Le5:
            b1.q r1 = (b1.q) r1
            java.lang.Object r4 = r4.getValue()
            i7.c r4 = (i7.c) r4
            java.lang.Object r4 = r4.invoke(r1)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto Lfc
            r3 = r11
            goto L314
        Lfc:
            java.lang.Object r4 = r7.getValue()
            i7.a r4 = (i7.a) r4
            java.lang.Object r4 = r4.invoke()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L123
            r1.a()
            q4.a.j(r9, r1)
            long r2 = r0.c.f7783b
            r0.c r0 = new r0.c
            r0.<init>(r2)
            y6.e r2 = new y6.e
            r2.<init>(r1, r0)
            r3 = r2
            goto L314
        L123:
            r2.f8017s = r12
            r2.f8018t = r9
            r2.f8019u = r0
            r2.f8020v = r11
            r2.f8021w = r11
            r2.D = r5
            java.lang.Object r1 = s.w2.c(r12, r2, r5)
            if (r1 != r3) goto L137
            goto L314
        L137:
            r4 = r9
            r7 = r12
        L139:
            b1.q r1 = (b1.q) r1
            q4.a.j(r4, r1)
            j7.r r9 = new j7.r
            r9.<init>()
            long r12 = r0.c.f7783b
            r9.f5714s = r12
            s.c0 r12 = new s.c0
            r12.<init>(r4, r10, r9)
            s.q r4 = s.w.f8289a
            java.lang.String r4 = "<this>"
            v4.d.m(r0, r4)
            s.r0 r4 = s.r0.f8222s
            if (r0 != r4) goto L15a
            s.q r0 = s.w.f8290b
            goto L15c
        L15a:
            s.q r0 = s.w.f8289a
        L15c:
            b1.d0 r4 = r7.f2159x
            b1.i r4 = r4.f2166v
            long r13 = r1.f2214a
            boolean r4 = s.w.c(r4, r13)
            if (r4 == 0) goto L16b
            r12 = r11
            goto L303
        L16b:
            b1.d0 r4 = r7.f2159x
            androidx.compose.ui.platform.h2 r4 = r4.f2164t
            java.lang.String r15 = "$this$pointerSlop"
            v4.d.m(r4, r15)
            int r1 = r1.f2221h
            boolean r1 = i8.d.x(r1, r5)
            if (r1 == 0) goto L185
            float r1 = r4.a()
            float r4 = s.w.f8291c
            float r1 = r1 * r4
            goto L189
        L185:
            float r1 = r4.a()
        L189:
            j7.r r4 = new j7.r
            r4.<init>()
            r4.f5714s = r13
            r13 = r12
            r5 = 0
            r12 = r0
            r0 = 0
        L194:
            r2.f8017s = r9
            r2.f8018t = r13
            r2.f8019u = r7
            r2.f8020v = r12
            r2.f8021w = r4
            r2.f8022x = r11
            r2.f8023y = r6
            r2.z = r1
            r2.A = r5
            r2.B = r0
            r2.D = r8
            b1.j r14 = b1.j.f2202t
            java.lang.Object r14 = r7.a(r14, r2)
            if (r14 != r3) goto L1b4
            goto L314
        L1b4:
            r17 = r5
            r5 = r1
            r1 = r14
            r14 = r13
            r13 = r12
            r12 = r7
            r7 = r6
            r6 = r17
        L1be:
            b1.i r1 = (b1.i) r1
            java.util.List r15 = r1.f2199a
            int r8 = r15.size()
        L1c6:
            if (r10 >= r8) goto L1eb
            java.lang.Object r16 = r15.get(r10)
            r11 = r16
            b1.q r11 = (b1.q) r11
            r19 = r12
            long r11 = r11.f2214a
            r20 = r14
            r21 = r15
            long r14 = r4.f5714s
            boolean r11 = b1.p.a(r11, r14)
            if (r11 == 0) goto L1e1
            goto L1f1
        L1e1:
            int r10 = r10 + 1
            r11 = 0
            r12 = r19
            r14 = r20
            r15 = r21
            goto L1c6
        L1eb:
            r19 = r12
            r20 = r14
            r16 = 0
        L1f1:
            r12 = r16
            b1.q r12 = (b1.q) r12
            if (r12 != 0) goto L1fa
        L1f7:
            r12 = 0
            goto L303
        L1fa:
            boolean r8 = r12.b()
            if (r8 == 0) goto L201
            goto L1f7
        L201:
            boolean r8 = s4.h.k(r12)
            if (r8 == 0) goto L236
            java.util.List r1 = r1.f2199a
            int r8 = r1.size()
            r10 = 0
        L20e:
            if (r10 >= r8) goto L21f
            java.lang.Object r11 = r1.get(r10)
            r12 = r11
            b1.q r12 = (b1.q) r12
            boolean r12 = r12.f2217d
            if (r12 == 0) goto L21c
            goto L220
        L21c:
            int r10 = r10 + 1
            goto L20e
        L21f:
            r11 = 0
        L220:
            b1.q r11 = (b1.q) r11
            if (r11 != 0) goto L225
            goto L1f7
        L225:
            long r10 = r11.f2214a
            r4.f5714s = r10
            r1 = r5
            r5 = r6
            r6 = r7
            r12 = r13
            r8 = 3
            r10 = 0
            r11 = 0
            r7 = r19
            r13 = r20
            goto L194
        L236:
            r1 = r13
            s.q r1 = (s.q) r1
            int r8 = r1.f8207a
            long r10 = r12.f2216c
            switch(r8) {
                case 0: goto L245;
                default: goto L240;
            }
        L240:
            float r8 = r0.c.d(r10)
            goto L249
        L245:
            float r8 = r0.c.c(r10)
        L249:
            int r13 = r1.f8207a
            long r14 = r12.f2219f
            switch(r13) {
                case 0: goto L255;
                default: goto L250;
            }
        L250:
            float r16 = r0.c.d(r14)
            goto L259
        L255:
            float r16 = r0.c.c(r14)
        L259:
            float r8 = r8 - r16
            switch(r13) {
                case 0: goto L263;
                default: goto L25e;
            }
        L25e:
            float r10 = r0.c.c(r10)
            goto L267
        L263:
            float r10 = r0.c.d(r10)
        L267:
            switch(r13) {
                case 0: goto L26f;
                default: goto L26a;
            }
        L26a:
            float r11 = r0.c.c(r14)
            goto L273
        L26f:
            float r11 = r0.c.d(r14)
        L273:
            float r10 = r10 - r11
            float r6 = r6 + r8
            float r0 = r0 + r10
            if (r7 == 0) goto L27d
            float r8 = java.lang.Math.abs(r6)
            goto L285
        L27d:
            long r10 = r1.a(r6, r0)
            float r8 = r0.c.b(r10)
        L285:
            int r10 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r10 >= 0) goto L2c1
            b1.j r8 = b1.j.f2203u
            r2.f8017s = r9
            r13 = r20
            r2.f8018t = r13
            r10 = r19
            r2.f8019u = r10
            r2.f8020v = r1
            r2.f8021w = r4
            r2.f8022x = r12
            r2.f8023y = r7
            r2.z = r5
            r2.A = r6
            r2.B = r0
            r11 = 4
            r2.D = r11
            java.lang.Object r8 = r10.a(r8, r2)
            if (r8 != r3) goto L2ae
            goto L314
        L2ae:
            r14 = r1
            r1 = r5
            r5 = r6
            r6 = r7
            r7 = r10
        L2b3:
            boolean r8 = r12.b()
            if (r8 == 0) goto L2bb
            goto L1f7
        L2bb:
            r12 = r14
        L2bc:
            r8 = 3
            r10 = 0
            r11 = 0
            goto L194
        L2c1:
            r10 = r19
            r13 = r20
            r11 = 4
            if (r7 == 0) goto L2d6
            float r8 = java.lang.Math.signum(r6)
            float r8 = r8 * r5
            float r6 = r6 - r8
            long r14 = r1.a(r6, r0)
            r19 = r12
            goto L2f2
        L2d6:
            long r14 = r1.a(r6, r0)
            float r0 = r0.c.c(r14)
            float r0 = r0 / r8
            float r6 = r0.c.d(r14)
            float r6 = r6 / r8
            r19 = r12
            long r11 = s7.z.f(r0, r6)
            long r11 = r0.c.g(r5, r11)
            long r14 = r0.c.e(r14, r11)
        L2f2:
            r0.c r0 = new r0.c
            r0.<init>(r14)
            r6 = r19
            r13.invoke(r6, r0)
            boolean r0 = r6.b()
            if (r0 == 0) goto L315
            r12 = r6
        L303:
            if (r12 == 0) goto L313
            long r0 = r9.f5714s
            r0.c r2 = new r0.c
            r2.<init>(r0)
            y6.e r0 = new y6.e
            r0.<init>(r12, r2)
            r3 = r0
            goto L314
        L313:
            r3 = 0
        L314:
            return r3
        L315:
            r12 = r1
            r1 = r5
            r6 = r7
            r7 = r10
            r0 = 0
            r5 = 0
            goto L2bc
    }

    public static final java.lang.Object f(b1.c0 r7, b1.q r8, long r9, c1.c r11, u7.g r12, boolean r13, s.r0 r14, s.h0 r15) {
            long r0 = r8.f2216c
            float r0 = r0.c.c(r0)
            float r0 = java.lang.Math.signum(r0)
            long r1 = r8.f2216c
            float r3 = r0.c.d(r1)
            float r3 = java.lang.Math.signum(r3)
            float r4 = r0.c.c(r9)
            float r4 = r4 * r0
            float r0 = r0.c.d(r9)
            float r0 = r0 * r3
            long r3 = s7.z.f(r4, r0)
            long r0 = r0.c.e(r1, r3)
            s.o r2 = new s.o
            r2.<init>(r0)
            r12.k(r2)
            s.n r0 = new s.n
            if (r13 == 0) goto L3a
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            long r9 = r0.c.g(r1, r9)
        L3a:
            r0.<init>(r9)
            r12.k(r0)
            long r3 = r8.f2214a
            s.d0 r5 = new s.d0
            r5.<init>(r11, r12, r13)
            r1 = r7
            r2 = r14
            r6 = r15
            java.lang.Object r7 = t(r1, r2, r3, r5, r6)
            return r7
    }

    public static final void g(int r3, java.util.List r4) {
            int r4 = r4.size()
            if (r3 < 0) goto L9
            if (r3 >= r4) goto L9
            return
        L9:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Index "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " is out of bounds. The list has "
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = " elements."
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final void h(int r2, int r3, java.util.List r4) {
            int r4 = r4.size()
            if (r2 > r3) goto L3a
            if (r2 < 0) goto L2c
            if (r3 > r4) goto Lb
            return
        Lb:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "toIndex ("
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = ") is more than than the list size ("
            r0.append(r3)
            r0.append(r4)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        L2c:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r4 = "fromIndex ("
            java.lang.String r0 = ") is less than 0."
            java.lang.String r2 = a2.a.l(r4, r2, r0)
            r3.<init>(r2)
            throw r3
        L3a:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Indices are out of order. fromIndex ("
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = ") is greater than toIndex ("
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = ")."
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r4.<init>(r2)
            throw r4
    }

    public static final java.lang.Object[] i(java.lang.Object[] r3, int r4, java.lang.Object r5, java.lang.Object r6) {
            int r0 = r3.length
            int r0 = r0 + 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r2 = 6
            z6.k.F(r3, r0, r1, r4, r2)
            int r1 = r4 + 2
            int r2 = r3.length
            z6.k.D(r1, r4, r2, r3, r0)
            r0[r4] = r5
            int r4 = r4 + 1
            r0[r4] = r6
            return r0
    }

    public static final java.lang.Object[] j(int r3, java.lang.Object[] r4) {
            int r0 = r4.length
            int r0 = r0 + (-2)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r2 = 6
            z6.k.F(r4, r0, r1, r3, r2)
            int r1 = r3 + 2
            int r2 = r4.length
            z6.k.D(r3, r1, r2, r4, r0)
            return r0
    }

    public static final java.lang.Object[] k(int r3, java.lang.Object[] r4) {
            int r0 = r4.length
            int r0 = r0 + (-1)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r2 = 6
            z6.k.F(r4, r0, r1, r3, r2)
            int r1 = r3 + 1
            int r2 = r4.length
            z6.k.D(r3, r1, r2, r4, r0)
            return r0
    }

    public static final n0.o l(n0.o r2, long r3, s0.d0 r5) {
            java.lang.String r0 = "$this$background"
            v4.d.m(r2, r0)
            java.lang.String r0 = "shape"
            v4.d.m(r5, r0)
            r.j r0 = new r.j
            s0.r r1 = new s0.r
            r1.<init>(r3)
            r0.<init>(r1, r5)
            n0.o r2 = r2.c(r0)
            return r2
    }

    public static final n0.o m(n0.o r1, i7.c r2, i7.f r3) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            java.lang.String r0 = "inspectorInfo"
            v4.d.m(r2, r0)
            n0.j r0 = new n0.j
            r0.<init>(r2, r3)
            n0.o r1 = r1.c(r0)
            return r1
    }

    public static android.graphics.drawable.Drawable n(android.content.Context r1, int r2) {
            j.u2 r0 = j.u2.d()
            android.graphics.drawable.Drawable r1 = r0.f(r1, r2)
            return r1
    }

    public static final int o(android.view.KeyEvent r1) {
            int r1 = r1.getAction()
            if (r1 == 0) goto Lb
            r0 = 1
            if (r1 == r0) goto Lc
            r0 = 0
            goto Lc
        Lb:
            r0 = 2
        Lc:
            return r0
    }

    public static final int p(int r0, int r1) {
            int r0 = r0 >> r1
            r0 = r0 & 31
            return r0
    }

    public static final boolean q(r0.e r6) {
            java.lang.String r0 = "<this>"
            v4.d.m(r6, r0)
            long r0 = r6.f7797e
            float r2 = r0.a.b(r0)
            float r3 = r0.a.c(r0)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L63
            float r2 = r0.a.b(r0)
            long r3 = r6.f7798f
            float r5 = r0.a.b(r3)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L63
            float r2 = r0.a.b(r0)
            float r3 = r0.a.c(r3)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L63
            float r2 = r0.a.b(r0)
            long r3 = r6.f7799g
            float r5 = r0.a.b(r3)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L63
            float r2 = r0.a.b(r0)
            float r3 = r0.a.c(r3)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L63
            float r2 = r0.a.b(r0)
            long r3 = r6.f7800h
            float r6 = r0.a.b(r3)
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 != 0) goto L63
            float r6 = r0.a.b(r0)
            float r0 = r0.a.c(r3)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 != 0) goto L63
            r6 = 1
            goto L64
        L63:
            r6 = 0
        L64:
            return r6
    }

    public static final n0.o r(c0.m r4, n0.o r5) {
            java.lang.String r0 = "<this>"
            v4.d.m(r4, r0)
            java.lang.String r0 = "modifier"
            v4.d.m(r5, r0)
            n0.k r0 = n0.k.f6637s
            boolean r0 = r5.n(r0)
            if (r0 == 0) goto L13
            return r5
        L13:
            r0 = r4
            c0.d0 r0 = (c0.d0) r0
            r1 = 1219399079(0x48ae8da7, float:357485.22)
            r0.U(r1)
            n0.l r1 = n0.l.f6638s
            s.t r2 = new s.t
            r3 = 5
            r2.<init>(r3, r4)
            java.lang.Object r4 = r5.h(r1, r2)
            n0.o r4 = (n0.o) r4
            r5 = 0
            r0.q(r5)
            return r4
    }

    public static void s(android.view.View r0, android.view.inputmethod.EditorInfo r1, android.view.inputmethod.InputConnection r2) {
            if (r2 == 0) goto L13
            java.lang.CharSequence r1 = r1.hintText
            if (r1 != 0) goto L13
            android.view.ViewParent r0 = r0.getParent()
        La:
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L13
            android.view.ViewParent r0 = r0.getParent()
            goto La
        L13:
            return
    }

    public static final java.lang.Object t(b1.c0 r18, s.r0 r19, long r20, s.d0 r22, c7.e r23) {
            r0 = r23
            boolean r1 = r0 instanceof s.l0
            if (r1 == 0) goto L15
            r1 = r0
            s.l0 r1 = (s.l0) r1
            int r2 = r1.f8163y
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f8163y = r2
            goto L1a
        L15:
            s.l0 r1 = new s.l0
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f8162x
            d7.a r2 = d7.a.f4017s
            int r3 = r1.f8163y
            r4 = 1
            if (r3 == 0) goto L45
            if (r3 != r4) goto L3d
            j7.r r3 = r1.f8161w
            b1.c0 r7 = r1.f8160v
            b1.c0 r8 = r1.f8159u
            i7.c r9 = r1.f8158t
            i7.c r10 = r1.f8157s
            w4.c6.w(r0)
            r16 = r2
            r2 = r1
            r1 = r16
            r17 = r8
            r8 = r3
            r3 = r17
            goto L91
        L3d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L45:
            w4.c6.w(r0)
            s.r0 r0 = s.r0.f8222s
            r3 = r19
            if (r3 != r0) goto L53
            s.m0 r0 = s.m0.f8169t
        L50:
            r3 = r18
            goto L56
        L53:
            s.m0 r0 = s.m0.f8170u
            goto L50
        L56:
            b1.d0 r7 = r3.f2159x
            b1.i r7 = r7.f2166v
            r8 = r20
            boolean r7 = s.w.c(r7, r8)
            if (r7 == 0) goto L67
            r10 = r22
        L64:
            r14 = 0
            goto L113
        L67:
            r7 = r2
            r2 = r1
            r1 = r0
            r0 = r22
        L6c:
            j7.r r10 = new j7.r
            r10.<init>()
            r10.f5714s = r8
            r9 = r1
            r1 = r7
            r7 = r3
        L76:
            r2.f8157s = r0
            r2.f8158t = r9
            r2.f8159u = r3
            r2.f8160v = r7
            r2.f8161w = r10
            r2.f8163y = r4
            b1.j r8 = b1.j.f2202t
            java.lang.Object r8 = r7.a(r8, r2)
            if (r8 != r1) goto L8b
            return r1
        L8b:
            r16 = r10
            r10 = r0
            r0 = r8
            r8 = r16
        L91:
            b1.i r0 = (b1.i) r0
            java.util.List r11 = r0.f2199a
            int r12 = r11.size()
            r13 = 0
        L9a:
            if (r13 >= r12) goto Lb9
            java.lang.Object r14 = r11.get(r13)
            r15 = r14
            b1.q r15 = (b1.q) r15
            long r5 = r15.f2214a
            r18 = r1
            r19 = r2
            long r1 = r8.f5714s
            boolean r1 = b1.p.a(r5, r1)
            if (r1 == 0) goto Lb2
            goto Lbe
        Lb2:
            int r13 = r13 + 1
            r1 = r18
            r2 = r19
            goto L9a
        Lb9:
            r18 = r1
            r19 = r2
            r14 = 0
        Lbe:
            b1.q r14 = (b1.q) r14
            if (r14 != 0) goto Lc4
            r14 = 0
            goto L102
        Lc4:
            boolean r1 = s4.h.k(r14)
            if (r1 == 0) goto Led
            java.util.List r0 = r0.f2199a
            int r1 = r0.size()
            r2 = 0
        Ld1:
            if (r2 >= r1) goto Le2
            java.lang.Object r5 = r0.get(r2)
            r6 = r5
            b1.q r6 = (b1.q) r6
            boolean r6 = r6.f2217d
            if (r6 == 0) goto Ldf
            goto Le3
        Ldf:
            int r2 = r2 + 1
            goto Ld1
        Le2:
            r5 = 0
        Le3:
            b1.q r5 = (b1.q) r5
            if (r5 != 0) goto Le8
            goto L102
        Le8:
            long r0 = r5.f2214a
            r8.f5714s = r0
            goto L136
        Led:
            java.lang.Object r0 = r9.invoke(r14)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto Lfe
            r0 = 1
            goto Lff
        Lfe:
            r0 = 0
        Lff:
            r0 = r0 ^ r4
            if (r0 == 0) goto L136
        L102:
            if (r14 != 0) goto L106
        L104:
            goto L64
        L106:
            boolean r0 = r14.b()
            if (r0 == 0) goto L10d
            goto L104
        L10d:
            boolean r0 = s4.h.k(r14)
            if (r0 == 0) goto L125
        L113:
            if (r14 == 0) goto L11b
            r10.invoke(r14)
            y6.l r6 = y6.l.f10897a
            goto L11c
        L11b:
            r6 = 0
        L11c:
            if (r6 == 0) goto L11f
            goto L120
        L11f:
            r4 = 0
        L120:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L125:
            r10.invoke(r14)
            long r0 = r14.f2214a
            r7 = r18
            r2 = r19
            r16 = r0
            r1 = r9
            r8 = r16
            r0 = r10
            goto L6c
        L136:
            r1 = r18
            r2 = r19
            r0 = r10
            r10 = r8
            goto L76
    }

    public static final v.a u(c0.m r3) {
            c0.d0 r3 = (c0.d0) r3
            r0 = -1031410916(0xffffffffc285eb1c, float:-66.9592)
            r3.U(r0)
            c0.t2 r0 = androidx.compose.ui.platform.o0.f1059f
            java.lang.Object r0 = r3.k(r0)
            android.view.View r0 = (android.view.View) r0
            r1 = 1157296644(0x44faf204, float:2007.563)
            r3.U(r1)
            boolean r1 = r3.e(r0)
            java.lang.Object r2 = r3.A()
            if (r1 != 0) goto L24
            s5.e r1 = c0.l.f2533s
            if (r2 != r1) goto L2c
        L24:
            v.a r2 = new v.a
            r2.<init>(r0)
            r3.e0(r2)
        L2c:
            r0 = 0
            r3.q(r0)
            v.a r2 = (v.a) r2
            r3.q(r0)
            return r2
    }

    public static final java.lang.Object[] v(java.util.Collection r4) {
            java.lang.String r0 = "collection"
            v4.d.m(r4, r0)
            int r0 = r4.size()
            java.lang.Object[] r1 = j7.h.f5708a
            if (r0 != 0) goto Le
            goto L5e
        Le:
            java.util.Iterator r4 = r4.iterator()
            boolean r2 = r4.hasNext()
            if (r2 != 0) goto L19
            goto L5e
        L19:
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r1 = r0
            r0 = 0
        L1e:
            int r2 = r0 + 1
            java.lang.Object r3 = r4.next()
            r1[r0] = r3
            int r0 = r1.length
            if (r2 < r0) goto L4f
            boolean r0 = r4.hasNext()
            if (r0 != 0) goto L30
            goto L5e
        L30:
            int r0 = r2 * 3
            int r0 = r0 + 1
            int r0 = r0 >>> 1
            if (r0 > r2) goto L44
            r0 = 2147483645(0x7ffffffd, float:NaN)
            if (r2 >= r0) goto L3e
            goto L44
        L3e:
            java.lang.OutOfMemoryError r4 = new java.lang.OutOfMemoryError
            r4.<init>()
            throw r4
        L44:
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r0 = "copyOf(result, newSize)"
            v4.d.l(r1, r0)
        L4d:
            r0 = r2
            goto L1e
        L4f:
            boolean r0 = r4.hasNext()
            if (r0 != 0) goto L4d
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r4 = "copyOf(result, size)"
            v4.d.l(r1, r4)
        L5e:
            return r1
    }

    public static final java.lang.Object[] w(java.util.Collection r5, java.lang.Object[] r6) {
            java.lang.String r0 = "collection"
            v4.d.m(r5, r0)
            r6.getClass()
            int r0 = r5.size()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L17
            int r5 = r6.length
            if (r5 <= 0) goto L85
            r6[r2] = r1
            goto L85
        L17:
            java.util.Iterator r5 = r5.iterator()
            boolean r3 = r5.hasNext()
            if (r3 != 0) goto L27
            int r5 = r6.length
            if (r5 <= 0) goto L85
            r6[r2] = r1
            goto L85
        L27:
            int r3 = r6.length
            if (r0 > r3) goto L2c
            r0 = r6
            goto L3f
        L2c:
            java.lang.Class r3 = r6.getClass()
            java.lang.Class r3 = r3.getComponentType()
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r3, r0)
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            v4.d.k(r0, r3)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
        L3f:
            int r3 = r2 + 1
            java.lang.Object r4 = r5.next()
            r0[r2] = r4
            int r2 = r0.length
            if (r3 < r2) goto L71
            boolean r2 = r5.hasNext()
            if (r2 != 0) goto L52
            r6 = r0
            goto L85
        L52:
            int r2 = r3 * 3
            int r2 = r2 + 1
            int r2 = r2 >>> 1
            if (r2 > r3) goto L66
            r2 = 2147483645(0x7ffffffd, float:NaN)
            if (r3 >= r2) goto L60
            goto L66
        L60:
            java.lang.OutOfMemoryError r5 = new java.lang.OutOfMemoryError
            r5.<init>()
            throw r5
        L66:
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String r2 = "copyOf(result, newSize)"
            v4.d.l(r0, r2)
        L6f:
            r2 = r3
            goto L3f
        L71:
            boolean r2 = r5.hasNext()
            if (r2 != 0) goto L6f
            if (r0 != r6) goto L7c
            r6[r3] = r1
            goto L85
        L7c:
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r5 = "copyOf(result, size)"
            v4.d.l(r6, r5)
        L85:
            return r6
    }
}
