package l0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class s implements List, e0, k7.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public r f6223s;

    @Override // java.util.List
    public final void add(int r8, Object r9) {
    L2:
        Object r10 = t.f6224a;
        monitor-enter(r10);
        r r11 = this.f6223s;     // Catch: Throwable -> L31
        v4.d.k(r11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L31
        r r12 = (r) o.h(r11);     // Catch: Throwable -> L31
        int r13 = r12.f6222d;     // Catch: Throwable -> L31
        e0.d r14 = r12.f6221c;     // Catch: Throwable -> L31
        monitor-exit(r10);
        v4.d.j(r14);
        e0.d r15 = r14.add(r8, r9);
        if (v4.d.c(r15, r14) == true) goto L24;
        r r16 = this.f6223s;
        v4.d.k(r16, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r17 = o.f6211b;
        monitor-enter(r17);
        i r18 = o.i();     // Catch: Throwable -> L25
        r r19 = (r) o.u(r16, this, r18);     // Catch: Throwable -> L25
        monitor-enter(r10);     // Catch: Throwable -> L25
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L14:
        if (r19.f6222d != r13) goto L19;
        r19.c(r15);     // Catch: Throwable -> L17
        boolean r20 = true;
        r19.f6222d++;     // Catch: Throwable -> L17
    L20:
        monitor-exit(r10);     // Catch: Throwable -> L25
        monitor-exit(r17);
        o.m(r18, this);
        if (r20 == false) goto L2;
        return;
    L19:
        r20 = false;
    L25:
        th = move-exception;
        throw th;
    L24:
        return;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List
    public final boolean addAll(int r8, Collection r9) {
        v4.d.m(r9, "elements");
        return n(new r.f(r8, r9));
    }

    @Override // l0.e0
    public final f0 b() {
        return this.f6223s;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        r r8 = this.f6223s;
        v4.d.k(r8, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r9 = o.f6211b;
        monitor-enter(r9);
        i r10 = o.i();     // Catch: Throwable -> L11
        r r11 = (r) o.u(r8, this, r10);     // Catch: Throwable -> L11
        Object r12 = t.f6224a;     // Catch: Throwable -> L11
        monitor-enter(r12);     // Catch: Throwable -> L11
        r11.c(f0.i.f4319t);     // Catch: Throwable -> L13
        r11.f6222d++;     // Catch: Throwable -> L13
        monitor-exit(r12);     // Catch: Throwable -> L11
        monitor-exit(r9);
        o.m(r10, this);
        return;
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object r8) {
        return h().f6221c.contains(r8);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection r8) {
        v4.d.m(r8, "elements");
        return h().f6221c.containsAll(r8);
    }

    @Override // l0.e0
    public final void d(f0 r8) {
        r8.f6173b = this.f6223s;
        this.f6223s = (r) r8;
    }

    @Override // l0.e0
    public final /* synthetic */ f0 f(f0 r8, f0 r9, f0 r10) {
        return null;
    }

    public final int g() {
        r r8 = this.f6223s;
        v4.d.k(r8, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((r) o.h(r8)).f6222d;
    }

    @Override // java.util.List
    public final Object get(int r8) {
        return h().f6221c.get(r8);
    }

    public final r h() {
        r r8 = this.f6223s;
        v4.d.k(r8, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (r) o.r(r8, this);
    }

    @Override // java.util.List
    public final int indexOf(Object r8) {
        return h().f6221c.indexOf(r8);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return h().f6221c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object r8) {
        return h().f6221c.lastIndexOf(r8);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new a0(this, 0);
    }

    public final boolean n(i7.c r9) {
    L2:
        Object r8 = t.f6224a;
        monitor-enter(r8);
        r r10 = this.f6223s;     // Catch: Throwable -> L32
        v4.d.k(r10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L32
        r r11 = (r) o.h(r10);     // Catch: Throwable -> L32
        int r12 = r11.f6222d;     // Catch: Throwable -> L32
        e0.d r13 = r11.f6221c;     // Catch: Throwable -> L32
        monitor-exit(r8);
        v4.d.j(r13);
        f0.f r14 = r13.m();
        Object r15 = r9.invoke(r14);
        e0.d r16 = r14.f();
        if (v4.d.c(r16, r13) == true) goto L31;
        r r17 = this.f6223s;
        v4.d.k(r17, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r18 = o.f6211b;
        monitor-enter(r18);
        i r19 = o.i();     // Catch: Throwable -> L24
        r r20 = (r) o.u(r17, this, r19);     // Catch: Throwable -> L24
        monitor-enter(r8);     // Catch: Throwable -> L24
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24
    L13:
        if (r20.f6222d != r12) goto L18;
        r20.c(r16);     // Catch: Throwable -> L16
        boolean r21 = true;
        r20.f6222d++;     // Catch: Throwable -> L16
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
    L31:
        return ((Boolean) r15).booleanValue();
    L32:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List
    public final Object remove(int r9) {
        Object r8 = get(r9);
    L3:
        Object r10 = t.f6224a;
        monitor-enter(r10);
        r r11 = this.f6223s;     // Catch: Throwable -> L32
        v4.d.k(r11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L32
        r r12 = (r) o.h(r11);     // Catch: Throwable -> L32
        int r13 = r12.f6222d;     // Catch: Throwable -> L32
        e0.d r14 = r12.f6221c;     // Catch: Throwable -> L32
        monitor-exit(r10);
        v4.d.j(r14);
        e0.d r15 = r14.l(r9);
        if (v4.d.c(r15, r14) == true) goto L25;
        r r16 = this.f6223s;
        v4.d.k(r16, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r17 = o.f6211b;
        monitor-enter(r17);
        i r18 = o.i();     // Catch: Throwable -> L26
        r r19 = (r) o.u(r16, this, r18);     // Catch: Throwable -> L26
        monitor-enter(r10);     // Catch: Throwable -> L26
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L26
    L15:
        if (r19.f6222d != r13) goto L20;
        r19.c(r15);     // Catch: Throwable -> L18
        boolean r20 = true;
        r19.f6222d++;     // Catch: Throwable -> L18
    L21:
        monitor-exit(r10);     // Catch: Throwable -> L26
        monitor-exit(r17);
        o.m(r18, this);
        if (r20 == false) goto L3;
    L20:
        r20 = false;
    L26:
        th = move-exception;
        throw th;
    L25:
        return r8;
    L32:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection r10) {
        v4.d.m(r10, "elements");
    L3:
        Object r8 = t.f6224a;
        monitor-enter(r8);
        r r9 = this.f6223s;     // Catch: Throwable -> L32
        v4.d.k(r9, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L32
        r r11 = (r) o.h(r9);     // Catch: Throwable -> L32
        int r12 = r11.f6222d;     // Catch: Throwable -> L32
        e0.d r13 = r11.f6221c;     // Catch: Throwable -> L32
        monitor-exit(r8);
        v4.d.j(r13);
        int r14 = 0;
        e0.d r15 = ((f0.c) r13).k(new f0.b(r14, r10));
        if (v4.d.c(r15, r13) == true) goto L44;
        r r16 = this.f6223s;
        v4.d.k(r16, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r17 = o.f6211b;
        monitor-enter(r17);
        i r18 = o.i();     // Catch: Throwable -> L26
        r r19 = (r) o.u(r16, this, r18);     // Catch: Throwable -> L26
        monitor-enter(r8);     // Catch: Throwable -> L26
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L26
    L15:
        if (r19.f6222d != r12) goto L20;
        r19.c(r15);     // Catch: Throwable -> L18
        r19.f6222d++;     // Catch: Throwable -> L18
        r14 = 1;
        goto L20
    L20:
        monitor-exit(r8);     // Catch: Throwable -> L26
        monitor-exit(r17);
        o.m(r18, this);
        if (r14 == 0) goto L3;
        return true;
    L26:
        th = move-exception;
        throw th;
    L44:
        return false;
    L32:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection r8) {
        v4.d.m(r8, "elements");
        return n(new f0.b(2, r8));
    }

    @Override // java.util.List
    public final Object set(int r9, Object r10) {
        Object r8 = get(r9);
    L3:
        Object r11 = t.f6224a;
        monitor-enter(r11);
        r r12 = this.f6223s;     // Catch: Throwable -> L32
        v4.d.k(r12, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L32
        r r13 = (r) o.h(r12);     // Catch: Throwable -> L32
        int r14 = r13.f6222d;     // Catch: Throwable -> L32
        e0.d r15 = r13.f6221c;     // Catch: Throwable -> L32
        monitor-exit(r11);
        v4.d.j(r15);
        e0.d r16 = r15.set(r9, r10);
        if (v4.d.c(r16, r15) == true) goto L25;
        r r17 = this.f6223s;
        v4.d.k(r17, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r18 = o.f6211b;
        monitor-enter(r18);
        i r19 = o.i();     // Catch: Throwable -> L26
        r r20 = (r) o.u(r17, this, r19);     // Catch: Throwable -> L26
        monitor-enter(r11);     // Catch: Throwable -> L26
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L26
    L15:
        if (r20.f6222d != r14) goto L20;
        r20.c(r16);     // Catch: Throwable -> L18
        boolean r21 = true;
        r20.f6222d++;     // Catch: Throwable -> L18
    L21:
        monitor-exit(r11);     // Catch: Throwable -> L26
        monitor-exit(r18);
        o.m(r19, this);
        if (r21 == false) goto L3;
    L20:
        r21 = false;
    L26:
        th = move-exception;
        throw th;
    L25:
        return r8;
    L32:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return h().f6221c.size();
    }

    @Override // java.util.List
    public final List subList(int r8, int r9) {
        if (r8 < 0) goto L9;
        if (r8 > r9) goto L9;
        if (r9 > size()) goto L9;
        return new h0(this, r8, r9);
    L9:
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return j7.h.v(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection r10) {
        v4.d.m(r10, "elements");
    L3:
        Object r8 = t.f6224a;
        monitor-enter(r8);
        r r9 = this.f6223s;     // Catch: Throwable -> L32
        v4.d.k(r9, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L32
        r r11 = (r) o.h(r9);     // Catch: Throwable -> L32
        int r12 = r11.f6222d;     // Catch: Throwable -> L32
        e0.d r13 = r11.f6221c;     // Catch: Throwable -> L32
        monitor-exit(r8);
        v4.d.j(r13);
        e0.d r14 = r13.addAll(r10);
        boolean r15 = false;
        if (v4.d.c(r14, r13) == true) goto L44;
        r r16 = this.f6223s;
        v4.d.k(r16, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r17 = o.f6211b;
        monitor-enter(r17);
        i r18 = o.i();     // Catch: Throwable -> L26
        r r19 = (r) o.u(r16, this, r18);     // Catch: Throwable -> L26
        monitor-enter(r8);     // Catch: Throwable -> L26
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L26
    L15:
        if (r19.f6222d != r12) goto L20;
        r19.c(r14);     // Catch: Throwable -> L18
        r19.f6222d++;     // Catch: Throwable -> L18
        r15 = true;
        goto L20
    L20:
        monitor-exit(r8);     // Catch: Throwable -> L26
        monitor-exit(r17);
        o.m(r18, this);
        if (r15 == false) goto L3;
        return true;
    L26:
        th = move-exception;
        throw th;
    L44:
        return false;
    L32:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int r8) {
        return new a0(this, r8);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] r8) {
        v4.d.m(r8, "array");
        return j7.h.w(this, r8);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object r10) {
    L2:
        Object r8 = t.f6224a;
        monitor-enter(r8);
        r r9 = this.f6223s;     // Catch: Throwable -> L31
        v4.d.k(r9, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L31
        r r11 = (r) o.h(r9);     // Catch: Throwable -> L31
        int r12 = r11.f6222d;     // Catch: Throwable -> L31
        e0.d r13 = r11.f6221c;     // Catch: Throwable -> L31
        monitor-exit(r8);
        v4.d.j(r13);
        e0.d r14 = r13.add(r10);
        boolean r15 = false;
        if (v4.d.c(r14, r13) == true) goto L43;
        r r16 = this.f6223s;
        v4.d.k(r16, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r17 = o.f6211b;
        monitor-enter(r17);
        i r18 = o.i();     // Catch: Throwable -> L25
        r r19 = (r) o.u(r16, this, r18);     // Catch: Throwable -> L25
        monitor-enter(r8);     // Catch: Throwable -> L25
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L14:
        if (r19.f6222d != r12) goto L19;
        r19.c(r14);     // Catch: Throwable -> L17
        r19.f6222d++;     // Catch: Throwable -> L17
        r15 = true;
        goto L19
    L19:
        monitor-exit(r8);     // Catch: Throwable -> L25
        monitor-exit(r17);
        o.m(r18, this);
        if (r15 == false) goto L2;
        return true;
    L25:
        th = move-exception;
        throw th;
    L43:
        return false;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object r10) {
    L2:
        Object r8 = t.f6224a;
        monitor-enter(r8);
        r r9 = this.f6223s;     // Catch: Throwable -> L34
        v4.d.k(r9, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L34
        r r11 = (r) o.h(r9);     // Catch: Throwable -> L34
        int r12 = r11.f6222d;     // Catch: Throwable -> L34
        e0.d r13 = r11.f6221c;     // Catch: Throwable -> L34
        monitor-exit(r8);
        v4.d.j(r13);
        f0.c r14 = (f0.c) r13;
        int r15 = r14.indexOf(r10);
        f0.c r16 = r14;
        if (r15 == (-1)) goto L9;
        r16 = r14.l(r15);
    L9:
        boolean r17 = false;
        if (v4.d.c(r16, r13) == true) goto L46;
        r r18 = this.f6223s;
        v4.d.k(r18, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r19 = o.f6211b;
        monitor-enter(r19);
        i r20 = o.i();     // Catch: Throwable -> L28
        r r21 = (r) o.u(r18, this, r20);     // Catch: Throwable -> L28
        monitor-enter(r8);     // Catch: Throwable -> L28
    L20:
        th = move-exception;
        throw th;     // Catch: Throwable -> L28
    L17:
        if (r21.f6222d != r12) goto L22;
        r21.c(r16);     // Catch: Throwable -> L20
        r21.f6222d++;     // Catch: Throwable -> L20
        r17 = true;
        goto L22
    L22:
        monitor-exit(r8);     // Catch: Throwable -> L28
        monitor-exit(r19);
        o.m(r20, this);
        if (r17 == false) goto L2;
        return true;
    L28:
        th = move-exception;
        throw th;
    L46:
        return false;
    L34:
        th = move-exception;
        throw th;
    }
}
