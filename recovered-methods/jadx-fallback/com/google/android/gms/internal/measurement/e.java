package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.google.android.gms.internal.measurement.i, com.google.android.gms.internal.measurement.n, java.lang.Iterable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final java.util.TreeMap f2802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final java.util.TreeMap f2803t;

    public e() {
            r1 = this;
            r1.<init>()
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.f2802s = r0
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.f2803t = r0
            return
    }

    public e(java.util.List r3) {
            r2 = this;
            r2.<init>()
            if (r3 == 0) goto L18
            r0 = 0
        L6:
            int r1 = r3.size()
            if (r0 >= r1) goto L18
            java.lang.Object r1 = r3.get(r0)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            r2.u(r0, r1)
            int r0 = r0 + 1
            goto L6
        L18:
            return
    }

    public e(com.google.android.gms.internal.measurement.n... r1) {
            r0 = this;
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.<init>(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final java.lang.Boolean a() {
            r1 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.i
    public final com.google.android.gms.internal.measurement.n b(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "length"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L17
            com.google.android.gms.internal.measurement.g r3 = new com.google.android.gms.internal.measurement.g
            int r0 = r2.r()
            double r0 = (double) r0
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            r3.<init>(r0)
            return r3
        L17:
            boolean r0 = r2.d(r3)
            if (r0 == 0) goto L28
            java.util.TreeMap r0 = r2.f2803t
            java.lang.Object r3 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.n) r3
            if (r3 == 0) goto L28
            return r3
        L28:
            com.google.android.gms.internal.measurement.t r3 = com.google.android.gms.internal.measurement.n.f3039c
            return r3
    }

    @Override // com.google.android.gms.internal.measurement.i
    public final boolean d(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "length"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L13
            java.util.TreeMap r0 = r1.f2803t
            boolean r2 = r0.containsKey(r2)
            if (r2 == 0) goto L11
            goto L13
        L11:
            r2 = 0
            return r2
        L13:
            r2 = 1
            return r2
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.google.android.gms.internal.measurement.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.gms.internal.measurement.e r7 = (com.google.android.gms.internal.measurement.e) r7
            int r1 = r6.r()
            int r3 = r7.r()
            if (r1 == r3) goto L17
            return r2
        L17:
            java.util.TreeMap r1 = r6.f2802s
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L26
            java.util.TreeMap r7 = r7.f2802s
            boolean r7 = r7.isEmpty()
            return r7
        L26:
            java.lang.Object r3 = r1.firstKey()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
        L30:
            java.lang.Object r4 = r1.lastKey()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            if (r3 > r4) goto L4e
            com.google.android.gms.internal.measurement.n r4 = r6.p(r3)
            com.google.android.gms.internal.measurement.n r5 = r7.p(r3)
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L4b
            return r2
        L4b:
            int r3 = r3 + 1
            goto L30
        L4e:
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final java.lang.String f() {
            r1 = this;
            java.lang.String r0 = ","
            java.lang.String r0 = r1.s(r0)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final java.util.Iterator g() {
            r3 = this;
            java.util.TreeMap r0 = r3.f2802s
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
            java.util.TreeMap r1 = r3.f2803t
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
            com.google.android.gms.internal.measurement.d r2 = new com.google.android.gms.internal.measurement.d
            r2.<init>(r0, r1)
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final com.google.android.gms.internal.measurement.n h() {
            r5 = this;
            com.google.android.gms.internal.measurement.e r0 = new com.google.android.gms.internal.measurement.e
            r0.<init>()
            java.util.TreeMap r1 = r5.f2802s
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L46
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            boolean r3 = r3 instanceof com.google.android.gms.internal.measurement.i
            java.util.TreeMap r4 = r0.f2802s
            if (r3 == 0) goto L35
            java.lang.Object r3 = r2.getKey()
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.Object r2 = r2.getValue()
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.n) r2
        L31:
            r4.put(r3, r2)
            goto Lf
        L35:
            java.lang.Object r3 = r2.getKey()
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.Object r2 = r2.getValue()
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.n) r2
            com.google.android.gms.internal.measurement.n r2 = r2.h()
            goto L31
        L46:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.util.TreeMap r0 = r1.f2802s
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final java.lang.Double i() {
            r3 = this;
            java.util.TreeMap r0 = r3.f2802s
            int r1 = r0.size()
            r2 = 1
            if (r1 != r2) goto L13
            r0 = 0
            com.google.android.gms.internal.measurement.n r0 = r3.p(r0)
            java.lang.Double r0 = r0.i()
            return r0
        L13:
            int r0 = r0.size()
            if (r0 > 0) goto L20
            r0 = 0
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            return r0
        L20:
            r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator iterator() {
            r2 = this;
            com.google.android.gms.internal.measurement.r r0 = new com.google.android.gms.internal.measurement.r
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.i
    public final void n(java.lang.String r2, com.google.android.gms.internal.measurement.n r3) {
            r1 = this;
            java.util.TreeMap r0 = r1.f2803t
            if (r3 != 0) goto L8
            r0.remove(r2)
            return
        L8:
            r0.put(r2, r3)
            return
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final com.google.android.gms.internal.measurement.n o(java.lang.String r28, h.h r29, java.util.ArrayList r30) {
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            java.lang.String r4 = "concat"
            boolean r5 = r4.equals(r1)
            java.lang.String r6 = "unshift"
            java.lang.String r7 = "toString"
            java.lang.String r8 = "splice"
            java.lang.String r9 = "sort"
            java.lang.String r10 = "some"
            java.lang.String r11 = "slice"
            java.lang.String r12 = "shift"
            java.lang.String r13 = "reverse"
            java.lang.String r14 = "reduceRight"
            java.lang.String r15 = "reduce"
            r16 = r4
            java.lang.String r4 = "push"
            java.lang.String r0 = "pop"
            java.lang.String r2 = "map"
            java.lang.String r3 = "lastIndexOf"
            r17 = r6
            java.lang.String r6 = "join"
            r18 = r7
            java.lang.String r7 = "forEach"
            r19 = r8
            java.lang.String r8 = "filter"
            r20 = r9
            java.lang.String r9 = "every"
            r21 = r10
            java.lang.String r10 = "indexOf"
            if (r5 != 0) goto L10e
            boolean r5 = r9.equals(r1)
            if (r5 != 0) goto L10e
            boolean r5 = r8.equals(r1)
            if (r5 != 0) goto L10e
            boolean r5 = r7.equals(r1)
            if (r5 != 0) goto L10e
            boolean r5 = r10.equals(r1)
            if (r5 != 0) goto L10e
            boolean r5 = r6.equals(r1)
            if (r5 != 0) goto L10e
            boolean r5 = r3.equals(r1)
            if (r5 != 0) goto L10e
            boolean r5 = r2.equals(r1)
            if (r5 != 0) goto L10e
            boolean r5 = r0.equals(r1)
            if (r5 != 0) goto L10e
            boolean r5 = r4.equals(r1)
            if (r5 != 0) goto L10e
            boolean r5 = r15.equals(r1)
            if (r5 != 0) goto L10e
            boolean r5 = r14.equals(r1)
            if (r5 != 0) goto L10e
            boolean r5 = r13.equals(r1)
            if (r5 != 0) goto L10e
            boolean r5 = r12.equals(r1)
            if (r5 != 0) goto L10e
            boolean r5 = r11.equals(r1)
            if (r5 != 0) goto L10e
            r5 = r21
            boolean r21 = r5.equals(r1)
            if (r21 != 0) goto Lfe
            r21 = r0
            r0 = r20
            boolean r20 = r0.equals(r1)
            if (r20 != 0) goto Lf8
            r20 = r2
            r2 = r19
            boolean r19 = r2.equals(r1)
            if (r19 != 0) goto Lea
            r19 = r3
            r3 = r18
            boolean r18 = r3.equals(r1)
            if (r18 != 0) goto Le5
            r18 = r3
            r3 = r17
            boolean r17 = r3.equals(r1)
            if (r17 == 0) goto Ld5
        Lc6:
            r17 = r8
            r8 = r21
            r26 = r20
            r20 = r2
            r2 = r19
            r19 = r15
            r15 = r26
            goto L111
        Ld5:
            com.google.android.gms.internal.measurement.p r0 = new com.google.android.gms.internal.measurement.p
            r0.<init>(r1)
            r1 = r27
            r2 = r29
            r3 = r30
            com.google.android.gms.internal.measurement.n r0 = com.google.android.gms.internal.measurement.z5.n(r1, r0, r2, r3)
            return r0
        Le5:
            r18 = r3
            r3 = r17
            goto Lc6
        Lea:
            r19 = r15
            r15 = r20
            r20 = r2
        Lf0:
            r2 = r3
            r3 = r17
            r17 = r8
            r8 = r21
            goto L111
        Lf8:
            r20 = r19
            r19 = r15
            r15 = r2
            goto Lf0
        Lfe:
            r26 = r8
            r8 = r0
            r0 = r20
            r20 = r19
            r19 = r15
            r15 = r2
            r2 = r3
            r3 = r17
            r17 = r26
            goto L111
        L10e:
            r5 = r21
            goto Lfe
        L111:
            int r21 = r28.hashCode()
            r22 = r7
            r23 = -1
            switch(r21) {
                case -1776922004: goto L207;
                case -1354795244: goto L1f5;
                case -1274492040: goto L1e5;
                case -934873754: goto L1d3;
                case -895859076: goto L1c5;
                case -678635926: goto L1b4;
                case -467511597: goto L1a8;
                case -277637751: goto L19c;
                case 107868: goto L192;
                case 111185: goto L188;
                case 3267882: goto L17e;
                case 3452698: goto L174;
                case 3536116: goto L16a;
                case 3536286: goto L160;
                case 96891675: goto L156;
                case 109407362: goto L14c;
                case 109526418: goto L142;
                case 965561430: goto L138;
                case 1099846370: goto L12e;
                case 1943291465: goto L124;
                default: goto L11c;
            }
        L11c:
            r4 = r17
            r14 = r18
            r3 = r22
            goto L216
        L124:
            boolean r1 = r1.equals(r10)
            if (r1 != 0) goto L12b
            goto L11c
        L12b:
            r23 = 19
            goto L11c
        L12e:
            boolean r1 = r1.equals(r13)
            if (r1 != 0) goto L135
            goto L11c
        L135:
            r23 = 18
            goto L11c
        L138:
            boolean r1 = r1.equals(r14)
            if (r1 != 0) goto L13f
            goto L11c
        L13f:
            r23 = 17
            goto L11c
        L142:
            boolean r1 = r1.equals(r11)
            if (r1 != 0) goto L149
            goto L11c
        L149:
            r23 = 16
            goto L11c
        L14c:
            boolean r1 = r1.equals(r12)
            if (r1 != 0) goto L153
            goto L11c
        L153:
            r23 = 15
            goto L11c
        L156:
            boolean r1 = r1.equals(r9)
            if (r1 != 0) goto L15d
            goto L11c
        L15d:
            r23 = 14
            goto L11c
        L160:
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L167
            goto L11c
        L167:
            r23 = 13
            goto L11c
        L16a:
            boolean r1 = r1.equals(r5)
            if (r1 != 0) goto L171
            goto L11c
        L171:
            r23 = 12
            goto L11c
        L174:
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L17b
            goto L11c
        L17b:
            r23 = 11
            goto L11c
        L17e:
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L185
            goto L11c
        L185:
            r23 = 10
            goto L11c
        L188:
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L18f
            goto L11c
        L18f:
            r23 = 9
            goto L11c
        L192:
            boolean r1 = r1.equals(r15)
            if (r1 != 0) goto L199
            goto L11c
        L199:
            r23 = 8
            goto L11c
        L19c:
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1a4
            goto L11c
        L1a4:
            r23 = 7
            goto L11c
        L1a8:
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1b0
            goto L11c
        L1b0:
            r23 = 6
            goto L11c
        L1b4:
            r3 = r22
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1c2
        L1bc:
            r4 = r17
        L1be:
            r14 = r18
            goto L216
        L1c2:
            r23 = 5
            goto L1bc
        L1c5:
            r4 = r20
            r3 = r22
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L1d0
            goto L1bc
        L1d0:
            r23 = 4
            goto L1bc
        L1d3:
            r4 = r19
            r3 = r22
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L1de
            goto L1bc
        L1de:
            r4 = r17
            r14 = r18
            r23 = 3
            goto L216
        L1e5:
            r4 = r17
            r3 = r22
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L1f0
        L1ef:
            goto L1be
        L1f0:
            r14 = r18
            r23 = 2
            goto L216
        L1f5:
            r14 = r16
            r4 = r17
            r3 = r22
            boolean r1 = r1.equals(r14)
            if (r1 != 0) goto L202
            goto L1ef
        L202:
            r14 = r18
            r23 = 1
            goto L216
        L207:
            r4 = r17
            r14 = r18
            r3 = r22
            boolean r1 = r1.equals(r14)
            if (r1 != 0) goto L214
            goto L216
        L214:
            r23 = 0
        L216:
            com.google.android.gms.internal.measurement.t r1 = com.google.android.gms.internal.measurement.n.f3039c
            java.lang.String r7 = ","
            com.google.android.gms.internal.measurement.f r17 = com.google.android.gms.internal.measurement.n.f3044h
            com.google.android.gms.internal.measurement.f r18 = com.google.android.gms.internal.measurement.n.f3045i
            r28 = r1
            r19 = r7
            r1 = r27
            java.util.TreeMap r7 = r1.f2802s
            r20 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r22 = r14
            java.lang.String r14 = "Callback should be a method"
            r24 = r4
            r25 = r5
            r4 = 0
            switch(r23) {
                case 0: goto L893;
                case 1: goto L834;
                case 2: goto L7d5;
                case 3: goto L7ca;
                case 4: goto L6cb;
                case 5: goto L69e;
                case 6: goto L5f9;
                case 7: goto L56e;
                case 8: goto L53b;
                case 9: goto L529;
                case 10: goto L4e8;
                case 11: goto L4b6;
                case 12: goto L445;
                case 13: goto L3ec;
                case 14: goto L3ad;
                case 15: goto L393;
                case 16: goto L314;
                case 17: goto L309;
                case 18: goto L2d1;
                case 19: goto L23d;
                default: goto L235;
            }
        L235:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Command not supported"
            r0.<init>(r2)
            throw r0
        L23d:
            r3 = r30
            r0 = 2
            com.google.android.gms.internal.measurement.z5.I(r10, r0, r3)
            boolean r0 = r30.isEmpty()
            if (r0 != 0) goto L257
            r0 = 0
            java.lang.Object r0 = r3.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            r8 = r29
            com.google.android.gms.internal.measurement.n r0 = r8.u(r0)
            goto L25b
        L257:
            r8 = r29
            r0 = r28
        L25b:
            int r2 = r30.size()
            r6 = 1
            if (r2 <= r6) goto L298
            java.lang.Object r2 = r3.get(r6)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.n) r2
            com.google.android.gms.internal.measurement.n r2 = r8.u(r2)
            java.lang.Double r2 = r2.i()
            double r2 = r2.doubleValue()
            double r2 = com.google.android.gms.internal.measurement.z5.a(r2)
            int r6 = r27.r()
            double r6 = (double) r6
            int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r8 < 0) goto L28c
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r2 = java.lang.Double.valueOf(r20)
            r0.<init>(r2)
            goto L8a6
        L28c:
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto L297
            int r4 = r27.r()
            double r4 = (double) r4
            double r4 = r4 + r2
            goto L298
        L297:
            r4 = r2
        L298:
            java.util.Iterator r2 = r27.w()
        L29c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2c6
            java.lang.Object r3 = r2.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            double r6 = (double) r3
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 < 0) goto L29c
            com.google.android.gms.internal.measurement.n r3 = r1.p(r3)
            boolean r3 = com.google.android.gms.internal.measurement.z5.z(r3, r0)
            if (r3 == 0) goto L29c
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r2 = java.lang.Double.valueOf(r6)
            r0.<init>(r2)
            goto L8a6
        L2c6:
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r2 = java.lang.Double.valueOf(r20)
            r0.<init>(r2)
            goto L8a6
        L2d1:
            r3 = r30
            r0 = 0
            com.google.android.gms.internal.measurement.z5.x(r13, r0, r3)
            int r0 = r27.r()
            if (r0 == 0) goto L306
            r7 = 0
        L2de:
            int r2 = r0 / 2
            if (r7 >= r2) goto L306
            boolean r2 = r1.v(r7)
            if (r2 == 0) goto L303
            com.google.android.gms.internal.measurement.n r2 = r1.p(r7)
            r3 = 0
            r1.u(r7, r3)
            int r3 = r0 + (-1)
            int r3 = r3 - r7
            boolean r4 = r1.v(r3)
            if (r4 == 0) goto L300
            com.google.android.gms.internal.measurement.n r4 = r1.p(r3)
            r1.u(r7, r4)
        L300:
            r1.u(r3, r2)
        L303:
            int r7 = r7 + 1
            goto L2de
        L306:
            r0 = r1
            goto L8a6
        L309:
            r8 = r29
            r3 = r30
            r0 = 0
            com.google.android.gms.internal.measurement.n r0 = com.google.android.gms.internal.measurement.z5.m(r1, r8, r3, r0)
            goto L8a6
        L314:
            r8 = r29
            r3 = r30
            r0 = 0
            r2 = 2
            com.google.android.gms.internal.measurement.z5.I(r11, r2, r3)
            boolean r2 = r30.isEmpty()
            if (r2 == 0) goto L329
            com.google.android.gms.internal.measurement.n r0 = r27.h()
            goto L8a6
        L329:
            int r2 = r27.r()
            double r6 = (double) r2
            java.lang.Object r0 = r3.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r8.u(r0)
            java.lang.Double r0 = r0.i()
            double r9 = r0.doubleValue()
            double r9 = com.google.android.gms.internal.measurement.z5.a(r9)
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 >= 0) goto L34e
            double r9 = r9 + r6
            double r9 = java.lang.Math.max(r9, r4)
            goto L352
        L34e:
            double r9 = java.lang.Math.min(r9, r6)
        L352:
            int r0 = r30.size()
            r2 = 2
            if (r0 != r2) goto L37e
            r0 = 1
            java.lang.Object r0 = r3.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r8.u(r0)
            java.lang.Double r0 = r0.i()
            double r2 = r0.doubleValue()
            double r2 = com.google.android.gms.internal.measurement.z5.a(r2)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L37a
            double r6 = r6 + r2
            double r6 = java.lang.Math.max(r6, r4)
            goto L37e
        L37a:
            double r6 = java.lang.Math.min(r6, r2)
        L37e:
            com.google.android.gms.internal.measurement.e r0 = new com.google.android.gms.internal.measurement.e
            r0.<init>()
            int r2 = (int) r9
        L384:
            double r3 = (double) r2
            int r5 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r5 >= 0) goto L8a6
            com.google.android.gms.internal.measurement.n r3 = r1.p(r2)
            r0.q(r3)
            int r2 = r2 + 1
            goto L384
        L393:
            r3 = r30
            r0 = 0
            com.google.android.gms.internal.measurement.z5.x(r12, r0, r3)
            int r2 = r27.r()
            if (r2 != 0) goto L3a3
        L39f:
            r0 = r28
            goto L8a6
        L3a3:
            com.google.android.gms.internal.measurement.n r2 = r1.p(r0)
            r1.t(r0)
        L3aa:
            r0 = r2
            goto L8a6
        L3ad:
            r8 = r29
            r3 = r30
            r0 = 0
            r2 = 1
            com.google.android.gms.internal.measurement.z5.x(r9, r2, r3)
            java.lang.Object r0 = r3.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r8.u(r0)
            boolean r2 = r0 instanceof com.google.android.gms.internal.measurement.o
            if (r2 == 0) goto L3e6
            int r2 = r27.r()
            if (r2 == 0) goto L3e2
            com.google.android.gms.internal.measurement.o r0 = (com.google.android.gms.internal.measurement.o) r0
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            com.google.android.gms.internal.measurement.e r0 = com.google.android.gms.internal.measurement.z5.l(r1, r8, r0, r2, r3)
            int r0 = r0.r()
            int r2 = r27.r()
            if (r0 == r2) goto L3e2
        L3de:
            r0 = r18
            goto L8a6
        L3e2:
            r0 = r17
            goto L8a6
        L3e6:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r14)
            throw r0
        L3ec:
            r8 = r29
            r3 = r30
            r2 = 1
            com.google.android.gms.internal.measurement.z5.I(r0, r2, r3)
            int r0 = r27.r()
            r2 = 2
            if (r0 < r2) goto L306
            java.util.ArrayList r0 = r27.x()
            boolean r2 = r30.isEmpty()
            if (r2 != 0) goto L420
            r2 = 0
            java.lang.Object r3 = r3.get(r2)
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.n) r3
            com.google.android.gms.internal.measurement.n r2 = r8.u(r3)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.j
            if (r3 == 0) goto L418
            r4 = r2
            com.google.android.gms.internal.measurement.j r4 = (com.google.android.gms.internal.measurement.j) r4
            goto L421
        L418:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Comparator should be a method"
            r0.<init>(r2)
            throw r0
        L420:
            r4 = 0
        L421:
            androidx.compose.ui.platform.e0 r2 = new androidx.compose.ui.platform.e0
            r3 = 1
            r2.<init>(r4, r3, r8)
            java.util.Collections.sort(r0, r2)
            r7.clear()
            java.util.Iterator r0 = r0.iterator()
            r7 = 0
        L432:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L306
            java.lang.Object r2 = r0.next()
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.n) r2
            int r3 = r7 + 1
            r1.u(r7, r2)
            r7 = r3
            goto L432
        L445:
            r8 = r29
            r3 = r30
            r0 = r25
            r2 = 1
            com.google.android.gms.internal.measurement.z5.x(r0, r2, r3)
            r0 = 0
            java.lang.Object r2 = r3.get(r0)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.n) r2
            com.google.android.gms.internal.measurement.n r0 = r8.u(r2)
            boolean r2 = r0 instanceof com.google.android.gms.internal.measurement.j
            if (r2 == 0) goto L4b0
            int r2 = r27.r()
            if (r2 == 0) goto L3de
            com.google.android.gms.internal.measurement.j r0 = (com.google.android.gms.internal.measurement.j) r0
            java.util.Iterator r2 = r27.w()
        L46a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3de
            java.lang.Object r3 = r2.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            boolean r4 = r1.v(r3)
            if (r4 == 0) goto L4ae
            r4 = 3
            com.google.android.gms.internal.measurement.n[] r5 = new com.google.android.gms.internal.measurement.n[r4]
            com.google.android.gms.internal.measurement.n r6 = r1.p(r3)
            r7 = 0
            r5[r7] = r6
            com.google.android.gms.internal.measurement.g r6 = new com.google.android.gms.internal.measurement.g
            double r9 = (double) r3
            java.lang.Double r3 = java.lang.Double.valueOf(r9)
            r6.<init>(r3)
            r3 = 1
            r5[r3] = r6
            r3 = 2
            r5[r3] = r1
            java.util.List r3 = java.util.Arrays.asList(r5)
            com.google.android.gms.internal.measurement.n r3 = r0.c(r8, r3)
            java.lang.Boolean r3 = r3.a()
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L46a
            goto L3e2
        L4ae:
            r4 = 3
            goto L46a
        L4b0:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r14)
            throw r0
        L4b6:
            r8 = r29
            r3 = r30
            boolean r0 = r30.isEmpty()
            if (r0 != 0) goto L4d8
            java.util.Iterator r0 = r30.iterator()
        L4c4:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L4d8
            java.lang.Object r2 = r0.next()
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.n) r2
            com.google.android.gms.internal.measurement.n r2 = r8.u(r2)
            r1.q(r2)
            goto L4c4
        L4d8:
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            int r2 = r27.r()
            double r2 = (double) r2
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            r0.<init>(r2)
            goto L8a6
        L4e8:
            r8 = r29
            r3 = r30
            r0 = 1
            com.google.android.gms.internal.measurement.z5.I(r6, r0, r3)
            int r0 = r27.r()
            if (r0 != 0) goto L4fa
            com.google.android.gms.internal.measurement.p r0 = com.google.android.gms.internal.measurement.n.f3046j
            goto L8a6
        L4fa:
            boolean r0 = r30.isEmpty()
            if (r0 != 0) goto L51c
            r0 = 0
            java.lang.Object r0 = r3.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r8.u(r0)
            boolean r2 = r0 instanceof com.google.android.gms.internal.measurement.l
            if (r2 != 0) goto L519
            boolean r2 = r0 instanceof com.google.android.gms.internal.measurement.t
            if (r2 == 0) goto L514
            goto L519
        L514:
            java.lang.String r7 = r0.f()
            goto L51e
        L519:
            java.lang.String r7 = ""
            goto L51e
        L51c:
            r7 = r19
        L51e:
            com.google.android.gms.internal.measurement.p r0 = new com.google.android.gms.internal.measurement.p
            java.lang.String r2 = r1.s(r7)
            r0.<init>(r2)
            goto L8a6
        L529:
            r3 = r30
            r0 = 0
            com.google.android.gms.internal.measurement.z5.x(r8, r0, r3)
            int r0 = r27.r()
            if (r0 != 0) goto L537
            goto L39f
        L537:
            r2 = 1
            int r0 = r0 - r2
            goto L3a3
        L53b:
            r8 = r29
            r3 = r30
            r0 = 0
            r2 = 1
            com.google.android.gms.internal.measurement.z5.x(r15, r2, r3)
            java.lang.Object r0 = r3.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r8.u(r0)
            boolean r2 = r0 instanceof com.google.android.gms.internal.measurement.o
            if (r2 == 0) goto L568
            int r2 = r27.r()
            if (r2 != 0) goto L55f
            com.google.android.gms.internal.measurement.e r0 = new com.google.android.gms.internal.measurement.e
            r0.<init>()
            goto L8a6
        L55f:
            com.google.android.gms.internal.measurement.o r0 = (com.google.android.gms.internal.measurement.o) r0
            r2 = 0
            com.google.android.gms.internal.measurement.e r0 = com.google.android.gms.internal.measurement.z5.l(r1, r8, r0, r2, r2)
            goto L8a6
        L568:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r14)
            throw r0
        L56e:
            r8 = r29
            r3 = r30
            boolean r0 = r30.isEmpty()
            if (r0 != 0) goto L5e9
            com.google.android.gms.internal.measurement.e r0 = new com.google.android.gms.internal.measurement.e
            r0.<init>()
            java.util.Iterator r2 = r30.iterator()
        L581:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L5a1
            java.lang.Object r3 = r2.next()
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.n) r3
            com.google.android.gms.internal.measurement.n r3 = r8.u(r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.h
            if (r4 != 0) goto L599
            r0.q(r3)
            goto L581
        L599:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Argument evaluation failed"
            r0.<init>(r2)
            throw r0
        L5a1:
            int r2 = r0.r()
            java.util.Iterator r3 = r27.w()
        L5a9:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5c6
            java.lang.Object r4 = r3.next()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r5 = r4.intValue()
            int r5 = r5 + r2
            int r4 = r4.intValue()
            com.google.android.gms.internal.measurement.n r4 = r1.p(r4)
            r0.u(r5, r4)
            goto L5a9
        L5c6:
            r7.clear()
            java.util.Iterator r2 = r0.w()
        L5cd:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L5e9
            java.lang.Object r3 = r2.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r4 = r3.intValue()
            int r3 = r3.intValue()
            com.google.android.gms.internal.measurement.n r3 = r0.p(r3)
            r1.u(r4, r3)
            goto L5cd
        L5e9:
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            int r2 = r27.r()
            double r2 = (double) r2
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            r0.<init>(r2)
            goto L8a6
        L5f9:
            r8 = r29
            r3 = r30
            r0 = 2
            com.google.android.gms.internal.measurement.z5.I(r2, r0, r3)
            boolean r0 = r30.isEmpty()
            if (r0 != 0) goto L613
            r0 = 0
            java.lang.Object r0 = r3.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r8.u(r0)
            goto L615
        L613:
            r0 = r28
        L615:
            int r2 = r27.r()
            r6 = 1
            int r2 = r2 - r6
            double r9 = (double) r2
            int r2 = r30.size()
            if (r2 <= r6) goto L659
            java.lang.Object r2 = r3.get(r6)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.n) r2
            com.google.android.gms.internal.measurement.n r2 = r8.u(r2)
            java.lang.Double r3 = r2.i()
            double r7 = r3.doubleValue()
            boolean r3 = java.lang.Double.isNaN(r7)
            if (r3 == 0) goto L642
            int r2 = r27.r()
            int r2 = r2 - r6
            double r2 = (double) r2
        L640:
            r9 = r2
            goto L64f
        L642:
            java.lang.Double r2 = r2.i()
            double r2 = r2.doubleValue()
            double r2 = com.google.android.gms.internal.measurement.z5.a(r2)
            goto L640
        L64f:
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 >= 0) goto L659
            int r2 = r27.r()
            double r2 = (double) r2
            double r9 = r9 + r2
        L659:
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 >= 0) goto L668
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r2 = java.lang.Double.valueOf(r20)
            r0.<init>(r2)
            goto L8a6
        L668:
            int r2 = r27.r()
            double r2 = (double) r2
            double r2 = java.lang.Math.min(r2, r9)
            int r2 = (int) r2
        L672:
            if (r2 < 0) goto L693
            boolean r3 = r1.v(r2)
            if (r3 == 0) goto L690
            com.google.android.gms.internal.measurement.n r3 = r1.p(r2)
            boolean r3 = com.google.android.gms.internal.measurement.z5.z(r3, r0)
            if (r3 == 0) goto L690
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            double r2 = (double) r2
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            r0.<init>(r2)
            goto L8a6
        L690:
            int r2 = r2 + (-1)
            goto L672
        L693:
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r2 = java.lang.Double.valueOf(r20)
            r0.<init>(r2)
            goto L8a6
        L69e:
            r8 = r29
            r0 = r30
            r2 = 1
            com.google.android.gms.internal.measurement.z5.x(r3, r2, r0)
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r8.u(r0)
            boolean r2 = r0 instanceof com.google.android.gms.internal.measurement.o
            if (r2 == 0) goto L6c5
            int r2 = r7.size()
            if (r2 != 0) goto L6bd
            goto L39f
        L6bd:
            com.google.android.gms.internal.measurement.o r0 = (com.google.android.gms.internal.measurement.o) r0
            r2 = 0
            com.google.android.gms.internal.measurement.z5.l(r1, r8, r0, r2, r2)
            goto L39f
        L6c5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r14)
            throw r0
        L6cb:
            r8 = r29
            r0 = r30
            boolean r2 = r30.isEmpty()
            if (r2 == 0) goto L6dc
            com.google.android.gms.internal.measurement.e r0 = new com.google.android.gms.internal.measurement.e
            r0.<init>()
            goto L8a6
        L6dc:
            r2 = 0
            java.lang.Object r3 = r0.get(r2)
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.n) r3
            com.google.android.gms.internal.measurement.n r3 = r8.u(r3)
            java.lang.Double r3 = r3.i()
            double r3 = r3.doubleValue()
            double r3 = com.google.android.gms.internal.measurement.z5.a(r3)
            int r3 = (int) r3
            if (r3 >= 0) goto L700
            int r4 = r27.r()
            int r4 = r4 + r3
            int r3 = java.lang.Math.max(r2, r4)
            goto L70a
        L700:
            int r2 = r27.r()
            if (r3 <= r2) goto L70a
            int r3 = r27.r()
        L70a:
            int r2 = r27.r()
            com.google.android.gms.internal.measurement.e r4 = new com.google.android.gms.internal.measurement.e
            r4.<init>()
            int r5 = r30.size()
            r6 = 1
            if (r5 <= r6) goto L7ba
            java.lang.Object r5 = r0.get(r6)
            com.google.android.gms.internal.measurement.n r5 = (com.google.android.gms.internal.measurement.n) r5
            com.google.android.gms.internal.measurement.n r5 = r8.u(r5)
            java.lang.Double r5 = r5.i()
            double r5 = r5.doubleValue()
            double r5 = com.google.android.gms.internal.measurement.z5.a(r5)
            int r5 = (int) r5
            r6 = 0
            int r5 = java.lang.Math.max(r6, r5)
            if (r5 <= 0) goto L74e
            r6 = r3
        L739:
            int r9 = r3 + r5
            int r9 = java.lang.Math.min(r2, r9)
            if (r6 >= r9) goto L74e
            com.google.android.gms.internal.measurement.n r9 = r1.p(r3)
            r4.q(r9)
            r1.t(r3)
            int r6 = r6 + 1
            goto L739
        L74e:
            int r2 = r30.size()
            r5 = 2
            if (r2 <= r5) goto L7b7
            r2 = 2
        L756:
            int r6 = r30.size()
            if (r2 >= r6) goto L7b7
            java.lang.Object r6 = r0.get(r2)
            com.google.android.gms.internal.measurement.n r6 = (com.google.android.gms.internal.measurement.n) r6
            com.google.android.gms.internal.measurement.n r6 = r8.u(r6)
            boolean r9 = r6 instanceof com.google.android.gms.internal.measurement.h
            if (r9 != 0) goto L7af
            int r9 = r3 + r2
            int r9 = r9 - r5
            if (r9 < 0) goto L7a3
            int r10 = r27.r()
            if (r9 < r10) goto L779
        L775:
            r1.u(r9, r6)
            goto L7a0
        L779:
            java.lang.Object r10 = r7.lastKey()
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
        L783:
            if (r10 < r9) goto L775
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            java.lang.Object r11 = r7.get(r11)
            com.google.android.gms.internal.measurement.n r11 = (com.google.android.gms.internal.measurement.n) r11
            if (r11 == 0) goto L79d
            int r12 = r10 + 1
            r1.u(r12, r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            r7.remove(r11)
        L79d:
            int r10 = r10 + (-1)
            goto L783
        L7a0:
            int r2 = r2 + 1
            goto L756
        L7a3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Invalid value index: "
            java.lang.String r2 = a2.a.k(r2, r9)
            r0.<init>(r2)
            throw r0
        L7af:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Failed to parse elements to add"
            r0.<init>(r2)
            throw r0
        L7b7:
            r0 = r4
            goto L8a6
        L7ba:
            if (r3 >= r2) goto L7b7
            com.google.android.gms.internal.measurement.n r0 = r1.p(r3)
            r4.q(r0)
            r0 = 0
            r1.u(r3, r0)
            int r3 = r3 + 1
            goto L7ba
        L7ca:
            r8 = r29
            r0 = r30
            r2 = 1
            com.google.android.gms.internal.measurement.n r0 = com.google.android.gms.internal.measurement.z5.m(r1, r8, r0, r2)
            goto L8a6
        L7d5:
            r8 = r29
            r0 = r30
            r3 = r24
            r2 = 1
            com.google.android.gms.internal.measurement.z5.x(r3, r2, r0)
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r8.u(r0)
            boolean r2 = r0 instanceof com.google.android.gms.internal.measurement.o
            if (r2 == 0) goto L82e
            int r2 = r7.size()
            if (r2 != 0) goto L7fb
            com.google.android.gms.internal.measurement.e r0 = new com.google.android.gms.internal.measurement.e
            r0.<init>()
            goto L8a6
        L7fb:
            com.google.android.gms.internal.measurement.n r2 = r27.h()
            com.google.android.gms.internal.measurement.e r2 = (com.google.android.gms.internal.measurement.e) r2
            com.google.android.gms.internal.measurement.o r0 = (com.google.android.gms.internal.measurement.o) r0
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r4 = 0
            com.google.android.gms.internal.measurement.e r0 = com.google.android.gms.internal.measurement.z5.l(r1, r8, r0, r4, r3)
            com.google.android.gms.internal.measurement.e r3 = new com.google.android.gms.internal.measurement.e
            r3.<init>()
            java.util.Iterator r0 = r0.w()
        L813:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L82b
            java.lang.Object r4 = r0.next()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            com.google.android.gms.internal.measurement.n r4 = r2.p(r4)
            r3.q(r4)
            goto L813
        L82b:
            r0 = r3
            goto L8a6
        L82e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r14)
            throw r0
        L834:
            r8 = r29
            r0 = r30
            com.google.android.gms.internal.measurement.n r2 = r27.h()
            com.google.android.gms.internal.measurement.e r2 = (com.google.android.gms.internal.measurement.e) r2
            boolean r3 = r30.isEmpty()
            if (r3 != 0) goto L3aa
            java.util.Iterator r0 = r30.iterator()
        L848:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L3aa
            java.lang.Object r3 = r0.next()
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.n) r3
            com.google.android.gms.internal.measurement.n r3 = r8.u(r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.h
            if (r4 != 0) goto L88b
            int r4 = r2.r()
            boolean r5 = r3 instanceof com.google.android.gms.internal.measurement.e
            if (r5 == 0) goto L887
            com.google.android.gms.internal.measurement.e r3 = (com.google.android.gms.internal.measurement.e) r3
            java.util.Iterator r5 = r3.w()
        L86a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L848
            java.lang.Object r6 = r5.next()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r7 = r6.intValue()
            int r7 = r7 + r4
            int r6 = r6.intValue()
            com.google.android.gms.internal.measurement.n r6 = r3.p(r6)
            r2.u(r7, r6)
            goto L86a
        L887:
            r2.u(r4, r3)
            goto L848
        L88b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Failed evaluation of arguments"
            r0.<init>(r2)
            throw r0
        L893:
            r0 = r30
            r2 = r22
            r3 = 0
            com.google.android.gms.internal.measurement.z5.x(r2, r3, r0)
            com.google.android.gms.internal.measurement.p r0 = new com.google.android.gms.internal.measurement.p
            r2 = r19
            java.lang.String r2 = r1.s(r2)
            r0.<init>(r2)
        L8a6:
            return r0
    }

    public final com.google.android.gms.internal.measurement.n p(int r2) {
            r1 = this;
            int r0 = r1.r()
            if (r2 >= r0) goto L1e
            boolean r0 = r1.v(r2)
            if (r0 == 0) goto L1b
            java.util.TreeMap r0 = r1.f2802s
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r0.get(r2)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.n) r2
            if (r2 == 0) goto L1b
            return r2
        L1b:
            com.google.android.gms.internal.measurement.t r2 = com.google.android.gms.internal.measurement.n.f3039c
            return r2
        L1e:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Attempting to get element outside of current array"
            r2.<init>(r0)
            throw r2
    }

    public final void q(com.google.android.gms.internal.measurement.n r2) {
            r1 = this;
            int r0 = r1.r()
            r1.u(r0, r2)
            return
    }

    public final int r() {
            r2 = this;
            java.util.TreeMap r0 = r2.f2802s
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto La
            r0 = 0
            return r0
        La:
            java.lang.Object r0 = r0.lastKey()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + 1
            return r0
    }

    public final java.lang.String s(java.lang.String r6) {
            r5 = this;
            if (r6 != 0) goto L4
            java.lang.String r6 = ""
        L4:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.TreeMap r1 = r5.f2802s
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L39
            r1 = 0
            r2 = 0
        L13:
            int r3 = r5.r()
            if (r2 >= r3) goto L32
            com.google.android.gms.internal.measurement.n r3 = r5.p(r2)
            r0.append(r6)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.t
            if (r4 != 0) goto L2f
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.l
            if (r4 != 0) goto L2f
            java.lang.String r3 = r3.f()
            r0.append(r3)
        L2f:
            int r2 = r2 + 1
            goto L13
        L32:
            int r6 = r6.length()
            r0.delete(r1, r6)
        L39:
            java.lang.String r6 = r0.toString()
            return r6
    }

    public final void t(int r4) {
            r3 = this;
            java.util.TreeMap r0 = r3.f2802s
            java.lang.Object r1 = r0.lastKey()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r4 > r1) goto L5d
            if (r4 >= 0) goto L11
            goto L5d
        L11:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r0.remove(r2)
            if (r4 != r1) goto L32
            int r4 = r4 + (-1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            boolean r1 = r0.containsKey(r1)
            if (r1 != 0) goto L31
            if (r4 < 0) goto L31
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            com.google.android.gms.internal.measurement.t r1 = com.google.android.gms.internal.measurement.n.f3039c
            r0.put(r4, r1)
        L31:
            return
        L32:
            int r4 = r4 + 1
            java.lang.Object r1 = r0.lastKey()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r4 > r1) goto L5d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Object r1 = r0.get(r1)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            if (r1 == 0) goto L5c
            int r2 = r4 + (-1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r2, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r0.remove(r1)
        L5c:
            goto L32
        L5d:
            return
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = ","
            java.lang.String r0 = r1.s(r0)
            return r0
    }

    public final void u(int r2, com.google.android.gms.internal.measurement.n r3) {
            r1 = this;
            r0 = 32468(0x7ed4, float:4.5497E-41)
            if (r2 > r0) goto L22
            if (r2 < 0) goto L16
            java.util.TreeMap r0 = r1.f2802s
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            if (r3 != 0) goto L12
            r0.remove(r2)
            return
        L12:
            r0.put(r2, r3)
            return
        L16:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Out of bounds index: "
            java.lang.String r2 = a2.a.k(r0, r2)
            r3.<init>(r2)
            throw r3
        L22:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Array too large"
            r2.<init>(r3)
            throw r2
    }

    public final boolean v(int r3) {
            r2 = this;
            if (r3 < 0) goto L19
            java.util.TreeMap r0 = r2.f2802s
            java.lang.Object r1 = r0.lastKey()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r3 > r1) goto L19
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r3 = r0.containsKey(r3)
            return r3
        L19:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Out of bounds index: "
            java.lang.String r3 = a2.a.k(r1, r3)
            r0.<init>(r3)
            throw r0
    }

    public final java.util.Iterator w() {
            r1 = this;
            java.util.TreeMap r0 = r1.f2802s
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    public final java.util.ArrayList x() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r3.r()
            r0.<init>(r1)
            r1 = 0
        La:
            int r2 = r3.r()
            if (r1 >= r2) goto L1a
            com.google.android.gms.internal.measurement.n r2 = r3.p(r1)
            r0.add(r2)
            int r1 = r1 + 1
            goto La
        L1a:
            return r0
    }
}
