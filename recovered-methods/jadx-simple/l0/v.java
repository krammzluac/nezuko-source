package l0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Map, e0, k7.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u f6227s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p f6228t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p f6229u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final p f6230v;

    public v() {
        g0.c r8 = g0.c.f4432u;
        this.f6227s = new u(j6.d.f());
        this.f6228t = new p(this, 0);
        this.f6229u = new p(this, 1);
        this.f6230v = new p(this, 2);
    }

    public final u a() {
        u r8 = this.f6227s;
        v4.d.k(r8, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (u) o.r(r8, this);
    }

    @Override // l0.e0
    public final f0 b() {
        return this.f6227s;
    }

    @Override // java.util.Map
    public final void clear() {
        u r8 = this.f6227s;
        v4.d.k(r8, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        u r9 = (u) o.h(r8);
        g0.c r10 = g0.c.f4432u;
        g0.c r11 = j6.d.f();
        if (r11 == r9.f6225c) goto L19;
        u r12 = this.f6227s;
        v4.d.k(r12, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r13 = o.f6211b;
        monitor-enter(r13);
        i r14 = o.i();     // Catch: Throwable -> L12
        u r15 = (u) o.u(r12, this, r14);     // Catch: Throwable -> L12
        Object r16 = w.f6231a;     // Catch: Throwable -> L12
        monitor-enter(r16);     // Catch: Throwable -> L12
        r15.f6225c = r11;     // Catch: Throwable -> L14
        r15.f6226d++;     // Catch: Throwable -> L14
        monitor-exit(r16);     // Catch: Throwable -> L12
        monitor-exit(r13);
        o.m(r14, this);
        return;
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object r8) {
        return a().f6225c.containsKey(r8);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object r8) {
        return a().f6225c.containsValue(r8);
    }

    @Override // l0.e0
    public final void d(f0 r8) {
        this.f6227s = (u) r8;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f6228t;
    }

    @Override // l0.e0
    public final /* synthetic */ f0 f(f0 r8, f0 r9, f0 r10) {
        return null;
    }

    @Override // java.util.Map
    public final Object get(Object r8) {
        return a().f6225c.get(r8);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return a().f6225c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f6229u;
    }

    @Override // java.util.Map
    public final Object put(Object r9, Object r10) {
    L2:
        Object r8 = w.f6231a;
        monitor-enter(r8);
        u r11 = this.f6227s;     // Catch: Throwable -> L31
        v4.d.k(r11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L31
        u r12 = (u) o.h(r11);     // Catch: Throwable -> L31
        e0.e r13 = r12.f6225c;     // Catch: Throwable -> L31
        int r14 = r12.f6226d;     // Catch: Throwable -> L31
        monitor-exit(r8);
        v4.d.j(r13);
        g0.e r15 = new g0.e((g0.c) r13);
        Object r16 = r15.put(r9, r10);
        g0.c r17 = r15.a();
        if (v4.d.c(r17, r13) == true) goto L30;
        u r18 = this.f6227s;
        v4.d.k(r18, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r19 = o.f6211b;
        monitor-enter(r19);
        i r20 = o.i();     // Catch: Throwable -> L24
        u r21 = (u) o.u(r18, this, r20);     // Catch: Throwable -> L24
        monitor-enter(r8);     // Catch: Throwable -> L24
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24
    L13:
        if (r21.f6226d != r14) goto L18;
        r21.c(r17);     // Catch: Throwable -> L16
        boolean r22 = true;
        r21.f6226d++;     // Catch: Throwable -> L16
    L19:
        monitor-exit(r8);     // Catch: Throwable -> L24
        monitor-exit(r19);
        o.m(r20, this);
        if (r22 == false) goto L2;
    L18:
        r22 = false;
    L24:
        th = move-exception;
        throw th;
    L30:
        return r16;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public final void putAll(Map r8) {
        v4.d.m(r8, "from");
    L3:
        Object r9 = w.f6231a;
        monitor-enter(r9);
        u r10 = this.f6227s;     // Catch: Throwable -> L32
        v4.d.k(r10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L32
        u r11 = (u) o.h(r10);     // Catch: Throwable -> L32
        e0.e r12 = r11.f6225c;     // Catch: Throwable -> L32
        int r13 = r11.f6226d;     // Catch: Throwable -> L32
        monitor-exit(r9);
        v4.d.j(r12);
        g0.e r14 = new g0.e((g0.c) r12);
        r14.putAll(r8);
        g0.c r15 = r14.a();
        if (v4.d.c(r15, r12) == true) goto L31;
        u r16 = this.f6227s;
        v4.d.k(r16, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r17 = o.f6211b;
        monitor-enter(r17);
        i r18 = o.i();     // Catch: Throwable -> L25
        u r19 = (u) o.u(r16, this, r18);     // Catch: Throwable -> L25
        monitor-enter(r9);     // Catch: Throwable -> L25
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L14:
        if (r19.f6226d != r13) goto L19;
        r19.c(r15);     // Catch: Throwable -> L17
        boolean r20 = true;
        r19.f6226d++;     // Catch: Throwable -> L17
    L20:
        monitor-exit(r9);     // Catch: Throwable -> L25
        monitor-exit(r17);
        o.m(r18, this);
        if (r20 == false) goto L3;
        return;
    L19:
        r20 = false;
    L25:
        th = move-exception;
        throw th;
    L31:
        return;
    L32:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public final Object remove(Object r9) {
    L2:
        Object r8 = w.f6231a;
        monitor-enter(r8);
        u r10 = this.f6227s;     // Catch: Throwable -> L31
        v4.d.k(r10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L31
        u r11 = (u) o.h(r10);     // Catch: Throwable -> L31
        e0.e r12 = r11.f6225c;     // Catch: Throwable -> L31
        int r13 = r11.f6226d;     // Catch: Throwable -> L31
        monitor-exit(r8);
        v4.d.j(r12);
        g0.e r14 = new g0.e((g0.c) r12);
        Object r15 = r14.remove(r9);
        g0.c r16 = r14.a();
        if (v4.d.c(r16, r12) == true) goto L30;
        u r17 = this.f6227s;
        v4.d.k(r17, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r18 = o.f6211b;
        monitor-enter(r18);
        i r19 = o.i();     // Catch: Throwable -> L24
        u r20 = (u) o.u(r17, this, r19);     // Catch: Throwable -> L24
        monitor-enter(r8);     // Catch: Throwable -> L24
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24
    L13:
        if (r20.f6226d != r13) goto L18;
        r20.c(r16);     // Catch: Throwable -> L16
        boolean r21 = true;
        r20.f6226d++;     // Catch: Throwable -> L16
    L19:
        monitor-exit(r8);     // Catch: Throwable -> L24
        monitor-exit(r18);
        o.m(r19, this);
        if (r21 == false) goto L2;
    L18:
        r21 = false;
    L24:
        th = move-exception;
        throw th;
    L30:
        return r15;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public final int size() {
        return a().f6225c.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f6230v;
    }
}
