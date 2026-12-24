/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  e0.d
 *  f0.b
 *  f0.c
 *  f0.f
 *  f0.i
 *  i7.c
 *  k7.b
 *  l0.a0
 *  l0.e0
 *  l0.f0
 *  l0.i
 *  l0.r
 *  l0.t
 *  r.f
 *  v4.d
 */
package l0;

import f0.c;
import j7.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import k7.b;
import l0.a0;
import l0.e0;
import l0.f0;
import l0.h0;
import l0.i;
import l0.o;
import l0.r;
import l0.t;
import r.f;
import v4.d;

public final class s
implements List,
e0,
b {
    public r s;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void add(int n, Object object) {
        Throwable throwable2;
        block14: {
            int n2;
            do {
                i i2;
                block13: {
                    block12: {
                        Object object2 = t.a;
                        // MONITORENTER : object2
                        Object object3 = this.s;
                        d.k((Object)object3, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                        object3 = (r)o.h((f0)object3);
                        n2 = object3.d;
                        object3 = object3.c;
                        // MONITOREXIT : object2
                        d.j((Object)object3);
                        e0.d d2 = object3.add(n, object);
                        if (d.c((Object)d2, (Object)object3)) {
                            return;
                        }
                        r r2 = this.s;
                        d.k((Object)r2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                        object3 = o.b;
                        // MONITORENTER : object3
                        i2 = o.i();
                        r2 = (r)o.u((f0)r2, this, i2);
                        // MONITORENTER : object2
                        try {
                            if (r2.d != n2) break block12;
                            r2.c(d2);
                            int n3 = r2.d;
                            n2 = 1;
                            r2.d = n3 + 1;
                            break block13;
                        }
                        catch (Throwable throwable2) {
                            break block14;
                        }
                    }
                    n2 = 0;
                }
                // MONITOREXIT : object2
                // MONITOREXIT : object3
                o.m(i2, this);
            } while (n2 == 0);
            return;
        }
        // MONITOREXIT : object2
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public final boolean add(Object object) {
        Throwable throwable2;
        block13: {
            boolean bl;
            do {
                i i2;
                block12: {
                    Object object2 = t.a;
                    // MONITORENTER : object2
                    Object object3 = this.s;
                    d.k((Object)object3, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    object3 = (r)o.h((f0)object3);
                    int n = object3.d;
                    object3 = object3.c;
                    // MONITOREXIT : object2
                    d.j((Object)object3);
                    e0.d d2 = object3.add(object);
                    boolean bl2 = d.c((Object)d2, (Object)object3);
                    boolean bl3 = false;
                    bl = false;
                    if (bl2) {
                        return bl3;
                    }
                    r r2 = this.s;
                    d.k((Object)r2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    object3 = o.b;
                    // MONITORENTER : object3
                    i2 = o.i();
                    r2 = (r)o.u((f0)r2, this, i2);
                    // MONITORENTER : object2
                    try {
                        if (r2.d != n) break block12;
                        r2.c(d2);
                        ++r2.d;
                        bl = true;
                    }
                    catch (Throwable throwable2) {
                        break block13;
                    }
                }
                // MONITOREXIT : object2
                // MONITOREXIT : object3
                o.m(i2, this);
            } while (!bl);
            return true;
        }
        // MONITOREXIT : object2
        throw throwable2;
    }

    public final boolean addAll(int n, Collection collection) {
        d.m((Object)collection, (String)"elements");
        return this.n((i7.c)new f(n, collection));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public final boolean addAll(Collection collection) {
        Throwable throwable2;
        block13: {
            boolean bl;
            d.m((Object)collection, (String)"elements");
            do {
                i i2;
                block12: {
                    Object object = t.a;
                    // MONITORENTER : object
                    Object object2 = this.s;
                    d.k((Object)object2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    object2 = (r)o.h((f0)object2);
                    int n = object2.d;
                    object2 = object2.c;
                    // MONITOREXIT : object
                    d.j((Object)object2);
                    e0.d d2 = object2.addAll(collection);
                    boolean bl2 = d.c((Object)d2, (Object)object2);
                    boolean bl3 = false;
                    bl = false;
                    if (bl2) {
                        return bl3;
                    }
                    r r2 = this.s;
                    d.k((Object)r2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    object2 = o.b;
                    // MONITORENTER : object2
                    i2 = o.i();
                    r2 = (r)o.u((f0)r2, this, i2);
                    // MONITORENTER : object
                    try {
                        if (r2.d != n) break block12;
                        r2.c(d2);
                        ++r2.d;
                        bl = true;
                    }
                    catch (Throwable throwable2) {
                        break block13;
                    }
                }
                // MONITOREXIT : object
                // MONITOREXIT : object2
                o.m(i2, this);
            } while (!bl);
            return true;
        }
        // MONITOREXIT : object
        throw throwable2;
    }

    public final f0 b() {
        return this.s;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void clear() {
        i i2;
        Object object = this.s;
        d.k((Object)object, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object object2 = o.b;
        synchronized (object2) {
            i2 = o.i();
            r r2 = (r)o.u((f0)object, this, i2);
            object = t.a;
            synchronized (object) {
            }
            {
                r2.c((e0.d)f0.i.t);
                ++r2.d;
            }
        }
        o.m(i2, this);
    }

    @Override
    public final boolean contains(Object object) {
        return this.h().c.contains(object);
    }

    @Override
    public final boolean containsAll(Collection collection) {
        d.m((Object)collection, (String)"elements");
        return this.h().c.containsAll(collection);
    }

    public final void d(f0 f02) {
        f02.b = this.s;
        this.s = (r)f02;
    }

    public final /* synthetic */ f0 f(f0 f02, f0 f03, f0 f04) {
        return null;
    }

    public final int g() {
        r r2 = this.s;
        d.k((Object)r2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((r)o.h((f0)r2)).d;
    }

    public final Object get(int n) {
        return this.h().c.get(n);
    }

    public final r h() {
        r r2 = this.s;
        d.k((Object)r2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (r)o.r((f0)r2, this);
    }

    @Override
    public final int indexOf(Object object) {
        return this.h().c.indexOf(object);
    }

    @Override
    public final boolean isEmpty() {
        return this.h().c.isEmpty();
    }

    @Override
    public final Iterator iterator() {
        return this.listIterator();
    }

    @Override
    public final int lastIndexOf(Object object) {
        return this.h().c.lastIndexOf(object);
    }

    public final ListIterator listIterator() {
        return new a0(this, 0);
    }

    public final ListIterator listIterator(int n) {
        return new a0(this, n);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final boolean n(i7.c c2) {
        Throwable throwable2;
        block13: {
            Object object;
            int n;
            do {
                i i2;
                block12: {
                    block11: {
                        Object object2 = t.a;
                        // MONITORENTER : object2
                        object = this.s;
                        d.k((Object)object, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                        object = (r)o.h((f0)object);
                        n = object.d;
                        Object object3 = object.c;
                        // MONITOREXIT : object2
                        d.j((Object)object3);
                        f0.f f2 = object3.m();
                        object = c2.invoke((Object)f2);
                        f2 = f2.f();
                        if (d.c((Object)f2, (Object)object3)) return (Boolean)object;
                        r r2 = this.s;
                        d.k((Object)r2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                        object3 = o.b;
                        // MONITORENTER : object3
                        i2 = o.i();
                        r2 = (r)o.u((f0)r2, this, i2);
                        // MONITORENTER : object2
                        try {
                            if (r2.d != n) break block11;
                            r2.c((e0.d)f2);
                            int n2 = r2.d;
                            n = 1;
                            r2.d = n2 + 1;
                            break block12;
                        }
                        catch (Throwable throwable2) {
                            break block13;
                        }
                    }
                    n = 0;
                }
                // MONITOREXIT : object2
                // MONITOREXIT : object3
                o.m(i2, this);
            } while (n == 0);
            return (Boolean)object;
        }
        // MONITOREXIT : object2
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final Object remove(int n) {
        Throwable throwable2;
        block14: {
            int n2;
            Object object = this.get(n);
            do {
                i i2;
                block13: {
                    block12: {
                        Object object2 = t.a;
                        // MONITORENTER : object2
                        Object object3 = this.s;
                        d.k((Object)object3, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                        object3 = (r)o.h((f0)object3);
                        n2 = object3.d;
                        object3 = object3.c;
                        // MONITOREXIT : object2
                        d.j((Object)object3);
                        e0.d d2 = object3.l(n);
                        if (d.c((Object)d2, (Object)object3)) {
                            return object;
                        }
                        r r2 = this.s;
                        d.k((Object)r2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                        object3 = o.b;
                        // MONITORENTER : object3
                        i2 = o.i();
                        r2 = (r)o.u((f0)r2, this, i2);
                        // MONITORENTER : object2
                        try {
                            if (r2.d != n2) break block12;
                            r2.c(d2);
                            int n3 = r2.d;
                            n2 = 1;
                            r2.d = n3 + 1;
                            break block13;
                        }
                        catch (Throwable throwable2) {
                            break block14;
                        }
                    }
                    n2 = 0;
                }
                // MONITOREXIT : object2
                // MONITOREXIT : object3
                o.m(i2, this);
            } while (n2 == 0);
            return object;
        }
        // MONITOREXIT : object2
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public final boolean remove(Object object) {
        Throwable throwable2;
        block14: {
            int n;
            do {
                e0.d d2;
                block13: {
                    Object object2 = t.a;
                    // MONITORENTER : object2
                    r r2 = this.s;
                    d.k((Object)r2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    r2 = (r)o.h((f0)r2);
                    int n2 = r2.d;
                    d2 = r2.c;
                    // MONITOREXIT : object2
                    d.j((Object)d2);
                    Object object3 = (c)d2;
                    n = object3.indexOf(object);
                    r2 = object3;
                    if (n != -1) {
                        r2 = object3.l(n);
                    }
                    boolean bl = d.c((Object)r2, (Object)d2);
                    boolean bl2 = false;
                    n = 0;
                    if (bl) {
                        return bl2;
                    }
                    r r3 = this.s;
                    d.k((Object)r3, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    object3 = o.b;
                    // MONITORENTER : object3
                    d2 = o.i();
                    r3 = (r)o.u((f0)r3, this, (i)d2);
                    // MONITORENTER : object2
                    try {
                        if (r3.d != n2) break block13;
                        r3.c((e0.d)r2);
                        ++r3.d;
                        n = 1;
                    }
                    catch (Throwable throwable2) {
                        break block14;
                    }
                }
                // MONITOREXIT : object2
                // MONITOREXIT : object3
                o.m((i)d2, this);
            } while (n == 0);
            return true;
        }
        // MONITOREXIT : object2
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public final boolean removeAll(Collection collection) {
        Throwable throwable2;
        block13: {
            boolean bl;
            d.m((Object)collection, (String)"elements");
            do {
                i i2;
                block12: {
                    Object object = t.a;
                    // MONITORENTER : object
                    Object object2 = this.s;
                    d.k((Object)object2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    object2 = (r)o.h((f0)object2);
                    int n = object2.d;
                    object2 = object2.c;
                    // MONITOREXIT : object
                    d.j((Object)object2);
                    c c2 = (c)object2;
                    boolean bl2 = false;
                    bl = false;
                    c2 = c2.k(new f0.b(0, collection));
                    if (d.c((Object)c2, (Object)object2)) {
                        return bl2;
                    }
                    r r2 = this.s;
                    d.k((Object)r2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    object2 = o.b;
                    // MONITORENTER : object2
                    i2 = o.i();
                    r2 = (r)o.u((f0)r2, this, i2);
                    // MONITORENTER : object
                    try {
                        if (r2.d != n) break block12;
                        r2.c((e0.d)c2);
                        ++r2.d;
                        bl = true;
                    }
                    catch (Throwable throwable2) {
                        break block13;
                    }
                }
                // MONITOREXIT : object
                // MONITOREXIT : object2
                o.m(i2, this);
            } while (!bl);
            return true;
        }
        // MONITOREXIT : object
        throw throwable2;
    }

    @Override
    public final boolean retainAll(Collection collection) {
        d.m((Object)collection, (String)"elements");
        return this.n((i7.c)new f0.b(2, collection));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final Object set(int n, Object object) {
        Throwable throwable2;
        block14: {
            int n2;
            Object object2 = this.get(n);
            do {
                i i2;
                block13: {
                    block12: {
                        Object object3 = t.a;
                        // MONITORENTER : object3
                        Object object4 = this.s;
                        d.k((Object)object4, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                        object4 = (r)o.h((f0)object4);
                        n2 = object4.d;
                        object4 = object4.c;
                        // MONITOREXIT : object3
                        d.j((Object)object4);
                        e0.d d2 = object4.set(n, object);
                        if (d.c((Object)d2, (Object)object4)) {
                            return object2;
                        }
                        r r2 = this.s;
                        d.k((Object)r2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                        object4 = o.b;
                        // MONITORENTER : object4
                        i2 = o.i();
                        r2 = (r)o.u((f0)r2, this, i2);
                        // MONITORENTER : object3
                        try {
                            if (r2.d != n2) break block12;
                            r2.c(d2);
                            int n3 = r2.d;
                            n2 = 1;
                            r2.d = n3 + 1;
                            break block13;
                        }
                        catch (Throwable throwable2) {
                            break block14;
                        }
                    }
                    n2 = 0;
                }
                // MONITOREXIT : object3
                // MONITOREXIT : object4
                o.m(i2, this);
            } while (n2 == 0);
            return object2;
        }
        // MONITOREXIT : object3
        throw throwable2;
    }

    @Override
    public final int size() {
        return this.h().c.size();
    }

    public final List subList(int n, int n2) {
        if (n >= 0 && n <= n2 && n2 <= this.size()) {
            return new h0(this, n, n2);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override
    public final Object[] toArray() {
        return h.v(this);
    }

    @Override
    public final Object[] toArray(Object[] objectArray) {
        d.m((Object)objectArray, (String)"array");
        return h.w(this, objectArray);
    }
}
