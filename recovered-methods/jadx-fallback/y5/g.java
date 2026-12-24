package y5;

/* JADX INFO: loaded from: classes.dex */
public final class g extends java.util.AbstractMap implements java.io.Serializable {
    public static final java.lang.Object B = null;
    public transient y5.f A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public transient java.lang.Object f10858s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public transient int[] f10859t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public transient java.lang.Object[] f10860u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public transient java.lang.Object[] f10861v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public transient int f10862w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public transient int f10863x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public transient y5.c f10864y;
    public transient y5.c z;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            y5.g.B = r0
            return
    }

    public static y5.g a() {
            y5.g r0 = new y5.g
            r0.<init>()
            r1 = 3
            r2 = 1
            int r1 = v4.d.w(r1, r2)
            r0.f10862w = r1
            return r0
    }

    public final java.util.Map b() {
            r2 = this;
            java.lang.Object r0 = r2.f10858s
            boolean r1 = r0 instanceof java.util.Map
            if (r1 == 0) goto L9
            java.util.Map r0 = (java.util.Map) r0
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final int c() {
            r2 = this;
            int r0 = r2.f10862w
            r0 = r0 & 31
            r1 = 1
            int r0 = r1 << r0
            int r0 = r0 - r1
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
            r5 = this;
            boolean r0 = r5.f()
            if (r0 == 0) goto L7
            return
        L7:
            int r0 = r5.f10862w
            int r0 = r0 + 32
            r5.f10862w = r0
            java.util.Map r0 = r5.b()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L28
            int r3 = r5.size()
            r4 = 3
            int r3 = v4.d.w(r3, r4)
            r5.f10862w = r3
            r0.clear()
            r5.f10858s = r1
        L25:
            r5.f10863x = r2
            goto L62
        L28:
            java.lang.Object[] r0 = r5.i()
            int r3 = r5.f10863x
            java.util.Arrays.fill(r0, r2, r3, r1)
            java.lang.Object[] r0 = r5.j()
            int r3 = r5.f10863x
            java.util.Arrays.fill(r0, r2, r3, r1)
            java.lang.Object r0 = r5.f10858s
            java.util.Objects.requireNonNull(r0)
            boolean r1 = r0 instanceof byte[]
            if (r1 == 0) goto L49
            byte[] r0 = (byte[]) r0
            java.util.Arrays.fill(r0, r2)
            goto L58
        L49:
            boolean r1 = r0 instanceof short[]
            if (r1 == 0) goto L53
            short[] r0 = (short[]) r0
            java.util.Arrays.fill(r0, r2)
            goto L58
        L53:
            int[] r0 = (int[]) r0
            java.util.Arrays.fill(r0, r2)
        L58:
            int[] r0 = r5.h()
            int r1 = r5.f10863x
            java.util.Arrays.fill(r0, r2, r1, r2)
            goto L25
        L62:
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(java.lang.Object r2) {
            r1 = this;
            java.util.Map r0 = r1.b()
            if (r0 == 0) goto Lb
            boolean r2 = r0.containsKey(r2)
            goto L15
        Lb:
            int r2 = r1.d(r2)
            r0 = -1
            if (r2 == r0) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(java.lang.Object r4) {
            r3 = this;
            java.util.Map r0 = r3.b()
            if (r0 == 0) goto Lb
            boolean r4 = r0.containsValue(r4)
            return r4
        Lb:
            r0 = 0
            r1 = 0
        Ld:
            int r2 = r3.f10863x
            if (r1 >= r2) goto L22
            java.lang.Object[] r2 = r3.j()
            r2 = r2[r1]
            boolean r2 = i8.d.w(r4, r2)
            if (r2 == 0) goto L1f
            r4 = 1
            return r4
        L1f:
            int r1 = r1 + 1
            goto Ld
        L22:
            return r0
    }

    public final int d(java.lang.Object r8) {
            r7 = this;
            boolean r0 = r7.f()
            r1 = -1
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = q4.a.C0(r8)
            int r2 = r7.c()
            java.lang.Object r3 = r7.f10858s
            java.util.Objects.requireNonNull(r3)
            r4 = r0 & r2
            int r3 = q4.a.D0(r4, r3)
            if (r3 != 0) goto L1e
            return r1
        L1e:
            int r4 = ~r2
            r0 = r0 & r4
        L20:
            int r3 = r3 + (-1)
            int[] r5 = r7.h()
            r5 = r5[r3]
            r6 = r5 & r4
            if (r6 != r0) goto L39
            java.lang.Object[] r6 = r7.i()
            r6 = r6[r3]
            boolean r6 = i8.d.w(r8, r6)
            if (r6 == 0) goto L39
            return r3
        L39:
            r3 = r5 & r2
            if (r3 != 0) goto L20
            return r1
    }

    public final void e(int r11, int r12) {
            r10 = this;
            java.lang.Object r0 = r10.f10858s
            java.util.Objects.requireNonNull(r0)
            int[] r1 = r10.h()
            java.lang.Object[] r2 = r10.i()
            java.lang.Object[] r3 = r10.j()
            int r4 = r10.size()
            int r5 = r4 + (-1)
            r6 = 0
            r7 = 0
            if (r11 >= r5) goto L51
            r8 = r2[r5]
            r2[r11] = r8
            r9 = r3[r5]
            r3[r11] = r9
            r2[r5] = r7
            r3[r5] = r7
            r2 = r1[r5]
            r1[r11] = r2
            r1[r5] = r6
            int r2 = q4.a.C0(r8)
            r2 = r2 & r12
            int r3 = q4.a.D0(r2, r0)
            if (r3 != r4) goto L3e
            int r11 = r11 + 1
            q4.a.E0(r2, r11, r0)
            goto L57
        L3e:
            int r3 = r3 + (-1)
            r0 = r1[r3]
            r2 = r0 & r12
            if (r2 != r4) goto L4f
            int r11 = r11 + 1
            int r11 = q4.a.g0(r0, r11, r12)
            r1[r3] = r11
            goto L57
        L4f:
            r3 = r2
            goto L3e
        L51:
            r2[r11] = r7
            r3[r11] = r7
            r1[r11] = r6
        L57:
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set entrySet() {
            r2 = this;
            y5.c r0 = r2.z
            if (r0 != 0) goto Lc
            y5.c r0 = new y5.c
            r1 = 0
            r0.<init>(r2, r1)
            r2.z = r0
        Lc:
            return r0
    }

    public final boolean f() {
            r1 = this;
            java.lang.Object r0 = r1.f10858s
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final java.lang.Object g(java.lang.Object r10) {
            r9 = this;
            boolean r0 = r9.f()
            java.lang.Object r1 = y5.g.B
            if (r0 == 0) goto L9
            return r1
        L9:
            int r0 = r9.c()
            r3 = 0
            java.lang.Object r5 = r9.f10858s
            java.util.Objects.requireNonNull(r5)
            int[] r6 = r9.h()
            java.lang.Object[] r7 = r9.i()
            r8 = 0
            r2 = r10
            r4 = r0
            int r10 = q4.a.r0(r2, r3, r4, r5, r6, r7, r8)
            r2 = -1
            if (r10 != r2) goto L26
            return r1
        L26:
            java.lang.Object[] r1 = r9.j()
            r1 = r1[r10]
            r9.e(r10, r0)
            int r10 = r9.f10863x
            int r10 = r10 + (-1)
            r9.f10863x = r10
            int r10 = r9.f10862w
            int r10 = r10 + 32
            r9.f10862w = r10
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object get(java.lang.Object r2) {
            r1 = this;
            java.util.Map r0 = r1.b()
            if (r0 == 0) goto Lb
            java.lang.Object r2 = r0.get(r2)
            return r2
        Lb:
            int r2 = r1.d(r2)
            r0 = -1
            if (r2 != r0) goto L14
            r2 = 0
            return r2
        L14:
            java.lang.Object[] r0 = r1.j()
            r2 = r0[r2]
            return r2
    }

    public final int[] h() {
            r1 = this;
            int[] r0 = r1.f10859t
            java.util.Objects.requireNonNull(r0)
            int[] r0 = (int[]) r0
            return r0
    }

    public final java.lang.Object[] i() {
            r1 = this;
            java.lang.Object[] r0 = r1.f10860u
            java.util.Objects.requireNonNull(r0)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.size()
            if (r0 != 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final java.lang.Object[] j() {
            r1 = this;
            java.lang.Object[] r0 = r1.f10861v
            java.util.Objects.requireNonNull(r0)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            return r0
    }

    public final int k(int r9, int r10, int r11, int r12) {
            r8 = this;
            java.lang.Object r0 = q4.a.L(r10)
            int r10 = r10 + (-1)
            if (r12 == 0) goto Le
            r11 = r11 & r10
            int r12 = r12 + 1
            q4.a.E0(r11, r12, r0)
        Le:
            java.lang.Object r11 = r8.f10858s
            java.util.Objects.requireNonNull(r11)
            int[] r12 = r8.h()
            r1 = 0
        L18:
            if (r1 > r9) goto L3c
            int r2 = q4.a.D0(r1, r11)
        L1e:
            if (r2 == 0) goto L39
            int r3 = r2 + (-1)
            r4 = r12[r3]
            int r5 = ~r9
            r5 = r5 & r4
            r5 = r5 | r1
            r6 = r5 & r10
            int r7 = q4.a.D0(r6, r0)
            q4.a.E0(r6, r2, r0)
            int r2 = q4.a.g0(r5, r7, r10)
            r12[r3] = r2
            r2 = r4 & r9
            goto L1e
        L39:
            int r1 = r1 + 1
            goto L18
        L3c:
            r8.f10858s = r0
            int r9 = java.lang.Integer.numberOfLeadingZeros(r10)
            int r9 = 32 - r9
            int r11 = r8.f10862w
            r12 = 31
            int r9 = q4.a.g0(r11, r9, r12)
            r8.f10862w = r9
            return r10
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set keySet() {
            r2 = this;
            y5.c r0 = r2.f10864y
            if (r0 != 0) goto Lc
            y5.c r0 = new y5.c
            r1 = 1
            r0.<init>(r2, r1)
            r2.f10864y = r0
        Lc:
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object put(java.lang.Object r21, java.lang.Object r22) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            boolean r3 = r20.f()
            r4 = 4
            r5 = 2
            r6 = 32
            r7 = 1
            if (r3 == 0) goto L65
            boolean r3 = r20.f()
            if (r3 == 0) goto L5d
            int r3 = r0.f10862w
            int r8 = r3 + 1
            int r8 = java.lang.Math.max(r8, r5)
            int r9 = java.lang.Integer.highestOneBit(r8)
            double r10 = (double) r9
            r12 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r12 = r12 * r10
            int r10 = (int) r12
            if (r8 <= r10) goto L35
            int r8 = r9 << 1
            if (r8 <= 0) goto L31
            r9 = r8
            goto L35
        L31:
            r8 = 1073741824(0x40000000, float:2.0)
            r9 = 1073741824(0x40000000, float:2.0)
        L35:
            int r8 = java.lang.Math.max(r4, r9)
            java.lang.Object r9 = q4.a.L(r8)
            r0.f10858s = r9
            int r8 = r8 - r7
            int r8 = java.lang.Integer.numberOfLeadingZeros(r8)
            int r8 = 32 - r8
            int r9 = r0.f10862w
            r10 = 31
            int r8 = q4.a.g0(r9, r8, r10)
            r0.f10862w = r8
            int[] r8 = new int[r3]
            r0.f10859t = r8
            java.lang.Object[] r8 = new java.lang.Object[r3]
            r0.f10860u = r8
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r0.f10861v = r3
            goto L65
        L5d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Arrays already allocated"
            r1.<init>(r2)
            throw r1
        L65:
            java.util.Map r3 = r20.b()
            if (r3 == 0) goto L70
            java.lang.Object r1 = r3.put(r1, r2)
            return r1
        L70:
            int[] r3 = r20.h()
            java.lang.Object[] r8 = r20.i()
            java.lang.Object[] r9 = r20.j()
            int r10 = r0.f10863x
            int r11 = r10 + 1
            int r12 = q4.a.C0(r21)
            int r13 = r20.c()
            r14 = r12 & r13
            java.lang.Object r15 = r0.f10858s
            java.util.Objects.requireNonNull(r15)
            int r15 = q4.a.D0(r14, r15)
            if (r15 != 0) goto Lb2
            if (r11 <= r13) goto La8
            if (r13 >= r6) goto L9c
            r16 = 4
            goto L9e
        L9c:
            r16 = 2
        L9e:
            int r3 = r13 + 1
            int r3 = r3 * r16
        La2:
            int r13 = r0.k(r13, r3, r12, r10)
            goto L133
        La8:
            java.lang.Object r3 = r0.f10858s
            java.util.Objects.requireNonNull(r3)
            q4.a.E0(r14, r11, r3)
            goto L133
        Lb2:
            int r14 = ~r13
            r4 = r12 & r14
            r18 = 0
        Lb7:
            int r15 = r15 - r7
            r6 = r3[r15]
            r5 = r6 & r14
            if (r5 != r4) goto Lcb
            r5 = r8[r15]
            boolean r5 = i8.d.w(r1, r5)
            if (r5 == 0) goto Lcb
            r1 = r9[r15]
            r9[r15] = r2
            return r1
        Lcb:
            r5 = r6 & r13
            r19 = r4
            int r4 = r18 + 1
            if (r5 != 0) goto L18c
            r5 = 9
            if (r4 < r5) goto L11e
            int r3 = r20.c()
            int r3 = r3 + r7
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r5 = 1065353216(0x3f800000, float:1.0)
            r4.<init>(r3, r5)
            boolean r3 = r20.isEmpty()
            r5 = -1
            if (r3 == 0) goto Led
        Lea:
            r17 = -1
            goto Lef
        Led:
            r17 = 0
        Lef:
            if (r17 < 0) goto L109
            java.lang.Object[] r3 = r20.i()
            r3 = r3[r17]
            java.lang.Object[] r6 = r20.j()
            r6 = r6[r17]
            r4.put(r3, r6)
            int r3 = r17 + 1
            int r6 = r0.f10863x
            if (r3 >= r6) goto Lea
            r17 = r3
            goto Lef
        L109:
            r0.f10858s = r4
            r3 = 0
            r0.f10859t = r3
            r0.f10860u = r3
            r0.f10861v = r3
            int r3 = r0.f10862w
            r5 = 32
            int r3 = r3 + r5
            r0.f10862w = r3
            java.lang.Object r1 = r4.put(r1, r2)
            return r1
        L11e:
            r5 = 32
            if (r11 <= r13) goto L12d
            if (r13 >= r5) goto L126
            r4 = 4
            goto L127
        L126:
            r4 = 2
        L127:
            int r3 = r13 + 1
            int r3 = r3 * r4
            goto La2
        L12d:
            int r4 = q4.a.g0(r6, r11, r13)
            r3[r15] = r4
        L133:
            int[] r3 = r20.h()
            int r3 = r3.length
            if (r11 <= r3) goto L169
            int r4 = r3 >>> 1
            int r4 = java.lang.Math.max(r7, r4)
            int r4 = r4 + r3
            r4 = r4 | r7
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            int r4 = java.lang.Math.min(r5, r4)
            if (r4 == r3) goto L169
            int[] r3 = r20.h()
            int[] r3 = java.util.Arrays.copyOf(r3, r4)
            r0.f10859t = r3
            java.lang.Object[] r3 = r20.i()
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            r0.f10860u = r3
            java.lang.Object[] r3 = r20.j()
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            r0.f10861v = r3
        L169:
            r6 = 0
            int r3 = q4.a.g0(r12, r6, r13)
            int[] r4 = r20.h()
            r4[r10] = r3
            java.lang.Object[] r3 = r20.i()
            r3[r10] = r1
            java.lang.Object[] r1 = r20.j()
            r1[r10] = r2
            r0.f10863x = r11
            int r1 = r0.f10862w
            r15 = 32
            int r1 = r1 + r15
            r0.f10862w = r1
            r17 = 0
            return r17
        L18c:
            r18 = r4
            r15 = r5
            r4 = r19
            r6 = 32
            goto Lb7
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object remove(java.lang.Object r2) {
            r1 = this;
            java.util.Map r0 = r1.b()
            if (r0 == 0) goto Lb
            java.lang.Object r2 = r0.remove(r2)
            return r2
        Lb:
            java.lang.Object r2 = r1.g(r2)
            java.lang.Object r0 = y5.g.B
            if (r2 != r0) goto L14
            r2 = 0
        L14:
            return r2
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
            r1 = this;
            java.util.Map r0 = r1.b()
            if (r0 == 0) goto Lb
            int r0 = r0.size()
            goto Ld
        Lb:
            int r0 = r1.f10863x
        Ld:
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Collection values() {
            r1 = this;
            y5.f r0 = r1.A
            if (r0 != 0) goto Lb
            y5.f r0 = new y5.f
            r0.<init>(r1)
            r1.A = r0
        Lb:
            return r0
    }
}
