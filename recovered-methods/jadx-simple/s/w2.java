package s;

import java.util.List;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f8300a = null;

    static {
        int r8 = 2;
        f8300a = new e0(r8, null);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    public static final Object a(b1.c0 r8, c7.e r9) {
        if ((r9 instanceof a2) == false) goto L7;
        a2 r10 = (a2) r9;
        int r11 = r10.f8015u;
        if ((r11 & Integer.MIN_VALUE) == 0) goto L7;
        r10.f8015u = r11 - Integer.MIN_VALUE;
    L8:
        Object r12 = r10.f8014t;
        d7.a r13 = d7.a.f4017s;
        int r14 = r10.f8015u;
        if (r14 == 0) goto L14;
        if (r14 != 1) goto L13;
        r8 = r10.f8013s;
        c6.w(r12);
    L18:
        b1.i r15 = (b1.i) r12;
        List r16 = r15.f2199a;
        int r17 = r16.size();
        int r18 = 0;
        int r19 = 0;
    L19:
        if (r19 >= r17) goto L21;
        ((b1.q) r16.get(r19)).a();
        r19 = r19 + 1;
        goto L19
    L21:
        List r20 = r15.f2199a;
        int r21 = r20.size();
    L22:
        if (r18 >= r21) goto L28;
        if (((b1.q) r20.get(r18)).f2217d == true) goto L15;
        r18 = r18 + 1;
    L15:
        r10.f8013s = r8;
        r10.f8015u = 1;
        r12 = r8.a(b1.j.f2202t, r10);
        if (r12 != r13) goto L18;
        return r13;
    L28:
        return y6.l.f10897a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        c6.w(r12);
    L7:
        r10 = new a2(r9);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    public static final Object b(b1.c0 r10, boolean r11, b1.j r12, c7.e r13) {
        if ((r13 instanceof y1) == false) goto L7;
        y1 r8 = (y1) r13;
        int r9 = r8.f8335w;
        if ((r9 & Integer.MIN_VALUE) == 0) goto L7;
        r8.f8335w = r9 - Integer.MIN_VALUE;
    L8:
        Object r14 = r8.f8334v;
        d7.a r15 = d7.a.f4017s;
        int r16 = r8.f8335w;
        if (r16 == 0) goto L14;
        if (r16 != 1) goto L13;
        boolean r17 = r8.f8333u;
        b1.j r18 = r8.f8332t;
        b1.c0 r19 = r8.f8331s;
        c6.w(r14);
        r11 = r17;
        r10 = r19;
        r12 = r18;
    L18:
        b1.i r110 = (b1.i) r14;
        List r20 = r110.f2199a;
        int r21 = r20.size();
        int r22 = 0;
    L19:
        if (r22 >= r21) goto L34;
        b1.q r23 = (b1.q) r20.get(r22);
        if (r11 == false) goto L30;
        v4.d.m(r23, "<this>");
        if (r23.b() == true) goto L15;
        if (r23.f2220g == true) goto L15;
        if (r23.f2217d == false) goto L15;
    L32:
        r22 = r22 + 1;
    L15:
        r8.f8331s = r10;
        r8.f8332t = r12;
        r8.f8333u = r11;
        r8.f8335w = 1;
        r14 = r10.a(r12, r8);
        if (r14 != r15) goto L18;
        return r15;
    L30:
        if (s4.h.j(r23) == true) goto L32;
    L34:
        return r110.f2199a.get(0);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        c6.w(r14);
    L7:
        r8 = new y1(r13);
        goto L8
    }

    public static /* synthetic */ Object c(b1.c0 r8, c7.e r9, int r10) {
        if ((r10 & 1) == 0) goto L5;
        boolean r11 = true;
    L7:
        if ((r10 & 2) == 0) goto L9;
        b1.j r12 = b1.j.f2202t;
    L11:
        return b(r8, r11, r12, r9);
    L9:
        r12 = null;
        goto L11
    L5:
        r11 = false;
        goto L7
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c2 -> B:13:0x0030). Please report as a decompilation issue!!! */
    public static final Object d(b1.c0 r17, b1.j r18, c7.e r19) {
        if ((r19 instanceof v2) == false) goto L7;
        v2 r8 = (v2) r19;
        int r9 = r8.f8288v;
        if ((r9 & Integer.MIN_VALUE) == 0) goto L7;
        r8.f8288v = r9 - Integer.MIN_VALUE;
    L8:
        Object r10 = r8.f8287u;
        d7.a r11 = d7.a.f4017s;
        int r12 = r8.f8288v;
        if (r12 == 0) goto L17;
        if (r12 == 1) goto L16;
        if (r12 != 2) goto L15;
        b1.j r13 = r8.f8286t;
        b1.c0 r14 = r8.f8285s;
        c6.w(r10);
    L13:
        d7.a r15 = r11;
        v2 r16 = r8;
        b1.j r20 = r13;
        d7.a r21 = r15;
        List r22 = ((b1.i) r10).f2199a;
        int r23 = r22.size();
        int r24 = 0;
    L45:
        if (r24 >= r23) goto L50;
        if (((b1.q) r22.get(r24)).b() == true) goto L48;
        r24 = r24 + 1;
        goto L45
    L48:
        return null;
    L50:
        b1.c0 r25 = r14;
    L18:
        r16.f8285s = r25;
        r16.f8286t = r20;
        r16.f8288v = 1;
        Object r26 = r25.a(r20, r16);
        if (r26 != r21) goto L21;
        return r21;
    L21:
        r14 = r25;
        r10 = r26;
        d7.a r110 = r21;
        r13 = r20;
        r8 = r16;
        r11 = r110;
    L22:
        b1.i r27 = (b1.i) r10;
        List r28 = r27.f2199a;
        int r111 = r28.size();
        int r112 = 0;
    L23:
        List r113 = r27.f2199a;
        if (r112 >= r111) goto L52;
        b1.q r114 = (b1.q) r28.get(r112);
        v4.d.m(r114, "<this>");
        if (r114.b() == true) goto L32;
        if (r114.f2220g == false) goto L32;
        if (r114.f2217d == true) goto L32;
        r112 = r112 + 1;
    L32:
        int r29 = r113.size();
        int r30 = 0;
    L33:
        if (r30 >= r29) goto L41;
        b1.q r115 = (b1.q) r113.get(r30);
        if (r115.b() == true) goto L40;
        if (s4.h.R(r115, r14.f2159x.z, r14.b()) == true) goto L40;
        r30 = r30 + 1;
    L40:
        return null;
    L41:
        b1.j r31 = b1.j.f2203u;
        r8.f8285s = r14;
        r8.f8286t = r13;
        r8.f8288v = 2;
        r10 = r14.a(r31, r8);
        if (r10 != r11) goto L13;
        return r11;
    L52:
        return r113.get(0);
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r13 = r8.f8286t;
        r14 = r8.f8285s;
        c6.w(r10);
        goto L22
    L17:
        c6.w(r10);
        r25 = r17;
        r21 = r11;
        r16 = r8;
        r20 = r18;
    L7:
        r8 = new v2(r19);
        goto L8
    }
}
