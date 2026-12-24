package c0;

import android.os.Trace;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements m {
    public int A;
    public final r2 B;
    public boolean C;
    public h2 D;
    public i2 E;
    public l2 F;
    public boolean G;
    public e0.e H;
    public ArrayList I;
    public d J;
    public final ArrayList K;
    public boolean L;
    public int M;
    public int N;
    public final r2 O;
    public int P;
    public boolean Q;
    public final boolean R;
    public final a1 S;
    public final r2 T;
    public int U;
    public int V;
    public int W;
    public int X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f2429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f2430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i2 f2431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f2432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f2433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f2434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n0 f2435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r2 f2436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q1 f2437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a1 f2439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2440l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a1 f2441m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f2442n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public HashMap f2443o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2444p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2445q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f2446r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final a1 f2447s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public e0.e f2448t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final d.g0 f2449u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2450v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a1 f2451w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2452x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2453y;
    public int z;

    public d0(a r8, g0 r9, i2 r10, HashSet r11, ArrayList r12, ArrayList r13, n0 r14) {
        v4.d.m(r14, "composition");
        this.f2429a = r8;
        this.f2430b = r9;
        this.f2431c = r10;
        this.f2432d = r11;
        this.f2433e = r12;
        this.f2434f = r13;
        this.f2435g = r14;
        this.f2436h = new r2();
        this.f2439k = new a1();
        this.f2441m = new a1();
        this.f2446r = new ArrayList();
        this.f2447s = new a1();
        g0.c r15 = g0.c.f4432u;
        this.f2448t = j6.d.f();
        this.f2449u = new d.g0();
        this.f2451w = new a1();
        this.f2453y = -1;
        l0.o.i();
        this.B = new r2();
        h2 r16 = r10.f();
        r16.c();
        this.D = r16;
        i2 r17 = new i2();
        this.E = r17;
        l2 r18 = r17.g();
        r18.f();
        this.F = r18;
        h2 r19 = f();
        d r20 = r19.a(0);     // Catch: Throwable -> L6
        r19.c();
        this.J = r20;
        this.K = new ArrayList();
        this.O = new r2();
        this.R = true;
        this.S = new a1();
        this.T = new r2();
        this.U = -1;
        this.V = -1;
        this.W = -1;
        return;
    L6:
        th = move-exception;
        r19.c();
        throw th;
    }

    public static final int N(d0 r8, int r9, boolean r10, int r11) {
        h2 r12 = r8.D;
        int[] r13 = r12.f2492b;
        int r14 = r9 * 5;
        if ((r13[r14 + 1] & 134217728) == 0) goto L5;
        boolean r15 = true;
    L6:
        if (r15 == false) goto L43;
        int r16 = r13[r14];
        Object r17 = r12.i(r13, r9);
        if (r16 != 206) goto L79;
        if (v4.d.c(r17, e0.f2463f) == false) goto L79;
        Object r18 = r8.D.g(r9, 0);
        if ((r18 instanceof n) == false) goto L14;
        n r19 = (n) r18;
    L15:
        if (r19 == null) goto L78;
        Iterator r20 = r19.f2560a.f2571d.iterator();
    L18:
        if (r20.hasNext() == false) goto L78;
        d0 r110 = (d0) r20.next();
        i2 r21 = r110.f2431c;
        if (r21.f2511t <= 0) goto L18;
        if (e0.e(r21.f2510s, 0) == false) goto L18;
        ArrayList r22 = new ArrayList();
        r110.I = r22;
        h2 r23 = r21.f();
        r110.D = r23;     // Catch: Throwable -> L37
        List r24 = r110.f2433e;     // Catch: Throwable -> L37
        r110.f2433e = r22;     // Catch: Throwable -> L31
        r110.M(0);     // Catch: Throwable -> L31
        r110.E();     // Catch: Throwable -> L31
        if (r110.Q == false) goto L33;
        r110.H(w.f2651y);     // Catch: Throwable -> L31
        if (r110.Q == false) goto L33;
        w r25 = w.f2648v;     // Catch: Throwable -> L31
        r110.D(false);     // Catch: Throwable -> L31
        r110.H(r25);     // Catch: Throwable -> L31
        r110.Q = false;     // Catch: Throwable -> L31
    L33:
        r110.f2433e = r24;     // Catch: Throwable -> L37
        r23.c();
    L31:
        th = move-exception;
        r110.f2433e = r24;     // Catch: Throwable -> L37
        throw th;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        r23.c();
        throw th;
    L78:
        return e0.k(r8.D.f2492b, r9);
    L14:
        r19 = null;
    L79:
        return e0.k(r8.D.f2492b, r9);
    L43:
        if (e0.e(r13, r9) == false) goto L63;
        int r26 = e0.f(r8.D.f2492b, r9) + r9;
        int r27 = r9 + 1;
        int r28 = 0;
    L45:
        if (r27 >= r26) goto L80;
        boolean r29 = e0.i(r8.D.f2492b, r27);
        if (r29 == false) goto L49;
        r8.C();
        Object r30 = r8.D.h(r27);
        r8.O.b(r30);
    L49:
        if (r29 == true) goto L53;
        if (r10 == true) goto L53;
        boolean r31 = false;
    L54:
        if (r29 == false) goto L56;
        int r32 = 0;
    L57:
        r28 = r28 + N(r8, r27, r31, r32);
        if (r29 == false) goto L60;
        r8.C();
        r8.K();
    L60:
        r27 = r27 + e0.f(r8.D.f2492b, r27);
        goto L45
    L56:
        r32 = r11 + r28;
    L53:
        r31 = true;
        goto L54
    L80:
        return r28;
    L63:
        return e0.k(r8.D.f2492b, r9);
    L5:
        r15 = false;
        goto L6
    }

    public static final void z(l2 r8, e r9, int r10) {
    L2:
        int r11 = r8.f2555s;
        if (r10 > r11) goto L5;
    L6:
        if (r11 != 0) goto L9;
        if (r10 != 0) goto L9;
        return;
    L9:
        r8.F();
        int r12 = r8.f2555s;
        if (e0.i(r8.f2538b, r8.p(r12)) == false) goto L12;
        r9.e();
    L12:
        r8.j();
        goto L2
    L5:
        if (r10 >= r8.f2543g) goto L6;
    }

    public final Object A() {
        boolean r8 = this.L;
        s5.e r9 = l.f2533s;
        if (r8 == true) goto L5;
        h2 r10 = this.D;
        if (r10.f2500j > 0) goto L15;
        int r11 = r10.f2501k;
        if (r11 >= r10.f2502l) goto L15;
        r10.f2501k = r11 + 1;
        Object r12 = r10.f2494d[r11];
    L17:
        if (this.f2452x == false) goto L20;
        return r9;
    L20:
        return r12;
    L15:
        r12 = r9;
        goto L17
    L5:
        if ((!this.f2445q) == true) goto L21;
        e0.q("A call to createNode(), emitNode() or useNode() expected".toString());
        throw null;
    L21:
        return r9;
    }

    public final void B() {
        r2 r8 = this.O;
        int r9 = 1;
        if ((!r8.f2608a.isEmpty()) == false) goto L10;
        ArrayList r10 = r8.f2608a;
        int r11 = r10.size();
        Object[] r12 = new Object[r11];
        int r13 = 0;
    L5:
        if (r13 >= r11) goto L7;
        r12[r13] = r10.get(r13);
        r13 = r13 + 1;
        goto L5
    L7:
        H(new b0(r9, r12));
        r10.clear();
        return;
    }

    public final void C() {
        int r8 = this.X;
        this.X = 0;
        if (r8 <= 0) goto L9;
        int r9 = this.U;
        if (r9 < 0) goto L8;
        this.U = -1;
        i7.f r10 = new x(r9, r8);
    L7:
        E();
        B();
        H(r10);
        return;
    L8:
        int r11 = this.V;
        this.V = -1;
        int r12 = this.W;
        this.W = -1;
        r10 = new y(r11, r12, r8);
        goto L7
    }

    public final void D(boolean r8) {
        if (r8 == false) goto L4;
        int r9 = this.D.f2499i;
    L5:
        int r10 = r9 - this.P;
        if (r10 < 0) goto L10;
        if (r10 <= 0) goto L12;
        H(new z(r10, 0));
        this.P = r9;
        return;
    L12:
        return;
    L10:
        e0.q("Tried to seek backward".toString());
        throw null;
    L4:
        r9 = this.D.f2497g;
        goto L5
    }

    public final void E() {
        int r8 = this.N;
        if (r8 <= 0) goto L6;
        this.N = 0;
        H(new z(r8, 1));
        return;
    }

    public final boolean F(d0.b r8) {
        v4.d.m(r8, "invalidationsRequested");
        if (this.f2433e.isEmpty() == true) goto L5;
        e0.q("Expected applyChanges() to have been called".toString());
        throw null;
    L5:
        if (r8.f3792a <= 0) goto L8;
    L11:
        n(r8, null);
        return !this.f2433e.isEmpty();
    L8:
        if ((!this.f2446r.isEmpty()) == true) goto L11;
        return false;
    }

    public final void G() {
        boolean r8 = this.C;
        this.C = true;
        h2 r9 = this.D;
        int r10 = r9.f2499i;
        int r11 = e0.f(r9.f2492b, r10) + r10;
        int r12 = this.f2438j;
        int r13 = this.M;
        int r14 = this.f2440l;
        ArrayList r15 = this.f2446r;
        int r16 = e0.u(this.D.f2497g, r15);
        if (r16 >= 0) goto L6;
        r16 = -(r16 + 1);
    L6:
        if (r16 >= r15.size()) goto L10;
        b1 r17 = (b1) r15.get(r16);
        if (r17.f2399b >= r11) goto L10;
    L11:
        int r18 = r10;
        boolean r19 = false;
    L12:
        if (r17 == null) goto L97;
        int r110 = r17.f2399b;
        int r111 = e0.u(r110, r15);
        if (r111 < 0) goto L16;
        b1 r112 = (b1) r15.remove(r111);
    L16:
        d0.c r113 = r17.f2400c;
        u1 r20 = r17.f2398a;
        if (r113 != null) goto L20;
        r20.getClass();
    L19:
        boolean r114 = r8;
        j(r110);
        int r21 = this.D.f2497g;
        L(r18, r21, r10);
        int r22 = e0.l(this.D.f2492b, r21);
    L56:
        if (r22 == r10) goto L61;
        if (e0.i(this.D.f2492b, r22) == true) goto L61;
        r22 = e0.l(this.D.f2492b, r22);
    L61:
        if (e0.i(this.D.f2492b, r22) == false) goto L63;
        int r115 = 0;
    L64:
        if (r22 == r21) goto L74;
        int r116 = (f0(r22) - e0.k(this.D.f2492b, r21)) + r115;
    L67:
        if (r115 >= r116) goto L74;
        if (r22 == r110) goto L74;
        r22 = r22 + 1;
    L70:
        if (r22 >= r110) goto L74;
        int r117 = e0.f(this.D.f2492b, r22) + r22;
        if (r110 < r117) goto L67;
        r115 = r115 + f0(r22);
        r22 = r117;
    L74:
        this.f2438j = r115;
        this.M = j(e0.l(this.D.f2492b, r21), r10, r13);
        this.H = null;
        r20.getClass();
        i7.e r23 = r20.f2632d;
        if (r23 == null) goto L77;
        r23.invoke(this, 1);
        y6.l r24 = y6.l.f10897a;
    L78:
        if (r24 == null) goto L96;
        this.H = null;
        h2 r25 = this.D;
        int r118 = e0.f(r25.f2492b, r10) + r10;
        int r119 = r25.f2497g;
        if (r119 < r10) goto L93;
        if (r119 > r118) goto L93;
        r25.f2499i = r10;
        r25.f2498h = r118;
        r25.f2501k = 0;
        r25.f2502l = 0;
        r18 = r21;
        r19 = true;
    L83:
        int r26 = e0.u(this.D.f2497g, r15);
        if (r26 >= 0) goto L87;
        r26 = -(r26 + 1);
    L87:
        if (r26 >= r15.size()) goto L91;
        b1 r27 = (b1) r15.get(r26);
        if (r27.f2399b >= r11) goto L91;
    L92:
        r17 = r27;
        r8 = r114;
    L91:
        r27 = null;
    L93:
        e0.q(("Index " + r10 + " is not a parent of " + r119).toString());
        throw null;
    L96:
        throw new IllegalStateException("Invalid restart scope".toString());
    L77:
        r24 = null;
        goto L78
    L63:
        r115 = r12;
        goto L64
    L20:
        d0.b r120 = r20.f2635g;
        if (r120 == null) goto L19;
        if (r113.f3795s <= 0) goto L19;
        if (r113.isEmpty() == true) goto L39;
        Iterator r121 = r113.iterator();
    L29:
        o.m r122 = (o.m) r121;
        if (r122.hasNext() == false) goto L39;
        Object r123 = r122.next();
        if ((r123 instanceof t0) == false) goto L19;
        t0 r124 = (t0) r123;
        o2 r28 = r124.f2620t;
        if (r28 != null) goto L36;
        r28 = v2.f2645a;
    L36:
        Iterator r125 = r121;
        if (r28.a(r124.c(), r120.c(r124)) == false) goto L19;
        r121 = r125;
    L39:
        r2 r29 = this.B;
        r29.b(r20);
        j0 r126 = r20.f2630b;
        if (r126 == null) goto L53;
        d0.a r127 = r20.f2634f;
        if (r127 == null) goto L53;
        r20.a(true);
        int r128 = r127.f3789a;     // Catch: Throwable -> L48
        int r129 = 0;
    L45:
        if (r129 >= r128) goto L50;
        int r130 = r128;
        Object r131 = r127.f3790b[r129];     // Catch: Throwable -> L48
        boolean r132 = r8;
        v4.d.k(r131, "null cannot be cast to non-null type kotlin.Any");     // Catch: Throwable -> L48
        int r30 = r127.f3791c[r129];     // Catch: Throwable -> L48
        r126.v(r131);     // Catch: Throwable -> L48
        r129 = r129 + 1;
        r128 = r130;
        r8 = r132;
        goto L45
    L50:
        r114 = r8;
        r20.a(false);
    L54:
        r29.a();
    L48:
        th = move-exception;
        r20.a(false);
        throw th;
    L53:
        r114 = r8;
        goto L54
    L97:
        boolean r133 = r8;
        if (r19 == false) goto L100;
        L(r18, r10, r10);
        l();
        int r31 = f0(r10);
        this.f2438j = r12 + r31;
        this.f2440l = r14 + r31;
    L101:
        this.M = r13;
        this.C = r133;
        return;
    L100:
        O();
    L10:
        r17 = null;
        goto L11
    }

    public final void H(i7.f r8) {
        this.f2433e.add(r8);
    }

    public final void I() {
        M(this.D.f2497g);
        w r8 = w.f2649w;
        D(false);
        h2 r9 = this.D;
        if (r9.f2493c <= 0) goto L16;
        int r10 = r9.f2499i;
        a1 r11 = this.S;
        int r12 = r11.f2387c;
        if (r12 <= 0) goto L7;
        int r13 = r11.f2386b[r12 - 1];
    L8:
        if (r13 == r10) goto L16;
        if (this.Q == false) goto L12;
    L14:
        if (r10 <= 0) goto L16;
        d r14 = r9.a(r10);
        r11.b(r10);
        b0 r15 = new b0(2, r14);
        D(false);
        H(r15);
        goto L16
    L12:
        if (this.R == false) goto L14;
        w r16 = w.z;
        D(false);
        H(r16);
        this.Q = true;
        goto L14
    L7:
        r13 = -2;
    L16:
        H(r8);
        int r17 = this.P;
        h2 r18 = this.D;
        this.P = e0.f(r18.f2492b, r18.f2497g) + r17;
    }

    public final void J(int r8, int r9) {
        if (r9 <= 0) goto L10;
        if (r8 >= 0) goto L5;
        e0.q(("Invalid remove index " + r8).toString());
        throw null;
    L5:
        if (this.U != r8) goto L7;
        this.X += r9;
        return;
    L7:
        C();
        this.U = r8;
        this.X = r9;
        return;
    }

    public final void K() {
        r2 r8 = this.O;
        if ((!r8.f2608a.isEmpty()) == false) goto L5;
        r8.a();
        return;
    L5:
        this.N++;
    }

    public final void L(int r8, int r9, int r10) {
        h2 r11 = this.D;
        if (r8 != r9) goto L5;
    L4:
        r10 = r8;
    L34:
        if (r8 <= 0) goto L40;
        if (r8 == r10) goto L40;
        if (e0.i(r11.f2492b, r8) == false) goto L39;
        K();
    L39:
        r8 = e0.l(r11.f2492b, r8);
    L40:
        o(r9, r10);
        return;
    L5:
        if (r8 == r10) goto L34;
        if (r9 == r10) goto L34;
        if (e0.l(r11.f2492b, r8) != r9) goto L11;
        r10 = r9;
        goto L34
    L11:
        int[] r12 = r11.f2492b;
        if (e0.l(r12, r9) == r8) goto L4;
        int r13 = r12[(r8 * 5) + 2];
        if (r13 != r12[(r9 * 5) + 2]) goto L17;
        r10 = r13;
        goto L34
    L17:
        int r14 = 0;
        int r15 = r8;
        int r16 = 0;
    L18:
        if (r15 <= 0) goto L21;
        if (r15 == r10) goto L21;
        r15 = e0.l(r12, r15);
        r16 = r16 + 1;
    L21:
        int r17 = r9;
        int r18 = 0;
    L22:
        if (r17 <= 0) goto L25;
        if (r17 == r10) goto L25;
        r17 = e0.l(r12, r17);
        r18 = r18 + 1;
    L25:
        int r19 = r16 - r18;
        int r20 = r8;
        int r21 = 0;
    L26:
        if (r21 >= r19) goto L28;
        r20 = r12[(r20 * 5) + 2];
        r21 = r21 + 1;
        goto L26
    L28:
        int r22 = r18 - r16;
        int r110 = r9;
    L29:
        if (r14 >= r22) goto L31;
        r110 = r12[(r110 * 5) + 2];
        r14 = r14 + 1;
        goto L29
    L31:
        int r23 = r110;
        r10 = r20;
    L32:
        if (r10 == r23) goto L34;
        r10 = r12[(r10 * 5) + 2];
        r23 = r12[(r23 * 5) + 2];
        goto L32
    }

    public final void M(int r8) {
        N(this, r8, false, 0);
        C();
    }

    public final void O() {
        h2 r8 = this.D;
        int r9 = r8.f2499i;
        if (r9 < 0) goto L5;
        int r10 = e0.k(r8.f2492b, r9);
    L6:
        this.f2440l = r10;
        l();
        return;
    L5:
        r10 = 0;
        goto L6
    }

    public final void P() {
        if (this.f2440l != 0) goto L12;
        u1 r8 = v();
        if (r8 == null) goto L8;
        r8.f2629a |= 16;
    L8:
        if (this.f2446r.isEmpty() == false) goto L10;
        O();
        return;
    L10:
        G();
        return;
    L12:
        e0.q("No nodes can be emitted before calling skipAndEndGroup".toString());
        throw null;
    }

    public final void Q(int r19, int r20, Object r21, Object r22) {
        Object r8 = r21;
        if ((!this.f2445q) == false) goto L148;
        Z(r8, r19, r22);
        if (r20 == 0) goto L7;
        boolean r9 = true;
    L8:
        boolean r10 = this.L;
        s5.e r11 = l.f2533s;
        if (r10 == false) goto L25;
        this.D.f2500j++;
        l2 r12 = this.F;
        int r13 = r12.f2554r;
        if (r9 == false) goto L13;
        r12.J(r19, r11, true, r11);
    L20:
        q1 r14 = this.f2437i;
        if (r14 == null) goto L23;
        int r15 = (-2) - r13;
        d1 r16 = new d1(r19, r15, -1, -1);
        r14.f2594e.put(Integer.valueOf(r15), new y0(-1, this.f2438j - r14.f2591b, 0));
        r14.f2593d.add(r16);
    L23:
        u(r9, null);
        return;
    L13:
        if (r22 == null) goto L17;
        if (r8 != null) goto L16;
        r8 = r11;
    L16:
        r12.J(r19, r8, false, r22);
        goto L20
    L17:
        if (r8 != null) goto L19;
        r8 = r11;
    L19:
        r12.J(r19, r8, false, r11);
        goto L20
    L25:
        if (r20 == 1) goto L28;
    L30:
        boolean r17 = false;
    L32:
        if (this.f2437i != null) goto L55;
        int r18 = f();
        if (r17 == true) goto L43;
        if (r18 != r19) goto L43;
        h2 r23 = this.D;
        int r110 = r23.f2497g;
        if (r110 >= r23.f2498h) goto L39;
        Object r24 = r23.i(r23.f2492b, r110);
    L41:
        if (v4.d.c(r8, r24) == false) goto L43;
        T(r22, r9);
        goto L55
    L39:
        r24 = null;
    L43:
        h2 r111 = this.D;
        r111.getClass();
        ArrayList r112 = new ArrayList();
        if (r111.f2500j > 0) goto L54;
        int r113 = r111.f2497g;
    L48:
        if (r113 >= r111.f2498h) goto L54;
        int r114 = r113 * 5;
        int[] r115 = r111.f2492b;
        int r25 = r115[r114];
        Object r26 = r111.i(r115, r113);
        if (e0.i(r115, r113) == false) goto L52;
        int r27 = 1;
    L53:
        r112.add(new d1(r25, r113, r27, r26));
        r113 = r113 + r115[r114 + 3];
        goto L48
    L52:
        r27 = e0.k(r115, r113);
    L54:
        this.f2437i = new q1(this.f2438j, r112);
    L55:
        q1 r28 = this.f2437i;
        if (r28 == null) goto L145;
        if (r8 == null) goto L59;
        Object r29 = new c1(Integer.valueOf(r19), r8);
    L60:
        HashMap r30 = (HashMap) r28.f2595f.getValue();
        Collection r31 = (LinkedHashSet) r30.get(r29);
        if (r31 != null) goto L63;
    L78:
        Object r32 = null;
    L79:
        d1 r33 = (d1) r32;
        HashMap r34 = r28.f2594e;
        ArrayList r35 = r28.f2593d;
        int r116 = r28.f2591b;
        if (r17 == true) goto L126;
        if (r33 == null) goto L126;
        r35.add(r33);
        this.f2438j = r28.a(r33) + r116;
        int r36 = r33.f2456c;
        y0 r37 = (y0) r34.get(Integer.valueOf(r36));
        if (r37 == null) goto L85;
        int r117 = r37.f2664a;
    L86:
        int r38 = r28.f2592c;
        int r39 = r117 - r38;
        if (r117 <= r38) goto L97;
        Collection r40 = r34.values();
        v4.d.l(r40, "groupInfos.values");
        Iterator r41 = r40.iterator();
    L90:
        if (r41.hasNext() == false) goto L108;
        y0 r42 = (y0) r41.next();
        int r43 = r42.f2664a;
        if (r43 == r117) goto L93;
        if (r38 > r43) goto L90;
        if (r43 >= r117) goto L90;
        r42.f2664a = r43 + 1;
        goto L90
    L93:
        r42.f2664a = r38;
    L108:
        h2 r44 = this.D;
        this.P = r36 - (r44.f2497g - this.P);
        r44.j(r36);
        if (r39 <= 0) goto L125;
        int r45 = 2;
        z r46 = new z(r39, r45);
        D(false);
        h2 r47 = this.D;
        if (r47.f2493c <= 0) goto L124;
        int r48 = r47.f2499i;
        a1 r49 = this.S;
        int r50 = r49.f2387c;
        if (r50 <= 0) goto L115;
        int r118 = r49.f2386b[r50 - 1];
    L116:
        if (r118 == r48) goto L124;
        if (this.Q == false) goto L120;
    L122:
        if (r48 <= 0) goto L124;
        d r51 = r47.a(r48);
        r49.b(r48);
        b0 r52 = new b0(r45, r51);
        D(false);
        H(r52);
        goto L124
    L120:
        if (this.R == false) goto L122;
        w r53 = w.z;
        D(false);
        H(r53);
        this.Q = true;
        goto L122
    L115:
        r118 = -2;
    L124:
        H(r46);
    L125:
        T(r22, r9);
        goto L145
    L97:
        if (r38 <= r117) goto L108;
        Collection r54 = r34.values();
        v4.d.l(r54, "groupInfos.values");
        Iterator r55 = r54.iterator();
    L100:
        if (r55.hasNext() == false) goto L108;
        y0 r56 = (y0) r55.next();
        int r57 = r56.f2664a;
        if (r57 == r117) goto L103;
        if ((r117 + 1) > r57) goto L100;
        if (r57 >= r38) goto L100;
        r56.f2664a = r57 - 1;
        goto L100
    L103:
        r56.f2664a = r38;
        goto L100
    L85:
        r117 = -1;
    L126:
        this.D.f2500j++;
        this.L = true;
        this.H = null;
        if (this.F.f2556t == false) goto L129;
        l2 r58 = g();
        this.F = r58;
        r58.F();
        this.G = false;
        this.H = null;
    L129:
        e();
        l2 r59 = this.F;
        int r60 = r59.f2554r;
        if (r9 == false) goto L132;
        r59.J(r19, r11, true, r11);
    L140:
        this.J = b(r60);
        int r61 = (-2) - r60;
        d1 r62 = new d1(r19, r61, -1, -1);
        r34.put(Integer.valueOf(r61), new y0(-1, this.f2438j - r116, 0));
        r35.add(r62);
        ArrayList r63 = new ArrayList();
        if (r9 == false) goto L143;
        int r64 = 0;
    L144:
        q1 r65 = new q1(r64, r63);
    L146:
        u(r9, r65);
        return;
    L143:
        r64 = this.f2438j;
        goto L144
    L132:
        if (r22 == null) goto L137;
        if (r8 != null) goto L135;
        r8 = r11;
    L135:
        r59.J(r19, r8, false, r22);
        goto L140
    L137:
        if (r8 != null) goto L139;
        r8 = r11;
    L139:
        r59.J(r19, r8, false, r11);
        goto L140
    L63:
        if ((r31 instanceof List) == false) goto L68;
        List r66 = (List) r31;
        if (r66.isEmpty() == false) goto L67;
    L66:
        r32 = null;
    L72:
        if (r32 == null) goto L78;
        LinkedHashSet r119 = (LinkedHashSet) r30.get(r29);
        if (r119 == null) goto L79;
        r119.remove(r32);
        if (r119.isEmpty() == false) goto L79;
        r30.remove(r29);
        goto L79
    L67:
        r32 = r66.get(0);
        goto L72
    L68:
        Iterator r67 = r31.iterator();
        if (r67.hasNext() == false) goto L66;
        r32 = r67.next();
        goto L72
    L59:
        r29 = Integer.valueOf(r19);
    L145:
        r65 = null;
        goto L146
    L28:
        if (this.f2452x == false) goto L30;
        r17 = true;
        goto L32
    L7:
        r9 = false;
        goto L8
    L148:
        e0.q("A call to createNode(), emitNode() or useNode() expected".toString());
        throw null;
    }

    public final void R() {
        Q(-127, 0, null, null);
    }

    public final void S(int r8, l1 r9) {
        Q(r8, 0, r9, null);
    }

    public final void T(Object r8, boolean r9) {
        if (r9 == false) goto L10;
        h2 r10 = this.D;
        if (r10.f2500j <= 0) goto L6;
        return;
    L6:
        if (e0.i(r10.f2492b, r10.f2497g) == false) goto L9;
        r10.m();
        return;
    L9:
        throw new IllegalArgumentException("Expected a node group".toString());
    L10:
        if (r8 != null) goto L12;
    L14:
        m();
        return;
    L12:
        if (e() == r8) goto L14;
        r r11 = new r(2, r8);
        D(false);
        H(r11);
        goto L14
    }

    public final void U(int r8) {
        Q(r8, 0, null, null);
    }

    public final d0 V(int r8) {
        b1 r9 = null;
        Q(r8, 0, null, null);
        boolean r10 = this.L;
        r2 r11 = this.B;
        n0 r12 = this.f2435g;
        if (r10 == false) goto L6;
        v4.d.k(r12, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
        u1 r13 = new u1((j0) r12);
        r11.b(r13);
        e0(r13);
        int r14 = this.A;
    L5:
        r13.f2633e = r14;
        r13.f2629a &= -17;
        return this;
    L6:
        ArrayList r15 = this.f2446r;
        int r16 = e0.u(this.D.f2499i, r15);
        if (r16 < 0) goto L9;
        r9 = (b1) r15.remove(r16);
    L9:
        h2 r17 = this.D;
        int r18 = r17.f2500j;
        s5.e r19 = l.f2533s;
        if (r18 > 0) goto L15;
        int r20 = r17.f2501k;
        if (r20 >= r17.f2502l) goto L15;
        r17.f2501k = r20 + 1;
        Object r21 = r17.f2494d[r20];
    L17:
        if (v4.d.c(r21, r19) == false) goto L19;
        v4.d.k(r12, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
        r13 = new u1((j0) r12);
        e0(r13);
    L20:
        if (r9 == null) goto L23;
        int r22 = r13.f2629a | 8;
    L22:
        r13.f2629a = r22;
        r11.b(r13);
        r14 = this.A;
        goto L5
    L23:
        r22 = r13.f2629a & (-9);
        goto L22
    L19:
        v4.d.k(r21, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
        r13 = (u1) r21;
    L15:
        r21 = r19;
        goto L17
    }

    public final void W() {
        Q(125, 2, null, null);
        this.f2445q = true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void X() {
        i2 r8 = this.f2431c;
        this.D = r8.f();
        Q(100, 0, null, null);
        g0 r9 = this.f2430b;
        r9.k();
        this.f2448t = r9.d();
        b(this.f2450v ? 1 : 0);
        this.f2450v = e(this.f2448t);
        this.H = null;
        if (this.f2444p == true) goto L5;
        this.f2444p = r9.c();
    L5:
        t2 r10 = m0.b.f6368a;
        e0.e r11 = this.f2448t;
        v4.d.m(r11, "<this>");
        v4.d.m(r10, "key");
        if (r11.containsKey(r10) == false) goto L11;
        s2 r12 = (s2) r11.get(r10);
        if (r12 == null) goto L10;
        Object r13 = r12.getValue();
    L12:
        Set r14 = (Set) r13;
        if (r14 == null) goto L15;
        r14.add(r8);
        r9.i(r14);
    L15:
        Q(r9.e(), 0, null, null);
        return;
    L10:
        r13 = null;
        goto L12
    L11:
        r13 = r10.f2535a.f2484s.getValue();
        goto L12
    }

    public final boolean Y(u1 r8, Object r9) {
        v4.d.m(r8, "scope");
        d r10 = r8.f2631c;
        if (r10 != null) goto L5;
        return false;
    L5:
        i2 r11 = this.f2431c;
        v4.d.m(r11, "slots");
        int r12 = r11.b(r10);
        if (this.C == true) goto L8;
    L21:
        return false;
    L8:
        if (r12 < this.D.f2497g) goto L21;
        ArrayList r13 = this.f2446r;
        int r14 = e0.u(r12, r13);
        d0.c r15 = null;
        if (r14 >= 0) goto L15;
        int r16 = -(r14 + 1);
        if (r9 == null) goto L14;
        r15 = new d0.c();
        r15.add(r9);
    L14:
        r13.add(r16, new b1(r8, r12, r15));
    L20:
        return true;
    L15:
        if (r9 != null) goto L17;
        ((b1) r13.get(r14)).f2400c = null;
        goto L20
    L17:
        d0.c r17 = ((b1) r13.get(r14)).f2400c;
        if (r17 == null) goto L20;
        r17.add(r9);
        goto L20
    }

    public final void Z(Object r8, int r9, Object r10) {
        if (r8 != null) goto L14;
        if (r10 != null) goto L6;
    L12:
        int r11 = Integer.rotateLeft(this.M, 3) ^ r9;
    L11:
        this.M = r11;
        return;
    L6:
        if (r9 != 207) goto L12;
        if (v4.d.c(r10, l.f2533s) == true) goto L12;
        int r12 = r10.hashCode();
    L10:
        r11 = r12 ^ Integer.rotateLeft(this.M, 3);
        goto L11
    L14:
        if ((r8 instanceof Enum) == false) goto L16;
        r12 = ((Enum) r8).ordinal();
        goto L10
    L16:
        r12 = r8.hashCode();
        goto L10
    }

    public final void a() {
        h();
        this.f2436h.f2608a.clear();
        this.f2439k.f2387c = 0;
        this.f2441m.f2387c = 0;
        this.f2447s.f2387c = 0;
        this.f2451w.f2387c = 0;
        ((SparseArray) this.f2449u.f3661t).clear();
        h2 r8 = this.D;
        if (r8.f2496f == true) goto L5;
        r8.c();
    L5:
        l2 r9 = this.F;
        if (r9.f2556t == true) goto L8;
        r9.f();
    L8:
        e0.E(this.F.f2556t);
        i2 r10 = new i2();
        this.E = r10;
        l2 r11 = r10.g();
        r11.f();
        this.F = r11;
        this.M = 0;
        this.z = 0;
        this.f2445q = false;
        this.L = false;
        this.f2452x = false;
        this.C = false;
    }

    public final void a0(Object r8, int r9, Object r10) {
        if (r8 != null) goto L14;
        if (r10 != null) goto L6;
    L12:
        int r11 = this.M ^ r9;
    L11:
        this.M = Integer.rotateRight(r11, 3);
        return;
    L6:
        if (r9 != 207) goto L12;
        if (v4.d.c(r10, l.f2533s) == true) goto L12;
        int r12 = r10.hashCode();
    L10:
        r11 = r12 ^ this.M;
        goto L11
    L14:
        if ((r8 instanceof Enum) == false) goto L16;
        r12 = ((Enum) r8).ordinal();
        goto L10
    L16:
        r12 = r8.hashCode();
        goto L10
    }

    public final boolean b(float r8) {
        Object r9 = A();
        if ((r9 instanceof Float) == true) goto L5;
    L8:
        e0(Float.valueOf(r8));
        return true;
    L5:
        if (r8 != ((Number) r9).floatValue()) goto L8;
        return false;
    }

    public final void b0(int r8, int r9) {
        if (f0(r8) == r9) goto L14;
        if (r8 >= 0) goto L9;
        HashMap r10 = this.f2443o;
        if (r10 != null) goto L8;
        r10 = new HashMap();
        this.f2443o = r10;
    L8:
        r10.put(Integer.valueOf(r8), Integer.valueOf(r9));
        return;
    L9:
        int[] r11 = this.f2442n;
        if (r11 != null) goto L12;
        int r12 = this.D.f2493c;
        int[] r13 = new int[r12];
        Arrays.fill(r13, 0, r12, -1);
        this.f2442n = r13;
        r11 = r13;
    L12:
        r11[r8] = r9;
        return;
    }

    public final boolean c(int r8) {
        Object r9 = A();
        if ((r9 instanceof Integer) == true) goto L5;
    L8:
        e0(Integer.valueOf(r8));
        return true;
    L5:
        if (r8 != ((Number) r9).intValue()) goto L8;
        return false;
    }

    public final void c0(int r8, int r9) {
        int r10 = f0(r8);
        if (r10 == r9) goto L20;
        int r11 = r9 - r10;
        r2 r12 = this.f2436h;
        int r13 = r12.f2608a.size() - 1;
    L6:
        if (r8 == (-1)) goto L32;
        int r14 = f0(r8) + r11;
        b0(r8, r14);
        int r15 = r13;
    L8:
        if ((-1) >= r15) goto L15;
        q1 r16 = (q1) r12.f2608a.get(r15);
        if (r16 == null) goto L14;
        if (r16.b(r8, r14) == false) goto L14;
        r13 = r15 - 1;
    L14:
        r15 = r15 - 1;
    L15:
        if (r8 < 0) goto L16;
        if (e0.i(this.D.f2492b, r8) == true) goto L33;
        r8 = e0.l(this.D.f2492b, r8);
        goto L6
    L33:
        return;
    L16:
        r8 = this.D.f2499i;
        goto L6
    L32:
        return;
    }

    public final boolean d(long r8) {
        Object r9 = A();
        if ((r9 instanceof Long) == true) goto L5;
    L8:
        e0(Long.valueOf(r8));
        return true;
    L5:
        if (r8 != ((Number) r9).longValue()) goto L8;
        return false;
    }

    public final g0.c d0(e0.e r8, e0.e r9) {
        g0.c r10 = (g0.c) r8;
        r10.getClass();
        g0.e r11 = new g0.e(r10);
        r11.putAll(r9);
        g0.c r12 = r11.a();
        S(204, e0.f2462e);
        e(r12);
        e(r9);
        q(false);
        return r12;
    }

    public final boolean e(Object r8) {
        if (v4.d.c(A(), r8) == true) goto L5;
        e0(r8);
        return true;
    L5:
        return false;
    }

    public final void e0(Object r8) {
        boolean r9 = this.L;
        Set r10 = this.f2432d;
        int r11 = 1;
        if (r9 == false) goto L7;
        K(r8);
        if ((r8 instanceof d2) == false) goto L12;
        H(new r(r11, r8));
        r10.add(r8);
        return;
    L12:
        return;
    L7:
        h2 r12 = this.D;
        int r13 = (r12.f2501k - e0.n(r12.f2492b, r12.f2499i)) - 1;
        if ((r8 instanceof d2) == false) goto L10;
        r10.add(r8);
    L10:
        c0 r14 = new c0(r13, 0, r8);
        D(true);
        H(r14);
    }

    public final boolean f(boolean r8) {
        Object r9 = A();
        if ((r9 instanceof Boolean) == true) goto L5;
    L8:
        e0(Boolean.valueOf(r8));
        return true;
    L5:
        if (r8 != ((Boolean) r9).booleanValue()) goto L8;
        return false;
    }

    public final int f0(int r8) {
        if (r8 >= 0) goto L10;
        HashMap r9 = this.f2443o;
        if (r9 == null) goto L8;
        Integer r10 = (Integer) r9.get(Integer.valueOf(r8));
        if (r10 == null) goto L8;
        return r10.intValue();
    L8:
        return 0;
    L10:
        int[] r11 = this.f2442n;
        if (r11 == null) goto L16;
        int r12 = r11[r8];
        if (r12 < 0) goto L16;
        return r12;
    L16:
        return e0.k(this.D.f2492b, r8);
    }

    public final boolean g(Object r8) {
        if (A() == r8) goto L5;
        e0(r8);
        return true;
    L5:
        return false;
    }

    public final void g0() {
        if (this.f2445q == false) goto L14;
        this.f2445q = false;
        if ((!this.L) == false) goto L12;
        h2 r8 = this.D;
        Object r9 = r8.h(r8.f2499i);
        b(r9);
        if (this.f2452x == true) goto L9;
        return;
    L9:
        if ((r9 instanceof j) == false) goto L17;
        w r10 = w.f2647u;
        E();
        B();
        H(r10);
        return;
    L17:
        return;
    L12:
        e0.q("useNode() called while inserting".toString());
        throw null;
    L14:
        e0.q("A call to createNode(), emitNode() or useNode() expected was not expected".toString());
        throw null;
    }

    public final void h() {
        this.f2437i = null;
        this.f2438j = 0;
        this.f2440l = 0;
        this.P = 0;
        this.M = 0;
        this.f2445q = false;
        this.Q = false;
        this.S.f2387c = 0;
        this.B.f2608a.clear();
        this.f2442n = null;
        this.f2443o = null;
    }

    public final void i(d0.b r8, j0.b r9) {
        v4.d.m(r8, "invalidationsRequested");
        if (this.f2433e.isEmpty() == false) goto L6;
        n(r8, r9);
        return;
    L6:
        e0.q("Expected applyChanges() to have been called".toString());
        throw null;
    }

    public final int j(int r8, int r9, int r10) {
        if (r8 == r9) goto L28;
        h2 r11 = this.D;
        boolean r12 = e0.h(r11.f2492b, r8);
        int[] r13 = r11.f2492b;
        if (r12 == false) goto L13;
        Object r14 = r11.i(r13, r8);
        if (r14 != null) goto L9;
        int r15 = 0;
    L23:
        if (r15 != 126665345) goto L26;
        return r15;
    L26:
        return Integer.rotateLeft(j(e0.l(this.D.f2492b, r8), r9, r10), 3) ^ r15;
    L9:
        if ((r14 instanceof Enum) == false) goto L11;
        r15 = ((Enum) r14).ordinal();
        goto L23
    L11:
        r15 = r14.hashCode();
        goto L23
    L13:
        int r16 = r13[r8 * 5];
        if (r16 != 207) goto L21;
        Object r17 = r11.b(r13, r8);
        if (r17 == null) goto L21;
        if (v4.d.c(r17, l.f2533s) == true) goto L21;
        r16 = r17.hashCode();
    L21:
        r15 = r16;
        goto L23
    L28:
        return r10;
    }

    public final Object k(s1 r11) {
        v4.d.m(r11, "key");
        e0.e r8 = this.H;
        if (r8 != null) goto L39;
        int r9 = this.D.f2499i;
        boolean r10 = this.L;
        l1 r12 = e0.f2460c;
        if (r10 == false) goto L27;
        if (this.G == false) goto L27;
        int r13 = this.F.f2555s;
    L10:
        if (r13 <= 0) goto L27;
        l2 r14 = this.F;
        if (r14.f2538b[r14.p(r13) * 5] != 202) goto L25;
        l2 r15 = this.F;
        int r16 = r15.p(r13);
        if (e0.h(r15.f2538b, r16) == false) goto L16;
        Object[] r17 = r15.f2539c;
        int[] r18 = r15.f2538b;
        int r19 = r16 * 5;
        Object r20 = r17[e0.s(r18[r19 + 1] >> 30) + r18[r19 + 4]];
    L18:
        if (v4.d.c(r20, r12) == false) goto L25;
        l2 r21 = this.F;
        int r22 = r21.p(r13);
        if (e0.g(r21.f2538b, r22) == false) goto L22;
        Object r23 = r21.f2539c[r21.d(r21.f2538b, r22)];
    L23:
        v4.d.k(r23, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
        r8 = (e0.e) r23;
    L24:
        this.H = r8;
        goto L39
    L22:
        r23 = l.f2533s;
        goto L23
    L16:
        r20 = null;
    L25:
        l2 r24 = this.F;
        r13 = r24.y(r24.f2538b, r13);
    L27:
        if (this.D.f2493c <= 0) goto L38;
    L28:
        if (r9 <= 0) goto L38;
        h2 r25 = this.D;
        int[] r26 = r25.f2492b;
        if (r26[r9 * 5] != 202) goto L37;
        if (v4.d.c(r25.i(r26, r9), r12) == false) goto L37;
        e0.e r27 = (e0.e) ((SparseArray) this.f2449u.f3661t).get(r9);
        if (r27 != null) goto L36;
        h2 r28 = this.D;
        Object r29 = r28.b(r28.f2492b, r9);
        v4.d.k(r29, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
        r27 = (e0.e) r29;
    L36:
        this.H = r27;
        r8 = r27;
    L37:
        r9 = e0.l(this.D.f2492b, r9);
    L38:
        r8 = this.f2448t;
    L39:
        v4.d.m(r8, "<this>");
        if (r8.containsKey(r11) == false) goto L45;
        s2 r110 = (s2) r8.get(r11);
        if (r110 != null) goto L55;
        return null;
    L55:
        return r110.getValue();
    L45:
        return r11.f2535a.f2484s.getValue();
    }

    public final void l(i7.a r8) {
        v4.d.m(r8, "factory");
        if (this.f2445q == false) goto L10;
        this.f2445q = false;
        if (this.L == false) goto L8;
        a1 r9 = this.f2439k;
        int r10 = r9.f2386b[r9.f2387c - 1];
        l2 r11 = this.F;
        d r12 = r11.b(r11.f2555s);
        this.f2440l++;
        this.K.add(new q(r8, r12, r10));
        b(new c0(r10, 1, r12));
        return;
    L8:
        e0.q("createNode() can only be called when inserting".toString());
        throw null;
    L10:
        e0.q("A call to createNode(), emitNode() or useNode() expected was not expected".toString());
        throw null;
    }

    public final void m() {
        Trace.beginSection("Compose:Composer.dispose");
        l(this);     // Catch: Throwable -> L6
        this.B.f2608a.clear();     // Catch: Throwable -> L6
        this.f2446r.clear();     // Catch: Throwable -> L6
        this.f2433e.clear();     // Catch: Throwable -> L6
        ((SparseArray) this.f2449u.f3661t).clear();     // Catch: Throwable -> L6
        clear();     // Catch: Throwable -> L6
        Trace.endSection();
        return;
    L6:
        th = move-exception;
        Trace.endSection();
        throw th;
    }

    public final void n(d0.b r10, j0.b r11) {
        int r8 = 1;
        if ((!this.C) == false) goto L35;
        Trace.beginSection("Compose:recompose");
        this.A = l0.o.i().d();     // Catch: Throwable -> L13
        ((SparseArray) this.f2449u.f3661t).clear();     // Catch: Throwable -> L13
        int r9 = r10.f3792a;     // Catch: Throwable -> L13
        int r12 = 0;
        int r13 = 0;
    L7:
        ArrayList r14 = this.f2446r;
        if (r13 >= r9) goto L18;
        Object r15 = ((Object[]) r10.f3793b)[r13];     // Catch: Throwable -> L13
        v4.d.k(r15, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.IdentityArrayMap");     // Catch: Throwable -> L13
        d0.c r16 = (d0.c) ((Object[]) r10.f3794c)[r13];     // Catch: Throwable -> L13
        u1 r17 = (u1) r15;     // Catch: Throwable -> L13
        d r18 = r17.f2631c;     // Catch: Throwable -> L13
        if (r18 == null) goto L15;
        r14.add(new b1(r17, r18.f2428a, r16));     // Catch: Throwable -> L13
        r13 = r13 + 1;
        goto L7
    L15:
        Trace.endSection();
        return;
    L18:
        if (r14.size() <= 1) goto L20;
        z6.l.z0(r14, new v(r12));     // Catch: Throwable -> L13
    L20:
        this.f2438j = 0;     // Catch: Throwable -> L13
        this.C = true;     // Catch: Throwable -> L13
        X();     // Catch: Throwable -> L25
        Object r19 = A();     // Catch: Throwable -> L25
        if (r19 == r11) goto L27;
        if (r11 == null) goto L27;
        e0(r11);     // Catch: Throwable -> L25
    L27:
        e0.A(new u(this, r12), new u(this, r8), new v.o(r11, this, r19, r8));     // Catch: Throwable -> L25
        t();     // Catch: Throwable -> L25
        this.C = false;     // Catch: Throwable -> L13
        r14.clear();     // Catch: Throwable -> L13
        Trace.endSection();
        return;
    L25:
        th = move-exception;
        this.C = false;     // Catch: Throwable -> L13
        r14.clear();     // Catch: Throwable -> L13
        a();     // Catch: Throwable -> L13
        throw th;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        Trace.endSection();
        throw th;
    L35:
        e0.q("Reentrant composition is not supported".toString());
        throw null;
    }

    public final void o(int r8, int r9) {
        if (r8 <= 0) goto L8;
        if (r8 == r9) goto L9;
        o(e0.l(this.D.f2492b, r8), r9);
        if (e0.i(this.D.f2492b, r8) == false) goto L10;
        Object r10 = h(r8);
        b(r10);
        return;
    L10:
        return;
    L9:
        return;
    }

    public final void p() {
        if (this.f2453y < 0) goto L5;
        boolean r8 = true;
    L6:
        this.f2452x = r8;
        return;
    L5:
        r8 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v54 */
    public final void q(boolean r24) {
        if (this.L == false) goto L13;
        l2 r8 = this.F;
        int r9 = r8.f2555s;
        int r10 = r8.f2538b[r8.p(r9) * 5];
        l2 r11 = this.F;
        int r12 = r11.p(r9);
        if (e0.h(r11.f2538b, r12) == false) goto L7;
        Object[] r13 = r11.f2539c;
        int[] r14 = r11.f2538b;
        int r15 = r12 * 5;
        Object r16 = r13[e0.s(r14[r15 + 1] >> 30) + r14[r15 + 4]];
    L8:
        l2 r17 = this.F;
        int r18 = r17.p(r9);
        if (e0.g(r17.f2538b, r18) == false) goto L11;
        Object r19 = r17.f2539c[r17.d(r17.f2538b, r18)];
    L12:
        a0(r16, r10, r19);
    L14:
        int r20 = this.f2440l;
        q1 r21 = this.f2437i;
        ArrayList r22 = this.f2446r;
        if (r21 == null) goto L92;
        List r23 = r21.f2590a;
        if (r23.size() <= 0) goto L92;
        ArrayList r25 = r21.f2593d;
        v4.d.m(r25, "<this>");
        HashSet r26 = new HashSet(r25.size());
        int r110 = r25.size();
        int r111 = 0;
    L19:
        if (r111 >= r110) goto L21;
        r26.add(r25.get(r111));
        r111 = r111 + 1;
        goto L19
    L21:
        LinkedHashSet r112 = new LinkedHashSet();
        int r113 = r25.size();
        int r114 = r23.size();
        int r115 = 0;
        int r116 = 0;
        int r117 = 0;
    L22:
        if (r115 >= r114) goto L89;
        d1 r27 = (d1) r23.get(r115);
        boolean r118 = r26.contains(r27);
        int r28 = r21.f2591b;
        if (r118 == true) goto L29;
        J(r21.a(r27) + r28, r27.f2457d);
        int r29 = r27.f2456c;
        r21.b(r29, 0);
        h2 r30 = this.D;
        HashSet r119 = r26;
        this.P = r29 - (r30.f2497g - this.P);
        r30.j(r29);
        I();
        k();
        e0.m(r29, e0.f(this.D.f2492b, r29) + r29, r22);
    L26:
        r115 = r115 + 1;
    L27:
        r26 = r119;
        goto L22
    L29:
        r119 = r26;
        if (r112.contains(r27) == true) goto L26;
        if (r116 >= r113) goto L27;
        d1 r31 = (d1) r25.get(r116);
        HashMap r32 = r21.f2594e;
        if (r31 == r27) goto L83;
        int r33 = r21.a(r31);
        r112.add(r31);
        q1 r120 = r21;
        if (r33 == r117) goto L82;
        y0 r34 = (y0) r32.get(Integer.valueOf(r31.f2456c));
        if (r34 == null) goto L41;
        int r35 = r34.f2666c;
    L40:
        ArrayList r121 = r25;
        int r36 = r33 + r28;
        int r37 = r28 + r117;
        LinkedHashSet r210 = r112;
        if (r35 <= 0) goto L53;
        int r122 = this.X;
        int r211 = r113;
        if (r122 <= 0) goto L51;
        int r212 = r114;
        if (this.V == (r36 - r122)) goto L49;
    L52:
        C();
        this.V = r36;
        this.W = r37;
        this.X = r35;
    L55:
        if (r33 <= r117) goto L68;
        Collection r38 = r32.values();
        v4.d.l(r38, "groupInfos.values");
        Iterator r39 = r38.iterator();
    L58:
        if (r39.hasNext() == false) goto L84;
        y0 r40 = (y0) r39.next();
        int r123 = r40.f2665b;
        if (r33 <= r123) goto L62;
    L65:
        if (r117 > r123) goto L58;
        if (r123 >= r33) goto L58;
        int r124 = r123 + r35;
    L64:
        r40.f2665b = r124;
        goto L58
    L62:
        if (r123 >= (r33 + r35)) goto L65;
        r124 = (r123 - r33) + r117;
    L84:
        r116 = r116 + 1;
        v4.d.m(r31, "keyInfo");
        y0 r41 = (y0) r32.get(Integer.valueOf(r31.f2456c));
        if (r41 == null) goto L87;
        int r42 = r41.f2666c;
    L88:
        r117 = r117 + r42;
        r26 = r119;
        r21 = r120;
        r25 = r121;
        r112 = r210;
        r113 = r211;
        r114 = r212;
        goto L22
    L87:
        r42 = r31.f2457d;
        goto L88
    L68:
        if (r117 <= r33) goto L84;
        Collection r43 = r32.values();
        v4.d.l(r43, "groupInfos.values");
        Iterator r44 = r43.iterator();
    L71:
        if (r44.hasNext() == false) goto L84;
        y0 r45 = (y0) r44.next();
        int r125 = r45.f2665b;
        if (r33 > r125) goto L79;
        if (r125 >= (r33 + r35)) goto L79;
        int r126 = (r125 - r33) + r117;
    L77:
        r45.f2665b = r126;
    L79:
        if ((r33 + 1) > r125) goto L71;
        if (r125 >= r117) goto L71;
        r126 = r125 - r35;
        goto L77
    L49:
        if (this.W != (r37 - r122)) goto L52;
        this.X = r122 + r35;
        goto L55
    L51:
        r212 = r114;
        goto L52
    L53:
        r211 = r113;
        r212 = r114;
        goto L55
    L41:
        r35 = r31.f2457d;
        goto L40
    L82:
        r121 = r25;
        r210 = r112;
        r211 = r113;
        r212 = r114;
        goto L84
    L83:
        r120 = r21;
        r121 = r25;
        r210 = r112;
        r211 = r113;
        r212 = r114;
        r115 = r115 + 1;
        goto L84
    L89:
        C();
        if (r23.size() <= 0) goto L92;
        h2 r46 = this.D;
        this.P = r46.f2498h - (r46.f2497g - this.P);
        r46.l();
    L92:
        int r47 = this.f2438j;
    L93:
        h2 r48 = this.D;
        if (r48.f2500j > 0) goto L98;
        int r49 = r48.f2497g;
        if (r49 == r48.f2498h) goto L98;
        I();
        J(r47, k());
        e0.m(r49, this.D.f2497g, r22);
    L98:
        boolean r50 = this.L;
        a1 r51 = this.S;
        int r52 = -1;
        if (r50 == false) goto L145;
        ArrayList r53 = this.K;
        if (r24 == false) goto L103;
        r53.add(a());
        r20 = 1;
    L103:
        h2 r54 = this.D;
        int r55 = r54.f2500j;
        if (r55 <= 0) goto L144;
        r54.f2500j = r55 - 1;
        l2 r56 = this.F;
        int r57 = r56.f2555s;
        r56.j();
        if (this.D.f2500j > 0) goto L165;
        int r58 = -2;
        int r59 = (-2) - r57;
        k();
        f();
        d r60 = this.J;
        boolean r61 = r53.isEmpty();
        int r62 = 2;
        w r127 = w.z;
        if (r61 == false) goto L124;
        r.p1 r63 = new r.p1(this.E, 3, r60);
        D(false);
        h2 r64 = this.D;
        if (r64.f2493c <= 0) goto L123;
        int r65 = r64.f2499i;
        int r128 = r51.f2387c;
        if (r128 <= 0) goto L115;
        r58 = r51.f2386b[r128 - 1];
    L115:
        if (r58 == r65) goto L123;
        if (this.Q == false) goto L119;
    L121:
        if (r65 <= 0) goto L123;
        d r66 = r64.a(r65);
        r51.b(r65);
        b0 r67 = new b0(r62, r66);
        D(false);
        H(r67);
        goto L123
    L119:
        if (this.R == false) goto L121;
        D(false);
        H(r127);
        this.Q = true;
    L123:
        H(r63);
        ?? r68 = 0;
    L139:
        this.L = r68;
        if (this.f2431c.f2511t == 0) goto L165;
        b0(r59, r68);
        c0(r59, r20);
        goto L165
    L124:
        ArrayList r69 = z6.o.T0(r53);
        r53.clear();
        E();
        B();
        a0 r129 = new a0(this.E, r60, r69, 0);
        D(false);
        h2 r70 = this.D;
        if (r70.f2493c <= 0) goto L137;
        int r71 = r70.f2499i;
        int r72 = r51.f2387c;
        if (r72 <= 0) goto L129;
        r58 = r51.f2386b[r72 - 1];
    L129:
        if (r58 == r71) goto L137;
        if (this.Q == false) goto L133;
    L135:
        if (r71 <= 0) goto L137;
        d r73 = r70.a(r71);
        r51.b(r71);
        b0 r74 = new b0(r62, r73);
        boolean r75 = false;
        D(false);
        H(r74);
    L138:
        H(r129);
        r68 = r75;
        goto L139
    L133:
        if (this.R == false) goto L135;
        D(false);
        H(r127);
        this.Q = true;
    L137:
        r75 = false;
    L165:
        q1 r76 = (q1) a();
        if (r76 == null) goto L169;
        if (r50 == true) goto L169;
        r76.f2592c++;
    L169:
        this.f2437i = r76;
        this.f2438j = a() + r20;
        this.f2440l = a() + r20;
        return;
    L144:
        throw new IllegalArgumentException("Unbalanced begin/end empty".toString());
    L145:
        if (r24 == false) goto L147;
        K();
    L147:
        int r77 = this.D.f2499i;
        int r78 = r51.f2387c;
        if (r78 <= 0) goto L150;
        int r79 = r51.f2386b[r78 - 1];
    L151:
        if (r79 > r77) goto L153;
        boolean r80 = true;
    L154:
        if (r80 == false) goto L171;
        if (r78 <= 0) goto L157;
        r52 = r51.f2386b[r78 - 1];
    L157:
        if (r52 != r77) goto L159;
        r51.a();
        w r81 = w.f2648v;
        D(false);
        H(r81);
    L159:
        int r82 = this.D.f2499i;
        if (r20 == f0(r82)) goto L162;
        c0(r82, r20);
    L162:
        if (r24 == false) goto L164;
        r20 = 1;
    L164:
        d();
        C();
        goto L165
    L171:
        e0.q("Missed recording an endGroup".toString());
        throw null;
    L153:
        r80 = false;
        goto L154
    L150:
        r79 = -1;
        goto L151
    L11:
        r19 = l.f2533s;
        goto L12
    L7:
        r16 = null;
        goto L8
    L13:
        h2 r83 = this.D;
        int r84 = r83.f2499i;
        int[] r85 = r83.f2492b;
        int r86 = r85[r84 * 5];
        Object r87 = r83.i(r85, r84);
        h2 r88 = this.D;
        a0(r87, r86, r88.b(r88.f2492b, r84));
        goto L14
    }

    public final void r() {
        q(false);
        u1 r8 = v();
        if (r8 == null) goto L8;
        int r9 = r8.f2629a;
        if ((r9 & 1) == 0) goto L9;
        r8.f2629a = r9 | 2;
        return;
    L9:
        return;
    }

    public final u1 s() {
        r2 r8 = this.B;
        int r9 = 1;
        u1 r10 = null;
        if ((!r8.f2608a.isEmpty()) == false) goto L5;
        u1 r11 = (u1) r8.a();
    L6:
        if (r11 == null) goto L10;
        r11.f2629a &= -9;
    L10:
        if (r11 == null) goto L25;
        int r12 = this.A;
        d0.a r13 = r11.f2634f;
        if (r13 != null) goto L14;
    L22:
        r.k2 r14 = null;
    L23:
        if (r14 == null) goto L25;
        H(new r.p1(r14, r9, this));
        goto L25
    L14:
        if ((r11.f2629a & 16) != 0) goto L22;
        int r15 = r13.f3789a;
        int r16 = 0;
    L17:
        if (r16 >= r15) goto L22;
        v4.d.k(r13.f3790b[r16], "null cannot be cast to non-null type kotlin.Any");
        if (r13.f3791c[r16] != r12) goto L20;
        r16 = r16 + 1;
        goto L17
    L20:
        r14 = new r.k2(r12, 3, r11, r13);
    L25:
        if (r11 == null) goto L42;
        int r17 = r11.f2629a;
        if ((r17 & 16) != 0) goto L42;
        if ((1 & r17) != 0) goto L35;
        if (this.f2444p == false) goto L42;
    L35:
        if (r11.f2631c == null) goto L37;
    L41:
        r11.f2629a &= -5;
        r10 = r11;
        goto L42
    L37:
        if (this.L == false) goto L39;
        l2 r18 = this.F;
        d r19 = r18.b(r18.f2555s);
    L40:
        r11.f2631c = r19;
        goto L41
    L39:
        h2 r20 = this.D;
        r19 = r20.a(r20.f2499i);
    L42:
        q(false);
        return r10;
    L5:
        r11 = null;
        goto L6
    }

    public final void t() {
        q(false);
        b();
        q(false);
        if (this.Q == false) goto L5;
        w r8 = w.f2648v;
        D(false);
        H(r8);
        this.Q = false;
    L5:
        E();
        if (this.f2436h.f2608a.isEmpty() == true) goto L8;
        e0.q("Start/end imbalance".toString());
        throw null;
    L8:
        if (this.S.f2387c != 0) goto L11;
        h();
        c();
        return;
    L11:
        e0.q("Missed recording an endGroup()".toString());
        throw null;
    }

    public final void u(boolean r8, q1 r9) {
        b(this.f2437i);
        this.f2437i = r9;
        b(this.f2438j);
        if (r8 == false) goto L5;
        this.f2438j = 0;
    L5:
        b(this.f2440l);
        this.f2440l = 0;
    }

    public final u1 v() {
        if (this.z != 0) goto L7;
        r2 r8 = this.B;
        if ((!r8.f2608a.isEmpty()) == false) goto L7;
        ArrayList r9 = r8.f2608a;
        return (u1) r9.get(r9.size() - 1);
    L7:
        return null;
    }

    public final boolean w() {
        if (this.f2450v == true) goto L10;
        u1 r8 = v();
        if (r8 != null) goto L7;
    L9:
        return false;
    L7:
        if ((r8.f2629a & 4) == 0) goto L9;
    L10:
        return true;
    }

    public final boolean x() {
        if (this.L == false) goto L5;
    L14:
        return false;
    L5:
        if (this.f2452x == true) goto L14;
        if (this.f2450v == true) goto L14;
        u1 r8 = v();
        if (r8 == null) goto L14;
        if ((r8.f2629a & 8) != 0) goto L14;
        return true;
    }

    public final void y(ArrayList r8) {
        List r9 = this.f2434f;
        List r10 = this.f2433e;
        this.f2433e = r9;     // Catch: Throwable -> L8
        H(w.f2650x);     // Catch: Throwable -> L8
        if (r8.size() > 0) goto L10;
        H(w.f2646t);     // Catch: Throwable -> L8
        this.P = 0;     // Catch: Throwable -> L8
        this.f2433e = r10;
        return;
    L10:
        y6.e r11 = (y6.e) r8.get(0);     // Catch: Throwable -> L8
        a2.a.v(r11.f10885s);     // Catch: Throwable -> L8
        a2.a.v(r11.f10886t);     // Catch: Throwable -> L8
        throw null;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        this.f2433e = r10;
        throw th;
    }
}
