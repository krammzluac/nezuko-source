package g1;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g1.f f4503a = null;

    static {
            g1.f r0 = new g1.f
            r0.<init>()
            g1.h.f4503a = r0
            return
    }

    public static final long a(float r4, boolean r5) {
            int r4 = java.lang.Float.floatToIntBits(r4)
            long r0 = (long) r4
            if (r5 == 0) goto La
            r4 = 1
            goto Lc
        La:
            r4 = 0
        Lc:
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            return r4
    }

    public static final void b(d0.h r2, n0.n r3) {
            g1.i0 r3 = q(r3)
            d0.h r3 = r3.m()
            int r0 = r3.f3809u
            if (r0 <= 0) goto L1f
            int r0 = r0 + (-1)
            java.lang.Object[] r3 = r3.f3807s
        L10:
            r1 = r3[r0]
            g1.i0 r1 = (g1.i0) r1
            g1.x0 r1 = r1.P
            n0.n r1 = r1.f4611e
            r2.b(r1)
            int r0 = r0 + (-1)
            if (r0 >= 0) goto L10
        L1f:
            return
    }

    public static final int c(g1.q0 r4, e1.a r5) {
            g1.q0 r0 = r4.Q()
            if (r0 == 0) goto L5e
            e1.w r1 = r4.U()
            java.util.Map r1 = r1.c()
            boolean r1 = r1.containsKey(r5)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == 0) goto L2b
            e1.w r4 = r4.U()
            java.util.Map r4 = r4.c()
            java.lang.Object r4 = r4.get(r5)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L5d
            int r2 = r4.intValue()
            goto L5d
        L2b:
            int r1 = r0.P(r5)
            if (r1 != r2) goto L32
            goto L5d
        L32:
            r2 = 1
            r0.f4579w = r2
            r4.f4580x = r2
            r4.Y()
            r2 = 0
            r0.f4579w = r2
            r4.f4580x = r2
            boolean r4 = r5 instanceof e1.k
            if (r4 == 0) goto L53
            long r4 = r0.W()
            int r0 = w1.g.f9610c
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
        L4f:
            int r5 = (int) r4
            int r1 = r1 + r5
            r2 = r1
            goto L5d
        L53:
            long r4 = r0.W()
            int r0 = w1.g.f9610c
            r0 = 32
            long r4 = r4 >> r0
            goto L4f
        L5d:
            return r2
        L5e:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Child of "
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r4 = " cannot be null when calculating alignment line"
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public static final n0.n d(g1.n r3, int r4) {
            n0.n r3 = (n0.n) r3
            n0.n r3 = r3.f6639s
            n0.n r3 = r3.f6643w
            r0 = 0
            if (r3 != 0) goto La
            goto L21
        La:
            int r1 = r3.f6641u
            r1 = r1 & r4
            if (r1 != 0) goto L10
            goto L21
        L10:
            if (r3 == 0) goto L21
            int r1 = r3.f6640t
            r2 = r1 & 2
            if (r2 == 0) goto L19
            goto L21
        L19:
            r1 = r1 & r4
            if (r1 == 0) goto L1e
            r0 = r3
            goto L21
        L1e:
            n0.n r3 = r3.f6643w
            goto L10
        L21:
            return r0
    }

    public static final void e(g1.i0 r6, d0.h r7, g1.g r8) {
            d0.h r0 = r6.m()
            int r1 = r0.f3809u
            if (r1 <= 0) goto L25
            java.lang.Object[] r0 = r0.f3807s
            r2 = 0
        Lb:
            r3 = r0[r2]
            g1.i0 r3 = (g1.i0) r3
            int r4 = r7.f3809u
            java.lang.Object r3 = r8.invoke(r3)
            if (r4 > r2) goto L1b
            r7.b(r3)
            goto L21
        L1b:
            java.lang.Object[] r4 = r7.f3807s
            r5 = r4[r2]
            r4[r2] = r3
        L21:
            int r2 = r2 + 1
            if (r2 < r1) goto Lb
        L25:
            java.util.List r6 = r6.i()
            int r6 = r6.size()
            int r8 = r7.f3809u
            r7.n(r6, r8)
            return
    }

    public static final java.util.ArrayList f(g1.n r4, int r5) {
            r0 = r4
            n0.n r0 = (n0.n) r0
            n0.n r0 = r0.f6639s
            boolean r1 = r0.B
            if (r1 == 0) goto L40
            n0.n r0 = r0.f6642v
            g1.i0 r4 = q(r4)
            r1 = 0
            r2 = r1
        L11:
            if (r4 == 0) goto L3f
            g1.x0 r3 = r4.P
            n0.n r3 = r3.f4611e
            int r3 = r3.f6641u
            r3 = r3 & r5
            if (r3 == 0) goto L30
        L1c:
            if (r0 == 0) goto L30
            int r3 = r0.f6640t
            r3 = r3 & r5
            if (r3 == 0) goto L2d
            if (r2 != 0) goto L2a
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L2a:
            r2.add(r0)
        L2d:
            n0.n r0 = r0.f6642v
            goto L1c
        L30:
            g1.i0 r4 = r4.k()
            if (r4 == 0) goto L3d
            g1.x0 r0 = r4.P
            if (r0 == 0) goto L3d
            g1.u r0 = r0.f4610d
            goto L11
        L3d:
            r0 = r1
            goto L11
        L3f:
            return r2
        L40:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Check failed."
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    public static final void g(n0.n r8, int r9) {
            boolean r0 = r8.B
            java.lang.String r1 = "Check failed."
            if (r0 == 0) goto L173
            int r0 = r8.f6640t
            r2 = 2
            r0 = r0 & r2
            r3 = 0
            r4 = 0
            r5 = 1
            if (r0 == 0) goto L2c
            boolean r0 = r8 instanceof g1.a0
            if (r0 == 0) goto L2c
            r0 = r8
            g1.a0 r0 = (g1.a0) r0
            g1.i0 r0 = q(r0)
            r0.s()
            if (r9 != r2) goto L2c
            g1.c1 r0 = p(r8, r2)
            r0.B = r5
            g1.g1 r6 = r0.Q
            if (r6 == 0) goto L2c
            r0.t0(r3, r4)
        L2c:
            int r0 = r8.f6640t
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L3d
            boolean r0 = r8 instanceof g1.p
            if (r0 == 0) goto L3d
            g1.i0 r0 = q(r8)
            r0.s()
        L3d:
            int r0 = r8.f6640t
            r0 = r0 & 4
            if (r0 == 0) goto L4d
            boolean r0 = r8 instanceof g1.o
            if (r0 == 0) goto L4d
            r0 = r8
            g1.o r0 = (g1.o) r0
            l(r0)
        L4d:
            int r0 = r8.f6640t
            r0 = r0 & 8
            if (r0 == 0) goto L63
            boolean r0 = r8 instanceof g1.q1
            if (r0 == 0) goto L63
            r0 = r8
            g1.q1 r0 = (g1.q1) r0
            g1.j1 r0 = r(r0)
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.ui.platform.AndroidComposeView) r0
            r0.y()
        L63:
            int r0 = r8.f6640t
            r0 = r0 & 64
            if (r0 == 0) goto L80
            boolean r0 = r8 instanceof g1.m1
            if (r0 == 0) goto L80
            r0 = r8
            g1.m1 r0 = (g1.m1) r0
            g1.i0 r0 = q(r0)
            g1.p0 r0 = r0.Q
            g1.o0 r6 = r0.f4573k
            r6.B = r5
            g1.m0 r0 = r0.f4574l
            if (r0 == 0) goto L80
            r0.E = r5
        L80:
            int r0 = r8.f6640t
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto Lac
            boolean r0 = r8 instanceof q0.q
            if (r0 == 0) goto Lac
            if (r9 != r2) goto L90
            r8.m()
            goto Lac
        L90:
            g1.j1 r0 = r(r8)
            q0.e r0 = r0.getFocusOwner()
            r6 = r8
            q0.q r6 = (q0.q) r6
            q0.g r0 = (q0.g) r0
            r0.getClass()
            q0.d r0 = r0.f7351b
            r0.getClass()
            java.lang.Object r7 = r0.f7340t
            java.util.Set r7 = (java.util.Set) r7
            r0.a(r7, r6)
        Lac:
            int r0 = r8.f6640t
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L14b
            boolean r0 = r8 instanceof q0.j
            if (r0 == 0) goto L14b
            r0 = r8
            q0.j r0 = (q0.j) r0
            g1.i.f4507b = r3
            g1.i r3 = g1.i.f4506a
            r0.f(r3)
            java.lang.Boolean r3 = g1.i.f4507b
            if (r3 == 0) goto L14b
            if (r9 != r2) goto L132
            r3 = r0
            n0.n r3 = (n0.n) r3
            n0.n r3 = r3.f6639s
            boolean r6 = r3.B
            if (r6 == 0) goto L128
            d0.h r1 = new d0.h
            r6 = 16
            n0.n[] r6 = new n0.n[r6]
            r1.<init>()
            r1.f3807s = r6
            r1.f3809u = r4
            n0.n r4 = r3.f6643w
            if (r4 != 0) goto Le4
        Le0:
            b(r1, r3)
            goto Le7
        Le4:
            r1.b(r4)
        Le7:
            boolean r3 = r1.k()
            if (r3 == 0) goto L14b
            int r3 = r1.f3809u
            int r3 = r3 - r5
            java.lang.Object r3 = r1.m(r3)
            n0.n r3 = (n0.n) r3
            int r4 = r3.f6641u
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto Lfd
            goto Le0
        Lfd:
            if (r3 == 0) goto Le7
            int r4 = r3.f6640t
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L125
            boolean r4 = r3 instanceof q0.q
            if (r4 == 0) goto Le7
            q0.q r3 = (q0.q) r3
            g1.j1 r4 = r(r0)
            q0.e r4 = r4.getFocusOwner()
            q0.g r4 = (q0.g) r4
            r4.getClass()
            q0.d r4 = r4.f7351b
            r4.getClass()
            java.lang.Object r6 = r4.f7340t
            java.util.Set r6 = (java.util.Set) r6
            r4.a(r6, r3)
            goto Le7
        L125:
            n0.n r3 = r3.f6643w
            goto Lfd
        L128:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = r1.toString()
            r8.<init>(r9)
            throw r8
        L132:
            g1.j1 r1 = r(r8)
            q0.e r1 = r1.getFocusOwner()
            q0.g r1 = (q0.g) r1
            r1.getClass()
            q0.d r1 = r1.f7351b
            r1.getClass()
            java.lang.Object r3 = r1.f7342v
            java.util.Set r3 = (java.util.Set) r3
            r1.a(r3, r0)
        L14b:
            int r0 = r8.f6640t
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L172
            boolean r0 = r8 instanceof q0.c
            if (r0 == 0) goto L172
            if (r9 == r2) goto L172
            g1.j1 r9 = r(r8)
            q0.e r9 = r9.getFocusOwner()
            q0.c r8 = (q0.c) r8
            q0.g r9 = (q0.g) r9
            r9.getClass()
            q0.d r9 = r9.f7351b
            r9.getClass()
            java.lang.Object r0 = r9.f7341u
            java.util.Set r0 = (java.util.Set) r0
            r9.a(r0, r8)
        L172:
            return
        L173:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = r1.toString()
            r8.<init>(r9)
            throw r8
    }

    public static final int h(n0.m r2) {
            java.lang.String r0 = "element"
            v4.d.m(r2, r0)
            boolean r0 = r2 instanceof e1.m
            if (r0 == 0) goto Lb
            r0 = 3
            goto Lc
        Lb:
            r0 = 1
        Lc:
            boolean r1 = r2 instanceof p0.e
            if (r1 == 0) goto L12
            r0 = r0 | 4
        L12:
            boolean r1 = r2 instanceof i1.g
            if (r1 == 0) goto L18
            r0 = r0 | 8
        L18:
            boolean r1 = r2 instanceof b1.v
            if (r1 == 0) goto L1e
            r0 = r0 | 16
        L1e:
            boolean r1 = r2 instanceof f1.d
            if (r1 != 0) goto L26
            boolean r1 = r2 instanceof f1.g
            if (r1 == 0) goto L28
        L26:
            r0 = r0 | 32
        L28:
            boolean r1 = r2 instanceof e1.z
            if (r1 == 0) goto L2e
            r0 = r0 | 256(0x100, float:3.59E-43)
        L2e:
            boolean r1 = r2 instanceof e1.e0
            if (r1 == 0) goto L34
            r0 = r0 | 64
        L34:
            boolean r1 = r2 instanceof e1.b0
            if (r1 != 0) goto L3d
            boolean r2 = r2 instanceof e1.c0
            if (r2 != 0) goto L3d
            goto L3f
        L3d:
            r0 = r0 | 128(0x80, float:1.8E-43)
        L3f:
            return r0
    }

    public static final i1.f i(g1.q1 r7) {
            java.lang.String r0 = "<this>"
            v4.d.m(r7, r0)
            r0 = r7
            n0.n r0 = (n0.n) r0
            n0.n r0 = r0.f6639s
            n0.n r0 = r0.f6643w
            r1 = 0
            if (r0 != 0) goto L11
        Lf:
            r0 = r1
            goto L24
        L11:
            int r2 = r0.f6641u
            r2 = r2 & 8
            if (r2 != 0) goto L18
            goto Lf
        L18:
            if (r0 == 0) goto Lf
            int r2 = r0.f6640t
            r2 = r2 & 8
            if (r2 == 0) goto L21
            goto L24
        L21:
            n0.n r0 = r0.f6643w
            goto L18
        L24:
            boolean r2 = r0 instanceof g1.q1
            if (r2 != 0) goto L29
            goto L2a
        L29:
            r1 = r0
        L2a:
            g1.q1 r1 = (g1.q1) r1
            if (r1 == 0) goto Lbd
            i1.f r0 = r7.h()
            boolean r0 = r0.f5174u
            if (r0 == 0) goto L38
            goto Lbd
        L38:
            i1.f r7 = r7.h()
            r7.getClass()
            i1.f r0 = new i1.f
            r0.<init>()
            boolean r2 = r7.f5173t
            r0.f5173t = r2
            boolean r2 = r7.f5174u
            r0.f5174u = r2
            java.util.LinkedHashMap r2 = r0.f5172s
            java.util.LinkedHashMap r7 = r7.f5172s
            r2.putAll(r7)
            i1.f r7 = i(r1)
            java.lang.String r1 = "peer"
            v4.d.m(r7, r1)
            boolean r1 = r7.f5173t
            r3 = 1
            if (r1 == 0) goto L63
            r0.f5173t = r3
        L63:
            boolean r1 = r7.f5174u
            if (r1 == 0) goto L69
            r0.f5174u = r3
        L69:
            java.util.LinkedHashMap r7 = r7.f5172s
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L73:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto Lbc
            java.lang.Object r1 = r7.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r1.getKey()
            i1.q r3 = (i1.q) r3
            java.lang.Object r1 = r1.getValue()
            boolean r4 = r2.containsKey(r3)
            if (r4 != 0) goto L93
            r2.put(r3, r1)
            goto L73
        L93:
            boolean r4 = r1 instanceof i1.a
            if (r4 == 0) goto L73
            java.lang.Object r4 = r2.get(r3)
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"
            v4.d.k(r4, r5)
            i1.a r4 = (i1.a) r4
            i1.a r5 = new i1.a
            java.lang.String r6 = r4.f5143a
            if (r6 != 0) goto Lad
            r6 = r1
            i1.a r6 = (i1.a) r6
            java.lang.String r6 = r6.f5143a
        Lad:
            y6.a r4 = r4.f5144b
            if (r4 != 0) goto Lb5
            i1.a r1 = (i1.a) r1
            y6.a r4 = r1.f5144b
        Lb5:
            r5.<init>(r6, r4)
            r2.put(r3, r5)
            goto L73
        Lbc:
            return r0
        Lbd:
            i1.f r7 = r7.h()
            return r7
    }

    public static final int j(int[] r3) {
            r0 = 2
            r0 = r3[r0]
            r1 = 0
            r1 = r3[r1]
            int r0 = r0 - r1
            r1 = 3
            r1 = r3[r1]
            r2 = 1
            r3 = r3[r2]
            int r1 = r1 - r3
            int r3 = java.lang.Math.min(r0, r1)
            return r3
    }

    public static final boolean k(int r0) {
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public static final void l(g1.o r1) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            r0 = r1
            n0.n r0 = (n0.n) r0
            n0.n r0 = r0.f6639s
            boolean r0 = r0.B
            if (r0 == 0) goto L16
            r0 = 1
            g1.c1 r1 = p(r1, r0)
            r1.p0()
        L16:
            return
    }

    public static final boolean m(g1.n1 r1) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            n0.n r1 = (n0.n) r1
            n0.n r1 = r1.f6639s
            boolean r1 = r1.B
            return r1
    }

    public static final n0.n n(g1.n r3, int r4) {
            java.lang.String r0 = "<this>"
            v4.d.m(r3, r0)
            r0 = r3
            n0.n r0 = (n0.n) r0
            n0.n r0 = r0.f6639s
            boolean r1 = r0.B
            if (r1 == 0) goto L3b
            n0.n r0 = r0.f6642v
            g1.i0 r3 = q(r3)
        L14:
            r1 = 0
            if (r3 == 0) goto L3a
            g1.x0 r2 = r3.P
            n0.n r2 = r2.f4611e
            int r2 = r2.f6641u
            r2 = r2 & r4
            if (r2 == 0) goto L2b
        L20:
            if (r0 == 0) goto L2b
            int r2 = r0.f6640t
            r2 = r2 & r4
            if (r2 == 0) goto L28
            return r0
        L28:
            n0.n r0 = r0.f6642v
            goto L20
        L2b:
            g1.i0 r3 = r3.k()
            if (r3 == 0) goto L38
            g1.x0 r0 = r3.P
            if (r0 == 0) goto L38
            g1.u r0 = r0.f4610d
            goto L14
        L38:
            r0 = r1
            goto L14
        L3a:
            return r1
        L3b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Check failed."
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public static final void o(n0.n r2, i7.a r3) {
            java.lang.String r0 = "<this>"
            v4.d.m(r2, r0)
            g1.v0 r0 = r2.f6644x
            if (r0 != 0) goto L13
            g1.v0 r0 = new g1.v0
            r1 = r2
            g1.d1 r1 = (g1.d1) r1
            r0.<init>(r1)
            r2.f6644x = r0
        L13:
            g1.j1 r2 = r(r2)
            g1.l1 r2 = r2.getSnapshotObserver()
            g1.g r1 = g1.g.D
            r2.a(r0, r1, r3)
            return
    }

    public static final g1.c1 p(g1.n r2, int r3) {
            java.lang.String r0 = "$this$requireCoordinator"
            v4.d.m(r2, r0)
            r0 = r2
            n0.n r0 = (n0.n) r0
            n0.n r0 = r0.f6639s
            g1.c1 r0 = r0.f6645y
            v4.d.j(r0)
            n0.n r1 = r0.l0()
            if (r1 == r2) goto L16
            goto L21
        L16:
            boolean r2 = k(r3)
            if (r2 == 0) goto L21
            g1.c1 r0 = r0.z
            v4.d.j(r0)
        L21:
            return r0
    }

    public static final g1.i0 q(g1.n r1) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            n0.n r1 = (n0.n) r1
            n0.n r1 = r1.f6639s
            g1.c1 r1 = r1.f6645y
            if (r1 == 0) goto L10
            g1.i0 r1 = r1.f4491y
            return r1
        L10:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Required value was null."
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public static final g1.j1 r(g1.n r1) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            g1.i0 r1 = q(r1)
            g1.j1 r1 = r1.z
            if (r1 == 0) goto Le
            return r1
        Le:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Required value was null."
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public static final g1.j1 s(g1.i0 r1) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            g1.j1 r1 = r1.z
            if (r1 == 0) goto La
            return r1
        La:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "LayoutNode should be attached to an owner"
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }
}
