package c0;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class q2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Set f2596s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i7.c f2597t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public u7.g f2598u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public l0.f f2599v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f2600w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2601x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public /* synthetic */ Object f2602y;
    public final /* synthetic */ i7.a z;

    public q2(i7.a r8, c7.e r9) {
        this.z = r8;
        super(2, r9);
    }

    @Override // e7.a
    public final c7.e create(Object r8, c7.e r9) {
        q2 r10 = new q2(this.z, r9);
        r10.f2602y = r8;
        return r10;
    }

    @Override // i7.e
    public final Object invoke(Object r8, Object r9) {
        return ((q2) create((v7.f) r8, (c7.e) r9)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x012b -> B:78:0x0164). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x014c -> B:78:0x0164). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0163 -> B:78:0x0164). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r17) {
        d7.a r8 = d7.a.f4017s;
        int r9 = this.f2601x;
        int r10 = 0;
        int r11 = 3;
        int r12 = 1;
        if (r9 == 0) goto L20;
        if (r9 == 1) goto L17;
        if (r9 == 2) goto L14;
        if (r9 != 3) goto L13;
        Object r13 = this.f2600w;
        l0.f r14 = this.f2599v;
        u7.g r15 = this.f2598u;
        i7.c r16 = this.f2597t;
        Set r18 = this.f2596s;
        v7.f r19 = (v7.f) this.f2602y;
        c6.w(r17);     // Catch: Throwable -> L10
        q2 r110 = this;
    L34:
        r110.f2602y = r19;     // Catch: Throwable -> L10
        r110.f2596s = r18;     // Catch: Throwable -> L10
        r110.f2597t = r16;     // Catch: Throwable -> L10
        r110.f2598u = r15;     // Catch: Throwable -> L10
        r110.f2599v = r14;     // Catch: Throwable -> L10
        r110.f2600w = r13;     // Catch: Throwable -> L10
        r110.f2601x = 2;     // Catch: Throwable -> L10
        Object r111 = r15.d(r110);     // Catch: Throwable -> L10
        if (r111 != r8) goto L37;
        return r8;
    L37:
        Set r112 = (Set) r111;     // Catch: Throwable -> L10
        boolean r113 = false;
    L38:
        if (r113 == false) goto L40;
    L60:
        r113 = true;
    L61:
        Object r20 = r15.i();     // Catch: Throwable -> L10
        if ((r20 instanceof u7.i) == false) goto L65;
        r20 = null;
    L65:
        r112 = (Set) r20;     // Catch: Throwable -> L10
        if (r112 != null) goto L38;
        if (r113 == false) goto L34;
        r18.clear();     // Catch: Throwable -> L10
        l0.i r21 = l0.o.i().r(r16);     // Catch: Throwable -> L10
        i7.a r114 = r110.z;     // Catch: Throwable -> L10
        l0.i r115 = r21.i();     // Catch: Throwable -> L83
        Object r116 = r114.invoke();     // Catch: Throwable -> L79
        l0.i.o(r115);     // Catch: Throwable -> L83
        r21.c();     // Catch: Throwable -> L10
        if (v4.d.c(r116, r13) == true) goto L34;
        r110.f2602y = r19;     // Catch: Throwable -> L10
        r110.f2596s = r18;     // Catch: Throwable -> L10
        r110.f2597t = r16;     // Catch: Throwable -> L10
        r110.f2598u = r15;     // Catch: Throwable -> L10
        r110.f2599v = r14;     // Catch: Throwable -> L10
        r110.f2600w = r116;     // Catch: Throwable -> L10
        r110.f2601x = 3;     // Catch: Throwable -> L10
        if (r19.e(r116, r110) != r8) goto L77;
        return r8;
    L77:
        r13 = r116;
        goto L34
    L79:
        th = move-exception;
        l0.i.o(r115);     // Catch: Throwable -> L83
        throw th;     // Catch: Throwable -> L83
    L83:
        th = move-exception;
        r21.c();     // Catch: Throwable -> L10
        throw th;     // Catch: Throwable -> L10
    L40:
        if (r18.size() >= r112.size()) goto L51;
        if (r18.isEmpty() == true) goto L59;
        Iterator r22 = r18.iterator();     // Catch: Throwable -> L10
    L46:
        if (r22.hasNext() == false) goto L59;
        if (r112.contains(r22.next()) == false) goto L46;
    L59:
        r113 = false;
        goto L61
    L51:
        if (r112.isEmpty() == true) goto L59;
        Iterator r23 = r112.iterator();     // Catch: Throwable -> L10
    L55:
        if (r23.hasNext() == false) goto L59;
        if (r18.contains(r23.next()) == false) goto L55;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        r13 = this.f2600w;
        r14 = this.f2599v;
        r15 = this.f2598u;
        r16 = this.f2597t;
        r18 = this.f2596s;
        r19 = (v7.f) this.f2602y;
        c6.w(r17);     // Catch: Throwable -> L10
        r111 = r17;
        r110 = this;
        goto L37
    L17:
        r13 = this.f2600w;
        r14 = this.f2599v;
        r15 = this.f2598u;
        r16 = this.f2597t;
        r18 = this.f2596s;
        r19 = (v7.f) this.f2602y;
        c6.w(r17);     // Catch: Throwable -> L10
    L33:
        r110 = this;
        goto L34
    L20:
        c6.w(r17);
        r19 = (v7.f) this.f2602y;
        r18 = new LinkedHashSet();
        r16 = new p0(r11, r18);
        r15 = s7.z.b(Integer.MAX_VALUE, null, 6);
        y1 r24 = new y1(r12, r15);
        g4.b r25 = l0.o.f6210a;
        l0.o.f(l0.n.f6208u);
        Object r26 = l0.o.f6211b;
        monitor-enter(r26);
        l0.o.f6215f.add(r24);     // Catch: Throwable -> L96
        monitor-exit(r26);
        r14 = new l0.h(r24, r10);
        l0.i r27 = l0.o.i().r(r16);     // Catch: Throwable -> L10
        i7.a r117 = this.z;     // Catch: Throwable -> L10
        l0.i r118 = r27.i();     // Catch: Throwable -> L91
        Object r119 = r117.invoke();     // Catch: Throwable -> L87
        l0.i.o(r118);     // Catch: Throwable -> L91
        r27.c();     // Catch: Throwable -> L10
        this.f2602y = r19;     // Catch: Throwable -> L10
        this.f2596s = r18;     // Catch: Throwable -> L10
        this.f2597t = r16;     // Catch: Throwable -> L10
        this.f2598u = r15;     // Catch: Throwable -> L10
        this.f2599v = r14;     // Catch: Throwable -> L10
        this.f2600w = r119;     // Catch: Throwable -> L10
        this.f2601x = 1;     // Catch: Throwable -> L10
        if (r19.e(r119, this) != r8) goto L32;
        return r8;
    L32:
        r13 = r119;
        goto L33
    L87:
        th = move-exception;
        l0.i.o(r118);     // Catch: Throwable -> L91
        throw th;     // Catch: Throwable -> L91
    L91:
        th = move-exception;
        r27.c();     // Catch: Throwable -> L10
        throw th;     // Catch: Throwable -> L10
    L96:
        th = move-exception;
        throw th;
    L10:
        th = move-exception;
        ((l0.h) r14).a();
        throw th;
    }
}
