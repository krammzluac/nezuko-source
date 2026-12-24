package b2;

/* JADX INFO: loaded from: classes.dex */
public final class k extends b2.p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f2281k = null;

    static {
            r0 = 2
            int[] r0 = new int[r0]
            b2.k.f2281k = r0
            return
    }

    public static void m(int[] r2, int r3, int r4, int r5, int r6, float r7, int r8) {
            int r4 = r4 - r3
            int r6 = r6 - r5
            r3 = -1
            r5 = 0
            r0 = 1056964608(0x3f000000, float:0.5)
            r1 = 1
            if (r8 == r3) goto L22
            if (r8 == 0) goto L18
            if (r8 == r1) goto Le
            goto L38
        Le:
            float r3 = (float) r4
            float r3 = r3 * r7
            float r3 = r3 + r0
            int r3 = (int) r3
            r2[r5] = r4
            r2[r1] = r3
            goto L38
        L18:
            float r3 = (float) r6
            float r3 = r3 * r7
            float r3 = r3 + r0
            int r3 = (int) r3
            r2[r5] = r3
            r2[r1] = r6
            goto L38
        L22:
            float r3 = (float) r6
            float r3 = r3 * r7
            float r3 = r3 + r0
            int r3 = (int) r3
            float r8 = (float) r4
            float r8 = r8 / r7
            float r8 = r8 + r0
            int r7 = (int) r8
            if (r3 > r4) goto L32
            r2[r5] = r3
            r2[r1] = r6
            goto L38
        L32:
            if (r7 > r6) goto L38
            r2[r5] = r4
            r2[r1] = r7
        L38:
            return
    }

    @Override // b2.d
    public final void a(b2.d r24) {
            r23 = this;
            r0 = r23
            int r1 = r0.f2309j
            int r1 = q.i.e(r1)
            r2 = 0
            r3 = 3
            if (r1 == r3) goto L36a
            b2.g r1 = r0.f2304e
            boolean r4 = r1.f2276j
            b2.f r5 = r0.f2307h
            b2.f r6 = r0.f2308i
            r7 = 1056964608(0x3f000000, float:0.5)
            r8 = 1
            if (r4 != 0) goto L286
            int r4 = r0.f2303d
            if (r4 != r3) goto L286
            a2.e r4 = r0.f2301b
            int r9 = r4.f198q
            r10 = 2
            if (r9 == r10) goto L26e
            if (r9 == r3) goto L28
            goto L286
        L28:
            int r9 = r4.f199r
            r10 = -1
            if (r9 == 0) goto L60
            if (r9 != r3) goto L30
            goto L60
        L30:
            int r9 = r4.W
            if (r9 == r10) goto L53
            if (r9 == 0) goto L48
            if (r9 == r8) goto L3a
            r4 = 0
            goto L5b
        L3a:
            b2.m r9 = r4.f175e
            b2.g r9 = r9.f2304e
            int r9 = r9.f2273g
            float r9 = (float) r9
        L41:
            float r4 = r4.V
            float r9 = r9 * r4
        L45:
            float r9 = r9 + r7
            int r4 = (int) r9
            goto L5b
        L48:
            b2.m r9 = r4.f175e
            b2.g r9 = r9.f2304e
            int r9 = r9.f2273g
            float r9 = (float) r9
            float r4 = r4.V
            float r9 = r9 / r4
            goto L45
        L53:
            b2.m r9 = r4.f175e
            b2.g r9 = r9.f2304e
            int r9 = r9.f2273g
            float r9 = (float) r9
            goto L41
        L5b:
            r1.d(r4)
            goto L286
        L60:
            b2.m r9 = r4.f175e
            b2.f r11 = r9.f2307h
            b2.f r9 = r9.f2308i
            a2.d r12 = r4.H
            a2.d r12 = r12.f163f
            if (r12 == 0) goto L6e
            r12 = 1
            goto L6f
        L6e:
            r12 = 0
        L6f:
            a2.d r13 = r4.I
            a2.d r13 = r13.f163f
            if (r13 == 0) goto L77
            r13 = 1
            goto L78
        L77:
            r13 = 0
        L78:
            a2.d r14 = r4.J
            a2.d r14 = r14.f163f
            if (r14 == 0) goto L80
            r14 = 1
            goto L81
        L80:
            r14 = 0
        L81:
            a2.d r15 = r4.K
            a2.d r15 = r15.f163f
            if (r15 == 0) goto L89
            r15 = 1
            goto L8a
        L89:
            r15 = 0
        L8a:
            int r3 = r4.W
            if (r12 == 0) goto L1a2
            if (r13 == 0) goto L1a2
            if (r14 == 0) goto L1a2
            if (r15 == 0) goto L1a2
            float r4 = r4.V
            boolean r10 = r11.f2276j
            int[] r12 = b2.k.f2281k
            if (r10 == 0) goto Leb
            boolean r10 = r9.f2276j
            if (r10 == 0) goto Leb
            boolean r7 = r5.f2269c
            if (r7 == 0) goto Lea
            boolean r7 = r6.f2269c
            if (r7 != 0) goto La9
            goto Lea
        La9:
            java.util.ArrayList r7 = r5.f2278l
            java.lang.Object r7 = r7.get(r2)
            b2.f r7 = (b2.f) r7
            int r7 = r7.f2273g
            int r5 = r5.f2272f
            int r17 = r7 + r5
            java.util.ArrayList r5 = r6.f2278l
            java.lang.Object r5 = r5.get(r2)
            b2.f r5 = (b2.f) r5
            int r5 = r5.f2273g
            int r6 = r6.f2272f
            int r18 = r5 - r6
            int r5 = r11.f2273g
            int r6 = r11.f2272f
            int r19 = r5 + r6
            int r5 = r9.f2273g
            int r6 = r9.f2272f
            int r20 = r5 - r6
            r16 = r12
            r21 = r4
            r22 = r3
            m(r16, r17, r18, r19, r20, r21, r22)
            r2 = r12[r2]
            r1.d(r2)
            a2.e r1 = r0.f2301b
            b2.m r1 = r1.f175e
            b2.g r1 = r1.f2304e
            r2 = r12[r8]
            r1.d(r2)
        Lea:
            return
        Leb:
            boolean r10 = r5.f2276j
            java.util.ArrayList r13 = r11.f2278l
            if (r10 == 0) goto L13f
            boolean r10 = r6.f2276j
            if (r10 == 0) goto L13f
            boolean r10 = r11.f2269c
            if (r10 == 0) goto L13e
            boolean r10 = r9.f2269c
            if (r10 != 0) goto Lfe
            goto L13e
        Lfe:
            int r10 = r5.f2273g
            int r14 = r5.f2272f
            int r17 = r10 + r14
            int r10 = r6.f2273g
            int r14 = r6.f2272f
            int r18 = r10 - r14
            java.lang.Object r10 = r13.get(r2)
            b2.f r10 = (b2.f) r10
            int r10 = r10.f2273g
            int r14 = r11.f2272f
            int r19 = r10 + r14
            java.util.ArrayList r10 = r9.f2278l
            java.lang.Object r10 = r10.get(r2)
            b2.f r10 = (b2.f) r10
            int r10 = r10.f2273g
            int r14 = r9.f2272f
            int r20 = r10 - r14
            r16 = r12
            r21 = r4
            r22 = r3
            m(r16, r17, r18, r19, r20, r21, r22)
            r10 = r12[r2]
            r1.d(r10)
            a2.e r10 = r0.f2301b
            b2.m r10 = r10.f175e
            b2.g r10 = r10.f2304e
            r14 = r12[r8]
            r10.d(r14)
            goto L13f
        L13e:
            return
        L13f:
            boolean r10 = r5.f2269c
            if (r10 == 0) goto L1a1
            boolean r10 = r6.f2269c
            if (r10 == 0) goto L1a1
            boolean r10 = r11.f2269c
            if (r10 == 0) goto L1a1
            boolean r10 = r9.f2269c
            if (r10 != 0) goto L150
            goto L1a1
        L150:
            java.util.ArrayList r10 = r5.f2278l
            java.lang.Object r10 = r10.get(r2)
            b2.f r10 = (b2.f) r10
            int r10 = r10.f2273g
            int r14 = r5.f2272f
            int r17 = r10 + r14
            java.util.ArrayList r10 = r6.f2278l
            java.lang.Object r10 = r10.get(r2)
            b2.f r10 = (b2.f) r10
            int r10 = r10.f2273g
            int r14 = r6.f2272f
            int r18 = r10 - r14
            java.lang.Object r10 = r13.get(r2)
            b2.f r10 = (b2.f) r10
            int r10 = r10.f2273g
            int r11 = r11.f2272f
            int r19 = r10 + r11
            java.util.ArrayList r10 = r9.f2278l
            java.lang.Object r10 = r10.get(r2)
            b2.f r10 = (b2.f) r10
            int r10 = r10.f2273g
            int r9 = r9.f2272f
            int r20 = r10 - r9
            r16 = r12
            r21 = r4
            r22 = r3
            m(r16, r17, r18, r19, r20, r21, r22)
            r3 = r12[r2]
            r1.d(r3)
            a2.e r3 = r0.f2301b
            b2.m r3 = r3.f175e
            b2.g r3 = r3.f2304e
            r4 = r12[r8]
            r3.d(r4)
            goto L286
        L1a1:
            return
        L1a2:
            if (r12 == 0) goto L209
            if (r14 == 0) goto L209
            boolean r9 = r5.f2269c
            if (r9 == 0) goto L208
            boolean r9 = r6.f2269c
            if (r9 != 0) goto L1af
            goto L208
        L1af:
            float r4 = r4.V
            java.util.ArrayList r9 = r5.f2278l
            java.lang.Object r9 = r9.get(r2)
            b2.f r9 = (b2.f) r9
            int r9 = r9.f2273g
            int r11 = r5.f2272f
            int r9 = r9 + r11
            java.util.ArrayList r11 = r6.f2278l
            java.lang.Object r11 = r11.get(r2)
            b2.f r11 = (b2.f) r11
            int r11 = r11.f2273g
            int r12 = r6.f2272f
            int r11 = r11 - r12
            if (r3 == r10) goto L1f5
            if (r3 == 0) goto L1f5
            if (r3 == r8) goto L1d3
            goto L286
        L1d3:
            int r11 = r11 - r9
            int r3 = r0.g(r11, r2)
            float r9 = (float) r3
            float r9 = r9 / r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r8)
            if (r9 == r10) goto L1e7
            float r3 = (float) r10
            float r3 = r3 * r4
        L1e5:
            float r3 = r3 + r7
            int r3 = (int) r3
        L1e7:
            r1.d(r3)
            a2.e r3 = r0.f2301b
            b2.m r3 = r3.f175e
            b2.g r3 = r3.f2304e
            r3.d(r10)
            goto L286
        L1f5:
            int r11 = r11 - r9
            int r3 = r0.g(r11, r2)
            float r9 = (float) r3
            float r9 = r9 * r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r8)
            if (r9 == r10) goto L1e7
            float r3 = (float) r10
            float r3 = r3 / r4
            goto L1e5
        L208:
            return
        L209:
            if (r13 == 0) goto L286
            if (r15 == 0) goto L286
            boolean r12 = r11.f2269c
            if (r12 == 0) goto L26d
            boolean r12 = r9.f2269c
            if (r12 != 0) goto L216
            goto L26d
        L216:
            float r4 = r4.V
            java.util.ArrayList r12 = r11.f2278l
            java.lang.Object r12 = r12.get(r2)
            b2.f r12 = (b2.f) r12
            int r12 = r12.f2273g
            int r11 = r11.f2272f
            int r12 = r12 + r11
            java.util.ArrayList r11 = r9.f2278l
            java.lang.Object r11 = r11.get(r2)
            b2.f r11 = (b2.f) r11
            int r11 = r11.f2273g
            int r9 = r9.f2272f
            int r11 = r11 - r9
            if (r3 == r10) goto L25a
            if (r3 == 0) goto L239
            if (r3 == r8) goto L25a
            goto L286
        L239:
            int r11 = r11 - r12
            int r3 = r0.g(r11, r8)
            float r9 = (float) r3
            float r9 = r9 * r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r2)
            if (r9 == r10) goto L24d
            float r3 = (float) r10
            float r3 = r3 / r4
        L24b:
            float r3 = r3 + r7
            int r3 = (int) r3
        L24d:
            r1.d(r10)
            a2.e r4 = r0.f2301b
            b2.m r4 = r4.f175e
            b2.g r4 = r4.f2304e
            r4.d(r3)
            goto L286
        L25a:
            int r11 = r11 - r12
            int r3 = r0.g(r11, r8)
            float r9 = (float) r3
            float r9 = r9 / r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r2)
            if (r9 == r10) goto L24d
            float r3 = (float) r10
            float r3 = r3 * r4
            goto L24b
        L26d:
            return
        L26e:
            a2.e r3 = r4.S
            if (r3 == 0) goto L286
            b2.k r3 = r3.f173d
            b2.g r3 = r3.f2304e
            boolean r9 = r3.f2276j
            if (r9 == 0) goto L286
            float r4 = r4.f203v
            int r3 = r3.f2273g
            float r3 = (float) r3
            float r3 = r3 * r4
            float r3 = r3 + r7
            int r3 = (int) r3
            r1.d(r3)
        L286:
            boolean r3 = r5.f2269c
            if (r3 == 0) goto L369
            boolean r3 = r6.f2269c
            if (r3 != 0) goto L290
            goto L369
        L290:
            boolean r3 = r5.f2276j
            if (r3 == 0) goto L29d
            boolean r3 = r6.f2276j
            if (r3 == 0) goto L29d
            boolean r3 = r1.f2276j
            if (r3 == 0) goto L29d
            return
        L29d:
            boolean r3 = r1.f2276j
            if (r3 != 0) goto L2d8
            int r3 = r0.f2303d
            r4 = 3
            if (r3 != r4) goto L2d8
            a2.e r3 = r0.f2301b
            int r4 = r3.f198q
            if (r4 != 0) goto L2d8
            boolean r3 = r3.v()
            if (r3 != 0) goto L2d8
            java.util.ArrayList r3 = r5.f2278l
            java.lang.Object r3 = r3.get(r2)
            b2.f r3 = (b2.f) r3
            java.util.ArrayList r4 = r6.f2278l
            java.lang.Object r2 = r4.get(r2)
            b2.f r2 = (b2.f) r2
            int r3 = r3.f2273g
            int r4 = r5.f2272f
            int r3 = r3 + r4
            int r2 = r2.f2273g
            int r4 = r6.f2272f
            int r2 = r2 + r4
            int r4 = r2 - r3
            r5.d(r3)
            r6.d(r2)
            r1.d(r4)
            return
        L2d8:
            boolean r3 = r1.f2276j
            if (r3 != 0) goto L329
            int r3 = r0.f2303d
            r4 = 3
            if (r3 != r4) goto L329
            int r3 = r0.f2300a
            if (r3 != r8) goto L329
            java.util.ArrayList r3 = r5.f2278l
            int r3 = r3.size()
            if (r3 <= 0) goto L329
            java.util.ArrayList r3 = r6.f2278l
            int r3 = r3.size()
            if (r3 <= 0) goto L329
            java.util.ArrayList r3 = r5.f2278l
            java.lang.Object r3 = r3.get(r2)
            b2.f r3 = (b2.f) r3
            java.util.ArrayList r4 = r6.f2278l
            java.lang.Object r4 = r4.get(r2)
            b2.f r4 = (b2.f) r4
            int r3 = r3.f2273g
            int r8 = r5.f2272f
            int r3 = r3 + r8
            int r4 = r4.f2273g
            int r8 = r6.f2272f
            int r4 = r4 + r8
            int r4 = r4 - r3
            int r3 = r1.f2279m
            int r3 = java.lang.Math.min(r4, r3)
            a2.e r4 = r0.f2301b
            int r8 = r4.f202u
            int r4 = r4.f201t
            int r3 = java.lang.Math.max(r4, r3)
            if (r8 <= 0) goto L326
            int r3 = java.lang.Math.min(r8, r3)
        L326:
            r1.d(r3)
        L329:
            boolean r3 = r1.f2276j
            if (r3 != 0) goto L32e
            return
        L32e:
            java.util.ArrayList r3 = r5.f2278l
            java.lang.Object r3 = r3.get(r2)
            b2.f r3 = (b2.f) r3
            java.util.ArrayList r4 = r6.f2278l
            java.lang.Object r2 = r4.get(r2)
            b2.f r2 = (b2.f) r2
            int r4 = r3.f2273g
            int r8 = r5.f2272f
            int r8 = r8 + r4
            int r9 = r2.f2273g
            int r10 = r6.f2272f
            int r10 = r10 + r9
            a2.e r11 = r0.f2301b
            float r11 = r11.f172c0
            if (r3 != r2) goto L351
            r11 = 1056964608(0x3f000000, float:0.5)
            goto L353
        L351:
            r4 = r8
            r9 = r10
        L353:
            int r9 = r9 - r4
            int r2 = r1.f2273g
            int r9 = r9 - r2
            float r2 = (float) r4
            float r2 = r2 + r7
            float r3 = (float) r9
            float r3 = r3 * r11
            float r3 = r3 + r2
            int r2 = (int) r3
            r5.d(r2)
            int r2 = r5.f2273g
            int r1 = r1.f2273g
            int r2 = r2 + r1
            r6.d(r2)
        L369:
            return
        L36a:
            a2.e r1 = r0.f2301b
            a2.d r3 = r1.H
            a2.d r1 = r1.J
            r0.l(r3, r1, r2)
            return
    }

    @Override // b2.p
    public final void d() {
            r11 = this;
            a2.e r0 = r11.f2301b
            boolean r1 = r0.f167a
            b2.g r2 = r11.f2304e
            if (r1 == 0) goto Lf
            int r0 = r0.o()
            r2.d(r0)
        Lf:
            boolean r0 = r2.f2276j
            b2.f r1 = r11.f2308i
            b2.f r3 = r11.f2307h
            r4 = 1
            r5 = 3
            r6 = 4
            r7 = 0
            if (r0 != 0) goto L76
            a2.e r0 = r11.f2301b
            int[] r8 = r0.f196o0
            r8 = r8[r7]
            r11.f2303d = r8
            if (r8 == r5) goto La6
            if (r8 != r6) goto L6c
            a2.e r9 = r0.S
            if (r9 == 0) goto L6c
            int[] r10 = r9.f196o0
            r10 = r10[r7]
            if (r10 == r4) goto L33
            if (r10 != r6) goto L6c
        L33:
            int r0 = r9.o()
            a2.e r4 = r11.f2301b
            a2.d r4 = r4.H
            int r4 = r4.e()
            int r0 = r0 - r4
            a2.e r4 = r11.f2301b
            a2.d r4 = r4.J
            int r4 = r4.e()
            int r0 = r0 - r4
            b2.k r4 = r9.f173d
            b2.f r4 = r4.f2307h
            a2.e r5 = r11.f2301b
            a2.d r5 = r5.H
            int r5 = r5.e()
            b2.p.b(r3, r4, r5)
            b2.k r3 = r9.f173d
            b2.f r3 = r3.f2308i
            a2.e r4 = r11.f2301b
            a2.d r4 = r4.J
            int r4 = r4.e()
            int r4 = -r4
            b2.p.b(r1, r3, r4)
            r2.d(r0)
            return
        L6c:
            if (r8 != r4) goto La6
            int r0 = r0.o()
            r2.d(r0)
            goto La6
        L76:
            int r0 = r11.f2303d
            if (r0 != r6) goto La6
            a2.e r0 = r11.f2301b
            a2.e r8 = r0.S
            if (r8 == 0) goto La6
            int[] r9 = r8.f196o0
            r9 = r9[r7]
            if (r9 == r4) goto L88
            if (r9 != r6) goto La6
        L88:
            b2.k r2 = r8.f173d
            b2.f r2 = r2.f2307h
            a2.d r0 = r0.H
            int r0 = r0.e()
            b2.p.b(r3, r2, r0)
            b2.k r0 = r8.f173d
            b2.f r0 = r0.f2308i
            a2.e r2 = r11.f2301b
            a2.d r2 = r2.J
            int r2 = r2.e()
            int r2 = -r2
            b2.p.b(r1, r0, r2)
            return
        La6:
            boolean r0 = r2.f2276j
            if (r0 == 0) goto L177
            a2.e r0 = r11.f2301b
            boolean r8 = r0.f167a
            if (r8 == 0) goto L177
            a2.d[] r5 = r0.P
            r6 = r5[r7]
            a2.d r8 = r6.f163f
            if (r8 == 0) goto L118
            r9 = r5[r4]
            a2.d r9 = r9.f163f
            if (r9 == 0) goto L118
            boolean r0 = r0.v()
            if (r0 == 0) goto Ldf
            a2.e r0 = r11.f2301b
            a2.d[] r0 = r0.P
            r0 = r0[r7]
            int r0 = r0.e()
            r3.f2272f = r0
            a2.e r0 = r11.f2301b
            a2.d[] r0 = r0.P
            r0 = r0[r4]
        Ld6:
            int r0 = r0.e()
            int r0 = -r0
            r1.f2272f = r0
            goto L2fd
        Ldf:
            a2.e r0 = r11.f2301b
            a2.d[] r0 = r0.P
            r0 = r0[r7]
            b2.f r0 = b2.p.h(r0)
            if (r0 == 0) goto Lf8
            a2.e r2 = r11.f2301b
            a2.d[] r2 = r2.P
            r2 = r2[r7]
            int r2 = r2.e()
            b2.p.b(r3, r0, r2)
        Lf8:
            a2.e r0 = r11.f2301b
            a2.d[] r0 = r0.P
            r0 = r0[r4]
            b2.f r0 = b2.p.h(r0)
            if (r0 == 0) goto L112
            a2.e r2 = r11.f2301b
            a2.d[] r2 = r2.P
            r2 = r2[r4]
            int r2 = r2.e()
            int r2 = -r2
            b2.p.b(r1, r0, r2)
        L112:
            r3.f2268b = r4
            r1.f2268b = r4
            goto L2fd
        L118:
            if (r8 == 0) goto L12e
            b2.f r0 = b2.p.h(r6)
            if (r0 == 0) goto L2fd
            a2.e r4 = r11.f2301b
            a2.d[] r4 = r4.P
            r4 = r4[r7]
            int r4 = r4.e()
            b2.p.b(r3, r0, r4)
            goto L170
        L12e:
            r5 = r5[r4]
            a2.d r6 = r5.f163f
            if (r6 == 0) goto L150
            b2.f r0 = b2.p.h(r5)
            if (r0 == 0) goto L2fd
            a2.e r5 = r11.f2301b
            a2.d[] r5 = r5.P
            r4 = r5[r4]
            int r4 = r4.e()
            int r4 = -r4
            b2.p.b(r1, r0, r4)
            int r0 = r2.f2273g
            int r0 = -r0
            b2.p.b(r3, r1, r0)
            goto L2fd
        L150:
            boolean r4 = r0 instanceof a2.j
            if (r4 != 0) goto L2fd
            a2.e r4 = r0.S
            if (r4 == 0) goto L2fd
            r4 = 7
            a2.d r0 = r0.j(r4)
            a2.d r0 = r0.f163f
            if (r0 != 0) goto L2fd
            a2.e r0 = r11.f2301b
            a2.e r4 = r0.S
            b2.k r4 = r4.f173d
            b2.f r4 = r4.f2307h
            int r0 = r0.p()
            b2.p.b(r3, r4, r0)
        L170:
            int r0 = r2.f2273g
            b2.p.b(r1, r3, r0)
            goto L2fd
        L177:
            int r0 = r11.f2303d
            if (r0 != r5) goto L267
            a2.e r0 = r11.f2301b
            int r8 = r0.f198q
            r9 = 2
            if (r8 == r9) goto L248
            if (r8 == r5) goto L186
            goto L267
        L186:
            int r8 = r0.f199r
            if (r8 != r5) goto L210
            r3.f2267a = r11
            r1.f2267a = r11
            b2.m r5 = r0.f175e
            b2.f r8 = r5.f2307h
            r8.f2267a = r11
            b2.f r5 = r5.f2308i
            r5.f2267a = r11
            r2.f2267a = r11
            boolean r0 = r0.w()
            if (r0 == 0) goto L1e8
            java.util.ArrayList r0 = r2.f2278l
            a2.e r5 = r11.f2301b
            b2.m r5 = r5.f175e
            b2.g r5 = r5.f2304e
            r0.add(r5)
            a2.e r0 = r11.f2301b
            b2.m r0 = r0.f175e
            b2.g r0 = r0.f2304e
            java.util.ArrayList r0 = r0.f2277k
            r0.add(r2)
            a2.e r0 = r11.f2301b
            b2.m r0 = r0.f175e
            b2.g r5 = r0.f2304e
            r5.f2267a = r11
            java.util.ArrayList r5 = r2.f2278l
            b2.f r0 = r0.f2307h
            r5.add(r0)
            java.util.ArrayList r0 = r2.f2278l
            a2.e r5 = r11.f2301b
            b2.m r5 = r5.f175e
            b2.f r5 = r5.f2308i
            r0.add(r5)
            a2.e r0 = r11.f2301b
            b2.m r0 = r0.f175e
            b2.f r0 = r0.f2307h
            java.util.ArrayList r0 = r0.f2277k
            r0.add(r2)
            a2.e r0 = r11.f2301b
            b2.m r0 = r0.f175e
            b2.f r0 = r0.f2308i
            java.util.ArrayList r0 = r0.f2277k
        L1e3:
            r0.add(r2)
            goto L267
        L1e8:
            a2.e r0 = r11.f2301b
            boolean r0 = r0.v()
            if (r0 == 0) goto L207
            a2.e r0 = r11.f2301b
            b2.m r0 = r0.f175e
            b2.g r0 = r0.f2304e
            java.util.ArrayList r0 = r0.f2278l
            r0.add(r2)
            java.util.ArrayList r0 = r2.f2277k
            a2.e r5 = r11.f2301b
            b2.m r5 = r5.f175e
            b2.g r5 = r5.f2304e
            r0.add(r5)
            goto L267
        L207:
            a2.e r0 = r11.f2301b
            b2.m r0 = r0.f175e
            b2.g r0 = r0.f2304e
            java.util.ArrayList r0 = r0.f2278l
            goto L1e3
        L210:
            b2.m r0 = r0.f175e
            b2.g r0 = r0.f2304e
            java.util.ArrayList r5 = r2.f2278l
            r5.add(r0)
            java.util.ArrayList r0 = r0.f2277k
            r0.add(r2)
            a2.e r0 = r11.f2301b
            b2.m r0 = r0.f175e
            b2.f r0 = r0.f2307h
            java.util.ArrayList r0 = r0.f2277k
            r0.add(r2)
            a2.e r0 = r11.f2301b
            b2.m r0 = r0.f175e
            b2.f r0 = r0.f2308i
            java.util.ArrayList r0 = r0.f2277k
            r0.add(r2)
            r2.f2268b = r4
            java.util.ArrayList r0 = r2.f2277k
            r0.add(r3)
            java.util.ArrayList r0 = r2.f2277k
            r0.add(r1)
            java.util.ArrayList r0 = r3.f2278l
            r0.add(r2)
            java.util.ArrayList r0 = r1.f2278l
            goto L1e3
        L248:
            a2.e r0 = r0.S
            if (r0 != 0) goto L24d
            goto L267
        L24d:
            b2.m r0 = r0.f175e
            b2.g r0 = r0.f2304e
            java.util.ArrayList r5 = r2.f2278l
            r5.add(r0)
            java.util.ArrayList r0 = r0.f2277k
            r0.add(r2)
            r2.f2268b = r4
            java.util.ArrayList r0 = r2.f2277k
            r0.add(r3)
            java.util.ArrayList r0 = r2.f2277k
            r0.add(r1)
        L267:
            a2.e r0 = r11.f2301b
            a2.d[] r5 = r0.P
            r8 = r5[r7]
            a2.d r9 = r8.f163f
            if (r9 == 0) goto L2b2
            r10 = r5[r4]
            a2.d r10 = r10.f163f
            if (r10 == 0) goto L2b2
            boolean r0 = r0.v()
            if (r0 == 0) goto L291
            a2.e r0 = r11.f2301b
            a2.d[] r0 = r0.P
            r0 = r0[r7]
            int r0 = r0.e()
            r3.f2272f = r0
            a2.e r0 = r11.f2301b
            a2.d[] r0 = r0.P
            r0 = r0[r4]
            goto Ld6
        L291:
            a2.e r0 = r11.f2301b
            a2.d[] r0 = r0.P
            r0 = r0[r7]
            b2.f r0 = b2.p.h(r0)
            a2.e r1 = r11.f2301b
            a2.d[] r1 = r1.P
            r1 = r1[r4]
            b2.f r1 = b2.p.h(r1)
            if (r0 == 0) goto L2aa
            r0.b(r11)
        L2aa:
            if (r1 == 0) goto L2af
            r1.b(r11)
        L2af:
            r11.f2309j = r6
            goto L2fd
        L2b2:
            if (r9 == 0) goto L2c8
            b2.f r0 = b2.p.h(r8)
            if (r0 == 0) goto L2fd
            a2.e r5 = r11.f2301b
            a2.d[] r5 = r5.P
            r5 = r5[r7]
            int r5 = r5.e()
            b2.p.b(r3, r0, r5)
            goto L2fa
        L2c8:
            r5 = r5[r4]
            a2.d r6 = r5.f163f
            if (r6 == 0) goto L2e7
            b2.f r0 = b2.p.h(r5)
            if (r0 == 0) goto L2fd
            a2.e r5 = r11.f2301b
            a2.d[] r5 = r5.P
            r4 = r5[r4]
            int r4 = r4.e()
            int r4 = -r4
            b2.p.b(r1, r0, r4)
            r0 = -1
            r11.c(r3, r1, r0, r2)
            goto L2fd
        L2e7:
            boolean r5 = r0 instanceof a2.j
            if (r5 != 0) goto L2fd
            a2.e r5 = r0.S
            if (r5 == 0) goto L2fd
            b2.k r5 = r5.f173d
            b2.f r5 = r5.f2307h
            int r0 = r0.p()
            b2.p.b(r3, r5, r0)
        L2fa:
            r11.c(r1, r3, r4, r2)
        L2fd:
            return
    }

    @Override // b2.p
    public final void e() {
            r2 = this;
            b2.f r0 = r2.f2307h
            boolean r1 = r0.f2276j
            if (r1 == 0) goto Lc
            a2.e r1 = r2.f2301b
            int r0 = r0.f2273g
            r1.X = r0
        Lc:
            return
    }

    @Override // b2.p
    public final void f() {
            r1 = this;
            r0 = 0
            r1.f2302c = r0
            b2.f r0 = r1.f2307h
            r0.c()
            b2.f r0 = r1.f2308i
            r0.c()
            b2.g r0 = r1.f2304e
            r0.c()
            r0 = 0
            r1.f2306g = r0
            return
    }

    @Override // b2.p
    public final boolean k() {
            r3 = this;
            int r0 = r3.f2303d
            r1 = 3
            r2 = 1
            if (r0 != r1) goto Lf
            a2.e r0 = r3.f2301b
            int r0 = r0.f198q
            if (r0 != 0) goto Ld
            return r2
        Ld:
            r0 = 0
            return r0
        Lf:
            return r2
    }

    public final void n() {
            r2 = this;
            r0 = 0
            r2.f2306g = r0
            b2.f r1 = r2.f2307h
            r1.c()
            r1.f2276j = r0
            b2.f r1 = r2.f2308i
            r1.c()
            r1.f2276j = r0
            b2.g r1 = r2.f2304e
            r1.f2276j = r0
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HorizontalRun "
            r0.<init>(r1)
            a2.e r1 = r2.f2301b
            java.lang.String r1 = r1.f180g0
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
