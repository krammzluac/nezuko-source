package l0;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class p extends q {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f6219t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(v vVar, int i9) {
        super(vVar);
        this.f6219t = i9;
        if (i9 == 1) {
            v4.d.m(vVar, "map");
            super(vVar);
        } else if (i9 != 2) {
            v4.d.m(vVar, "map");
        } else {
            v4.d.m(vVar, "map");
            super(vVar);
        }
    }

    private boolean d(Collection collection) {
        e0.e eVar;
        int i9;
        boolean z;
        i iVarI;
        v4.d.m(collection, "elements");
        Collection<Map.Entry> collection2 = collection;
        int iS = c6.s(r7.e.y0(collection2));
        if (iS < 16) {
            iS = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
        for (Map.Entry entry : collection2) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        v vVar = this.f6220s;
        boolean z8 = false;
        do {
            synchronized (w.f6231a) {
                u uVar = vVar.f6227s;
                v4.d.k(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                u uVar2 = (u) o.h(uVar);
                eVar = uVar2.f6225c;
                i9 = uVar2.f6226d;
            }
            v4.d.j(eVar);
            g0.e eVar2 = new g0.e((g0.c) eVar);
            Object it = vVar.f6228t.iterator();
            while (true) {
                z = true;
                if (!((d0) it).hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) ((c0) it).next();
                if (!linkedHashMap.containsKey(entry2.getKey()) || !v4.d.c(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                    eVar2.remove(entry2.getKey());
                    z8 = true;
                }
            }
            g0.c cVarA = eVar2.a();
            if (v4.d.c(cVarA, eVar)) {
                break;
            }
            u uVar3 = vVar.f6227s;
            v4.d.k(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                u uVar4 = (u) o.u(uVar3, vVar, iVarI);
                synchronized (w.f6231a) {
                    if (uVar4.f6226d == i9) {
                        uVar4.c(cVarA);
                        uVar4.f6226d++;
                    } else {
                        z = false;
                    }
                }
            }
            o.m(iVarI, vVar);
        } while (!z);
        return z8;
    }

    private boolean f(Collection collection) {
        e0.e eVar;
        int i9;
        boolean z;
        i iVarI;
        v4.d.m(collection, "elements");
        Set setV0 = z6.o.V0(collection);
        v vVar = this.f6220s;
        boolean z8 = false;
        do {
            synchronized (w.f6231a) {
                u uVar = vVar.f6227s;
                v4.d.k(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                u uVar2 = (u) o.h(uVar);
                eVar = uVar2.f6225c;
                i9 = uVar2.f6226d;
            }
            v4.d.j(eVar);
            g0.e eVar2 = new g0.e((g0.c) eVar);
            Object it = vVar.f6228t.iterator();
            while (true) {
                z = true;
                if (!((d0) it).hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ((c0) it).next();
                if (!setV0.contains(entry.getKey())) {
                    eVar2.remove(entry.getKey());
                    z8 = true;
                }
            }
            g0.c cVarA = eVar2.a();
            if (v4.d.c(cVarA, eVar)) {
                break;
            }
            u uVar3 = vVar.f6227s;
            v4.d.k(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                u uVar4 = (u) o.u(uVar3, vVar, iVarI);
                synchronized (w.f6231a) {
                    if (uVar4.f6226d == i9) {
                        uVar4.c(cVarA);
                        uVar4.f6226d++;
                    } else {
                        z = false;
                    }
                }
            }
            o.m(iVarI, vVar);
        } while (!z);
        return z8;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        int i9 = this.f6219t;
        switch (i9) {
            case 0:
                v4.d.m((Map.Entry) obj, "element");
                w.a();
                throw null;
            case 1:
                switch (i9) {
                    case 1:
                        w.a();
                        throw null;
                    default:
                        w.a();
                        throw null;
                }
            default:
                switch (i9) {
                    case 1:
                        w.a();
                        throw null;
                    default:
                        w.a();
                        throw null;
                }
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean addAll(Collection collection) {
        switch (this.f6219t) {
            case 0:
                b(collection);
                throw null;
            case 1:
                b(collection);
                throw null;
            default:
                b(collection);
                throw null;
        }
    }

    public final void b(Collection collection) {
        switch (this.f6219t) {
            case 0:
                v4.d.m(collection, "elements");
                w.a();
                throw null;
            case 1:
                v4.d.m(collection, "elements");
                w.a();
                throw null;
            default:
                v4.d.m(collection, "elements");
                w.a();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        int i9 = this.f6219t;
        v vVar = this.f6220s;
        switch (i9) {
            case 0:
                if (!(obj instanceof Map.Entry) || ((obj instanceof k7.a) && !(obj instanceof k7.c))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                v4.d.m(entry, "element");
                return v4.d.c(vVar.get(entry.getKey()), entry.getValue());
            case 1:
                return vVar.containsKey(obj);
            default:
                return vVar.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        int i9 = this.f6219t;
        v vVar = this.f6220s;
        switch (i9) {
            case 0:
                v4.d.m(collection, "elements");
                Collection collection2 = collection;
                if (!collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!contains((Map.Entry) it.next())) {
                            return false;
                        }
                    }
                }
                return true;
            case 1:
                v4.d.m(collection, "elements");
                Collection collection3 = collection;
                if (!collection3.isEmpty()) {
                    Iterator it2 = collection3.iterator();
                    while (it2.hasNext()) {
                        if (!vVar.containsKey(it2.next())) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                v4.d.m(collection, "elements");
                Collection collection4 = collection;
                if (!collection4.isEmpty()) {
                    Iterator it3 = collection4.iterator();
                    while (it3.hasNext()) {
                        if (!vVar.containsValue(it3.next())) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i9 = this.f6219t;
        v vVar = this.f6220s;
        switch (i9) {
            case 0:
                return new c0(vVar, ((e0.c) vVar.a().f6225c.entrySet()).iterator(), 0);
            case 1:
                return new c0(vVar, ((e0.c) vVar.a().f6225c.entrySet()).iterator(), 1);
            default:
                return new c0(vVar, ((e0.c) vVar.a().f6225c.entrySet()).iterator(), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v8 java.lang.Object, still in use, count: 2, list:
          (r4v8 java.lang.Object) from 0x002e: PHI (r4 I:??) = (r4v3 java.lang.Object), (r4v8 java.lang.Object) binds: [B:10:0x002d, B:30:0x002e] A[DONT_GENERATE, DONT_INLINE]
          (r4v8 java.lang.Object) from 0x0020: CHECK_CAST (java.util.Map$Entry) (r4v8 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = r6.f6219t
            r1 = 0
            r2 = 1
            l0.v r3 = r6.f6220s
            switch(r0) {
                case 0: goto L43;
                case 1: goto L3b;
                default: goto L9;
            }
        L9:
            l0.p r0 = r3.f6228t
            java.util.Iterator r0 = r0.iterator()
        Lf:
            r4 = r0
            l0.d0 r4 = (l0.d0) r4
            boolean r4 = r4.hasNext()
            if (r4 == 0) goto L2d
            r4 = r0
            l0.c0 r4 = (l0.c0) r4
            java.lang.Object r4 = r4.next()
            r5 = r4
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r5 = r5.getValue()
            boolean r5 = v4.d.c(r5, r7)
            if (r5 == 0) goto Lf
            goto L2e
        L2d:
            r4 = 0
        L2e:
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            if (r4 == 0) goto L3a
            java.lang.Object r7 = r4.getKey()
            r3.remove(r7)
            r1 = 1
        L3a:
            return r1
        L3b:
            java.lang.Object r7 = r3.remove(r7)
            if (r7 == 0) goto L42
            r1 = 1
        L42:
            return r1
        L43:
            boolean r0 = r7 instanceof java.util.Map.Entry
            if (r0 == 0) goto L61
            boolean r0 = r7 instanceof k7.a
            if (r0 == 0) goto L4f
            boolean r0 = r7 instanceof k7.c
            if (r0 == 0) goto L61
        L4f:
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.String r0 = "element"
            v4.d.m(r7, r0)
            java.lang.Object r7 = r7.getKey()
            java.lang.Object r7 = r3.remove(r7)
            if (r7 == 0) goto L61
            r1 = 1
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.p.remove(java.lang.Object):boolean");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        e0.e eVar;
        int i9;
        i iVarI;
        boolean z;
        switch (this.f6219t) {
            case 0:
                v4.d.m(collection, "elements");
                Iterator it = collection.iterator();
                while (true) {
                    boolean z8 = false;
                    while (it.hasNext()) {
                        if (this.f6220s.remove(((Map.Entry) it.next()).getKey()) != null || z8) {
                            z8 = true;
                        }
                    }
                    return z8;
                }
            case 1:
                v4.d.m(collection, "elements");
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z9 = false;
                    while (it2.hasNext()) {
                        if (this.f6220s.remove(it2.next()) != null || z9) {
                            z9 = true;
                        }
                    }
                    return z9;
                }
            default:
                v4.d.m(collection, "elements");
                Set setV0 = z6.o.V0(collection);
                v vVar = this.f6220s;
                boolean z10 = false;
                do {
                    synchronized (w.f6231a) {
                        u uVar = vVar.f6227s;
                        v4.d.k(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        u uVar2 = (u) o.h(uVar);
                        eVar = uVar2.f6225c;
                        i9 = uVar2.f6226d;
                    }
                    v4.d.j(eVar);
                    g0.e eVar2 = new g0.e((g0.c) eVar);
                    Object it3 = vVar.f6228t.iterator();
                    while (((d0) it3).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((c0) it3).next();
                        if (setV0.contains(entry.getValue())) {
                            eVar2.remove(entry.getKey());
                            z10 = true;
                        }
                    }
                    g0.c cVarA = eVar2.a();
                    if (!v4.d.c(cVarA, eVar)) {
                        u uVar3 = vVar.f6227s;
                        v4.d.k(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        synchronized (o.f6211b) {
                            iVarI = o.i();
                            u uVar4 = (u) o.u(uVar3, vVar, iVarI);
                            synchronized (w.f6231a) {
                                if (uVar4.f6226d == i9) {
                                    uVar4.c(cVarA);
                                    uVar4.f6226d++;
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                        }
                        o.m(iVarI, vVar);
                    }
                    return z10;
                } while (!z);
                return z10;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        e0.e eVar;
        int i9;
        boolean z;
        i iVarI;
        switch (this.f6219t) {
            case 0:
                return d(collection);
            case 1:
                return f(collection);
            default:
                v4.d.m(collection, "elements");
                Set setV0 = z6.o.V0(collection);
                v vVar = this.f6220s;
                boolean z8 = false;
                do {
                    synchronized (w.f6231a) {
                        u uVar = vVar.f6227s;
                        v4.d.k(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        u uVar2 = (u) o.h(uVar);
                        eVar = uVar2.f6225c;
                        i9 = uVar2.f6226d;
                    }
                    v4.d.j(eVar);
                    g0.e eVar2 = new g0.e((g0.c) eVar);
                    Object it = vVar.f6228t.iterator();
                    while (true) {
                        z = true;
                        if (!((d0) it).hasNext()) {
                            g0.c cVarA = eVar2.a();
                            if (!v4.d.c(cVarA, eVar)) {
                                u uVar3 = vVar.f6227s;
                                v4.d.k(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                                synchronized (o.f6211b) {
                                    iVarI = o.i();
                                    u uVar4 = (u) o.u(uVar3, vVar, iVarI);
                                    synchronized (w.f6231a) {
                                        if (uVar4.f6226d == i9) {
                                            uVar4.c(cVarA);
                                            uVar4.f6226d++;
                                        } else {
                                            z = false;
                                        }
                                        break;
                                    }
                                }
                                o.m(iVarI, vVar);
                            }
                            return z8;
                        }
                        Map.Entry entry = (Map.Entry) ((c0) it).next();
                        if (!setV0.contains(entry.getValue())) {
                            eVar2.remove(entry.getKey());
                            z8 = true;
                        }
                    }
                } while (!z);
                return z8;
        }
    }
}
