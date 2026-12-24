package v7;

import java.util.Arrays;
import s7.g1;
import s7.x0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public class b0 extends w7.b implements v, e, w7.q {
    public long A;
    public long B;
    public int C;
    public int D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f9300w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f9301x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final u7.a f9302y;
    public Object[] z;

    public b0(int r8, int r9, u7.a r10) {
        this.f9300w = r8;
        this.f9301x = r9;
        this.f9302y = r10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4, types: [v7.f] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [w7.b] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [v7.b0] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [v7.f] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [w7.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [v7.d0] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [v7.d0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00b0 -> B:16:0x0034). Please report as a decompilation issue!!! */
    public static d7.a m(b0 r8, f r9, c7.e r10) {
        if ((r10 instanceof a0) == false) goto L7;
        a0 r11 = (a0) r10;
        int r12 = r11.f9296y;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r11.f9296y = r12 - Integer.MIN_VALUE;
    L8:
        Object r13 = r11.f9294w;
        d7.a r14 = d7.a.f4017s;
        int r15 = r11.f9296y;
        if (r15 != 0) goto L11;
        c6.w(r13);
        d0 r16 = (d0) r8.f();
        ?? r17 = r9;
        r9 = r16;
        b0 r18 = r8;
    L50:
        x0 r19 = (x0) r11.getContext().f(s7.v.f8670t);     // Catch: Throwable -> L46
        ?? r20 = r18;
        ?? r21 = r9;
        ?? r110 = r17;
    L31:
        ?? r22 = r20;
        x0 r23 = r19;
        ?? r24 = r110;
        r9 = r21;
    L32:
        Object r111 = r22.u(r9);     // Catch: Throwable -> L17
        if (r111 != c0.f9307a) goto L37;
        r11.f9290s = r22;     // Catch: Throwable -> L17
        r11.f9291t = r24;     // Catch: Throwable -> L17
        r11.f9292u = r9;     // Catch: Throwable -> L17
        r11.f9293v = r23;     // Catch: Throwable -> L17
        r11.f9296y = 2;     // Catch: Throwable -> L17
        if (r22.k(r9, r11) != r14) goto L32;
        return r14;
    L37:
        if (r23 != null) goto L39;
    L43:
        r11.f9290s = r22;     // Catch: Throwable -> L17
        r11.f9291t = r24;     // Catch: Throwable -> L17
        r11.f9292u = r9;     // Catch: Throwable -> L17
        r11.f9293v = r23;     // Catch: Throwable -> L17
        r11.f9296y = 3;     // Catch: Throwable -> L17
        Object r112 = r24.e(r111, r11);     // Catch: Throwable -> L17
        ?? r25 = r24;
        ?? r26 = r22;
        ?? r27 = r9;
        if (r112 == r14) goto L45;
    L16:
        r110 = r25;
        r19 = r23;
        r20 = r26;
        r21 = r27;
        goto L31
    L45:
        return r14;
    L39:
        if (r23.b() == true) goto L43;
        throw ((g1) r23).E();     // Catch: Throwable -> L17
    L46:
        th = move-exception;
        r22 = r18;
        th = th;
    L48:
        r22.i(r9);
        throw th;
    L11:
        if (r15 == 1) goto L24;
        if (r15 == 2) goto L21;
        if (r15 != 3) goto L20;
        r23 = r11.f9293v;
        d0 r28 = r11.f9292u;
        f r29 = r11.f9291t;
        b0 r30 = r11.f9290s;
        c6.w(r13);     // Catch: Throwable -> L17
        r25 = r29;
        r26 = r30;
        r27 = r28;
        goto L16
    L20:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L21:
        r23 = r11.f9293v;
        d0 r31 = r11.f9292u;
        f r32 = r11.f9291t;
        b0 r33 = r11.f9290s;
        c6.w(r13);     // Catch: Throwable -> L17
        r24 = r32;
        r22 = r33;
        r9 = r31;
        goto L32
    L24:
        r9 = r11.f9292u;
        f r34 = r11.f9291t;
        b0 r35 = r11.f9290s;
        c6.w(r13);     // Catch: Throwable -> L27
        r17 = r34;
        r18 = r35;
        r9 = r9;
    L27:
        th = th;
        r22 = r35;
    L17:
        th = th;
    L7:
        r11 = new a0(r8, r10);
        goto L8
    }

    @Override // v7.v
    public final void a() {
        monitor-enter(this);
        v(q() + ((long) this.C), this.B, q() + ((long) this.C), (q() + ((long) this.C)) + ((long) this.D));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // v7.v
    public final boolean b(Object r8) {
        c7.e[] r9 = w7.c.f10452a;
        monitor-enter(this);
        int r10 = 0;
        if (s(r8) == false) goto L10;
        r9 = p(r9);     // Catch: Throwable -> L8
        boolean r11 = true;
    L11:
        monitor-exit(this);
        int r12 = r9.length;
    L13:
        if (r10 >= r12) goto L18;
        c7.e r13 = r9[r10];
        if (r13 == null) goto L17;
        r13.resumeWith(y6.l.f10897a);
    L17:
        r10 = r10 + 1;
        goto L13
    L18:
        return r11;
    L10:
        r11 = false;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // v7.e
    public final Object c(f r8, c7.e r9) {
        return m(this, r8, r9);
    }

    @Override // w7.q
    public final e d(c7.j r8, int r9, u7.a r10) {
        return c0.d(this, r8, r9, r10);
    }

    @Override // v7.f
    public final Object e(Object r10, c7.e r11) {
        if (b(r10) == true) goto L39;
        s7.h r8 = new s7.h(1, v4.d.N(r11));
        r8.q();
        c7.e[] r12 = w7.c.f10452a;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L8:
        if (s(r10) == false) goto L12;
        r8.resumeWith(y6.l.f10897a);     // Catch: Throwable -> L10
        c7.e[] r13 = p(r12);     // Catch: Throwable -> L10
        z r14 = null;
    L16:
        monitor-exit(this);
        if (r14 == null) goto L19;
        r8.n(new s7.e(1, r14));
    L19:
        int r15 = r13.length;
        int r9 = 0;
    L20:
        if (r9 >= r15) goto L25;
        c7.e r16 = r13[r9];
        if (r16 == null) goto L24;
        r16.resumeWith(y6.l.f10897a);
    L24:
        r9 = r9 + 1;
        goto L20
    L25:
        Object r17 = r8.p();
        d7.a r18 = d7.a.f4017s;
        if (r17 == r18) goto L29;
        r17 = y6.l.f10897a;
    L29:
        if (r17 != r18) goto L32;
        return r17;
    L32:
        return y6.l.f10897a;
    L12:
        z r19 = new z(this, ((long) (this.C + this.D)) + q(), r10, r8);     // Catch: Throwable -> L10
        o(r19);     // Catch: Throwable -> L10
        this.D++;     // Catch: Throwable -> L10
        if (this.f9301x != 0) goto L15;
        r12 = p(r12);     // Catch: Throwable -> L10
    L15:
        r13 = r12;
        r14 = r19;
        goto L16
    L39:
        return y6.l.f10897a;
    }

    @Override // w7.b
    public final w7.d g() {
        d0 r8 = new d0();
        r8.f9313a = -1;
        return r8;
    }

    @Override // w7.b
    public final w7.d[] h() {
        return new d0[2];
    }

    public final Object k(d0 r8, a0 r9) {
        s7.h r10 = new s7.h(1, v4.d.N(r9));
        r10.q();
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (t(r8) >= 0) goto L7;
        r8.f9314b = r10;     // Catch: Throwable -> L14
    L8:
        monitor-exit(this);
        Object r11 = r10.p();
        if (r11 != d7.a.f4017s) goto L13;
        return r11;
    L13:
        return y6.l.f10897a;
    L7:
        r10.resumeWith(y6.l.f10897a);     // Catch: Throwable -> L14
        goto L8
    }

    public final void l() {
        if (this.f9301x == 0) goto L5;
    L7:
        Object[] r8 = this.z;
        v4.d.j(r8);
    L9:
        if (this.D <= 0) goto L13;
        long r9 = q();
        int r10 = this.C;
        int r11 = this.D;
        if (r8[(r8.length - 1) & ((int) ((r9 + ((long) (r10 + r11))) - 1))] != c0.f9307a) goto L16;
        this.D = r11 - 1;
        c0.c(r8, q() + ((long) (this.C + this.D)), null);
        goto L9
    L16:
        return;
    L13:
        return;
    L5:
        if (this.D > 1) goto L7;
    }

    public final void n() {
        Object[] r8 = this.z;
        v4.d.j(r8);
        c0.c(r8, q(), null);
        this.C--;
        long r9 = q() + 1;
        if (this.A >= r9) goto L6;
        this.A = r9;
    L6:
        if (this.B < r9) goto L8;
        return;
    L8:
        if (this.f10449t == 0) goto L21;
        w7.d[] r10 = this.f10448s;
        if (r10 == null) goto L21;
        int r11 = r10.length;
        int r12 = 0;
    L12:
        if (r12 >= r11) goto L21;
        w7.d r13 = r10[r12];
        if (r13 == null) goto L20;
        d0 r14 = (d0) r13;
        long r15 = r14.f9313a;
        if (r15 < 0) goto L20;
        if (r15 >= r9) goto L20;
        r14.f9313a = r9;
    L20:
        r12 = r12 + 1;
    L21:
        this.B = r9;
    }

    public final void o(Object r8) {
        int r9 = this.C + this.D;
        Object[] r10 = this.z;
        if (r10 != null) goto L6;
        r10 = r(0, 2, null);
    L8:
        c0.c(r10, q() + ((long) r9), r8);
        return;
    L6:
        if (r9 < r10.length) goto L8;
        r10 = r(r9, r10.length * 2, r10);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [c7.e[]] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final c7.e[] p(c7.e[] r12) {
        int r8 = r12.length;
        if (this.f10449t == 0) goto L21;
        w7.d[] r9 = this.f10448s;
        if (r9 == null) goto L21;
        int r10 = r9.length;
        int r11 = 0;
        r12 = r12;
    L7:
        if (r11 >= r10) goto L21;
        w7.d r13 = r9[r11];
        if (r13 == null) goto L19;
        d0 r14 = (d0) r13;
        s7.h r15 = r14.f9314b;
        if (r15 == null) goto L19;
        if (t(r14) < 0) goto L19;
        int r16 = r12.length;
        r12 = r12;
        if (r8 < r16) goto L18;
        Object[] r17 = Arrays.copyOf(r12, Math.max(2, r12.length * 2));
        v4.d.l(r17, "copyOf(this, newSize)");
        r12 = r17;
    L18:
        ((c7.e[]) r12)[r8] = r15;
        r14.f9314b = null;
        r8 = r8 + 1;
    L19:
        r11 = r11 + 1;
        r12 = r12;
    L21:
        return (c7.e[]) r12;
    }

    public final long q() {
        return Math.min(this.B, this.A);
    }

    public final Object[] r(int r8, int r9, Object[] r10) {
        if (r9 <= 0) goto L11;
        Object[] r11 = new Object[r9];
        this.z = r11;
        if (r10 != null) goto L6;
        return r11;
    L6:
        long r12 = q();
        int r13 = 0;
    L7:
        if (r13 >= r8) goto L9;
        long r14 = ((long) r13) + r12;
        c0.c(r11, r14, r10[((int) r14) & (r10.length - 1)]);
        r13 = r13 + 1;
        goto L7
    L9:
        return r11;
    L11:
        throw new IllegalStateException("Buffer size overflow".toString());
    }

    public final boolean s(Object r13) {
        int r8 = this.f10449t;
        int r9 = this.f9300w;
        if (r8 != 0) goto L11;
        if (r9 == 0) goto L10;
        o(r13);
        int r10 = this.C + 1;
        this.C = r10;
        if (r10 <= r9) goto L9;
        n();
    L9:
        this.B = q() + ((long) this.C);
    L10:
        return true;
    L11:
        int r11 = this.C;
        int r12 = this.f9301x;
        if (r11 >= r12) goto L14;
    L23:
        o(r13);
        int r14 = this.C + 1;
        this.C = r14;
        if (r14 <= r12) goto L26;
        n();
    L26:
        long r15 = q() + ((long) this.C);
        long r16 = this.A;
        if (((int) (r15 - r16)) <= r9) goto L29;
        v(r16 + 1, this.B, q() + ((long) this.C), (q() + ((long) this.C)) + ((long) this.D));
    L29:
        return true;
    L14:
        if (this.B > this.A) goto L23;
        int r17 = ordinal();
        if (r17 != 0) goto L18;
        return false;
    L18:
        if (r17 != 2) goto L23;
        return true;
    }

    public final long t(d0 r8) {
        long r9 = r8.f9313a;
        if (r9 >= (q() + ((long) this.C))) goto L6;
        return r9;
    L6:
        if (this.f9301x <= 0) goto L9;
        return -1;
    L9:
        if (r9 <= q()) goto L12;
        return -1;
    L12:
        if (this.D != 0) goto L14;
        return -1;
    L14:
        return r9;
    }

    public final Object u(d0 r9) {
        c7.e[] r8 = w7.c.f10452a;
        monitor-enter(this);
        long r10 = t(r9);     // Catch: Throwable -> L20
        if (r10 >= 0) goto L7;
        Object r11 = c0.f9307a;     // Catch: Throwable -> L20
    L12:
        monitor-exit(this);
        int r12 = r8.length;
        int r13 = 0;
    L14:
        if (r13 >= r12) goto L19;
        c7.e r14 = r8[r13];
        if (r14 == null) goto L18;
        r14.resumeWith(y6.l.f10897a);
    L18:
        r13 = r13 + 1;
        goto L14
    L19:
        return r11;
    L7:
        long r15 = r9.f9313a;     // Catch: Throwable -> L20
        Object[] r16 = this.z;     // Catch: Throwable -> L20
        v4.d.j(r16);     // Catch: Throwable -> L20
        Object r17 = r16[((int) r10) & (r16.length - 1)];     // Catch: Throwable -> L20
        if ((r17 instanceof z) == false) goto L10;
        r17 = ((z) r17).f9396u;     // Catch: Throwable -> L20
    L10:
        r9.f9313a = r10 + 1;     // Catch: Throwable -> L20
        Object r18 = r17;
        r8 = w(r15);     // Catch: Throwable -> L20
        r11 = r18;
    L20:
        th = move-exception;
        throw th;
    }

    public final void v(long r8, long r9, long r11, long r13) {
        long r10 = Math.min(r9, r8);
        long r12 = q();
    L4:
        if (r12 >= r10) goto L6;
        Object[] r14 = this.z;
        v4.d.j(r14);
        c0.c(r14, r12, null);
        r12 = r12 + 1;
        goto L4
    L6:
        this.A = r8;
        this.B = r9;
        this.C = (int) (r11 - r10);
        this.D = (int) (r13 - r11);
    }

    public final c7.e[] w(long r24) {
        long r8 = this.B;
        c7.e[] r9 = w7.c.f10452a;
        if (r24 <= r8) goto L5;
        return r9;
    L5:
        long r10 = q();
        long r11 = ((long) this.C) + r10;
        int r12 = this.f9301x;
        if (r12 != 0) goto L11;
        if (this.D <= 0) goto L11;
        r11 = r11 + 1;
    L11:
        if (this.f10449t == 0) goto L25;
        w7.d[] r13 = this.f10448s;
        if (r13 == null) goto L25;
        int r14 = r13.length;
        int r15 = 0;
    L15:
        if (r15 >= r14) goto L25;
        w7.d r16 = r13[r15];
        if (r16 == null) goto L23;
        long r17 = ((d0) r16).f9313a;
        if (r17 < 0) goto L23;
        if (r17 >= r11) goto L23;
        r11 = r17;
    L23:
        r15 = r15 + 1;
    L25:
        if (r11 > this.B) goto L27;
        return r9;
    L27:
        long r18 = q() + ((long) this.C);
        if (this.f10449t <= 0) goto L30;
        int r19 = Math.min(this.D, r12 - ((int) (r18 - r11)));
    L31:
        long r110 = ((long) this.D) + r18;
        androidx.emoji2.text.r r111 = c0.f9307a;
        if (r19 <= 0) goto L45;
        c7.e[] r20 = new c7.e[r19];
        Object[] r112 = this.z;
        v4.d.j(r112);
        long r21 = r18;
        int r113 = 0;
    L35:
        if (r18 >= r110) goto L44;
        long r114 = r11;
        Object r22 = r112[((int) r18) & (r112.length - 1)];
        if (r22 == r111) goto L42;
        v4.d.k(r22, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
        z r23 = (z) r22;
        int r25 = r113 + 1;
        long r26 = r110;
        r20[r113] = r23.f9397v;
        c0.c(r112, r18, r111);
        c0.c(r112, r21, r23.f9396u);
        long r115 = 1;
        r21 = r21 + 1;
        if (r25 >= r19) goto L41;
        r113 = r25;
    L43:
        r18 = r18 + r115;
        r11 = r114;
        r110 = r26;
    L41:
        c7.e[] r116 = r20;
        r18 = r21;
    L46:
        int r27 = (int) (r18 - r10);
        if (this.f10449t != 0) goto L49;
        long r28 = r18;
    L50:
        long r29 = Math.max(this.A, r18 - ((long) Math.min(this.f9300w, r27)));
        if (r12 == 0) goto L53;
    L57:
        v(r29, r28, r18, r26);
        l();
        if (r116.length != 0) goto L60;
        boolean r30 = true;
    L62:
        if ((!r30) == true) goto L64;
        return r116;
    L64:
        return p(r116);
    L60:
        r30 = false;
        goto L62
    L53:
        if (r29 >= r26) goto L57;
        Object[] r31 = this.z;
        v4.d.j(r31);
        if (v4.d.c(r31[((int) r29) & (r31.length - 1)], r111) == false) goto L57;
        r18 = r18 + 1;
        r29 = r29 + 1;
        goto L57
    L49:
        r28 = r114;
        goto L50
    L42:
        r26 = r110;
        r115 = 1;
        goto L43
    L44:
        r114 = r11;
        r26 = r110;
        goto L41
    L45:
        r114 = r11;
        r26 = r110;
        r116 = r9;
        goto L46
    L30:
        r19 = this.D;
        goto L31
    }
}
