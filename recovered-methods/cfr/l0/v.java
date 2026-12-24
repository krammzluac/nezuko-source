/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  e0.e
 *  g0.c
 *  g0.e
 *  j6.d
 *  k7.d
 *  l0.e0
 *  l0.f0
 *  l0.i
 *  l0.u
 *  l0.w
 *  v4.d
 */
package l0;

import e0.e;
import g0.c;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import l0.e0;
import l0.f0;
import l0.i;
import l0.o;
import l0.p;
import l0.u;
import l0.w;
import v4.d;

public final class v
implements Map,
e0,
k7.d {
    public u s;
    public final p t;
    public final p u;
    public final p v;

    public v() {
        c c2 = c.u;
        this.s = new u((e)j6.d.f());
        this.t = new p(this, 0);
        this.u = new p(this, 1);
        this.v = new p(this, 2);
    }

    public final u a() {
        u u2 = this.s;
        d.k((Object)u2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (u)o.r((f0)u2, this);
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
        d.k((Object)object, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        object = (u)o.h((f0)object);
        c c2 = c.u;
        c2 = j6.d.f();
        if (c2 == object.c) return;
        Object object2 = this.s;
        d.k((Object)object2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        object = o.b;
        synchronized (object) {
            i2 = o.i();
            u u2 = (u)o.u((f0)object2, this, i2);
            object2 = w.a;
            synchronized (object2) {
                u2.c = c2;
                ++u2.d;
            }
        }
        o.m(i2, this);
    }

    @Override
    public final boolean containsKey(Object object) {
        return this.a().c.containsKey(object);
    }

    @Override
    public final boolean containsValue(Object object) {
        return this.a().c.containsValue(object);
    }

    public final void d(f0 f02) {
        this.s = (u)f02;
    }

    public final Set entrySet() {
        return this.t;
    }

    public final /* synthetic */ f0 f(f0 f02, f0 f03, f0 f04) {
        return null;
    }

    public final Object get(Object object) {
        return this.a().c.get(object);
    }

    @Override
    public final boolean isEmpty() {
        return this.a().c.isEmpty();
    }

    public final Set keySet() {
        return this.u;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final Object put(Object object, Object object2) {
        Throwable throwable2;
        block13: {
            Object object3;
            int n;
            do {
                i i2;
                block12: {
                    block11: {
                        Object object4 = w.a;
                        // MONITORENTER : object4
                        Object object5 = this.s;
                        d.k((Object)object5, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        object3 = (u)o.h((f0)object5);
                        object5 = object3.c;
                        n = object3.d;
                        // MONITOREXIT : object4
                        d.j((Object)object5);
                        g0.e e2 = new g0.e((c)object5);
                        object3 = e2.put(object, object2);
                        e2 = e2.a();
                        if (d.c((Object)e2, (Object)object5)) return object3;
                        u u2 = this.s;
                        d.k((Object)u2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        object5 = o.b;
                        // MONITORENTER : object5
                        i2 = o.i();
                        u2 = (u)o.u((f0)u2, this, i2);
                        // MONITORENTER : object4
                        try {
                            if (u2.d != n) break block11;
                            u2.c((c)e2);
                            int n2 = u2.d;
                            n = 1;
                            u2.d = n2 + 1;
                            break block12;
                        }
                        catch (Throwable throwable2) {
                            break block13;
                        }
                    }
                    n = 0;
                }
                // MONITOREXIT : object4
                // MONITOREXIT : object5
                o.m(i2, this);
            } while (n == 0);
            return object3;
        }
        // MONITOREXIT : object4
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void putAll(Map map) {
        Throwable throwable2;
        block13: {
            int n;
            d.m((Object)map, (String)"from");
            do {
                i i2;
                block12: {
                    block11: {
                        Object object = w.a;
                        // MONITORENTER : object
                        Object object2 = this.s;
                        d.k((Object)object2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        u u2 = (u)o.h((f0)object2);
                        object2 = u2.c;
                        n = u2.d;
                        // MONITOREXIT : object
                        d.j((Object)object2);
                        u2 = new g0.e((c)object2);
                        u2.putAll(map);
                        u2 = u2.a();
                        if (d.c((Object)u2, (Object)object2)) return;
                        u u3 = this.s;
                        d.k((Object)u3, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        object2 = o.b;
                        // MONITORENTER : object2
                        i2 = o.i();
                        u3 = (u)o.u((f0)u3, this, i2);
                        // MONITORENTER : object
                        try {
                            if (u3.d != n) break block11;
                            u3.c((c)u2);
                            int n2 = u3.d;
                            n = 1;
                            u3.d = n2 + 1;
                            break block12;
                        }
                        catch (Throwable throwable2) {
                            break block13;
                        }
                    }
                    n = 0;
                }
                // MONITOREXIT : object
                // MONITOREXIT : object2
                o.m(i2, this);
            } while (n == 0);
            return;
        }
        // MONITOREXIT : object
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final Object remove(Object object) {
        Throwable throwable2;
        block13: {
            Object object2;
            int n;
            do {
                i i2;
                block12: {
                    block11: {
                        Object object3 = w.a;
                        // MONITORENTER : object3
                        Object object4 = this.s;
                        d.k((Object)object4, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        object2 = (u)o.h((f0)object4);
                        object4 = object2.c;
                        n = object2.d;
                        // MONITOREXIT : object3
                        d.j((Object)object4);
                        g0.e e2 = new g0.e((c)object4);
                        object2 = e2.remove(object);
                        e2 = e2.a();
                        if (d.c((Object)e2, (Object)object4)) return object2;
                        u u2 = this.s;
                        d.k((Object)u2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        object4 = o.b;
                        // MONITORENTER : object4
                        i2 = o.i();
                        u2 = (u)o.u((f0)u2, this, i2);
                        // MONITORENTER : object3
                        try {
                            if (u2.d != n) break block11;
                            u2.c((c)e2);
                            int n2 = u2.d;
                            n = 1;
                            u2.d = n2 + 1;
                            break block12;
                        }
                        catch (Throwable throwable2) {
                            break block13;
                        }
                    }
                    n = 0;
                }
                // MONITOREXIT : object3
                // MONITOREXIT : object4
                o.m(i2, this);
            } while (n == 0);
            return object2;
        }
        // MONITOREXIT : object3
        throw throwable2;
    }

    @Override
    public final int size() {
        return this.a().c.size();
    }

    public final Collection values() {
        return this.v;
    }
}
