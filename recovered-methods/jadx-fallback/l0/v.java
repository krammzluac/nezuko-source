package l0;

/* JADX INFO: loaded from: classes.dex */
public final class v implements java.util.Map, l0.e0, k7.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public l0.u f6227s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final l0.p f6228t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final l0.p f6229u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final l0.p f6230v;

    public v() {
            r2 = this;
            r2.<init>()
            l0.u r0 = new l0.u
            g0.c r1 = g0.c.f4432u
            g0.c r1 = j6.d.f()
            r0.<init>(r1)
            r2.f6227s = r0
            l0.p r0 = new l0.p
            r1 = 0
            r0.<init>(r2, r1)
            r2.f6228t = r0
            l0.p r0 = new l0.p
            r1 = 1
            r0.<init>(r2, r1)
            r2.f6229u = r0
            l0.p r0 = new l0.p
            r1 = 2
            r0.<init>(r2, r1)
            r2.f6230v = r0
            return
    }

    public final l0.u a() {
            r2 = this;
            l0.u r0 = r2.f6227s
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r0, r1)
            l0.f0 r0 = l0.o.r(r0, r2)
            l0.u r0 = (l0.u) r0
            return r0
    }

    @Override // l0.e0
    public final l0.f0 b() {
            r1 = this;
            l0.u r0 = r1.f6227s
            return r0
    }

    @Override // java.util.Map
    public final void clear() {
            r5 = this;
            l0.u r0 = r5.f6227s
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r0, r1)
            l0.f0 r0 = l0.o.h(r0)
            l0.u r0 = (l0.u) r0
            g0.c r1 = g0.c.f4432u
            g0.c r1 = j6.d.f()
            e0.e r0 = r0.f6225c
            if (r1 == r0) goto L43
            l0.u r0 = r5.f6227s
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r0, r2)
            java.lang.Object r2 = l0.o.f6211b
            monitor-enter(r2)
            l0.i r3 = l0.o.i()     // Catch: java.lang.Throwable -> L3c
            l0.f0 r0 = l0.o.u(r0, r5, r3)     // Catch: java.lang.Throwable -> L3c
            l0.u r0 = (l0.u) r0     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r4 = l0.w.f6231a     // Catch: java.lang.Throwable -> L3c
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L3c
            r0.f6225c = r1     // Catch: java.lang.Throwable -> L3e
            int r1 = r0.f6226d     // Catch: java.lang.Throwable -> L3e
            int r1 = r1 + 1
            r0.f6226d = r1     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r2)
            l0.o.m(r3, r5)
            goto L43
        L3c:
            r0 = move-exception
            goto L41
        L3e:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r0     // Catch: java.lang.Throwable -> L3c
        L41:
            monitor-exit(r2)
            throw r0
        L43:
            return
    }

    @Override // java.util.Map
    public final boolean containsKey(java.lang.Object r2) {
            r1 = this;
            l0.u r0 = r1.a()
            e0.e r0 = r0.f6225c
            boolean r2 = r0.containsKey(r2)
            return r2
    }

    @Override // java.util.Map
    public final boolean containsValue(java.lang.Object r2) {
            r1 = this;
            l0.u r0 = r1.a()
            e0.e r0 = r0.f6225c
            boolean r2 = r0.containsValue(r2)
            return r2
    }

    @Override // l0.e0
    public final void d(l0.f0 r1) {
            r0 = this;
            l0.u r1 = (l0.u) r1
            r0.f6227s = r1
            return
    }

    @Override // java.util.Map
    public final java.util.Set entrySet() {
            r1 = this;
            l0.p r0 = r1.f6228t
            return r0
    }

    @Override // l0.e0
    public final /* synthetic */ l0.f0 f(l0.f0 r1, l0.f0 r2, l0.f0 r3) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // java.util.Map
    public final java.lang.Object get(java.lang.Object r2) {
            r1 = this;
            l0.u r0 = r1.a()
            e0.e r0 = r0.f6225c
            java.lang.Object r2 = r0.get(r2)
            return r2
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
            r1 = this;
            l0.u r0 = r1.a()
            e0.e r0 = r0.f6225c
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.Map
    public final java.util.Set keySet() {
            r1 = this;
            l0.p r0 = r1.f6229u
            return r0
    }

    @Override // java.util.Map
    public final java.lang.Object put(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
        L0:
            java.lang.Object r0 = l0.w.f6231a
            monitor-enter(r0)
            l0.u r1 = r8.f6227s     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r1, r2)     // Catch: java.lang.Throwable -> L63
            l0.f0 r1 = l0.o.h(r1)     // Catch: java.lang.Throwable -> L63
            l0.u r1 = (l0.u) r1     // Catch: java.lang.Throwable -> L63
            e0.e r2 = r1.f6225c     // Catch: java.lang.Throwable -> L63
            int r1 = r1.f6226d     // Catch: java.lang.Throwable -> L63
            monitor-exit(r0)
            v4.d.j(r2)
            r3 = r2
            g0.c r3 = (g0.c) r3
            g0.e r4 = new g0.e
            r4.<init>(r3)
            java.lang.Object r3 = r4.put(r9, r10)
            g0.c r4 = r4.a()
            boolean r2 = v4.d.c(r4, r2)
            if (r2 != 0) goto L62
            l0.u r2 = r8.f6227s
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r2, r5)
            java.lang.Object r5 = l0.o.f6211b
            monitor-enter(r5)
            l0.i r6 = l0.o.i()     // Catch: java.lang.Throwable -> L5c
            l0.f0 r2 = l0.o.u(r2, r8, r6)     // Catch: java.lang.Throwable -> L5c
            l0.u r2 = (l0.u) r2     // Catch: java.lang.Throwable -> L5c
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5c
            int r7 = r2.f6226d     // Catch: java.lang.Throwable -> L51
            if (r7 != r1) goto L53
            r2.c(r4)     // Catch: java.lang.Throwable -> L51
            int r1 = r2.f6226d     // Catch: java.lang.Throwable -> L51
            r4 = 1
            int r1 = r1 + r4
            r2.f6226d = r1     // Catch: java.lang.Throwable -> L51
            goto L54
        L51:
            r9 = move-exception
            goto L5e
        L53:
            r4 = 0
        L54:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r5)
            l0.o.m(r6, r8)
            if (r4 == 0) goto L0
            goto L62
        L5c:
            r9 = move-exception
            goto L60
        L5e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            throw r9     // Catch: java.lang.Throwable -> L5c
        L60:
            monitor-exit(r5)
            throw r9
        L62:
            return r3
        L63:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map r8) {
            r7 = this;
            java.lang.String r0 = "from"
            v4.d.m(r8, r0)
        L5:
            java.lang.Object r0 = l0.w.f6231a
            monitor-enter(r0)
            l0.u r1 = r7.f6227s     // Catch: java.lang.Throwable -> L67
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r1, r2)     // Catch: java.lang.Throwable -> L67
            l0.f0 r1 = l0.o.h(r1)     // Catch: java.lang.Throwable -> L67
            l0.u r1 = (l0.u) r1     // Catch: java.lang.Throwable -> L67
            e0.e r2 = r1.f6225c     // Catch: java.lang.Throwable -> L67
            int r1 = r1.f6226d     // Catch: java.lang.Throwable -> L67
            monitor-exit(r0)
            v4.d.j(r2)
            r3 = r2
            g0.c r3 = (g0.c) r3
            g0.e r4 = new g0.e
            r4.<init>(r3)
            r4.putAll(r8)
            g0.c r3 = r4.a()
            boolean r2 = v4.d.c(r3, r2)
            if (r2 != 0) goto L66
            l0.u r2 = r7.f6227s
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r2, r4)
            java.lang.Object r4 = l0.o.f6211b
            monitor-enter(r4)
            l0.i r5 = l0.o.i()     // Catch: java.lang.Throwable -> L60
            l0.f0 r2 = l0.o.u(r2, r7, r5)     // Catch: java.lang.Throwable -> L60
            l0.u r2 = (l0.u) r2     // Catch: java.lang.Throwable -> L60
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L60
            int r6 = r2.f6226d     // Catch: java.lang.Throwable -> L55
            if (r6 != r1) goto L57
            r2.c(r3)     // Catch: java.lang.Throwable -> L55
            int r1 = r2.f6226d     // Catch: java.lang.Throwable -> L55
            r3 = 1
            int r1 = r1 + r3
            r2.f6226d = r1     // Catch: java.lang.Throwable -> L55
            goto L58
        L55:
            r8 = move-exception
            goto L62
        L57:
            r3 = 0
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L60
            monitor-exit(r4)
            l0.o.m(r5, r7)
            if (r3 == 0) goto L5
            goto L66
        L60:
            r8 = move-exception
            goto L64
        L62:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L60
            throw r8     // Catch: java.lang.Throwable -> L60
        L64:
            monitor-exit(r4)
            throw r8
        L66:
            return
        L67:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
    }

    @Override // java.util.Map
    public final java.lang.Object remove(java.lang.Object r9) {
            r8 = this;
        L0:
            java.lang.Object r0 = l0.w.f6231a
            monitor-enter(r0)
            l0.u r1 = r8.f6227s     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r1, r2)     // Catch: java.lang.Throwable -> L63
            l0.f0 r1 = l0.o.h(r1)     // Catch: java.lang.Throwable -> L63
            l0.u r1 = (l0.u) r1     // Catch: java.lang.Throwable -> L63
            e0.e r2 = r1.f6225c     // Catch: java.lang.Throwable -> L63
            int r1 = r1.f6226d     // Catch: java.lang.Throwable -> L63
            monitor-exit(r0)
            v4.d.j(r2)
            r3 = r2
            g0.c r3 = (g0.c) r3
            g0.e r4 = new g0.e
            r4.<init>(r3)
            java.lang.Object r3 = r4.remove(r9)
            g0.c r4 = r4.a()
            boolean r2 = v4.d.c(r4, r2)
            if (r2 != 0) goto L62
            l0.u r2 = r8.f6227s
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            v4.d.k(r2, r5)
            java.lang.Object r5 = l0.o.f6211b
            monitor-enter(r5)
            l0.i r6 = l0.o.i()     // Catch: java.lang.Throwable -> L5c
            l0.f0 r2 = l0.o.u(r2, r8, r6)     // Catch: java.lang.Throwable -> L5c
            l0.u r2 = (l0.u) r2     // Catch: java.lang.Throwable -> L5c
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5c
            int r7 = r2.f6226d     // Catch: java.lang.Throwable -> L51
            if (r7 != r1) goto L53
            r2.c(r4)     // Catch: java.lang.Throwable -> L51
            int r1 = r2.f6226d     // Catch: java.lang.Throwable -> L51
            r4 = 1
            int r1 = r1 + r4
            r2.f6226d = r1     // Catch: java.lang.Throwable -> L51
            goto L54
        L51:
            r9 = move-exception
            goto L5e
        L53:
            r4 = 0
        L54:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r5)
            l0.o.m(r6, r8)
            if (r4 == 0) goto L0
            goto L62
        L5c:
            r9 = move-exception
            goto L60
        L5e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            throw r9     // Catch: java.lang.Throwable -> L5c
        L60:
            monitor-exit(r5)
            throw r9
        L62:
            return r3
        L63:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
    }

    @Override // java.util.Map
    public final int size() {
            r1 = this;
            l0.u r0 = r1.a()
            e0.e r0 = r0.f6225c
            int r0 = r0.size()
            return r0
    }

    @Override // java.util.Map
    public final java.util.Collection values() {
            r1 = this;
            l0.p r0 = r1.f6230v
            return r0
    }
}
