package s;

import java.util.List;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f8289a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f8290b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f8291c = 0.0f;

    static {
        f8289a = new q(0);
        f8290b = new q(1);
        f8291c = ((float) 0.125d) / 18;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0141 -> B:53:0x014c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x01c8 -> B:79:0x01d2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x021a -> B:23:0x00b1). Please report as a decompilation issue!!! */
    public static final Object a(b1.c0 r20, long r21, int r23, t r24, c7.e r25) {
        b1.c0 r8 = r20;
        if ((r25 instanceof r) == false) goto L7;
        r r9 = (r) r25;
        int r10 = r9.C;
        if ((r10 & Integer.MIN_VALUE) == 0) goto L7;
        r9.C = r10 - Integer.MIN_VALUE;
    L8:
        Object r11 = r9.B;
        d7.a r12 = d7.a.f4017s;
        int r13 = r9.C;
        int r14 = 1;
        b1.q r15 = null;
        if (r13 == 0) goto L16;
        if (r13 == 1) goto L15;
        if (r13 != 2) goto L14;
        float r16 = r9.A;
        float r17 = r9.z;
        float r18 = r9.f8221y;
        int r19 = r9.f8220x;
        b1.q r110 = r9.f8219w;
        j7.r r111 = r9.f8218v;
        b1.c0 r112 = r9.f8217u;
        s0 r113 = r9.f8216t;
        i7.e r114 = r9.f8215s;
        c6.w(r11);
        float r22 = r17;
        i7.e r26 = r114;
        float r27 = r16;
        r8 = r112;
        int r115 = r19;
        float r28 = r18;
    L80:
        if (r110.b() == true) goto L36;
    L53:
        j7.r r116 = r111;
        int r117 = r115;
        s0 r118 = r113;
        r14 = 1;
        r15 = null;
    L23:
        r9.f8215s = r26;
        r9.f8216t = r118;
        r9.f8217u = r8;
        r9.f8218v = r116;
        r9.f8219w = r15;
        r9.f8220x = r117;
        r9.f8221y = r28;
        r9.z = r22;
        r9.A = r27;
        r9.C = r14;
        Object r119 = r8.a(b1.j.f2202t, r9);
        if (r119 != r12) goto L26;
        return r12;
    L26:
        r r120 = r9;
        float r29 = r22;
        r11 = r119;
        r113 = r118;
        r115 = r117;
        r111 = r116;
        float r121 = r28;
        d7.a r30 = r12;
        r r31 = r120;
    L27:
        b1.i r32 = (b1.i) r11;
        List r122 = r32.f2199a;
        int r33 = r122.size();
        int r34 = 0;
    L28:
        if (r34 >= r33) goto L33;
        Object r123 = r122.get(r34);
        int r210 = r33;
        long r35 = ((b1.q) r123).f2214a;
        b1.c0 r124 = r8;
        i7.e r211 = r26;
        if (b1.p.a(r35, r111.f5714s) == true) goto L34;
        r34 = r34 + 1;
        r33 = r210;
        r26 = r211;
        r8 = r124;
    L34:
        b1.q r36 = (b1.q) r123;
        if (r36 == null) goto L36;
        if (r36.b() == true) goto L36;
        if (s4.h.k(r36) == false) goto L54;
        List r37 = r32.f2199a;
        int r38 = r37.size();
        int r39 = 0;
    L43:
        if (r39 >= r38) goto L48;
        Object r40 = r37.get(r39);
        if (((b1.q) r40).f2217d == true) goto L49;
        r39 = r39 + 1;
    L49:
        b1.q r41 = (b1.q) r40;
        if (r41 == null) goto L36;
        r111.f5714s = r41.f2214a;
        r26 = r211;
        r22 = r29;
        r9 = r31;
        r12 = r30;
        r8 = r124;
        r28 = r121;
        goto L53
    L48:
        r40 = null;
        goto L49
    L54:
        q r42 = (q) r113;
        int r43 = r42.f8207a;
        long r44 = r36.f2216c;
        switch(r43) {
            case 0: goto L57;
            default: goto L56;
        };
    L56:
        float r45 = r0.c.d(r44);
    L58:
        int r46 = r42.f8207a;
        long r125 = r36.f2219f;
        switch(r46) {
            case 0: goto L61;
            default: goto L60;
        };
    L60:
        float r126 = r0.c.d(r125);
    L62:
        float r47 = r45 - r126;
        switch(r46) {
            case 0: goto L65;
            default: goto L64;
        };
    L64:
        float r48 = r0.c.c(r44);
    L66:
        switch(r46) {
            case 0: goto L68;
            default: goto L67;
        };
    L67:
        float r49 = r0.c.c(r125);
    L69:
        r22 = r47 + r29;
        r27 = r27 + (r48 - r49);
        if (r115 == 0) goto L72;
        float r50 = Math.abs(r22);
    L74:
        if (r50 >= r121) goto L82;
        b1.j r51 = b1.j.f2203u;
        i7.e r127 = r211;
        r31.f8215s = r127;
        r31.f8216t = r42;
        b1.c0 r52 = r124;
        r31.f8217u = r52;
        r31.f8218v = r111;
        r31.f8219w = r36;
        r31.f8220x = r115;
        r31.f8221y = r121;
        r31.z = r22;
        r31.A = r27;
        r31.C = 2;
        if (r52.a(r51, r31) != r30) goto L78;
        return r30;
    L78:
        r9 = r31;
        r12 = r30;
        r28 = r121;
        r110 = r36;
        r8 = r52;
        r113 = r42;
        r26 = r127;
        goto L80
    L82:
        i7.e r128 = r211;
        b1.c0 r53 = r124;
        if (r115 == 0) goto L85;
        long r54 = r42.a(r22 - (Math.signum(r22) * r121), r27);
    L86:
        r128.invoke(r36, new Float(r0.c.c(r54)));
        if (r36.b() == true) goto L89;
        r9 = r31;
        r12 = r30;
        r8 = r53;
        r28 = r121;
        r116 = r111;
        r117 = r115;
        r27 = 0.0f;
        r22 = 0.0f;
        r14 = 1;
        r15 = null;
        r118 = r42;
        r26 = r128;
        goto L23
    L89:
        return r36;
    L85:
        long r55 = r42.a(r22, r27);
        r54 = r0.c.e(r55, r0.c.g(r121, s7.z.f(r0.c.c(r55) / r50, r0.c.d(r55) / r50)));
        goto L86
    L72:
        r50 = r0.c.b(r42.a(r22, r27));
        goto L74
    L68:
        r49 = r0.c.d(r125);
        goto L69
    L65:
        r48 = r0.c.d(r44);
        goto L66
    L61:
        r126 = r0.c.c(r125);
        goto L62
    L57:
        r45 = r0.c.c(r44);
        goto L58
    L33:
        r124 = r8;
        r211 = r26;
        r123 = null;
    L36:
        return null;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        float r56 = r9.A;
        float r57 = r9.z;
        float r58 = r9.f8221y;
        int r59 = r9.f8220x;
        j7.r r129 = r9.f8218v;
        b1.c0 r130 = r9.f8217u;
        s0 r131 = r9.f8216t;
        i7.e r132 = r9.f8215s;
        c6.w(r11);
        r27 = r56;
        r8 = r130;
        r111 = r129;
        r121 = r58;
        r r133 = r9;
        r29 = r57;
        r26 = r132;
        r113 = r131;
        r115 = r59;
        r30 = r12;
        r31 = r133;
        goto L27
    L16:
        c6.w(r11);
        q r60 = f8289a;
        if (c(r8.f2159x.f2166v, r21) == true) goto L96;
        androidx.compose.ui.platform.h2 r61 = r8.f2159x.f2164t;
        v4.d.m(r61, "$this$pointerSlop");
        boolean r134 = i8.d.x(r23, 2);
        r28 = r61.a();
        if (r134 == false) goto L22;
        r28 = r28 * f8291c;
    L22:
        r116 = new j7.r();
        r116.f5714s = r21;
        r26 = r24;
        r118 = r60;
        r27 = 0.0f;
        r22 = 0.0f;
        r117 = 1;
        goto L23
    L96:
        return null;
    L7:
        r9 = new r(r25);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0075 -> B:23:0x007b). Please report as a decompilation issue!!! */
    public static final Object b(b1.c0 r17, long r18, s r20, c7.e r21) {
        if ((r21 instanceof v) == false) goto L7;
        v r8 = (v) r21;
        int r9 = r8.f8276x;
        if ((r9 & Integer.MIN_VALUE) == 0) goto L7;
        r8.f8276x = r9 - Integer.MIN_VALUE;
    L8:
        Object r10 = r8.f8275w;
        d7.a r11 = d7.a.f4017s;
        int r12 = r8.f8276x;
        boolean r13 = true;
        if (r12 == 0) goto L14;
        if (r12 != 1) goto L13;
        j7.r r14 = r8.f8274v;
        b1.c0 r15 = r8.f8273u;
        b1.c0 r16 = r8.f8272t;
        i7.c r19 = r8.f8271s;
        c6.w(r10);
        v r22 = r8;
        i7.c r23 = r19;
        b1.c0 r24 = r15;
        d7.a r25 = r11;
    L23:
        b1.i r26 = (b1.i) r10;
        List r110 = r26.f2199a;
        int r111 = r110.size();
        int r112 = 0;
    L24:
        if (r112 >= r111) goto L29;
        Object r113 = r110.get(r112);
        if (b1.p.a(((b1.q) r113).f2214a, r14.f5714s) == true) goto L30;
        r112 = r112 + 1;
    L30:
        b1.q r114 = (b1.q) r113;
        if (r114 != null) goto L34;
        r114 = null;
    L52:
        if (r114 != null) goto L55;
    L16:
        b1.q r27 = null;
    L60:
        if (r27 != null) goto L64;
        r13 = false;
    L64:
        return Boolean.valueOf(r13);
    L55:
        if (r114.b() == true) goto L16;
        if (s4.h.k(r114) == false) goto L65;
        r27 = r114;
        goto L60
    L65:
        r23.invoke(r114);
        d7.a r28 = r25;
        b1.c0 r29 = r16;
        long r30 = r114.f2214a;
    L18:
        j7.r r31 = new j7.r();
        r31.f5714s = r30;
        b1.c0 r32 = r29;
        r25 = r28;
        r14 = r31;
    L19:
        r22.f8271s = r23;
        r22.f8272t = r29;
        r22.f8273u = r32;
        r22.f8274v = r14;
        r22.f8276x = 1;
        Object r33 = r32.a(b1.j.f2202t, r22);
        if (r33 != r25) goto L22;
        return r25;
    L22:
        b1.c0 r115 = r32;
        r16 = r29;
        r10 = r33;
        r24 = r115;
        goto L23
    L34:
        if (s4.h.k(r114) == false) goto L47;
        List r34 = r26.f2199a;
        int r35 = r34.size();
        int r36 = 0;
    L36:
        if (r36 >= r35) goto L41;
        Object r116 = r34.get(r36);
        if (((b1.q) r116).f2217d == true) goto L42;
        r36 = r36 + 1;
    L42:
        b1.q r117 = (b1.q) r116;
        if (r117 == null) goto L52;
        r14.f5714s = r117.f2214a;
    L66:
        r29 = r16;
        r32 = r24;
        goto L19
    L41:
        r116 = null;
        goto L42
    L47:
        if (r0.c.c(s4.h.W(r114, true)) != 0.0f) goto L49;
        boolean r37 = true;
    L51:
        if ((!r37) == false) goto L66;
    L49:
        r37 = false;
        goto L51
    L29:
        r113 = null;
        goto L30
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        c6.w(r10);
        r29 = r17;
        r30 = r18;
        if (c(r29.f2159x.f2166v, r30) == true) goto L16;
        r28 = r11;
        r22 = r8;
        r23 = r20;
    L7:
        r8 = new v(r21);
        goto L8
    }

    public static final boolean c(b1.i r8, long r9) {
        List r10 = r8.f2199a;
        int r11 = r10.size();
        boolean r12 = false;
        int r13 = 0;
    L3:
        if (r13 >= r11) goto L8;
        Object r14 = r10.get(r13);
        if (b1.p.a(((b1.q) r14).f2214a, r9) == true) goto L9;
        r13 = r13 + 1;
    L9:
        b1.q r15 = (b1.q) r14;
        if (r15 == null) goto L15;
        if (r15.f2217d != true) goto L15;
        r12 = true;
    L15:
        return true ^ r12;
    L8:
        r14 = null;
        goto L9
    }
}
