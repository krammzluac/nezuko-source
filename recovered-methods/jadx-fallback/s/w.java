package s;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s.q f8289a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s.q f8290b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f8291c = 0.0f;

    static {
            s.q r0 = new s.q
            r1 = 0
            r0.<init>(r1)
            s.w.f8289a = r0
            s.q r0 = new s.q
            r1 = 1
            r0.<init>(r1)
            s.w.f8290b = r0
            r0 = 4593671619917905920(0x3fc0000000000000, double:0.125)
            float r0 = (float) r0
            r1 = 18
            float r1 = (float) r1
            float r0 = r0 / r1
            s.w.f8291c = r0
            return
    }

    public static final java.lang.Object a(b1.c0 r20, long r21, int r23, s.t r24, c7.e r25) {
            r0 = r20
            r1 = r21
            r3 = r25
            boolean r4 = r3 instanceof s.r
            if (r4 == 0) goto L19
            r4 = r3
            s.r r4 = (s.r) r4
            int r5 = r4.C
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L19
            int r5 = r5 - r6
            r4.C = r5
            goto L1e
        L19:
            s.r r4 = new s.r
            r4.<init>(r3)
        L1e:
            java.lang.Object r3 = r4.B
            d7.a r5 = d7.a.f4017s
            int r6 = r4.C
            r7 = 2
            r8 = 1
            r10 = 0
            if (r6 == 0) goto L7a
            if (r6 == r8) goto L56
            if (r6 != r7) goto L4e
            float r0 = r4.A
            float r1 = r4.z
            float r2 = r4.f8221y
            int r6 = r4.f8220x
            b1.q r11 = r4.f8219w
            j7.r r12 = r4.f8218v
            b1.c0 r13 = r4.f8217u
            s.s0 r14 = r4.f8216t
            i7.e r15 = r4.f8215s
            w4.c6.w(r3)
            r3 = r1
            r1 = r15
            r8 = 2
            r18 = r2
            r2 = r0
            r0 = r13
            r13 = r6
            r6 = r18
            goto L1d2
        L4e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L56:
            float r0 = r4.A
            float r1 = r4.z
            float r2 = r4.f8221y
            int r6 = r4.f8220x
            j7.r r11 = r4.f8218v
            b1.c0 r12 = r4.f8217u
            s.s0 r13 = r4.f8216t
            i7.e r14 = r4.f8215s
            w4.c6.w(r3)
            r18 = r2
            r2 = r0
            r0 = r12
            r12 = r11
            r11 = r18
            r19 = r4
            r4 = r1
            r1 = r14
            r14 = r13
            r13 = r6
            r6 = r5
            r5 = r19
            goto Ld9
        L7a:
            w4.c6.w(r3)
            s.q r3 = s.w.f8289a
            b1.d0 r6 = r0.f2159x
            b1.i r6 = r6.f2166v
            boolean r6 = c(r6, r1)
            if (r6 == 0) goto L8b
            goto L219
        L8b:
            b1.d0 r6 = r0.f2159x
            androidx.compose.ui.platform.h2 r6 = r6.f2164t
            java.lang.String r11 = "$this$pointerSlop"
            v4.d.m(r6, r11)
            r11 = r23
            boolean r11 = i8.d.x(r11, r7)
            float r6 = r6.a()
            if (r11 == 0) goto La4
            float r11 = s.w.f8291c
            float r6 = r6 * r11
        La4:
            j7.r r11 = new j7.r
            r11.<init>()
            r11.f5714s = r1
            r1 = r24
            r13 = r3
            r2 = 0
            r3 = 0
            r12 = 1
        Lb1:
            r4.f8215s = r1
            r4.f8216t = r13
            r4.f8217u = r0
            r4.f8218v = r11
            r4.f8219w = r10
            r4.f8220x = r12
            r4.f8221y = r6
            r4.z = r3
            r4.A = r2
            r4.C = r8
            b1.j r14 = b1.j.f2202t
            java.lang.Object r14 = r0.a(r14, r4)
            if (r14 != r5) goto Lce
            return r5
        Lce:
            r18 = r4
            r4 = r3
            r3 = r14
            r14 = r13
            r13 = r12
            r12 = r11
            r11 = r6
            r6 = r5
            r5 = r18
        Ld9:
            b1.i r3 = (b1.i) r3
            java.util.List r15 = r3.f2199a
            int r8 = r15.size()
            r16 = 0
            r9 = 0
        Le4:
            if (r9 >= r8) goto L108
            java.lang.Object r17 = r15.get(r9)
            r10 = r17
            b1.q r10 = (b1.q) r10
            r20 = r8
            long r7 = r10.f2214a
            r10 = r0
            r21 = r1
            long r0 = r12.f5714s
            boolean r0 = b1.p.a(r7, r0)
            if (r0 == 0) goto Lfe
            goto L10d
        Lfe:
            int r9 = r9 + 1
            r8 = r20
            r1 = r21
            r0 = r10
            r7 = 2
            r10 = 0
            goto Le4
        L108:
            r10 = r0
            r21 = r1
            r17 = 0
        L10d:
            r0 = r17
            b1.q r0 = (b1.q) r0
            if (r0 != 0) goto L116
        L113:
            r10 = 0
            goto L219
        L116:
            boolean r1 = r0.b()
            if (r1 == 0) goto L11d
            goto L113
        L11d:
            boolean r1 = s4.h.k(r0)
            if (r1 == 0) goto L154
            java.util.List r0 = r3.f2199a
            int r1 = r0.size()
            r3 = 0
        L12a:
            if (r3 >= r1) goto L13b
            java.lang.Object r7 = r0.get(r3)
            r8 = r7
            b1.q r8 = (b1.q) r8
            boolean r8 = r8.f2217d
            if (r8 == 0) goto L138
            goto L13c
        L138:
            int r3 = r3 + 1
            goto L12a
        L13b:
            r7 = 0
        L13c:
            b1.q r7 = (b1.q) r7
            if (r7 != 0) goto L141
            goto L113
        L141:
            long r0 = r7.f2214a
            r12.f5714s = r0
            r1 = r21
            r3 = r4
            r4 = r5
            r5 = r6
            r0 = r10
            r6 = r11
        L14c:
            r11 = r12
            r12 = r13
            r13 = r14
            r7 = 2
            r8 = 1
            r10 = 0
            goto Lb1
        L154:
            r1 = r14
            s.q r1 = (s.q) r1
            int r3 = r1.f8207a
            long r7 = r0.f2216c
            switch(r3) {
                case 0: goto L163;
                default: goto L15e;
            }
        L15e:
            float r3 = r0.c.d(r7)
            goto L167
        L163:
            float r3 = r0.c.c(r7)
        L167:
            int r9 = r1.f8207a
            long r14 = r0.f2219f
            switch(r9) {
                case 0: goto L173;
                default: goto L16e;
            }
        L16e:
            float r16 = r0.c.d(r14)
            goto L177
        L173:
            float r16 = r0.c.c(r14)
        L177:
            float r3 = r3 - r16
            switch(r9) {
                case 0: goto L181;
                default: goto L17c;
            }
        L17c:
            float r7 = r0.c.c(r7)
            goto L185
        L181:
            float r7 = r0.c.d(r7)
        L185:
            switch(r9) {
                case 0: goto L18d;
                default: goto L188;
            }
        L188:
            float r8 = r0.c.c(r14)
            goto L191
        L18d:
            float r8 = r0.c.d(r14)
        L191:
            float r7 = r7 - r8
            float r3 = r3 + r4
            float r2 = r2 + r7
            if (r13 == 0) goto L19b
            float r4 = java.lang.Math.abs(r3)
            goto L1a3
        L19b:
            long r7 = r1.a(r3, r2)
            float r4 = r0.c.b(r7)
        L1a3:
            int r7 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r7 >= 0) goto L1da
            b1.j r4 = b1.j.f2203u
            r14 = r21
            r5.f8215s = r14
            r5.f8216t = r1
            r7 = r10
            r5.f8217u = r7
            r5.f8218v = r12
            r5.f8219w = r0
            r5.f8220x = r13
            r5.f8221y = r11
            r5.z = r3
            r5.A = r2
            r8 = 2
            r5.C = r8
            java.lang.Object r4 = r7.a(r4, r5)
            if (r4 != r6) goto L1c8
            return r6
        L1c8:
            r4 = r5
            r5 = r6
            r6 = r11
            r11 = r0
            r0 = r7
            r18 = r14
            r14 = r1
            r1 = r18
        L1d2:
            boolean r7 = r11.b()
            if (r7 == 0) goto L14c
            goto L113
        L1da:
            r14 = r21
            r7 = r10
            r8 = 2
            if (r13 == 0) goto L1ec
            float r4 = java.lang.Math.signum(r3)
            float r4 = r4 * r11
            float r3 = r3 - r4
            long r2 = r1.a(r3, r2)
            goto L206
        L1ec:
            long r2 = r1.a(r3, r2)
            float r9 = r0.c.c(r2)
            float r9 = r9 / r4
            float r10 = r0.c.d(r2)
            float r10 = r10 / r4
            long r9 = s7.z.f(r9, r10)
            long r9 = r0.c.g(r11, r9)
            long r2 = r0.c.e(r2, r9)
        L206:
            float r2 = r0.c.c(r2)
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r2)
            r14.invoke(r0, r3)
            boolean r2 = r0.b()
            if (r2 == 0) goto L21a
            r10 = r0
        L219:
            return r10
        L21a:
            r4 = r5
            r5 = r6
            r0 = r7
            r6 = r11
            r11 = r12
            r12 = r13
            r2 = 0
            r3 = 0
            r7 = 2
            r8 = 1
            r10 = 0
            r13 = r1
            r1 = r14
            goto Lb1
    }

    public static final java.lang.Object b(b1.c0 r17, long r18, s.s r20, c7.e r21) {
            r0 = r21
            boolean r1 = r0 instanceof s.v
            if (r1 == 0) goto L15
            r1 = r0
            s.v r1 = (s.v) r1
            int r2 = r1.f8276x
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f8276x = r2
            goto L1a
        L15:
            s.v r1 = new s.v
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f8275w
            d7.a r2 = d7.a.f4017s
            int r3 = r1.f8276x
            r4 = 1
            if (r3 == 0) goto L40
            if (r3 != r4) goto L38
            j7.r r3 = r1.f8274v
            b1.c0 r7 = r1.f8273u
            b1.c0 r8 = r1.f8272t
            i7.c r9 = r1.f8271s
            w4.c6.w(r0)
            r16 = r2
            r2 = r1
            r1 = r9
            r9 = r7
            r7 = r16
            goto L7b
        L38:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L40:
            w4.c6.w(r0)
            r0 = r17
            b1.d0 r3 = r0.f2159x
            b1.i r3 = r3.f2166v
            r7 = r18
            boolean r3 = c(r3, r7)
            if (r3 == 0) goto L54
        L51:
            r6 = 0
            goto Lf1
        L54:
            r3 = r2
            r2 = r1
            r1 = r20
        L58:
            j7.r r9 = new j7.r
            r9.<init>()
            r9.f5714s = r7
            r8 = r0
            r7 = r3
            r3 = r9
        L62:
            r2.f8271s = r1
            r2.f8272t = r0
            r2.f8273u = r8
            r2.f8274v = r3
            r2.f8276x = r4
            b1.j r9 = b1.j.f2202t
            java.lang.Object r9 = r8.a(r9, r2)
            if (r9 != r7) goto L75
            return r7
        L75:
            r16 = r8
            r8 = r0
            r0 = r9
            r9 = r16
        L7b:
            b1.i r0 = (b1.i) r0
            java.util.List r10 = r0.f2199a
            int r11 = r10.size()
            r12 = 0
        L84:
            if (r12 >= r11) goto L9b
            java.lang.Object r13 = r10.get(r12)
            r14 = r13
            b1.q r14 = (b1.q) r14
            long r14 = r14.f2214a
            long r5 = r3.f5714s
            boolean r5 = b1.p.a(r14, r5)
            if (r5 == 0) goto L98
            goto L9c
        L98:
            int r12 = r12 + 1
            goto L84
        L9b:
            r13 = 0
        L9c:
            b1.q r13 = (b1.q) r13
            if (r13 != 0) goto La2
            r13 = 0
            goto Lde
        La2:
            boolean r5 = s4.h.k(r13)
            if (r5 == 0) goto Lcb
            java.util.List r0 = r0.f2199a
            int r5 = r0.size()
            r6 = 0
        Laf:
            if (r6 >= r5) goto Lc0
            java.lang.Object r10 = r0.get(r6)
            r11 = r10
            b1.q r11 = (b1.q) r11
            boolean r11 = r11.f2217d
            if (r11 == 0) goto Lbd
            goto Lc1
        Lbd:
            int r6 = r6 + 1
            goto Laf
        Lc0:
            r10 = 0
        Lc1:
            b1.q r10 = (b1.q) r10
            if (r10 != 0) goto Lc6
            goto Lde
        Lc6:
            long r5 = r10.f2214a
            r3.f5714s = r5
            goto L104
        Lcb:
            long r5 = s4.h.W(r13, r4)
            float r0 = r0.c.c(r5)
            r5 = 0
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto Lda
            r0 = 1
            goto Ldb
        Lda:
            r0 = 0
        Ldb:
            r0 = r0 ^ r4
            if (r0 == 0) goto L104
        Lde:
            if (r13 != 0) goto Le2
            goto L51
        Le2:
            boolean r0 = r13.b()
            if (r0 == 0) goto Lea
            goto L51
        Lea:
            boolean r0 = s4.h.k(r13)
            if (r0 == 0) goto Lfa
            r6 = r13
        Lf1:
            if (r6 == 0) goto Lf4
            goto Lf5
        Lf4:
            r4 = 0
        Lf5:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        Lfa:
            r1.invoke(r13)
            long r5 = r13.f2214a
            r3 = r7
            r0 = r8
            r7 = r5
            goto L58
        L104:
            r0 = r8
            r8 = r9
            goto L62
    }

    public static final boolean c(b1.i r6, long r7) {
            java.util.List r6 = r6.f2199a
            int r0 = r6.size()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L1d
            java.lang.Object r3 = r6.get(r2)
            r4 = r3
            b1.q r4 = (b1.q) r4
            long r4 = r4.f2214a
            boolean r4 = b1.p.a(r4, r7)
            if (r4 == 0) goto L1a
            goto L1e
        L1a:
            int r2 = r2 + 1
            goto L8
        L1d:
            r3 = 0
        L1e:
            b1.q r3 = (b1.q) r3
            r6 = 1
            if (r3 == 0) goto L28
            boolean r7 = r3.f2217d
            if (r7 != r6) goto L28
            r1 = 1
        L28:
            r6 = r6 ^ r1
            return r6
    }
}
