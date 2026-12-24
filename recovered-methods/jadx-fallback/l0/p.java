package l0;

/* JADX INFO: loaded from: classes.dex */
public final class p extends l0.q {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f6219t;

    public p(l0.v r3, int r4) {
            r2 = this;
            r2.f6219t = r4
            r0 = 1
            java.lang.String r1 = "map"
            if (r4 == r0) goto L18
            r0 = 2
            if (r4 == r0) goto L11
            v4.d.m(r3, r1)
            r2.<init>(r3)
            return
        L11:
            v4.d.m(r3, r1)
            r2.<init>(r3)
            return
        L18:
            v4.d.m(r3, r1)
            r2.<init>(r3)
            return
    }

    private boolean d(java.util.Collection r12) {
            r11 = this;
            java.lang.String r0 = "elements"
            v4.d.m(r12, r0)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            int r0 = r7.e.y0(r12)
            int r0 = w4.c6.s(r0)
            r1 = 16
            if (r0 >= r1) goto L15
            r0 = 16
        L15:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>(r0)
            java.util.Iterator r12 = r12.iterator()
        L1e:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r12.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r1.put(r2, r0)
            goto L1e
        L36:
            l0.v r12 = r11.f6220s
            r0 = 0
            r2 = 0
        L3a:
            java.lang.Object r3 = l0.w.f6231a
            monitor-enter(r3)
            l0.u r4 = r12.f6227s     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r4, r5)     // Catch: java.lang.Throwable -> Ld8
            l0.f0 r4 = l0.o.h(r4)     // Catch: java.lang.Throwable -> Ld8
            l0.u r4 = (l0.u) r4     // Catch: java.lang.Throwable -> Ld8
            e0.e r5 = r4.f6225c     // Catch: java.lang.Throwable -> Ld8
            int r4 = r4.f6226d     // Catch: java.lang.Throwable -> Ld8
            monitor-exit(r3)
            v4.d.j(r5)
            r3 = r5
            g0.c r3 = (g0.c) r3
            g0.e r6 = new g0.e
            r6.<init>(r3)
            l0.p r3 = r12.f6228t
            java.util.Iterator r3 = r3.iterator()
        L60:
            r7 = r3
            l0.d0 r7 = (l0.d0) r7
            boolean r7 = r7.hasNext()
            r8 = 1
            if (r7 == 0) goto L98
            r7 = r3
            l0.c0 r7 = (l0.c0) r7
            java.lang.Object r7 = r7.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r9 = r7.getKey()
            boolean r9 = r1.containsKey(r9)
            if (r9 == 0) goto L8f
            java.lang.Object r9 = r7.getKey()
            java.lang.Object r9 = r1.get(r9)
            java.lang.Object r10 = r7.getValue()
            boolean r9 = v4.d.c(r9, r10)
            if (r9 != 0) goto L60
        L8f:
            java.lang.Object r2 = r7.getKey()
            r6.remove(r2)
            r2 = 1
            goto L60
        L98:
            g0.c r3 = r6.a()
            boolean r5 = v4.d.c(r3, r5)
            if (r5 != 0) goto Ld7
            l0.u r5 = r12.f6227s
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r5, r6)
            java.lang.Object r6 = l0.o.f6211b
            monitor-enter(r6)
            l0.i r7 = l0.o.i()     // Catch: java.lang.Throwable -> Ld1
            l0.f0 r5 = l0.o.u(r5, r12, r7)     // Catch: java.lang.Throwable -> Ld1
            l0.u r5 = (l0.u) r5     // Catch: java.lang.Throwable -> Ld1
            java.lang.Object r9 = l0.w.f6231a     // Catch: java.lang.Throwable -> Ld1
            monitor-enter(r9)     // Catch: java.lang.Throwable -> Ld1
            int r10 = r5.f6226d     // Catch: java.lang.Throwable -> Lc6
            if (r10 != r4) goto Lc8
            r5.c(r3)     // Catch: java.lang.Throwable -> Lc6
            int r3 = r5.f6226d     // Catch: java.lang.Throwable -> Lc6
            int r3 = r3 + r8
            r5.f6226d = r3     // Catch: java.lang.Throwable -> Lc6
            goto Lc9
        Lc6:
            r12 = move-exception
            goto Ld3
        Lc8:
            r8 = 0
        Lc9:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Ld1
            monitor-exit(r6)
            l0.o.m(r7, r12)
            if (r8 == 0) goto L3a
            goto Ld7
        Ld1:
            r12 = move-exception
            goto Ld5
        Ld3:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Ld1
            throw r12     // Catch: java.lang.Throwable -> Ld1
        Ld5:
            monitor-exit(r6)
            throw r12
        Ld7:
            return r2
        Ld8:
            r12 = move-exception
            monitor-exit(r3)
            throw r12
    }

    private boolean f(java.util.Collection r12) {
            r11 = this;
            java.lang.String r0 = "elements"
            v4.d.m(r12, r0)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Set r12 = z6.o.V0(r12)
            l0.v r0 = r11.f6220s
            r1 = 0
            r2 = 0
        Lf:
            java.lang.Object r3 = l0.w.f6231a
            monitor-enter(r3)
            l0.u r4 = r0.f6227s     // Catch: java.lang.Throwable -> L9c
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r4, r5)     // Catch: java.lang.Throwable -> L9c
            l0.f0 r4 = l0.o.h(r4)     // Catch: java.lang.Throwable -> L9c
            l0.u r4 = (l0.u) r4     // Catch: java.lang.Throwable -> L9c
            e0.e r5 = r4.f6225c     // Catch: java.lang.Throwable -> L9c
            int r4 = r4.f6226d     // Catch: java.lang.Throwable -> L9c
            monitor-exit(r3)
            v4.d.j(r5)
            r3 = r5
            g0.c r3 = (g0.c) r3
            g0.e r6 = new g0.e
            r6.<init>(r3)
            l0.p r3 = r0.f6228t
            java.util.Iterator r3 = r3.iterator()
        L35:
            r7 = r3
            l0.d0 r7 = (l0.d0) r7
            boolean r7 = r7.hasNext()
            r8 = 1
            if (r7 == 0) goto L5c
            r7 = r3
            l0.c0 r7 = (l0.c0) r7
            java.lang.Object r7 = r7.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r9 = r7.getKey()
            boolean r9 = r12.contains(r9)
            r9 = r9 ^ r8
            if (r9 == 0) goto L35
            java.lang.Object r2 = r7.getKey()
            r6.remove(r2)
            r2 = 1
            goto L35
        L5c:
            g0.c r3 = r6.a()
            boolean r5 = v4.d.c(r3, r5)
            if (r5 != 0) goto L9b
            l0.u r5 = r0.f6227s
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r5, r6)
            java.lang.Object r6 = l0.o.f6211b
            monitor-enter(r6)
            l0.i r7 = l0.o.i()     // Catch: java.lang.Throwable -> L95
            l0.f0 r5 = l0.o.u(r5, r0, r7)     // Catch: java.lang.Throwable -> L95
            l0.u r5 = (l0.u) r5     // Catch: java.lang.Throwable -> L95
            java.lang.Object r9 = l0.w.f6231a     // Catch: java.lang.Throwable -> L95
            monitor-enter(r9)     // Catch: java.lang.Throwable -> L95
            int r10 = r5.f6226d     // Catch: java.lang.Throwable -> L8a
            if (r10 != r4) goto L8c
            r5.c(r3)     // Catch: java.lang.Throwable -> L8a
            int r3 = r5.f6226d     // Catch: java.lang.Throwable -> L8a
            int r3 = r3 + r8
            r5.f6226d = r3     // Catch: java.lang.Throwable -> L8a
            goto L8d
        L8a:
            r12 = move-exception
            goto L97
        L8c:
            r8 = 0
        L8d:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L95
            monitor-exit(r6)
            l0.o.m(r7, r0)
            if (r8 == 0) goto Lf
            goto L9b
        L95:
            r12 = move-exception
            goto L99
        L97:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L95
            throw r12     // Catch: java.lang.Throwable -> L95
        L99:
            monitor-exit(r6)
            throw r12
        L9b:
            return r2
        L9c:
            r12 = move-exception
            monitor-exit(r3)
            throw r12
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            int r1 = r2.f6219t
            switch(r1) {
                case 0: goto L1c;
                case 1: goto L11;
                default: goto L6;
            }
        L6:
            switch(r1) {
                case 1: goto Ld;
                default: goto L9;
            }
        L9:
            l0.w.a()
            throw r0
        Ld:
            l0.w.a()
            throw r0
        L11:
            switch(r1) {
                case 1: goto L18;
                default: goto L14;
            }
        L14:
            l0.w.a()
            throw r0
        L18:
            l0.w.a()
            throw r0
        L1c:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.String r1 = "element"
            v4.d.m(r3, r1)
            l0.w.a()
            throw r0
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean addAll(java.util.Collection r3) {
            r2 = this;
            int r0 = r2.f6219t
            r1 = 0
            switch(r0) {
                case 0: goto Le;
                case 1: goto La;
                default: goto L6;
            }
        L6:
            r2.b(r3)
            throw r1
        La:
            r2.b(r3)
            throw r1
        Le:
            r2.b(r3)
            throw r1
    }

    public final void b(java.util.Collection r4) {
            r3 = this;
            r0 = 0
            int r1 = r3.f6219t
            java.lang.String r2 = "elements"
            switch(r1) {
                case 0: goto L16;
                case 1: goto Lf;
                default: goto L8;
            }
        L8:
            v4.d.m(r4, r2)
            l0.w.a()
            throw r0
        Lf:
            v4.d.m(r4, r2)
            l0.w.a()
            throw r0
        L16:
            v4.d.m(r4, r2)
            l0.w.a()
            throw r0
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f6219t
            l0.v r1 = r2.f6220s
            switch(r0) {
                case 0: goto L11;
                case 1: goto Lc;
                default: goto L7;
            }
        L7:
            boolean r3 = r1.containsValue(r3)
            return r3
        Lc:
            boolean r3 = r1.containsKey(r3)
            return r3
        L11:
            boolean r0 = r3 instanceof java.util.Map.Entry
            if (r0 == 0) goto L35
            boolean r0 = r3 instanceof k7.a
            if (r0 == 0) goto L1d
            boolean r0 = r3 instanceof k7.c
            if (r0 == 0) goto L35
        L1d:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.String r0 = "element"
            v4.d.m(r3, r0)
            java.lang.Object r0 = r3.getKey()
            java.lang.Object r0 = r1.get(r0)
            java.lang.Object r3 = r3.getValue()
            boolean r3 = v4.d.c(r0, r3)
            goto L36
        L35:
            r3 = 0
        L36:
            return r3
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(java.util.Collection r6) {
            r5 = this;
            int r0 = r5.f6219t
            l0.v r1 = r5.f6220s
            r2 = 0
            r3 = 1
            java.lang.String r4 = "elements"
            switch(r0) {
                case 0: goto L55;
                case 1: goto L30;
                default: goto Lb;
            }
        Lb:
            v4.d.m(r6, r4)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1b
        L19:
            r2 = 1
            goto L2f
        L1b:
            java.util.Iterator r6 = r6.iterator()
        L1f:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L19
            java.lang.Object r0 = r6.next()
            boolean r0 = r1.containsValue(r0)
            if (r0 != 0) goto L1f
        L2f:
            return r2
        L30:
            v4.d.m(r6, r4)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L40
        L3e:
            r2 = 1
            goto L54
        L40:
            java.util.Iterator r6 = r6.iterator()
        L44:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r6.next()
            boolean r0 = r1.containsKey(r0)
            if (r0 != 0) goto L44
        L54:
            return r2
        L55:
            v4.d.m(r6, r4)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L65
        L63:
            r2 = 1
            goto L7b
        L65:
            java.util.Iterator r6 = r6.iterator()
        L69:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            boolean r0 = r5.contains(r0)
            if (r0 != 0) goto L69
        L7b:
            return r2
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r4 = this;
            int r0 = r4.f6219t
            l0.v r1 = r4.f6220s
            switch(r0) {
                case 0: goto L35;
                case 1: goto L1e;
                default: goto L7;
            }
        L7:
            l0.c0 r0 = new l0.c0
            l0.u r2 = r1.a()
            e0.e r2 = r2.f6225c
            java.util.Set r2 = r2.entrySet()
            e0.c r2 = (e0.c) r2
            java.util.Iterator r2 = r2.iterator()
            r3 = 2
            r0.<init>(r1, r2, r3)
            return r0
        L1e:
            l0.c0 r0 = new l0.c0
            l0.u r2 = r1.a()
            e0.e r2 = r2.f6225c
            java.util.Set r2 = r2.entrySet()
            e0.c r2 = (e0.c) r2
            java.util.Iterator r2 = r2.iterator()
            r3 = 1
            r0.<init>(r1, r2, r3)
            return r0
        L35:
            l0.c0 r0 = new l0.c0
            l0.u r2 = r1.a()
            e0.e r2 = r2.f6225c
            java.util.Set r2 = r2.entrySet()
            e0.c r2 = (e0.c) r2
            java.util.Iterator r2 = r2.iterator()
            r3 = 0
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.f6219t
            r1 = 0
            r2 = 1
            l0.v r3 = r6.f6220s
            switch(r0) {
                case 0: goto L43;
                case 1: goto L3b;
                default: goto L9;
            }
        L9:
            l0.p r0 = r3.f6228t
            java.util.Iterator r0 = r0.iterator()
        Lf:
            r4 = r0
            l0.d0 r4 = (l0.d0) r4
            boolean r4 = r4.hasNext()
            if (r4 == 0) goto L2d
            r4 = r0
            l0.c0 r4 = (l0.c0) r4
            java.lang.Object r4 = r4.next()
            r5 = r4
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r5 = r5.getValue()
            boolean r5 = v4.d.c(r5, r7)
            if (r5 == 0) goto Lf
            goto L2e
        L2d:
            r4 = 0
        L2e:
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            if (r4 == 0) goto L3a
            java.lang.Object r7 = r4.getKey()
            r3.remove(r7)
            r1 = 1
        L3a:
            return r1
        L3b:
            java.lang.Object r7 = r3.remove(r7)
            if (r7 == 0) goto L42
            r1 = 1
        L42:
            return r1
        L43:
            boolean r0 = r7 instanceof java.util.Map.Entry
            if (r0 == 0) goto L61
            boolean r0 = r7 instanceof k7.a
            if (r0 == 0) goto L4f
            boolean r0 = r7 instanceof k7.c
            if (r0 == 0) goto L61
        L4f:
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.String r0 = "element"
            v4.d.m(r7, r0)
            java.lang.Object r7 = r7.getKey()
            java.lang.Object r7 = r3.remove(r7)
            if (r7 == 0) goto L61
            r1 = 1
        L61:
            return r1
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(java.util.Collection r12) {
            r11 = this;
            int r0 = r11.f6219t
            r1 = 1
            r2 = 0
            switch(r0) {
                case 0: goto Lc7;
                case 1: goto La4;
                default: goto L7;
            }
        L7:
            java.lang.String r0 = "elements"
            v4.d.m(r12, r0)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Set r12 = z6.o.V0(r12)
            l0.v r0 = r11.f6220s
            r3 = 0
        L15:
            java.lang.Object r4 = l0.w.f6231a
            monitor-enter(r4)
            l0.u r5 = r0.f6227s     // Catch: java.lang.Throwable -> La1
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r5, r6)     // Catch: java.lang.Throwable -> La1
            l0.f0 r5 = l0.o.h(r5)     // Catch: java.lang.Throwable -> La1
            l0.u r5 = (l0.u) r5     // Catch: java.lang.Throwable -> La1
            e0.e r6 = r5.f6225c     // Catch: java.lang.Throwable -> La1
            int r5 = r5.f6226d     // Catch: java.lang.Throwable -> La1
            monitor-exit(r4)
            v4.d.j(r6)
            r4 = r6
            g0.c r4 = (g0.c) r4
            g0.e r7 = new g0.e
            r7.<init>(r4)
            l0.p r4 = r0.f6228t
            java.util.Iterator r4 = r4.iterator()
        L3b:
            r8 = r4
            l0.d0 r8 = (l0.d0) r8
            boolean r8 = r8.hasNext()
            if (r8 == 0) goto L60
            r8 = r4
            l0.c0 r8 = (l0.c0) r8
            java.lang.Object r8 = r8.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r9 = r8.getValue()
            boolean r9 = r12.contains(r9)
            if (r9 == 0) goto L3b
            java.lang.Object r3 = r8.getKey()
            r7.remove(r3)
            r3 = 1
            goto L3b
        L60:
            g0.c r4 = r7.a()
            boolean r6 = v4.d.c(r4, r6)
            if (r6 != 0) goto La0
            l0.u r6 = r0.f6227s
            java.lang.String r7 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r6, r7)
            java.lang.Object r7 = l0.o.f6211b
            monitor-enter(r7)
            l0.i r8 = l0.o.i()     // Catch: java.lang.Throwable -> L9a
            l0.f0 r6 = l0.o.u(r6, r0, r8)     // Catch: java.lang.Throwable -> L9a
            l0.u r6 = (l0.u) r6     // Catch: java.lang.Throwable -> L9a
            java.lang.Object r9 = l0.w.f6231a     // Catch: java.lang.Throwable -> L9a
            monitor-enter(r9)     // Catch: java.lang.Throwable -> L9a
            int r10 = r6.f6226d     // Catch: java.lang.Throwable -> L8f
            if (r10 != r5) goto L91
            r6.c(r4)     // Catch: java.lang.Throwable -> L8f
            int r4 = r6.f6226d     // Catch: java.lang.Throwable -> L8f
            int r4 = r4 + r1
            r6.f6226d = r4     // Catch: java.lang.Throwable -> L8f
            r4 = 1
            goto L92
        L8f:
            r12 = move-exception
            goto L9c
        L91:
            r4 = 0
        L92:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L9a
            monitor-exit(r7)
            l0.o.m(r8, r0)
            if (r4 == 0) goto L15
            goto La0
        L9a:
            r12 = move-exception
            goto L9e
        L9c:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L9a
            throw r12     // Catch: java.lang.Throwable -> L9a
        L9e:
            monitor-exit(r7)
            throw r12
        La0:
            return r3
        La1:
            r12 = move-exception
            monitor-exit(r4)
            throw r12
        La4:
            java.lang.String r0 = "elements"
            v4.d.m(r12, r0)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        Laf:
            r0 = 0
        Lb0:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto Lc6
            java.lang.Object r3 = r12.next()
            l0.v r4 = r11.f6220s
            java.lang.Object r3 = r4.remove(r3)
            if (r3 != 0) goto Lc4
            if (r0 == 0) goto Laf
        Lc4:
            r0 = 1
            goto Lb0
        Lc6:
            return r0
        Lc7:
            java.lang.String r0 = "elements"
            v4.d.m(r12, r0)
            java.util.Iterator r12 = r12.iterator()
        Ld0:
            r0 = 0
        Ld1:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto Led
            java.lang.Object r3 = r12.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getKey()
            l0.v r4 = r11.f6220s
            java.lang.Object r3 = r4.remove(r3)
            if (r3 != 0) goto Leb
            if (r0 == 0) goto Ld0
        Leb:
            r0 = 1
            goto Ld1
        Led:
            return r0
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(java.util.Collection r12) {
            r11 = this;
            int r0 = r11.f6219t
            switch(r0) {
                case 0: goto La9;
                case 1: goto La4;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = "elements"
            v4.d.m(r12, r0)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Set r12 = z6.o.V0(r12)
            l0.v r0 = r11.f6220s
            r1 = 0
            r2 = 0
        L14:
            java.lang.Object r3 = l0.w.f6231a
            monitor-enter(r3)
            l0.u r4 = r0.f6227s     // Catch: java.lang.Throwable -> La1
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r4, r5)     // Catch: java.lang.Throwable -> La1
            l0.f0 r4 = l0.o.h(r4)     // Catch: java.lang.Throwable -> La1
            l0.u r4 = (l0.u) r4     // Catch: java.lang.Throwable -> La1
            e0.e r5 = r4.f6225c     // Catch: java.lang.Throwable -> La1
            int r4 = r4.f6226d     // Catch: java.lang.Throwable -> La1
            monitor-exit(r3)
            v4.d.j(r5)
            r3 = r5
            g0.c r3 = (g0.c) r3
            g0.e r6 = new g0.e
            r6.<init>(r3)
            l0.p r3 = r0.f6228t
            java.util.Iterator r3 = r3.iterator()
        L3a:
            r7 = r3
            l0.d0 r7 = (l0.d0) r7
            boolean r7 = r7.hasNext()
            r8 = 1
            if (r7 == 0) goto L61
            r7 = r3
            l0.c0 r7 = (l0.c0) r7
            java.lang.Object r7 = r7.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r9 = r7.getValue()
            boolean r9 = r12.contains(r9)
            r9 = r9 ^ r8
            if (r9 == 0) goto L3a
            java.lang.Object r2 = r7.getKey()
            r6.remove(r2)
            r2 = 1
            goto L3a
        L61:
            g0.c r3 = r6.a()
            boolean r5 = v4.d.c(r3, r5)
            if (r5 != 0) goto La0
            l0.u r5 = r0.f6227s
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r5, r6)
            java.lang.Object r6 = l0.o.f6211b
            monitor-enter(r6)
            l0.i r7 = l0.o.i()     // Catch: java.lang.Throwable -> L9a
            l0.f0 r5 = l0.o.u(r5, r0, r7)     // Catch: java.lang.Throwable -> L9a
            l0.u r5 = (l0.u) r5     // Catch: java.lang.Throwable -> L9a
            java.lang.Object r9 = l0.w.f6231a     // Catch: java.lang.Throwable -> L9a
            monitor-enter(r9)     // Catch: java.lang.Throwable -> L9a
            int r10 = r5.f6226d     // Catch: java.lang.Throwable -> L8f
            if (r10 != r4) goto L91
            r5.c(r3)     // Catch: java.lang.Throwable -> L8f
            int r3 = r5.f6226d     // Catch: java.lang.Throwable -> L8f
            int r3 = r3 + r8
            r5.f6226d = r3     // Catch: java.lang.Throwable -> L8f
            goto L92
        L8f:
            r12 = move-exception
            goto L9c
        L91:
            r8 = 0
        L92:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L9a
            monitor-exit(r6)
            l0.o.m(r7, r0)
            if (r8 == 0) goto L14
            goto La0
        L9a:
            r12 = move-exception
            goto L9e
        L9c:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L9a
            throw r12     // Catch: java.lang.Throwable -> L9a
        L9e:
            monitor-exit(r6)
            throw r12
        La0:
            return r2
        La1:
            r12 = move-exception
            monitor-exit(r3)
            throw r12
        La4:
            boolean r12 = r11.f(r12)
            return r12
        La9:
            boolean r12 = r11.d(r12)
            return r12
    }
}
