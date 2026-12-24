package l0;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements java.util.List, k7.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final l0.s f6180s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f6181t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6182u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6183v;

    public h0(l0.s r2, int r3, int r4) {
            r1 = this;
            java.lang.String r0 = "parentList"
            v4.d.m(r2, r0)
            r1.<init>()
            r1.f6180s = r2
            r1.f6181t = r3
            int r2 = r2.g()
            r1.f6182u = r2
            int r4 = r4 - r3
            r1.f6183v = r4
            return
    }

    @Override // java.util.List
    public final void add(int r2, java.lang.Object r3) {
            r1 = this;
            r1.b()
            int r0 = r1.f6181t
            int r0 = r0 + r2
            l0.s r2 = r1.f6180s
            r2.add(r0, r3)
            int r3 = r1.f6183v
            int r3 = r3 + 1
            r1.f6183v = r3
            int r2 = r2.g()
            r1.f6182u = r2
            return
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(java.lang.Object r3) {
            r2 = this;
            r2.b()
            int r0 = r2.f6183v
            int r1 = r2.f6181t
            int r1 = r1 + r0
            l0.s r0 = r2.f6180s
            r0.add(r1, r3)
            int r3 = r2.f6183v
            r1 = 1
            int r3 = r3 + r1
            r2.f6183v = r3
            int r3 = r0.g()
            r2.f6182u = r3
            return r1
    }

    @Override // java.util.List
    public final boolean addAll(int r3, java.util.Collection r4) {
            r2 = this;
            java.lang.String r0 = "elements"
            v4.d.m(r4, r0)
            r2.b()
            int r0 = r2.f6181t
            int r3 = r3 + r0
            l0.s r0 = r2.f6180s
            boolean r3 = r0.addAll(r3, r4)
            if (r3 == 0) goto L22
            int r1 = r2.f6183v
            int r4 = r4.size()
            int r4 = r4 + r1
            r2.f6183v = r4
            int r4 = r0.g()
            r2.f6182u = r4
        L22:
            return r3
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(java.util.Collection r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            v4.d.m(r2, r0)
            int r0 = r1.f6183v
            boolean r2 = r1.addAll(r0, r2)
            return r2
    }

    public final void b() {
            r2 = this;
            l0.s r0 = r2.f6180s
            int r0 = r0.g()
            int r1 = r2.f6182u
            if (r0 != r1) goto Lb
            return
        Lb:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r11 = this;
            int r0 = r11.f6183v
            if (r0 <= 0) goto L81
            r11.b()
            l0.s r0 = r11.f6180s
            int r1 = r11.f6181t
            int r2 = r11.f6183v
            int r2 = r2 + r1
            r0.getClass()
        L11:
            java.lang.Object r3 = l0.t.f6224a
            monitor-enter(r3)
            l0.r r4 = r0.f6223s     // Catch: java.lang.Throwable -> L7e
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r4, r5)     // Catch: java.lang.Throwable -> L7e
            l0.f0 r4 = l0.o.h(r4)     // Catch: java.lang.Throwable -> L7e
            l0.r r4 = (l0.r) r4     // Catch: java.lang.Throwable -> L7e
            int r5 = r4.f6222d     // Catch: java.lang.Throwable -> L7e
            e0.d r4 = r4.f6221c     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r3)
            v4.d.j(r4)
            f0.f r6 = r4.m()
            java.util.List r7 = r6.subList(r1, r2)
            r7.clear()
            e0.d r6 = r6.f()
            boolean r4 = v4.d.c(r6, r4)
            r7 = 0
            if (r4 != 0) goto L73
            l0.r r4 = r0.f6223s
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r4, r8)
            java.lang.Object r8 = l0.o.f6211b
            monitor-enter(r8)
            l0.i r9 = l0.o.i()     // Catch: java.lang.Throwable -> L6d
            l0.f0 r4 = l0.o.u(r4, r0, r9)     // Catch: java.lang.Throwable -> L6d
            l0.r r4 = (l0.r) r4     // Catch: java.lang.Throwable -> L6d
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L6d
            int r10 = r4.f6222d     // Catch: java.lang.Throwable -> L62
            if (r10 != r5) goto L64
            r4.c(r6)     // Catch: java.lang.Throwable -> L62
            int r5 = r4.f6222d     // Catch: java.lang.Throwable -> L62
            r6 = 1
            int r5 = r5 + r6
            r4.f6222d = r5     // Catch: java.lang.Throwable -> L62
            goto L65
        L62:
            r0 = move-exception
            goto L6f
        L64:
            r6 = 0
        L65:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r8)
            l0.o.m(r9, r0)
            if (r6 == 0) goto L11
            goto L73
        L6d:
            r0 = move-exception
            goto L71
        L6f:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6d
            throw r0     // Catch: java.lang.Throwable -> L6d
        L71:
            monitor-exit(r8)
            throw r0
        L73:
            r11.f6183v = r7
            l0.s r0 = r11.f6180s
            int r0 = r0.g()
            r11.f6182u = r0
            goto L81
        L7e:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L81:
            return
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(java.util.Collection r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            v4.d.m(r3, r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L12
            goto L27
        L12:
            java.util.Iterator r3 = r3.iterator()
        L16:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r3.next()
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L16
            r1 = 0
        L27:
            return r1
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            r1.b()
            int r0 = r1.f6183v
            l0.t.a(r2, r0)
            int r0 = r1.f6181t
            int r0 = r0 + r2
            l0.s r2 = r1.f6180s
            java.lang.Object r2 = r2.get(r0)
            return r2
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r5) {
            r4 = this;
            r4.b()
            int r0 = r4.f6183v
            int r1 = r4.f6181t
            int r0 = r0 + r1
            o7.e r0 = v4.d.v0(r1, r0)
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2b
            r2 = r0
            o7.d r2 = (o7.d) r2
            int r2 = r2.b()
            l0.s r3 = r4.f6180s
            java.lang.Object r3 = r3.get(r2)
            boolean r3 = v4.d.c(r5, r3)
            if (r3 == 0) goto L10
            int r2 = r2 - r1
            return r2
        L2b:
            r5 = -1
            return r5
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.f6183v
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object r4) {
            r3 = this;
            r3.b()
            int r0 = r3.f6183v
            int r1 = r3.f6181t
            int r0 = r0 + r1
            int r0 = r0 + (-1)
        La:
            if (r0 < r1) goto L1d
            l0.s r2 = r3.f6180s
            java.lang.Object r2 = r2.get(r0)
            boolean r2 = v4.d.c(r4, r2)
            if (r2 == 0) goto L1a
            int r0 = r0 - r1
            return r0
        L1a:
            int r0 = r0 + (-1)
            goto La
        L1d:
            r4 = -1
            return r4
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator(int r2) {
            r1 = this;
            r1.b()
            j7.q r0 = new j7.q
            r0.<init>()
            int r2 = r2 + (-1)
            r0.f5713s = r2
            l0.g0 r2 = new l0.g0
            r2.<init>(r0, r1)
            return r2
    }

    @Override // java.util.List
    public final java.lang.Object remove(int r3) {
            r2 = this;
            r2.b()
            int r0 = r2.f6181t
            int r0 = r0 + r3
            l0.s r3 = r2.f6180s
            java.lang.Object r0 = r3.remove(r0)
            int r1 = r2.f6183v
            int r1 = r1 + (-1)
            r2.f6183v = r1
            int r3 = r3.g()
            r2.f6182u = r3
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto Lb
            r0.remove(r1)
            r1 = 1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(java.util.Collection r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            v4.d.m(r4, r0)
            java.util.Iterator r4 = r4.iterator()
            r0 = 0
        La:
            r1 = 0
        Lb:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L1f
            java.lang.Object r2 = r4.next()
            boolean r2 = r3.remove(r2)
            if (r2 != 0) goto L1d
            if (r1 == 0) goto La
        L1d:
            r1 = 1
            goto Lb
        L1f:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(java.util.Collection r14) {
            r13 = this;
            java.lang.String r0 = "elements"
            v4.d.m(r14, r0)
            r13.b()
            l0.s r0 = r13.f6180s
            int r1 = r13.f6181t
            int r2 = r13.f6183v
            int r2 = r2 + r1
            r0.getClass()
            int r3 = r0.size()
        L16:
            java.lang.Object r4 = l0.t.f6224a
            monitor-enter(r4)
            l0.r r5 = r0.f6223s     // Catch: java.lang.Throwable -> L91
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r5, r6)     // Catch: java.lang.Throwable -> L91
            l0.f0 r5 = l0.o.h(r5)     // Catch: java.lang.Throwable -> L91
            l0.r r5 = (l0.r) r5     // Catch: java.lang.Throwable -> L91
            int r6 = r5.f6222d     // Catch: java.lang.Throwable -> L91
            e0.d r5 = r5.f6221c     // Catch: java.lang.Throwable -> L91
            monitor-exit(r4)
            v4.d.j(r5)
            f0.f r7 = r5.m()
            java.util.List r8 = r7.subList(r1, r2)
            r8.retainAll(r14)
            e0.d r7 = r7.f()
            boolean r5 = v4.d.c(r7, r5)
            r8 = 0
            r9 = 1
            if (r5 != 0) goto L79
            l0.r r5 = r0.f6223s
            java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r5, r10)
            java.lang.Object r10 = l0.o.f6211b
            monitor-enter(r10)
            l0.i r11 = l0.o.i()     // Catch: java.lang.Throwable -> L73
            l0.f0 r5 = l0.o.u(r5, r0, r11)     // Catch: java.lang.Throwable -> L73
            l0.r r5 = (l0.r) r5     // Catch: java.lang.Throwable -> L73
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L73
            int r12 = r5.f6222d     // Catch: java.lang.Throwable -> L68
            if (r12 != r6) goto L6a
            r5.c(r7)     // Catch: java.lang.Throwable -> L68
            int r6 = r5.f6222d     // Catch: java.lang.Throwable -> L68
            int r6 = r6 + r9
            r5.f6222d = r6     // Catch: java.lang.Throwable -> L68
            r5 = 1
            goto L6b
        L68:
            r14 = move-exception
            goto L75
        L6a:
            r5 = 0
        L6b:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L73
            monitor-exit(r10)
            l0.o.m(r11, r0)
            if (r5 == 0) goto L16
            goto L79
        L73:
            r14 = move-exception
            goto L77
        L75:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L73
            throw r14     // Catch: java.lang.Throwable -> L73
        L77:
            monitor-exit(r10)
            throw r14
        L79:
            int r14 = r0.size()
            int r3 = r3 - r14
            if (r3 <= 0) goto L8d
            l0.s r14 = r13.f6180s
            int r14 = r14.g()
            r13.f6182u = r14
            int r14 = r13.f6183v
            int r14 = r14 - r3
            r13.f6183v = r14
        L8d:
            if (r3 <= 0) goto L90
            r8 = 1
        L90:
            return r8
        L91:
            r14 = move-exception
            monitor-exit(r4)
            throw r14
    }

    @Override // java.util.List
    public final java.lang.Object set(int r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f6183v
            l0.t.a(r2, r0)
            r1.b()
            int r0 = r1.f6181t
            int r2 = r2 + r0
            l0.s r0 = r1.f6180s
            java.lang.Object r2 = r0.set(r2, r3)
            int r3 = r0.g()
            r1.f6182u = r3
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
            r1 = this;
            int r0 = r1.f6183v
            return r0
    }

    @Override // java.util.List
    public final java.util.List subList(int r3, int r4) {
            r2 = this;
            if (r3 < 0) goto L17
            if (r3 > r4) goto L17
            int r0 = r2.f6183v
            if (r4 > r0) goto L17
            r2.b()
            l0.h0 r0 = new l0.h0
            int r1 = r2.f6181t
            int r3 = r3 + r1
            int r4 = r4 + r1
            l0.s r1 = r2.f6180s
            r0.<init>(r1, r3, r4)
            return r0
        L17:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Failed requirement."
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    @Override // java.util.List, java.util.Collection
    public final java.lang.Object[] toArray() {
            r1 = this;
            java.lang.Object[] r0 = j7.h.v(r1)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final java.lang.Object[] toArray(java.lang.Object[] r2) {
            r1 = this;
            java.lang.String r0 = "array"
            v4.d.m(r2, r0)
            java.lang.Object[] r2 = j7.h.w(r1, r2)
            return r2
    }
}
