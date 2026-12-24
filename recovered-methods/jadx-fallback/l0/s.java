package l0;

/* JADX INFO: loaded from: classes.dex */
public final class s implements java.util.List, l0.e0, k7.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public l0.r f6223s;

    @Override // java.util.List
    public final void add(int r8, java.lang.Object r9) {
            r7 = this;
        L0:
            java.lang.Object r0 = l0.t.f6224a
            monitor-enter(r0)
            l0.r r1 = r7.f6223s     // Catch: java.lang.Throwable -> L57
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r1, r2)     // Catch: java.lang.Throwable -> L57
            l0.f0 r1 = l0.o.h(r1)     // Catch: java.lang.Throwable -> L57
            l0.r r1 = (l0.r) r1     // Catch: java.lang.Throwable -> L57
            int r2 = r1.f6222d     // Catch: java.lang.Throwable -> L57
            e0.d r1 = r1.f6221c     // Catch: java.lang.Throwable -> L57
            monitor-exit(r0)
            v4.d.j(r1)
            e0.d r3 = r1.add(r8, r9)
            boolean r1 = v4.d.c(r3, r1)
            if (r1 == 0) goto L23
            goto L50
        L23:
            l0.r r1 = r7.f6223s
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r1, r4)
            java.lang.Object r4 = l0.o.f6211b
            monitor-enter(r4)
            l0.i r5 = l0.o.i()     // Catch: java.lang.Throwable -> L51
            l0.f0 r1 = l0.o.u(r1, r7, r5)     // Catch: java.lang.Throwable -> L51
            l0.r r1 = (l0.r) r1     // Catch: java.lang.Throwable -> L51
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L51
            int r6 = r1.f6222d     // Catch: java.lang.Throwable -> L46
            if (r6 != r2) goto L48
            r1.c(r3)     // Catch: java.lang.Throwable -> L46
            int r2 = r1.f6222d     // Catch: java.lang.Throwable -> L46
            r3 = 1
            int r2 = r2 + r3
            r1.f6222d = r2     // Catch: java.lang.Throwable -> L46
            goto L49
        L46:
            r8 = move-exception
            goto L53
        L48:
            r3 = 0
        L49:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L51
            monitor-exit(r4)
            l0.o.m(r5, r7)
            if (r3 == 0) goto L0
        L50:
            return
        L51:
            r8 = move-exception
            goto L55
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L51
            throw r8     // Catch: java.lang.Throwable -> L51
        L55:
            monitor-exit(r4)
            throw r8
        L57:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(java.lang.Object r10) {
            r9 = this;
        L0:
            java.lang.Object r0 = l0.t.f6224a
            monitor-enter(r0)
            l0.r r1 = r9.f6223s     // Catch: java.lang.Throwable -> L59
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r1, r2)     // Catch: java.lang.Throwable -> L59
            l0.f0 r1 = l0.o.h(r1)     // Catch: java.lang.Throwable -> L59
            l0.r r1 = (l0.r) r1     // Catch: java.lang.Throwable -> L59
            int r2 = r1.f6222d     // Catch: java.lang.Throwable -> L59
            e0.d r1 = r1.f6221c     // Catch: java.lang.Throwable -> L59
            monitor-exit(r0)
            v4.d.j(r1)
            e0.d r3 = r1.add(r10)
            boolean r1 = v4.d.c(r3, r1)
            r4 = 0
            if (r1 == 0) goto L24
            goto L52
        L24:
            l0.r r1 = r9.f6223s
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r1, r5)
            java.lang.Object r5 = l0.o.f6211b
            monitor-enter(r5)
            l0.i r6 = l0.o.i()     // Catch: java.lang.Throwable -> L53
            l0.f0 r1 = l0.o.u(r1, r9, r6)     // Catch: java.lang.Throwable -> L53
            l0.r r1 = (l0.r) r1     // Catch: java.lang.Throwable -> L53
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L53
            int r7 = r1.f6222d     // Catch: java.lang.Throwable -> L48
            r8 = 1
            if (r7 != r2) goto L4a
            r1.c(r3)     // Catch: java.lang.Throwable -> L48
            int r2 = r1.f6222d     // Catch: java.lang.Throwable -> L48
            int r2 = r2 + r8
            r1.f6222d = r2     // Catch: java.lang.Throwable -> L48
            r4 = 1
            goto L4a
        L48:
            r10 = move-exception
            goto L55
        L4a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L53
            monitor-exit(r5)
            l0.o.m(r6, r9)
            if (r4 == 0) goto L0
            r4 = 1
        L52:
            return r4
        L53:
            r10 = move-exception
            goto L57
        L55:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L53
            throw r10     // Catch: java.lang.Throwable -> L53
        L57:
            monitor-exit(r5)
            throw r10
        L59:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    @Override // java.util.List
    public final boolean addAll(int r2, java.util.Collection r3) {
            r1 = this;
            java.lang.String r0 = "elements"
            v4.d.m(r3, r0)
            r.f r0 = new r.f
            r0.<init>(r2, r3)
            boolean r2 = r1.n(r0)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(java.util.Collection r10) {
            r9 = this;
            java.lang.String r0 = "elements"
            v4.d.m(r10, r0)
        L5:
            java.lang.Object r0 = l0.t.f6224a
            monitor-enter(r0)
            l0.r r1 = r9.f6223s     // Catch: java.lang.Throwable -> L5e
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r1, r2)     // Catch: java.lang.Throwable -> L5e
            l0.f0 r1 = l0.o.h(r1)     // Catch: java.lang.Throwable -> L5e
            l0.r r1 = (l0.r) r1     // Catch: java.lang.Throwable -> L5e
            int r2 = r1.f6222d     // Catch: java.lang.Throwable -> L5e
            e0.d r1 = r1.f6221c     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r0)
            v4.d.j(r1)
            e0.d r3 = r1.addAll(r10)
            boolean r1 = v4.d.c(r3, r1)
            r4 = 0
            if (r1 == 0) goto L29
            goto L57
        L29:
            l0.r r1 = r9.f6223s
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r1, r5)
            java.lang.Object r5 = l0.o.f6211b
            monitor-enter(r5)
            l0.i r6 = l0.o.i()     // Catch: java.lang.Throwable -> L58
            l0.f0 r1 = l0.o.u(r1, r9, r6)     // Catch: java.lang.Throwable -> L58
            l0.r r1 = (l0.r) r1     // Catch: java.lang.Throwable -> L58
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L58
            int r7 = r1.f6222d     // Catch: java.lang.Throwable -> L4d
            r8 = 1
            if (r7 != r2) goto L4f
            r1.c(r3)     // Catch: java.lang.Throwable -> L4d
            int r2 = r1.f6222d     // Catch: java.lang.Throwable -> L4d
            int r2 = r2 + r8
            r1.f6222d = r2     // Catch: java.lang.Throwable -> L4d
            r4 = 1
            goto L4f
        L4d:
            r10 = move-exception
            goto L5a
        L4f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L58
            monitor-exit(r5)
            l0.o.m(r6, r9)
            if (r4 == 0) goto L5
            r4 = 1
        L57:
            return r4
        L58:
            r10 = move-exception
            goto L5c
        L5a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L58
            throw r10     // Catch: java.lang.Throwable -> L58
        L5c:
            monitor-exit(r5)
            throw r10
        L5e:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    @Override // l0.e0
    public final l0.f0 b() {
            r1 = this;
            l0.r r0 = r1.f6223s
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r5 = this;
            l0.r r0 = r5.f6223s
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r0, r1)
            java.lang.Object r1 = l0.o.f6211b
            monitor-enter(r1)
            l0.i r2 = l0.o.i()     // Catch: java.lang.Throwable -> L28
            l0.f0 r0 = l0.o.u(r0, r5, r2)     // Catch: java.lang.Throwable -> L28
            l0.r r0 = (l0.r) r0     // Catch: java.lang.Throwable -> L28
            java.lang.Object r3 = l0.t.f6224a     // Catch: java.lang.Throwable -> L28
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L28
            f0.i r4 = f0.i.f4319t     // Catch: java.lang.Throwable -> L2a
            r0.c(r4)     // Catch: java.lang.Throwable -> L2a
            int r4 = r0.f6222d     // Catch: java.lang.Throwable -> L2a
            int r4 = r4 + 1
            r0.f6222d = r4     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            monitor-exit(r1)
            l0.o.m(r2, r5)
            return
        L28:
            r0 = move-exception
            goto L2d
        L2a:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            throw r0     // Catch: java.lang.Throwable -> L28
        L2d:
            monitor-exit(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            l0.r r0 = r1.h()
            e0.d r0 = r0.f6221c
            boolean r2 = r0.contains(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(java.util.Collection r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            v4.d.m(r2, r0)
            l0.r r0 = r1.h()
            e0.d r0 = r0.f6221c
            boolean r2 = r0.containsAll(r2)
            return r2
    }

    @Override // l0.e0
    public final void d(l0.f0 r2) {
            r1 = this;
            l0.r r0 = r1.f6223s
            r2.f6173b = r0
            l0.r r2 = (l0.r) r2
            r1.f6223s = r2
            return
    }

    @Override // l0.e0
    public final /* synthetic */ l0.f0 f(l0.f0 r1, l0.f0 r2, l0.f0 r3) {
            r0 = this;
            r1 = 0
            return r1
    }

    public final int g() {
            r2 = this;
            l0.r r0 = r2.f6223s
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r0, r1)
            l0.f0 r0 = l0.o.h(r0)
            l0.r r0 = (l0.r) r0
            int r0 = r0.f6222d
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            l0.r r0 = r1.h()
            e0.d r0 = r0.f6221c
            java.lang.Object r2 = r0.get(r2)
            return r2
    }

    public final l0.r h() {
            r2 = this;
            l0.r r0 = r2.f6223s
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r0, r1)
            l0.f0 r0 = l0.o.r(r0, r2)
            l0.r r0 = (l0.r) r0
            return r0
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r2) {
            r1 = this;
            l0.r r0 = r1.h()
            e0.d r0 = r0.f6221c
            int r2 = r0.indexOf(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
            r1 = this;
            l0.r r0 = r1.h()
            e0.d r0 = r0.f6221c
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r1 = this;
            java.util.ListIterator r0 = r1.listIterator()
            return r0
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            l0.r r0 = r1.h()
            e0.d r0 = r0.f6221c
            int r2 = r0.lastIndexOf(r2)
            return r2
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator() {
            r2 = this;
            l0.a0 r0 = new l0.a0
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator(int r2) {
            r1 = this;
            l0.a0 r0 = new l0.a0
            r0.<init>(r1, r2)
            return r0
    }

    public final boolean n(i7.c r9) {
            r8 = this;
        L0:
            java.lang.Object r0 = l0.t.f6224a
            monitor-enter(r0)
            l0.r r1 = r8.f6223s     // Catch: java.lang.Throwable -> L65
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r1, r2)     // Catch: java.lang.Throwable -> L65
            l0.f0 r1 = l0.o.h(r1)     // Catch: java.lang.Throwable -> L65
            l0.r r1 = (l0.r) r1     // Catch: java.lang.Throwable -> L65
            int r2 = r1.f6222d     // Catch: java.lang.Throwable -> L65
            e0.d r1 = r1.f6221c     // Catch: java.lang.Throwable -> L65
            monitor-exit(r0)
            v4.d.j(r1)
            f0.f r3 = r1.m()
            java.lang.Object r4 = r9.invoke(r3)
            e0.d r3 = r3.f()
            boolean r1 = v4.d.c(r3, r1)
            if (r1 != 0) goto L5e
            l0.r r1 = r8.f6223s
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r1, r5)
            java.lang.Object r5 = l0.o.f6211b
            monitor-enter(r5)
            l0.i r6 = l0.o.i()     // Catch: java.lang.Throwable -> L58
            l0.f0 r1 = l0.o.u(r1, r8, r6)     // Catch: java.lang.Throwable -> L58
            l0.r r1 = (l0.r) r1     // Catch: java.lang.Throwable -> L58
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L58
            int r7 = r1.f6222d     // Catch: java.lang.Throwable -> L4d
            if (r7 != r2) goto L4f
            r1.c(r3)     // Catch: java.lang.Throwable -> L4d
            int r2 = r1.f6222d     // Catch: java.lang.Throwable -> L4d
            r3 = 1
            int r2 = r2 + r3
            r1.f6222d = r2     // Catch: java.lang.Throwable -> L4d
            goto L50
        L4d:
            r9 = move-exception
            goto L5a
        L4f:
            r3 = 0
        L50:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L58
            monitor-exit(r5)
            l0.o.m(r6, r8)
            if (r3 == 0) goto L0
            goto L5e
        L58:
            r9 = move-exception
            goto L5c
        L5a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L58
            throw r9     // Catch: java.lang.Throwable -> L58
        L5c:
            monitor-exit(r5)
            throw r9
        L5e:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r9 = r4.booleanValue()
            return r9
        L65:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
    }

    @Override // java.util.List
    public final java.lang.Object remove(int r9) {
            r8 = this;
            java.lang.Object r0 = r8.get(r9)
        L4:
            java.lang.Object r1 = l0.t.f6224a
            monitor-enter(r1)
            l0.r r2 = r8.f6223s     // Catch: java.lang.Throwable -> L5b
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r2, r3)     // Catch: java.lang.Throwable -> L5b
            l0.f0 r2 = l0.o.h(r2)     // Catch: java.lang.Throwable -> L5b
            l0.r r2 = (l0.r) r2     // Catch: java.lang.Throwable -> L5b
            int r3 = r2.f6222d     // Catch: java.lang.Throwable -> L5b
            e0.d r2 = r2.f6221c     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r1)
            v4.d.j(r2)
            e0.d r4 = r2.l(r9)
            boolean r2 = v4.d.c(r4, r2)
            if (r2 == 0) goto L27
            goto L54
        L27:
            l0.r r2 = r8.f6223s
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r2, r5)
            java.lang.Object r5 = l0.o.f6211b
            monitor-enter(r5)
            l0.i r6 = l0.o.i()     // Catch: java.lang.Throwable -> L55
            l0.f0 r2 = l0.o.u(r2, r8, r6)     // Catch: java.lang.Throwable -> L55
            l0.r r2 = (l0.r) r2     // Catch: java.lang.Throwable -> L55
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L55
            int r7 = r2.f6222d     // Catch: java.lang.Throwable -> L4a
            if (r7 != r3) goto L4c
            r2.c(r4)     // Catch: java.lang.Throwable -> L4a
            int r3 = r2.f6222d     // Catch: java.lang.Throwable -> L4a
            r4 = 1
            int r3 = r3 + r4
            r2.f6222d = r3     // Catch: java.lang.Throwable -> L4a
            goto L4d
        L4a:
            r9 = move-exception
            goto L57
        L4c:
            r4 = 0
        L4d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L55
            monitor-exit(r5)
            l0.o.m(r6, r8)
            if (r4 == 0) goto L4
        L54:
            return r0
        L55:
            r9 = move-exception
            goto L59
        L57:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L55
            throw r9     // Catch: java.lang.Throwable -> L55
        L59:
            monitor-exit(r5)
            throw r9
        L5b:
            r9 = move-exception
            monitor-exit(r1)
            throw r9
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(java.lang.Object r10) {
            r9 = this;
        L0:
            java.lang.Object r0 = l0.t.f6224a
            monitor-enter(r0)
            l0.r r1 = r9.f6223s     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r1, r2)     // Catch: java.lang.Throwable -> L63
            l0.f0 r1 = l0.o.h(r1)     // Catch: java.lang.Throwable -> L63
            l0.r r1 = (l0.r) r1     // Catch: java.lang.Throwable -> L63
            int r2 = r1.f6222d     // Catch: java.lang.Throwable -> L63
            e0.d r1 = r1.f6221c     // Catch: java.lang.Throwable -> L63
            monitor-exit(r0)
            v4.d.j(r1)
            r3 = r1
            f0.c r3 = (f0.c) r3
            int r4 = r3.indexOf(r10)
            r5 = -1
            if (r4 == r5) goto L26
            e0.d r3 = r3.l(r4)
        L26:
            boolean r1 = v4.d.c(r3, r1)
            r4 = 0
            if (r1 == 0) goto L2e
            goto L5c
        L2e:
            l0.r r1 = r9.f6223s
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r1, r5)
            java.lang.Object r5 = l0.o.f6211b
            monitor-enter(r5)
            l0.i r6 = l0.o.i()     // Catch: java.lang.Throwable -> L5d
            l0.f0 r1 = l0.o.u(r1, r9, r6)     // Catch: java.lang.Throwable -> L5d
            l0.r r1 = (l0.r) r1     // Catch: java.lang.Throwable -> L5d
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5d
            int r7 = r1.f6222d     // Catch: java.lang.Throwable -> L52
            r8 = 1
            if (r7 != r2) goto L54
            r1.c(r3)     // Catch: java.lang.Throwable -> L52
            int r2 = r1.f6222d     // Catch: java.lang.Throwable -> L52
            int r2 = r2 + r8
            r1.f6222d = r2     // Catch: java.lang.Throwable -> L52
            r4 = 1
            goto L54
        L52:
            r10 = move-exception
            goto L5f
        L54:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5d
            monitor-exit(r5)
            l0.o.m(r6, r9)
            if (r4 == 0) goto L0
            r4 = 1
        L5c:
            return r4
        L5d:
            r10 = move-exception
            goto L61
        L5f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5d
            throw r10     // Catch: java.lang.Throwable -> L5d
        L61:
            monitor-exit(r5)
            throw r10
        L63:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(java.util.Collection r10) {
            r9 = this;
            java.lang.String r0 = "elements"
            v4.d.m(r10, r0)
        L5:
            java.lang.Object r0 = l0.t.f6224a
            monitor-enter(r0)
            l0.r r1 = r9.f6223s     // Catch: java.lang.Throwable -> L66
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r1, r2)     // Catch: java.lang.Throwable -> L66
            l0.f0 r1 = l0.o.h(r1)     // Catch: java.lang.Throwable -> L66
            l0.r r1 = (l0.r) r1     // Catch: java.lang.Throwable -> L66
            int r2 = r1.f6222d     // Catch: java.lang.Throwable -> L66
            e0.d r1 = r1.f6221c     // Catch: java.lang.Throwable -> L66
            monitor-exit(r0)
            v4.d.j(r1)
            r3 = r1
            f0.c r3 = (f0.c) r3
            f0.b r4 = new f0.b
            r5 = 0
            r4.<init>(r5, r10)
            e0.d r3 = r3.k(r4)
            boolean r1 = v4.d.c(r3, r1)
            if (r1 == 0) goto L31
            goto L5f
        L31:
            l0.r r1 = r9.f6223s
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r1, r4)
            java.lang.Object r4 = l0.o.f6211b
            monitor-enter(r4)
            l0.i r6 = l0.o.i()     // Catch: java.lang.Throwable -> L60
            l0.f0 r1 = l0.o.u(r1, r9, r6)     // Catch: java.lang.Throwable -> L60
            l0.r r1 = (l0.r) r1     // Catch: java.lang.Throwable -> L60
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L60
            int r7 = r1.f6222d     // Catch: java.lang.Throwable -> L55
            r8 = 1
            if (r7 != r2) goto L57
            r1.c(r3)     // Catch: java.lang.Throwable -> L55
            int r2 = r1.f6222d     // Catch: java.lang.Throwable -> L55
            int r2 = r2 + r8
            r1.f6222d = r2     // Catch: java.lang.Throwable -> L55
            r5 = 1
            goto L57
        L55:
            r10 = move-exception
            goto L62
        L57:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L60
            monitor-exit(r4)
            l0.o.m(r6, r9)
            if (r5 == 0) goto L5
            r5 = 1
        L5f:
            return r5
        L60:
            r10 = move-exception
            goto L64
        L62:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L60
            throw r10     // Catch: java.lang.Throwable -> L60
        L64:
            monitor-exit(r4)
            throw r10
        L66:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(java.util.Collection r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            v4.d.m(r3, r0)
            f0.b r0 = new f0.b
            r1 = 2
            r0.<init>(r1, r3)
            boolean r3 = r2.n(r0)
            return r3
    }

    @Override // java.util.List
    public final java.lang.Object set(int r9, java.lang.Object r10) {
            r8 = this;
            java.lang.Object r0 = r8.get(r9)
        L4:
            java.lang.Object r1 = l0.t.f6224a
            monitor-enter(r1)
            l0.r r2 = r8.f6223s     // Catch: java.lang.Throwable -> L5b
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r2, r3)     // Catch: java.lang.Throwable -> L5b
            l0.f0 r2 = l0.o.h(r2)     // Catch: java.lang.Throwable -> L5b
            l0.r r2 = (l0.r) r2     // Catch: java.lang.Throwable -> L5b
            int r3 = r2.f6222d     // Catch: java.lang.Throwable -> L5b
            e0.d r2 = r2.f6221c     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r1)
            v4.d.j(r2)
            e0.d r4 = r2.set(r9, r10)
            boolean r2 = v4.d.c(r4, r2)
            if (r2 == 0) goto L27
            goto L54
        L27:
            l0.r r2 = r8.f6223s
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            v4.d.k(r2, r5)
            java.lang.Object r5 = l0.o.f6211b
            monitor-enter(r5)
            l0.i r6 = l0.o.i()     // Catch: java.lang.Throwable -> L55
            l0.f0 r2 = l0.o.u(r2, r8, r6)     // Catch: java.lang.Throwable -> L55
            l0.r r2 = (l0.r) r2     // Catch: java.lang.Throwable -> L55
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L55
            int r7 = r2.f6222d     // Catch: java.lang.Throwable -> L4a
            if (r7 != r3) goto L4c
            r2.c(r4)     // Catch: java.lang.Throwable -> L4a
            int r3 = r2.f6222d     // Catch: java.lang.Throwable -> L4a
            r4 = 1
            int r3 = r3 + r4
            r2.f6222d = r3     // Catch: java.lang.Throwable -> L4a
            goto L4d
        L4a:
            r9 = move-exception
            goto L57
        L4c:
            r4 = 0
        L4d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L55
            monitor-exit(r5)
            l0.o.m(r6, r8)
            if (r4 == 0) goto L4
        L54:
            return r0
        L55:
            r9 = move-exception
            goto L59
        L57:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L55
            throw r9     // Catch: java.lang.Throwable -> L55
        L59:
            monitor-exit(r5)
            throw r9
        L5b:
            r9 = move-exception
            monitor-exit(r1)
            throw r9
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
            r1 = this;
            l0.r r0 = r1.h()
            e0.d r0 = r0.f6221c
            int r0 = r0.size()
            return r0
    }

    @Override // java.util.List
    public final java.util.List subList(int r2, int r3) {
            r1 = this;
            if (r2 < 0) goto L10
            if (r2 > r3) goto L10
            int r0 = r1.size()
            if (r3 > r0) goto L10
            l0.h0 r0 = new l0.h0
            r0.<init>(r1, r2, r3)
            return r0
        L10:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Failed requirement."
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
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
