package androidx.compose.ui.focus;

import d0.h;
import e1.f;
import g1.c1;
import g1.i0;
import g1.j1;
import i7.c;
import java.util.Arrays;
import n0.n;
import n0.o;
import o7.e;
import p.d0;
import q0.b;
import q0.l;
import q0.m;
import q0.p;
import q0.q;
import q0.r;
import r.j0;
import r.x0;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final boolean A(q r9, q r10, int r11, c r12) {
        if (r9.C != p.f7369t) goto L76;
        Object[] r8 = new q[16];
        n r13 = r9.f6639s;
        if (r13.B == false) goto L74;
        h r14 = new h();
        r14.f3807s = new n[16];
        r14.f3809u = 0;
        n r15 = r13.f6643w;
        if (r15 != null) goto L10;
        g1.h.b(r14, r13);
    L9:
        int r16 = 0;
    L12:
        if (r14.k() == false) goto L26;
        n r17 = (n) r14.m(r14.f3809u - 1);
        if ((r17.f6641u & 1024) == 0) goto L15;
    L16:
        if (r17 == null) goto L12;
        if ((r17.f6640t & 1024) != 0) goto L20;
        r17 = r17.f6643w;
        goto L16
    L20:
        if ((r17 instanceof q) == false) goto L12;
        q r18 = (q) r17;
        int r19 = r16 + 1;
        if (r8.length >= r19) goto L24;
        r8 = Arrays.copyOf(r8, Math.max(r19, r8.length * 2));
        d.l(r8, "copyOf(this, newSize)");
    L24:
        r8[r16] = r18;
        r16 = r19;
        goto L12
    L15:
        g1.h.b(r14, r17);
        goto L12
    L26:
        r r20 = r.f7373a;
        d.m(r8, "<this>");
        Arrays.sort(r8, 0, r16, r20);
        if (b.a(r11, 1) == false) goto L43;
        int r21 = new e(0, r16 - 1, 1).f6870t;
        if (r21 < 0) goto L59;
        boolean r22 = false;
        int r23 = 0;
    L31:
        if (r22 == false) goto L38;
        q r24 = (q) r8[r23];
        if (t(r24) == false) goto L38;
        if (l(r24, r12) == false) goto L38;
        return true;
    L38:
        if (d.c(r8[r23], r10) == false) goto L40;
        r22 = true;
    L40:
        if (r23 == r21) goto L59;
        r23 = r23 + 1;
    L59:
        if (b.a(r11, 1) == false) goto L61;
    L70:
        return false;
    L61:
        if (r9.n().f7354a == false) goto L70;
        n r110 = g1.h.n(r9, 1024);
        if ((r110 instanceof q) == true) goto L66;
        r110 = null;
    L66:
        if (((q) r110) == null) goto L70;
        return ((Boolean) r12.invoke(r9)).booleanValue();
    L43:
        if (b.a(r11, 2) == false) goto L72;
        int r25 = new e(0, r16 - 1, 1).f6870t;
        if (r25 < 0) goto L59;
        boolean r26 = false;
    L47:
        if (r26 == false) goto L54;
        q r27 = (q) r8[r25];
        if (t(r27) == false) goto L54;
        if (a(r27, r12) == false) goto L54;
        return true;
    L54:
        if (d.c(r8[r25], r10) == false) goto L56;
        r26 = true;
    L56:
        if (r25 == 0) goto L59;
        r25 = r25 - 1;
        goto L47
    L72:
        throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
    L10:
        r14.b(r15);
        goto L9
    L74:
        throw new IllegalStateException("Check failed.".toString());
    L76:
        throw new IllegalStateException("This function should only be used within a parent that has focus.".toString());
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003e -> B:6:0x0023). Please report as a decompilation issue!!! */
    public static final boolean B(q r8, q r9, int r10, c r11) {
        h r12 = new h();
        r12.f3807s = new q[16];
        r12.f3809u = 0;
        n r13 = r8.f6639s;
        if (r13.B == false) goto L46;
        h r14 = new h();
        r14.f3807s = new n[16];
        r14.f3809u = 0;
        n r15 = r13.f6643w;
        if (r15 != null) goto L7;
    L6:
        g1.h.b(r14, r13);
    L9:
        if (r14.k() == false) goto L21;
        r13 = (n) r14.m(r14.f3809u - 1);
        if ((r13.f6641u & 1024) == 0) goto L6;
    L13:
        if (r13 == null) goto L9;
        if ((r13.f6640t & 1024) != 0) goto L17;
        r13 = r13.f6643w;
        goto L13
    L17:
        if ((r13 instanceof q) == false) goto L9;
        r12.b((q) r13);
    L21:
        if (r12.k() == false) goto L44;
        q r16 = g(r12, j(r9), r10);
        if (r16 == null) goto L24;
        if (r16.n().f7354a == true) goto L28;
        Object r17 = r16.n().f7363j.invoke(new b(r10));
        if (d.c((l) r17, l.f7365b) == false) goto L33;
        r17 = null;
    L33:
        l r18 = (l) r17;
        if (r18 != null) goto L36;
        if (n(r16, r9, r10, r11) == true) goto L42;
        r12.l(r16);
        goto L21
    L42:
        return true;
    L36:
        if (d.c(r18, l.f7366c) == false) goto L39;
        return false;
    L39:
        return r18.a(r11);
    L28:
        return ((Boolean) r11.invoke(r16)).booleanValue();
    L24:
        return false;
    L44:
        return false;
    L7:
        r14.b(r15);
        goto L9
    L46:
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final Boolean C(q r8, int r9, d0 r10) {
        int r11 = r8.C.ordinal();
        if (r11 != 0) goto L5;
    L53:
        boolean r12 = h(r8, r9, r10);
    L46:
        return Boolean.valueOf(r12);
    L5:
        if (r11 == 1) goto L15;
        if (r11 == 2) goto L53;
        if (r11 != 3) goto L14;
        if (r8.n().f7354a == false) goto L12;
        return (Boolean) r10.invoke(r8);
    L12:
        return Boolean.FALSE;
    L14:
        throw new androidx.fragment.app.q();
    L15:
        q r13 = o(r8);
        if (r13 == null) goto L52;
        int r14 = r13.C.ordinal();
        if (r14 == 0) goto L44;
        if (r14 == 1) goto L26;
        if (r14 == 2) goto L44;
        if (r14 == 3) goto L25;
        throw new androidx.fragment.app.q();
    L25:
        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
    L26:
        Boolean r15 = C(r13, r9, r10);
        if (d.c(r15, Boolean.FALSE) == true) goto L29;
        return r15;
    L29:
        Object r16 = r13.n().f7364k.invoke(new b(r9));
        if (d.c((l) r16, l.f7365b) == false) goto L33;
        r16 = null;
    L33:
        l r17 = (l) r16;
        if (r17 == null) goto L41;
        if (d.c(r17, l.f7366c) == false) goto L39;
        return null;
    L39:
        return Boolean.valueOf(r17.a(r10));
    L41:
        if (r13.C != p.f7369t) goto L50;
        r13 = f(r13);
        if (r13 != null) goto L44;
        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
    L50:
        throw new IllegalStateException("Check failed.".toString());
    L44:
        r12 = n(r8, r13, r9, r10);
        goto L46
    L52:
        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
    }

    public static final boolean a(q r8, c r9) {
        int r10 = r8.C.ordinal();
        if (r10 == 0) goto L41;
        if (r10 == 1) goto L17;
        if (r10 == 2) goto L41;
        if (r10 != 3) goto L16;
        if (v(r8, r9) == false) goto L11;
    L14:
        return true;
    L11:
        if (r8.n().f7354a == true) goto L13;
        return false;
    L13:
        if (((Boolean) r9.invoke(r8)).booleanValue() == true) goto L14;
        return false;
    L16:
        throw new androidx.fragment.app.q();
    L17:
        q r11 = o(r8);
        if (r11 == null) goto L39;
        int r12 = r11.C.ordinal();
        if (r12 == 0) goto L47;
        if (r12 == 1) goto L29;
        if (r12 == 2) goto L47;
        if (r12 == 3) goto L27;
        throw new androidx.fragment.app.q();
    L27:
        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
    L29:
        if (a(r11, r9) == true) goto L14;
        if (m(r8, r11, 2, r9) == true) goto L14;
        if (r11.n().f7354a == true) goto L35;
        return false;
    L35:
        if (((Boolean) r9.invoke(r11)).booleanValue() == true) goto L14;
        return false;
    L47:
        return m(r8, r11, 2, r9);
    L39:
        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
    L41:
        return v(r8, r9);
    }

    public static final boolean b(r0.d r16, r0.d r17, r0.d r18, int r19) {
        if (c(r19, r18, r16) == false) goto L5;
    L58:
        return false;
    L5:
        if (c(r19, r17, r16) == false) goto L58;
        boolean r8 = b.a(r19, 3);
        float r12 = r18.f7790b;
        float r13 = r18.f7792d;
        float r14 = r18.f7789a;
        float r9 = r18.f7791c;
        float r15 = r16.f7792d;
        float r10 = r16.f7790b;
        float r11 = r16.f7791c;
        float r20 = r16.f7789a;
        if (r8 == false) goto L13;
        if (r20 >= r9) goto L27;
    L57:
        return true;
    L27:
        if (b.a(r19, 3) == true) goto L57;
        if (b.a(r19, 4) == true) goto L57;
        if (b.a(r19, 3) == false) goto L35;
        float r21 = r20 - r17.f7791c;
    L43:
        float r22 = Math.max(0.0f, r21);
        if (b.a(r19, 3) == false) goto L47;
        float r23 = r20 - r14;
    L56:
        if (r22 >= Math.max(1.0f, r23)) goto L58;
    L47:
        if (b.a(r19, 4) == false) goto L50;
        r23 = r9 - r11;
        goto L56
    L50:
        if (b.a(r19, 5) == false) goto L53;
        r23 = r10 - r12;
        goto L56
    L53:
        if (b.a(r19, 6) == false) goto L60;
        r23 = r13 - r15;
        goto L56
    L60:
        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
    L35:
        if (b.a(r19, 4) == false) goto L38;
        r21 = r17.f7789a - r11;
        goto L43
    L38:
        if (b.a(r19, 5) == false) goto L41;
        r21 = r10 - r17.f7792d;
        goto L43
    L41:
        if (b.a(r19, 6) == false) goto L62;
        r21 = r17.f7790b - r15;
        goto L43
    L62:
        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
    L13:
        if (b.a(r19, 4) == false) goto L18;
        if (r11 > r14) goto L57;
    L18:
        if (b.a(r19, 5) == false) goto L23;
        if (r10 < r13) goto L57;
    L23:
        if (b.a(r19, 6) == false) goto L64;
        if (r15 > r12) goto L57;
    L64:
        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
    }

    public static final boolean c(int r8, r0.d r9, r0.d r10) {
        if (b.a(r8, 3) == true) goto L8;
        if (b.a(r8, 4) == true) goto L8;
        if (b.a(r8, 5) == true) goto L18;
        if (b.a(r8, 6) == true) goto L18;
        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
    L18:
        if (r9.f7791c > r10.f7789a) goto L20;
        return false;
    L20:
        if (r9.f7789a >= r10.f7791c) goto L28;
    L11:
        return true;
    L28:
        return false;
    L8:
        if (r9.f7792d > r10.f7790b) goto L10;
        return false;
    L10:
        if (r9.f7790b < r10.f7792d) goto L11;
        return false;
    }

    public static final boolean d(q r8, boolean r9, boolean r10) {
        d.m(r8, "<this>");
        int r11 = r8.C.ordinal();
        p r12 = p.f7371v;
        if (r11 == 0) goto L25;
        if (r11 != 1) goto L6;
        q r13 = o(r8);
        if (r13 != null) goto L19;
    L22:
        r8.C = r12;
        if (r10 == true) goto L24;
    L9:
        return true;
    L24:
        x(r8);
        goto L9
    L19:
        if (d(r13, r9, r10) == true) goto L22;
        return false;
    L6:
        if (r11 != 2) goto L8;
        if (r9 == false) goto L29;
        r8.C = r12;
        if (r10 == false) goto L30;
        x(r8);
        return r9;
    L30:
        return r9;
    L29:
        return r9;
    L8:
        if (r11 == 3) goto L9;
        throw new androidx.fragment.app.q();
    L25:
        r8.C = r12;
        if (r10 == false) goto L9;
        goto L9
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0035 -> B:6:0x001a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0038 -> B:6:0x001a). Please report as a decompilation issue!!! */
    public static final void e(g1.n r8, h r9) {
        n r10 = ((n) r8).f6639s;
        if (r10.B == false) goto L41;
        h r11 = new h();
        r11.f3807s = new n[16];
        r11.f3809u = 0;
        n r12 = r10.f6643w;
        if (r12 != null) goto L7;
    L6:
        g1.h.b(r11, r10);
    L9:
        if (r11.k() == false) goto L39;
        r10 = (n) r11.m(r11.f3809u - 1);
        if ((r10.f6641u & 1024) == 0) goto L6;
        n r13 = r10;
    L13:
        if (r13 == null) goto L6;
        if ((r13.f6640t & 1024) == 0) goto L38;
        if ((r13 instanceof q) == false) goto L38;
        q r14 = (q) r13;
        if (r14.B == false) goto L9;
        if (r14.n().f7354a == true) goto L23;
        Object r15 = r14.n().f7363j.invoke(new b(7));
        if (d.c((l) r15, l.f7365b) == false) goto L28;
        r15 = null;
    L28:
        l r16 = (l) r15;
        if (r16 == null) goto L38;
        if (d.c(r16, l.f7366c) == true) goto L9;
        h r17 = r16.f7367a;
        int r18 = r17.f3809u;
        if (r18 <= 0) goto L9;
        Object[] r19 = r17.f3807s;
        int r20 = 0;
    L35:
        e((m) r19[r20], r9);
        r20 = r20 + 1;
        if (r20 < r18) goto L35;
    L23:
        r9.b(r14);
    L38:
        r13 = r13.f6643w;
        goto L13
    L39:
        return;
    L7:
        r11.b(r12);
        goto L9
    L41:
        throw new IllegalStateException("Check failed.".toString());
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0050 -> B:17:0x0036). Please report as a decompilation issue!!! */
    public static final q f(q r8) {
        d.m(r8, "<this>");
        int r9 = r8.C.ordinal();
        if (r9 != 0) goto L5;
    L36:
        return r8;
    L5:
        if (r9 != 1) goto L7;
        n r10 = r8.f6639s;
        if (r10.B == false) goto L35;
        h r11 = new h();
        r11.f3807s = new n[16];
        r11.f3809u = 0;
        n r12 = r10.f6643w;
        if (r12 != null) goto L18;
    L17:
        g1.h.b(r11, r10);
    L20:
        if (r11.k() == false) goto L33;
        r10 = (n) r11.m(r11.f3809u - 1);
        if ((r10.f6641u & 1024) == 0) goto L17;
    L24:
        if (r10 == null) goto L20;
        if ((r10.f6640t & 1024) != 0) goto L28;
        r10 = r10.f6643w;
        goto L24
    L28:
        if ((r10 instanceof q) == false) goto L20;
        q r13 = f((q) r10);
        if (r13 == null) goto L20;
        return r13;
    L33:
        return null;
    L18:
        r11.b(r12);
        goto L20
    L35:
        throw new IllegalStateException("Check failed.".toString());
    L7:
        if (r9 == 2) goto L36;
        if (r9 != 3) goto L12;
        return null;
    L12:
        throw new androidx.fragment.app.q();
    }

    public static final q g(h r11, r0.d r12, int r13) {
        if (b.a(r13, 3) == false) goto L7;
        float r8 = r12.c() + 1;
    L5:
        r0.d r9 = r12.e(r8, 0.0f);
    L16:
        int r10 = r11.f3809u;
        q r14 = null;
        if (r10 <= 0) goto L38;
        Object[] r15 = r11.f3807s;
        int r16 = 0;
    L19:
        q r17 = (q) r15[r16];
        if (t(r17) == false) goto L36;
        r0.d r18 = j(r17);
        if (r(r13, r18, r12) == false) goto L36;
        if (r(r13, r9, r12) == true) goto L28;
    L35:
        r14 = r17;
        r9 = r18;
        goto L36
    L28:
        if (b(r12, r18, r9, r13) == true) goto L35;
        if (b(r12, r9, r18, r13) == true) goto L36;
        if (s(r13, r12, r18) < s(r13, r12, r9)) goto L35;
    L36:
        r16 = r16 + 1;
        if (r16 < r10) goto L19;
    L38:
        return r14;
    L7:
        if (b.a(r13, 4) == false) goto L10;
        r8 = -(r12.c() + 1);
        goto L5
    L10:
        if (b.a(r13, 5) == false) goto L14;
        float r19 = r12.b() + 1;
    L12:
        r9 = r12.e(0.0f, r19);
        goto L16
    L14:
        if (b.a(r13, 6) == false) goto L40;
        r19 = -(r12.b() + 1);
        goto L12
    L40:
        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
    }

    public static final boolean h(q r8, int r9, c r10) {
        d.m(r8, "$this$findChildCorrespondingToFocusEnter");
        Object r11 = r8.n().f7363j.invoke(new b(r9));
        Object r12 = null;
        if (d.c((l) r11, l.f7365b) == false) goto L6;
        r11 = null;
    L6:
        l r13 = (l) r11;
        if (r13 != null) goto L9;
        h r14 = new h();
        r14.f3807s = new q[16];
        r14.f3809u = 0;
        e(r8, r14);
        if (r14.f3809u > 1) goto L24;
        if (r14.j() == true) goto L19;
        r12 = r14.f3807s[0];
    L19:
        q r15 = (q) r12;
        if (r15 != null) goto L22;
        return false;
    L22:
        return ((Boolean) r10.invoke(r15)).booleanValue();
    L24:
        if (b.a(r9, 7) == false) goto L27;
        r9 = 4;
    L27:
        if (b.a(r9, 4) == false) goto L30;
    L31:
        r0.d r16 = j(r8);
        float r17 = r16.f7790b;
        float r18 = r16.f7789a;
        r0.d r19 = new r0.d(r18, r17, r18, r17);
    L38:
        q r20 = g(r14, r19, r9);
        if (r20 != null) goto L41;
        return false;
    L41:
        return ((Boolean) r10.invoke(r20)).booleanValue();
    L30:
        if (b.a(r9, 6) == true) goto L31;
        if (b.a(r9, 3) == false) goto L36;
    L37:
        r0.d r21 = j(r8);
        float r22 = r21.f7792d;
        float r23 = r21.f7791c;
        r19 = new r0.d(r23, r22, r23, r22);
        goto L38
    L36:
        if (b.a(r9, 5) == true) goto L37;
        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
    L9:
        if (d.c(r13, l.f7366c) == false) goto L12;
        return false;
    L12:
        return r13.a(r10);
    }

    public static final o i(o r8, c r9) {
        d.m(r8, "<this>");
        return r8.c(new FocusPropertiesElement(r9));
    }

    public static final r0.d j(q r8) {
        d.m(r8, "<this>");
        c1 r9 = r8.f6645y;
        if (r9 == null) goto L7;
        r0.d r10 = ((c1) androidx.compose.ui.layout.a.e(r9)).w(r9, false);
        if (r10 == null) goto L7;
        return r10;
    L7:
        return r0.d.f7788e;
    }

    public static final o k(o r8, l r9) {
        d.m(r8, "<this>");
        d.m(r9, "focusRequester");
        return r8.c(new FocusRequesterElement(r9));
    }

    public static final boolean l(q r8, c r9) {
        int r10 = r8.C.ordinal();
        if (r10 == 0) goto L27;
        if (r10 != 1) goto L7;
        q r11 = o(r8);
        if (r11 == null) goto L25;
        if (l(r11, r9) == false) goto L21;
        return true;
    L21:
        if (m(r8, r11, 1, r9) == true) goto L30;
        return false;
    L30:
        return true;
    L25:
        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
    L7:
        if (r10 == 2) goto L27;
        if (r10 != 3) goto L15;
        if (r8.n().f7354a == false) goto L27;
        return ((Boolean) r9.invoke(r8)).booleanValue();
    L15:
        throw new androidx.fragment.app.q();
    L27:
        return w(r8, r9);
    }

    public static final boolean m(q r8, q r9, int r10, c r11) {
        if (A(r8, r9, r10, r11) == false) goto L6;
        return true;
    L6:
        a2.a.v(r8.g(f.f4099a));
        return false;
    }

    public static final boolean n(q r8, q r9, int r10, c r11) {
        if (B(r8, r9, r10, r11) == false) goto L6;
        return true;
    L6:
        a2.a.v(r8.g(f.f4099a));
        return false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003c -> B:8:0x0021). Please report as a decompilation issue!!! */
    public static final q o(q r8) {
        d.m(r8, "<this>");
        n r9 = r8.f6639s;
        boolean r10 = r9.B;
        if (r10 == true) goto L5;
        return null;
    L5:
        if (r10 == false) goto L30;
        h r11 = new h();
        r11.f3807s = new n[16];
        r11.f3809u = 0;
        n r12 = r9.f6643w;
        if (r12 != null) goto L9;
    L8:
        g1.h.b(r11, r9);
    L11:
        if (r11.k() == false) goto L28;
        r9 = (n) r11.m(r11.f3809u - 1);
        if ((r9.f6641u & 1024) == 0) goto L8;
    L15:
        if (r9 == null) goto L11;
        if ((r9.f6640t & 1024) != 0) goto L19;
        r9 = r9.f6643w;
        goto L15
    L19:
        if ((r9 instanceof q) == false) goto L11;
        q r13 = (q) r9;
        int r14 = r13.C.ordinal();
        if (r14 == 0) goto L26;
        if (r14 == 1) goto L26;
        if (r14 != 2) goto L11;
    L26:
        return r13;
    L28:
        return null;
    L9:
        r11.b(r12);
        goto L11
    L30:
        throw new IllegalStateException("Check failed.".toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003a -> B:6:0x001f). Please report as a decompilation issue!!! */
    public static final p p(q0.c r8) {
        d.m(r8, "<this>");
        n r9 = ((n) r8).f6639s;
        if (r9.B == false) goto L29;
        h r10 = new h();
        r10.f3807s = new n[16];
        r10.f3809u = 0;
        n r11 = r9.f6643w;
        if (r11 != null) goto L7;
    L6:
        g1.h.b(r10, r9);
    L9:
        if (r10.k() == false) goto L27;
        r9 = (n) r10.m(r10.f3809u - 1);
        if ((r9.f6641u & 1024) == 0) goto L6;
    L13:
        if (r9 == null) goto L9;
        if ((r9.f6640t & 1024) != 0) goto L17;
        r9 = r9.f6643w;
        goto L13
    L17:
        if ((r9 instanceof q) == false) goto L9;
        p r12 = ((q) r9).C;
        int r13 = r12.ordinal();
        if (r13 == 0) goto L24;
        if (r13 == 1) goto L24;
        if (r13 != 2) goto L9;
    L24:
        return r12;
    L27:
        return p.f7371v;
    L7:
        r10.b(r11);
        goto L9
    L29:
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final void q(q r8) {
        g1.h.o(r8, new j0(6, r8));
        int r9 = r8.C.ordinal();
        if (r9 != 1) goto L5;
    L7:
        r8.C = p.f7368s;
        return;
    L5:
        if (r9 == 3) goto L7;
    }

    public static final boolean r(int r8, r0.d r9, r0.d r10) {
        boolean r11 = b.a(r8, 3);
        float r12 = r9.f7789a;
        float r13 = r9.f7791c;
        float r14 = r10.f7789a;
        float r15 = r10.f7791c;
        if (r11 == false) goto L12;
        if (r15 > r13) goto L9;
        if (r14 >= r13) goto L9;
        return false;
    L9:
        if (r14 <= r12) goto L41;
    L10:
        return true;
    L41:
        return false;
    L12:
        if (b.a(r8, 4) == true) goto L14;
        boolean r16 = b.a(r8, 5);
        float r17 = r9.f7790b;
        float r18 = r9.f7792d;
        float r19 = r10.f7790b;
        float r20 = r10.f7792d;
        if (r16 == false) goto L30;
        if (r20 > r18) goto L27;
        if (r19 >= r18) goto L27;
        return false;
    L27:
        if (r19 > r17) goto L10;
        return false;
    L30:
        if (b.a(r8, 6) == false) goto L40;
        if (r19 < r17) goto L36;
        if (r20 <= r17) goto L36;
        return false;
    L36:
        if (r20 < r18) goto L10;
        return false;
    L40:
        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
    L14:
        if (r14 < r12) goto L18;
        if (r15 <= r12) goto L18;
        return false;
    L18:
        if (r15 < r13) goto L10;
        return false;
    }

    public static final long s(int r12, r0.d r13, r0.d r14) {
        boolean r8 = b.a(r12, 3);
        float r9 = r13.f7790b;
        float r10 = r13.f7789a;
        float r11 = r14.f7790b;
        float r15 = r14.f7789a;
        if (r8 == false) goto L6;
        float r16 = r10 - r14.f7791c;
    L14:
        long r17 = (long) Math.abs(Math.max(0.0f, r16));
        if (b.a(r12, 3) == false) goto L18;
    L19:
        float r18 = r13.b();
        float r19 = 2;
        float r110 = (r18 / r19) + r9;
        float r111 = (r14.b() / r19) + r11;
    L27:
        long r112 = (long) Math.abs(r110 - r111);
        return (r112 * r112) + ((((long) 13) * r17) * r17);
    L18:
        if (b.a(r12, 4) == true) goto L19;
        if (b.a(r12, 5) == false) goto L25;
    L26:
        float r113 = r13.c();
        float r114 = 2;
        r110 = (r113 / r114) + r10;
        r111 = (r14.c() / r114) + r15;
        goto L27
    L25:
        if (b.a(r12, 6) == true) goto L26;
        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
    L6:
        if (b.a(r12, 4) == false) goto L9;
        r16 = r15 - r13.f7791c;
        goto L14
    L9:
        if (b.a(r12, 5) == false) goto L12;
        r16 = r9 - r14.f7792d;
        goto L14
    L12:
        if (b.a(r12, 6) == false) goto L32;
        r16 = r11 - r13.f7792d;
        goto L14
    L32:
        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
    }

    public static final boolean t(q r8) {
        d.m(r8, "<this>");
        c1 r9 = r8.f6645y;
        if (r9 == null) goto L13;
        i0 r10 = r9.f4491y;
        if (r10 == null) goto L13;
        if (r10.K != true) goto L13;
        if (r9 == null) goto L13;
        if (r10 == null) goto L13;
        if (r10.u() != true) goto L13;
        return true;
    L13:
        return false;
    }

    public static final o u(o r8, x0 r9) {
        d.m(r8, "<this>");
        return r8.c(new FocusChangedElement(r9));
    }

    public static final boolean v(q r8, c r9) {
        Object[] r10 = new q[16];
        n r11 = r8.f6639s;
        if (r11.B == false) goto L36;
        h r12 = new h();
        r12.f3807s = new n[16];
        r12.f3809u = 0;
        n r13 = r11.f6643w;
        if (r13 != null) goto L8;
        g1.h.b(r12, r11);
    L7:
        int r14 = 0;
    L10:
        if (r12.k() == false) goto L24;
        n r15 = (n) r12.m(r12.f3809u - 1);
        if ((r15.f6641u & 1024) == 0) goto L13;
    L14:
        if (r15 == null) goto L10;
        if ((r15.f6640t & 1024) != 0) goto L18;
        r15 = r15.f6643w;
        goto L14
    L18:
        if ((r15 instanceof q) == false) goto L10;
        q r16 = (q) r15;
        int r17 = r14 + 1;
        if (r10.length >= r17) goto L22;
        r10 = Arrays.copyOf(r10, Math.max(r17, r10.length * 2));
        d.l(r10, "copyOf(this, newSize)");
    L22:
        r10[r14] = r16;
        r14 = r17;
        goto L10
    L13:
        g1.h.b(r12, r15);
        goto L10
    L24:
        r r18 = r.f7373a;
        d.m(r10, "<this>");
        Arrays.sort(r10, 0, r14, r18);
        if (r14 <= 0) goto L34;
        int r19 = r14 - 1;
    L27:
        q r20 = (q) r10[r19];
        if (t(r20) == true) goto L30;
    L32:
        r19 = r19 - 1;
        if (r19 >= 0) goto L27;
    L30:
        if (a(r20, r9) == false) goto L32;
        return true;
    L34:
        return false;
    L8:
        r12.b(r13);
        goto L7
    L36:
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final boolean w(q r8, c r9) {
        Object[] r10 = new q[16];
        n r11 = r8.f6639s;
        if (r11.B == false) goto L36;
        h r12 = new h();
        r12.f3807s = new n[16];
        r12.f3809u = 0;
        n r13 = r11.f6643w;
        if (r13 != null) goto L8;
        g1.h.b(r12, r11);
    L7:
        int r14 = 0;
    L10:
        if (r12.k() == false) goto L24;
        n r15 = (n) r12.m(r12.f3809u - 1);
        if ((r15.f6641u & 1024) == 0) goto L13;
    L14:
        if (r15 == null) goto L10;
        if ((r15.f6640t & 1024) != 0) goto L18;
        r15 = r15.f6643w;
        goto L14
    L18:
        if ((r15 instanceof q) == false) goto L10;
        q r16 = (q) r15;
        int r17 = r14 + 1;
        if (r10.length >= r17) goto L22;
        r10 = Arrays.copyOf(r10, Math.max(r17, r10.length * 2));
        d.l(r10, "copyOf(this, newSize)");
    L22:
        r10[r14] = r16;
        r14 = r17;
        goto L10
    L13:
        g1.h.b(r12, r15);
        goto L10
    L24:
        r r18 = r.f7373a;
        d.m(r10, "<this>");
        Arrays.sort(r10, 0, r14, r18);
        if (r14 <= 0) goto L34;
        int r19 = 0;
    L27:
        q r20 = (q) r10[r19];
        if (t(r20) == true) goto L30;
    L32:
        r19 = r19 + 1;
        if (r19 < r14) goto L27;
        return false;
    L30:
        if (l(r20, r9) == false) goto L32;
        return true;
    L34:
        return false;
    L8:
        r12.b(r13);
        goto L7
    L36:
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final void x(q r8) {
        d.m(r8, "<this>");
        n r9 = r8.f6639s;
        if (r9.B == false) goto L28;
        n r10 = r9.f6642v;
        i0 r11 = g1.h.q(r8);
    L5:
        if (r11 == null) goto L26;
        if ((r11.P.f4611e.f6641u & 5120) == 0) goto L20;
    L8:
        if (r10 == null) goto L20;
        int r12 = r10.f6640t;
        if ((r12 & 5120) == 0) goto L19;
        if ((r12 & 1024) != 0) goto L13;
        if ((r10 instanceof q0.c) == false) goto L18;
        q0.c r13 = (q0.c) r10;
        r13.c(p(r13));
        goto L19
    L18:
        throw new IllegalStateException("Check failed.".toString());
    L13:
        return;
    L19:
        r10 = r10.f6642v;
    L20:
        r11 = r11.k();
        if (r11 == null) goto L25;
        g1.x0 r14 = r11.P;
        if (r14 == null) goto L25;
        r10 = r14.f4610d;
    L25:
        r10 = null;
        goto L5
    L26:
        return;
    L28:
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final boolean y(q r8) {
        d.m(r8, "<this>");
        if (r8.f6639s.B == false) goto L53;
        if (r8.n().f7354a == false) goto L7;
        int r9 = r8.C.ordinal();
        boolean r10 = true;
        if (r9 != 0) goto L11;
    L50:
        x(r8);
        return true;
    L11:
        if (r9 != 1) goto L13;
        q r11 = o(r8);
        if (r11 != null) goto L43;
    L46:
        q(r8);
    L47:
        if (r10 == false) goto L49;
        x(r8);
    L49:
        return r10;
    L43:
        if (d(r11, false, true) == true) goto L46;
        r10 = false;
        goto L47
    L13:
        if (r9 == 2) goto L50;
        if (r9 != 3) goto L39;
        n r12 = g1.h.n(r8, 1024);
        if ((r12 instanceof q) == true) goto L19;
        r12 = null;
    L19:
        q r13 = (q) r12;
        if (r13 != null) goto L54;
        c1 r14 = r8.f6645y;
        if (r14 == null) goto L37;
        i0 r15 = r14.f4491y;
        if (r15 == null) goto L37;
        j1 r16 = r15.z;
        if (r16 == null) goto L37;
        if (r16.requestFocus() == false) goto L31;
        q(r8);
    L32:
        if (r10 == false) goto L35;
        x(r8);
    L35:
        return r10;
    L31:
        r10 = false;
    L37:
        throw new IllegalStateException("Owner not initialized.".toString());
    L54:
        return z(r13, r8);
    L39:
        throw new androidx.fragment.app.q();
    L7:
        return h(r8, 7, q0.f.f7348x);
    L53:
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final boolean z(q r8, q r9) {
        n r10 = g1.h.n(r9, 1024);
        n r11 = null;
        if ((r10 instanceof q) == true) goto L6;
        r10 = null;
    L6:
        if (d.c((q) r10, r8) == false) goto L59;
        int r12 = r8.C.ordinal();
        p r13 = p.f7369t;
        boolean r14 = true;
        if (r12 != 0) goto L10;
        q(r9);
        r8.C = r13;
        x(r9);
        x(r8);
        return true;
    L10:
        if (r12 == 1) goto L44;
        if (r12 != 2) goto L14;
    L40:
        return false;
    L14:
        if (r12 != 3) goto L42;
        n r15 = g1.h.n(r8, 1024);
        if ((r15 instanceof q) == false) goto L19;
        r11 = r15;
    L19:
        q r16 = (q) r11;
        if (r16 != null) goto L32;
        c1 r17 = r8.f6645y;
        if (r17 == null) goto L31;
        i0 r18 = r17.f4491y;
        if (r18 == null) goto L31;
        j1 r19 = r18.z;
        if (r19 == null) goto L31;
        if (r19.requestFocus() == false) goto L32;
        r8.C = p.f7368s;
        x(r8);
        return z(r8, r9);
    L31:
        throw new IllegalStateException("Owner not initialized.".toString());
    L32:
        if (r16 == null) goto L40;
        if (z(r16, r8) == false) goto L40;
        boolean r20 = z(r8, r9);
        if (r8.C != r13) goto L39;
        return r20;
    L39:
        throw new IllegalStateException("Check failed.".toString());
    L42:
        throw new androidx.fragment.app.q();
    L44:
        if (o(r8) == null) goto L55;
        q r21 = o(r8);
        if (r21 != null) goto L48;
    L51:
        q(r9);
    L52:
        if (r14 == false) goto L62;
        x(r9);
        return r14;
    L62:
        return r14;
    L48:
        if (d(r21, false, true) == true) goto L51;
        r14 = false;
        goto L52
    L55:
        throw new IllegalStateException("Required value was null.".toString());
    L59:
        throw new IllegalStateException("Non child node cannot request focus.".toString());
    }
}
