/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  e0.d
 *  f0.f
 *  j7.q
 *  k7.b
 *  l0.f0
 *  l0.g0
 *  l0.i
 *  l0.r
 *  l0.t
 *  o7.d
 *  v4.d
 */
package l0;

import f0.f;
import j7.h;
import j7.q;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import k7.b;
import l0.f0;
import l0.g0;
import l0.i;
import l0.o;
import l0.r;
import l0.s;
import l0.t;
import o7.d;

public final class h0
implements List,
b {
    public final s s;
    public final int t;
    public int u;
    public int v;

    public h0(s s2, int n, int n2) {
        v4.d.m((Object)s2, (String)"parentList");
        this.s = s2;
        this.t = n;
        this.u = s2.g();
        this.v = n2 - n;
    }

    public final void add(int n, Object object) {
        this.b();
        int n2 = this.t;
        s s2 = this.s;
        s2.add(n2 + n, object);
        ++this.v;
        this.u = s2.g();
    }

    @Override
    public final boolean add(Object object) {
        this.b();
        int n = this.v++;
        int n2 = this.t;
        s s2 = this.s;
        s2.add(n2 + n, object);
        this.u = s2.g();
        return true;
    }

    public final boolean addAll(int n, Collection collection) {
        v4.d.m((Object)collection, (String)"elements");
        this.b();
        int n2 = this.t;
        s s2 = this.s;
        boolean bl = s2.addAll(n + n2, collection);
        if (bl) {
            n = this.v;
            this.v = collection.size() + n;
            this.u = s2.g();
        }
        return bl;
    }

    @Override
    public final boolean addAll(Collection collection) {
        v4.d.m((Object)collection, (String)"elements");
        return this.addAll(this.v, collection);
    }

    public final void b() {
        if (this.s.g() == this.u) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public final void clear() {
        block11: {
            Throwable throwable2;
            block14: {
                int n;
                if (this.v <= 0) return;
                this.b();
                s s2 = this.s;
                int n2 = this.t;
                int n3 = this.v;
                s2.getClass();
                do {
                    i i2;
                    block13: {
                        block12: {
                            Object object = l0.t.a;
                            // MONITORENTER : object
                            Object object2 = s2.s;
                            v4.d.k((Object)object2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                            object2 = (r)o.h((f0)object2);
                            n = object2.d;
                            object2 = object2.c;
                            // MONITOREXIT : object
                            v4.d.j((Object)object2);
                            f f2 = object2.m();
                            f2.subList(n2, n3 + n2).clear();
                            f2 = f2.f();
                            if (v4.d.c((Object)f2, (Object)object2)) break block11;
                            r r2 = s2.s;
                            v4.d.k((Object)r2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                            object2 = o.b;
                            // MONITORENTER : object2
                            i2 = o.i();
                            r2 = (r)o.u((f0)r2, s2, i2);
                            // MONITORENTER : object
                            try {
                                if (r2.d != n) break block12;
                                r2.c((e0.d)f2);
                                int n4 = r2.d;
                                n = 1;
                                r2.d = n4 + 1;
                                break block13;
                            }
                            catch (Throwable throwable2) {
                                break block14;
                            }
                        }
                        n = 0;
                    }
                    // MONITOREXIT : object
                    // MONITOREXIT : object2
                    o.m(i2, s2);
                } while (n == 0);
                break block11;
            }
            // MONITOREXIT : object
            throw throwable2;
        }
        this.v = 0;
        this.u = this.s.g();
    }

    @Override
    public final boolean contains(Object object) {
        boolean bl = this.indexOf(object) >= 0;
        return bl;
    }

    @Override
    public final boolean containsAll(Collection object) {
        boolean bl;
        block3: {
            v4.d.m((Object)object, (String)"elements");
            object = (Iterable)object;
            bl = object.isEmpty();
            boolean bl2 = true;
            if (bl) {
                bl = bl2;
            } else {
                object = object.iterator();
                do {
                    bl = bl2;
                    if (!object.hasNext()) break block3;
                } while (this.contains(object.next()));
                bl = false;
            }
        }
        return bl;
    }

    public final Object get(int n) {
        this.b();
        l0.t.a((int)n, (int)this.v);
        int n2 = this.t;
        return this.s.get(n2 + n);
    }

    @Override
    public final int indexOf(Object object) {
        this.b();
        int n = this.v;
        int n2 = this.t;
        Iterator iterator = v4.d.v0((int)n2, (int)(n + n2)).iterator();
        while (iterator.hasNext()) {
            n = ((d)iterator).b();
            if (!v4.d.c((Object)object, (Object)this.s.get(n))) continue;
            return n - n2;
        }
        return -1;
    }

    @Override
    public final boolean isEmpty() {
        boolean bl = this.v == 0;
        return bl;
    }

    @Override
    public final Iterator iterator() {
        return this.listIterator(0);
    }

    @Override
    public final int lastIndexOf(Object object) {
        this.b();
        int n = this.v;
        int n2 = this.t;
        for (n = n + n2 - 1; n >= n2; --n) {
            if (!v4.d.c((Object)object, (Object)this.s.get(n))) continue;
            return n - n2;
        }
        return -1;
    }

    public final ListIterator listIterator() {
        return this.listIterator(0);
    }

    public final ListIterator listIterator(int n) {
        this.b();
        Object object = new Object();
        ((q)object).s = n - 1;
        return new g0((q)object, this);
    }

    public final Object remove(int n) {
        this.b();
        int n2 = this.t;
        s s2 = this.s;
        Object object = s2.remove(n2 + n);
        --this.v;
        this.u = s2.g();
        return object;
    }

    @Override
    public final boolean remove(Object object) {
        boolean bl;
        int n = this.indexOf(object);
        if (n >= 0) {
            this.remove(n);
            bl = true;
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public final boolean removeAll(Collection object) {
        boolean bl;
        v4.d.m((Object)object, (String)"elements");
        object = object.iterator();
        block0: while (true) {
            bl = false;
            while (object.hasNext()) {
                if (!this.remove(object.next()) && !bl) continue block0;
                bl = true;
            }
            break;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public final boolean retainAll(Collection collection) {
        boolean bl;
        int n;
        int n2;
        s s2;
        block12: {
            Throwable throwable2;
            block15: {
                v4.d.m((Object)collection, (String)"elements");
                this.b();
                s2 = this.s;
                int n3 = this.t;
                int n4 = this.v;
                s2.getClass();
                n2 = s2.size();
                do {
                    i i2;
                    block14: {
                        block13: {
                            Object object = l0.t.a;
                            // MONITORENTER : object
                            Object object2 = s2.s;
                            v4.d.k((Object)object2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                            object2 = (r)o.h((f0)object2);
                            n = object2.d;
                            object2 = object2.c;
                            // MONITOREXIT : object
                            v4.d.j((Object)object2);
                            f f2 = object2.m();
                            f2.subList(n3, n4 + n3).retainAll(collection);
                            f2 = f2.f();
                            boolean bl2 = v4.d.c((Object)f2, (Object)object2);
                            bl = false;
                            if (bl2) break block12;
                            r r2 = s2.s;
                            v4.d.k((Object)r2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                            object2 = o.b;
                            // MONITORENTER : object2
                            i2 = o.i();
                            r2 = (r)o.u((f0)r2, s2, i2);
                            // MONITORENTER : object
                            try {
                                if (r2.d != n) break block13;
                                r2.c((e0.d)f2);
                                ++r2.d;
                                n = 1;
                                break block14;
                            }
                            catch (Throwable throwable2) {
                                break block15;
                            }
                        }
                        n = 0;
                    }
                    // MONITOREXIT : object
                    // MONITOREXIT : object2
                    o.m(i2, s2);
                } while (n == 0);
                break block12;
            }
            // MONITOREXIT : object
            throw throwable2;
        }
        if ((n = n2 - s2.size()) > 0) {
            this.u = this.s.g();
            this.v -= n;
        }
        if (n <= 0) return bl;
        return true;
    }

    public final Object set(int n, Object object) {
        l0.t.a((int)n, (int)this.v);
        this.b();
        int n2 = this.t;
        s s2 = this.s;
        object = s2.set(n + n2, object);
        this.u = s2.g();
        return object;
    }

    @Override
    public final int size() {
        return this.v;
    }

    public final List subList(int n, int n2) {
        if (n >= 0 && n <= n2 && n2 <= this.v) {
            this.b();
            int n3 = this.t;
            return new h0(this.s, n + n3, n2 + n3);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override
    public final Object[] toArray() {
        return h.v(this);
    }

    @Override
    public final Object[] toArray(Object[] objectArray) {
        v4.d.m((Object)objectArray, (String)"array");
        return h.w(this, objectArray);
    }
}
