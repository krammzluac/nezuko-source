package l0;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements List, k7.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final s f6180s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f6181t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6182u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6183v;

    public h0(s r8, int r9, int r10) {
        v4.d.m(r8, "parentList");
        this.f6180s = r8;
        this.f6181t = r9;
        this.f6182u = r8.g();
        this.f6183v = r10 - r9;
    }

    @Override // java.util.List
    public final void add(int r8, Object r9) {
        b();
        int r10 = this.f6181t + r8;
        s r11 = this.f6180s;
        r11.add(r10, r9);
        this.f6183v++;
        this.f6182u = r11.g();
    }

    @Override // java.util.List
    public final boolean addAll(int r8, Collection r9) {
        v4.d.m(r9, "elements");
        b();
        int r10 = r8 + this.f6181t;
        s r11 = this.f6180s;
        boolean r12 = r11.addAll(r10, r9);
        if (r12 == false) goto L5;
        int r13 = this.f6183v;
        this.f6183v = r9.size() + r13;
        this.f6182u = r11.g();
    L5:
        return r12;
    }

    public final void b() {
        if (this.f6180s.g() != this.f6182u) goto L6;
        return;
    L6:
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.f6183v <= 0) goto L37;
        b();
        s r8 = this.f6180s;
        int r9 = this.f6181t;
        int r10 = this.f6183v + r9;
        r8.getClass();
    L5:
        Object r11 = t.f6224a;
        monitor-enter(r11);
        r r12 = r8.f6223s;     // Catch: Throwable -> L34
        v4.d.k(r12, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L34
        r r13 = (r) o.h(r12);     // Catch: Throwable -> L34
        int r14 = r13.f6222d;     // Catch: Throwable -> L34
        e0.d r15 = r13.f6221c;     // Catch: Throwable -> L34
        monitor-exit(r11);
        v4.d.j(r15);
        f0.f r16 = r15.m();
        r16.subList(r9, r10).clear();
        e0.d r17 = r16.f();
        if (v4.d.c(r17, r15) == true) goto L33;
        r r18 = r8.f6223s;
        v4.d.k(r18, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r19 = o.f6211b;
        monitor-enter(r19);
        i r20 = o.i();     // Catch: Throwable -> L27
        r r21 = (r) o.u(r18, r8, r20);     // Catch: Throwable -> L27
        monitor-enter(r11);     // Catch: Throwable -> L27
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L27
    L16:
        if (r21.f6222d != r14) goto L21;
        r21.c(r17);     // Catch: Throwable -> L19
        boolean r22 = true;
        r21.f6222d++;     // Catch: Throwable -> L19
    L22:
        monitor-exit(r11);     // Catch: Throwable -> L27
        monitor-exit(r19);
        o.m(r20, r8);
        if (r22 == false) goto L5;
    L21:
        r22 = false;
    L27:
        th = move-exception;
        throw th;
    L33:
        this.f6183v = 0;
        this.f6182u = this.f6180s.g();
        return;
    L34:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object r8) {
        if (indexOf(r8) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection r8) {
        v4.d.m(r8, "elements");
        Collection r9 = r8;
        if (r9.isEmpty() == true) goto L15;
        Iterator r10 = r9.iterator();
    L7:
        if (r10.hasNext() == false) goto L16;
        if (contains(r10.next()) == true) goto L7;
        return false;
    L16:
        return true;
    L15:
        return true;
    }

    @Override // java.util.List
    public final Object get(int r8) {
        b();
        t.a(r8, this.f6183v);
        int r9 = this.f6181t + r8;
        return this.f6180s.get(r9);
    }

    @Override // java.util.List
    public final int indexOf(Object r8) {
        b();
        int r9 = this.f6183v;
        int r10 = this.f6181t;
        Iterator r11 = v4.d.v0(r10, r9 + r10).iterator();
    L4:
        if (r11.hasNext() == false) goto L9;
        int r12 = ((o7.d) r11).b();
        if (v4.d.c(r8, this.f6180s.get(r12)) == false) goto L4;
        return r12 - r10;
    L9:
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        if (this.f6183v != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object r8) {
        b();
        int r9 = this.f6183v;
        int r10 = this.f6181t;
        int r11 = (r9 + r10) - 1;
    L3:
        if (r11 < r10) goto L9;
        if (v4.d.c(r8, this.f6180s.get(r11)) == true) goto L7;
        r11 = r11 - 1;
        goto L3
    L7:
        return r11 - r10;
    L9:
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int r8) {
        b();
        int r9 = this.f6181t + r8;
        s r10 = this.f6180s;
        Object r11 = r10.remove(r9);
        this.f6183v--;
        this.f6182u = r10.g();
        return r11;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection r8) {
        v4.d.m(r8, "elements");
        Iterator r9 = r8.iterator();
    L3:
        boolean r10 = false;
    L5:
        if (r9.hasNext() == false) goto L10;
        if (remove(r9.next()) == true) goto L9;
        if (r10 == false) goto L3;
    L9:
        r10 = true;
        goto L5
    L10:
        return r10;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection r14) {
        v4.d.m(r14, "elements");
        b();
        s r8 = this.f6180s;
        int r9 = this.f6181t;
        int r10 = this.f6183v + r9;
        r8.getClass();
        int r11 = r8.size();
    L3:
        Object r12 = t.f6224a;
        monitor-enter(r12);
        r r13 = r8.f6223s;     // Catch: Throwable -> L37
        v4.d.k(r13, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L37
        r r15 = (r) o.h(r13);     // Catch: Throwable -> L37
        int r16 = r15.f6222d;     // Catch: Throwable -> L37
        e0.d r17 = r15.f6221c;     // Catch: Throwable -> L37
        monitor-exit(r12);
        v4.d.j(r17);
        f0.f r18 = r17.m();
        r18.subList(r9, r10).retainAll(r14);
        e0.d r19 = r18.f();
        if (v4.d.c(r19, r17) == true) goto L31;
        r r20 = r8.f6223s;
        v4.d.k(r20, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r110 = o.f6211b;
        monitor-enter(r110);
        i r111 = o.i();     // Catch: Throwable -> L25
        r r21 = (r) o.u(r20, r8, r111);     // Catch: Throwable -> L25
        monitor-enter(r12);     // Catch: Throwable -> L25
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L14:
        if (r21.f6222d != r16) goto L19;
        r21.c(r19);     // Catch: Throwable -> L17
        r21.f6222d++;     // Catch: Throwable -> L17
        boolean r22 = true;
    L20:
        monitor-exit(r12);     // Catch: Throwable -> L25
        monitor-exit(r110);
        o.m(r111, r8);
        if (r22 == false) goto L3;
    L19:
        r22 = false;
    L25:
        th = move-exception;
        throw th;
    L31:
        int r23 = r11 - r8.size();
        if (r23 <= 0) goto L34;
        this.f6182u = this.f6180s.g();
        this.f6183v -= r23;
    L34:
        if (r23 <= 0) goto L49;
        return true;
    L49:
        return false;
    L37:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List
    public final Object set(int r8, Object r9) {
        t.a(r8, this.f6183v);
        b();
        int r10 = r8 + this.f6181t;
        s r11 = this.f6180s;
        Object r12 = r11.set(r10, r9);
        this.f6182u = r11.g();
        return r12;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f6183v;
    }

    @Override // java.util.List
    public final List subList(int r8, int r9) {
        if (r8 < 0) goto L9;
        if (r8 > r9) goto L9;
        if (r9 > this.f6183v) goto L9;
        b();
        int r10 = this.f6181t;
        int r11 = r8 + r10;
        int r12 = r9 + r10;
        return new h0(this.f6180s, r11, r12);
    L9:
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return j7.h.v(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object r8) {
        b();
        int r9 = this.f6181t + this.f6183v;
        s r10 = this.f6180s;
        r10.add(r9, r8);
        this.f6183v++;
        this.f6182u = r10.g();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection r8) {
        v4.d.m(r8, "elements");
        return addAll(this.f6183v, r8);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int r8) {
        b();
        j7.q r9 = new j7.q();
        r9.f5713s = r8 - 1;
        return new g0(r9, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] r8) {
        v4.d.m(r8, "array");
        return j7.h.w(this, r8);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object r8) {
        int r9 = indexOf(r8);
        if (r9 < 0) goto L5;
        remove(r9);
        return true;
    L5:
        return false;
    }
}
