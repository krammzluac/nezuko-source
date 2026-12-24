package j7;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.material3.z;
import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.o0;
import b1.c0;
import c0.e0;
import c0.j1;
import c0.m1;
import c0.n2;
import c0.s2;
import c0.u1;
import c0.v2;
import j.u2;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import l0.a0;
import q.c1;
import r.y1;
import s.b0;
import s.h0;
import s.l0;
import s.r0;
import s.s0;
import s.w;
import s.w2;
import s0.d0;
import u.m0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object[] f5708a = null;

    static {
        f5708a = new Object[0];
    }

    public static final void a(n0.o r22, d0 r23, androidx.compose.material3.a r24, androidx.compose.material3.b r25, r.s r26, i7.f r27, c0.m r28, int r29, int r30) {
        v4.d.m(r27, "content");
        c0.d0 r8 = (c0.d0) r28;
        r8.V(1179621553);
        int r9 = r30 & 1;
        if (r9 == 0) goto L6;
        int r10 = r29 | 6;
        n0.o r11 = r22;
    L14:
        if ((r29 & 112) == 0) goto L16;
        d0 r12 = r23;
    L25:
        if ((r29 & 896) == 0) goto L27;
        androidx.compose.material3.a r13 = r24;
    L36:
        if ((r29 & 7168) == 0) goto L38;
        androidx.compose.material3.b r14 = r25;
    L46:
        int r15 = r30 & 16;
        if (r15 == 0) goto L51;
        r10 = r10 | 24576;
    L49:
        r.s r16 = r26;
    L58:
        if ((r30 & 32) == 0) goto L62;
        int r17 = 196608;
    L60:
        r10 = r10 | r17;
    L68:
        if ((374491 & r10) == 74898) goto L70;
    L73:
        r8.R();
        if ((r29 & 1) != 0) goto L76;
    L90:
        if (r9 == 0) goto L92;
        n0.o r18 = n0.l.f6638s;
    L94:
        if ((r30 & 2) == 0) goto L96;
        r8.U(1266660211);
        d0 r19 = androidx.compose.material3.v.a(b0.e.f2037b, r8);
        r8.q(false);
        r10 = r10 & (-113);
    L98:
        if ((r30 & 4) == 0) goto L100;
        androidx.compose.material3.a r20 = androidx.compose.material3.g.b(0, r8, 24576, 15);
        r10 = r10 & (-897);
    L102:
        if ((r30 & 8) == 0) goto L104;
        r8.U(-574898487);
        androidx.compose.material3.b r21 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
        r8.q(false);
        r10 = r10 & (-7169);
        r14 = r21;
    L104:
        if (r15 != 0) goto L105;
    L88:
        r.s r31 = r16;
    L89:
        androidx.compose.material3.b r210 = r14;
        int r32 = r10;
        r8.r();
        r20.getClass();
        r8.U(-2116091914);
        j1 r33 = e0.C(new s0.r(r20.f708a), r8);
        r8.q(false);
        long r110 = ((s0.r) ((n2) r33).getValue()).f8404a;
        r8.U(1779883118);
        j1 r34 = e0.C(new s0.r(r20.f709b), r8);
        r8.q(false);
        long r111 = ((s0.r) ((n2) r34).getValue()).f8404a;
        r210.getClass();
        r8.U(1757792649);
        r8.U(603878391);
        r8.U(-492369756);
        Object r112 = r8.A();
        s5.e r35 = c0.l.f2533s;
        v2 r113 = v2.f2645a;
        androidx.compose.material3.a r211 = r20;
        float r36 = r210.f713a;
        if (r112 != r35) goto L109;
        r112 = e0.z(new w1.d(r36), r113);
        r8.e0(r112);
    L109:
        r8.q(false);
        r8.q(false);
        r8.q(false);
        float r37 = ((w1.d) ((n2) ((j1) r112)).getValue()).f9602s;
        r8.U(-1763481333);
        r8.U(-1409180589);
        r8.U(-492369756);
        Object r114 = r8.A();
        if (r114 != r35) goto L112;
        r114 = e0.z(new w1.d(r36), r113);
        r8.e0(r114);
    L112:
        r8.q(false);
        r8.q(false);
        r8.q(false);
        float r115 = ((w1.d) ((n2) ((j1) r114)).getValue()).f9602s;
        j0.b r116 = q4.a.C(r8, 664103990, new u.i(r32, 1, r27));
        int r117 = ((12582912 | (r32 & 14)) | (r32 & 112)) | ((r32 << 6) & 3670016);
        z.a(r18, r19, r110, r111, r37, r115, r31, r116, r8, r117, 0);
        androidx.compose.material3.a r38 = r211;
        androidx.compose.material3.b r39 = r210;
    L113:
        u1 r40 = r8.s();
        if (r40 == null) goto L118;
        r40.f2632d = new p.j(r18, r19, r38, r39, r31, r27, r29, r30);
        return;
    L118:
        return;
    L105:
        r31 = null;
        goto L89
    L100:
        r20 = r13;
        goto L102
    L96:
        r19 = r12;
        goto L98
    L92:
        r18 = r11;
        goto L94
    L76:
        if (r8.w() == true) goto L90;
        r8.P();
        if ((r30 & 2) == 0) goto L82;
        r10 = r10 & (-113);
    L82:
        if ((r30 & 4) == 0) goto L85;
        r10 = r10 & (-897);
    L85:
        if ((r30 & 8) == 0) goto L87;
        r10 = r10 & (-7169);
    L87:
        r18 = r11;
        r19 = r12;
        r20 = r13;
        goto L88
    L70:
        if (r8.x() == false) goto L73;
        r8.P();
        r18 = r11;
        r19 = r12;
        r38 = r13;
        r39 = r14;
        r31 = r16;
        goto L113
    L62:
        if ((458752 & r29) != 0) goto L68;
        if (r8.g(r27) == false) goto L66;
        r17 = 131072;
        goto L60
    L66:
        r17 = 65536;
        goto L60
    L51:
        if ((57344 & r29) != 0) goto L49;
        r16 = r26;
        if (r8.e(r16) == false) goto L55;
        int r118 = 16384;
    L56:
        r10 = r10 | r118;
        goto L58
    L55:
        r118 = 8192;
        goto L56
    L38:
        if ((r30 & 8) != 0) goto L42;
        r14 = r25;
        if (r8.e(r14) == false) goto L43;
        int r41 = 2048;
    L44:
        r10 = r10 | r41;
    L43:
        r41 = 1024;
        goto L44
    L42:
        r14 = r25;
        goto L43
    L27:
        if ((r30 & 4) != 0) goto L31;
        r13 = r24;
        if (r8.e(r13) == false) goto L32;
        int r42 = 256;
    L33:
        r10 = r10 | r42;
    L32:
        r42 = 128;
        goto L33
    L31:
        r13 = r24;
        goto L32
    L16:
        if ((r30 & 2) != 0) goto L20;
        r12 = r23;
        if (r8.e(r12) == false) goto L21;
        int r43 = 32;
    L22:
        r10 = r10 | r43;
    L21:
        r43 = 16;
        goto L22
    L20:
        r12 = r23;
        goto L21
    L6:
        if ((r29 & 14) != 0) goto L12;
        r11 = r22;
        if (r8.e(r11) == false) goto L10;
        int r44 = 4;
    L11:
        r10 = r44 | r29;
        goto L14
    L10:
        r44 = 2;
        goto L11
    L12:
        r11 = r22;
        r10 = r29;
        goto L14
    }

    public static final void b(Object r16, n0.o r17, q.z r18, String r19, i7.f r20, c0.m r21, int r22, int r23) {
        v4.d.m(r20, "content");
        c0.d0 r8 = (c0.d0) r21;
        r8.V(-310686752);
        if ((r23 & 1) == 0) goto L6;
        int r9 = r22 | 6;
    L13:
        int r10 = r23 & 2;
        if (r10 == 0) goto L18;
        r9 = r9 | 48;
    L16:
        n0.o r11 = r17;
    L24:
        int r12 = r23 & 4;
        if (r12 == 0) goto L27;
        r9 = r9 | 128;
    L27:
        int r13 = r23 & 8;
        if (r13 == 0) goto L32;
        r9 = r9 | 3072;
    L30:
        String r14 = r19;
    L39:
        if ((r23 & 16) == 0) goto L42;
        r9 = r9 | 24576;
    L48:
        if (r12 == 4) goto L50;
    L55:
        if (r10 == 0) goto L57;
        n0.o r15 = n0.l.f6638s;
    L59:
        if (r12 == 0) goto L61;
        q.z r110 = i8.d.Z(0, null, 7);
    L62:
        if (r13 == 0) goto L64;
        String r111 = "Crossfade";
    L65:
        int r24 = ((r9 & 8) | (r9 & 14)) | ((r9 >> 6) & 112);
        r8.U(2029166765);
        r8.U(-492369756);
        Object r25 = r8.A();
        Object r26 = c0.l.f2533s;
        if (r25 != r26) goto L68;
        r25 = new c1(new q.e0(r16), r111);
        r8.e0(r25);
    L68:
        r8.q(false);
        c1 r27 = (c1) r25;
        int r28 = (r24 & 8) | 48;
        r27.a(r16, r8, (r24 & 14) | r28);
        r8.U(1157296644);
        boolean r29 = r8.e(r27);
        Object r30 = r8.A();
        if (r29 == true) goto L71;
        if (r30 == r26) goto L71;
    L72:
        r8.q(false);
        e0.b(r27, (i7.c) r30, r8);
        r8.q(false);
        int r31 = ((r9 & 112) | 512) | (r9 & 57344);
        c(r27, r15, r110, null, r20, r8, r31, 4);
        n0.o r32 = r15;
        q.z r33 = r110;
        String r34 = r111;
    L73:
        u1 r35 = r8.s();
        if (r35 == null) goto L78;
        r35.f2632d = new p.n(r16, r32, r33, r34, r20, r22, r23, 0);
        return;
    L78:
        return;
    L71:
        r30 = new p.p(r27, 1);
        r8.e0(r30);
        goto L72
    L64:
        r111 = r14;
        goto L65
    L61:
        r110 = r18;
        goto L62
    L57:
        r15 = r11;
        goto L59
    L50:
        if ((46811 & r9) != 9362) goto L55;
        if (r8.x() == false) goto L55;
        r8.P();
        r33 = r18;
        r32 = r11;
        r34 = r14;
        goto L73
    L42:
        if ((r22 & 57344) != 0) goto L48;
        if (r8.e(r20) == false) goto L46;
        int r36 = 16384;
    L47:
        r9 = r9 | r36;
        goto L48
    L46:
        r36 = 8192;
        goto L47
    L32:
        if ((r22 & 7168) != 0) goto L30;
        r14 = r19;
        if (r8.e(r14) == false) goto L36;
        int r37 = 2048;
    L37:
        r9 = r9 | r37;
        goto L39
    L36:
        r37 = 1024;
        goto L37
    L18:
        if ((r22 & 112) != 0) goto L16;
        r11 = r17;
        if (r8.e(r11) == false) goto L22;
        int r38 = 32;
    L23:
        r9 = r9 | r38;
        goto L24
    L22:
        r38 = 16;
        goto L23
    L6:
        if ((r22 & 14) == 0) goto L8;
        r9 = r22;
        goto L13
    L8:
        if (r8.e(r16) == false) goto L10;
        int r39 = 4;
    L11:
        r9 = r39 | r22;
        goto L13
    L10:
        r39 = 2;
        goto L11
    }

    public static final void c(c1 r20, n0.o r21, q.z r22, i7.c r23, i7.f r24, c0.m r25, int r26, int r27) {
        v4.d.m(r20, "<this>");
        v4.d.m(r24, "content");
        c0.d0 r9 = (c0.d0) r25;
        r9.V(679005231);
        if ((r27 & Integer.MIN_VALUE) == 0) goto L6;
        int r8 = r26 | 6;
    L13:
        int r10 = r27 & 1;
        if (r10 == 0) goto L18;
        r8 = r8 | 48;
    L16:
        n0.o r11 = r21;
    L24:
        int r12 = r27 & 2;
        if (r12 == 0) goto L27;
        r8 = r8 | 128;
    L27:
        int r13 = r27 & 4;
        if (r13 == 0) goto L32;
        r8 = r8 | 3072;
    L30:
        i7.c r14 = r23;
    L39:
        if ((r27 & 8) == 0) goto L43;
        r8 = r8 | 24576;
    L41:
        int r15 = r8;
        if (r12 == 2) goto L51;
    L56:
        if (r10 == 0) goto L58;
        n0.o r16 = n0.l.f6638s;
    L59:
        int r17 = 0;
        if (r12 == 0) goto L62;
        q.z r18 = i8.d.Z(0, null, 7);
    L63:
        if (r13 == 0) goto L65;
        r14 = p.o.f6958s;
    L65:
        r9.U(-492369756);
        Object r19 = r9.A();
        s5.e r28 = c0.l.f2533s;
        Object r29 = r19;
        if (r19 != r28) goto L68;
        l0.s r30 = e0.y();
        r30.add(r20.b());
        r9.e0(r30);
        r29 = r30;
    L68:
        r9.q(false);
        l0.s r31 = (l0.s) r29;
        r9.U(-492369756);
        Object r32 = r9.A();
        if (r32 != r28) goto L71;
        r32 = new LinkedHashMap();
        r9.e0(r32);
    L71:
        r9.q(false);
        Map r33 = (Map) r32;
        r9.U(-1621449213);
        Object r34 = r20.b();
        m1 r35 = r20.f7139c;
        if (v4.d.c(r34, r35.getValue()) == false) goto L116;
        if (r31.size() == 1) goto L76;
    L79:
        r9.U(1157296644);
        boolean r36 = r9.e(r20);
        Object r110 = r9.A();
        if (r36 == true) goto L82;
        if (r110 == r28) goto L82;
    L83:
        r9.q(false);
        i7.c r111 = (i7.c) r110;
        v4.d.m(r111, "predicate");
        if ((r31 instanceof RandomAccess) == true) goto L86;
        z6.m.B0(r31, r111);
    L115:
        r33.clear();
        goto L116
    L86:
        int r37 = new o7.e(0, v4.d.K(r31), 1).f6870t;
        if (r37 < 0) goto L89;
        boolean r38 = true;
    L90:
        if (r38 == false) goto L92;
        int r112 = 0;
    L93:
        int r113 = r112;
        int r114 = 0;
    L94:
        if (r38 == false) goto L108;
        if (r113 != r37) goto L100;
        if (r38 == false) goto L99;
        int r115 = r113;
        r38 = false;
    L101:
        Object r116 = r31.get(r113);
        int r210 = r37;
        boolean r117 = r38;
        if (((Boolean) r111.invoke(r116)).booleanValue() == true) goto L103;
        int r39 = r114;
        if (r39 == r113) goto L107;
        r31.set(r39, r116);
    L107:
        r114 = r39 + 1;
    L103:
        r37 = r210;
        r113 = r115;
        r38 = r117;
        goto L94
    L99:
        throw new NoSuchElementException();
    L100:
        r115 = r113 + 1;
        goto L101
    L108:
        int r40 = r114;
        if (r40 >= r31.size()) goto L115;
        int r41 = v4.d.K(r31);
        if (r40 > r41) goto L115;
    L112:
        r31.remove(r41);
        if (r41 == r40) goto L115;
        r41 = r41 - 1;
        goto L112
    L92:
        r112 = r37;
        goto L93
    L89:
        r38 = false;
    L82:
        r110 = new p.p(r20, r17);
        r9.e0(r110);
        goto L83
    L76:
        if (v4.d.c(r31.get(0), r35.getValue()) == false) goto L79;
    L116:
        r9.q(false);
        if (r33.containsKey(r35.getValue()) == true) goto L132;
        ListIterator r42 = r31.listIterator();
        int r43 = 0;
    L119:
        a0 r118 = (a0) r42;
        if (r118.hasNext() == false) goto L125;
        if (v4.d.c(r14.invoke(r118.next()), r14.invoke(r35.getValue())) == true) goto L126;
        r43 = r43 + 1;
    L126:
        if (r43 != (-1)) goto L128;
        r31.add(r35.getValue());
    L129:
        r33.clear();
        int r119 = r31.size();
        int r120 = 0;
    L130:
        if (r120 >= r119) goto L132;
        Object r121 = r31.get(r120);
        Map r44 = r33;
        r44.put(r121, q4.a.C(r9, -1426421288, new p.s(r20, r15, r18, r121, r24)));
        r120 = r120 + 1;
        r31 = r31;
        r33 = r44;
        r14 = r14;
        goto L130
    L128:
        r31.set(r43, r35.getValue());
        goto L129
    L125:
        r43 = -1;
    L132:
        Map r45 = r33;
        l0.s r211 = r31;
        i7.c r46 = r14;
        r9.U(733328855);
        e1.v r47 = u.o.b(n0.a.f6621s, false, r9);
        r9.U(-1323940314);
        w1.b r48 = (w1.b) r9.k(f1.f973e);
        w1.i r49 = (w1.i) r9.k(f1.f979k);
        h2 r50 = (h2) r9.k(f1.f984p);
        g1.m.f4551k.getClass();
        g1.k r51 = g1.l.f4535b;
        j0.b r52 = androidx.compose.ui.layout.a.g(r16);
        int r53 = ((((((r15 >> 3) & 14) << 3) & 112) << 9) & 7168) | 6;
        if ((r9.f2429a instanceof c0.e) == false) goto L159;
        r9.W();
        if (r9.L == false) goto L138;
        r9.l(r51);
    L139:
        r9.f2452x = false;
        e0.G(r9, r47, g1.l.f4538e);
        e0.G(r9, r48, g1.l.f4537d);
        e0.G(r9, r49, g1.l.f4539f);
        y1.l((r53 >> 3) & 112, r52, y1.h(r9, r50, g1.l.f4540g, r9), r9, 2058660585);
        r9.U(-2137368960);
        if (((r53 >> 9) & 10) == 2) goto L142;
    L145:
        r9.U(-1621447954);
        int r54 = r211.size();
        int r55 = 0;
    L146:
        if (r55 >= r54) goto L152;
        l0.s r56 = r211;
        Object r57 = r56.get(r55);
        r9.Q(-450541366, 0, r46.invoke(r57), null);
        i7.e r58 = (i7.e) r45.get(r57);
        if (r58 == null) goto L151;
        r58.invoke(r9, 0);
    L151:
        r9.q(false);
        r55 = r55 + 1;
        r211 = r56;
        goto L146
    L152:
        boolean r122 = false;
        r9.q(false);
        boolean r59 = true;
    L153:
        a2.a.t(r9, r122, r122, r59, r122);
        r9.q(r122);
        i7.c r60 = r46;
        r11 = r16;
        q.z r61 = r18;
    L154:
        u1 r62 = r9.s();
        if (r62 == null) goto L172;
        r62.f2632d = new p.n(r20, r11, r61, r60, r24, r26, r27, 1);
        return;
    L172:
        return;
    L142:
        if (r9.x() == false) goto L145;
        r9.P();
        r59 = true;
        r122 = false;
        goto L153
    L138:
        r9.g0();
        goto L139
    L159:
        e0.w();
        throw null;
    L62:
        r18 = r22;
        goto L63
    L58:
        r16 = r11;
        goto L59
    L51:
        if ((46811 & r15) != 9362) goto L56;
        if (r9.x() == false) goto L56;
        r9.P();
        r61 = r22;
        r60 = r14;
        goto L154
    L43:
        if ((57344 & r26) != 0) goto L41;
        if (r9.e(r24) == false) goto L47;
        int r123 = 16384;
    L48:
        r8 = r8 | r123;
        goto L41
    L47:
        r123 = 8192;
        goto L48
    L32:
        if ((r26 & 7168) != 0) goto L30;
        r14 = r23;
        if (r9.e(r14) == false) goto L36;
        int r124 = 2048;
    L37:
        r8 = r8 | r124;
        goto L39
    L36:
        r124 = 1024;
        goto L37
    L18:
        if ((r26 & 112) != 0) goto L16;
        r11 = r21;
        if (r9.e(r11) == false) goto L22;
        int r63 = 32;
    L23:
        r8 = r8 | r63;
        goto L24
    L22:
        r63 = 16;
        goto L23
    L6:
        if ((r26 & 14) == 0) goto L8;
        r8 = r26;
        goto L13
    L8:
        if (r9.e(r20) == false) goto L10;
        int r64 = 4;
    L11:
        r8 = r64 | r26;
        goto L13
    L10:
        r64 = 2;
        goto L11
    }

    public static final void d(n0.o r8, c0.m r9) {
        v4.d.m(r8, "modifier");
        c0.d0 r10 = (c0.d0) r9;
        r10.U(-72882467);
        m0 r11 = m0.f8908a;
        r10.U(-1323940314);
        w1.b r12 = (w1.b) r10.k(f1.f973e);
        w1.i r13 = (w1.i) r10.k(f1.f979k);
        h2 r14 = (h2) r10.k(f1.f984p);
        g1.m.f4551k.getClass();
        g1.k r15 = g1.l.f4535b;
        j0.b r16 = androidx.compose.ui.layout.a.g(r8);
        if ((r10.f2429a instanceof c0.e) == false) goto L10;
        r10.W();
        if (r10.L == false) goto L7;
        r10.l(r15);
    L8:
        r10.f2452x = false;
        e0.G(r10, r11, g1.l.f4538e);
        e0.G(r10, r12, g1.l.f4537d);
        e0.G(r10, r13, g1.l.f4539f);
        y1.l(0, r16, y1.h(r10, r14, g1.l.f4540g, r10), r10, 2058660585);
        a2.a.t(r10, false, true, false, false);
        return;
    L7:
        r10.g0();
        goto L8
    L10:
        e0.w();
        throw null;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x02ae -> B:101:0x02b3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x0315 -> B:105:0x02bc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0225 -> B:46:0x0194). Please report as a decompilation issue!!! */
    public static final Serializable e(c0 r19, s2 r20, s2 r21, c1.c r22, r0 r23, c7.e r24) {
        if ((r24 instanceof b0) == false) goto L7;
        b0 r8 = (b0) r24;
        int r9 = r8.D;
        if ((r9 & Integer.MIN_VALUE) == 0) goto L7;
        r8.D = r9 - Integer.MIN_VALUE;
    L8:
        Object r10 = r8.C;
        d7.a r11 = d7.a.f4017s;
        int r12 = r8.D;
        int r13 = 1;
        int r14 = 3;
        int r15 = 0;
        b1.q r16 = null;
        if (r12 == 0) goto L20;
        if (r12 == 1) goto L19;
        if (r12 == 2) goto L18;
        if (r12 == 3) goto L17;
        if (r12 != 4) goto L16;
        float r17 = r8.B;
        float r18 = r8.A;
        float r25 = r8.z;
        r13 = r8.f8023y;
        b1.q r110 = r8.f8022x;
        r r111 = (r) r8.f8021w;
        s0 r112 = (s0) r8.f8020v;
        c0 r113 = (c0) r8.f8019u;
        i7.e r26 = (i7.e) r8.f8018t;
        r r27 = (r) r8.f8017s;
        c6.w(r10);
        float r28 = r25;
        float r29 = r18;
        r r30 = r111;
        i7.e r114 = r26;
        r r31 = r27;
        c0 r32 = r113;
    L102:
        if (r110.b() == true) goto L59;
        s0 r115 = r112;
    L105:
        r14 = 3;
        r15 = 0;
        r16 = null;
    L46:
        r8.f8017s = r31;
        r8.f8018t = r114;
        r8.f8019u = r32;
        r8.f8020v = r115;
        r8.f8021w = r30;
        r8.f8022x = r16;
        r8.f8023y = r13;
        r8.z = r28;
        r8.A = r29;
        r8.B = r17;
        r8.D = r14;
        Object r116 = r32.a(b1.j.f2202t, r8);
        if (r116 == r11) goto L127;
        float r117 = r29;
        float r33 = r28;
        r10 = r116;
        i7.e r118 = r114;
        s0 r119 = r115;
        c0 r120 = r32;
        int r34 = r13;
        float r35 = r117;
    L50:
        b1.i r36 = (b1.i) r10;
        List r121 = r36.f2199a;
        int r37 = r121.size();
    L51:
        if (r15 >= r37) goto L56;
        Object r122 = r121.get(r15);
        c0 r123 = r120;
        i7.e r210 = r118;
        List r211 = r121;
        if (b1.p.a(((b1.q) r122).f2214a, r30.f5714s) == true) goto L57;
        r15 = r15 + 1;
        r120 = r123;
        r118 = r210;
        r121 = r211;
    L57:
        r110 = (b1.q) r122;
        if (r110 == null) goto L59;
        if (r110.b() == true) goto L59;
        if (s4.h.k(r110) == false) goto L76;
        List r38 = r36.f2199a;
        int r39 = r38.size();
        int r124 = 0;
    L66:
        if (r124 >= r39) goto L71;
        Object r125 = r38.get(r124);
        if (((b1.q) r125).f2217d == true) goto L72;
        r124 = r124 + 1;
    L72:
        b1.q r126 = (b1.q) r125;
        if (r126 == null) goto L59;
        r30.f5714s = r126.f2214a;
        r28 = r33;
        r29 = r35;
        r13 = r34;
        r115 = r119;
        r14 = 3;
        r15 = 0;
        r16 = null;
        r32 = r123;
        r114 = r210;
        goto L46
    L71:
        r125 = null;
        goto L72
    L76:
        s.q r40 = (s.q) r119;
        int r41 = r40.f8207a;
        long r127 = r110.f2216c;
        switch(r41) {
            case 0: goto L79;
            default: goto L78;
        };
    L78:
        float r42 = r0.c.d(r127);
    L80:
        int r128 = r40.f8207a;
        long r129 = r110.f2219f;
        switch(r128) {
            case 0: goto L83;
            default: goto L82;
        };
    L82:
        float r130 = r0.c.d(r129);
    L84:
        float r43 = r42 - r130;
        switch(r128) {
            case 0: goto L87;
            default: goto L86;
        };
    L86:
        float r131 = r0.c.c(r127);
    L88:
        switch(r128) {
            case 0: goto L90;
            default: goto L89;
        };
    L89:
        float r132 = r0.c.c(r129);
    L91:
        float r44 = r35 + r43;
        r17 = r17 + (r131 - r132);
        if (r34 == 0) goto L94;
        float r45 = Math.abs(r44);
    L96:
        if (r45 >= r33) goto L106;
        b1.j r46 = b1.j.f2203u;
        r8.f8017s = r31;
        r114 = r210;
        r8.f8018t = r114;
        c0 r133 = r123;
        r8.f8019u = r133;
        r8.f8020v = r40;
        r8.f8021w = r30;
        r8.f8022x = r110;
        r8.f8023y = r34;
        r8.z = r33;
        r8.A = r44;
        r8.B = r17;
        r8.D = 4;
        if (r133.a(r46, r8) == r11) goto L128;
        r112 = r40;
        r28 = r33;
        r29 = r44;
        r13 = r34;
        r32 = r133;
        goto L102
    L128:
        return r11;
    L106:
        c0 r134 = r123;
        r114 = r210;
        if (r34 == 0) goto L109;
        long r135 = r40.a(r44 - (Math.signum(r44) * r33), r17);
    L110:
        r114.invoke(r110, new r0.c(r135));
        if (r110.b() == false) goto L117;
        b1.q r136 = r110;
    L113:
        if (r136 != null) goto L124;
        return null;
    L124:
        return new y6.e(r136, new r0.c(r31.f5714s));
    L117:
        r115 = r40;
        r28 = r33;
        r13 = r34;
        r32 = r134;
        r17 = 0.0f;
        r29 = 0.0f;
        goto L105
    L109:
        long r137 = r40.a(r44, r17);
        r135 = r0.c.e(r137, r0.c.g(r33, s7.z.f(r0.c.c(r137) / r45, r0.c.d(r137) / r45)));
        goto L110
    L94:
        r45 = r0.c.b(r40.a(r44, r17));
        goto L96
    L90:
        r132 = r0.c.d(r129);
        goto L91
    L87:
        r131 = r0.c.d(r127);
        goto L88
    L83:
        r130 = r0.c.c(r129);
        goto L84
    L79:
        r42 = r0.c.c(r127);
        goto L80
    L56:
        r123 = r120;
        r210 = r118;
        r122 = null;
        goto L57
    L127:
        return r11;
    L59:
        r136 = null;
        goto L113
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        r17 = r8.B;
        float r47 = r8.A;
        r33 = r8.z;
        int r48 = r8.f8023y;
        r r49 = (r) r8.f8021w;
        s0 r50 = (s0) r8.f8020v;
        r120 = (c0) r8.f8019u;
        i7.e r138 = (i7.e) r8.f8018t;
        r r139 = (r) r8.f8017s;
        c6.w(r10);
        r35 = r47;
        r30 = r49;
        r34 = r48;
        r119 = r50;
        r31 = r139;
        r118 = r138;
        goto L50
    L18:
        r0 r51 = (r0) r8.f8019u;
        c1.c r52 = (c1.c) r8.f8018t;
        r32 = (c0) r8.f8017s;
        c6.w(r10);
    L34:
        b1.q r53 = (b1.q) r10;
        q4.a.j(r52, r53);
        r31 = new r();
        r31.f5714s = r0.c.f7783b;
        s.c0 r140 = new s.c0(r52, r15, r31);
        s.q r54 = w.f8289a;
        v4.d.m(r51, "<this>");
        if (r51 != r0.f8222s) goto L37;
        s.q r55 = w.f8290b;
    L38:
        b1.i r56 = r32.f2159x.f2166v;
        long r141 = r53.f2214a;
        if (w.c(r56, r141) == false) goto L41;
        r136 = null;
        goto L113
    L41:
        h2 r57 = r32.f2159x.f2164t;
        v4.d.m(r57, "$this$pointerSlop");
        if (i8.d.x(r53.f2221h, 2) == false) goto L44;
        r28 = r57.a() * w.f8291c;
    L45:
        r30 = new r();
        r30.f5714s = r141;
        r114 = r140;
        r29 = 0.0f;
        r115 = r55;
        r17 = 0.0f;
        goto L46
    L44:
        r28 = r57.a();
        goto L45
    L37:
        r55 = w.f8289a;
        goto L38
    L19:
        r51 = (r0) r8.f8021w;
        c1.c r58 = (c1.c) r8.f8020v;
        s2 r59 = (s2) r8.f8019u;
        s2 r60 = (s2) r8.f8018t;
        c0 r142 = (c0) r8.f8017s;
        c6.w(r10);
        c1.c r61 = r58;
        s2 r62 = r60;
    L24:
        b1.q r63 = (b1.q) r10;
        if (((Boolean) ((i7.c) r62.getValue()).invoke(r63)).booleanValue() == true) goto L28;
        return null;
    L28:
        if (((Boolean) ((i7.a) r59.getValue()).invoke()).booleanValue() == false) goto L30;
        r63.a();
        q4.a.j(r61, r63);
        return new y6.e(r63, new r0.c(r0.c.f7783b));
    L30:
        r8.f8017s = r142;
        r8.f8018t = r61;
        r8.f8019u = r51;
        r8.f8020v = null;
        r8.f8021w = null;
        r8.D = 2;
        r10 = w2.c(r142, r8, 2);
        if (r10 == r11) goto L126;
        r52 = r61;
        r32 = r142;
        goto L34
    L126:
        return r11;
    L20:
        c6.w(r10);
        b1.j r64 = b1.j.f2201s;
        r8.f8017s = r19;
        r62 = r20;
        r8.f8018t = r62;
        r59 = r21;
        r8.f8019u = r59;
        r61 = r22;
        r8.f8020v = r61;
        r8.f8021w = r23;
        r8.D = 1;
        r10 = w2.b(r19, false, r64, r8);
        if (r10 == r11) goto L125;
        r142 = r19;
        r51 = r23;
        goto L24
    L125:
        return r11;
    L7:
        r8 = new b0(r24);
        goto L8
    }

    public static final Object f(c0 r8, b1.q r9, long r10, c1.c r11, u7.g r12, boolean r13, r0 r14, h0 r15) {
        float r16 = Math.signum(r0.c.c(r9.f2216c));
        long r17 = r9.f2216c;
        float r18 = Math.signum(r0.c.d(r17));
        r12.k(new s.o(r0.c.e(r17, s7.z.f(r0.c.c(r10) * r16, r0.c.d(r10) * r18))));
        if (r13 == false) goto L5;
        r10 = r0.c.g(-1.0f, r10);
    L5:
        r12.k(new s.n(r10));
        return t(r8, r14, r9.f2214a, new s.d0(r11, r12, r13), r15);
    }

    public static final void g(int r8, List r9) {
        int r10 = r9.size();
        if (r8 < 0) goto L7;
        if (r8 >= r10) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException("Index " + r8 + " is out of bounds. The list has " + r10 + " elements.");
    }

    public static final void h(int r8, int r9, List r10) {
        int r11 = r10.size();
        if (r8 > r9) goto L12;
        if (r8 < 0) goto L10;
        if (r9 > r11) goto L8;
        return;
    L8:
        throw new IndexOutOfBoundsException("toIndex (" + r9 + ") is more than than the list size (" + r11 + ')');
    L10:
        throw new IndexOutOfBoundsException(a2.a.l("fromIndex (", r8, ") is less than 0."));
    L12:
        throw new IllegalArgumentException("Indices are out of order. fromIndex (" + r8 + ") is greater than toIndex (" + r9 + ").");
    }

    public static final Object[] i(Object[] r8, int r9, Object r10, Object r11) {
        Object[] r12 = new Object[r8.length + 2];
        z6.k.F(r8, r12, 0, r9, 6);
        z6.k.D(r9 + 2, r9, r8.length, r8, r12);
        r12[r9] = r10;
        r12[r9 + 1] = r11;
        return r12;
    }

    public static final Object[] j(int r8, Object[] r9) {
        Object[] r10 = new Object[r9.length - 2];
        z6.k.F(r9, r10, 0, r8, 6);
        z6.k.D(r8, r8 + 2, r9.length, r9, r10);
        return r10;
    }

    public static final Object[] k(int r8, Object[] r9) {
        Object[] r10 = new Object[r9.length - 1];
        z6.k.F(r9, r10, 0, r8, 6);
        z6.k.D(r8, r8 + 1, r9.length, r9, r10);
        return r10;
    }

    public static final n0.o l(n0.o r8, long r9, d0 r10) {
        v4.d.m(r8, "$this$background");
        v4.d.m(r10, "shape");
        return r8.c(new r.j(new s0.r(r9), r10));
    }

    public static final n0.o m(n0.o r8, i7.c r9, i7.f r10) {
        v4.d.m(r8, "<this>");
        v4.d.m(r9, "inspectorInfo");
        return r8.c(new n0.j(r9, r10));
    }

    public static Drawable n(Context r8, int r9) {
        return u2.d().f(r8, r9);
    }

    public static final int o(KeyEvent r8) {
        int r9 = r8.getAction();
        if (r9 != 0) goto L5;
        return 2;
    L5:
        if (r9 == 1) goto L9;
        return 0;
    L9:
        return 1;
    }

    public static final int p(int r8, int r9) {
        return (r8 >> r9) & 31;
    }

    public static final boolean q(r0.e r8) {
        v4.d.m(r8, "<this>");
        long r9 = r8.f7797e;
        if (r0.a.b(r9) != r0.a.c(r9)) goto L17;
        float r10 = r0.a.b(r9);
        long r11 = r8.f7798f;
        if (r10 != r0.a.b(r11)) goto L17;
        if (r0.a.b(r9) != r0.a.c(r11)) goto L17;
        float r12 = r0.a.b(r9);
        long r13 = r8.f7799g;
        if (r12 != r0.a.b(r13)) goto L17;
        if (r0.a.b(r9) != r0.a.c(r13)) goto L17;
        float r14 = r0.a.b(r9);
        long r15 = r8.f7800h;
        if (r14 != r0.a.b(r15)) goto L17;
        if (r0.a.b(r9) != r0.a.c(r15)) goto L17;
        return true;
    L17:
        return false;
    }

    public static final n0.o r(c0.m r8, n0.o r9) {
        v4.d.m(r8, "<this>");
        v4.d.m(r9, "modifier");
        if (r9.n(n0.k.f6637s) == false) goto L5;
        return r9;
    L5:
        c0.d0 r10 = (c0.d0) r8;
        r10.U(1219399079);
        n0.o r11 = (n0.o) r9.h(n0.l.f6638s, new s.t(5, r8));
        r10.q(false);
        return r11;
    }

    public static void s(View r8, EditorInfo r9, InputConnection r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        if (r9.hintText != null) goto L11;
        ViewParent r11 = r8.getParent();
    L7:
        if ((r11 instanceof View) == false) goto L12;
        r11 = r11.getParent();
        goto L7
    L12:
        return;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008b -> B:29:0x0091). Please report as a decompilation issue!!! */
    public static final Object t(c0 r18, r0 r19, long r20, s.d0 r22, c7.e r23) {
        if ((r23 instanceof l0) == false) goto L7;
        l0 r8 = (l0) r23;
        int r9 = r8.f8163y;
        if ((r9 & Integer.MIN_VALUE) == 0) goto L7;
        r8.f8163y = r9 - Integer.MIN_VALUE;
    L8:
        Object r10 = r8.f8162x;
        d7.a r11 = d7.a.f4017s;
        int r12 = r8.f8163y;
        boolean r13 = true;
        if (r12 == 0) goto L14;
        if (r12 != 1) goto L13;
        r r14 = r8.f8161w;
        c0 r15 = r8.f8160v;
        c0 r16 = r8.f8159u;
        i7.c r17 = r8.f8158t;
        i7.c r110 = r8.f8157s;
        c6.w(r10);
        l0 r21 = r8;
        d7.a r24 = r11;
        r r25 = r14;
        c0 r26 = r16;
    L29:
        b1.i r27 = (b1.i) r10;
        List r111 = r27.f2199a;
        int r112 = r111.size();
        int r113 = 0;
    L30:
        if (r113 >= r112) goto L35;
        Object r114 = r111.get(r113);
        d7.a r115 = r24;
        l0 r116 = r21;
        if (b1.p.a(((b1.q) r114).f2214a, r25.f5714s) == true) goto L36;
        r113 = r113 + 1;
        r24 = r115;
        r21 = r116;
    L36:
        b1.q r117 = (b1.q) r114;
        if (r117 != null) goto L40;
        r117 = null;
    L58:
        if (r117 != null) goto L61;
    L22:
        r117 = null;
    L65:
        if (r117 == null) goto L67;
        r110.invoke(r117);
        y6.l r28 = y6.l.f10897a;
    L68:
        if (r28 != null) goto L72;
        r13 = false;
    L72:
        return Boolean.valueOf(r13);
    L67:
        r28 = null;
        goto L68
    L61:
        if (r117.b() == true) goto L22;
        if (s4.h.k(r117) == true) goto L65;
        r110.invoke(r117);
        d7.a r29 = r115;
        r21 = r116;
        i7.c r30 = r17;
        long r31 = r117.f2214a;
        i7.c r32 = r110;
    L24:
        r r118 = new r();
        r118.f5714s = r31;
        r17 = r30;
        r24 = r29;
        r15 = r26;
    L25:
        r21.f8157s = r32;
        r21.f8158t = r17;
        r21.f8159u = r26;
        r21.f8160v = r15;
        r21.f8161w = r118;
        r21.f8163y = 1;
        Object r33 = r15.a(b1.j.f2202t, r21);
        if (r33 != r24) goto L28;
        return r24;
    L28:
        r r119 = r118;
        r110 = r32;
        r10 = r33;
        r25 = r119;
        goto L29
    L40:
        if (s4.h.k(r117) == false) goto L53;
        List r34 = r27.f2199a;
        int r35 = r34.size();
        int r36 = 0;
    L42:
        if (r36 >= r35) goto L47;
        Object r37 = r34.get(r36);
        if (((b1.q) r37).f2217d == true) goto L48;
        r36 = r36 + 1;
    L48:
        b1.q r38 = (b1.q) r37;
        if (r38 == null) goto L58;
        r25.f5714s = r38.f2214a;
    L74:
        r24 = r115;
        r21 = r116;
        r32 = r110;
        r118 = r25;
        goto L25
    L47:
        r37 = null;
        goto L48
    L53:
        if (((Number) r17.invoke(r117)).floatValue() != 0.0f) goto L55;
        boolean r39 = true;
    L57:
        if ((!r39) == false) goto L74;
    L55:
        r39 = false;
        goto L57
    L35:
        r115 = r24;
        r116 = r21;
        r114 = null;
        goto L36
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        c6.w(r10);
        if (r19 != r0.f8222s) goto L18;
        s.m0 r40 = s.m0.f8169t;
    L17:
        r26 = r18;
        r31 = r20;
        if (w.c(r26.f2159x.f2166v, r31) == false) goto L23;
        r110 = r22;
        goto L22
    L23:
        r29 = r11;
        r21 = r8;
        r30 = r40;
        r32 = r22;
        goto L24
    L18:
        r40 = s.m0.f8170u;
    L7:
        r8 = new l0(r23);
        goto L8
    }

    public static final v.a u(c0.m r8) {
        c0.d0 r9 = (c0.d0) r8;
        r9.U(-1031410916);
        View r10 = (View) r9.k(o0.f1059f);
        r9.U(1157296644);
        boolean r11 = r9.e(r10);
        Object r12 = r9.A();
        if (r11 == false) goto L5;
    L6:
        r12 = new v.a(r10);
        r9.e0(r12);
    L7:
        r9.q(false);
        v.a r13 = (v.a) r12;
        r9.q(false);
        return r13;
    L5:
        if (r12 != c0.l.f2533s) goto L7;
        goto L6
    }

    public static final Object[] v(Collection r8) {
        v4.d.m(r8, "collection");
        int r9 = r8.size();
        Object[] r10 = f5708a;
        if (r9 == 0) goto L32;
        Iterator r11 = r8.iterator();
        if (r11.hasNext() == false) goto L33;
        Object[] r12 = new Object[r9];
        int r13 = 0;
    L9:
        int r14 = r13 + 1;
        r12[r13] = r11.next();
        if (r14 < r12.length) goto L24;
        if (r11.hasNext() == false) goto L34;
        int r15 = ((r14 * 3) + 1) >>> 1;
        if (r15 > r14) goto L21;
        r15 = 2147483645;
        if (r14 < 2147483645) goto L21;
        throw new OutOfMemoryError();
    L21:
        r12 = Arrays.copyOf(r12, r15);
        v4.d.l(r12, "copyOf(result, newSize)");
    L22:
        r13 = r14;
        goto L9
    L34:
        return r12;
    L24:
        if (r11.hasNext() == true) goto L22;
        Object[] r16 = Arrays.copyOf(r12, r14);
        v4.d.l(r16, "copyOf(result, size)");
        return r16;
    L33:
        return r10;
    L32:
        return r10;
    }

    public static final Object[] w(Collection r8, Object[] r9) {
        v4.d.m(r8, "collection");
        r9.getClass();
        int r10 = r8.size();
        int r11 = 0;
        if (r10 == 0) goto L5;
        Iterator r12 = r8.iterator();
        if (r12.hasNext() == true) goto L13;
        if (r9.length <= 0) goto L44;
        r9[0] = null;
        return r9;
    L44:
        return r9;
    L13:
        if (r10 > r9.length) goto L15;
        Object[] r13 = r9;
    L16:
        int r14 = r11 + 1;
        r13[r11] = r12.next();
        if (r14 < r13.length) goto L31;
        if (r12.hasNext() == false) goto L46;
        int r15 = ((r14 * 3) + 1) >>> 1;
        if (r15 > r14) goto L28;
        r15 = 2147483645;
        if (r14 < 2147483645) goto L28;
        throw new OutOfMemoryError();
    L28:
        r13 = Arrays.copyOf(r13, r15);
        v4.d.l(r13, "copyOf(result, newSize)");
    L29:
        r11 = r14;
        goto L16
    L46:
        return r13;
    L31:
        if (r12.hasNext() == true) goto L29;
        if (r13 != r9) goto L34;
        r9[r14] = null;
        return r9;
    L34:
        Object[] r16 = Arrays.copyOf(r13, r14);
        v4.d.l(r16, "copyOf(result, size)");
        return r16;
    L15:
        Object r17 = Array.newInstance(r9.getClass().getComponentType(), r10);
        v4.d.k(r17, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r13 = (Object[]) r17;
        goto L16
    L5:
        if (r9.length <= 0) goto L42;
        r9[0] = null;
        return r9;
    L42:
        return r9;
    }
}
