package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class e7 implements n7 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f2813m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Unsafe f2814n = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f2815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f2816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c7 f2819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f2820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g7 f2823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o6 f2824j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s7 f2825k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z6 f2826l;

    static {
        f2813m = new int[0];
        f2814n = y7.j();
    }

    public e7(int[] r8, Object[] r9, int r10, int r11, c7 r12, int[] r13, int r14, int r15, g7 r16, o6 r17, s7 r18, u5 r19, z6 r110) {
        this.f2815a = r8;
        this.f2816b = r9;
        this.f2817c = r10;
        this.f2818d = r11;
        boolean r20 = r12 instanceof c6;
        this.f2820f = r13;
        this.f2821g = r14;
        this.f2822h = r15;
        this.f2823i = r16;
        this.f2824j = r17;
        this.f2825k = r18;
        this.f2819e = r12;
        this.f2826l = r110;
    }

    public static long B(long r8, Object r9) {
        return ((Long) y7.r(r8, r9)).longValue();
    }

    public static boolean F(Object r8) {
        if (r8 != null) goto L6;
        return false;
    L6:
        if ((r8 instanceof c6) == true) goto L8;
        return true;
    L8:
        return ((c6) r8).q();
    }

    public static e7 l(b7 r33, g7 r34, o6 r35, s7 r36, u5 r37, z6 r38) {
        if ((r33 instanceof m7) == false) goto L206;
        m7 r8 = (m7) r33;
        String r9 = r8.c();
        int r10 = r9.length();
        char r11 = 55296;
        if (r9.charAt(0) < 55296) goto L10;
        int r12 = 1;
    L7:
        int r13 = r12 + 1;
        if (r9.charAt(r12) < 55296) goto L11;
        r12 = r13;
    L11:
        int r14 = r13 + 1;
        int r15 = r9.charAt(r13);
        if (r15 < 55296) goto L18;
        int r16 = r15 & 8191;
        int r17 = 13;
    L14:
        int r18 = r14 + 1;
        char r19 = r9.charAt(r14);
        if (r19 < 55296) goto L17;
        r16 = r16 | ((r19 & 8191) << r17);
        r17 = r17 + 13;
        r14 = r18;
        goto L14
    L17:
        r15 = r16 | (r19 << r17);
        r14 = r18;
    L18:
        if (r15 != 0) goto L20;
        int[] r110 = f2813m;
        int r20 = 0;
        int r21 = 0;
        int r111 = 0;
        int r112 = 0;
        int r113 = 0;
        int r114 = 0;
        int r115 = 0;
    L77:
        Object[] r116 = r8.d();
        Class<?> r22 = r8.a().getClass();
        int[] r23 = new int[r111 * 3];
        Object[] r117 = new Object[r111 << 1];
        int r118 = r115 + r112;
        int r24 = r115;
        int r25 = r118;
        int r119 = 0;
        int r120 = 0;
    L78:
        if (r14 >= r10) goto L205;
        int r26 = r14 + 1;
        int r27 = r9.charAt(r14);
        if (r27 < r11) goto L86;
        int r28 = r27 & 8191;
        int r29 = r26;
        int r210 = 13;
    L82:
        int r211 = r29 + 1;
        char r30 = r9.charAt(r29);
        if (r30 < r11) goto L85;
        r28 = r28 | ((r30 & 8191) << r210);
        r210 = r210 + 13;
        r29 = r211;
        goto L82
    L85:
        r27 = r28 | (r30 << r210);
        int r31 = r211;
    L87:
        int r212 = r31 + 1;
        int r32 = r9.charAt(r31);
        if (r32 < r11) goto L94;
        int r39 = r32 & 8191;
        int r40 = r212;
        int r213 = 13;
    L90:
        int r214 = r40 + 1;
        char r41 = r9.charAt(r40);
        int r215 = r10;
        if (r41 < 55296) goto L93;
        r39 = r39 | ((r41 & 8191) << r213);
        r213 = r213 + 13;
        r40 = r214;
        r10 = r215;
        goto L90
    L93:
        r32 = r39 | (r41 << r213);
        int r42 = r214;
    L95:
        int r43 = r32 & 255;
        int r216 = r114;
        if ((r32 & 1024) == 0) goto L98;
        r110[r120] = r119;
        r120 = r120 + 1;
    L98:
        Unsafe r121 = f2814n;
        int r217 = r113;
        if (r43 < 51) goto L134;
        int r122 = r42 + 1;
        int r44 = r9.charAt(r42);
        if (r44 < 55296) goto L107;
        int r45 = r44 & 8191;
        int r123 = r122;
        int r218 = 13;
    L103:
        int r310 = r123 + 1;
        char r124 = r9.charAt(r123);
        int r311 = r27;
        if (r124 < 55296) goto L106;
        r45 = r45 | ((r124 & 8191) << r218);
        r218 = r218 + 13;
        r123 = r310;
        r27 = r311;
        goto L103
    L106:
        r44 = r45 | (r124 << r218);
        int r125 = r310;
    L108:
        int r46 = r43 - 51;
        int r219 = r125;
        if (r46 != 9) goto L111;
    L112:
        int r126 = 1;
        int r220 = r21 + 1;
        r117[((r119 / 3) << 1) + 1] = r116[r21];
    L120:
        r21 = r220;
    L123:
        int r47 = r44 << r126;
        Object r48 = r116[r47];
        if ((r48 instanceof Field) == false) goto L127;
        Field r49 = (Field) r48;
    L126:
        int[] r127 = r23;
        int r221 = r21;
        int r50 = (int) r121.objectFieldOffset(r49);
        int r51 = r47 + 1;
        Object r52 = r116[r51];
        if ((r52 instanceof Field) == false) goto L131;
        Field r53 = (Field) r52;
    L132:
        int r54 = (int) r121.objectFieldOffset(r53);
        int r222 = r219;
        int r55 = 0;
        int[] r223 = r127;
        int r312 = r221;
        m7 r224 = r8;
    L133:
        int r56 = r312;
        int r128 = r119 + 1;
        r223[r119] = r311;
        int r129 = r119 + 2;
        if ((r32 & 512) == 0) goto L194;
        int r57 = 536870912;
    L196:
        if ((r32 & 256) == 0) goto L198;
        int r58 = 268435456;
    L199:
        int r59 = r58 | r57;
        if ((r32 & 2048) == 0) goto L202;
        int r60 = Integer.MIN_VALUE;
    L203:
        r223[r128] = ((r59 | r60) | (r43 << 20)) | r50;
        r119 = r119 + 3;
        r223[r129] = (r55 << 20) | r54;
        r114 = r216;
        r14 = r222;
        r23 = r223;
        r10 = r215;
        r8 = r224;
        r21 = r56;
        r113 = r217;
        r11 = 55296;
        goto L78
    L202:
        r60 = 0;
        goto L203
    L198:
        r58 = 0;
        goto L199
    L194:
        r57 = 0;
        goto L196
    L131:
        r53 = o(r22, (String) r52);
        r116[r51] = r53;
        goto L132
    L127:
        r49 = o(r22, (String) r48);
        r116[r47] = r49;
        goto L126
    L111:
        if (r46 == 17) goto L112;
        if (r46 != 12) goto L121;
        r126 = 1;
        if (q.i.c(r8.b(), 1) == false) goto L118;
    L119:
        r220 = r21 + 1;
        r117[((r119 / 3) << 1) + 1] = r116[r21];
        goto L120
    L118:
        if ((r32 & 2048) == 0) goto L123;
    L121:
        r126 = 1;
        goto L123
    L107:
        r311 = r27;
        r125 = r122;
        goto L108
    L134:
        r311 = r27;
        int[] r130 = r23;
        int r61 = r21 + 1;
        Field r62 = o(r22, (String) r116[r21]);
        r223 = r130;
        if (r43 != 9) goto L137;
    L138:
        r224 = r8;
        r117[((r119 / 3) << 1) + 1] = r62.getType();
    L166:
        int r63 = (int) r121.objectFieldOffset(r62);
        if ((r32 & 4096) != 0) goto L169;
    L184:
        r54 = 1048575;
        r222 = r42;
        r55 = 0;
    L186:
        if (r43 >= 18) goto L188;
    L190:
        r312 = r61;
        r50 = r63;
        goto L133
    L188:
        if (r43 > 49) goto L190;
        r110[r25] = r63;
        r25 = r25 + 1;
        goto L190
    L169:
        if (r43 > 17) goto L184;
        int r64 = r42 + 1;
        int r65 = r9.charAt(r42);
        if (r65 < 55296) goto L178;
        int r66 = r65 & 8191;
        int r131 = 13;
    L173:
        r222 = r64 + 1;
        char r67 = r9.charAt(r64);
        if (r67 < 55296) goto L176;
        r66 = r66 | ((r67 & 8191) << r131);
        r131 = r131 + 13;
        r64 = r222;
        goto L173
    L176:
        r65 = r66 | (r67 << r131);
    L179:
        int r225 = (r65 / 32) + (r20 << 1);
        Object r132 = r116[r225];
        if ((r132 instanceof Field) == false) goto L182;
        Field r133 = (Field) r132;
    L183:
        r54 = (int) r121.objectFieldOffset(r133);
        r55 = r65 % 32;
        goto L186
    L182:
        r133 = o(r22, (String) r132);
        r116[r225] = r133;
        goto L183
    L178:
        r222 = r64;
        goto L179
    L137:
        if (r43 == 17) goto L138;
        if (r43 != 27) goto L142;
    L143:
        r224 = r8;
        int r68 = r21 + 2;
        r117[((r119 / 3) << 1) + 1] = r116[r61];
    L163:
        r61 = r68;
        goto L166
    L142:
        if (r43 == 49) goto L143;
        if (r43 != 12) goto L147;
    L158:
        r224 = r8;
        if (r8.b() != 1) goto L161;
    L162:
        r68 = r21 + 2;
        r117[((r119 / 3) << 1) + 1] = r116[r61];
        goto L163
    L161:
        if ((r32 & 2048) == 0) goto L166;
    L147:
        if (r43 == 30) goto L158;
        if (r43 == 44) goto L158;
        if (r43 != 50) goto L157;
        int r134 = r24 + 1;
        r110[r24] = r119;
        int r226 = (r119 / 3) << 1;
        int r227 = r21 + 2;
        r117[r226] = r116[r61];
        if ((r32 & 2048) == 0) goto L156;
        r61 = r21 + 3;
        r117[r226 + 1] = r116[r227];
        r224 = r8;
        r24 = r134;
        goto L166
    L156:
        r24 = r134;
        r61 = r227;
    L157:
        r224 = r8;
        goto L166
    L94:
        r215 = r10;
        r42 = r212;
        goto L95
    L86:
        r31 = r26;
        goto L87
    L205:
        return new e7(r23, r117, r113, r114, r8.a(), r110, r115, r118, r34, r35, r36, r37, r38);
    L20:
        int r69 = r14 + 1;
        int r70 = r9.charAt(r14);
        if (r70 < 55296) goto L27;
        int r71 = r70 & 8191;
        int r72 = 13;
    L23:
        int r135 = r69 + 1;
        char r73 = r9.charAt(r69);
        if (r73 < 55296) goto L26;
        r71 = r71 | ((r73 & 8191) << r72);
        r72 = r72 + 13;
        r69 = r135;
        goto L23
    L26:
        r70 = r71 | (r73 << r72);
        r69 = r135;
    L27:
        int r74 = r69 + 1;
        int r75 = r9.charAt(r69);
        if (r75 < 55296) goto L34;
        int r76 = r75 & 8191;
        int r136 = 13;
    L30:
        int r137 = r74 + 1;
        char r77 = r9.charAt(r74);
        if (r77 < 55296) goto L33;
        r76 = r76 | ((r77 & 8191) << r136);
        r136 = r136 + 13;
        r74 = r137;
        goto L30
    L33:
        r75 = r76 | (r77 << r136);
        r74 = r137;
    L34:
        int r138 = r74 + 1;
        int r78 = r9.charAt(r74);
        if (r78 < 55296) goto L41;
        int r79 = r78 & 8191;
        int r139 = 13;
    L37:
        int r140 = r138 + 1;
        char r141 = r9.charAt(r138);
        if (r141 < 55296) goto L40;
        r79 = r79 | ((r141 & 8191) << r139);
        r139 = r139 + 13;
        r138 = r140;
        goto L37
    L40:
        r78 = r79 | (r141 << r139);
        r138 = r140;
    L41:
        int r142 = r138 + 1;
        int r143 = r9.charAt(r138);
        if (r143 < 55296) goto L48;
        int r144 = r143 & 8191;
        int r145 = 13;
    L44:
        int r146 = r142 + 1;
        char r147 = r9.charAt(r142);
        if (r147 < 55296) goto L47;
        r144 = r144 | ((r147 & 8191) << r145);
        r145 = r145 + 13;
        r142 = r146;
        goto L44
    L47:
        r143 = r144 | (r147 << r145);
        r142 = r146;
    L48:
        int r148 = r142 + 1;
        r111 = r9.charAt(r142);
        if (r111 < 55296) goto L55;
        int r149 = r111 & 8191;
        int r150 = 13;
    L51:
        int r151 = r148 + 1;
        char r152 = r9.charAt(r148);
        if (r152 < 55296) goto L54;
        r149 = r149 | ((r152 & 8191) << r150);
        r150 = r150 + 13;
        r148 = r151;
        goto L51
    L54:
        r111 = r149 | (r152 << r150);
        r148 = r151;
    L55:
        int r153 = r148 + 1;
        r112 = r9.charAt(r148);
        if (r112 < 55296) goto L62;
        int r154 = r112 & 8191;
        int r155 = 13;
    L58:
        int r156 = r153 + 1;
        char r157 = r9.charAt(r153);
        if (r157 < 55296) goto L61;
        r154 = r154 | ((r157 & 8191) << r155);
        r155 = r155 + 13;
        r153 = r156;
        goto L58
    L61:
        r112 = r154 | (r157 << r155);
        r153 = r156;
    L62:
        int r158 = r153 + 1;
        int r159 = r9.charAt(r153);
        if (r159 < 55296) goto L69;
        int r160 = r159 & 8191;
        int r161 = 13;
    L65:
        int r162 = r158 + 1;
        char r163 = r9.charAt(r158);
        if (r163 < 55296) goto L68;
        r160 = r160 | ((r163 & 8191) << r161);
        r161 = r161 + 13;
        r158 = r162;
        goto L65
    L68:
        r159 = r160 | (r163 << r161);
        r158 = r162;
    L69:
        int r164 = r158 + 1;
        int r165 = r9.charAt(r158);
        if (r165 < 55296) goto L76;
        int r166 = r165 & 8191;
        int r167 = 13;
    L72:
        int r168 = r164 + 1;
        char r169 = r9.charAt(r164);
        if (r169 < 55296) goto L75;
        r166 = r166 | ((r169 & 8191) << r167);
        r167 = r167 + 13;
        r164 = r168;
        goto L72
    L75:
        r165 = r166 | (r169 << r167);
        r164 = r168;
    L76:
        int r170 = (r70 << 1) + r75;
        r20 = r70;
        r14 = r164;
        r110 = new int[(r165 + r112) + r159];
        r113 = r78;
        r21 = r170;
        r115 = r165;
        r114 = r143;
        goto L77
    L10:
        r13 = 1;
        goto L11
    L206:
        a2.a.v(r33);
        throw new NoSuchMethodError();
    }

    public static Field o(Class r8, String r9) {
        return r8.getDeclaredField(r9);
    L4:
        Field[] r10 = r8.getDeclaredFields();
        int r11 = r10.length;
        int r12 = 0;
    L5:
        if (r12 >= r11) goto L11;
        Field r13 = r10[r12];
        if (r9.equals(r13.getName()) == true) goto L8;
        r12 = r12 + 1;
        goto L5
    L8:
        return r13;
    L11:
        throw new RuntimeException("Field " + r9 + " for " + r8.getName() + " not found. Known fields are " + Arrays.toString(r10));
    }

    public static void q(int r8, Object r9, y3.z r10) {
        if ((r9 instanceof String) == false) goto L6;
        s5 r11 = (s5) r10.f10818t;
        r11.F(r8, 2);
        r11.p((String) r9);
        return;
    L6:
        r10.p(r8, (p5) r9);
    }

    public static int x(long r8, Object r9) {
        return ((Integer) y7.r(r8, r9)).intValue();
    }

    public final boolean A(Object r8, int r9, Object r10) {
        if (z(r9, r8) != z(r9, r10)) goto L6;
        return true;
    L6:
        return false;
    }

    public final f6 C(int r8) {
        Object[] r9 = this.f2816b;
        return (f6) r9[((r8 / 3) << 1) + 1];
    }

    public final n7 D(int r8) {
        int r9 = (r8 / 3) << 1;
        Object[] r10 = this.f2816b;
        n7 r11 = (n7) r10[r9];
        if (r11 == null) goto L5;
        return r11;
    L5:
        n7 r12 = l7.f3014c.a((Class) r10[r9 + 1]);
        r10[r9] = r12;
        return r12;
    }

    public final Object E(int r8) {
        Object[] r9 = this.f2816b;
        return r9[(r8 / 3) << 1];
    }

    public final int a(int r8, int r9) {
        int[] r10 = this.f2815a;
        int r11 = (r10.length / 3) - 1;
    L3:
        if (r9 > r11) goto L10;
        int r12 = (r11 + r9) >>> 1;
        int r13 = r12 * 3;
        int r14 = r10[r13];
        if (r8 == r14) goto L6;
        if (r8 < r14) goto L8;
        r9 = r12 + 1;
        goto L3
    L8:
        r11 = r12 - 1;
        goto L3
    L6:
        return r13;
    L10:
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final c6 b() {
        getClass();
        return (c6) ((c6) this.f2819e).g(4);
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final void c(Object r12, Object r13) {
        if (F(r12) == false) goto L75;
        r13.getClass();
        int r8 = 0;
    L5:
        int[] r9 = this.f2815a;
        if (r8 >= r9.length) goto L72;
        int r10 = w(r8);
        long r11 = r10 & 1048575;
        int r14 = r9[r8];
        switch(((r10 & 267386880) >>> 20)) {
            case 0: goto L69;
            case 1: goto L66;
            case 2: goto L63;
            case 3: goto L60;
            case 4: goto L57;
            case 5: goto L54;
            case 6: goto L51;
            case 7: goto L48;
            case 8: goto L45;
            case 9: goto L20;
            case 10: goto L42;
            case 11: goto L39;
            case 12: goto L36;
            case 13: goto L33;
            case 14: goto L30;
            case 15: goto L27;
            case 16: goto L22;
            case 17: goto L20;
            case 18: goto L19;
            case 19: goto L19;
            case 20: goto L19;
            case 21: goto L19;
            case 22: goto L19;
            case 23: goto L19;
            case 24: goto L19;
            case 25: goto L19;
            case 26: goto L19;
            case 27: goto L19;
            case 28: goto L19;
            case 29: goto L19;
            case 30: goto L19;
            case 31: goto L19;
            case 32: goto L19;
            case 33: goto L19;
            case 34: goto L19;
            case 35: goto L19;
            case 36: goto L19;
            case 37: goto L19;
            case 38: goto L19;
            case 39: goto L19;
            case 40: goto L19;
            case 41: goto L19;
            case 42: goto L19;
            case 43: goto L19;
            case 44: goto L19;
            case 45: goto L19;
            case 46: goto L19;
            case 47: goto L19;
            case 48: goto L19;
            case 49: goto L19;
            case 50: goto L18;
            case 51: goto L16;
            case 52: goto L16;
            case 53: goto L16;
            case 54: goto L16;
            case 55: goto L16;
            case 56: goto L16;
            case 57: goto L16;
            case 58: goto L16;
            case 59: goto L16;
            case 60: goto L10;
            case 61: goto L12;
            case 62: goto L12;
            case 63: goto L12;
            case 64: goto L12;
            case 65: goto L12;
            case 66: goto L12;
            case 67: goto L12;
            case 68: goto L10;
            default: goto L71;
        };
    L10:
        v(r12, r8, r13);
        goto L71
    L18:
        Class r15 = p7.f3094a;
        Object r16 = y7.r(r11, r12);
        Object r17 = y7.r(r11, r13);
        getClass();
        y7.d(r11, r12, z6.a(r16, r17));
        goto L71
    L19:
        a(r11, r12, r13);
        goto L71
    L20:
        s(r12, r13, r8);
        goto L71
    L12:
        if (y(r14, r8, r13) == false) goto L71;
        y7.d(r11, r12, y7.r(r11, r13));
        int r18 = r9[r8 + 2];
    L14:
        y7.c(r14, r18 & 1048575, r12);
        goto L71
    L16:
        if (y(r14, r8, r13) == false) goto L71;
        y7.d(r11, r12, y7.r(r11, r13));
        r18 = r9[r8 + 2];
        goto L14
    L22:
        if (z(r8, r13) == false) goto L71;
        w7 r19 = y7.f3227c;
        long r20 = r19.f(r11, r13);
    L24:
        r19.b(r12, r11, r20);
    L25:
        u(r8, r12);
        goto L71
    L27:
        if (z(r8, r13) == false) goto L71;
    L28:
        y7.c(y7.f3227c.e(r11, r13), r11, r12);
        goto L25
    L30:
        if (z(r8, r13) == false) goto L71;
        r19 = y7.f3227c;
        r20 = r19.f(r11, r13);
        goto L24
    L33:
        if (z(r8, r13) == false) goto L71;
    L36:
        if (z(r8, r13) == false) goto L71;
    L39:
        if (z(r8, r13) == false) goto L71;
    L42:
        if (z(r8, r13) == false) goto L71;
    L43:
        y7.d(r11, r12, y7.r(r11, r13));
        goto L25
    L45:
        if (z(r8, r13) == false) goto L71;
    L48:
        if (z(r8, r13) == false) goto L71;
        y7.n(r12, r11, y7.s(r11, r13));
        goto L25
    L51:
        if (z(r8, r13) == false) goto L71;
    L54:
        if (z(r8, r13) == false) goto L71;
        r19 = y7.f3227c;
        r20 = r19.f(r11, r13);
        goto L24
    L57:
        if (z(r8, r13) == false) goto L71;
    L60:
        if (z(r8, r13) == false) goto L71;
        r19 = y7.f3227c;
        r20 = r19.f(r11, r13);
        goto L24
    L63:
        if (z(r8, r13) == false) goto L71;
        r19 = y7.f3227c;
        r20 = r19.f(r11, r13);
        goto L24
    L66:
        if (z(r8, r13) == false) goto L71;
        y7.f(r12, r11, y7.h(r11, r13));
        goto L25
    L69:
        if (z(r8, r13) == false) goto L71;
        y7.e(r12, r11, y7.a(r11, r13));
    L71:
        r8 = r8 + 3;
        goto L5
    L72:
        p7.h(this.f2825k, r12, r13);
        return;
    L75:
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(r12)));
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final void d(Object r8, byte[] r9, int r10, int r11, l5 r12) {
        k(r8, r9, r10, r11, 0, r12);
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final void e(Object r26, y3.z r27) {
        e7 r8 = this;
        int r9 = r27.j();
        z6 r10 = r8.f2826l;
        int r11 = 267386880;
        s7 r12 = r8.f2825k;
        int[] r15 = r8.f2815a;
        int r13 = 1048575;
        if (r9 != 2) goto L170;
        r12.getClass();
        ((c6) r26).zzb.e(r27);
        int r14 = r15.length - 3;
    L5:
        if (r14 < 0) goto L169;
        int r16 = r8.w(r14);
        int r17 = r15[r14];
        switch(((r16 & 267386880) >>> 20)) {
            case 0: goto L166;
            case 1: goto L163;
            case 2: goto L160;
            case 3: goto L157;
            case 4: goto L154;
            case 5: goto L151;
            case 6: goto L148;
            case 7: goto L145;
            case 8: goto L142;
            case 9: goto L139;
            case 10: goto L136;
            case 11: goto L133;
            case 12: goto L130;
            case 13: goto L127;
            case 14: goto L124;
            case 15: goto L121;
            case 16: goto L118;
            case 17: goto L115;
            case 18: goto L113;
            case 19: goto L112;
            case 20: goto L111;
            case 21: goto L110;
            case 22: goto L109;
            case 23: goto L108;
            case 24: goto L107;
            case 25: goto L106;
            case 26: goto L105;
            case 27: goto L104;
            case 28: goto L103;
            case 29: goto L102;
            case 30: goto L101;
            case 31: goto L100;
            case 32: goto L99;
            case 33: goto L98;
            case 34: goto L97;
            case 35: goto L96;
            case 36: goto L95;
            case 37: goto L94;
            case 38: goto L93;
            case 39: goto L92;
            case 40: goto L91;
            case 41: goto L90;
            case 42: goto L89;
            case 43: goto L88;
            case 44: goto L87;
            case 45: goto L86;
            case 46: goto L85;
            case 47: goto L84;
            case 48: goto L83;
            case 49: goto L82;
            case 50: goto L78;
            case 51: goto L74;
            case 52: goto L70;
            case 53: goto L66;
            case 54: goto L62;
            case 55: goto L58;
            case 56: goto L54;
            case 57: goto L50;
            case 58: goto L46;
            case 59: goto L43;
            case 60: goto L40;
            case 61: goto L37;
            case 62: goto L33;
            case 63: goto L29;
            case 64: goto L25;
            case 65: goto L21;
            case 66: goto L17;
            case 67: goto L13;
            case 68: goto L10;
            default: goto L168;
        };
    L82:
        p7.f(r17, (List) y7.r(r16 & 1048575, r26), r27, r8.D(r14));
        goto L168
    L83:
        p7.R(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L84:
        p7.Q(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L85:
        p7.P(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L86:
        p7.M(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L87:
        p7.u(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L88:
        p7.S(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L89:
        p7.g(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L90:
        p7.x(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L91:
        p7.A(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L92:
        p7.G(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L93:
        p7.T(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L94:
        p7.J(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L95:
        p7.D(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L96:
        p7.q(r17, (List) y7.r(r16 & 1048575, r26), r27, true);
        goto L168
    L97:
        p7.R(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L98:
        p7.Q(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L99:
        p7.P(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L100:
        p7.M(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L101:
        p7.u(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L102:
        p7.S(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L103:
        p7.e(r17, (List) y7.r(r16 & 1048575, r26), r27);
        goto L168
    L104:
        p7.p(r17, (List) y7.r(r16 & 1048575, r26), r27, r8.D(r14));
        goto L168
    L105:
        p7.o(r17, (List) y7.r(r16 & 1048575, r26), r27);
        goto L168
    L106:
        p7.g(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L107:
        p7.x(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L108:
        p7.A(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L109:
        p7.G(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L110:
        p7.T(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L111:
        p7.J(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L112:
        p7.D(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L113:
        p7.q(r17, (List) y7.r(r16 & 1048575, r26), r27, false);
        goto L168
    L10:
        if (r8.y(r17, r14, r26) == false) goto L168;
    L11:
        r27.q(r17, r8.D(r14), y7.r(r16 & 1048575, r26));
        goto L168
    L13:
        if (r8.y(r17, r14, r26) == false) goto L168;
        long r18 = B(r16 & 1048575, r26);
    L15:
        r27.G(r18, r17);
        goto L168
    L17:
        if (r8.y(r17, r14, r26) == false) goto L168;
        int r19 = x(r16 & 1048575, r26);
    L19:
        r27.H(r17, r19);
        goto L168
    L21:
        if (r8.y(r17, r14, r26) == false) goto L168;
        long r20 = B(r16 & 1048575, r26);
    L23:
        r27.E(r20, r17);
        goto L168
    L25:
        if (r8.y(r17, r14, r26) == false) goto L168;
        int r21 = x(r16 & 1048575, r26);
    L27:
        r27.F(r17, r21);
        goto L168
    L29:
        if (r8.y(r17, r14, r26) == false) goto L168;
        int r22 = x(r16 & 1048575, r26);
    L31:
        r27.o(r17, r22);
        goto L168
    L33:
        if (r8.y(r17, r14, r26) == false) goto L168;
        int r23 = x(r16 & 1048575, r26);
    L35:
        r27.J(r17, r23);
        goto L168
    L37:
        if (r8.y(r17, r14, r26) == false) goto L168;
    L38:
        r27.p(r17, (p5) y7.r(r16 & 1048575, r26));
        goto L168
    L40:
        if (r8.y(r17, r14, r26) == false) goto L168;
    L41:
        r27.A(r17, r8.D(r14), y7.r(r16 & 1048575, r26));
        goto L168
    L43:
        if (r8.y(r17, r14, r26) == false) goto L168;
    L44:
        q(r17, y7.r(r16 & 1048575, r26), r27);
        goto L168
    L46:
        if (r8.y(r17, r14, r26) == false) goto L168;
        boolean r24 = ((Boolean) y7.r(r16 & 1048575, r26)).booleanValue();
    L48:
        r27.s(r17, r24);
        goto L168
    L50:
        if (r8.y(r17, r14, r26) == false) goto L168;
        int r25 = x(r16 & 1048575, r26);
    L52:
        r27.z(r17, r25);
        goto L168
    L54:
        if (r8.y(r17, r14, r26) == false) goto L168;
        long r28 = B(r16 & 1048575, r26);
    L56:
        r27.t(r28, r17);
        goto L168
    L58:
        if (r8.y(r17, r14, r26) == false) goto L168;
        int r29 = x(r16 & 1048575, r26);
    L60:
        r27.D(r17, r29);
        goto L168
    L62:
        if (r8.y(r17, r14, r26) == false) goto L168;
        long r30 = B(r16 & 1048575, r26);
    L64:
        r27.I(r30, r17);
        goto L168
    L66:
        if (r8.y(r17, r14, r26) == false) goto L168;
        long r31 = B(r16 & 1048575, r26);
    L68:
        r27.C(r31, r17);
        goto L168
    L70:
        if (r8.y(r17, r14, r26) == false) goto L168;
        float r32 = ((Float) y7.r(r16 & 1048575, r26)).floatValue();
    L72:
        r27.n(r17, r32);
        goto L168
    L74:
        if (r8.y(r17, r14, r26) == false) goto L168;
        double r33 = ((Double) y7.r(r16 & 1048575, r26)).doubleValue();
    L76:
        r27.m(r33, r17);
        goto L168
    L78:
        if (y7.r(r16 & 1048575, r26) == null) goto L168;
        Object r34 = r8.E(r14);
        r10.getClass();
        z6.b(r34);
        throw null;
    L115:
        if (r8.z(r14, r26) == false) goto L168;
    L118:
        if (r8.z(r14, r26) == false) goto L168;
        r18 = y7.o(r16 & 1048575, r26);
        goto L15
    L121:
        if (r8.z(r14, r26) == false) goto L168;
        r19 = y7.k(r16 & 1048575, r26);
        goto L19
    L124:
        if (r8.z(r14, r26) == false) goto L168;
        r20 = y7.o(r16 & 1048575, r26);
        goto L23
    L127:
        if (r8.z(r14, r26) == false) goto L168;
        r21 = y7.k(r16 & 1048575, r26);
        goto L27
    L130:
        if (r8.z(r14, r26) == false) goto L168;
        r22 = y7.k(r16 & 1048575, r26);
        goto L31
    L133:
        if (r8.z(r14, r26) == false) goto L168;
        r23 = y7.k(r16 & 1048575, r26);
        goto L35
    L136:
        if (r8.z(r14, r26) == false) goto L168;
    L139:
        if (r8.z(r14, r26) == false) goto L168;
    L142:
        if (r8.z(r14, r26) == false) goto L168;
    L145:
        if (r8.z(r14, r26) == false) goto L168;
        r24 = y7.s(r16 & 1048575, r26);
        goto L48
    L148:
        if (r8.z(r14, r26) == false) goto L168;
        r25 = y7.k(r16 & 1048575, r26);
        goto L52
    L151:
        if (r8.z(r14, r26) == false) goto L168;
        r28 = y7.o(r16 & 1048575, r26);
        goto L56
    L154:
        if (r8.z(r14, r26) == false) goto L168;
        r29 = y7.k(r16 & 1048575, r26);
        goto L60
    L157:
        if (r8.z(r14, r26) == false) goto L168;
        r30 = y7.o(r16 & 1048575, r26);
        goto L64
    L160:
        if (r8.z(r14, r26) == false) goto L168;
        r31 = y7.o(r16 & 1048575, r26);
        goto L68
    L163:
        if (r8.z(r14, r26) == false) goto L168;
        r32 = y7.h(r16 & 1048575, r26);
        goto L72
    L166:
        if (r8.z(r14, r26) == false) goto L168;
        r33 = y7.a(r16 & 1048575, r26);
    L168:
        r14 = r14 - 3;
        goto L5
    L169:
        return;
    L170:
        int r35 = r15.length;
        int r36 = 1048575;
        int r37 = 0;
        int r38 = 0;
    L171:
        if (r38 >= r35) goto L337;
        int r39 = r8.w(r38);
        int r110 = r15[r38];
        int r111 = (r39 & r11) >>> 20;
        Unsafe r112 = f2814n;
        if (r111 > 17) goto L183;
        int r40 = r15[r38 + 2];
        int r113 = r37;
        int r41 = r40 & r13;
        if (r41 == r36) goto L180;
        if (r41 != r13) goto L178;
        int r42 = 0;
    L179:
        int r43 = r42;
        r36 = r41;
    L181:
        int r44 = 1 << (r40 >>> 20);
        int r45 = r36;
        int r114 = r43;
    L184:
        long r46 = r39 & 1048575;
        switch(r111) {
            case 0: goto L333;
            case 1: goto L330;
            case 2: goto L327;
            case 3: goto L324;
            case 4: goto L321;
            case 5: goto L318;
            case 6: goto L315;
            case 7: goto L312;
            case 8: goto L309;
            case 9: goto L306;
            case 10: goto L303;
            case 11: goto L300;
            case 12: goto L297;
            case 13: goto L294;
            case 14: goto L291;
            case 15: goto L288;
            case 16: goto L285;
            case 17: goto L282;
            case 18: goto L281;
            case 19: goto L280;
            case 20: goto L279;
            case 21: goto L278;
            case 22: goto L277;
            case 23: goto L276;
            case 24: goto L275;
            case 25: goto L274;
            case 26: goto L273;
            case 27: goto L272;
            case 28: goto L271;
            case 29: goto L270;
            case 30: goto L269;
            case 31: goto L268;
            case 32: goto L267;
            case 33: goto L266;
            case 34: goto L265;
            case 35: goto L264;
            case 36: goto L263;
            case 37: goto L262;
            case 38: goto L261;
            case 39: goto L260;
            case 40: goto L259;
            case 41: goto L258;
            case 42: goto L257;
            case 43: goto L256;
            case 44: goto L255;
            case 45: goto L254;
            case 46: goto L253;
            case 47: goto L252;
            case 48: goto L251;
            case 49: goto L249;
            case 50: goto L244;
            case 51: goto L241;
            case 52: goto L238;
            case 53: goto L235;
            case 54: goto L232;
            case 55: goto L229;
            case 56: goto L226;
            case 57: goto L223;
            case 58: goto L220;
            case 59: goto L217;
            case 60: goto L214;
            case 61: goto L211;
            case 62: goto L208;
            case 63: goto L205;
            case 64: goto L202;
            case 65: goto L199;
            case 66: goto L196;
            case 67: goto L193;
            case 68: goto L188;
            default: goto L186;
        };
    L186:
        Object r115 = null;
        e7 r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
    L187:
        int r117 = r38;
    L336:
        r38 = r117 + 3;
        r36 = r45;
        r8 = r116;
        r37 = r114;
        r10 = r10;
        r15 = r15;
        r35 = r35;
        r13 = 1048575;
        r11 = 267386880;
        goto L171
    L188:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.q(r110, r116.D(r38), r112.getObject(r26, r46));
    L191:
        r115 = null;
        goto L187
    L193:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.G(B(r46, r26), r110);
        goto L191
    L196:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.H(r110, x(r46, r26));
        goto L191
    L199:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.E(B(r46, r26), r110);
        goto L191
    L202:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.F(r110, x(r46, r26));
        goto L191
    L205:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.o(r110, x(r46, r26));
        goto L191
    L208:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.J(r110, x(r46, r26));
        goto L191
    L211:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.p(r110, (p5) r112.getObject(r26, r46));
        goto L191
    L214:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.A(r110, r116.D(r38), r112.getObject(r26, r46));
        goto L191
    L217:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        q(r110, r112.getObject(r26, r46), r27);
        goto L191
    L220:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.s(r110, ((Boolean) y7.r(r46, r26)).booleanValue());
        goto L191
    L223:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.z(r110, x(r46, r26));
        goto L191
    L226:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.t(B(r46, r26), r110);
        goto L191
    L229:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.D(r110, x(r46, r26));
        goto L191
    L232:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.I(B(r46, r26), r110);
        goto L191
    L235:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.C(B(r46, r26), r110);
        goto L191
    L238:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.n(r110, ((Float) y7.r(r46, r26)).floatValue());
        goto L191
    L241:
        r116 = this;
        if (r116.y(r110, r38, r26) == false) goto L191;
        r27.m(((Double) y7.r(r46, r26)).doubleValue(), r110);
        goto L191
    L244:
        r116 = this;
        if (r112.getObject(r26, r46) == null) goto L191;
        Object r47 = r116.E(r38);
        r10.getClass();
        z6.b(r47);
        throw null;
    L249:
        r115 = null;
        r116 = this;
        p7.f(r15[r38], (List) r112.getObject(r26, r46), r27, r116.D(r38));
        goto L187
    L251:
        r115 = null;
        r116 = this;
        p7.R(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L252:
        r115 = null;
        r116 = this;
        p7.Q(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L253:
        r115 = null;
        r116 = this;
        p7.P(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L254:
        r115 = null;
        r116 = this;
        p7.M(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L255:
        r115 = null;
        r116 = this;
        p7.u(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L256:
        r115 = null;
        r116 = this;
        p7.S(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L257:
        r115 = null;
        r116 = this;
        p7.g(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L258:
        r115 = null;
        r116 = this;
        p7.x(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L259:
        r115 = null;
        r116 = this;
        p7.A(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L260:
        r115 = null;
        r116 = this;
        p7.G(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L261:
        r115 = null;
        r116 = this;
        p7.T(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L262:
        r115 = null;
        r116 = this;
        p7.J(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L263:
        r115 = null;
        r116 = this;
        p7.D(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L264:
        r115 = null;
        r116 = this;
        p7.q(r15[r38], (List) r112.getObject(r26, r46), r27, true);
        goto L187
    L265:
        r115 = null;
        r116 = this;
        p7.R(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L266:
        r115 = null;
        r116 = this;
        p7.Q(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L267:
        r115 = null;
        r116 = this;
        p7.P(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L268:
        r115 = null;
        r116 = this;
        p7.M(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L269:
        r115 = null;
        r116 = this;
        p7.u(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L270:
        r115 = null;
        r116 = this;
        p7.S(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L271:
        r115 = null;
        r116 = this;
        p7.e(r15[r38], (List) r112.getObject(r26, r46), r27);
        goto L187
    L272:
        r115 = null;
        r116 = this;
        p7.p(r15[r38], (List) r112.getObject(r26, r46), r27, r116.D(r38));
        goto L187
    L273:
        r115 = null;
        r116 = this;
        p7.o(r15[r38], (List) r112.getObject(r26, r46), r27);
        goto L187
    L274:
        r115 = null;
        r116 = this;
        p7.g(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L275:
        r115 = null;
        r116 = this;
        p7.x(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L276:
        r115 = null;
        r116 = this;
        p7.A(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L277:
        r115 = null;
        r116 = this;
        p7.G(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L278:
        r115 = null;
        r116 = this;
        p7.T(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L279:
        r115 = null;
        r116 = this;
        p7.J(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L280:
        r115 = null;
        r116 = this;
        p7.D(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L281:
        r115 = null;
        r116 = this;
        p7.q(r15[r38], (List) r112.getObject(r26, r46), r27, false);
        goto L187
    L282:
        r115 = null;
        r116 = this;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        r35 = r35;
        if (t(r38, r45, r114, r44, r26) == false) goto L336;
        r27.q(r110, r116.D(r117), r112.getObject(r26, r46));
        goto L336
    L285:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.G(r112.getLong(r26, r46), r110);
        goto L336
    L288:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.H(r110, r112.getInt(r26, r46));
        goto L336
    L291:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.E(r112.getLong(r26, r46), r110);
        goto L336
    L294:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.F(r110, r112.getInt(r26, r46));
        goto L336
    L297:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.o(r110, r112.getInt(r26, r46));
        goto L336
    L300:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.J(r110, r112.getInt(r26, r46));
        goto L336
    L303:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.p(r110, (p5) r112.getObject(r26, r46));
        goto L336
    L306:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.A(r110, r116.D(r117), r112.getObject(r26, r46));
        goto L336
    L309:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        q(r110, r112.getObject(r26, r46), r27);
        goto L336
    L312:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.s(r110, y7.s(r46, r26));
        goto L336
    L315:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.z(r110, r112.getInt(r26, r46));
        goto L336
    L318:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.t(r112.getLong(r26, r46), r110);
        goto L336
    L321:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.D(r110, r112.getInt(r26, r46));
        goto L336
    L324:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.I(r112.getLong(r26, r46), r110);
        goto L336
    L327:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.C(r112.getLong(r26, r46), r110);
        goto L336
    L330:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.n(r110, y7.h(r46, r26));
        goto L336
    L333:
        r115 = null;
        r116 = this;
        r35 = r35;
        r10 = r10;
        r15 = r15;
        r117 = r38;
        if (t(r117, r45, r114, r44, r26) == false) goto L336;
        r27.m(y7.a(r46, r26), r110);
        goto L336
    L178:
        r42 = r112.getInt(r26, r41);
        goto L179
    L180:
        r43 = r113;
        goto L181
    L183:
        r114 = r37;
        r45 = r36;
        r44 = 0;
        goto L184
    L337:
        r12.getClass();
        ((c6) r26).zzb.e(r27);
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final int f(Object r17) {
        int r9 = 1048575;
        int r8 = 1048575;
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
    L3:
        int[] r13 = this.f2815a;
        if (r11 >= r13.length) goto L201;
        int r14 = w(r11);
        int r15 = (267386880 & r14) >>> 20;
        int r16 = r13[r11];
        int r18 = r13[r11 + 2];
        int r19 = r18 & r9;
        Unsafe r110 = f2814n;
        if (r15 > 17) goto L13;
        if (r19 == r8) goto L12;
        if (r19 != r9) goto L10;
        r10 = 0;
    L11:
        r8 = r19;
        goto L12
    L10:
        r10 = r110.getInt(r17, r19);
    L12:
        int r111 = r8;
        int r112 = r10;
        int r20 = 1 << (r18 >>> 20);
    L14:
        long r21 = r14 & r9;
        if (r15 < x5.f3208t.a()) goto L17;
        x5.f3209u.a();
    L17:
        switch(r15) {
            case 0: goto L198;
            case 1: goto L195;
            case 2: goto L192;
            case 3: goto L189;
            case 4: goto L186;
            case 5: goto L183;
            case 6: goto L180;
            case 7: goto L177;
            case 8: goto L172;
            case 9: goto L169;
            case 10: goto L166;
            case 11: goto L163;
            case 12: goto L160;
            case 13: goto L157;
            case 14: goto L154;
            case 15: goto L151;
            case 16: goto L148;
            case 17: goto L145;
            case 18: goto L133;
            case 19: goto L134;
            case 20: goto L143;
            case 21: goto L142;
            case 22: goto L141;
            case 23: goto L133;
            case 24: goto L134;
            case 25: goto L140;
            case 26: goto L139;
            case 27: goto L138;
            case 28: goto L137;
            case 29: goto L136;
            case 30: goto L135;
            case 31: goto L134;
            case 32: goto L133;
            case 33: goto L132;
            case 34: goto L131;
            case 35: goto L128;
            case 36: goto L125;
            case 37: goto L122;
            case 38: goto L119;
            case 39: goto L116;
            case 40: goto L113;
            case 41: goto L110;
            case 42: goto L107;
            case 43: goto L104;
            case 44: goto L101;
            case 45: goto L98;
            case 46: goto L95;
            case 47: goto L92;
            case 48: goto L89;
            case 49: goto L88;
            case 50: goto L87;
            case 51: goto L85;
            case 52: goto L82;
            case 53: goto L78;
            case 54: goto L74;
            case 55: goto L70;
            case 56: goto L67;
            case 57: goto L64;
            case 58: goto L61;
            case 59: goto L55;
            case 60: goto L51;
            case 61: goto L47;
            case 62: goto L43;
            case 63: goto L39;
            case 64: goto L36;
            case 65: goto L33;
            case 66: goto L29;
            case 67: goto L25;
            case 68: goto L20;
            default: goto L200;
        };
    L87:
        Object r22 = r110.getObject(r17, r21);
        Object r23 = E(r11);
        getClass();
        z6.c(r22, r23);
        goto L200
    L88:
        int r24 = p7.c(r16, (List) r110.getObject(r17, r21), D(r11));
    L23:
        r12 = r12 + r24;
        goto L200
    L89:
        int r25 = p7.I((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L91:
        r12 = r12 + ((s5.B(r25) + s5.y(r16)) + r25);
        goto L200
    L92:
        r25 = p7.F((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L95:
        r25 = p7.w((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L98:
        r25 = p7.t((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L101:
        r25 = p7.n((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L104:
        r25 = p7.L((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L107:
        r25 = p7.d((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L110:
        r25 = p7.t((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L113:
        r25 = p7.w((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L116:
        r25 = p7.z((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L119:
        r25 = p7.O((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L122:
        r25 = p7.C((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L125:
        r25 = p7.t((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L128:
        r25 = p7.w((List) r110.getObject(r17, r21));
        if (r25 <= 0) goto L200;
    L131:
        r24 = p7.H(r16, (List) r110.getObject(r17, r21));
        goto L23
    L132:
        r24 = p7.E(r16, (List) r110.getObject(r17, r21));
        goto L23
    L133:
        r24 = p7.v(r16, (List) r110.getObject(r17, r21));
        goto L23
    L134:
        r24 = p7.s(r16, (List) r110.getObject(r17, r21));
        goto L23
    L135:
        r24 = p7.l(r16, (List) r110.getObject(r17, r21));
        goto L23
    L136:
        r24 = p7.K(r16, (List) r110.getObject(r17, r21));
        goto L23
    L137:
        r24 = p7.k(r16, (List) r110.getObject(r17, r21));
        goto L23
    L138:
        r24 = p7.m(r16, (List) r110.getObject(r17, r21), D(r11));
        goto L23
    L139:
        r24 = p7.r(r16, (List) r110.getObject(r17, r21));
        goto L23
    L140:
        r24 = p7.b(r16, (List) r110.getObject(r17, r21));
        goto L23
    L141:
        r24 = p7.y(r16, (List) r110.getObject(r17, r21));
        goto L23
    L142:
        r24 = p7.N(r16, (List) r110.getObject(r17, r21));
        goto L23
    L143:
        r24 = p7.B(r16, (List) r110.getObject(r17, r21));
        goto L23
    L20:
        if (y(r16, r11, r17) == false) goto L200;
        Object r26 = r110.getObject(r17, r21);
    L22:
        r24 = s5.e(r16, (c7) r26, D(r11));
        goto L23
    L25:
        if (y(r16, r11, r17) == false) goto L200;
        long r27 = B(r21, r17);
    L27:
        r24 = s5.u(r27, r16);
        goto L23
    L29:
        if (y(r16, r11, r17) == false) goto L200;
        int r28 = x(r21, r17);
    L31:
        r24 = s5.v(r16, r28);
        goto L23
    L33:
        if (y(r16, r11, r17) == false) goto L200;
    L34:
        r24 = s5.q(r16);
        goto L23
    L36:
        if (y(r16, r11, r17) == false) goto L200;
    L37:
        r24 = s5.t(r16);
        goto L23
    L39:
        if (y(r16, r11, r17) == false) goto L200;
        int r29 = x(r21, r17);
    L41:
        r24 = s5.c(r16, r29);
        goto L23
    L43:
        if (y(r16, r11, r17) == false) goto L200;
        int r30 = x(r21, r17);
    L45:
        r24 = s5.z(r16, r30);
        goto L23
    L47:
        if (y(r16, r11, r17) == false) goto L200;
        Object r31 = r110.getObject(r17, r21);
    L49:
        r24 = s5.d(r16, (p5) r31);
        goto L23
    L51:
        if (y(r16, r11, r17) == false) goto L200;
        Object r32 = r110.getObject(r17, r21);
    L53:
        r24 = p7.a(r16, D(r11), r32);
        goto L23
    L55:
        if (y(r16, r11, r17) == false) goto L200;
        r31 = r110.getObject(r17, r21);
        if ((r31 instanceof p5) == true) goto L49;
    L59:
        r24 = s5.f(r16, (String) r31);
        goto L23
    L61:
        if (y(r16, r11, r17) == false) goto L200;
    L62:
        r24 = s5.i(r16);
        goto L23
    L64:
        if (y(r16, r11, r17) == false) goto L200;
    L65:
        r24 = s5.m(r16);
        goto L23
    L67:
        if (y(r16, r11, r17) == false) goto L200;
    L68:
        r24 = s5.j(r16);
        goto L23
    L70:
        if (y(r16, r11, r17) == false) goto L200;
        int r33 = x(r21, r17);
    L72:
        r24 = s5.r(r16, r33);
        goto L23
    L74:
        if (y(r16, r11, r17) == false) goto L200;
        long r34 = B(r21, r17);
    L76:
        r24 = s5.x(r34, r16);
        goto L23
    L78:
        if (y(r16, r11, r17) == false) goto L200;
        long r35 = B(r21, r17);
    L80:
        r24 = s5.n(r35, r16);
        goto L23
    L82:
        if (y(r16, r11, r17) == false) goto L200;
    L83:
        r24 = s5.b(r16);
        goto L23
    L85:
        if (y(r16, r11, r17) == false) goto L200;
    L86:
        r24 = s5.k(r16);
        goto L23
    L145:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
        r26 = r110.getObject(r17, r21);
        goto L22
    L148:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
        r27 = r110.getLong(r17, r21);
        goto L27
    L151:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
        r28 = r110.getInt(r17, r21);
        goto L31
    L154:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
    L157:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
    L160:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
        r29 = r110.getInt(r17, r21);
        goto L41
    L163:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
        r30 = r110.getInt(r17, r21);
        goto L45
    L166:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
        r31 = r110.getObject(r17, r21);
        goto L49
    L169:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
        r32 = r110.getObject(r17, r21);
        goto L53
    L172:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
        r31 = r110.getObject(r17, r21);
        if ((r31 instanceof p5) == false) goto L59;
    L177:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
    L180:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
    L183:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
    L186:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
        r33 = r110.getInt(r17, r21);
        goto L72
    L189:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
        r34 = r110.getLong(r17, r21);
        goto L76
    L192:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
        r35 = r110.getLong(r17, r21);
        goto L80
    L195:
        if (t(r11, r111, r112, r20, r17) == false) goto L200;
    L198:
        if (t(r11, r111, r112, r20, r17) == true) goto L86;
    L200:
        r11 = r11 + 3;
        r8 = r111;
        r10 = r112;
        r9 = 1048575;
        goto L3
    L13:
        r111 = r8;
        r112 = r10;
        r20 = 0;
        goto L14
    L201:
        getClass();
        return s7.a(s7.b(r17)) + r12;
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final void g(Object r9) {
        if (F(r9) == true) goto L5;
        return;
    L5:
        int r8 = 0;
        if ((r9 instanceof c6) == false) goto L8;
        c6 r10 = (c6) r9;
        r10.n(Integer.MAX_VALUE);
        r10.zza = 0;
        r10.p();
    L8:
        int[] r11 = this.f2815a;
        int r12 = r11.length;
    L9:
        if (r8 >= r12) goto L29;
        int r13 = w(r8);
        long r14 = 1048575 & r13;
        int r15 = (r13 & 267386880) >>> 20;
        Unsafe r16 = f2814n;
        if (r15 == 9) goto L26;
        if (r15 == 60) goto L23;
        if (r15 == 68) goto L23;
        switch(r15) {
            case 17: goto L26;
            case 18: goto L21;
            case 19: goto L21;
            case 20: goto L21;
            case 21: goto L21;
            case 22: goto L21;
            case 23: goto L21;
            case 24: goto L21;
            case 25: goto L21;
            case 26: goto L21;
            case 27: goto L21;
            case 28: goto L21;
            case 29: goto L21;
            case 30: goto L21;
            case 31: goto L21;
            case 32: goto L21;
            case 33: goto L21;
            case 34: goto L21;
            case 35: goto L21;
            case 36: goto L21;
            case 37: goto L21;
            case 38: goto L21;
            case 39: goto L21;
            case 40: goto L21;
            case 41: goto L21;
            case 42: goto L21;
            case 43: goto L21;
            case 44: goto L21;
            case 45: goto L21;
            case 46: goto L21;
            case 47: goto L21;
            case 48: goto L21;
            case 49: goto L21;
            case 50: goto L18;
            default: goto L28;
        };
    L18:
        Object r17 = r16.getObject(r9, r14);
        if (r17 == null) goto L28;
        getClass();
        z6.e(r17);
        r16.putObject(r9, r14, r17);
        goto L28
    L21:
        b(r14, r9);
    L28:
        r8 = r8 + 3;
    L23:
        if (y(r11[r8], r8, r9) == false) goto L28;
    L24:
        D(r8).g(r16.getObject(r9, r14));
    L26:
        if (z(r8, r9) == false) goto L28;
    L29:
        getClass();
        s7.c(r9);
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final boolean h(Object r11, Object r12) {
        int[] r8 = this.f2815a;
        int r9 = r8.length;
        int r10 = 0;
    L3:
        if (r10 >= r9) goto L107;
        int r13 = w(r10);
        long r14 = r13 & 1048575;
        switch(((r13 & 267386880) >>> 20)) {
            case 0: goto L101;
            case 1: goto L96;
            case 2: goto L91;
            case 3: goto L86;
            case 4: goto L81;
            case 5: goto L76;
            case 6: goto L71;
            case 7: goto L66;
            case 8: goto L61;
            case 9: goto L56;
            case 10: goto L51;
            case 11: goto L46;
            case 12: goto L41;
            case 13: goto L36;
            case 14: goto L31;
            case 15: goto L26;
            case 16: goto L21;
            case 17: goto L16;
            case 18: goto L13;
            case 19: goto L13;
            case 20: goto L13;
            case 21: goto L13;
            case 22: goto L13;
            case 23: goto L13;
            case 24: goto L13;
            case 25: goto L13;
            case 26: goto L13;
            case 27: goto L13;
            case 28: goto L13;
            case 29: goto L13;
            case 30: goto L13;
            case 31: goto L13;
            case 32: goto L13;
            case 33: goto L13;
            case 34: goto L13;
            case 35: goto L13;
            case 36: goto L13;
            case 37: goto L13;
            case 38: goto L13;
            case 39: goto L13;
            case 40: goto L13;
            case 41: goto L13;
            case 42: goto L13;
            case 43: goto L13;
            case 44: goto L13;
            case 45: goto L13;
            case 46: goto L13;
            case 47: goto L13;
            case 48: goto L13;
            case 49: goto L13;
            case 50: goto L13;
            case 51: goto L7;
            case 52: goto L7;
            case 53: goto L7;
            case 54: goto L7;
            case 55: goto L7;
            case 56: goto L7;
            case 57: goto L7;
            case 58: goto L7;
            case 59: goto L7;
            case 60: goto L7;
            case 61: goto L7;
            case 62: goto L7;
            case 63: goto L7;
            case 64: goto L7;
            case 65: goto L7;
            case 66: goto L7;
            case 67: goto L7;
            case 68: goto L7;
            default: goto L105;
        };
    L7:
        long r15 = r8[r10 + 2] & 1048575;
        w7 r16 = y7.f3227c;
        if (r16.e(r15, r11) != r16.e(r15, r12)) goto L106;
        if (p7.j(y7.r(r14, r11), y7.r(r14, r12)) == true) goto L105;
    L106:
        return false;
    L13:
        if (p7.j(y7.r(r14, r11), y7.r(r14, r12)) == true) goto L105;
    L16:
        if (A(r11, r10, r12) == false) goto L106;
        if (p7.j(y7.r(r14, r11), y7.r(r14, r12)) == true) goto L105;
    L21:
        if (A(r11, r10, r12) == false) goto L106;
        w7 r17 = y7.f3227c;
        if (r17.f(r14, r11) == r17.f(r14, r12)) goto L105;
    L26:
        if (A(r11, r10, r12) == false) goto L106;
        w7 r18 = y7.f3227c;
        if (r18.e(r14, r11) == r18.e(r14, r12)) goto L105;
    L31:
        if (A(r11, r10, r12) == false) goto L106;
        w7 r19 = y7.f3227c;
        if (r19.f(r14, r11) == r19.f(r14, r12)) goto L105;
    L36:
        if (A(r11, r10, r12) == false) goto L106;
        w7 r20 = y7.f3227c;
        if (r20.e(r14, r11) == r20.e(r14, r12)) goto L105;
    L41:
        if (A(r11, r10, r12) == false) goto L106;
        w7 r21 = y7.f3227c;
        if (r21.e(r14, r11) == r21.e(r14, r12)) goto L105;
    L46:
        if (A(r11, r10, r12) == false) goto L106;
        w7 r22 = y7.f3227c;
        if (r22.e(r14, r11) == r22.e(r14, r12)) goto L105;
    L51:
        if (A(r11, r10, r12) == false) goto L106;
        if (p7.j(y7.r(r14, r11), y7.r(r14, r12)) == true) goto L105;
    L56:
        if (A(r11, r10, r12) == false) goto L106;
        if (p7.j(y7.r(r14, r11), y7.r(r14, r12)) == true) goto L105;
    L61:
        if (A(r11, r10, r12) == false) goto L106;
        if (p7.j(y7.r(r14, r11), y7.r(r14, r12)) == true) goto L105;
    L66:
        if (A(r11, r10, r12) == false) goto L106;
        if (y7.s(r14, r11) == y7.s(r14, r12)) goto L105;
    L71:
        if (A(r11, r10, r12) == false) goto L106;
        w7 r23 = y7.f3227c;
        if (r23.e(r14, r11) == r23.e(r14, r12)) goto L105;
    L76:
        if (A(r11, r10, r12) == false) goto L106;
        w7 r24 = y7.f3227c;
        if (r24.f(r14, r11) == r24.f(r14, r12)) goto L105;
    L81:
        if (A(r11, r10, r12) == false) goto L106;
        w7 r25 = y7.f3227c;
        if (r25.e(r14, r11) == r25.e(r14, r12)) goto L105;
    L86:
        if (A(r11, r10, r12) == false) goto L106;
        w7 r26 = y7.f3227c;
        if (r26.f(r14, r11) == r26.f(r14, r12)) goto L105;
    L91:
        if (A(r11, r10, r12) == false) goto L106;
        w7 r27 = y7.f3227c;
        if (r27.f(r14, r11) == r27.f(r14, r12)) goto L105;
    L96:
        if (A(r11, r10, r12) == false) goto L106;
        if (Float.floatToIntBits(y7.h(r14, r11)) == Float.floatToIntBits(y7.h(r14, r12))) goto L105;
    L101:
        if (A(r11, r10, r12) == false) goto L106;
        if (Double.doubleToLongBits(y7.a(r14, r11)) != Double.doubleToLongBits(y7.a(r14, r12))) goto L106;
    L105:
        r10 = r10 + 3;
        goto L3
    L107:
        getClass();
        if (((c6) r11).zzb.equals(((c6) r12).zzb) == true) goto L110;
        return false;
    L110:
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final int i(Object r12) {
        int[] r8 = this.f2815a;
        int r9 = r8.length;
        int r10 = 0;
        int r11 = 0;
    L3:
        if (r10 >= r9) goto L97;
        int r13 = w(r10);
        int r14 = r8[r10];
        long r15 = 1048575 & r13;
        int r16 = 1237;
        int r17 = 37;
        switch(((r13 & 267386880) >>> 20)) {
            case 0: goto L95;
            case 1: goto L94;
            case 2: goto L93;
            case 3: goto L92;
            case 4: goto L91;
            case 5: goto L90;
            case 6: goto L89;
            case 7: goto L86;
            case 8: goto L85;
            case 9: goto L82;
            case 10: goto L69;
            case 11: goto L81;
            case 12: goto L80;
            case 13: goto L79;
            case 14: goto L78;
            case 15: goto L76;
            case 16: goto L74;
            case 17: goto L70;
            case 18: goto L69;
            case 19: goto L69;
            case 20: goto L69;
            case 21: goto L69;
            case 22: goto L69;
            case 23: goto L69;
            case 24: goto L69;
            case 25: goto L69;
            case 26: goto L69;
            case 27: goto L69;
            case 28: goto L69;
            case 29: goto L69;
            case 30: goto L69;
            case 31: goto L69;
            case 32: goto L69;
            case 33: goto L69;
            case 34: goto L69;
            case 35: goto L69;
            case 36: goto L69;
            case 37: goto L69;
            case 38: goto L69;
            case 39: goto L69;
            case 40: goto L69;
            case 41: goto L69;
            case 42: goto L69;
            case 43: goto L69;
            case 44: goto L69;
            case 45: goto L69;
            case 46: goto L69;
            case 47: goto L69;
            case 48: goto L69;
            case 49: goto L69;
            case 50: goto L69;
            case 51: goto L66;
            case 52: goto L62;
            case 53: goto L59;
            case 54: goto L56;
            case 55: goto L53;
            case 56: goto L49;
            case 57: goto L46;
            case 58: goto L40;
            case 59: goto L37;
            case 60: goto L34;
            case 61: goto L31;
            case 62: goto L28;
            case 63: goto L25;
            case 64: goto L22;
            case 65: goto L19;
            case 66: goto L16;
            case 67: goto L13;
            case 68: goto L8;
            default: goto L96;
        };
    L69:
        int r18 = r11 * 53;
        int r19 = y7.r(r15, r12).hashCode();
    L11:
        r11 = r19 + r18;
        goto L96
    L70:
        Object r20 = y7.r(r15, r12);
        if (r20 == null) goto L73;
    L72:
        r17 = r20.hashCode();
    L73:
        r11 = (r11 * 53) + r17;
        goto L96
    L74:
        r18 = r11 * 53;
    L75:
        long r21 = y7.f3227c.f(r15, r12);
    L51:
        r19 = e6.a(r21);
        goto L11
    L76:
        r18 = r11 * 53;
    L77:
        r19 = y7.f3227c.e(r15, r12);
        goto L11
    L78:
        r18 = r11 * 53;
        goto L75
    L79:
        r18 = r11 * 53;
        goto L77
    L80:
        r18 = r11 * 53;
        goto L77
    L81:
        r18 = r11 * 53;
        goto L77
    L82:
        r20 = y7.r(r15, r12);
        if (r20 == null) goto L73;
    L85:
        r18 = r11 * 53;
        r19 = ((String) y7.r(r15, r12)).hashCode();
        goto L11
    L86:
        int r22 = r11 * 53;
        boolean r23 = y7.s(r15, r12);
        Charset r24 = e6.f2811a;
        if (r23 == true) goto L43;
    L44:
        r11 = r16 + r22;
    L43:
        r16 = 1231;
        goto L44
    L89:
        r18 = r11 * 53;
        goto L77
    L90:
        r18 = r11 * 53;
        goto L75
    L91:
        r18 = r11 * 53;
        goto L77
    L92:
        r18 = r11 * 53;
        goto L75
    L93:
        r18 = r11 * 53;
        goto L75
    L94:
        r18 = r11 * 53;
        float r25 = y7.h(r15, r12);
    L64:
        r19 = Float.floatToIntBits(r25);
        goto L11
    L95:
        r18 = r11 * 53;
        double r26 = y7.a(r15, r12);
    L68:
        r21 = Double.doubleToLongBits(r26);
        goto L51
    L8:
        if (y(r14, r10, r12) == false) goto L96;
    L9:
        Object r27 = y7.r(r15, r12);
        r18 = r11 * 53;
    L10:
        r19 = r27.hashCode();
        goto L11
    L13:
        if (y(r14, r10, r12) == false) goto L96;
    L14:
        r18 = r11 * 53;
        r19 = e6.a(B(r15, r12));
        goto L11
    L16:
        if (y(r14, r10, r12) == false) goto L96;
    L17:
        r18 = r11 * 53;
        r19 = x(r15, r12);
        goto L11
    L19:
        if (y(r14, r10, r12) == false) goto L96;
    L22:
        if (y(r14, r10, r12) == false) goto L96;
    L25:
        if (y(r14, r10, r12) == false) goto L96;
    L28:
        if (y(r14, r10, r12) == false) goto L96;
    L31:
        if (y(r14, r10, r12) == false) goto L96;
        r18 = r11 * 53;
        r27 = y7.r(r15, r12);
        goto L10
    L34:
        if (y(r14, r10, r12) == false) goto L96;
    L37:
        if (y(r14, r10, r12) == false) goto L96;
        r18 = r11 * 53;
        r19 = ((String) y7.r(r15, r12)).hashCode();
        goto L11
    L40:
        if (y(r14, r10, r12) == false) goto L96;
        r22 = r11 * 53;
        boolean r28 = ((Boolean) y7.r(r15, r12)).booleanValue();
        Charset r29 = e6.f2811a;
        if (r28 == false) goto L44;
    L46:
        if (y(r14, r10, r12) == false) goto L96;
    L47:
        r18 = r11 * 53;
        r19 = x(r15, r12);
        goto L11
    L49:
        if (y(r14, r10, r12) == false) goto L96;
    L50:
        r18 = r11 * 53;
        r21 = B(r15, r12);
        goto L51
    L53:
        if (y(r14, r10, r12) == false) goto L96;
    L56:
        if (y(r14, r10, r12) == false) goto L96;
    L59:
        if (y(r14, r10, r12) == false) goto L96;
    L62:
        if (y(r14, r10, r12) == false) goto L96;
        r18 = r11 * 53;
        r25 = ((Float) y7.r(r15, r12)).floatValue();
        goto L64
    L66:
        if (y(r14, r10, r12) == false) goto L96;
        r18 = r11 * 53;
        r26 = ((Double) y7.r(r15, r12)).doubleValue();
    L96:
        r10 = r10 + 3;
        goto L3
    L97:
        getClass();
        return ((c6) r12).zzb.hashCode() + (r11 * 53);
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final boolean j(Object r18) {
        int r8 = 1048575;
        int r9 = 0;
        int r10 = 0;
    L4:
        if (r10 >= this.f2821g) goto L56;
        int r11 = this.f2820f[r10];
        int[] r12 = this.f2815a;
        int r13 = r12[r11];
        int r14 = w(r11);
        int r15 = r12[r11 + 2];
        int r16 = r15 & 1048575;
        int r17 = 1 << (r15 >>> 20);
        if (r16 == r8) goto L10;
        if (r16 == 1048575) goto L9;
        r9 = f2814n.getInt(r18, r16);
    L9:
        int r19 = r9;
        int r110 = r16;
    L12:
        if ((268435456 & r14) != 0) goto L14;
    L16:
        int r20 = (267386880 & r14) >>> 20;
        if (r20 == 9) goto L51;
        if (r20 == 17) goto L51;
        if (r20 != 27) goto L23;
    L41:
        List r21 = (List) y7.r(r14 & 1048575, r18);
        if (r21.isEmpty() == true) goto L55;
        n7 r22 = D(r11);
        int r23 = 0;
    L45:
        if (r23 >= r21.size()) goto L55;
        if (r22.j(r21.get(r23)) == false) goto L48;
        r23 = r23 + 1;
        goto L45
    L48:
        return false;
    L55:
        r10 = r10 + 1;
        r8 = r110;
        r9 = r19;
        goto L4
    L23:
        if (r20 == 60) goto L37;
        if (r20 == 68) goto L37;
        if (r20 == 49) goto L41;
        if (r20 != 50) goto L55;
        Object r24 = y7.r(r14 & 1048575, r18);
        getClass();
        if (z6.f(r24).isEmpty() == true) goto L55;
        z6.b(E(r11));
        throw null;
    L37:
        if (y(r13, r11, r18) == false) goto L55;
        if (D(r11).j(y7.r(r14 & 1048575, r18)) == true) goto L55;
        return false;
    L51:
        if (t(r11, r110, r19, r17, r18) == false) goto L55;
        if (D(r11).j(y7.r(r14 & 1048575, r18)) == true) goto L55;
        return false;
    L14:
        if (t(r11, r110, r19, r17, r18) == true) goto L16;
        return false;
    L10:
        r110 = r8;
        r19 = r9;
        goto L12
    L56:
        return true;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:218:0x06a2 -> B:209:0x067e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:249:0x0748 -> B:241:0x0727). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:270:0x0795 -> B:260:0x076c). Please report as a decompilation issue!!! */
    public final int k(Object r41, byte[] r42, int r43, int r44, int r45, l5 r46) {
        e7 r8 = this;
        Object r9 = r41;
        r42 = r42;
        r44 = r44;
        r45 = r45;
        l5 r10 = r46;
        if (F(r41) == false) goto L518;
        Unsafe r11 = f2814n;
        int r12 = r43;
        int r13 = -1;
        int r14 = 0;
        int r15 = 0;
        int r16 = 0;
        int r17 = 1048575;
    L5:
        int[] r18 = r8.f2815a;
        z6 r19 = r8.f2826l;
        if (r12 >= r44) goto L493;
        int r110 = r12 + 1;
        byte r20 = r42[r12];
        if (r20 >= 0) goto L10;
        int r21 = z5.e(r20, r42, r110, r10);
        int r111 = r10.f3004a;
    L11:
        int r22 = r111 >>> 3;
        int r23 = r111 & 7;
        int r24 = r8.f2818d;
        int r25 = r21;
        int r26 = r8.f2817c;
        if (r22 <= r13) goto L19;
        int r112 = r14 / 3;
        if (r22 < r26) goto L17;
        if (r22 > r24) goto L17;
        int r27 = r8.a(r22, r112);
    L18:
        int r113 = r27;
    L24:
        t7 r28 = t7.f3153f;
        if (r113 == (-1)) goto L26;
        int r29 = r18[r113 + 1];
        int r30 = (r29 & 267386880) >>> 20;
        int r114 = r111;
        z6 r210 = r19;
        long r115 = r29 & 1048575;
        if (r30 <= 17) goto L29;
        int[] r211 = r18;
        int r116 = r25;
        int r37 = r113;
        Unsafe r117 = r11;
        if (r30 != 27) goto L137;
        if (r23 != 2) goto L136;
        k5 r31 = (k5) ((k6) r117.getObject(r9, r115));
        boolean r32 = r31.d();
        k5 r33 = r31;
        if (r32 == true) goto L135;
        int r34 = r31.size();
        if (r34 != 0) goto L133;
        int r35 = 10;
    L134:
        k6 r36 = r31.c(r35);
        r117.putObject(r9, r115, r36);
        r33 = r36;
        goto L135
    L133:
        r35 = r34 << 1;
    L135:
        r12 = z5.f(r8.D(r37), r114, r42, r116, r44, r33, r46);
        r14 = r37;
        r13 = r22;
        r42 = r42;
        r16 = r16;
        r17 = r17;
        r15 = r114;
        r44 = r44;
        r45 = r45;
        r11 = r117;
        r10 = r46;
        goto L5
    L136:
        int r38 = r17;
        int r212 = r16;
        l5 r39 = r46;
        int r118 = r37;
        t7 r40 = r28;
        byte[] r47 = r42;
        int r119 = r116;
        r211 = r211;
        int r120 = r114;
        Unsafe r121 = r117;
        int r122 = r22;
    L397:
        r42 = r47;
        t7 r213 = r40;
        int r48 = r122;
        Unsafe r214 = r121;
        int r49 = r119;
        int r50 = r120;
        r17 = r38;
        l5 r123 = r39;
        r44 = r44;
    L484:
        if (r50 != r45) goto L488;
        if (r45 == 0) goto L488;
        r12 = r49;
        int r51 = r44;
        r16 = r212;
        int r52 = 1048575;
        r15 = r50;
    L494:
        if (r17 == r52) goto L496;
        r214.putInt(r9, r17, r16);
    L496:
        int r53 = this.f2821g;
    L498:
        if (r53 >= this.f2822h) goto L507;
        int r54 = this.f2820f[r53];
        int r55 = r211[r54];
        Object r56 = y7.r(w(r54) & r52, r9);
        if (r56 == null) goto L504;
        if (C(r54) == null) goto L504;
        r210.getClass();
        x6 r57 = (x6) r56;
        z6.b(E(r54));
        throw null;
    L504:
        r53 = r53 + 1;
        goto L498
    L507:
        if (r45 != 0) goto L512;
        if (r12 != r51) goto L511;
    L514:
        return r12;
    L511:
        throw j6.c();
    L512:
        if (r12 > r51) goto L516;
        if (r15 == r45) goto L514;
    L516:
        throw j6.c();
    L488:
        c6 r58 = (c6) r9;
        t7 r59 = r58.zzb;
        if (r59 != r213) goto L491;
        r59 = t7.f();
        r58.zzb = r59;
    L491:
        int r124 = r50;
        int r60 = z5.d(r50, r42, r49, r44, r59, r46);
        r8 = this;
        r45 = r45;
        r10 = r123;
        r44 = r44;
        r14 = r118;
        r15 = r124;
        r16 = r212;
        r11 = r214;
        r13 = r48;
        r12 = r60;
        goto L5
    L137:
        r38 = r17;
        byte[] r125 = r42;
        r121 = r117;
        r122 = r22;
        r212 = r16;
        l5 r126 = r46;
        t7 r215 = r28;
        Unsafe r61 = f2814n;
        if (r30 > 49) goto L387;
        int r216 = r122;
        Unsafe r217 = r121;
        long r127 = r29;
        k5 r62 = (k5) ((k6) r61.getObject(r9, r115));
        boolean r63 = r62.d();
        k5 r64 = r62;
        if (r63 == true) goto L146;
        int r65 = r62.size();
        if (r65 != 0) goto L144;
        int r66 = 10;
    L145:
        k6 r67 = r62.c(r66);
        r61.putObject(r9, r115, r67);
        r64 = r67;
        goto L146
    L144:
        r66 = r65 << 1;
    L146:
        k5 r68 = r64;
        switch(r30) {
            case 18: goto L369;
            case 19: goto L354;
            case 20: goto L338;
            case 21: goto L338;
            case 22: goto L332;
            case 23: goto L316;
            case 24: goto L299;
            case 25: goto L284;
            case 26: goto L234;
            case 27: goto L229;
            case 28: goto L202;
            case 29: goto L332;
            case 30: goto L195;
            case 31: goto L299;
            case 32: goto L316;
            case 33: goto L179;
            case 34: goto L161;
            case 35: goto L369;
            case 36: goto L354;
            case 37: goto L338;
            case 38: goto L338;
            case 39: goto L332;
            case 40: goto L316;
            case 41: goto L299;
            case 42: goto L284;
            case 43: goto L332;
            case 44: goto L195;
            case 45: goto L299;
            case 46: goto L316;
            case 47: goto L179;
            case 48: goto L161;
            case 49: goto L151;
            default: goto L149;
        };
    L161:
        int r128 = r44;
        int r129 = r37;
        r211 = r211;
        int r130 = r114;
        if (r23 != 2) goto L170;
        s6 r69 = (s6) r68;
        int r70 = z5.H(r125, r116, r126);
        int r71 = r126.f3004a + r70;
    L164:
        if (r70 >= r71) goto L166;
        r70 = z5.J(r125, r70, r126);
        r69.f(t4.b(r126.f3005b));
        goto L164
    L166:
        if (r70 != r71) goto L169;
    L158:
        r12 = r70;
        r44 = r128;
        int r131 = r130;
        r216 = r216;
    L159:
        r118 = r129;
        r217 = r217;
    L382:
        if (r12 == r116) goto L383;
        r45 = r45;
        r42 = r125;
        r10 = r126;
        r44 = r44;
        r13 = r216;
        r11 = r217;
        r14 = r118;
        r15 = r131;
        r16 = r212;
        r17 = r38;
        r8 = this;
        r9 = r41;
        goto L5
    L383:
        r49 = r12;
        r48 = r216;
        r214 = r217;
        r50 = r131;
        r213 = r215;
        r17 = r38;
        r42 = r125;
        r123 = r126;
        r44 = r44;
        r9 = r41;
        goto L484
    L169:
        throw j6.d();
    L170:
        if (r23 != 0) goto L177;
        s6 r72 = (s6) r68;
        r70 = z5.J(r125, r116, r126);
    L172:
        r72.f(t4.b(r126.f3005b));
        if (r70 >= r128) goto L158;
        int r73 = z5.H(r125, r70, r126);
        if (r130 != r126.f3004a) goto L158;
        r70 = z5.J(r125, r73, r126);
    L177:
        r44 = r128;
        r131 = r130;
        r216 = r216;
    L178:
        r118 = r129;
        r217 = r217;
    L381:
        r12 = r116;
        goto L382
    L179:
        r128 = r44;
        r129 = r37;
        r211 = r211;
        r130 = r114;
        if (r23 != 2) goto L188;
        d6 r74 = (d6) r68;
        r70 = z5.H(r125, r116, r126);
        int r75 = r126.f3004a + r70;
    L182:
        if (r70 >= r75) goto L184;
        r70 = z5.H(r125, r70, r126);
        r74.f(t4.a(r126.f3004a));
        goto L182
    L184:
        if (r70 == r75) goto L158;
        throw j6.d();
    L188:
        if (r23 != 0) goto L177;
        d6 r76 = (d6) r68;
        r70 = z5.H(r125, r116, r126);
    L190:
        r76.f(t4.a(r126.f3004a));
        if (r70 >= r128) goto L158;
        int r77 = z5.H(r125, r70, r126);
        if (r130 != r126.f3004a) goto L158;
        r70 = z5.H(r125, r77, r126);
        goto L190
    L195:
        r128 = r44;
        r129 = r37;
        r211 = r211;
        r130 = r114;
        if (r23 != 2) goto L198;
        int r78 = z5.k(r125, r116, r68, r126);
    L200:
        int r79 = r216;
        p7.i(r9, r79, r68, r8.C(r129), r8.f2825k);
    L201:
        r12 = r78;
        r44 = r128;
        r131 = r130;
        r216 = r79;
        goto L159
    L198:
        if (r23 != 0) goto L177;
        r78 = z5.c(r130, r42, r116, r44, r68, r46);
        goto L200
    L202:
        r128 = r44;
        r129 = r37;
        r79 = r216;
        r211 = r211;
        r130 = r114;
        if (r23 != 2) goto L228;
        r78 = z5.H(r125, r116, r126);
        int r80 = r126.f3004a;
        if (r80 < 0) goto L227;
        if (r80 > (r125.length - r78)) goto L225;
        if (r80 != 0) goto L210;
    L209:
        r68.add(p5.f3091t);
    L211:
        if (r78 >= r128) goto L201;
        int r81 = z5.H(r125, r78, r126);
        if (r130 != r126.f3004a) goto L201;
        r78 = z5.H(r125, r81, r126);
        int r82 = r126.f3004a;
        if (r82 < 0) goto L223;
        if (r82 > (r125.length - r78)) goto L221;
        if (r82 == 0) goto L209;
    L210:
        r68.add(p5.h(r78, r125, r82));
        r78 = r78 + r82;
        goto L211
    L221:
        throw j6.d();
    L223:
        throw j6.b();
    L519:
        r68.add(p5.h(r78, r125, r80));
        r78 = r78 + r80;
        goto L211
    L225:
        throw j6.d();
    L227:
        throw j6.b();
    L228:
        r44 = r128;
        r131 = r130;
        r216 = r79;
        goto L178
    L229:
        r211 = r211;
        if (r23 != 2) goto L233;
        n7 r83 = r8.D(r37);
        t7 r84 = r215;
        r126 = r126;
        r125 = r125;
        r12 = z5.f(r83, r114, r42, r116, r44, r68, r46);
        r217 = r217;
        r216 = r216;
        r116 = r116;
        r44 = r44;
        r118 = r37;
        r131 = r114;
    L232:
        r215 = r84;
        goto L382
    L233:
        r126 = r126;
        r125 = r125;
        r44 = r44;
        r118 = r37;
        r116 = r116;
        r131 = r114;
        r215 = r215;
        r217 = r217;
        r216 = r216;
        goto L381
    L234:
        r126 = r126;
        r125 = r125;
        r116 = r116;
        r84 = r215;
        Unsafe r85 = r217;
        int r86 = r216;
        r211 = r211;
        r131 = r114;
        r118 = r37;
        int r87 = r44;
        if (r23 == 2) goto L237;
    L283:
        r217 = r85;
        r216 = r86;
        r44 = r87;
        r215 = r84;
        goto L381
    L237:
        if ((536870912 & r127) != 0) goto L257;
        int r88 = z5.H(r125, r116, r126);
        int r89 = r126.f3004a;
        if (r89 < 0) goto L256;
        if (r89 != 0) goto L520;
    L241:
        r68.add("");
    L244:
        if (r88 >= r87) goto L254;
        int r90 = z5.H(r125, r88, r126);
        if (r131 != r126.f3004a) goto L254;
        r88 = z5.H(r125, r90, r126);
        int r91 = r126.f3004a;
        if (r91 < 0) goto L253;
        if (r91 == 0) goto L241;
        r68.add(new String(r125, r88, r91, e6.f2811a));
        r88 = r88 + r91;
        goto L244
    L253:
        throw j6.b();
    L254:
        r217 = r85;
        r216 = r86;
        r44 = r87;
        r12 = r88;
        goto L232
    L520:
        r68.add(new String(r125, r88, r89, e6.f2811a));
        r88 = r88 + r89;
        goto L244
    L256:
        throw j6.b();
    L257:
        r88 = z5.H(r125, r116, r126);
        int r92 = r126.f3004a;
        if (r92 < 0) goto L282;
        if (r92 != 0) goto L261;
    L260:
        r68.add("");
    L265:
        if (r88 >= r87) goto L254;
        int r93 = z5.H(r125, r88, r126);
        if (r131 != r126.f3004a) goto L254;
        r88 = z5.H(r125, r93, r126);
        int r94 = r126.f3004a;
        if (r94 < 0) goto L278;
        if (r94 == 0) goto L260;
        int r95 = r88 + r94;
        if (c8.d(r88, r125, r95) == false) goto L276;
        r68.add(new String(r125, r88, r94, e6.f2811a));
        r88 = r95;
        goto L265
    L276:
        throw j6.a();
    L278:
        throw j6.b();
    L261:
        int r96 = r88 + r92;
        if (c8.d(r88, r125, r96) == false) goto L280;
        r68.add(new String(r125, r88, r92, e6.f2811a));
        r88 = r96;
        goto L265
    L280:
        throw j6.a();
    L282:
        throw j6.b();
    L284:
        r126 = r126;
        r125 = r125;
        r116 = r116;
        r84 = r215;
        r85 = r217;
        r86 = r216;
        r211 = r211;
        r131 = r114;
        r118 = r37;
        r87 = r44;
        if (r23 != 2) goto L295;
        a2.a.u(r68);
        int r97 = z5.H(r125, r116, r126);
        int r98 = r126.f3004a + r97;
        if (r97 < r98) goto L293;
        if (r97 != r98) goto L292;
    L289:
        r217 = r85;
        r216 = r86;
        r12 = r97;
    L290:
        r44 = r87;
        goto L232
    L292:
        throw j6.d();
    L293:
        z5.J(r125, r97, r126);
        throw null;
    L295:
        if (r23 != 0) goto L283;
        a2.a.u(r68);
        z5.J(r125, r116, r126);
        throw null;
    L299:
        r126 = r126;
        r125 = r125;
        r116 = r116;
        r84 = r215;
        r85 = r217;
        r86 = r216;
        r211 = r211;
        r131 = r114;
        r118 = r37;
        r87 = r44;
        if (r23 != 2) goto L309;
        d6 r99 = (d6) r68;
        r97 = z5.H(r125, r116, r126);
        int r100 = r126.f3004a + r97;
    L302:
        if (r97 >= r100) goto L304;
        r99.f(z5.G(r97, r125));
        r97 = r97 + 4;
        goto L302
    L304:
        if (r97 == r100) goto L289;
        throw j6.d();
    L309:
        if (r23 != 5) goto L283;
        d6 r101 = (d6) r68;
        r101.f(z5.G(r116, r125));
        r12 = r116 + 4;
    L311:
        if (r12 >= r87) goto L315;
        int r102 = z5.H(r125, r12, r126);
        if (r131 != r126.f3004a) goto L315;
        r101.f(z5.G(r102, r125));
        r12 = r102 + 4;
    L315:
        r217 = r85;
        r216 = r86;
        goto L290
    L316:
        r126 = r126;
        r125 = r125;
        r116 = r116;
        r84 = r215;
        r85 = r217;
        r86 = r216;
        r211 = r211;
        r131 = r114;
        r118 = r37;
        r87 = r44;
        if (r23 != 2) goto L326;
        s6 r103 = (s6) r68;
        r97 = z5.H(r125, r116, r126);
        int r104 = r126.f3004a + r97;
    L319:
        if (r97 >= r104) goto L321;
        r103.f(z5.K(r97, r125));
        r97 = r97 + 8;
        goto L319
    L321:
        if (r97 == r104) goto L289;
        throw j6.d();
    L326:
        if (r23 != 1) goto L283;
        s6 r105 = (s6) r68;
        r105.f(z5.K(r116, r125));
        r12 = r116 + 8;
    L328:
        if (r12 >= r87) goto L315;
        int r106 = z5.H(r125, r12, r126);
        if (r131 != r126.f3004a) goto L315;
        r105.f(z5.K(r106, r125));
        r12 = r106 + 8;
        goto L328
    L332:
        r126 = r126;
        r125 = r125;
        r116 = r116;
        r84 = r215;
        r85 = r217;
        r86 = r216;
        r211 = r211;
        r131 = r114;
        r118 = r37;
        r87 = r44;
        if (r23 != 2) goto L335;
        r97 = z5.k(r125, r116, r68, r126);
        goto L289
    L335:
        if (r23 != 0) goto L283;
        r217 = r85;
        r216 = r86;
        r44 = r87;
        r215 = r84;
        int r107 = z5.c(r131, r42, r116, r44, r68, r46);
    L337:
        r12 = r107;
        goto L382
    L338:
        r126 = r126;
        r125 = r125;
        r116 = r116;
        r215 = r215;
        r217 = r217;
        r216 = r216;
        r211 = r211;
        r131 = r114;
        r44 = r44;
        r118 = r37;
        if (r23 != 2) goto L347;
        s6 r108 = (s6) r68;
        int r109 = z5.H(r125, r116, r126);
        int r132 = r126.f3004a + r109;
    L341:
        if (r109 >= r132) goto L343;
        r109 = z5.J(r125, r109, r126);
        r108.f(r126.f3005b);
        goto L341
    L343:
        if (r109 != r132) goto L346;
    L344:
        r12 = r109;
        goto L382
    L346:
        throw j6.d();
    L347:
        if (r23 != 0) goto L381;
        s6 r133 = (s6) r68;
        r109 = z5.J(r125, r116, r126);
    L349:
        r133.f(r126.f3005b);
        if (r109 >= r44) goto L344;
        int r134 = z5.H(r125, r109, r126);
        if (r131 != r126.f3004a) goto L344;
        r109 = z5.J(r125, r134, r126);
        goto L349
    L354:
        r126 = r126;
        r125 = r125;
        r116 = r116;
        r215 = r215;
        r217 = r217;
        r216 = r216;
        r211 = r211;
        r131 = r114;
        r44 = r44;
        r118 = r37;
        if (r23 != 2) goto L365;
        a2.a.u(r68);
        r107 = z5.H(r125, r116, r126);
        int r135 = r126.f3004a + r107;
        if (r107 < r135) goto L362;
        if (r107 == r135) goto L337;
        throw j6.d();
    L362:
        z5.A(r107, r125);
        throw null;
    L365:
        if (r23 != 5) goto L381;
        a2.a.u(r68);
        z5.A(r116, r125);
        throw null;
    L369:
        r126 = r126;
        r125 = r125;
        r116 = r116;
        r215 = r215;
        r217 = r217;
        r216 = r216;
        r211 = r211;
        r131 = r114;
        r44 = r44;
        r118 = r37;
        if (r23 != 2) goto L380;
        a2.a.u(r68);
        r107 = z5.H(r125, r116, r126);
        int r136 = r126.f3004a + r107;
        if (r107 < r136) goto L377;
        if (r107 == r136) goto L337;
        throw j6.d();
    L377:
        z5.b(r107, r125);
        throw null;
    L380:
        if (r23 != 1) goto L381;
        a2.a.u(r68);
        z5.b(r116, r125);
        throw null;
    L149:
        r131 = r114;
        r118 = r37;
        goto L381
    L151:
        if (r23 != 3) goto L149;
        n7 r137 = r8.D(r37);
        r130 = r114;
        int r138 = (r130 & (-8)) | 4;
        r211 = r211;
        r129 = r37;
        r70 = z5.g(r137, r42, r116, r44, r138, r46);
        r68.add(r126.f3006c);
        int r139 = r44;
    L153:
        if (r70 >= r139) goto L157;
        int r140 = z5.H(r125, r70, r126);
        if (r130 != r126.f3004a) goto L157;
        r70 = z5.g(r137, r42, r140, r44, r138, r46);
        r68.add(r126.f3006c);
        r139 = r139;
        r138 = r138;
    L157:
        r128 = r139;
        goto L158
    L387:
        r119 = r116;
        r40 = r215;
        r211 = r211;
        r120 = r114;
        r118 = r37;
        if (r30 == 50) goto L390;
        r123 = r126;
        r9 = r41;
        r42 = r42;
        r213 = r40;
        long r141 = r211[r118 + 2] & 1048575;
        switch(r30) {
            case 51: goto L478;
            case 52: goto L475;
            case 53: goto L472;
            case 54: goto L472;
            case 55: goto L469;
            case 56: goto L465;
            case 57: goto L460;
            case 58: goto L452;
            case 59: goto L437;
            case 60: goto L433;
            case 61: goto L427;
            case 62: goto L469;
            case 63: goto L414;
            case 64: goto L460;
            case 65: goto L465;
            case 66: goto L410;
            case 67: goto L404;
            case 68: goto L402;
            default: goto L400;
        };
    L400:
        r48 = r122;
        r214 = r121;
        int r142 = r119;
        r50 = r120;
        r44 = r44;
        r123 = r123;
        int r143 = r118;
    L481:
        int r144 = r142;
    L482:
        if (r144 == r142) goto L483;
        int r145 = r50;
        r45 = r45;
        r13 = r48;
        r10 = r123;
        r44 = r44;
        r14 = r143;
        r15 = r145;
        r16 = r212;
        r11 = r214;
        r17 = r38;
        r12 = r144;
    L55:
        r8 = this;
        goto L5
    L483:
        r49 = r144;
        r118 = r143;
        r17 = r38;
        goto L484
    L404:
        r48 = r122;
        r214 = r121;
        int r146 = r118;
        int r147 = r119;
        if (r23 != 0) goto L409;
        int r148 = z5.J(r42, r147, r123);
        int r310 = r120;
        r61.putObject(r9, r115, Long.valueOf(t4.b(r123.f3005b)));
        r61.putInt(r9, r141, r48);
        r144 = r148;
    L407:
        r142 = r147;
        r143 = r146;
    L408:
        r50 = r310;
        goto L482
    L409:
        r44 = r44;
        r143 = r146;
        r123 = r123;
        r50 = r120;
        r142 = r147;
        goto L481
    L410:
        r48 = r122;
        r310 = r120;
        r214 = r121;
        r146 = r118;
        r147 = r119;
        if (r23 != 0) goto L413;
        int r149 = z5.H(r42, r147, r123);
        r61.putObject(r9, r115, Integer.valueOf(t4.a(r123.f3004a)));
        r61.putInt(r9, r141, r48);
        r144 = r149;
    L413:
        r44 = r44;
        r142 = r147;
        r143 = r146;
        r123 = r123;
        r50 = r310;
        goto L481
    L414:
        r48 = r122;
        r310 = r120;
        r214 = r121;
        r146 = r118;
        r147 = r119;
        long r150 = r115;
        if (r23 != 0) goto L413;
        int r151 = z5.H(r42, r147, r123);
        int r152 = r123.f3004a;
        f6 r153 = C(r146);
        if (r153 != null) goto L419;
    L420:
        t7 r154 = r213;
        int r155 = r310;
        Object r156 = Integer.valueOf(r152);
    L430:
        r61.putObject(r9, r150, r156);
        r61.putInt(r9, r141, r48);
    L426:
        r44 = r44;
        r144 = r151;
        r142 = r147;
        r123 = r123;
        r213 = r154;
        r143 = r146;
        r50 = r155;
        goto L482
    L419:
        if (r153.c(r152) == true) goto L420;
        c6 r157 = (c6) r9;
        t7 r158 = r157.zzb;
        r154 = r213;
        if (r158 != r154) goto L424;
        r158 = t7.f();
        r157.zzb = r158;
    L424:
        r155 = r310;
        r158.c(r155, Long.valueOf(r152));
        goto L426
    L427:
        r48 = r122;
        r214 = r121;
        r146 = r118;
        r155 = r120;
        r154 = r213;
        r147 = r119;
        r150 = r115;
        if (r23 != 2) goto L431;
        r151 = z5.j(r42, r147, r123);
        r156 = r123.f3006c;
        goto L430
    L431:
        r142 = r147;
        r213 = r154;
        r143 = r146;
    L432:
        r50 = r155;
        goto L481
    L433:
        r48 = r122;
        r155 = r120;
        r214 = r121;
        if (r23 != 2) goto L436;
        Object r159 = m(r48, r118, r9);
        r213 = r213;
        r143 = r118;
        r310 = r155;
        int r160 = z5.i(r159, D(r118), r42, r119, r44, r46);
        p(r48, r143, r9, r159);
        r144 = r160;
        r142 = r119;
        r44 = r44;
        goto L408
    L436:
        r213 = r213;
        r143 = r118;
        r142 = r119;
        goto L432
    L437:
        r48 = r122;
        r50 = r120;
        r123 = r123;
        r214 = r121;
        r143 = r118;
        r44 = r44;
        r142 = r119;
        if (r23 != 2) goto L481;
        int r161 = z5.H(r42, r142, r123);
        int r162 = r123.f3004a;
        if (r162 != 0) goto L444;
        r61.putObject(r9, r115, "");
    L451:
        r61.putInt(r9, r141, r48);
        r144 = r161;
        goto L482
    L444:
        if ((r29 & 536870912) != 0) goto L446;
    L450:
        r61.putObject(r9, r115, new String(r42, r161, r162, e6.f2811a));
        r161 = r161 + r162;
        goto L451
    L446:
        if (c8.d(r161, r42, r161 + r162) == true) goto L450;
        throw j6.a();
    L452:
        r48 = r122;
        r123 = r123;
        r214 = r121;
        r44 = r44;
        r143 = r118;
        r142 = r119;
        long r163 = r115;
        r50 = r120;
        if (r23 != 0) goto L481;
        int r410 = z5.J(r42, r142, r123);
        if (r123.f3005b == 0) goto L457;
        boolean r164 = true;
    L458:
        Object r165 = Boolean.valueOf(r164);
    L459:
        r61.putObject(r9, r163, r165);
        r61.putInt(r9, r141, r48);
        r144 = r410;
        goto L482
    L457:
        r164 = false;
        goto L458
    L460:
        r48 = r122;
        r123 = r123;
        r214 = r121;
        r44 = r44;
        r143 = r118;
        r142 = r119;
        long r166 = r115;
        r50 = r120;
        if (r23 != 5) goto L481;
        Object r167 = Integer.valueOf(z5.G(r142, r42));
    L463:
        r61.putObject(r9, r166, r167);
        r144 = r142 + 4;
    L464:
        r61.putInt(r9, r141, r48);
        goto L482
    L465:
        r48 = r122;
        r123 = r123;
        r214 = r121;
        r44 = r44;
        r143 = r118;
        r142 = r119;
        long r168 = r115;
        r50 = r120;
        if (r23 != 1) goto L481;
        Object r169 = Long.valueOf(z5.K(r142, r42));
    L468:
        r61.putObject(r9, r168, r169);
        r144 = r142 + 8;
        goto L464
    L469:
        r48 = r122;
        r123 = r123;
        r214 = r121;
        r44 = r44;
        r143 = r118;
        r142 = r119;
        r141 = r141;
        r50 = r120;
        if (r23 != 0) goto L481;
        r144 = z5.H(r42, r142, r123);
        r61.putObject(r9, r115, Integer.valueOf(r123.f3004a));
        goto L464
    L472:
        r48 = r122;
        r123 = r123;
        r214 = r121;
        r44 = r44;
        r143 = r118;
        r142 = r119;
        r163 = r115;
        r50 = r120;
        if (r23 != 0) goto L481;
        r410 = z5.J(r42, r142, r123);
        r165 = Long.valueOf(r123.f3005b);
        goto L459
    L475:
        r48 = r122;
        r123 = r123;
        r214 = r121;
        r44 = r44;
        r143 = r118;
        r142 = r119;
        r166 = r115;
        r50 = r120;
        if (r23 != 5) goto L481;
        r167 = Float.valueOf(z5.A(r142, r42));
        goto L463
    L478:
        r48 = r122;
        r123 = r123;
        r214 = r121;
        r44 = r44;
        r143 = r118;
        r142 = r119;
        r168 = r115;
        r50 = r120;
        if (r23 != 1) goto L481;
        r169 = Double.valueOf(z5.b(r142, r42));
        goto L468
    L402:
        if (r23 != 3) goto L400;
        Object r170 = m(r122, r118, r9);
        r214 = r121;
        int r171 = z5.h(r170, D(r118), r42, r119, r44, (r120 & (-8)) | 4, r46);
        p(r122, r118, r9, r170);
        r44 = r44;
        r143 = r118;
        r123 = r123;
        r144 = r171;
        r213 = r213;
        r50 = r120;
        r142 = r119;
        r48 = r122;
        goto L482
    L390:
        if (r23 == 2) goto L391;
        r47 = r42;
        r39 = r126;
        r9 = r41;
        goto L397
    L391:
        Object r172 = E(r118);
        Object r173 = r61.getObject(r41, r115);
        r210.getClass();
        if (z6.g(r173) == false) goto L394;
        x6 r174 = z6.d();
        z6.a(r174, r173);
        r61.putObject(r41, r115, r174);
    L394:
        z6.b(r172);
        throw null;
    L29:
        int r175 = r18[r113 + 2];
        int r218 = 1 << (r175 >>> 20);
        int r176 = r175 & 1048575;
        if (r176 == r17) goto L37;
        if (r17 == 1048575) goto L33;
        r11.putInt(r9, r17, r16);
    L33:
        if (r176 != 1048575) goto L35;
        int r177 = 0;
    L36:
        r17 = r176;
        int r178 = r177;
    L38:
        switch(r30) {
            case 0: goto L120;
            case 1: goto L116;
            case 2: goto L113;
            case 3: goto L113;
            case 4: goto L110;
            case 5: goto L107;
            case 6: goto L104;
            case 7: goto L97;
            case 8: goto L82;
            case 9: goto L78;
            case 10: goto L73;
            case 11: goto L110;
            case 12: goto L57;
            case 13: goto L104;
            case 14: goto L107;
            case 15: goto L52;
            case 16: goto L46;
            case 17: goto L42;
            default: goto L40;
        };
    L40:
        int r311 = r113;
        Unsafe r179 = r11;
        int r180 = r311;
    L123:
        r118 = r180;
        r213 = r28;
        r214 = r179;
        r49 = r25;
        r211 = r18;
        r17 = r17;
        r50 = r114;
        r123 = r10;
        r48 = r22;
        r212 = r178;
        r42 = r42;
        r44 = r44;
        goto L484
    L46:
        int r181 = r113;
        r114 = r114;
        r25 = r25;
        r42 = r42;
        if (r23 != 0) goto L50;
        int r182 = z5.J(r42, r25, r10);
        r11.putLong(r41, r115, t4.b(r10.f3005b));
        int r183 = r178 | r218;
        r11 = r11;
        r10 = r10;
        r42 = r42;
        r44 = r44;
        r45 = r45;
        r13 = r22;
        r15 = r114;
        r14 = r181;
        r8 = this;
        r12 = r182;
    L49:
        r16 = r183;
        goto L5
    L50:
        r10 = r10;
        r22 = r22;
        r179 = r11;
    L51:
        r180 = r181;
        goto L123
    L52:
        r42 = r42;
        r10 = r10;
        Unsafe r184 = r11;
        int r312 = r113;
        r114 = r114;
        r25 = r25;
        if (r23 != 0) goto L56;
        int r185 = z5.H(r42, r25, r10);
        r184.putInt(r9, r115, t4.a(r10.f3004a));
        r16 = r178 | r218;
        r45 = r45;
        r44 = r44;
        r10 = r10;
        r13 = r22;
        r42 = r42;
        r17 = r17;
        r15 = r114;
        r14 = r312;
        r11 = r184;
        r12 = r185;
        goto L55
    L56:
        r22 = r22;
        r180 = r312;
        r179 = r184;
        goto L123
    L57:
        r42 = r42;
        r10 = r10;
        Unsafe r186 = r11;
        int r313 = r113;
        r114 = r114;
        r25 = r25;
        if (r23 != 0) goto L72;
        int r187 = z5.H(r42, r25, r10);
        int r188 = r10.f3004a;
        r12 = r187;
        r8 = this;
        f6 r189 = r8.C(r313);
        if ((r29 & Integer.MIN_VALUE) == 0) goto L64;
        if (r189 == null) goto L64;
        if (r189.c(r188) == true) goto L64;
        c6 r190 = (c6) r9;
        t7 r191 = r190.zzb;
        if (r191 != r28) goto L68;
        r191 = t7.f();
        r190.zzb = r191;
    L68:
        int r192 = r114;
        r191.c(r192, Long.valueOf(r188));
        r16 = r178;
    L69:
        r15 = r192;
        r13 = r22;
        r14 = r313;
        Unsafe r314 = r186;
        r44 = r44;
    L70:
        r11 = r314;
    L64:
        r192 = r114;
        r186.putInt(r9, r115, r188);
        r16 = r178 | r218;
        goto L69
    L72:
        r22 = r22;
        r180 = r313;
        r179 = r186;
        goto L123
    L73:
        r42 = r42;
        r10 = r10;
        int r193 = r113;
        r25 = r25;
        int r194 = r22;
        Unsafe r195 = r11;
        if (r23 != 2) goto L76;
        int r196 = z5.j(r42, r25, r10);
        r195.putObject(r9, r115, r10.f3006c);
        r16 = r178 | r218;
        r44 = r44;
        r13 = r194;
        r42 = r42;
        r17 = r17;
        r11 = r195;
        r14 = r193;
        r15 = r114;
        r45 = r45;
        r12 = r196;
        r10 = r10;
        goto L5
    L76:
        r180 = r193;
        r114 = r114;
    L77:
        r22 = r194;
        r179 = r195;
        goto L123
    L78:
        r42 = r42;
        r10 = r10;
        int r197 = r113;
        r25 = r25;
        r194 = r22;
        r195 = r11;
        if (r23 != 2) goto L81;
        Object r198 = r8.n(r197, r9);
        r44 = r44;
        int r199 = z5.i(r198, r8.D(r197), r42, r25, r44, r46);
        r8.r(r9, r197, r198);
        int r200 = r178 | r218;
        r10 = r10;
        r13 = r194;
        r42 = r42;
        r11 = r195;
        r14 = r197;
        r45 = r45;
        r17 = r17;
        r15 = r114;
        r12 = r199;
        r16 = r200;
        goto L5
    L81:
        r114 = r114;
        r180 = r197;
        goto L77
    L82:
        r42 = r42;
        r10 = r10;
        int r201 = r113;
        r114 = r114;
        r25 = r25;
        int r1100 = r22;
        if (r23 != 2) goto L96;
        if ((r29 & 536870912) == 0) goto L87;
        int r202 = z5.C(r42, r25, r10);
    L92:
        r11.putObject(r9, r115, r10.f3006c);
    L93:
        r16 = r178 | r218;
        r44 = r44;
        r45 = r45;
        r10 = r10;
        r13 = r1100;
        r42 = r42;
        r17 = r17;
        r15 = r114;
        r12 = r202;
        r14 = r201;
        goto L5
    L87:
        r202 = z5.H(r42, r25, r10);
        int r203 = r10.f3004a;
        if (r203 < 0) goto L95;
        if (r203 != 0) goto L91;
        r10.f3006c = "";
        goto L92
    L91:
        r10.f3006c = new String(r42, r202, r203, e6.f2811a);
        r202 = r202 + r203;
        goto L92
    L95:
        throw j6.b();
    L96:
        r22 = r1100;
        r179 = r11;
        r180 = r201;
        goto L123
    L97:
        r42 = r42;
        r10 = r10;
        r201 = r113;
        r114 = r114;
        r25 = r25;
        r1100 = r22;
        if (r23 != 0) goto L96;
        r202 = z5.J(r42, r25, r10);
        if (r10.f3005b == 0) goto L102;
        boolean r204 = true;
    L103:
        y7.n(r9, r115, r204);
        goto L93
    L102:
        r204 = false;
        goto L103
    L104:
        r42 = r42;
        r10 = r10;
        r201 = r113;
        r114 = r114;
        r25 = r25;
        r1100 = r22;
        if (r23 != 5) goto L96;
        r11.putInt(r9, r115, z5.G(r25, r42));
        r202 = r25 + 4;
        goto L93
    L107:
        r42 = r42;
        r10 = r10;
        r201 = r113;
        r114 = r114;
        r25 = r25;
        r1100 = r22;
        if (r23 != 1) goto L96;
        r11.putLong(r41, r115, z5.K(r25, r42));
        r16 = r178 | r218;
        r44 = r44;
        r45 = r45;
        r10 = r10;
        r11 = r11;
        r42 = r42;
        r17 = r17;
        r15 = r114;
        r12 = r25 + 8;
        r14 = r201;
        r13 = r1100;
        goto L5
    L113:
        r42 = r42;
        r10 = r10;
        r181 = r113;
        r114 = r114;
        r25 = r25;
        r22 = r22;
        r179 = r11;
        if (r23 != 0) goto L51;
        int r205 = z5.J(r42, r25, r10);
        r179.putLong(r41, r115, r10.f3005b);
        r183 = r178 | r218;
        r44 = r44;
        r45 = r45;
        r10 = r10;
        r12 = r205;
        r11 = r179;
        r42 = r42;
        r14 = r181;
        r13 = r22;
        r15 = r114;
        goto L49
    L116:
        r42 = r42;
        r10 = r10;
        r114 = r114;
        r25 = r25;
        r22 = r22;
        int r315 = r113;
        r179 = r11;
        r180 = r315;
        if (r23 != 5) goto L123;
        y7.f(r9, r115, z5.A(r25, r42));
        int r206 = r25 + 4;
    L119:
        r16 = r178 | r218;
        r44 = r44;
        r10 = r10;
        r42 = r42;
        r13 = r22;
        r17 = r17;
        r15 = r114;
        r12 = r206;
        r314 = r179;
        r14 = r180;
        goto L70
    L120:
        r42 = r42;
        r10 = r10;
        r114 = r114;
        r25 = r25;
        r22 = r22;
        int r316 = r113;
        r179 = r11;
        r180 = r316;
        if (r23 != 1) goto L123;
        y7.e(r9, r115, z5.b(r25, r42));
        r206 = r25 + 8;
        goto L119
    L42:
        if (r23 != 3) goto L40;
        Object r207 = r8.n(r113, r9);
        int r1101 = r113;
        r12 = z5.h(r207, r8.D(r113), r42, r25, r44, (r22 << 3) | 4, r46);
        r8.r(r9, r1101, r207);
        r16 = r178 | r218;
        r42 = r42;
        r13 = r22;
        r14 = r1101;
        r15 = r114;
    L44:
        r45 = r45;
        goto L5
    L110:
        r42 = r42;
        r10 = r10;
        r181 = r113;
        r114 = r114;
        r25 = r25;
        r22 = r22;
        r179 = r11;
        if (r23 != 0) goto L51;
        int r208 = z5.H(r42, r25, r10);
        r179.putInt(r9, r115, r10.f3004a);
        r16 = r178 | r218;
        r10 = r10;
        r11 = r179;
        r42 = r42;
        r13 = r22;
        r15 = r114;
        r12 = r208;
        r14 = r181;
        goto L44
    L35:
        r177 = r11.getInt(r9, r176);
        goto L36
    L37:
        r178 = r16;
        r17 = r17;
        goto L38
    L26:
        r48 = r22;
        r211 = r18;
        r123 = r10;
        r214 = r11;
        r213 = r28;
        r50 = r111;
        r210 = r19;
        r49 = r25;
        r44 = r44;
        r212 = r16;
        r118 = 0;
    L17:
        r27 = -1;
        goto L18
    L19:
        if (r22 < r26) goto L22;
        if (r22 > r24) goto L22;
        int r209 = r8.a(r22, 0);
    L23:
        r113 = r209;
    L22:
        r209 = -1;
        goto L23
    L10:
        r111 = r20;
        r21 = r110;
        goto L11
    L493:
        r211 = r18;
        r214 = r11;
        r51 = r44;
        r45 = r45;
        r210 = r19;
        r52 = 1048575;
        goto L494
    L518:
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(r41)));
    }

    public final Object m(int r8, int r9, Object r10) {
        n7 r11 = D(r9);
        if (y(r8, r9, r10) == false) goto L5;
        Object r12 = f2814n.getObject(r10, w(r9) & 1048575);
        if (F(r12) == false) goto L9;
        return r12;
    L9:
        c6 r13 = r11.b();
        if (r12 == null) goto L12;
        r11.c(r13, r12);
    L12:
        return r13;
    L5:
        return r11.b();
    }

    public final Object n(int r8, Object r9) {
        n7 r10 = D(r8);
        long r11 = w(r8) & 1048575;
        if (z(r8, r9) == false) goto L5;
        Object r12 = f2814n.getObject(r9, r11);
        if (F(r12) == false) goto L9;
        return r12;
    L9:
        c6 r13 = r10.b();
        if (r12 == null) goto L12;
        r10.c(r13, r12);
    L12:
        return r13;
    L5:
        return r10.b();
    }

    public final void p(int r8, int r9, Object r10, Object r11) {
        f2814n.putObject(r10, w(r9) & 1048575, r11);
        y7.c(r8, this.f2815a[r9 + 2] & 1048575, r10);
    }

    public final void r(Object r8, int r9, Object r10) {
        f2814n.putObject(r8, w(r9) & 1048575, r10);
        u(r9, r8);
    }

    public final void s(Object r8, Object r9, int r10) {
        if (z(r10, r9) == true) goto L5;
        return;
    L5:
        long r11 = w(r10) & 1048575;
        Unsafe r12 = f2814n;
        Object r13 = r12.getObject(r9, r11);
        if (r13 == null) goto L21;
        n7 r14 = D(r10);
        if (z(r10, r8) == false) goto L10;
        Object r15 = r12.getObject(r8, r11);
        if (F(r15) == true) goto L18;
        c6 r16 = r14.b();
        r14.c(r16, r15);
        r12.putObject(r8, r11, r16);
        r15 = r16;
    L18:
        r14.c(r15, r13);
        return;
    L10:
        if (F(r13) == true) goto L12;
        r12.putObject(r8, r11, r13);
    L13:
        u(r10, r8);
        return;
    L12:
        c6 r17 = r14.b();
        r14.c(r17, r13);
        r12.putObject(r8, r11, r17);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + this.f2815a[r10] + " is present but null: " + String.valueOf(r9));
    }

    public final boolean t(int r8, int r9, int r10, int r11, Object r12) {
        if (r9 != 1048575) goto L7;
        return z(r8, r12);
    L7:
        if ((r10 & r11) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    public final void u(int r8, Object r9) {
        int r10 = this.f2815a[r8 + 2];
        long r11 = 1048575 & r10;
        if (r11 != 1048575) goto L5;
        return;
    L5:
        y7.c((1 << (r10 >>> 20)) | y7.f3227c.e(r11, r9), r11, r9);
    }

    public final void v(Object r9, int r10, Object r11) {
        int[] r8 = this.f2815a;
        int r12 = r8[r10];
        if (y(r12, r10, r11) == true) goto L5;
        return;
    L5:
        long r13 = w(r10) & 1048575;
        Unsafe r14 = f2814n;
        Object r15 = r14.getObject(r11, r13);
        if (r15 == null) goto L21;
        n7 r16 = D(r10);
        if (y(r12, r10, r9) == false) goto L10;
        Object r17 = r14.getObject(r9, r13);
        if (F(r17) == true) goto L18;
        c6 r18 = r16.b();
        r16.c(r18, r17);
        r14.putObject(r9, r13, r18);
        r17 = r18;
    L18:
        r16.c(r17, r15);
        return;
    L10:
        if (F(r15) == true) goto L12;
        r14.putObject(r9, r13, r15);
    L13:
        y7.c(r12, r8[r10 + 2] & 1048575, r9);
        return;
    L12:
        c6 r19 = r16.b();
        r16.c(r19, r15);
        r14.putObject(r9, r13, r19);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + r8[r10] + " is present but null: " + String.valueOf(r11));
    }

    public final int w(int r8) {
        int[] r9 = this.f2815a;
        return r9[r8 + 1];
    }

    public final boolean y(int r8, int r9, Object r10) {
        if (y7.f3227c.e(this.f2815a[r9 + 2] & 1048575, r10) != r8) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean z(int r10, Object r11) {
        int r8 = this.f2815a[r10 + 2];
        long r9 = r8 & 1048575;
        if (r9 != 1048575) goto L89;
        int r12 = w(r10);
        long r13 = r12 & 1048575;
        switch(((r12 & 267386880) >>> 20)) {
            case 0: goto L85;
            case 1: goto L81;
            case 2: goto L77;
            case 3: goto L73;
            case 4: goto L69;
            case 5: goto L65;
            case 6: goto L61;
            case 7: goto L59;
            case 8: goto L44;
            case 9: goto L41;
            case 10: goto L37;
            case 11: goto L33;
            case 12: goto L29;
            case 13: goto L25;
            case 14: goto L21;
            case 15: goto L17;
            case 16: goto L13;
            case 17: goto L9;
            default: goto L7;
        };
    L44:
        Object r14 = y7.r(r13, r11);
        if ((r14 instanceof String) == false) goto L51;
        if (((String) r14).isEmpty() == true) goto L49;
        return true;
    L49:
        return false;
    L51:
        if ((r14 instanceof p5) == false) goto L57;
        if (p5.f3091t.equals(r14) == true) goto L55;
        return true;
    L55:
        return false;
    L57:
        throw new IllegalArgumentException();
    L7:
        throw new IllegalArgumentException();
    L9:
        if (y7.r(r13, r11) == null) goto L11;
        return true;
    L11:
        return false;
    L13:
        if (y7.f3227c.f(r13, r11) == 0) goto L15;
        return true;
    L15:
        return false;
    L17:
        if (y7.f3227c.e(r13, r11) == 0) goto L19;
        return true;
    L19:
        return false;
    L21:
        if (y7.f3227c.f(r13, r11) == 0) goto L23;
        return true;
    L23:
        return false;
    L25:
        if (y7.f3227c.e(r13, r11) == 0) goto L27;
        return true;
    L27:
        return false;
    L29:
        if (y7.f3227c.e(r13, r11) == 0) goto L31;
        return true;
    L31:
        return false;
    L33:
        if (y7.f3227c.e(r13, r11) == 0) goto L35;
        return true;
    L35:
        return false;
    L37:
        if (p5.f3091t.equals(y7.r(r13, r11)) == true) goto L39;
        return true;
    L39:
        return false;
    L41:
        if (y7.r(r13, r11) == null) goto L43;
        return true;
    L43:
        return false;
    L59:
        return y7.s(r13, r11);
    L61:
        if (y7.f3227c.e(r13, r11) == 0) goto L63;
        return true;
    L63:
        return false;
    L65:
        if (y7.f3227c.f(r13, r11) == 0) goto L67;
        return true;
    L67:
        return false;
    L69:
        if (y7.f3227c.e(r13, r11) == 0) goto L71;
        return true;
    L71:
        return false;
    L73:
        if (y7.f3227c.f(r13, r11) == 0) goto L75;
        return true;
    L75:
        return false;
    L77:
        if (y7.f3227c.f(r13, r11) == 0) goto L79;
        return true;
    L79:
        return false;
    L81:
        if (Float.floatToRawIntBits(y7.h(r13, r11)) == 0) goto L83;
        return true;
    L83:
        return false;
    L85:
        if (Double.doubleToRawLongBits(y7.a(r13, r11)) == 0) goto L87;
        return true;
    L87:
        return false;
    L89:
        if (((1 << (r8 >>> 20)) & y7.f3227c.e(r9, r11)) == 0) goto L91;
        return true;
    L91:
        return false;
    }
}
