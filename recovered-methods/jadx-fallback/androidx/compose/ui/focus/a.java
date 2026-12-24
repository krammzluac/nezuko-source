package androidx.compose.ui.focus;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final boolean A(q0.q r9, q0.q r10, int r11, i7.c r12) {
            q0.p r0 = r9.C
            q0.p r1 = q0.p.f7369t
            if (r0 != r1) goto L11d
            r0 = 16
            q0.q[] r1 = new q0.q[r0]
            n0.n r2 = r9.f6639s
            boolean r3 = r2.B
            if (r3 == 0) goto L111
            d0.h r3 = new d0.h
            n0.n[] r0 = new n0.n[r0]
            r3.<init>()
            r3.f3807s = r0
            r0 = 0
            r3.f3809u = r0
            n0.n r4 = r2.f6643w
            if (r4 != 0) goto L25
            g1.h.b(r3, r2)
        L23:
            r2 = 0
            goto L29
        L25:
            r3.b(r4)
            goto L23
        L29:
            boolean r4 = r3.k()
            r5 = 1
            r6 = 2
            r7 = 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L6e
            int r4 = r3.f3809u
            int r4 = r4 - r5
            java.lang.Object r4 = r3.m(r4)
            n0.n r4 = (n0.n) r4
            int r5 = r4.f6641u
            r5 = r5 & r7
            if (r5 != 0) goto L45
            g1.h.b(r3, r4)
            goto L29
        L45:
            if (r4 == 0) goto L29
            int r5 = r4.f6640t
            r5 = r5 & r7
            if (r5 == 0) goto L6b
            boolean r5 = r4 instanceof q0.q
            if (r5 == 0) goto L29
            q0.q r4 = (q0.q) r4
            int r5 = r2 + 1
            int r7 = r1.length
            if (r7 >= r5) goto L67
            int r7 = r1.length
            int r7 = r7 * 2
            int r6 = java.lang.Math.max(r5, r7)
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r6)
            java.lang.String r6 = "copyOf(this, newSize)"
            v4.d.l(r1, r6)
        L67:
            r1[r2] = r4
            r2 = r5
            goto L29
        L6b:
            n0.n r4 = r4.f6643w
            goto L45
        L6e:
            q0.r r3 = q0.r.f7373a
            java.lang.String r4 = "<this>"
            v4.d.m(r1, r4)
            java.util.Arrays.sort(r1, r0, r2, r3)
            boolean r3 = q0.b.a(r11, r5)
            if (r3 == 0) goto Lab
            o7.e r3 = new o7.e
            int r2 = r2 - r5
            r3.<init>(r0, r2, r5)
            int r2 = r3.f6870t
            if (r2 < 0) goto Ldd
            r3 = 0
            r4 = 0
        L8a:
            if (r3 == 0) goto L9d
            r6 = r1[r4]
            q0.q r6 = (q0.q) r6
            boolean r8 = t(r6)
            if (r8 == 0) goto L9d
            boolean r6 = l(r6, r12)
            if (r6 == 0) goto L9d
            return r5
        L9d:
            r6 = r1[r4]
            boolean r6 = v4.d.c(r6, r10)
            if (r6 == 0) goto La6
            r3 = 1
        La6:
            if (r4 == r2) goto Ldd
            int r4 = r4 + 1
            goto L8a
        Lab:
            boolean r3 = q0.b.a(r11, r6)
            if (r3 == 0) goto L105
            o7.e r3 = new o7.e
            int r2 = r2 - r5
            r3.<init>(r0, r2, r5)
            int r2 = r3.f6870t
            if (r2 < 0) goto Ldd
            r3 = 0
        Lbc:
            if (r3 == 0) goto Lcf
            r4 = r1[r2]
            q0.q r4 = (q0.q) r4
            boolean r6 = t(r4)
            if (r6 == 0) goto Lcf
            boolean r4 = a(r4, r12)
            if (r4 == 0) goto Lcf
            return r5
        Lcf:
            r4 = r1[r2]
            boolean r4 = v4.d.c(r4, r10)
            if (r4 == 0) goto Ld8
            r3 = 1
        Ld8:
            if (r2 == 0) goto Ldd
            int r2 = r2 + (-1)
            goto Lbc
        Ldd:
            boolean r10 = q0.b.a(r11, r5)
            if (r10 != 0) goto L104
            q0.i r10 = r9.n()
            boolean r10 = r10.f7354a
            if (r10 == 0) goto L104
            n0.n r10 = g1.h.n(r9, r7)
            boolean r11 = r10 instanceof q0.q
            if (r11 != 0) goto Lf4
            r10 = 0
        Lf4:
            q0.q r10 = (q0.q) r10
            if (r10 != 0) goto Lf9
            goto L104
        Lf9:
            java.lang.Object r9 = r12.invoke(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            return r9
        L104:
            return r0
        L105:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "This function should only be used for 1-D focus search"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L111:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Check failed."
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L11d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "This function should only be used within a parent that has focus."
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
    }

    public static final boolean B(q0.q r6, q0.q r7, int r8, i7.c r9) {
            d0.h r0 = new d0.h
            r1 = 16
            q0.q[] r2 = new q0.q[r1]
            r0.<init>()
            r0.f3807s = r2
            r2 = 0
            r0.f3809u = r2
            n0.n r6 = r6.f6639s
            boolean r3 = r6.B
            if (r3 == 0) goto Lb4
            d0.h r3 = new d0.h
            n0.n[] r1 = new n0.n[r1]
            r3.<init>()
            r3.f3807s = r1
            r3.f3809u = r2
            n0.n r1 = r6.f6643w
            if (r1 != 0) goto L27
        L23:
            g1.h.b(r3, r6)
            goto L2a
        L27:
            r3.b(r1)
        L2a:
            boolean r6 = r3.k()
            r1 = 1
            if (r6 == 0) goto L56
            int r6 = r3.f3809u
            int r6 = r6 - r1
            java.lang.Object r6 = r3.m(r6)
            n0.n r6 = (n0.n) r6
            int r1 = r6.f6641u
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 != 0) goto L41
            goto L23
        L41:
            if (r6 == 0) goto L2a
            int r1 = r6.f6640t
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L53
            boolean r1 = r6 instanceof q0.q
            if (r1 == 0) goto L2a
            q0.q r6 = (q0.q) r6
            r0.b(r6)
            goto L2a
        L53:
            n0.n r6 = r6.f6643w
            goto L41
        L56:
            boolean r6 = r0.k()
            if (r6 == 0) goto Lb3
            r0.d r6 = j(r7)
            q0.q r6 = g(r0, r6, r8)
            if (r6 != 0) goto L67
            return r2
        L67:
            q0.i r3 = r6.n()
            boolean r3 = r3.f7354a
            if (r3 == 0) goto L7a
            java.lang.Object r6 = r9.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            return r6
        L7a:
            q0.i r3 = r6.n()
            q0.f r3 = r3.f7363j
            q0.b r4 = new q0.b
            r4.<init>(r8)
            java.lang.Object r3 = r3.invoke(r4)
            r4 = r3
            q0.l r4 = (q0.l) r4
            q0.l r5 = q0.l.f7365b
            boolean r4 = v4.d.c(r4, r5)
            if (r4 != 0) goto L95
            goto L96
        L95:
            r3 = 0
        L96:
            q0.l r3 = (q0.l) r3
            if (r3 == 0) goto La8
            q0.l r6 = q0.l.f7366c
            boolean r6 = v4.d.c(r3, r6)
            if (r6 == 0) goto La3
            goto La7
        La3:
            boolean r2 = r3.a(r9)
        La7:
            return r2
        La8:
            boolean r3 = n(r6, r7, r8, r9)
            if (r3 == 0) goto Laf
            return r1
        Laf:
            r0.l(r6)
            goto L56
        Lb3:
            return r2
        Lb4:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Check failed."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
    }

    public static final java.lang.Boolean C(q0.q r6, int r7, p.d0 r8) {
            q0.p r0 = r6.C
            int r0 = r0.ordinal()
            if (r0 == 0) goto Lc4
            r1 = 3
            r2 = 2
            r3 = 1
            if (r0 == r3) goto L29
            if (r0 == r2) goto Lc4
            if (r0 != r1) goto L23
            q0.i r7 = r6.n()
            boolean r7 = r7.f7354a
            if (r7 == 0) goto L20
            java.lang.Object r6 = r8.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            goto L22
        L20:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
        L22:
            return r6
        L23:
            androidx.fragment.app.q r6 = new androidx.fragment.app.q
            r6.<init>()
            throw r6
        L29:
            q0.q r0 = o(r6)
            java.lang.String r4 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto Lba
            q0.p r5 = r0.C
            int r5 = r5.ordinal()
            if (r5 == 0) goto L9b
            if (r5 == r3) goto L4f
            if (r5 == r2) goto L9b
            if (r5 == r1) goto L45
            androidx.fragment.app.q r6 = new androidx.fragment.app.q
            r6.<init>()
            throw r6
        L45:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = r4.toString()
            r6.<init>(r7)
            throw r6
        L4f:
            java.lang.Boolean r1 = C(r0, r7, r8)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r2 = v4.d.c(r1, r2)
            if (r2 != 0) goto L5c
            return r1
        L5c:
            q0.i r1 = r0.n()
            q0.f r1 = r1.f7364k
            q0.b r2 = new q0.b
            r2.<init>(r7)
            java.lang.Object r1 = r1.invoke(r2)
            r2 = r1
            q0.l r2 = (q0.l) r2
            q0.l r3 = q0.l.f7365b
            boolean r2 = v4.d.c(r2, r3)
            r3 = 0
            if (r2 != 0) goto L78
            goto L79
        L78:
            r1 = r3
        L79:
            q0.l r1 = (q0.l) r1
            if (r1 == 0) goto L8f
            q0.l r6 = q0.l.f7366c
            boolean r6 = v4.d.c(r1, r6)
            if (r6 == 0) goto L86
            goto L8e
        L86:
            boolean r6 = r1.a(r8)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r6)
        L8e:
            return r3
        L8f:
            q0.p r1 = r0.C
            q0.p r2 = q0.p.f7369t
            if (r1 != r2) goto Lae
            q0.q r0 = f(r0)
            if (r0 == 0) goto La4
        L9b:
            boolean r6 = n(r6, r0, r7, r8)
        L9f:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        La4:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = r4.toString()
            r6.<init>(r7)
            throw r6
        Lae:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Check failed."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        Lba:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = r4.toString()
            r6.<init>(r7)
            throw r6
        Lc4:
            boolean r6 = h(r6, r7, r8)
            goto L9f
    }

    public static final boolean a(q0.q r7, i7.c r8) {
            q0.p r0 = r7.C
            int r0 = r0.ordinal()
            if (r0 == 0) goto L8a
            r1 = 0
            r2 = 3
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L34
            if (r0 == r3) goto L8a
            if (r0 != r2) goto L2e
            boolean r0 = v(r7, r8)
            if (r0 != 0) goto L2c
            q0.i r0 = r7.n()
            boolean r0 = r0.f7354a
            if (r0 == 0) goto L8e
            java.lang.Object r7 = r8.invoke(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L8e
        L2c:
            r1 = 1
            goto L8e
        L2e:
            androidx.fragment.app.q r7 = new androidx.fragment.app.q
            r7.<init>()
            throw r7
        L34:
            q0.q r0 = o(r7)
            java.lang.String r5 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto L80
            q0.p r6 = r0.C
            int r6 = r6.ordinal()
            if (r6 == 0) goto L7b
            if (r6 == r4) goto L5a
            if (r6 == r3) goto L7b
            if (r6 == r2) goto L50
            androidx.fragment.app.q r7 = new androidx.fragment.app.q
            r7.<init>()
            throw r7
        L50:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = r5.toString()
            r7.<init>(r8)
            throw r7
        L5a:
            boolean r2 = a(r0, r8)
            if (r2 != 0) goto L2c
            boolean r7 = m(r7, r0, r3, r8)
            if (r7 != 0) goto L2c
            q0.i r7 = r0.n()
            boolean r7 = r7.f7354a
            if (r7 == 0) goto L8e
            java.lang.Object r7 = r8.invoke(r0)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L8e
            goto L2c
        L7b:
            boolean r1 = m(r7, r0, r3, r8)
            goto L8e
        L80:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = r5.toString()
            r7.<init>(r8)
            throw r7
        L8a:
            boolean r1 = v(r7, r8)
        L8e:
            return r1
    }

    public static final boolean b(r0.d r16, r0.d r17, r0.d r18, int r19) {
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            boolean r4 = c(r3, r2, r0)
            if (r4 != 0) goto Lc0
            boolean r4 = c(r3, r1, r0)
            if (r4 != 0) goto L16
            goto Lc0
        L16:
            r4 = 3
            boolean r6 = q0.b.a(r3, r4)
            java.lang.String r8 = "This function should only be used for 2-D focus search"
            r9 = 6
            r10 = 5
            r11 = 4
            float r12 = r2.f7790b
            float r13 = r2.f7792d
            float r14 = r2.f7789a
            float r2 = r2.f7791c
            float r15 = r0.f7792d
            float r5 = r0.f7790b
            float r7 = r0.f7791c
            float r0 = r0.f7789a
            if (r6 == 0) goto L37
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 < 0) goto Lbe
            goto L57
        L37:
            boolean r6 = q0.b.a(r3, r11)
            if (r6 == 0) goto L42
            int r6 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            if (r6 > 0) goto Lbe
            goto L57
        L42:
            boolean r6 = q0.b.a(r3, r10)
            if (r6 == 0) goto L4d
            int r6 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r6 < 0) goto Lbe
            goto L57
        L4d:
            boolean r6 = q0.b.a(r3, r9)
            if (r6 == 0) goto Ld6
            int r6 = (r15 > r12 ? 1 : (r15 == r12 ? 0 : -1))
            if (r6 > 0) goto Lbe
        L57:
            boolean r6 = q0.b.a(r3, r4)
            if (r6 != 0) goto Lbe
            boolean r6 = q0.b.a(r3, r11)
            if (r6 == 0) goto L64
            goto Lbe
        L64:
            boolean r6 = q0.b.a(r3, r4)
            if (r6 == 0) goto L6f
            float r1 = r1.f7791c
            float r1 = r0 - r1
            goto L8d
        L6f:
            boolean r6 = q0.b.a(r3, r11)
            if (r6 == 0) goto L79
            float r1 = r1.f7789a
            float r1 = r1 - r7
            goto L8d
        L79:
            boolean r6 = q0.b.a(r3, r10)
            if (r6 == 0) goto L84
            float r1 = r1.f7792d
            float r1 = r5 - r1
            goto L8d
        L84:
            boolean r6 = q0.b.a(r3, r9)
            if (r6 == 0) goto Lcc
            float r1 = r1.f7790b
            float r1 = r1 - r15
        L8d:
            r6 = 0
            float r1 = java.lang.Math.max(r6, r1)
            boolean r4 = q0.b.a(r3, r4)
            if (r4 == 0) goto L9a
            float r0 = r0 - r14
            goto Lb4
        L9a:
            boolean r0 = q0.b.a(r3, r11)
            if (r0 == 0) goto La3
            float r0 = r2 - r7
            goto Lb4
        La3:
            boolean r0 = q0.b.a(r3, r10)
            if (r0 == 0) goto Lac
            float r0 = r5 - r12
            goto Lb4
        Lac:
            boolean r0 = q0.b.a(r3, r9)
            if (r0 == 0) goto Lc2
            float r0 = r13 - r15
        Lb4:
            r2 = 1065353216(0x3f800000, float:1.0)
            float r0 = java.lang.Math.max(r2, r0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto Lc0
        Lbe:
            r5 = 1
            goto Le0
        Lc0:
            r5 = 0
            goto Le0
        Lc2:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r8.toString()
            r0.<init>(r1)
            throw r0
        Lcc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r8.toString()
            r0.<init>(r1)
            throw r0
        Ld6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r8.toString()
            r0.<init>(r1)
            throw r0
        Le0:
            return r5
    }

    public static final boolean c(int r3, r0.d r4, r0.d r5) {
            r0 = 3
            boolean r0 = q0.b.a(r3, r0)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto La
            goto L11
        La:
            r0 = 4
            boolean r0 = q0.b.a(r3, r0)
            if (r0 == 0) goto L23
        L11:
            float r3 = r4.f7792d
            float r0 = r5.f7790b
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto L43
            float r3 = r4.f7790b
            float r4 = r5.f7792d
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L43
        L21:
            r1 = 1
            goto L43
        L23:
            r0 = 5
            boolean r0 = q0.b.a(r3, r0)
            if (r0 == 0) goto L2b
            goto L32
        L2b:
            r0 = 6
            boolean r3 = q0.b.a(r3, r0)
            if (r3 == 0) goto L44
        L32:
            float r3 = r4.f7791c
            float r0 = r5.f7789a
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto L43
            float r3 = r4.f7789a
            float r4 = r5.f7791c
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L43
            goto L21
        L43:
            return r1
        L44:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public static final boolean d(q0.q r4, boolean r5, boolean r6) {
            java.lang.String r0 = "<this>"
            v4.d.m(r4, r0)
            q0.p r0 = r4.C
            int r0 = r0.ordinal()
            q0.p r1 = q0.p.f7371v
            r2 = 1
            if (r0 == 0) goto L41
            if (r0 == r2) goto L2a
            r3 = 2
            if (r0 == r3) goto L20
            r4 = 3
            if (r0 != r4) goto L1a
        L18:
            r5 = 1
            goto L46
        L1a:
            androidx.fragment.app.q r4 = new androidx.fragment.app.q
            r4.<init>()
            throw r4
        L20:
            if (r5 == 0) goto L46
            r4.C = r1
            if (r6 == 0) goto L46
            x(r4)
            goto L46
        L2a:
            q0.q r0 = o(r4)
            if (r0 == 0) goto L39
            boolean r5 = d(r0, r5, r6)
            if (r5 == 0) goto L37
            goto L39
        L37:
            r5 = 0
            goto L46
        L39:
            r4.C = r1
            if (r6 == 0) goto L18
        L3d:
            x(r4)
            goto L18
        L41:
            r4.C = r1
            if (r6 == 0) goto L18
            goto L3d
        L46:
            return r5
    }

    public static final void e(g1.n r6, d0.h r7) {
            n0.n r6 = (n0.n) r6
            n0.n r6 = r6.f6639s
            boolean r0 = r6.B
            if (r0 == 0) goto L9a
            d0.h r0 = new d0.h
            r1 = 16
            n0.n[] r1 = new n0.n[r1]
            r0.<init>()
            r0.f3807s = r1
            r1 = 0
            r0.f3809u = r1
            n0.n r2 = r6.f6643w
            if (r2 != 0) goto L1e
        L1a:
            g1.h.b(r0, r6)
            goto L21
        L1e:
            r0.b(r2)
        L21:
            boolean r6 = r0.k()
            if (r6 == 0) goto L99
            int r6 = r0.f3809u
            int r6 = r6 + (-1)
            java.lang.Object r6 = r0.m(r6)
            n0.n r6 = (n0.n) r6
            int r2 = r6.f6641u
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L1a
            r2 = r6
        L38:
            if (r2 == 0) goto L1a
            int r3 = r2.f6640t
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L96
            boolean r3 = r2 instanceof q0.q
            if (r3 == 0) goto L96
            r3 = r2
            q0.q r3 = (q0.q) r3
            boolean r4 = r3.B
            if (r4 != 0) goto L4c
            goto L21
        L4c:
            q0.i r4 = r3.n()
            boolean r4 = r4.f7354a
            if (r4 == 0) goto L58
            r7.b(r3)
            goto L21
        L58:
            q0.i r3 = r3.n()
            q0.f r3 = r3.f7363j
            q0.b r4 = new q0.b
            r5 = 7
            r4.<init>(r5)
            java.lang.Object r3 = r3.invoke(r4)
            r4 = r3
            q0.l r4 = (q0.l) r4
            q0.l r5 = q0.l.f7365b
            boolean r4 = v4.d.c(r4, r5)
            if (r4 != 0) goto L74
            goto L75
        L74:
            r3 = 0
        L75:
            q0.l r3 = (q0.l) r3
            if (r3 == 0) goto L96
            q0.l r6 = q0.l.f7366c
            boolean r6 = v4.d.c(r3, r6)
            if (r6 != 0) goto L21
            d0.h r6 = r3.f7367a
            int r2 = r6.f3809u
            if (r2 <= 0) goto L21
            java.lang.Object[] r6 = r6.f3807s
            r3 = 0
        L8a:
            r4 = r6[r3]
            q0.m r4 = (q0.m) r4
            e(r4, r7)
            int r3 = r3 + 1
            if (r3 < r2) goto L8a
            goto L21
        L96:
            n0.n r2 = r2.f6643w
            goto L38
        L99:
            return
        L9a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Check failed."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
    }

    public static final q0.q f(q0.q r4) {
            java.lang.String r0 = "<this>"
            v4.d.m(r4, r0)
            q0.p r0 = r4.C
            int r0 = r0.ordinal()
            if (r0 == 0) goto L78
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L1e
            r2 = 2
            if (r0 == r2) goto L78
            r4 = 3
            if (r0 != r4) goto L18
            return r1
        L18:
            androidx.fragment.app.q r4 = new androidx.fragment.app.q
            r4.<init>()
            throw r4
        L1e:
            n0.n r4 = r4.f6639s
            boolean r0 = r4.B
            if (r0 == 0) goto L6c
            d0.h r0 = new d0.h
            r3 = 16
            n0.n[] r3 = new n0.n[r3]
            r0.<init>()
            r0.f3807s = r3
            r3 = 0
            r0.f3809u = r3
            n0.n r3 = r4.f6643w
            if (r3 != 0) goto L3a
        L36:
            g1.h.b(r0, r4)
            goto L3d
        L3a:
            r0.b(r3)
        L3d:
            boolean r4 = r0.k()
            if (r4 == 0) goto L6b
            int r4 = r0.f3809u
            int r4 = r4 - r2
            java.lang.Object r4 = r0.m(r4)
            n0.n r4 = (n0.n) r4
            int r3 = r4.f6641u
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L53
            goto L36
        L53:
            if (r4 == 0) goto L3d
            int r3 = r4.f6640t
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L68
            boolean r3 = r4 instanceof q0.q
            if (r3 == 0) goto L3d
            q0.q r4 = (q0.q) r4
            q0.q r4 = f(r4)
            if (r4 == 0) goto L3d
            return r4
        L68:
            n0.n r4 = r4.f6643w
            goto L53
        L6b:
            return r1
        L6c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L78:
            return r4
    }

    public static final q0.q g(d0.h r11, r0.d r12, int r13) {
            r0 = 3
            boolean r0 = q0.b.a(r13, r0)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L14
            float r0 = r12.c()
            float r2 = (float) r2
            float r0 = r0 + r2
        Lf:
            r0.d r0 = r12.e(r0, r1)
            goto L44
        L14:
            r0 = 4
            boolean r0 = q0.b.a(r13, r0)
            if (r0 == 0) goto L23
            float r0 = r12.c()
            float r2 = (float) r2
            float r0 = r0 + r2
            float r0 = -r0
            goto Lf
        L23:
            r0 = 5
            boolean r0 = q0.b.a(r13, r0)
            if (r0 == 0) goto L35
            float r0 = r12.b()
            float r2 = (float) r2
            float r0 = r0 + r2
        L30:
            r0.d r0 = r12.e(r1, r0)
            goto L44
        L35:
            r0 = 6
            boolean r0 = q0.b.a(r13, r0)
            if (r0 == 0) goto L89
            float r0 = r12.b()
            float r2 = (float) r2
            float r0 = r0 + r2
            float r0 = -r0
            goto L30
        L44:
            int r1 = r11.f3809u
            r2 = 0
            if (r1 <= 0) goto L88
            java.lang.Object[] r11 = r11.f3807s
            r3 = 0
        L4c:
            r4 = r11[r3]
            q0.q r4 = (q0.q) r4
            boolean r5 = t(r4)
            if (r5 == 0) goto L84
            r0.d r5 = j(r4)
            boolean r6 = r(r13, r5, r12)
            if (r6 != 0) goto L61
            goto L84
        L61:
            boolean r6 = r(r13, r0, r12)
            if (r6 != 0) goto L68
            goto L82
        L68:
            boolean r6 = b(r12, r5, r0, r13)
            if (r6 == 0) goto L6f
            goto L82
        L6f:
            boolean r6 = b(r12, r0, r5, r13)
            if (r6 == 0) goto L76
            goto L84
        L76:
            long r6 = s(r13, r12, r5)
            long r8 = s(r13, r12, r0)
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 >= 0) goto L84
        L82:
            r2 = r4
            r0 = r5
        L84:
            int r3 = r3 + 1
            if (r3 < r1) goto L4c
        L88:
            return r2
        L89:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "This function should only be used for 2-D focus search"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    public static final boolean h(q0.q r5, int r6, i7.c r7) {
            java.lang.String r0 = "$this$findChildCorrespondingToFocusEnter"
            v4.d.m(r5, r0)
            q0.i r0 = r5.n()
            q0.f r0 = r0.f7363j
            q0.b r1 = new q0.b
            r1.<init>(r6)
            java.lang.Object r0 = r0.invoke(r1)
            r1 = r0
            q0.l r1 = (q0.l) r1
            q0.l r2 = q0.l.f7365b
            boolean r1 = v4.d.c(r1, r2)
            r2 = 0
            if (r1 != 0) goto L21
            goto L22
        L21:
            r0 = r2
        L22:
            q0.l r0 = (q0.l) r0
            r1 = 0
            if (r0 == 0) goto L35
            q0.l r5 = q0.l.f7366c
            boolean r5 = v4.d.c(r0, r5)
            if (r5 == 0) goto L30
            goto L34
        L30:
            boolean r1 = r0.a(r7)
        L34:
            return r1
        L35:
            d0.h r0 = new d0.h
            r3 = 16
            q0.q[] r3 = new q0.q[r3]
            r0.<init>()
            r0.f3807s = r3
            r0.f3809u = r1
            e(r5, r0)
            int r3 = r0.f3809u
            r4 = 1
            if (r3 > r4) goto L64
            boolean r5 = r0.j()
            if (r5 == 0) goto L51
            goto L55
        L51:
            java.lang.Object[] r5 = r0.f3807s
            r2 = r5[r1]
        L55:
            q0.q r2 = (q0.q) r2
            if (r2 == 0) goto L63
            java.lang.Object r5 = r7.invoke(r2)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r1 = r5.booleanValue()
        L63:
            return r1
        L64:
            r2 = 7
            boolean r2 = q0.b.a(r6, r2)
            r3 = 4
            if (r2 == 0) goto L6d
            r6 = 4
        L6d:
            boolean r2 = q0.b.a(r6, r3)
            if (r2 == 0) goto L74
            goto L7b
        L74:
            r2 = 6
            boolean r2 = q0.b.a(r6, r2)
            if (r2 == 0) goto L89
        L7b:
            r0.d r5 = j(r5)
            r0.d r2 = new r0.d
            float r3 = r5.f7790b
            float r5 = r5.f7789a
            r2.<init>(r5, r3, r5, r3)
            goto La5
        L89:
            r2 = 3
            boolean r2 = q0.b.a(r6, r2)
            if (r2 == 0) goto L91
            goto L98
        L91:
            r2 = 5
            boolean r2 = q0.b.a(r6, r2)
            if (r2 == 0) goto Lb6
        L98:
            r0.d r5 = j(r5)
            r0.d r2 = new r0.d
            float r3 = r5.f7792d
            float r5 = r5.f7791c
            r2.<init>(r5, r3, r5, r3)
        La5:
            q0.q r5 = g(r0, r2, r6)
            if (r5 == 0) goto Lb5
            java.lang.Object r5 = r7.invoke(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r1 = r5.booleanValue()
        Lb5:
            return r1
        Lb6:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "This function should only be used for 2-D focus search"
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }

    public static final n0.o i(n0.o r1, i7.c r2) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            androidx.compose.ui.focus.FocusPropertiesElement r0 = new androidx.compose.ui.focus.FocusPropertiesElement
            r0.<init>(r2)
            n0.o r1 = r1.c(r0)
            return r1
    }

    public static final r0.d j(q0.q r2) {
            java.lang.String r0 = "<this>"
            v4.d.m(r2, r0)
            g1.c1 r2 = r2.f6645y
            if (r2 == 0) goto L16
            e1.l r0 = androidx.compose.ui.layout.a.e(r2)
            r1 = 0
            g1.c1 r0 = (g1.c1) r0
            r0.d r2 = r0.w(r2, r1)
            if (r2 != 0) goto L18
        L16:
            r0.d r2 = r0.d.f7788e
        L18:
            return r2
    }

    public static final n0.o k(n0.o r1, q0.l r2) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            java.lang.String r0 = "focusRequester"
            v4.d.m(r2, r0)
            androidx.compose.ui.focus.FocusRequesterElement r0 = new androidx.compose.ui.focus.FocusRequesterElement
            r0.<init>(r2)
            n0.o r1 = r1.c(r0)
            return r1
    }

    public static final boolean l(q0.q r3, i7.c r4) {
            q0.p r0 = r3.C
            int r0 = r0.ordinal()
            if (r0 == 0) goto L24
            r1 = 1
            if (r0 == r1) goto L2f
            r1 = 2
            if (r0 == r1) goto L24
            r1 = 3
            if (r0 != r1) goto L29
            q0.i r0 = r3.n()
            boolean r0 = r0.f7354a
            if (r0 == 0) goto L24
            java.lang.Object r3 = r4.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r1 = r3.booleanValue()
            goto L50
        L24:
            boolean r1 = w(r3, r4)
            goto L50
        L29:
            androidx.fragment.app.q r3 = new androidx.fragment.app.q
            r3.<init>()
            throw r3
        L2f:
            q0.q r0 = o(r3)
            if (r0 == 0) goto L44
            boolean r2 = l(r0, r4)
            if (r2 != 0) goto L50
            boolean r3 = m(r3, r0, r1, r4)
            if (r3 == 0) goto L42
            goto L50
        L42:
            r1 = 0
            goto L50
        L44:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "ActiveParent must have a focusedChild"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L50:
            return r1
    }

    public static final boolean m(q0.q r0, q0.q r1, int r2, i7.c r3) {
            boolean r1 = A(r0, r1, r2, r3)
            if (r1 == 0) goto L8
            r0 = 1
            return r0
        L8:
            f1.i r1 = e1.f.f4099a
            java.lang.Object r0 = r0.g(r1)
            a2.a.v(r0)
            r0 = 0
            return r0
    }

    public static final boolean n(q0.q r0, q0.q r1, int r2, i7.c r3) {
            boolean r1 = B(r0, r1, r2, r3)
            if (r1 == 0) goto L8
            r0 = 1
            return r0
        L8:
            f1.i r1 = e1.f.f4099a
            java.lang.Object r0 = r0.g(r1)
            a2.a.v(r0)
            r0 = 0
            return r0
    }

    public static final q0.q o(q0.q r4) {
            java.lang.String r0 = "<this>"
            v4.d.m(r4, r0)
            n0.n r4 = r4.f6639s
            boolean r0 = r4.B
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            if (r0 == 0) goto L60
            d0.h r0 = new d0.h
            r2 = 16
            n0.n[] r2 = new n0.n[r2]
            r0.<init>()
            r0.f3807s = r2
            r2 = 0
            r0.f3809u = r2
            n0.n r2 = r4.f6643w
            if (r2 != 0) goto L25
        L21:
            g1.h.b(r0, r4)
            goto L28
        L25:
            r0.b(r2)
        L28:
            boolean r4 = r0.k()
            if (r4 == 0) goto L5f
            int r4 = r0.f3809u
            r2 = 1
            int r4 = r4 - r2
            java.lang.Object r4 = r0.m(r4)
            n0.n r4 = (n0.n) r4
            int r3 = r4.f6641u
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L3f
            goto L21
        L3f:
            if (r4 == 0) goto L28
            int r3 = r4.f6640t
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L5c
            boolean r3 = r4 instanceof q0.q
            if (r3 == 0) goto L28
            q0.q r4 = (q0.q) r4
            q0.p r3 = r4.C
            int r3 = r3.ordinal()
            if (r3 == 0) goto L5b
            if (r3 == r2) goto L5b
            r2 = 2
            if (r3 == r2) goto L5b
            goto L28
        L5b:
            return r4
        L5c:
            n0.n r4 = r4.f6643w
            goto L3f
        L5f:
            return r1
        L60:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
    }

    public static final q0.p p(q0.c r3) {
            java.lang.String r0 = "<this>"
            v4.d.m(r3, r0)
            n0.n r3 = (n0.n) r3
            n0.n r3 = r3.f6639s
            boolean r0 = r3.B
            if (r0 == 0) goto L60
            d0.h r0 = new d0.h
            r1 = 16
            n0.n[] r1 = new n0.n[r1]
            r0.<init>()
            r0.f3807s = r1
            r1 = 0
            r0.f3809u = r1
            n0.n r1 = r3.f6643w
            if (r1 != 0) goto L23
        L1f:
            g1.h.b(r0, r3)
            goto L26
        L23:
            r0.b(r1)
        L26:
            boolean r3 = r0.k()
            if (r3 == 0) goto L5d
            int r3 = r0.f3809u
            r1 = 1
            int r3 = r3 - r1
            java.lang.Object r3 = r0.m(r3)
            n0.n r3 = (n0.n) r3
            int r2 = r3.f6641u
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 != 0) goto L3d
            goto L1f
        L3d:
            if (r3 == 0) goto L26
            int r2 = r3.f6640t
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L5a
            boolean r2 = r3 instanceof q0.q
            if (r2 == 0) goto L26
            q0.q r3 = (q0.q) r3
            q0.p r3 = r3.C
            int r2 = r3.ordinal()
            if (r2 == 0) goto L59
            if (r2 == r1) goto L59
            r1 = 2
            if (r2 == r1) goto L59
            goto L26
        L59:
            return r3
        L5a:
            n0.n r3 = r3.f6643w
            goto L3d
        L5d:
            q0.p r3 = q0.p.f7371v
            return r3
        L60:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            throw r3
    }

    public static final void q(q0.q r2) {
            r.j0 r0 = new r.j0
            r1 = 6
            r0.<init>(r1, r2)
            g1.h.o(r2, r0)
            q0.p r0 = r2.C
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == r1) goto L16
            r1 = 3
            if (r0 == r1) goto L16
            goto L1a
        L16:
            q0.p r0 = q0.p.f7368s
            r2.C = r0
        L1a:
            return
    }

    public static final boolean r(int r7, r0.d r8, r0.d r9) {
            r0 = 3
            boolean r0 = q0.b.a(r7, r0)
            float r1 = r8.f7789a
            float r2 = r8.f7791c
            float r3 = r9.f7789a
            float r4 = r9.f7791c
            r5 = 0
            r6 = 1
            if (r0 == 0) goto L1f
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 > 0) goto L19
            int r7 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r7 < 0) goto L63
        L19:
            int r7 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r7 <= 0) goto L63
        L1d:
            r5 = 1
            goto L63
        L1f:
            r0 = 4
            boolean r0 = q0.b.a(r7, r0)
            if (r0 == 0) goto L33
            int r7 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r7 < 0) goto L2e
            int r7 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r7 > 0) goto L63
        L2e:
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 >= 0) goto L63
            goto L1d
        L33:
            r0 = 5
            boolean r0 = q0.b.a(r7, r0)
            float r1 = r8.f7790b
            float r8 = r8.f7792d
            float r2 = r9.f7790b
            float r9 = r9.f7792d
            if (r0 == 0) goto L4f
            int r7 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r7 > 0) goto L4a
            int r7 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r7 < 0) goto L63
        L4a:
            int r7 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r7 <= 0) goto L63
            goto L1d
        L4f:
            r0 = 6
            boolean r7 = q0.b.a(r7, r0)
            if (r7 == 0) goto L64
            int r7 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r7 < 0) goto L5e
            int r7 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r7 > 0) goto L63
        L5e:
            int r7 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r7 >= 0) goto L63
            goto L1d
        L63:
            return r5
        L64:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "This function should only be used for 2-D focus search"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }

    public static final long s(int r12, r0.d r13, r0.d r14) {
            r0 = 3
            boolean r1 = q0.b.a(r12, r0)
            float r2 = r13.f7790b
            float r3 = r13.f7789a
            float r4 = r14.f7790b
            float r5 = r14.f7789a
            java.lang.String r6 = "This function should only be used for 2-D focus search"
            r7 = 6
            r8 = 5
            r9 = 4
            if (r1 == 0) goto L19
            float r1 = r14.f7791c
            float r1 = r3 - r1
            goto L39
        L19:
            boolean r1 = q0.b.a(r12, r9)
            if (r1 == 0) goto L24
            float r1 = r13.f7791c
            float r1 = r5 - r1
            goto L39
        L24:
            boolean r1 = q0.b.a(r12, r8)
            if (r1 == 0) goto L2f
            float r1 = r14.f7792d
            float r1 = r2 - r1
            goto L39
        L2f:
            boolean r1 = q0.b.a(r12, r7)
            if (r1 == 0) goto L95
            float r1 = r13.f7792d
            float r1 = r4 - r1
        L39:
            r10 = 0
            float r1 = java.lang.Math.max(r10, r1)
            float r1 = java.lang.Math.abs(r1)
            long r10 = (long) r1
            boolean r0 = q0.b.a(r12, r0)
            r1 = 2
            if (r0 == 0) goto L4b
            goto L51
        L4b:
            boolean r0 = q0.b.a(r12, r9)
            if (r0 == 0) goto L60
        L51:
            float r12 = r13.b()
            float r13 = (float) r1
            float r12 = r12 / r13
            float r12 = r12 + r2
            float r14 = r14.b()
            float r14 = r14 / r13
            float r14 = r14 + r4
        L5e:
            float r12 = r12 - r14
            goto L7b
        L60:
            boolean r0 = q0.b.a(r12, r8)
            if (r0 == 0) goto L67
            goto L6d
        L67:
            boolean r12 = q0.b.a(r12, r7)
            if (r12 == 0) goto L8b
        L6d:
            float r12 = r13.c()
            float r13 = (float) r1
            float r12 = r12 / r13
            float r12 = r12 + r3
            float r14 = r14.c()
            float r14 = r14 / r13
            float r14 = r14 + r5
            goto L5e
        L7b:
            float r12 = java.lang.Math.abs(r12)
            long r12 = (long) r12
            r14 = 13
            long r0 = (long) r14
            long r0 = r0 * r10
            long r0 = r0 * r10
            long r12 = r12 * r12
            long r12 = r12 + r0
            return r12
        L8b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = r6.toString()
            r12.<init>(r13)
            throw r12
        L95:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = r6.toString()
            r12.<init>(r13)
            throw r12
    }

    public static final boolean t(q0.q r3) {
            java.lang.String r0 = "<this>"
            v4.d.m(r3, r0)
            g1.c1 r3 = r3.f6645y
            if (r3 == 0) goto L1d
            g1.i0 r0 = r3.f4491y
            if (r0 == 0) goto L1d
            boolean r1 = r0.K
            r2 = 1
            if (r1 != r2) goto L1d
            if (r3 == 0) goto L1d
            if (r0 == 0) goto L1d
            boolean r3 = r0.u()
            if (r3 != r2) goto L1d
            goto L1e
        L1d:
            r2 = 0
        L1e:
            return r2
    }

    public static final n0.o u(n0.o r1, r.x0 r2) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            androidx.compose.ui.focus.FocusChangedElement r0 = new androidx.compose.ui.focus.FocusChangedElement
            r0.<init>(r2)
            n0.o r1 = r1.c(r0)
            return r1
    }

    public static final boolean v(q0.q r6, i7.c r7) {
            r0 = 16
            q0.q[] r1 = new q0.q[r0]
            n0.n r6 = r6.f6639s
            boolean r2 = r6.B
            if (r2 == 0) goto L8a
            d0.h r2 = new d0.h
            n0.n[] r0 = new n0.n[r0]
            r2.<init>()
            r2.f3807s = r0
            r0 = 0
            r2.f3809u = r0
            n0.n r3 = r6.f6643w
            if (r3 != 0) goto L1f
            g1.h.b(r2, r6)
        L1d:
            r6 = 0
            goto L23
        L1f:
            r2.b(r3)
            goto L1d
        L23:
            boolean r3 = r2.k()
            r4 = 1
            if (r3 == 0) goto L67
            int r3 = r2.f3809u
            int r3 = r3 - r4
            java.lang.Object r3 = r2.m(r3)
            n0.n r3 = (n0.n) r3
            int r4 = r3.f6641u
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L3d
            g1.h.b(r2, r3)
            goto L23
        L3d:
            if (r3 == 0) goto L23
            int r4 = r3.f6640t
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L64
            boolean r4 = r3 instanceof q0.q
            if (r4 == 0) goto L23
            q0.q r3 = (q0.q) r3
            int r4 = r6 + 1
            int r5 = r1.length
            if (r5 >= r4) goto L60
            int r5 = r1.length
            int r5 = r5 * 2
            int r5 = java.lang.Math.max(r4, r5)
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r5)
            java.lang.String r5 = "copyOf(this, newSize)"
            v4.d.l(r1, r5)
        L60:
            r1[r6] = r3
            r6 = r4
            goto L23
        L64:
            n0.n r3 = r3.f6643w
            goto L3d
        L67:
            q0.r r2 = q0.r.f7373a
            java.lang.String r3 = "<this>"
            v4.d.m(r1, r3)
            java.util.Arrays.sort(r1, r0, r6, r2)
            if (r6 <= 0) goto L89
            int r6 = r6 - r4
        L74:
            r2 = r1[r6]
            q0.q r2 = (q0.q) r2
            boolean r3 = t(r2)
            if (r3 == 0) goto L85
            boolean r2 = a(r2, r7)
            if (r2 == 0) goto L85
            return r4
        L85:
            int r6 = r6 + (-1)
            if (r6 >= 0) goto L74
        L89:
            return r0
        L8a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Check failed."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
    }

    public static final boolean w(q0.q r6, i7.c r7) {
            r0 = 16
            q0.q[] r1 = new q0.q[r0]
            n0.n r6 = r6.f6639s
            boolean r2 = r6.B
            if (r2 == 0) goto L8b
            d0.h r2 = new d0.h
            n0.n[] r0 = new n0.n[r0]
            r2.<init>()
            r2.f3807s = r0
            r0 = 0
            r2.f3809u = r0
            n0.n r3 = r6.f6643w
            if (r3 != 0) goto L1f
            g1.h.b(r2, r6)
        L1d:
            r6 = 0
            goto L23
        L1f:
            r2.b(r3)
            goto L1d
        L23:
            boolean r3 = r2.k()
            r4 = 1
            if (r3 == 0) goto L67
            int r3 = r2.f3809u
            int r3 = r3 - r4
            java.lang.Object r3 = r2.m(r3)
            n0.n r3 = (n0.n) r3
            int r4 = r3.f6641u
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L3d
            g1.h.b(r2, r3)
            goto L23
        L3d:
            if (r3 == 0) goto L23
            int r4 = r3.f6640t
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L64
            boolean r4 = r3 instanceof q0.q
            if (r4 == 0) goto L23
            q0.q r3 = (q0.q) r3
            int r4 = r6 + 1
            int r5 = r1.length
            if (r5 >= r4) goto L60
            int r5 = r1.length
            int r5 = r5 * 2
            int r5 = java.lang.Math.max(r4, r5)
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r5)
            java.lang.String r5 = "copyOf(this, newSize)"
            v4.d.l(r1, r5)
        L60:
            r1[r6] = r3
            r6 = r4
            goto L23
        L64:
            n0.n r3 = r3.f6643w
            goto L3d
        L67:
            q0.r r2 = q0.r.f7373a
            java.lang.String r3 = "<this>"
            v4.d.m(r1, r3)
            java.util.Arrays.sort(r1, r0, r6, r2)
            if (r6 <= 0) goto L8a
            r2 = 0
        L74:
            r3 = r1[r2]
            q0.q r3 = (q0.q) r3
            boolean r5 = t(r3)
            if (r5 == 0) goto L86
            boolean r3 = l(r3, r7)
            if (r3 == 0) goto L86
            r0 = 1
            goto L8a
        L86:
            int r2 = r2 + 1
            if (r2 < r6) goto L74
        L8a:
            return r0
        L8b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Check failed."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
    }

    public static final void x(q0.q r4) {
            java.lang.String r0 = "<this>"
            v4.d.m(r4, r0)
            n0.n r0 = r4.f6639s
            boolean r1 = r0.B
            java.lang.String r2 = "Check failed."
            if (r1 == 0) goto L58
            n0.n r0 = r0.f6642v
            g1.i0 r4 = g1.h.q(r4)
        L13:
            if (r4 == 0) goto L57
            g1.x0 r1 = r4.P
            n0.n r1 = r1.f4611e
            int r1 = r1.f6641u
            r1 = r1 & 5120(0x1400, float:7.175E-42)
            if (r1 == 0) goto L48
        L1f:
            if (r0 == 0) goto L48
            int r1 = r0.f6640t
            r3 = r1 & 5120(0x1400, float:7.175E-42)
            if (r3 == 0) goto L45
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L2c
            return
        L2c:
            boolean r1 = r0 instanceof q0.c
            if (r1 == 0) goto L3b
            r1 = r0
            q0.c r1 = (q0.c) r1
            q0.p r3 = p(r1)
            r1.c(r3)
            goto L45
        L3b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = r2.toString()
            r4.<init>(r0)
            throw r4
        L45:
            n0.n r0 = r0.f6642v
            goto L1f
        L48:
            g1.i0 r4 = r4.k()
            if (r4 == 0) goto L55
            g1.x0 r0 = r4.P
            if (r0 == 0) goto L55
            g1.u r0 = r0.f4610d
            goto L13
        L55:
            r0 = 0
            goto L13
        L57:
            return
        L58:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = r2.toString()
            r4.<init>(r0)
            throw r4
    }

    public static final boolean y(q0.q r4) {
            java.lang.String r0 = "<this>"
            v4.d.m(r4, r0)
            n0.n r0 = r4.f6639s
            boolean r0 = r0.B
            if (r0 == 0) goto L8d
            q0.i r0 = r4.n()
            boolean r0 = r0.f7354a
            if (r0 != 0) goto L1b
            q0.f r0 = q0.f.f7348x
            r1 = 7
            boolean r4 = h(r4, r1, r0)
            return r4
        L1b:
            q0.p r0 = r4.C
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == 0) goto L89
            r2 = 0
            if (r0 == r1) goto L71
            r3 = 2
            if (r0 == r3) goto L89
            r3 = 3
            if (r0 != r3) goto L6b
            r0 = 1024(0x400, float:1.435E-42)
            n0.n r0 = g1.h.n(r4, r0)
            boolean r3 = r0 instanceof q0.q
            if (r3 != 0) goto L38
            r0 = 0
        L38:
            q0.q r0 = (q0.q) r0
            if (r0 == 0) goto L41
            boolean r4 = z(r0, r4)
            goto L5e
        L41:
            g1.c1 r0 = r4.f6645y
            if (r0 == 0) goto L5f
            g1.i0 r0 = r0.f4491y
            if (r0 == 0) goto L5f
            g1.j1 r0 = r0.z
            if (r0 == 0) goto L5f
            boolean r0 = r0.requestFocus()
            if (r0 == 0) goto L57
            q(r4)
            goto L58
        L57:
            r1 = 0
        L58:
            if (r1 == 0) goto L5d
            x(r4)
        L5d:
            r4 = r1
        L5e:
            return r4
        L5f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Owner not initialized."
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L6b:
            androidx.fragment.app.q r4 = new androidx.fragment.app.q
            r4.<init>()
            throw r4
        L71:
            q0.q r0 = o(r4)
            if (r0 == 0) goto L80
            boolean r0 = d(r0, r2, r1)
            if (r0 == 0) goto L7e
            goto L80
        L7e:
            r1 = 0
            goto L83
        L80:
            q(r4)
        L83:
            if (r1 == 0) goto L88
            x(r4)
        L88:
            return r1
        L89:
            x(r4)
            return r1
        L8d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
    }

    public static final boolean z(q0.q r6, q0.q r7) {
            r0 = 1024(0x400, float:1.435E-42)
            n0.n r1 = g1.h.n(r7, r0)
            boolean r2 = r1 instanceof q0.q
            r3 = 0
            if (r2 != 0) goto Lc
            r1 = r3
        Lc:
            q0.q r1 = (q0.q) r1
            boolean r1 = v4.d.c(r1, r6)
            if (r1 == 0) goto Lbb
            q0.p r1 = r6.C
            int r1 = r1.ordinal()
            q0.p r2 = q0.p.f7369t
            r4 = 1
            if (r1 == 0) goto Laf
            r5 = 0
            if (r1 == r4) goto L85
            r4 = 2
            if (r1 == r4) goto L7d
            r4 = 3
            if (r1 != r4) goto L7f
            n0.n r0 = g1.h.n(r6, r0)
            boolean r1 = r0 instanceof q0.q
            if (r1 != 0) goto L31
            goto L32
        L31:
            r3 = r0
        L32:
            q0.q r3 = (q0.q) r3
            if (r3 != 0) goto L60
            g1.c1 r0 = r6.f6645y
            if (r0 == 0) goto L54
            g1.i0 r0 = r0.f4491y
            if (r0 == 0) goto L54
            g1.j1 r0 = r0.z
            if (r0 == 0) goto L54
            boolean r0 = r0.requestFocus()
            if (r0 == 0) goto L60
            q0.p r0 = q0.p.f7368s
            r6.C = r0
            x(r6)
            boolean r4 = z(r6, r7)
            goto Lba
        L54:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Owner not initialized."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L60:
            if (r3 == 0) goto L7d
            boolean r0 = z(r3, r6)
            if (r0 == 0) goto L7d
            boolean r4 = z(r6, r7)
            q0.p r6 = r6.C
            if (r6 != r2) goto L71
            goto Lba
        L71:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Check failed."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L7d:
            r4 = 0
            goto Lba
        L7f:
            androidx.fragment.app.q r6 = new androidx.fragment.app.q
            r6.<init>()
            throw r6
        L85:
            q0.q r0 = o(r6)
            if (r0 == 0) goto La3
            q0.q r6 = o(r6)
            if (r6 == 0) goto L9a
            boolean r6 = d(r6, r5, r4)
            if (r6 == 0) goto L98
            goto L9a
        L98:
            r4 = 0
            goto L9d
        L9a:
            q(r7)
        L9d:
            if (r4 == 0) goto Lba
            x(r7)
            goto Lba
        La3:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Required value was null."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        Laf:
            q(r7)
            r6.C = r2
            x(r7)
            x(r6)
        Lba:
            return r4
        Lbb:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Non child node cannot request focus."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
    }
}
