package b2;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f2281k = null;

    static {
        f2281k = new int[2];
    }

    public static void m(int[] r8, int r9, int r10, int r11, int r12, float r13, int r14) {
        int r15 = r10 - r9;
        int r16 = r12 - r11;
        if (r14 == (-1)) goto L9;
        if (r14 == 0) goto L8;
        if (r14 != 1) goto L19;
        r8[0] = r15;
        r8[1] = (int) ((r15 * r13) + 0.5f);
        return;
    L19:
        return;
    L8:
        r8[0] = (int) ((r16 * r13) + 0.5f);
        r8[1] = r16;
        return;
    L9:
        int r17 = (int) ((r16 * r13) + 0.5f);
        int r18 = (int) ((r15 / r13) + 0.5f);
        if (r17 > r15) goto L12;
        r8[0] = r17;
        r8[1] = r16;
        return;
    L12:
        if (r18 > r16) goto L18;
        r8[0] = r15;
        r8[1] = r18;
        return;
    }

    @Override // b2.d
    public final void a(d r24) {
        if (q.i.e(this.f2309j) == 3) goto L173;
        g r8 = this.f2304e;
        boolean r9 = r8.f2276j;
        f r10 = this.f2307h;
        f r11 = this.f2308i;
        if (r9 == true) goto L129;
        if (this.f2303d != 3) goto L129;
        a2.e r12 = this.f2301b;
        int r13 = r12.f198q;
        if (r13 == 2) goto L123;
        if (r13 != 3) goto L129;
        int r14 = r12.f199r;
        if (r14 == 0) goto L27;
        if (r14 == 3) goto L27;
        int r15 = r12.W;
        if (r15 == (-1)) goto L25;
        if (r15 == 0) goto L24;
        if (r15 == 1) goto L21;
        int r16 = 0;
    L26:
        r8.d(r16);
        goto L129
    L21:
        float r17 = r12.f175e.f2304e.f2273g;
    L22:
        float r18 = r17 * r12.V;
    L23:
        r16 = (int) (r18 + 0.5f);
        goto L26
    L24:
        r18 = r12.f175e.f2304e.f2273g / r12.V;
        goto L23
    L25:
        r17 = r12.f175e.f2304e.f2273g;
    L27:
        m r19 = r12.f175e;
        f r110 = r19.f2307h;
        f r20 = r19.f2308i;
        if (r12.H.f163f == null) goto L30;
        boolean r111 = true;
    L32:
        if (r12.I.f163f == null) goto L34;
        boolean r112 = true;
    L36:
        if (r12.J.f163f == null) goto L38;
        boolean r113 = true;
    L40:
        if (r12.K.f163f == null) goto L42;
        boolean r114 = true;
    L43:
        int r21 = r12.W;
        if (r111 == false) goto L81;
        if (r112 == false) goto L81;
        if (r113 == false) goto L81;
        if (r114 == false) goto L81;
        float r22 = r12.V;
        boolean r115 = r110.f2276j;
        int[] r116 = f2281k;
        if (r115 == true) goto L51;
    L59:
        boolean r117 = r10.f2276j;
        ArrayList r118 = r110.f2278l;
        if (r117 == false) goto L71;
        if (r11.f2276j == false) goto L71;
        if (r110.f2269c == true) goto L66;
        return;
    L66:
        if (r20.f2269c == false) goto L177;
        m(r116, r10.f2273g + r10.f2272f, r11.f2273g - r11.f2272f, ((f) r118.get(0)).f2273g + r110.f2272f, ((f) r20.f2278l.get(0)).f2273g - r20.f2272f, r22, r21);
        r8.d(r116[0]);
        d(r116[1]);
        goto L71
    L177:
        return;
    L71:
        if (r10.f2269c == true) goto L73;
        return;
    L73:
        if (r11.f2269c == true) goto L75;
        return;
    L75:
        if (r110.f2269c == true) goto L77;
        return;
    L77:
        if (r20.f2269c == false) goto L180;
        m(r116, ((f) r10.f2278l.get(0)).f2273g + r10.f2272f, ((f) r11.f2278l.get(0)).f2273g - r11.f2272f, ((f) r118.get(0)).f2273g + r110.f2272f, ((f) r20.f2278l.get(0)).f2273g - r20.f2272f, r22, r21);
        r8.d(r116[0]);
        d(r116[1]);
        goto L129
    L180:
        return;
    L51:
        if (r20.f2276j == false) goto L59;
        if (r10.f2269c == true) goto L55;
        return;
    L55:
        if (r11.f2269c == false) goto L176;
        m(r116, ((f) r10.f2278l.get(0)).f2273g + r10.f2272f, ((f) r11.f2278l.get(0)).f2273g - r11.f2272f, r110.f2273g + r110.f2272f, r20.f2273g - r20.f2272f, r22, r21);
        r8.d(r116[0]);
        d(r116[1]);
        return;
    L176:
        return;
    L81:
        if (r111 == false) goto L102;
        if (r113 == false) goto L102;
        if (r10.f2269c == true) goto L86;
        return;
    L86:
        if (r11.f2269c == false) goto L181;
        float r23 = r12.V;
        int r25 = ((f) r10.f2278l.get(0)).f2273g + r10.f2272f;
        int r119 = ((f) r11.f2278l.get(0)).f2273g - r11.f2272f;
        if (r21 == (-1)) goto L98;
        if (r21 == 0) goto L98;
        if (r21 != 1) goto L129;
        int r26 = g(r119 - r25, 0);
        int r27 = (int) ((r26 / r23) + 0.5f);
        int r120 = g(r27, 1);
        if (r27 == r120) goto L97;
        float r28 = r120 * r23;
    L96:
        r26 = (int) (r28 + 0.5f);
    L97:
        r8.d(r26);
        d(r120);
    L98:
        r26 = g(r119 - r25, 0);
        int r29 = (int) ((r26 * r23) + 0.5f);
        r120 = g(r29, 1);
        if (r29 == r120) goto L97;
        r28 = r120 / r23;
        goto L96
    L181:
        return;
    L102:
        if (r112 == false) goto L129;
        if (r114 == false) goto L129;
        if (r110.f2269c == true) goto L107;
        return;
    L107:
        if (r20.f2269c == false) goto L182;
        float r30 = r12.V;
        int r121 = ((f) r110.f2278l.get(0)).f2273g + r110.f2272f;
        int r122 = ((f) r20.f2278l.get(0)).f2273g - r20.f2272f;
        if (r21 == (-1)) goto L119;
        if (r21 == 0) goto L114;
        if (r21 == 1) goto L119;
    L114:
        int r31 = g(r122 - r121, 1);
        int r32 = (int) ((r31 * r30) + 0.5f);
        int r123 = g(r32, 0);
        if (r32 == r123) goto L118;
        float r33 = r123 / r30;
    L117:
        r31 = (int) (r33 + 0.5f);
    L118:
        r8.d(r123);
        d(r31);
    L119:
        r31 = g(r122 - r121, 1);
        int r34 = (int) ((r31 / r30) + 0.5f);
        r123 = g(r34, 0);
        if (r34 == r123) goto L118;
        r33 = r123 * r30;
        goto L117
    L182:
        return;
    L42:
        r114 = false;
        goto L43
    L38:
        r113 = false;
        goto L40
    L34:
        r112 = false;
        goto L36
    L30:
        r111 = false;
        goto L32
    L123:
        a2.e r35 = r12.S;
        if (r35 == null) goto L129;
        g r36 = r35.f173d.f2304e;
        if (r36.f2276j == false) goto L129;
        r8.d((int) ((r36.f2273g * r12.f203v) + 0.5f));
    L129:
        if (r10.f2269c == true) goto L131;
        return;
    L131:
        if (r11.f2269c == true) goto L134;
        return;
    L134:
        if (r10.f2276j == false) goto L141;
        if (r11.f2276j == false) goto L141;
        if (r8.f2276j == false) goto L141;
        return;
    L141:
        if (r8.f2276j == true) goto L151;
        if (this.f2303d != 3) goto L151;
        a2.e r37 = this.f2301b;
        if (r37.f198q != 0) goto L151;
        if (r37.v() == true) goto L151;
        f r38 = (f) r10.f2278l.get(0);
        f r39 = (f) r11.f2278l.get(0);
        int r40 = r38.f2273g + r10.f2272f;
        int r41 = r39.f2273g + r11.f2272f;
        r10.d(r40);
        r11.d(r41);
        r8.d(r41 - r40);
        return;
    L151:
        if (r8.f2276j == true) goto L165;
        if (this.f2303d != 3) goto L165;
        if (this.f2300a != 1) goto L165;
        if (r10.f2278l.size() <= 0) goto L165;
        if (r11.f2278l.size() <= 0) goto L165;
        f r42 = (f) r10.f2278l.get(0);
        f r43 = (f) r11.f2278l.get(0);
        int r44 = Math.min((r43.f2273g + r11.f2272f) - (r42.f2273g + r10.f2272f), r8.f2279m);
        a2.e r45 = this.f2301b;
        int r46 = r45.f202u;
        int r47 = Math.max(r45.f201t, r44);
        if (r46 <= 0) goto L163;
        r47 = Math.min(r46, r47);
    L163:
        r8.d(r47);
    L165:
        if (r8.f2276j == true) goto L167;
        return;
    L167:
        f r48 = (f) r10.f2278l.get(0);
        f r49 = (f) r11.f2278l.get(0);
        int r50 = r48.f2273g;
        int r51 = r10.f2272f + r50;
        int r52 = r49.f2273g;
        int r124 = r11.f2272f + r52;
        float r125 = this.f2301b.f172c0;
        if (r48 != r49) goto L170;
        r125 = 0.5f;
    L171:
        r10.d((int) ((((r52 - r50) - r8.f2273g) * r125) + (r50 + 0.5f)));
        r11.d(r10.f2273g + r8.f2273g);
        return;
    L170:
        r50 = r51;
        r52 = r124;
        goto L171
    L173:
        a2.e r53 = this.f2301b;
        l(r53.H, r53.J, 0);
    }

    @Override // b2.p
    public final void d() {
        a2.e r8 = this.f2301b;
        boolean r9 = r8.f167a;
        g r10 = this.f2304e;
        if (r9 == false) goto L5;
        r10.d(r8.o());
    L5:
        boolean r11 = r10.f2276j;
        f r12 = this.f2308i;
        f r13 = this.f2307h;
        if (r11 == true) goto L20;
        a2.e r14 = this.f2301b;
        int r15 = r14.f196o0[0];
        this.f2303d = r15;
        if (r15 == 3) goto L29;
        if (r15 != 4) goto L17;
        a2.e r16 = r14.S;
        if (r16 == null) goto L17;
        int r17 = r16.f196o0[0];
        if (r17 == 1) goto L15;
        if (r17 != 4) goto L17;
    L15:
        int r18 = (r16.o() - e()) - e();
        p.b(r13, r16.f173d.f2307h, e());
        p.b(r12, r16.f173d.f2308i, -e());
        r10.d(r18);
        return;
    L17:
        if (r15 != 1) goto L29;
        r10.d(r14.o());
    L29:
        if (r10.f2276j == false) goto L65;
        a2.e r19 = this.f2301b;
        if (r19.f167a == false) goto L65;
        a2.d[] r20 = r19.P;
        a2.d r21 = r20[0];
        a2.d r22 = r21.f163f;
        if (r22 != null) goto L35;
    L47:
        if (r22 == null) goto L51;
        f r23 = p.h(r21);
        if (r23 == null) goto L116;
        p.b(r13, r23, this.f2301b.P[0].e());
    L63:
        p.b(r12, r13, r10.f2273g);
        return;
    L116:
        return;
    L51:
        a2.d r24 = r20[1];
        if (r24.f163f == null) goto L57;
        f r25 = p.h(r24);
        if (r25 == null) goto L117;
        p.b(r12, r25, -this.f2301b.P[1].e());
        p.b(r13, r12, -r10.f2273g);
        return;
    L117:
        return;
    L57:
        if ((r19 instanceof a2.j) == false) goto L59;
        return;
    L59:
        if (r19.S != null) goto L61;
        return;
    L61:
        if (r19.j(7).f163f != null) goto L121;
        a2.e r26 = this.f2301b;
        p.b(r13, r26.S.f173d.f2307h, r26.p());
        goto L63
    L121:
        return;
    L35:
        if (r20[1].f163f == null) goto L47;
        if (r19.v() == false) goto L40;
        r13.f2272f = this.f2301b.P[0].e();
        a2.d r27 = this.f2301b.P[1];
    L39:
        r12.f2272f = -r27.e();
        return;
    L40:
        f r28 = p.h(this.f2301b.P[0]);
        if (r28 == null) goto L43;
        p.b(r13, r28, this.f2301b.P[0].e());
    L43:
        f r29 = p.h(this.f2301b.P[1]);
        if (r29 == null) goto L46;
        p.b(r12, r29, -this.f2301b.P[1].e());
    L46:
        r13.f2268b = true;
        r12.f2268b = true;
        return;
    L65:
        if (this.f2303d != 3) goto L85;
        a2.e r30 = this.f2301b;
        int r31 = r30.f198q;
        if (r31 == 2) goto L81;
        if (r31 != 3) goto L85;
        if (r30.f199r != 3) goto L80;
        r13.f2267a = this;
        r12.f2267a = this;
        m r32 = r30.f175e;
        r32.f2307h.f2267a = this;
        r32.f2308i.f2267a = this;
        r10.f2267a = this;
        if (r30.w() == false) goto L77;
        r10.f2278l.add(this.f2301b.f175e.f2304e);
        this.f2301b.f175e.f2304e.f2277k.add(r10);
        m r33 = this.f2301b.f175e;
        r33.f2304e.f2267a = this;
        r10.f2278l.add(r33.f2307h);
        r10.f2278l.add(this.f2301b.f175e.f2308i);
        this.f2301b.f175e.f2307h.f2277k.add(r10);
        ArrayList r34 = this.f2301b.f175e.f2308i.f2277k;
    L75:
        r34.add(r10);
        goto L85
    L77:
        if (this.f2301b.v() == false) goto L79;
        this.f2301b.f175e.f2304e.f2278l.add(r10);
        r10.f2277k.add(this.f2301b.f175e.f2304e);
        goto L85
    L79:
        r34 = this.f2301b.f175e.f2304e.f2278l;
        goto L75
    L80:
        g r35 = r30.f175e.f2304e;
        r10.f2278l.add(r35);
        r35.f2277k.add(r10);
        this.f2301b.f175e.f2307h.f2277k.add(r10);
        this.f2301b.f175e.f2308i.f2277k.add(r10);
        r10.f2268b = true;
        r10.f2277k.add(r13);
        r10.f2277k.add(r12);
        r13.f2278l.add(r10);
        r34 = r12.f2278l;
        goto L75
    L81:
        a2.e r36 = r30.S;
        if (r36 == null) goto L85;
        g r37 = r36.f175e.f2304e;
        r10.f2278l.add(r37);
        r37.f2277k.add(r10);
        r10.f2268b = true;
        r10.f2277k.add(r13);
        r10.f2277k.add(r12);
    L85:
        a2.e r38 = this.f2301b;
        a2.d[] r39 = r38.P;
        a2.d r40 = r39[0];
        a2.d r41 = r40.f163f;
        if (r41 != null) goto L88;
    L98:
        if (r41 == null) goto L102;
        f r42 = p.h(r40);
        if (r42 == null) goto L124;
        p.b(r13, r42, this.f2301b.P[0].e());
    L112:
        c(r12, r13, 1, r10);
        return;
    L124:
        return;
    L102:
        a2.d r43 = r39[1];
        if (r43.f163f == null) goto L108;
        f r44 = p.h(r43);
        if (r44 == null) goto L125;
        p.b(r12, r44, -this.f2301b.P[1].e());
        c(r13, r12, -1, r10);
        return;
    L125:
        return;
    L108:
        if ((r38 instanceof a2.j) == true) goto L127;
        a2.e r45 = r38.S;
        if (r45 == null) goto L128;
        p.b(r13, r45.f173d.f2307h, r38.p());
        goto L112
    L128:
        return;
    L127:
        return;
    L88:
        if (r39[1].f163f == null) goto L98;
        if (r38.v() == false) goto L92;
        r13.f2272f = this.f2301b.P[0].e();
        r27 = this.f2301b.P[1];
        goto L39
    L92:
        f r46 = p.h(this.f2301b.P[0]);
        f r47 = p.h(this.f2301b.P[1]);
        if (r46 == null) goto L95;
        r46.b(this);
    L95:
        if (r47 == null) goto L97;
        r47.b(this);
    L97:
        this.f2309j = 4;
        return;
    L20:
        if (this.f2303d != 4) goto L29;
        a2.e r48 = this.f2301b;
        a2.e r49 = r48.S;
        if (r49 == null) goto L29;
        int r50 = r49.f196o0[0];
        if (r50 == 1) goto L26;
        if (r50 != 4) goto L29;
    L26:
        p.b(r13, r49.f173d.f2307h, r48.H.e());
        p.b(r12, r49.f173d.f2308i, -e());
    }

    @Override // b2.p
    public final void e() {
        f r8 = this.f2307h;
        if (r8.f2276j == false) goto L6;
        a2.e r9 = this.f2301b;
        r9.X = r8.f2273g;
        return;
    }

    @Override // b2.p
    public final void f() {
        this.f2302c = null;
        c();
        c();
        c();
        this.f2306g = false;
    }

    @Override // b2.p
    public final boolean k() {
        if (this.f2303d == 3) goto L5;
        return true;
    L5:
        if (this.f2301b.f198q != 0) goto L7;
        return true;
    L7:
        return false;
    }

    public final void n() {
        this.f2306g = false;
        f r8 = this.f2307h;
        r8.c();
        r8.f2276j = false;
        f r9 = this.f2308i;
        r9.c();
        r9.f2276j = false;
        this.f2304e.f2276j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f2301b.f180g0;
    }
}
