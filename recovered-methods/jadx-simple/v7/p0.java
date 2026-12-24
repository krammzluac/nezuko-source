package v7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s7.g1;
import s7.x0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends w7.b implements w, e, w7.q {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f9372x = null;
    private volatile Object _state;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f9373w;

    static {
        f9372x = AtomicReferenceFieldUpdater.newUpdater(p0.class, Object.class, "_state");
    }

    public p0(Object r8) {
        this._state = r8;
    }

    @Override // v7.v
    public final void a() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // v7.v
    public final boolean b(Object r8) {
        k(r8);
        return true;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00d1 -> B:29:0x0080). Please report as a decompilation issue!!! */
    @Override // v7.e
    public final Object c(f r19, c7.e r20) {
        if ((r20 instanceof o0) == false) goto L7;
        o0 r8 = (o0) r20;
        int r9 = r8.z;
        if ((r9 & Integer.MIN_VALUE) == 0) goto L7;
        r8.z = r9 - Integer.MIN_VALUE;
        p0 r10 = this;
    L8:
        Object r11 = r8.f9365x;
        d7.a r12 = d7.a.f4017s;
        int r13 = r8.z;
        if (r13 == 0) goto L26;
        if (r13 == 1) goto L23;
        if (r13 == 2) goto L20;
        if (r13 != 3) goto L19;
        Object r14 = r8.f9364w;
        x0 r15 = r8.f9363v;
        q0 r16 = r8.f9362u;
        f r17 = r8.f9361t;
        p0 r18 = r8.f9360s;
        c6.w(r11);     // Catch: Throwable -> L16
        Object r21 = r14;
    L28:
        d7.a r22 = r12;
    L29:
        Object r110 = f9372x.get(r18);     // Catch: Throwable -> L16
        if (r15 != null) goto L32;
    L36:
        if (r21 == null) goto L40;
        if (v4.d.c(r21, r110) == false) goto L40;
    L48:
        r16.getClass();     // Catch: Throwable -> L16
        androidx.emoji2.text.r r111 = c0.f9308b;     // Catch: Throwable -> L16
        Object r112 = q0.f9376a.getAndSet(r16, r111);     // Catch: Throwable -> L16
        v4.d.j(r112);     // Catch: Throwable -> L16
        if (r112 == c0.f9309c) goto L29;
        r8.f9360s = r18;     // Catch: Throwable -> L16
        r8.f9361t = r17;     // Catch: Throwable -> L16
        r8.f9362u = r16;     // Catch: Throwable -> L16
        r8.f9363v = r15;     // Catch: Throwable -> L16
        r8.f9364w = r21;     // Catch: Throwable -> L16
        r8.z = 3;     // Catch: Throwable -> L16
        s7.h r113 = new s7.h(1, v4.d.N(r8));     // Catch: Throwable -> L16
        r113.q();     // Catch: Throwable -> L16
    L52:
        AtomicReferenceFieldUpdater r114 = q0.f9376a;     // Catch: Throwable -> L16
        boolean r115 = r114.compareAndSet(r16, r111, r113);     // Catch: Throwable -> L16
        y6.l r23 = y6.l.f10897a;     // Catch: Throwable -> L16
        if (r115 == true) goto L58;
        if (r114.get(r16) == r111) goto L52;
        r113.resumeWith(r23);     // Catch: Throwable -> L16
    L58:
        Object r116 = r113.p();     // Catch: Throwable -> L16
        if (r116 != r12) goto L61;
        if (r23 != r22) goto L29;
        goto L29
    L61:
        if (r116 != r22) goto L29;
        return r22;
    L40:
        if (r110 != w7.c.f10453b) goto L42;
        Object r24 = null;
    L43:
        r8.f9360s = r18;     // Catch: Throwable -> L16
        r8.f9361t = r17;     // Catch: Throwable -> L16
        r8.f9362u = r16;     // Catch: Throwable -> L16
        r8.f9363v = r15;     // Catch: Throwable -> L16
        r8.f9364w = r110;     // Catch: Throwable -> L16
        r8.z = 2;     // Catch: Throwable -> L16
        if (r17.e(r24, r8) != r22) goto L46;
        return r22;
    L46:
        d7.a r25 = r22;
        Object r26 = r110;
    L47:
        Object r117 = r26;
        r22 = r25;
        r21 = r117;
        goto L48
    L42:
        r24 = r110;
        goto L43
    L32:
        if (r15.b() == true) goto L36;
        throw ((g1) r15).E();     // Catch: Throwable -> L16
    L19:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L20:
        r26 = r8.f9364w;
        r15 = r8.f9363v;
        r16 = r8.f9362u;
        r17 = r8.f9361t;
        r18 = r8.f9360s;
        c6.w(r11);     // Catch: Throwable -> L16
        r25 = r12;
        goto L47
    L23:
        r16 = r8.f9362u;
        f r27 = r8.f9361t;
        r18 = r8.f9360s;
        c6.w(r11);     // Catch: Throwable -> L16
    L27:
        r15 = (x0) r8.getContext().f(s7.v.f8670t);     // Catch: Throwable -> L16
        r17 = r27;
        r21 = null;
        goto L28
    L26:
        c6.w(r11);
        r27 = r19;
        r16 = (q0) f();
        r18 = r10;
    L16:
        th = move-exception;
        r18.i(r16);
        throw th;
    L7:
        r10 = this;
        r8 = new o0(r10, r20);
        goto L8
    }

    @Override // w7.q
    public final e d(c7.j r8, int r9, u7.a r10) {
        if (r9 < 0) goto L7;
        if (r9 >= 2) goto L7;
    L9:
        if (r10 != u7.a.f9017t) goto L12;
        return this;
    L12:
        return c0.d(this, r8, r9, r10);
    L7:
        if (r9 != (-2)) goto L12;
        goto L9
    }

    @Override // v7.f
    public final Object e(Object r8, c7.e r9) {
        k(r8);
        return y6.l.f10897a;
    }

    @Override // w7.b
    public final w7.d g() {
        return new q0();
    }

    @Override // v7.n0
    public final Object getValue() {
        androidx.emoji2.text.r r8 = w7.c.f10453b;
        Object r9 = f9372x.get(this);
        if (r9 != r8) goto L6;
        return null;
    L6:
        return r9;
    }

    @Override // w7.b
    public final w7.d[] h() {
        return new q0[2];
    }

    public final void k(Object r8) {
        if (r8 != null) goto L4;
        r8 = w7.c.f10453b;
    L4:
        l(null, r8);
    }

    public final boolean l(Object r11, Object r12) {
        monitor-enter(this);
        AtomicReferenceFieldUpdater r8 = f9372x;     // Catch: Throwable -> L9
        Object r9 = r8.get(this);     // Catch: Throwable -> L9
        if (r11 == null) goto L13;
        if (v4.d.c(r9, r11) == true) goto L13;
        monitor-exit(this);
        return false;
    L13:
        if (v4.d.c(r9, r12) == false) goto L16;
        monitor-exit(this);
        return true;
    L16:
        r8.set(this, r12);     // Catch: Throwable -> L9
        int r13 = this.f9373w;     // Catch: Throwable -> L9
        if ((r13 & 1) != 0) goto L61;
        int r14 = r13 + 1;     // Catch: Throwable -> L9
        this.f9373w = r14;     // Catch: Throwable -> L9
        w7.d[] r15 = this.f10448s;     // Catch: Throwable -> L9
        monitor-exit(this);
    L20:
        q0[] r16 = (q0[]) r15;
        if (r16 == null) goto L47;
        int r10 = r16.length;
        int r17 = 0;
    L23:
        if (r17 >= r10) goto L47;
        q0 r18 = r16[r17];
        if (r18 == null) goto L46;
    L26:
        AtomicReferenceFieldUpdater r19 = q0.f9376a;
        Object r20 = r19.get(r18);
        if (r20 == null) goto L46;
        androidx.emoji2.text.r r21 = c0.f9309c;
        if (r20 == r21) goto L46;
        androidx.emoji2.text.r r22 = c0.f9308b;
        if (r20 == r22) goto L35;
    L41:
        if (r19.compareAndSet(r18, r20, r22) == true) goto L42;
        if (r19.get(r18) == r20) goto L41;
    L42:
        ((s7.h) r20).resumeWith(y6.l.f10897a);
    L35:
        if (r19.compareAndSet(r18, r20, r21) == true) goto L46;
        if (r19.get(r18) == r20) goto L35;
    L46:
        r17 = r17 + 1;
    L47:
        monitor-enter(this);
        int r110 = this.f9373w;     // Catch: Throwable -> L53
        if (r110 == r14) goto L50;
        w7.d[] r111 = this.f10448s;     // Catch: Throwable -> L53
        monitor-exit(this);
        r15 = r111;
        r14 = r110;
        goto L20
    L50:
        this.f9373w = r14 + 1;     // Catch: Throwable -> L53
        monitor-exit(this);
        return true;
    L53:
        th = move-exception;
        throw th;
    L61:
        this.f9373w = r13 + 2;     // Catch: Throwable -> L9
        monitor-exit(this);
        return true;
    L9:
        th = move-exception;
        throw th;
    }
}
