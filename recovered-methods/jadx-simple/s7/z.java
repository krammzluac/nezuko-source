package s7;

import androidx.compose.ui.platform.h2;
import c0.t2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.logging.Logger;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8678a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8679b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8680c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8681d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8682e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8683f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8684g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8685h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k0 f8686i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k0 f8687j = null;

    static {
        int r8 = 1;
        f8678a = new androidx.emoji2.text.r(r8, "RESUME_TOKEN");
        int r9 = 1;
        f8679b = new androidx.emoji2.text.r(r9, "REMOVED_TASK");
        f8680c = new androidx.emoji2.text.r(r9, "CLOSED_EMPTY");
        int r10 = 1;
        f8681d = new androidx.emoji2.text.r(r10, "COMPLETING_ALREADY");
        f8682e = new androidx.emoji2.text.r(r10, "COMPLETING_WAITING_CHILDREN");
        f8683f = new androidx.emoji2.text.r(r10, "COMPLETING_RETRY");
        f8684g = new androidx.emoji2.text.r(r10, "TOO_LATE_TO_CANCEL");
        f8685h = new androidx.emoji2.text.r(r10, "SEALED");
        f8686i = new k0(false);
        f8687j = new k0(true);
    }

    public static final e0 A(c7.j r8) {
        c7.h r9 = r8.f(c7.f.f2742s);
        if ((r9 instanceof e0) == false) goto L5;
        e0 r10 = (e0) r9;
    L6:
        if (r10 == null) goto L8;
        return r10;
    L8:
        return b0.f8601a;
    L5:
        r10 = null;
        goto L6
    }

    public static final String B(Object r8) {
        return Integer.toHexString(System.identityHashCode(r8));
    }

    public static final x0 C(c7.j r8) {
        x0 r9 = (x0) r8.f(v.f8670t);
        if (r9 == null) goto L6;
        return r9;
    L6:
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + r8).toString());
    }

    public static final void D(c7.j r8, Throwable r9) {
        w r10 = (w) r8.f(v.f8669s);     // Catch: Throwable -> L6
        if (r10 == null) goto L8;
        r10.e(r8, r9);     // Catch: Throwable -> L6
        return;
    L8:
        E(r8, r9);
        return;
    L6:
        th = move-exception;
        if (r9 == th) goto L13;
        RuntimeException r11 = new RuntimeException("Exception while trying to handle coroutine exception", th);
        i8.d.b(r11, r9);
        r9 = r11;
    L13:
        E(r8, r9);
    }

    public static final void E(c7.j r8, Throwable r9) {
        Iterator r10 = x7.f.f10647a.iterator();
    L4:
        if (r10.hasNext() == true) goto L17;
        i8.d.b(r9, new x7.g(r8));     // Catch: Throwable -> L16
    L14:
        Thread r11 = Thread.currentThread();
        r11.getUncaughtExceptionHandler().uncaughtException(r11, r9);
        return;
    L17:
        ((w) r10.next()).e(r8, r9);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        if (r9 != th) goto L11;
        Throwable r12 = r9;
    L12:
        Thread r13 = Thread.currentThread();
        r13.getUncaughtExceptionHandler().uncaughtException(r13, r12);
        goto L4
    L11:
        r12 = new RuntimeException("Exception while trying to handle coroutine exception", th);
        i8.d.b(r12, r9);
        goto L12
    }

    public static final boolean F(c7.j r8) {
        x0 r9 = (x0) r8.f(v.f8670t);
        if (r9 != null) goto L7;
        return true;
    L7:
        return r9.b();
    }

    public static final n0.o G(n0.o r8, float r9) {
        v4.d.m(r8, "$this$padding");
        return r8.c(new u.e0(r9, r9, r9, r9));
    }

    public static final n0.o H(n0.o r8, float r9, float r10) {
        v4.d.m(r8, "$this$padding");
        return r8.c(new u.e0(r9, r10, r9, r10));
    }

    public static final int I(m8.r r8, int r9) {
        v4.d.m(r8, "$this$segment");
        int r10 = r9 + 1;
        int r11 = r8.f6596w.length;
        int[] r12 = r8.f6597x;
        v4.d.m(r12, "$this$binarySearch");
        int r13 = r11 - 1;
        int r14 = 0;
    L3:
        if (r14 > r13) goto L9;
        int r15 = (r14 + r13) >>> 1;
        int r16 = r12[r15];
        if (r16 < r10) goto L6;
        if (r16 <= r10) goto L10;
        r13 = r15 - 1;
    L10:
        if (r15 < 0) goto L13;
        return r15;
    L13:
        return ~r15;
    L6:
        r14 = r15 + 1;
        goto L3
    L9:
        r15 = (-r14) - 1;
        goto L10
    }

    public static final long J(float r8, long r9) {
        return c(Math.max(0.0f, r0.a.b(r9) - r8), Math.max(0.0f, r0.a.c(r9) - r8));
    }

    public static final Object K(x7.u r8, x7.u r9, i7.e r10) {
        j7.v.e(2, r10);     // Catch: Throwable -> L5
        Object r11 = r10.invoke(r9, r8);     // Catch: Throwable -> L5
    L7:
        d7.a r12 = d7.a.f4017s;
        if (r11 == r12) goto L21;
        Object r13 = r8.T(r11);
        if (r13 != f8682e) goto L14;
        return r12;
    L14:
        if ((r13 instanceof p) == true) goto L18;
        return M(r13);
    L18:
        throw ((p) r13).f8648a;
    L21:
        return r12;
    L5:
        th = move-exception;
        r11 = new p(th, false);
        goto L7
    }

    public static final String L(c7.e r8) {
        if ((r8 instanceof x7.h) == false) goto L16;
        return r8.toString();
    L16:
        Object r9 = r8 + '@' + B(r8);     // Catch: Throwable -> L8
    L11:
        if (y6.g.a(r9) == null) goto L15;
        r9 = r8.getClass().getName() + '@' + B(r8);
    L15:
        return (String) r9;
    L8:
        th = move-exception;
        r9 = c6.i(th);
        goto L11
    }

    public static final Object M(Object r8) {
        if ((r8 instanceof v0) == false) goto L5;
        v0 r9 = (v0) r8;
    L6:
        if (r9 == null) goto L12;
        u0 r10 = r9.f8671a;
        if (r10 != null) goto L11;
        return r8;
    L11:
        return r10;
    L12:
        return r8;
    L5:
        r9 = null;
        goto L6
    }

    public static final o.m N(o.l r8) {
        if (r8 != null) goto L4;
        IllegalArgumentException r9 = new IllegalArgumentException(v4.d.A("receiver$0"));
        v4.d.i0(v4.d.class.getName(), r9);
        throw r9;
    L4:
        return new o.m(0, r8);
    }

    public static final void a(String r25, n0.o r26, k1.z r27, i7.c r28, int r29, boolean r30, int r31, int r32, c0.m r33, int r34, int r35) {
        v4.d.m(r25, "text");
        c0.d0 r8 = (c0.d0) r33;
        r8.V(1542716361);
        if ((r35 & 1) == 0) goto L6;
        int r9 = r34 | 6;
    L13:
        int r10 = r35 & 2;
        if (r10 == 0) goto L18;
        r9 = r9 | 48;
    L24:
        int r11 = r35 & 4;
        if (r11 == 0) goto L29;
        r9 = r9 | 384;
    L35:
        int r12 = r35 & 8;
        if (r12 == 0) goto L40;
        r9 = r9 | 3072;
    L38:
        i7.c r13 = r28;
    L46:
        int r14 = r35 & 16;
        if (r14 == 0) goto L51;
        r9 = r9 | 24576;
    L49:
        int r15 = r29;
    L57:
        int r16 = r35 & 32;
        if (r16 == 0) goto L62;
        r9 = r9 | 196608;
    L60:
        boolean r17 = r30;
    L68:
        int r18 = r35 & 64;
        if (r18 == 0) goto L72;
        r9 = r9 | 1572864;
    L78:
        int r19 = r35 & 128;
        if (r19 == 0) goto L82;
        r9 = r9 | 12582912;
    L89:
        if ((r9 & 23967451) == 4793490) goto L91;
    L94:
        n0.l r20 = n0.l.f6638s;
        if (r10 == 0) goto L97;
        n0.o r21 = r20;
    L98:
        if (r11 == 0) goto L100;
        k1.z r22 = k1.z.f5892d;
    L101:
        if (r12 == 0) goto L103;
        i7.c r23 = x.a.f10500s;
    L104:
        if (r14 == 0) goto L106;
        r15 = 1;
    L106:
        if (r16 == 0) goto L108;
        r17 = true;
    L108:
        if (r18 == 0) goto L110;
        int r110 = Integer.MAX_VALUE;
    L111:
        if (r19 == 0) goto L113;
        int r24 = 1;
    L114:
        q4.a.J0(r24, r110);
        a2.a.v(r8.k(y.b.f10689a));
        t2 r111 = androidx.compose.ui.platform.f1.f973e;
        w1.b r112 = (w1.b) r8.k(r111);
        p1.d r36 = (p1.d) r8.k(androidx.compose.ui.platform.f1.f976h);
        r8.U(959238681);
        r8.q(false);
        r8.U(-492369756);
        Object r37 = r8.A();
        if (r37 != c0.l.f2533s) goto L119;
        r37 = new x.i(new x.l(new x.j(new k1.c(r25), r22, r110, r24, r17, r15, r112, r36)));
        r8.e0(r37);
    L119:
        r8.q(false);
        x.i r38 = (x.i) r37;
        x.l r39 = r38.f10521a;
        if (r8.L == true) goto L142;
        x.j r113 = r39.f10539b;
        v4.d.m(r113, "current");
        v4.d.m(r22, "style");
        v4.d.m(r112, "density");
        v4.d.m(r36, "fontFamilyResolver");
        if (v4.d.c(r113.f10526a.f5765s, r25) == true) goto L124;
    L137:
        r113 = new x.j(new k1.c(r25), r22, r110, r24, r17, r15, r112, r36);
    L139:
        if (r39.f10539b == r113) goto L142;
        y6.l r40 = y6.l.f10897a;
        r39.f10542e.a(r40);
        r39.f10539b = r113;
        r38.f10524d = q4.a.v0(r20, false, new r.p(r113.f10526a, 8, r38));
        goto L142
    L124:
        if (v4.d.c(r113.f10527b, r22) == false) goto L137;
        if (r113.f10530e != r17) goto L137;
        if (s4.h.y(r113.f10531f, r15) == false) goto L137;
        if (r113.f10528c != r110) goto L137;
        if (r113.f10529d != r24) goto L137;
        if (v4.d.c(r113.f10532g, r112) == false) goto L137;
        if (r113.f10533h == r36) goto L139;
    L142:
        r39.getClass();
        v4.d.m(r23, "<set-?>");
        r39.f10538a = r23;
        r38.f10525e = r20;
        r8.U(959240076);
        r8.q(false);
        x.j r41 = r39.f10539b;
        k1.z r42 = r41.f10527b;
        n0.o r114 = r38.f10523c;
        v4.d.m(r114, "<this>");
        v4.d.m(r42, "textStyle");
        n0.o r43 = r21.c(j7.h.m(r114, androidx.compose.ui.platform.t.M, new x.f(r41.f10529d, Integer.MAX_VALUE, r42)).c(r38.f10524d).c(r38.f10525e));
        r8.U(544976794);
        w1.b r44 = (w1.b) r8.k(r111);
        w1.i r45 = (w1.i) r8.k(androidx.compose.ui.platform.f1.f979k);
        h2 r115 = (h2) r8.k(androidx.compose.ui.platform.f1.f984p);
        n0.o r46 = j7.h.r(r8, r43);
        g1.m.f4551k.getClass();
        g1.k r116 = g1.l.f4535b;
        r8.U(1405779621);
        if ((r8.f2429a instanceof c0.e) == false) goto L154;
        r8.W();
        if (r8.L == false) goto L147;
        r8.l(new x.c(r116));
    L148:
        g1.j r117 = g1.l.f4538e;
        c0.e0.G(r8, r38.f10522b, r117);
        c0.e0.G(r8, r44, g1.l.f4537d);
        c0.e0.G(r8, r45, g1.l.f4539f);
        c0.e0.G(r8, r115, g1.l.f4540g);
        c0.e0.G(r8, r46, g1.l.f4536c);
        r8.q(true);
        r8.q(false);
        r8.q(false);
        n0.o r47 = r21;
        int r48 = r24;
        k1.z r49 = r22;
        i7.c r50 = r23;
        int r51 = r110;
        int r52 = r15;
        boolean r53 = r17;
    L149:
        c0.u1 r118 = r8.s();
        if (r118 == null) goto L156;
        r118.f2632d = new x.b(r25, r47, r49, r50, r52, r53, r51, r48, r34, r35);
        return;
    L156:
        return;
    L147:
        r8.g0();
        goto L148
    L154:
        c0.e0.w();
        throw null;
    L113:
        r24 = r32;
        goto L114
    L110:
        r110 = r31;
        goto L111
    L103:
        r23 = r13;
        goto L104
    L100:
        r22 = r27;
        goto L101
    L97:
        r21 = r26;
        goto L98
    L91:
        if (r8.x() == false) goto L94;
        r8.P();
        r47 = r26;
        r49 = r27;
        r51 = r31;
        r50 = r13;
        r52 = r15;
        r53 = r17;
        r48 = r32;
        goto L149
    L82:
        if ((r34 & 29360128) != 0) goto L89;
        if (r8.c(r32) == false) goto L86;
        int r119 = 8388608;
    L87:
        r9 = r9 | r119;
        goto L89
    L86:
        r119 = 4194304;
        goto L87
    L72:
        if ((r34 & 3670016) != 0) goto L78;
        if (r8.c(r31) == false) goto L76;
        int r120 = 1048576;
    L77:
        r9 = r9 | r120;
        goto L78
    L76:
        r120 = 524288;
        goto L77
    L62:
        if ((458752 & r34) != 0) goto L60;
        r17 = r30;
        if (r8.f(r17) == false) goto L66;
        int r121 = 131072;
    L67:
        r9 = r9 | r121;
        goto L68
    L66:
        r121 = 65536;
        goto L67
    L51:
        if ((57344 & r34) != 0) goto L49;
        r15 = r29;
        if (r8.c(r15) == false) goto L55;
        int r122 = 16384;
    L56:
        r9 = r9 | r122;
        goto L57
    L55:
        r122 = 8192;
        goto L56
    L40:
        if ((r34 & 7168) != 0) goto L38;
        r13 = r28;
        if (r8.g(r13) == false) goto L44;
        int r123 = 2048;
    L45:
        r9 = r9 | r123;
        goto L46
    L44:
        r123 = 1024;
        goto L45
    L29:
        if ((r34 & 896) != 0) goto L35;
        if (r8.e(r27) == false) goto L33;
        int r54 = 256;
    L34:
        r9 = r9 | r54;
        goto L35
    L33:
        r54 = 128;
        goto L34
    L18:
        if ((r34 & 112) != 0) goto L24;
        if (r8.e(r26) == false) goto L22;
        int r55 = 32;
    L23:
        r9 = r9 | r55;
        goto L24
    L22:
        r55 = 16;
        goto L23
    L6:
        if ((r34 & 14) == 0) goto L8;
        r9 = r34;
        goto L13
    L8:
        if (r8.e(r25) == false) goto L10;
        int r56 = 4;
    L11:
        r9 = r56 | r34;
        goto L13
    L10:
        r56 = 2;
        goto L11
    }

    public static u7.c b(int r8, u7.a r9, int r10) {
        if ((r10 & 1) == 0) goto L5;
        r8 = 0;
    L5:
        int r11 = r10 & 2;
        u7.a r12 = u7.a.f9016s;
        if (r11 == 0) goto L9;
        r9 = r12;
    L9:
        if (r8 != (-2)) goto L11;
        if (r9 != r12) goto L29;
        u7.g.f9051q.getClass();
        u7.c r13 = new u7.c(null, u7.f.f9050b);
    L33:
        return r13;
    L29:
        r13 = new u7.m(1, r9, null);
        goto L33
    L11:
        if (r8 == (-1)) goto L23;
        if (r8 != 0) goto L14;
        if (r9 != r12) goto L22;
        r13 = new u7.c(null, 0);
        goto L33
    L22:
        r13 = new u7.m(1, r9, null);
        goto L33
    L14:
        if (r8 == Integer.MAX_VALUE) goto L32;
        if (r9 != r12) goto L31;
        return new u7.c(null, r8);
    L31:
        return new u7.m(r8, r9, null);
    L32:
        return new u7.c(null, Integer.MAX_VALUE);
    L23:
        if (r9 != r12) goto L26;
        return new u7.m(1, u7.a.f9017t, null);
    L26:
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
    }

    public static final long c(float r8, float r9) {
        long r10 = Float.floatToIntBits(r8);
        long r11 = (((long) Float.floatToIntBits(r9)) & 4294967295L) | (r10 << 32);
        int r12 = r0.a.f7778b;
        return r11;
    }

    public static final void d(n0.o r10, float r11, long r12, c0.m r14, int r15, int r16) {
        c0.d0 r8 = (c0.d0) r14;
        r8.V(1562471785);
        int r9 = r16 & 1;
        if (r9 == 0) goto L6;
        int r13 = r15 | 6;
    L13:
        int r17 = r16 & 2;
        if (r17 == 0) goto L18;
        r13 = r13 | 48;
    L25:
        if ((r15 & 896) == 0) goto L27;
        long r18 = r12;
    L36:
        if ((r13 & 731) == 146) goto L38;
    L42:
        r8.R();
        if ((r15 & 1) != 0) goto L45;
    L48:
        if (r9 == 0) goto L50;
        n0.o r19 = n0.l.f6638s;
    L51:
        if (r17 == 0) goto L53;
        float r20 = androidx.compose.material3.h.f778a;
    L55:
        if ((r16 & 4) == 0) goto L57;
        float r21 = androidx.compose.material3.h.f778a;
        r8.U(77461041);
        float r22 = b0.c.f2032a;
        long r23 = androidx.compose.material3.e.c(19, r8);
        r8.q(false);
        r18 = r23;
    L57:
        r8.r();
        r8.U(1232935509);
        if (w1.d.a(r20, 0.0f) == false) goto L60;
        float r24 = 1.0f / ((w1.b) r8.k(androidx.compose.ui.platform.f1.f973e)).getDensity();
    L61:
        r8.q(false);
        u.o.a(j7.h.l(u.k0.c(u.k0.b(r19, 1.0f), r24), r18, s0.z.f8414a), r8, 0);
    L41:
        long r25 = r18;
        c0.u1 r26 = r8.s();
        if (r26 == null) goto L67;
        r26.f2632d = new androidx.compose.material3.i(r19, r20, r25, r15, r16);
        return;
    L67:
        return;
    L60:
        r24 = r20;
        goto L61
    L53:
        r20 = r11;
        goto L55
    L50:
        r19 = r10;
        goto L51
    L45:
        if (r8.w() == true) goto L48;
        r8.P();
        r19 = r10;
        r20 = r11;
        goto L57
    L38:
        if (r8.x() == false) goto L42;
        r8.P();
        r19 = r10;
        r20 = r11;
        goto L41
    L27:
        if ((r16 & 4) != 0) goto L31;
        r18 = r12;
        if (r8.d(r12) == false) goto L32;
        int r27 = 256;
    L33:
        r13 = r13 | r27;
    L32:
        r27 = 128;
        goto L33
    L31:
        r18 = r12;
        goto L32
    L18:
        if ((r15 & 112) != 0) goto L25;
        if (r8.b(r11) == false) goto L22;
        int r28 = 32;
    L23:
        r13 = r13 | r28;
        goto L25
    L22:
        r28 = 16;
        goto L23
    L6:
        if ((r15 & 14) == 0) goto L8;
        r13 = r15;
        goto L13
    L8:
        if (r8.e(r10) == false) goto L10;
        int r29 = 4;
    L11:
        r13 = r29 | r15;
        goto L13
    L10:
        r29 = 2;
        goto L11
    }

    public static final void e(String r19, float r20, float r21, float r22, float r23, float r24, float r25, float r26, List r27, i7.e r28, c0.m r29, int r30, int r31) {
        v4.d.m(r28, "content");
        c0.d0 r8 = (c0.d0) r29;
        r8.V(-213417674);
        int r9 = r31 & 1;
        if (r9 == 0) goto L6;
        int r10 = r30 | 6;
    L13:
        int r11 = r31 & 2;
        if (r11 == 0) goto L18;
        r10 = r10 | 48;
    L24:
        int r12 = r31 & 4;
        if (r12 == 0) goto L29;
        r10 = r10 | 384;
    L35:
        int r13 = r31 & 8;
        if (r13 == 0) goto L40;
        r10 = r10 | 3072;
    L38:
        float r14 = r22;
    L46:
        int r15 = r31 & 16;
        if (r15 == 0) goto L51;
        r10 = r10 | 24576;
    L49:
        float r16 = r23;
    L57:
        int r17 = r31 & 32;
        if (r17 == 0) goto L61;
        r10 = r10 | 196608;
    L67:
        int r18 = r31 & 64;
        if (r18 == 0) goto L71;
        r10 = r10 | 1572864;
    L77:
        int r32 = r31 & 128;
        if (r32 == 0) goto L81;
        r10 = r10 | 12582912;
    L87:
        int r33 = r31 & 256;
        if (r33 == 0) goto L91;
        r10 = r10 | 33554432;
    L91:
        if ((r31 & 512) == 0) goto L96;
        int r34 = 805306368;
    L93:
        r10 = r10 | r34;
    L101:
        if (r33 == 256) goto L103;
    L108:
        r8.R();
        if ((r30 & 1) != 0) goto L111;
    L118:
        if (r9 == 0) goto L120;
        String r35 = "";
    L121:
        float r36 = 0.0f;
        if (r11 == 0) goto L124;
        float r37 = 0.0f;
    L125:
        if (r12 == 0) goto L127;
        float r38 = 0.0f;
    L128:
        if (r13 == 0) goto L130;
        r14 = 0.0f;
    L130:
        float r39 = 1.0f;
        if (r15 == 0) goto L133;
        r16 = 1.0f;
    L133:
        if (r17 != 0) goto L136;
        r39 = r24;
    L136:
        if (r18 == 0) goto L138;
        float r110 = 0.0f;
    L139:
        if (r32 != 0) goto L142;
        r36 = r26;
    L142:
        if (r33 != 0) goto L143;
    L117:
        List r40 = r27;
    L144:
        r8.r();
        w0.y r41 = w0.y.f9587s;
        r8.U(-548224868);
        if ((r8.f2429a instanceof w0.w) == false) goto L156;
        r8.Q(125, 1, null, null);
        r8.f2445q = true;
        if (r8.L == false) goto L149;
        r8.l(r41);
    L150:
        c0.e0.G(r8, r35, w0.z.f9595s);
        c0.e0.G(r8, Float.valueOf(r37), w0.a0.f9409s);
        c0.e0.G(r8, Float.valueOf(r38), w0.b0.f9433s);
        c0.e0.G(r8, Float.valueOf(r14), w0.c0.f9445s);
        c0.e0.G(r8, Float.valueOf(r16), w0.d0.f9457s);
        c0.e0.G(r8, Float.valueOf(r39), w0.e0.f9473s);
        c0.e0.G(r8, Float.valueOf(r110), w0.f0.f9484s);
        c0.e0.G(r8, Float.valueOf(r36), w0.g0.f9510s);
        c0.e0.G(r8, r40, w0.h0.f9514s);
        r28.invoke(r8, Integer.valueOf((r10 >> 27) & 14));
        r8.q(true);
        r8.q(false);
        float r42 = r38;
        float r43 = r36;
        float r44 = r39;
        float r45 = r110;
        float r46 = r16;
        List r47 = r40;
        float r48 = r37;
        float r49 = r14;
    L151:
        c0.u1 r111 = r8.s();
        if (r111 == null) goto L158;
        r111.f2632d = new w0.i0(r35, r48, r42, r49, r46, r44, r45, r43, r47, r28, r30, r31);
        return;
    L158:
        return;
    L149:
        r8.g0();
        goto L150
    L156:
        c0.e0.w();
        throw null;
    L143:
        int r50 = w0.b1.f9434a;
        r40 = z6.q.f11103s;
        r10 = r10 & (-234881025);
        goto L144
    L138:
        r110 = r25;
        goto L139
    L127:
        r38 = r21;
        goto L128
    L124:
        r37 = r20;
        goto L125
    L120:
        r35 = r19;
        goto L121
    L111:
        if (r8.w() == true) goto L118;
        r8.P();
        if (r33 == 0) goto L116;
        r10 = r10 & (-234881025);
    L116:
        r35 = r19;
        r37 = r20;
        r38 = r21;
        r39 = r24;
        r110 = r25;
        r36 = r26;
        goto L117
    L103:
        if ((1533916891 & r10) != 306783378) goto L108;
        if (r8.x() == false) goto L108;
        r8.P();
        r35 = r19;
        r48 = r20;
        r42 = r21;
        r44 = r24;
        r45 = r25;
        r43 = r26;
        r47 = r27;
        r49 = r14;
        r46 = r16;
        goto L151
    L96:
        if ((1879048192 & r30) != 0) goto L101;
        if (r8.g(r28) == false) goto L100;
        r34 = 536870912;
        goto L93
    L100:
        r34 = 268435456;
        goto L93
    L81:
        if ((r30 & 29360128) != 0) goto L87;
        if (r8.b(r26) == false) goto L85;
        int r112 = 8388608;
    L86:
        r10 = r10 | r112;
        goto L87
    L85:
        r112 = 4194304;
        goto L86
    L71:
        if ((r30 & 3670016) != 0) goto L77;
        if (r8.b(r25) == false) goto L75;
        int r113 = 1048576;
    L76:
        r10 = r10 | r113;
        goto L77
    L75:
        r113 = 524288;
        goto L76
    L61:
        if ((r30 & 458752) != 0) goto L67;
        if (r8.b(r24) == false) goto L65;
        int r114 = 131072;
    L66:
        r10 = r10 | r114;
        goto L67
    L65:
        r114 = 65536;
        goto L66
    L51:
        if ((57344 & r30) != 0) goto L49;
        r16 = r23;
        if (r8.b(r16) == false) goto L55;
        int r115 = 16384;
    L56:
        r10 = r10 | r115;
        goto L57
    L55:
        r115 = 8192;
        goto L56
    L40:
        if ((r30 & 7168) != 0) goto L38;
        r14 = r22;
        if (r8.b(r14) == false) goto L44;
        int r116 = 2048;
    L45:
        r10 = r10 | r116;
        goto L46
    L44:
        r116 = 1024;
        goto L45
    L29:
        if ((r30 & 896) != 0) goto L35;
        if (r8.b(r21) == false) goto L33;
        int r51 = 256;
    L34:
        r10 = r10 | r51;
        goto L35
    L33:
        r51 = 128;
        goto L34
    L18:
        if ((r30 & 112) != 0) goto L24;
        if (r8.b(r20) == false) goto L22;
        int r52 = 32;
    L23:
        r10 = r10 | r52;
        goto L24
    L22:
        r52 = 16;
        goto L23
    L6:
        if ((r30 & 14) == 0) goto L8;
        r10 = r30;
        goto L13
    L8:
        if (r8.e(r19) == false) goto L10;
        int r53 = 4;
    L11:
        r10 = r53 | r30;
        goto L13
    L10:
        r53 = 2;
        goto L11
    }

    public static final long f(float r8, float r9) {
        long r10 = Float.floatToIntBits(r8);
        long r11 = (((long) Float.floatToIntBits(r9)) & 4294967295L) | (r10 << 32);
        int r12 = r0.c.f7786e;
        return r11;
    }

    public static final void g(List r22, int r23, String r24, s0.n r25, float r26, s0.n r27, float r28, float r29, int r30, int r31, float r32, float r33, float r34, float r35, c0.m r36, int r37, int r38, int r39) {
        v4.d.m(r22, "pathData");
        c0.d0 r8 = (c0.d0) r36;
        r8.V(-1478270750);
        if ((r39 & 2) == 0) goto L5;
        int r9 = w0.b1.f9434a;
        int r10 = 0;
    L7:
        if ((r39 & 4) == 0) goto L9;
        String r11 = "";
    L11:
        if ((r39 & 8) == 0) goto L13;
        s0.n r12 = null;
    L15:
        if ((r39 & 16) == 0) goto L17;
        float r13 = 1.0f;
    L19:
        if ((r39 & 32) == 0) goto L21;
        s0.n r14 = null;
    L23:
        if ((r39 & 64) == 0) goto L25;
        float r15 = 1.0f;
    L27:
        if ((r39 & 128) == 0) goto L29;
        float r16 = 0.0f;
    L31:
        if ((r39 & 256) == 0) goto L33;
        int r17 = w0.b1.f9434a;
        int r18 = 0;
    L35:
        if ((r39 & 512) == 0) goto L37;
        int r19 = w0.b1.f9434a;
        int r110 = 0;
    L39:
        if ((r39 & 1024) == 0) goto L41;
        float r111 = 4.0f;
    L43:
        if ((r39 & 2048) == 0) goto L45;
        float r112 = 0.0f;
    L47:
        if ((r39 & 4096) == 0) goto L49;
        float r113 = 1.0f;
    L51:
        if ((r39 & 8192) == 0) goto L53;
        float r114 = 0.0f;
    L54:
        w0.j0 r20 = w0.j0.f9536s;
        r8.U(1886828752);
        if ((r8.f2429a instanceof w0.w) == false) goto L65;
        r8.Q(125, 1, null, null);
        r8.f2445q = true;
        if (r8.L == false) goto L59;
        r8.l(new r.e0(r20, 2));
    L60:
        c0.e0.G(r8, r11, w0.p0.f9559s);
        c0.e0.G(r8, r22, w0.q0.f9564s);
        c0.e0.G(r8, new s0.y(r10), w0.r0.f9566s);
        c0.e0.G(r8, r12, w0.s0.f9568s);
        c0.e0.G(r8, Float.valueOf(r13), w0.t0.f9570s);
        c0.e0.G(r8, r14, w0.u0.f9573s);
        c0.e0.G(r8, Float.valueOf(r15), w0.v0.f9575s);
        c0.e0.G(r8, Float.valueOf(r16), w0.w0.f9576s);
        c0.e0.G(r8, new s0.i0(r110), w0.x0.f9586s);
        c0.e0.G(r8, new s0.h0(r18), w0.k0.f9539s);
        c0.e0.G(r8, Float.valueOf(r111), w0.l0.f9542s);
        c0.e0.G(r8, Float.valueOf(r112), w0.m0.f9547s);
        c0.e0.G(r8, Float.valueOf(r113), w0.n0.f9554s);
        c0.e0.G(r8, Float.valueOf(r114), w0.o0.f9556s);
        r8.q(true);
        r8.q(false);
        c0.u1 r115 = r8.s();
        if (r115 == null) goto L67;
        r115.f2632d = new w0.y0(r22, r10, r11, r12, r13, r14, r15, r16, r18, r110, r111, r112, r113, r114, r37, r38, r39);
        return;
    L67:
        return;
    L59:
        r8.g0();
        goto L60
    L65:
        c0.e0.w();
        throw null;
    L53:
        r114 = r35;
        goto L54
    L49:
        r113 = r34;
        goto L51
    L45:
        r112 = r33;
        goto L47
    L41:
        r111 = r32;
        goto L43
    L37:
        r110 = r31;
        goto L39
    L33:
        r18 = r30;
        goto L35
    L29:
        r16 = r29;
        goto L31
    L25:
        r15 = r28;
        goto L27
    L21:
        r14 = r27;
        goto L23
    L17:
        r13 = r26;
        goto L19
    L13:
        r12 = r25;
        goto L15
    L9:
        r11 = r24;
        goto L11
    L5:
        r10 = r23;
        goto L7
    }

    public static final void h(t.m r8, c0.j1 r9, Map r10, c0.m r11, int r12) {
        v4.d.m(r8, "interactionSource");
        v4.d.m(r9, "pressedInteraction");
        v4.d.m(r10, "currentKeyPressInteractions");
        c0.d0 r13 = (c0.d0) r11;
        r13.V(1297229208);
        c0.e0.b(r8, new p.v(r9, r10, r8, 1), r13);
        c0.u1 r14 = r13.s();
        if (r14 == null) goto L7;
        r14.f2632d = new r.u(r8, r9, r10, r12, 0);
        return;
    }

    public static final long i(float r8, float r9) {
        long r10 = Float.floatToIntBits(r8);
        long r11 = (((long) Float.floatToIntBits(r9)) & 4294967295L) | (r10 << 32);
        int r12 = r0.f.f7803d;
        return r11;
    }

    public static final void j(d8.a r8, d8.c r9, String r10) {
        d8.f.f4043j.getClass();
        Logger r11 = d8.f.f4042i;
        StringBuilder r12 = new StringBuilder();
        r12.append(r9.f4038f);
        r12.append(' ');
        String r13 = String.format("%-22s", Arrays.copyOf(new Object[]{r10}, 1));
        v4.d.l(r13, "java.lang.String.format(format, *args)");
        r12.append(r13);
        r12.append(": ");
        r12.append(r8.f4029c);
        r11.fine(r12.toString());
    }

    public static final int k(long r8) {
        if ((4294967295L & r8) != 0) goto L5;
        int r9 = 32;
        r8 = r8 >> 32;
    L7:
        if ((65535 & r8) != 0) goto L10;
        r9 = r9 + 16;
        r8 = r8 >> 16;
    L10:
        if ((255 & r8) != 0) goto L13;
        r9 = r9 + 8;
        r8 = r8 >> 8;
    L13:
        if ((15 & r8) != 0) goto L16;
        r9 = r9 + 4;
        r8 = r8 >> 4;
    L16:
        if ((1 & r8) == 0) goto L19;
        return r9;
    L19:
        if ((2 & r8) == 0) goto L22;
        return r9 + 1;
    L22:
        if ((4 & r8) == 0) goto L25;
        return r9 + 2;
    L25:
        if ((r8 & 8) != 0) goto L31;
        return -1;
    L31:
        return r9 + 3;
    L5:
        r9 = 0;
        goto L7
    }

    public static final boolean l(int r8, int r9, int r10, byte[] r11, byte[] r12) {
        v4.d.m(r11, "a");
        v4.d.m(r12, "b");
        int r13 = 0;
    L3:
        if (r13 >= r10) goto L8;
        if (r11[r13 + r8] != r12[r13 + r9]) goto L6;
        r13 = r13 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0064 -> B:26:0x0067). Please report as a decompilation issue!!! */
    public static final Object m(b1.c0 r8, c7.e r9) {
        if ((r9 instanceof s.n0) == false) goto L7;
        s.n0 r10 = (s.n0) r9;
        int r11 = r10.f8179u;
        if ((r11 & Integer.MIN_VALUE) == 0) goto L7;
        r10.f8179u = r11 - Integer.MIN_VALUE;
    L8:
        Object r12 = r10.f8178t;
        d7.a r13 = d7.a.f4017s;
        int r14 = r10.f8179u;
        if (r14 == 0) goto L14;
        if (r14 != 1) goto L13;
        r8 = r10.f8177s;
        c6.w(r12);
    L26:
        List r15 = ((b1.i) r12).f2199a;
        int r16 = r15.size();
        int r17 = 0;
    L27:
        if (r17 >= r16) goto L33;
        if (((b1.q) r15.get(r17)).f2217d == true) goto L23;
        r17 = r17 + 1;
    L23:
        b1.j r18 = b1.j.f2203u;
        r10.f8177s = r8;
        r10.f8179u = 1;
        r12 = r8.a(r18, r10);
        if (r12 != r13) goto L26;
        return r13;
    L33:
        return y6.l.f10897a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        c6.w(r12);
        v4.d.m(r8, "<this>");
        List r19 = r8.f2159x.f2166v.f2199a;
        int r20 = r19.size();
        int r21 = 0;
    L15:
        if (r21 >= r20) goto L20;
        if (((b1.q) r19.get(r21)).f2217d == true) goto L18;
        r21 = r21 + 1;
        goto L15
    L18:
        boolean r22 = true;
    L22:
        if ((!r22) == true) goto L33;
    L20:
        r22 = false;
    L7:
        r10 = new s.n0(r9);
        goto L8
    }

    public static final Object n(b1.w r8, i7.e r9, c7.e r10) {
        b1.d0 r11 = (b1.d0) r8;
        Object r12 = r11.i(new s.o0(r10.getContext(), r9, null), r10);
        if (r12 != d7.a.f4017s) goto L6;
        return r12;
    L6:
        return y6.l.f10897a;
    }

    public static final int o(int[] r8, int r9) {
        int r10 = r8.length - 1;
        int r11 = 0;
    L3:
        if (r11 > r10) goto L11;
        int r12 = (r11 + r10) >>> 1;
        int r13 = r8[r12];
        if (r9 > r13) goto L6;
        if (r9 >= r13) goto L9;
        r10 = r12 - 1;
        goto L3
    L9:
        return r12;
    L6:
        r11 = r12 + 1;
        goto L3
    L11:
        return -(r11 + 1);
    }

    public static final p.v p(i7.c r8, Object r9, c7.j r10) {
        return new p.v(r8, r9, r10, 10);
    }

    public static final n0.o q(n0.o r8, float r9, long r10, w.e r11) {
        v4.d.m(r8, "$this$border");
        s0.g0 r12 = new s0.g0(r10);
        return j7.h.m(r8, androidx.compose.ui.platform.t.M, new r.m(r9, r12, r11));
    }

    public static final androidx.fragment.app.q r(i7.c r8, Object r9, androidx.fragment.app.q r10) {
        r8.invoke(r9);     // Catch: Throwable -> L4
    L9:
        return r10;
    L4:
        th = move-exception;
        if (r10 == null) goto L11;
        if (r10.getCause() == th) goto L11;
        i8.d.b(r10, th);
    L11:
        return new androidx.fragment.app.q("Exception in undelivered element handler for " + r9, th);
    }

    public static final void s(c7.j r8, CancellationException r9) {
        x0 r10 = (x0) r8.f(v.f8670t);
        if (r10 == null) goto L6;
        r10.a(r9);
        return;
    }

    public static final int t(float r8) {
        return i8.d.X((float) Math.ceil(r8));
    }

    public static final void u(long r8, long r9, long r10) {
        if ((r9 | r10) < 0) goto L10;
        if (r9 > r8) goto L10;
        if ((r8 - r9) < r10) goto L10;
        return;
    L10:
        throw new ArrayIndexOutOfBoundsException("size=" + r8 + " offset=" + r9 + " byteCount=" + r10);
    }

    public static n0.o v(n0.o r8, t.m r9, a0.e r10, boolean r11, i1.c r12, i7.a r13, int r14) {
        if ((r14 & 4) == 0) goto L5;
        boolean r15 = true;
    L7:
        if ((r14 & 16) == 0) goto L9;
        r12 = null;
    L9:
        v4.d.m(r8, "$this$clickable");
        v4.d.m(r9, "interactionSource");
        v4.d.m(r13, "onClick");
        return j7.h.m(r8, androidx.compose.ui.platform.t.M, new r.b0(r10, r9, r12, null, r13, r15));
    L5:
        r15 = r11;
        goto L7
    }

    public static n0.o w(n0.o r8, i7.a r9) {
        v4.d.m(r8, "$this$clickable");
        v4.d.m(r9, "onClick");
        return j7.h.m(r8, androidx.compose.ui.platform.t.M, new r.v(true, null, null, r9));
    }

    public static final Object x(long r8, c7.e r9) {
        y6.l r10 = y6.l.f10897a;
        if (r8 > 0) goto L5;
        return r10;
    L5:
        h r11 = new h(1, v4.d.N(r9));
        r11.q();
        if (r8 >= Long.MAX_VALUE) goto L8;
        A(r11.f8625w).k(r8, r11);
    L8:
        Object r12 = r11.p();
        if (r12 != d7.a.f4017s) goto L11;
        return r12;
    L11:
        return r10;
    }

    public static final void y(c7.j r8) {
        x0 r9 = (x0) r8.f(v.f8670t);
        if (r9 != null) goto L5;
        return;
    L5:
        if (r9.b() == false) goto L8;
        return;
    L8:
        throw ((g1) r9).E();
    }

    public static final String z(long r12) {
        if (r12 > (-999500000)) goto L8;
        StringBuilder r8 = new StringBuilder();
        long r13 = r12 - ((long) 500000000);
    L5:
        r8.append(r13 / ((long) 1000000000));
        r8.append(" s ");
    L22:
        String r14 = String.format("%6s", Arrays.copyOf(new Object[]{r8.toString()}, 1));
        v4.d.l(r14, "java.lang.String.format(format, *args)");
        return r14;
    L8:
        if (r12 > (-999500)) goto L12;
        r8 = new StringBuilder();
        long r15 = r12 - ((long) 500000);
    L10:
        r8.append(r15 / ((long) 1000000));
        r8.append(" ms");
        goto L22
    L12:
        if (r12 > 0) goto L16;
        r8 = new StringBuilder();
        long r16 = r12 - ((long) 500);
    L14:
        r8.append(r16 / ((long) 1000));
        r8.append(" µs");
        goto L22
    L16:
        if (r12 >= 999500) goto L19;
        r8 = new StringBuilder();
        r16 = r12 + ((long) 500);
        goto L14
    L19:
        if (r12 >= 999500000) goto L21;
        r8 = new StringBuilder();
        r15 = r12 + ((long) 500000);
        goto L10
    L21:
        r8 = new StringBuilder();
        r13 = r12 + ((long) 500000000);
        goto L5
    }
}
