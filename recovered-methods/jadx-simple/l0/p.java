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

    public p(v r8, int r9) {
        this.f6219t = r9;
        if (r9 != 1) goto L5;
        v4.d.m(r8, "map");
        super(r8);
        return;
    L5:
        if (r9 == 2) goto L8;
        v4.d.m(r8, "map");
        super(r8);
        return;
    L8:
        v4.d.m(r8, "map");
        super(r8);
    }

    private boolean d(Collection r12) {
        v4.d.m(r12, "elements");
        Collection r13 = r12;
        int r8 = c6.s(r7.e.y0(r13));
        if (r8 >= 16) goto L5;
        r8 = 16;
    L5:
        LinkedHashMap r9 = new LinkedHashMap(r8);
        Iterator r14 = r13.iterator();
    L7:
        if (r14.hasNext() == false) goto L9;
        Map.Entry r10 = (Map.Entry) r14.next();
        r9.put(r10.getKey(), r10.getValue());
        goto L7
    L9:
        v r15 = this.f6220s;
        boolean r11 = false;
    L10:
        Object r16 = w.f6231a;
        monitor-enter(r16);
        u r17 = r15.f6227s;     // Catch: Throwable -> L47
        v4.d.k(r17, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L47
        u r18 = (u) o.h(r17);     // Catch: Throwable -> L47
        e0.e r19 = r18.f6225c;     // Catch: Throwable -> L47
        int r20 = r18.f6226d;     // Catch: Throwable -> L47
        monitor-exit(r16);
        v4.d.j(r19);
        g0.e r21 = new g0.e((g0.c) r19);
        Object r22 = r15.f6228t.iterator();
    L15:
        boolean r23 = true;
        if (((d0) r22).hasNext() == false) goto L22;
        Map.Entry r24 = (Map.Entry) ((c0) r22).next();
        if (r9.containsKey(r24.getKey()) == false) goto L21;
        if (v4.d.c(r9.get(r24.getKey()), r24.getValue()) == true) goto L15;
    L21:
        r21.remove(r24.getKey());
        r11 = true;
        goto L15
    L22:
        g0.c r25 = r21.a();
        if (v4.d.c(r25, r19) == true) goto L46;
        u r26 = r15.f6227s;
        v4.d.k(r26, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r27 = o.f6211b;
        monitor-enter(r27);
        i r28 = o.i();     // Catch: Throwable -> L40
        u r29 = (u) o.u(r26, r15, r28);     // Catch: Throwable -> L40
        Object r30 = w.f6231a;     // Catch: Throwable -> L40
        monitor-enter(r30);     // Catch: Throwable -> L40
    L32:
        th = move-exception;
        throw th;     // Catch: Throwable -> L40
    L29:
        if (r29.f6226d != r20) goto L34;
        r29.c(r25);     // Catch: Throwable -> L32
        r29.f6226d++;     // Catch: Throwable -> L32
    L35:
        monitor-exit(r30);     // Catch: Throwable -> L40
        monitor-exit(r27);
        o.m(r28, r15);
        if (r23 == false) goto L10;
    L34:
        r23 = false;
    L40:
        th = move-exception;
        throw th;
    L46:
        return r11;
    L47:
        th = move-exception;
        throw th;
    }

    private boolean f(Collection r12) {
        v4.d.m(r12, "elements");
        Set r13 = z6.o.V0(r12);
        v r8 = this.f6220s;
        boolean r9 = false;
    L3:
        Object r10 = w.f6231a;
        monitor-enter(r10);
        u r11 = r8.f6227s;     // Catch: Throwable -> L38
        v4.d.k(r11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L38
        u r14 = (u) o.h(r11);     // Catch: Throwable -> L38
        e0.e r15 = r14.f6225c;     // Catch: Throwable -> L38
        int r16 = r14.f6226d;     // Catch: Throwable -> L38
        monitor-exit(r10);
        v4.d.j(r15);
        g0.e r17 = new g0.e((g0.c) r15);
        Object r18 = r8.f6228t.iterator();
    L8:
        boolean r19 = true;
        if (((d0) r18).hasNext() == false) goto L13;
        Map.Entry r20 = (Map.Entry) ((c0) r18).next();
        if ((!r13.contains(r20.getKey())) == false) goto L8;
        r17.remove(r20.getKey());
        r9 = true;
        goto L8
    L13:
        g0.c r21 = r17.a();
        if (v4.d.c(r21, r15) == true) goto L37;
        u r22 = r8.f6227s;
        v4.d.k(r22, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r23 = o.f6211b;
        monitor-enter(r23);
        i r24 = o.i();     // Catch: Throwable -> L31
        u r25 = (u) o.u(r22, r8, r24);     // Catch: Throwable -> L31
        Object r26 = w.f6231a;     // Catch: Throwable -> L31
        monitor-enter(r26);     // Catch: Throwable -> L31
    L23:
        th = move-exception;
        throw th;     // Catch: Throwable -> L31
    L20:
        if (r25.f6226d != r16) goto L25;
        r25.c(r21);     // Catch: Throwable -> L23
        r25.f6226d++;     // Catch: Throwable -> L23
    L26:
        monitor-exit(r26);     // Catch: Throwable -> L31
        monitor-exit(r23);
        o.m(r24, r8);
        if (r19 == false) goto L3;
    L25:
        r19 = false;
    L31:
        th = move-exception;
        throw th;
    L37:
        return r9;
    L38:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object r8) {
        int r9 = this.f6219t;
        switch(r9) {
            case 0: goto L14;
            case 1: goto L9;
            default: goto L4;
        };
    L4:
        switch(r9) {
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        w.a();
        throw null;
    L7:
        w.a();
        throw null;
    L9:
        switch(r9) {
            case 1: goto L12;
            default: goto L10;
        };
    L10:
        w.a();
        throw null;
    L12:
        w.a();
        throw null;
    L14:
        v4.d.m((Map.Entry) r8, "element");
        w.a();
        throw null;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean addAll(Collection r8) {
        switch(this.f6219t) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        b(r8);
        throw null;
    L6:
        b(r8);
        throw null;
    L8:
        b(r8);
        throw null;
    }

    public final void b(Collection r8) {
        switch(this.f6219t) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        v4.d.m(r8, "elements");
        w.a();
        throw null;
    L6:
        v4.d.m(r8, "elements");
        w.a();
        throw null;
    L8:
        v4.d.m(r8, "elements");
        w.a();
        throw null;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object r8) {
        int r9 = this.f6219t;
        v r10 = this.f6220s;
        switch(r9) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return r10.containsValue(r8);
    L7:
        return r10.containsKey(r8);
    L9:
        if ((r8 instanceof Map.Entry) == true) goto L11;
    L15:
        return false;
    L11:
        if ((r8 instanceof k7.a) == true) goto L13;
    L14:
        Map.Entry r11 = (Map.Entry) r8;
        v4.d.m(r11, "element");
        return v4.d.c(r10.get(r11.getKey()), r11.getValue());
    L13:
        if ((r8 instanceof k7.c) == false) goto L15;
        goto L14
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection r8) {
        int r9 = this.f6219t;
        v r10 = this.f6220s;
        switch(r9) {
            case 0: goto L22;
            case 1: goto L13;
            default: goto L4;
        };
    L4:
        v4.d.m(r8, "elements");
        Collection r11 = r8;
        if (r11.isEmpty() == false) goto L7;
    L6:
        return true;
    L7:
        Iterator r12 = r11.iterator();
    L9:
        if (r12.hasNext() == false) goto L6;
        if (r10.containsValue(r12.next()) == true) goto L9;
        return false;
    L13:
        v4.d.m(r8, "elements");
        Collection r13 = r8;
        if (r13.isEmpty() == false) goto L16;
    L15:
        return true;
    L16:
        Iterator r14 = r13.iterator();
    L18:
        if (r14.hasNext() == false) goto L15;
        if (r10.containsKey(r14.next()) == true) goto L18;
        return false;
    L22:
        v4.d.m(r8, "elements");
        Collection r15 = r8;
        if (r15.isEmpty() == false) goto L25;
    L24:
        return true;
    L25:
        Iterator r16 = r15.iterator();
    L27:
        if (r16.hasNext() == false) goto L24;
        if (contains((Map.Entry) r16.next()) == true) goto L27;
        return false;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int r8 = this.f6219t;
        v r9 = this.f6220s;
        switch(r8) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return new c0(r9, ((e0.c) r9.a().f6225c.entrySet()).iterator(), 2);
    L7:
        return new c0(r9, ((e0.c) r9.a().f6225c.entrySet()).iterator(), 1);
    L9:
        return new c0(r9, ((e0.c) r9.a().f6225c.entrySet()).iterator(), 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object r8) {
        int r9 = this.f6219t;
        v r10 = this.f6220s;
        switch(r9) {
            case 0: goto L20;
            case 1: goto L16;
            default: goto L4;
        };
    L4:
        Object r11 = r10.f6228t.iterator();
    L6:
        if (((d0) r11).hasNext() == false) goto L10;
        Object r12 = ((c0) r11).next();
        if (v4.d.c(((Map.Entry) r12).getValue(), r8) == false) goto L6;
    L11:
        Map.Entry r13 = (Map.Entry) r12;
        if (r13 == null) goto L32;
        r10.remove(r13.getKey());
        return true;
    L32:
        return false;
    L10:
        r12 = null;
        goto L11
    L16:
        if (r10.remove(r8) == null) goto L33;
        return true;
    L33:
        return false;
    L20:
        if ((r8 instanceof Map.Entry) == true) goto L22;
        return false;
    L22:
        if ((r8 instanceof k7.a) == true) goto L24;
    L25:
        Map.Entry r14 = (Map.Entry) r8;
        v4.d.m(r14, "element");
        if (r10.remove(r14.getKey()) == null) goto L36;
        return true;
    L36:
        return false;
    L24:
        if ((r8 instanceof k7.c) == true) goto L25;
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection r12) {
        switch(this.f6219t) {
            case 0: goto L52;
            case 1: goto L43;
            default: goto L4;
        };
    L4:
        v4.d.m(r12, "elements");
        Set r13 = z6.o.V0(r12);
        v r8 = this.f6220s;
        boolean r9 = false;
    L5:
        Object r10 = w.f6231a;
        monitor-enter(r10);
        u r11 = r8.f6227s;     // Catch: Throwable -> L40
        v4.d.k(r11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L40
        u r14 = (u) o.h(r11);     // Catch: Throwable -> L40
        e0.e r15 = r14.f6225c;     // Catch: Throwable -> L40
        int r16 = r14.f6226d;     // Catch: Throwable -> L40
        monitor-exit(r10);
        v4.d.j(r15);
        g0.e r17 = new g0.e((g0.c) r15);
        Object r18 = r8.f6228t.iterator();
    L11:
        if (((d0) r18).hasNext() == false) goto L15;
        Map.Entry r19 = (Map.Entry) ((c0) r18).next();
        if (r13.contains(r19.getValue()) == false) goto L11;
        r17.remove(r19.getKey());
        r9 = true;
        goto L11
    L15:
        g0.c r20 = r17.a();
        if (v4.d.c(r20, r15) == true) goto L39;
        u r21 = r8.f6227s;
        v4.d.k(r21, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r22 = o.f6211b;
        monitor-enter(r22);
        i r23 = o.i();     // Catch: Throwable -> L33
        u r24 = (u) o.u(r21, r8, r23);     // Catch: Throwable -> L33
        Object r25 = w.f6231a;     // Catch: Throwable -> L33
        monitor-enter(r25);     // Catch: Throwable -> L33
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L33
    L22:
        if (r24.f6226d != r16) goto L27;
        r24.c(r20);     // Catch: Throwable -> L25
        r24.f6226d++;     // Catch: Throwable -> L25
        boolean r26 = true;
    L28:
        monitor-exit(r25);     // Catch: Throwable -> L33
        monitor-exit(r22);
        o.m(r23, r8);
        if (r26 == false) goto L5;
    L27:
        r26 = false;
    L33:
        th = move-exception;
        throw th;
    L39:
        return r9;
    L40:
        th = move-exception;
        throw th;
    L43:
        v4.d.m(r12, "elements");
        Iterator r110 = r12.iterator();
    L44:
        boolean r27 = false;
    L46:
        if (r110.hasNext() == false) goto L51;
        if (this.f6220s.remove(r110.next()) != null) goto L50;
        if (r27 == false) goto L44;
    L50:
        r27 = true;
        goto L46
    L51:
        return r27;
    L52:
        v4.d.m(r12, "elements");
        Iterator r111 = r12.iterator();
    L53:
        boolean r28 = false;
    L55:
        if (r111.hasNext() == false) goto L60;
        if (this.f6220s.remove(((Map.Entry) r111.next()).getKey()) != null) goto L59;
        if (r28 == false) goto L53;
    L59:
        r28 = true;
        goto L55
    L60:
        return r28;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection r12) {
        switch(this.f6219t) {
            case 0: goto L46;
            case 1: goto L44;
            default: goto L4;
        };
    L4:
        v4.d.m(r12, "elements");
        Set r13 = z6.o.V0(r12);
        v r8 = this.f6220s;
        boolean r9 = false;
    L5:
        Object r10 = w.f6231a;
        monitor-enter(r10);
        u r11 = r8.f6227s;     // Catch: Throwable -> L40
        v4.d.k(r11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L40
        u r14 = (u) o.h(r11);     // Catch: Throwable -> L40
        e0.e r15 = r14.f6225c;     // Catch: Throwable -> L40
        int r16 = r14.f6226d;     // Catch: Throwable -> L40
        monitor-exit(r10);
        v4.d.j(r15);
        g0.e r17 = new g0.e((g0.c) r15);
        Object r18 = r8.f6228t.iterator();
    L10:
        boolean r19 = true;
        if (((d0) r18).hasNext() == false) goto L15;
        Map.Entry r20 = (Map.Entry) ((c0) r18).next();
        if ((!r13.contains(r20.getValue())) == false) goto L10;
        r17.remove(r20.getKey());
        r9 = true;
        goto L10
    L15:
        g0.c r21 = r17.a();
        if (v4.d.c(r21, r15) == true) goto L39;
        u r22 = r8.f6227s;
        v4.d.k(r22, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r23 = o.f6211b;
        monitor-enter(r23);
        i r24 = o.i();     // Catch: Throwable -> L33
        u r25 = (u) o.u(r22, r8, r24);     // Catch: Throwable -> L33
        Object r26 = w.f6231a;     // Catch: Throwable -> L33
        monitor-enter(r26);     // Catch: Throwable -> L33
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L33
    L22:
        if (r25.f6226d != r16) goto L27;
        r25.c(r21);     // Catch: Throwable -> L25
        r25.f6226d++;     // Catch: Throwable -> L25
    L28:
        monitor-exit(r26);     // Catch: Throwable -> L33
        monitor-exit(r23);
        o.m(r24, r8);
        if (r19 == false) goto L5;
    L27:
        r19 = false;
    L33:
        th = move-exception;
        throw th;
    L39:
        return r9;
    L40:
        th = move-exception;
        throw th;
    L44:
        return f(r12);
    L46:
        return d(r12);
    }
}
