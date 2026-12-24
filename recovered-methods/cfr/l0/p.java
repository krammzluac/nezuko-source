/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  e0.c
 *  g0.c
 *  g0.e
 *  k7.a
 *  k7.c
 *  l0.c0
 *  l0.d0
 *  l0.e0
 *  l0.f0
 *  l0.i
 *  l0.q
 *  l0.u
 *  l0.w
 *  r7.e
 *  v4.d
 *  w4.c6
 *  z6.o
 */
package l0;

import e0.c;
import g0.e;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import k7.a;
import l0.c0;
import l0.d0;
import l0.e0;
import l0.f0;
import l0.i;
import l0.o;
import l0.q;
import l0.u;
import l0.v;
import l0.w;
import v4.d;
import w4.c6;

public final class p
extends q {
    public final int t;

    public p(v v2, int n) {
        this.t = n;
        if (n != 1) {
            if (n != 2) {
                d.m((Object)v2, (String)"map");
                super(v2);
                return;
            }
            d.m((Object)v2, (String)"map");
            super(v2);
            return;
        }
        d.m((Object)v2, (String)"map");
        super(v2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private boolean d(Collection linkedHashMap) {
        Throwable throwable2;
        block16: {
            boolean bl;
            int n;
            d.m(linkedHashMap, (String)"elements");
            Object object = (Iterable)((Object)linkedHashMap);
            int n2 = n = c6.s((int)r7.e.y0((Iterable)object));
            if (n < 16) {
                n2 = 16;
            }
            linkedHashMap = new LinkedHashMap(n2);
            Object object2 = object.iterator();
            while (object2.hasNext()) {
                object = (Map.Entry)object2.next();
                linkedHashMap.put(object.getKey(), object.getValue());
            }
            object = this.s;
            boolean bl2 = false;
            do {
                Iterator iterator;
                block15: {
                    block14: {
                        Object object3 = w.a;
                        // MONITORENTER : object3
                        object2 = ((v)object).s;
                        d.k((Object)object2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        Object object4 = (u)o.h((f0)object2);
                        object2 = ((u)object4).c;
                        n = ((u)object4).d;
                        // MONITOREXIT : object3
                        d.j((Object)object2);
                        object3 = new e((g0.c)object2);
                        iterator = ((v)object).t.iterator();
                        bl = bl2;
                        while (true) {
                            bl2 = ((d0)iterator).hasNext();
                            n2 = 1;
                            if (!bl2) break;
                            object4 = (Map.Entry)((c0)iterator).next();
                            if (linkedHashMap.containsKey(object4.getKey()) && d.c(linkedHashMap.get(object4.getKey()), object4.getValue())) continue;
                            object3.remove(object4.getKey());
                            bl = true;
                        }
                        if (d.c((Object)(object3 = object3.a()), (Object)object2)) return bl;
                        object4 = ((v)object).s;
                        d.k((Object)object4, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        object2 = o.b;
                        // MONITORENTER : object2
                        iterator = o.i();
                        u u2 = (u)o.u((f0)object4, (e0)object, (i)iterator);
                        object4 = w.a;
                        // MONITORENTER : object4
                        try {
                            if (u2.d != n) break block14;
                            u2.c((g0.c)object3);
                            ++u2.d;
                            break block15;
                        }
                        catch (Throwable throwable2) {
                            break block16;
                        }
                    }
                    n2 = 0;
                }
                // MONITOREXIT : object4
                // MONITOREXIT : object2
                o.m((i)iterator, (e0)object);
                bl2 = bl;
            } while (n2 == 0);
            return bl;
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
    private boolean f(Collection collection) {
        Throwable throwable2;
        block14: {
            boolean bl;
            boolean bl2;
            d.m((Object)collection, (String)"elements");
            collection = z6.o.V0((Iterable)collection);
            v v2 = this.s;
            boolean bl3 = false;
            do {
                Object object;
                block13: {
                    block12: {
                        Object object2 = w.a;
                        // MONITORENTER : object2
                        Object object3 = v2.s;
                        d.k((Object)object3, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        object = (u)o.h((f0)object3);
                        object3 = ((u)object).c;
                        int n = ((u)object).d;
                        // MONITOREXIT : object2
                        d.j((Object)object3);
                        object2 = new e((g0.c)object3);
                        Object object4 = v2.t.iterator();
                        bl = bl3;
                        while (true) {
                            bl3 = ((d0)object4).hasNext();
                            bl2 = true;
                            if (!bl3) break;
                            object = (Map.Entry)((c0)object4).next();
                            if (!(collection.contains(object.getKey()) ^ true)) continue;
                            object2.remove(object.getKey());
                            bl = true;
                        }
                        if (d.c((Object)(object2 = object2.a()), (Object)object3)) return bl;
                        object4 = v2.s;
                        d.k((Object)object4, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        object3 = o.b;
                        // MONITORENTER : object3
                        object = o.i();
                        u u2 = (u)o.u((f0)object4, v2, (i)object);
                        object4 = w.a;
                        // MONITORENTER : object4
                        try {
                            if (u2.d != n) break block12;
                            u2.c((g0.c)object2);
                            ++u2.d;
                            break block13;
                        }
                        catch (Throwable throwable2) {
                            break block14;
                        }
                    }
                    bl2 = false;
                }
                // MONITOREXIT : object4
                // MONITOREXIT : object3
                o.m((i)object, v2);
                bl3 = bl;
            } while (!bl2);
            return bl;
        }
        // MONITOREXIT : object4
        throw throwable2;
    }

    public final boolean add(Object object) {
        int n = this.t;
        switch (n) {
            default: {
                switch (n) {
                    default: {
                        w.a();
                        throw null;
                    }
                    case 1: 
                }
                w.a();
                throw null;
            }
            case 1: {
                switch (n) {
                    default: {
                        w.a();
                        throw null;
                    }
                    case 1: 
                }
                w.a();
                throw null;
            }
            case 0: 
        }
        d.m((Object)((Map.Entry)object), (String)"element");
        w.a();
        throw null;
    }

    public final void b(Collection collection) {
        switch (this.t) {
            default: {
                d.m((Object)collection, (String)"elements");
                w.a();
                throw null;
            }
            case 1: {
                d.m((Object)collection, (String)"elements");
                w.a();
                throw null;
            }
            case 0: 
        }
        d.m((Object)collection, (String)"elements");
        w.a();
        throw null;
    }

    public final boolean contains(Object object) {
        boolean bl;
        int n = this.t;
        v v2 = this.s;
        switch (n) {
            default: {
                return v2.containsValue(object);
            }
            case 1: {
                return v2.containsKey(object);
            }
            case 0: 
        }
        if (object instanceof Map.Entry && (!(object instanceof a) || object instanceof k7.c)) {
            object = (Map.Entry)object;
            d.m((Object)object, (String)"element");
            bl = d.c((Object)v2.get(object.getKey()), object.getValue());
        } else {
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean containsAll(Collection iterator) {
        int n = this.t;
        v v2 = this.s;
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        switch (n) {
            default: {
                d.m(iterator, (String)"elements");
                iterator = (Iterable)((Object)iterator);
                if (((Collection)((Object)iterator)).isEmpty()) {
                    return true;
                }
                iterator = iterator.iterator();
                do {
                    if (!iterator.hasNext()) return true;
                } while (v2.containsValue(iterator.next()));
                return bl3;
            }
            case 1: {
                d.m(iterator, (String)"elements");
                iterator = (Iterable)((Object)iterator);
                if (((Collection)((Object)iterator)).isEmpty()) {
                    return true;
                }
                iterator = iterator.iterator();
                do {
                    if (!iterator.hasNext()) return true;
                } while (v2.containsKey(iterator.next()));
                return bl;
            }
            case 0: 
        }
        d.m(iterator, (String)"elements");
        iterator = (Iterable)((Object)iterator);
        if (((Collection)((Object)iterator)).isEmpty()) {
            return true;
        }
        iterator = iterator.iterator();
        do {
            if (!iterator.hasNext()) return true;
        } while (this.contains((Map.Entry)iterator.next()));
        return bl2;
    }

    public final Iterator iterator() {
        int n = this.t;
        v v2 = this.s;
        switch (n) {
            default: {
                return new c0(v2, ((c)v2.a().c.entrySet()).iterator(), 2);
            }
            case 1: {
                return new c0(v2, ((c)v2.a().c.entrySet()).iterator(), 1);
            }
            case 0: 
        }
        return new c0(v2, ((c)v2.a().c.entrySet()).iterator(), 0);
    }

    /*
     * Unable to fully structure code
     */
    public final boolean remove(Object var1_1) {
        block11: {
            block12: {
                var2_2 = this.t;
                var5_3 = false;
                var4_4 = false;
                var3_5 = false;
                var7_6 = this.s;
                switch (var2_2) {
                    default: {
                        var8_7 = var7_6.t.iterator();
                        while (((d0)var8_7).hasNext()) {
                            var6_8 = ((c0)var8_7).next();
                            if (!d.c(((Map.Entry)var6_8).getValue(), (Object)var1_1)) continue;
                            var1_1 = var6_8;
                            ** GOTO lbl15
                        }
                        var1_1 = null;
lbl15:
                        // 2 sources

                        var1_1 = (Map.Entry)var1_1;
                        if (var1_1 != null) {
                            var7_6.remove(var1_1.getKey());
                            var3_5 = true;
                        }
                        return var3_5;
                    }
                    case 1: {
                        var3_5 = var5_3;
                        if (var7_6.remove(var1_1) != null) {
                            var3_5 = true;
                        }
                        return var3_5;
                    }
                    case 0: 
                }
                var3_5 = var4_4;
                if (!(var1_1 instanceof Map.Entry)) break block11;
                if (!(var1_1 instanceof a)) break block12;
                var3_5 = var4_4;
                if (!(var1_1 instanceof k7.c)) break block11;
            }
            var1_1 = (Map.Entry)var1_1;
            d.m((Object)var1_1, (String)"element");
            var3_5 = var4_4;
            if (var7_6.remove(var1_1.getKey()) != null) {
                var3_5 = true;
            }
        }
        return var3_5;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final boolean removeAll(Collection var1_1) {
        switch (this.t) {
            default: {
                d.m((Object)var1_1, (String)"elements");
                var5_4 = z6.o.V0((Iterable)((Iterable)var1_1));
                var1_1 = this.s;
                var3_7 = false;
                do {
                    var7_13 = w.a;
                    // MONITORENTER : var7_13
                    var6_12 /* !! */  = var1_1.s;
                    d.k((Object)var6_12 /* !! */ , (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                    var8_14 = (u)o.h((f0)var6_12 /* !! */ );
                    var6_12 /* !! */  = var8_14.c;
                    var2_10 = var8_14.d;
                    // MONITOREXIT : var7_13
                    d.j((Object)var6_12 /* !! */ );
                    var7_13 = new e((g0.c)var6_12 /* !! */ );
                    var9_15 = var1_1.t.iterator();
                    var4_11 = var3_7;
                    while (((d0)var9_15).hasNext()) {
                        var8_14 = (Map.Entry)((c0)var9_15).next();
                        if (!var5_4.contains(var8_14.getValue())) continue;
                        var7_13.remove(var8_14.getKey());
                        var4_11 = true;
                    }
                    if (d.c((Object)(var7_13 = var7_13.a()), (Object)var6_12 /* !! */ ) != false) return var4_11;
                    var8_14 = var1_1.s;
                    d.k((Object)var8_14, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                    var6_12 /* !! */  = o.b;
                    // MONITORENTER : var6_12 /* !! */ 
                    var9_15 = o.i();
                    var10_16 = (u)o.u((f0)var8_14, (e0)var1_1, (i)var9_15);
                    var8_14 = w.a;
                    // MONITORENTER : var8_14
                    try {
                        if (var10_16.d != var2_10) ** GOTO lbl45
                        var10_16.c((g0.c)var7_13);
                        ++var10_16.d;
                        var2_10 = 1;
                        ** GOTO lbl47
                    }
                    catch (Throwable var1_2) {
                        ** GOTO lbl54
                    }
lbl45:
                    // 1 sources

                    var2_10 = 0;
lbl47:
                    // 3 sources

                    // MONITOREXIT : var8_14
                    // MONITOREXIT : var6_12 /* !! */ 
                    o.m((i)var9_15, (e0)var1_1);
                    var3_7 = var4_11;
                } while (var2_10 == 0);
                return var4_11;
lbl54:
                // 2 sources

                // MONITOREXIT : var8_14
                throw var1_2;
            }
            case 1: {
                d.m((Object)var1_1, (String)"elements");
                var1_1 = ((Iterable)var1_1).iterator();
                block16: while (true) {
                    var3_8 = false;
                    while (var1_1.hasNext() != false) {
                        var5_5 = var1_1.next();
                        if (this.s.remove(var5_5) == null && !var3_8) continue block16;
                        var3_8 = true;
                    }
                    return var3_8;
                }
            }
            case 0: 
        }
        d.m((Object)var1_1, (String)"elements");
        var5_6 = var1_1.iterator();
        block18: while (true) {
            var3_9 = false;
            while (var5_6.hasNext() != false) {
                var1_1 = ((Map.Entry)var5_6.next()).getKey();
                if (this.s.remove(var1_1) == null && !var3_9) continue block18;
                var3_9 = true;
            }
            return var3_9;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final boolean retainAll(Collection var1_1) {
        switch (this.t) {
            default: {
                d.m((Object)var1_1, (String)"elements");
                var1_1 = z6.o.V0((Iterable)var1_1);
                var6_4 = this.s;
                var5_5 = false;
                do {
                    var8_10 = w.a;
                    // MONITORENTER : var8_10
                    var7_9 /* !! */  = var6_4.s;
                    d.k((Object)var7_9 /* !! */ , (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                    var9_11 /* !! */  = (u)o.h((f0)var7_9 /* !! */ );
                    var7_9 /* !! */  = var9_11 /* !! */ .c;
                    var3_7 = var9_11 /* !! */ .d;
                    // MONITOREXIT : var8_10
                    d.j((Object)var7_9 /* !! */ );
                    var9_11 /* !! */  = new e((g0.c)var7_9 /* !! */ );
                    var8_10 = var6_4.t.iterator();
                    var4_8 = var5_5;
                    while (true) {
                        var5_5 = ((d0)var8_10).hasNext();
                        var2_6 = true;
                        if (!var5_5) break;
                        var10_12 = (Map.Entry)((c0)var8_10).next();
                        if (!(var1_1.contains(var10_12.getValue()) ^ true)) continue;
                        var9_11 /* !! */ .remove(var10_12.getKey());
                        var4_8 = true;
                    }
                    var8_10 = var9_11 /* !! */ .a();
                    if (d.c((Object)var8_10, (Object)var7_9 /* !! */ ) != false) return var4_8;
                    var9_11 /* !! */  = var6_4.s;
                    d.k((Object)var9_11 /* !! */ , (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                    var7_9 /* !! */  = o.b;
                    // MONITORENTER : var7_9 /* !! */ 
                    var10_12 = o.i();
                    var11_13 = (u)o.u((f0)var9_11 /* !! */ , var6_4, (i)var10_12);
                    var9_11 /* !! */  = w.a;
                    // MONITORENTER : var9_11 /* !! */ 
                    try {
                        if (var11_13.d != var3_7) ** GOTO lbl48
                        var11_13.c((g0.c)var8_10);
                        ++var11_13.d;
                        ** GOTO lbl50
                    }
                    catch (Throwable var1_2) {
                        ** GOTO lbl57
                    }
lbl48:
                    // 1 sources

                    var2_6 = false;
lbl50:
                    // 3 sources

                    // MONITOREXIT : var9_11 /* !! */ 
                    // MONITOREXIT : var7_9 /* !! */ 
                    o.m((i)var10_12, var6_4);
                    var5_5 = var4_8;
                } while (!var2_6);
                return var4_8;
lbl57:
                // 2 sources

                // MONITOREXIT : var9_11 /* !! */ 
                throw var1_2;
            }
            case 1: {
                return this.f(var1_1);
            }
            case 0: 
        }
        return this.d(var1_1);
    }
}
