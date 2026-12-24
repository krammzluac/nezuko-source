package c0;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends e7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List f2388s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List f2389t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List f2390u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Set f2391v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Set f2392w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2393x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public /* synthetic */ h1 f2394y;
    public final /* synthetic */ b2 z;

    public a2(b2 r8, c7.e r9) {
        this.z = r8;
        super(3, r9);
    }

    public static final void d(List r8, List r9, List r10, Set r11, Set r12) {
        r8.clear();
        r9.clear();
        r10.clear();
        r11.clear();
        r12.clear();
    }

    public static final void f(List r8, b2 r9) {
        r8.clear();
        Object r10 = r9.f2404b;
        monitor-enter(r10);
        ArrayList r11 = r9.f2411i;     // Catch: Throwable -> L7
        int r12 = r11.size();     // Catch: Throwable -> L7
        int r13 = 0;
    L5:
        if (r13 >= r12) goto L9;
        a2.a.v(r11.get(r13));     // Catch: Throwable -> L7
        r8.add(null);     // Catch: Throwable -> L7
        r13 = r13 + 1;     // Catch: Throwable -> L7
        goto L5
    L9:
        r9.f2411i.clear();     // Catch: Throwable -> L7
        monitor-exit(r10);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // i7.f
    public final Object invoke(Object r8, Object r9, Object r10) {
        s7.y r11 = (s7.y) r8;
        b2 r12 = this.z;
        a2 r13 = new a2(r12, (c7.e) r10);
        r13.f2394y = (h1) r9;
        return r13.invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00db -> B:11:0x0076). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x011a -> B:40:0x011e). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r20) {
        d7.a r8 = d7.a.f4017s;
        int r9 = this.f2393x;
        int r10 = 1;
        if (r9 == 0) goto L10;
        if (r9 == 1) goto L9;
        if (r9 != 2) goto L8;
        Set r11 = this.f2392w;
        Set r12 = this.f2391v;
        List r13 = this.f2390u;
        List r14 = this.f2389t;
        List r15 = this.f2388s;
        h1 r16 = this.f2394y;
        c6.w(r20);
        a2 r17 = this;
        Set r18 = r12;
        Set r19 = r11;
        h1 r21 = r16;
        List r22 = r13;
        List r23 = r14;
    L40:
        b2.o(r17.z);
        List r24 = r15;
        r10 = 1;
        Set r25 = r18;
    L11:
        b2.p(r17.z);
        b2 r110 = r17.z;
        r17.f2394y = r21;
        r17.f2388s = r24;
        r17.f2389t = r23;
        r17.f2390u = r22;
        r17.f2391v = r25;
        r17.f2392w = r19;
        r17.f2393x = r10;
        if (b2.n(r110, r17) != r8) goto L14;
        return r8;
    L14:
        List r111 = r24;
        List r112 = r23;
        List r113 = r22;
        Set r114 = r25;
        a2 r115 = r17;
        Set r116 = r19;
    L15:
        b2 r26 = r115.z;
        Object r27 = r26.f2404b;
        monitor-enter(r27);
        boolean r28 = false;
        if (((r26.f2409g.isEmpty() ? 1 : 0) ^ r10) == 0) goto L20;
    L23:
        boolean r29 = true;
    L24:
        if (r29 == true) goto L33;
        b2.r(r26);     // Catch: Throwable -> L31
        if (((r26.f2409g.isEmpty() ? 1 : 0) ^ r10) != 0) goto L33;
        if (r26.f2403a.d() == true) goto L33;
        r28 = true;
    L33:
        monitor-exit(r27);
        if (r28 == false) goto L36;
        r19 = r116;
        r17 = r115;
        r25 = r114;
        r24 = r111;
        r23 = r112;
        r22 = r113;
        goto L11
    L36:
        List r30 = r111;
        List r31 = r112;
        Set r32 = r114;
        Set r210 = r116;
        List r117 = r113;
        a2 r33 = r115;
        r18 = r114;
        u.m r34 = new u.m(r115.z, r30, r31, r32, r117, r210, 1);
        r33.f2394y = r21;
        r33.f2388s = r111;
        r33.f2389t = r112;
        r33.f2390u = r113;
        r33.f2391v = r18;
        r19 = r210;
        r33.f2392w = r19;
        r33.f2393x = 2;
        if (r21.G(r34, r33) != r8) goto L39;
        return r8;
    L39:
        r17 = r33;
        r15 = r111;
        r23 = r112;
        r22 = r113;
        goto L40
    L20:
        if (r26.f2403a.d() == true) goto L23;
        r29 = false;
    L31:
        th = move-exception;
        throw th;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        Set r35 = this.f2392w;
        Set r36 = this.f2391v;
        List r37 = this.f2390u;
        List r38 = this.f2389t;
        List r39 = this.f2388s;
        h1 r40 = this.f2394y;
        c6.w(r20);
        r115 = this;
        r116 = r35;
        r114 = r36;
        r113 = r37;
        r112 = r38;
        r111 = r39;
        r21 = r40;
        goto L15
    L10:
        c6.w(r20);
        r21 = this.f2394y;
        r24 = new ArrayList();
        r23 = new ArrayList();
        r22 = new ArrayList();
        r25 = new LinkedHashSet();
        r19 = new LinkedHashSet();
        r17 = this;
        goto L11
    }
}
