package r;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.platform.AndroidComposeView;
import c0.s2;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7618s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7619t;

    public /* synthetic */ j0(int r8, Object r9) {
        this.f7618s = r8;
        this.f7619t = r9;
        super(0);
    }

    public final Boolean a() {
        int r8 = this.f7618s;
        boolean r9 = false;
        Object r10 = this.f7619t;
        switch(r8) {
            case 0: goto L24;
            case 1: goto L4;
            case 2: goto L13;
            default: goto L4;
        };
    L4:
        q1.p r11 = (q1.p) r10;
        r11.f7405b.a(Integer.valueOf(r11.a() - 1));
        if (r11.a() < 0) goto L12;
        if (r11.a() != 0) goto L10;
        r11.f7406c.getClass();
        r9 = true;
    L10:
        return Boolean.valueOf(r9);
    L12:
        throw new IllegalStateException(("AdapterWithRefCount.decrementRefCount called too many times (refCount=" + r11.a() + ')').toString());
    L13:
        s.x1 r12 = (s.x1) ((s2) r10).getValue();
        if (r12.f8313d.e() == false) goto L16;
    L21:
        r9 = true;
    L23:
        return Boolean.valueOf(r9);
    L16:
        if (((Boolean) r12.f8316g.getValue()).booleanValue() == true) goto L21;
        b2 r13 = r12.f8315f;
        if (r13 == null) goto L23;
        if (r13.d() == false) goto L23;
    L24:
        ViewParent r14 = ((View) r10).getParent();
    L25:
        if (r14 == null) goto L33;
        if ((r14 instanceof ViewGroup) == false) goto L33;
        ViewGroup r15 = (ViewGroup) r14;
        if (r15.shouldDelayChildPressedState() == true) goto L30;
        r14 = r15.getParent();
        goto L25
    L30:
        r9 = true;
    L33:
        return Boolean.valueOf(r9);
    }

    public final List b() {
        int r8 = this.f7618s;
        Object r9 = this.f7619t;
        switch(r8) {
            case 26: goto L14;
            default: goto L4;
        };
    L4:
        a8.n r10 = ((e8.k) r9).f4263d;
        v4.d.j(r10);
        List r11 = r10.a();
        ArrayList r12 = new ArrayList(r7.e.y0(r11));
        Iterator r13 = r11.iterator();
    L6:
        if (r13.hasNext() == false) goto L12;
        Certificate r14 = (Certificate) r13.next();
        if (r14 == null) goto L11;
        r12.add((X509Certificate) r14);
        goto L6
    L11:
        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
    L12:
        return r12;
    L14:
        return (List) r9;
    }

    @Override // i7.a
    public final Object invoke() {
        y6.l r8 = y6.l.f10897a;
        int r9 = this.f7618s;
        Object r10 = this.f7619t;
        switch(r9) {
            case 0: goto L69;
            case 1: goto L66;
            case 2: goto L65;
            case 3: goto L62;
            case 4: goto L60;
            case 5: goto L58;
            case 6: goto L56;
            case 7: goto L54;
            case 8: goto L52;
            case 9: goto L48;
            case 10: goto L44;
            case 11: goto L42;
            case 12: goto L40;
            case 13: goto L38;
            case 14: goto L36;
            case 15: goto L34;
            case 16: goto L32;
            case 17: goto L5;
            case 18: goto L21;
            case 19: goto L20;
            case 20: goto L17;
            case 21: goto L16;
            case 22: goto L14;
            case 23: goto L12;
            case 24: goto L9;
            case 25: goto L8;
            case 26: goto L7;
            default: goto L5;
        };
    L8:
        return r10;
    L9:
        k3.a0 r11 = (k3.a0) r10;
        r11.getClass();
        k3.o0 r12 = r11.f5936u;
        return new k3.b0(r11.f5916a, r12);
    L17:
        Object r13 = ((q1.k) r10).f7403a.getContext().getSystemService("input_method");
        v4.d.k(r13, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) r13;
    L21:
        k1.a r14 = (k1.a) r10;
        Locale r15 = r14.f5754a.f8428g.getTextLocale();
        v4.d.l(r15, "paragraphIntrinsics.textPaint.textLocale");
        CharSequence r16 = r14.f5757d.h();
        j6.d r17 = new j6.d();
        int r18 = r16.length();
        if (r16.length() < 0) goto L31;
        if (r18 < 0) goto L29;
        if (r18 > r16.length()) goto L29;
        BreakIterator r19 = BreakIterator.getWordInstance(r15);
        v4.d.l(r19, "getWordInstance(locale)");
        Math.max(0, -50);
        Math.min(r16.length(), r18 + 50);
        r19.setText(new l1.c(r16, r18));
        return r17;
    L29:
        throw new IllegalArgumentException("input end index is outside the CharSequence".toString());
    L31:
        throw new IllegalArgumentException("input start index is outside the CharSequence".toString());
    L32:
        m55invoke();
        return r8;
    L34:
        m55invoke();
        return r8;
    L36:
        m55invoke();
        return r8;
    L38:
        m55invoke();
        return r8;
    L40:
        m55invoke();
        return r8;
    L42:
        m55invoke();
        return r8;
    L44:
        switch(r9) {
            case 9: goto L47;
            default: goto L70;
        };
    L70:
        return ((a1.g) r10).i();
    L47:
        return ((a1.d) r10).f119b;
    L48:
        switch(r9) {
            case 9: goto L51;
            default: goto L71;
        };
    L71:
        return ((a1.g) r10).i();
    L51:
        return ((a1.d) r10).f119b;
    L52:
        m55invoke();
        return r8;
    L54:
        m55invoke();
        return r8;
    L56:
        m55invoke();
        return r8;
    L58:
        m55invoke();
        return r8;
    L60:
        m55invoke();
        return r8;
    L62:
        m55invoke();
        return r8;
    L66:
        m55invoke();
        return r8;
    L5:
        return b();
    L7:
        return b();
    L12:
        return androidx.lifecycle.o0.e((androidx.lifecycle.z0) r10);
    L14:
        return new BaseInputConnection(((q1.c0) r10).f7380a, false);
    L16:
        return a();
    L20:
        return new l1.f(((l1.s) r10).f6305d);
    L65:
        return a();
    L69:
        return a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0165 -> B:67:0x014b). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m55invoke() {
        int r8 = 0;
        switch(this.f7618s) {
            case 1: goto L177;
            case 2: goto L4;
            case 3: goto L175;
            case 4: goto L147;
            case 5: goto L60;
            case 6: goto L58;
            case 7: goto L56;
            case 8: goto L54;
            case 9: goto L4;
            case 10: goto L4;
            case 11: goto L46;
            case 12: goto L25;
            case 13: goto L21;
            case 14: goto L17;
            case 15: goto L15;
            case 16: goto L6;
            default: goto L4;
        };
    L4:
        ((androidx.compose.ui.platform.n1) this.f7619t).getClass();
        return;
    L6:
        AndroidComposeView r9 = (AndroidComposeView) this.f7619t;
        MotionEvent r10 = r9.f886w0;
        if (r10 == null) goto L255;
        int r11 = r10.getActionMasked();
        if (r11 != 7) goto L11;
    L13:
        r9.f888x0 = SystemClock.uptimeMillis();
        r9.post(r9.A0);
        return;
    L11:
        if (r11 == 9) goto L13;
        return;
    L255:
        return;
    L15:
        ((i7.c) this.f7619t).invoke(g1.c1.R);
        return;
    L17:
        g1.c1 r12 = ((g1.c1) this.f7619t).A;
        if (r12 == null) goto L257;
        r12.p0();
        return;
    L257:
        return;
    L21:
        g1.p0 r13 = ((g1.i0) this.f7619t).Q;
        r13.f4573k.F = true;
        g1.m0 r14 = r13.f4574l;
        if (r14 == null) goto L258;
        r14.D = true;
        return;
    L258:
        return;
    L25:
        f1.e r15 = (f1.e) this.f7619t;
        r15.f4332f = false;
        HashSet r16 = new HashSet();
        d0.h r17 = r15.f4330d;
        int r18 = r17.f3809u;
        d0.h r19 = r15.f4331e;
        if (r18 <= 0) goto L33;
        Object[] r20 = r17.f3807s;
        int r21 = 0;
    L28:
        g1.i0 r22 = (g1.i0) r20[r21];
        f1.c r23 = (f1.c) r19.f3807s[r21];
        n0.n r24 = r22.P.f4611e;
        if (r24.B == false) goto L31;
        f1.e.b(r24, r23, r16);
    L31:
        r21 = r21 + 1;
        if (r21 < r18) goto L28;
    L33:
        r17.g();
        r19.g();
        d0.h r25 = r15.f4328b;
        int r26 = r25.f3809u;
        d0.h r27 = r15.f4329c;
        if (r26 <= 0) goto L41;
        Object[] r28 = r25.f3807s;
    L36:
        g1.e r29 = (g1.e) r28[r8];
        f1.c r30 = (f1.c) r27.f3807s[r8];
        if (r29.B == false) goto L39;
        f1.e.b(r29, r30, r16);
    L39:
        r8 = r8 + 1;
        if (r8 < r26) goto L36;
    L41:
        r25.g();
        r27.g();
        Iterator r31 = r16.iterator();
    L43:
        if (r31.hasNext() == false) goto L45;
        ((g1.e) r31.next()).s();
        goto L43
    L45:
        return;
    L46:
        e1.s r32 = ((e1.p0) this.f7619t).a();
        Iterator r33 = r32.f4150e.entrySet().iterator();
    L48:
        if (r33.hasNext() == false) goto L50;
        ((e1.o) ((Map.Entry) r33.next()).getValue()).f4128d = true;
        goto L48
    L50:
        g1.i0 r34 = r32.f4146a;
        if (r34.Q.f4565c == true) goto L259;
        r34.H(false);
        return;
    L259:
        return;
    L54:
        ((w0.e1) this.f7619t).f9478h.a(Boolean.TRUE);
        return;
    L56:
        w0.x r35 = (w0.x) this.f7619t;
        r35.f9578c = true;
        r35.f9580e.invoke();
        return;
    L58:
        ((q0.q) this.f7619t).n();
        return;
    L60:
        q0.d r36 = (q0.d) this.f7619t;
        Iterator r37 = ((Set) r36.f7342v).iterator();
    L62:
        if (r37.hasNext() == false) goto L83;
        n0.n r38 = ((n0.n) ((q0.j) r37.next())).f6639s;
        if (r38.B == false) goto L82;
        d0.h r39 = new d0.h();
        r39.f3807s = new n0.n[16];
        r39.f3809u = 0;
        n0.n r40 = r38.f6643w;
        if (r40 != null) goto L68;
    L67:
        g1.h.b(r39, r38);
    L70:
        if (r39.k() == false) goto L62;
        r38 = (n0.n) r39.m(r39.f3809u - 1);
        if ((r38.f6641u & 1024) == 0) goto L67;
    L74:
        if (r38 == null) goto L70;
        if ((r38.f6640t & 1024) != 0) goto L78;
        r38 = r38.f6643w;
        goto L74
    L78:
        if ((r38 instanceof q0.q) == false) goto L70;
        ((Set) r36.f7340t).add((q0.q) r38);
        goto L70
    L68:
        r39.b(r40);
        goto L70
    L82:
        throw new IllegalStateException("Check failed.".toString());
    L83:
        ((Set) r36.f7342v).clear();
        LinkedHashSet r41 = new LinkedHashSet();
        Iterator r42 = ((Set) r36.f7341u).iterator();
    L85:
        if (r42.hasNext() == false) goto L124;
        q0.c r43 = (q0.c) r42.next();
        n0.n r44 = ((n0.n) r43).f6639s;
        boolean r45 = r44.B;
        q0.p r110 = q0.p.f7371v;
        if (r45 == false) goto L121;
        if (r45 == false) goto L123;
        d0.h r46 = new d0.h();
        r46.f3807s = new n0.n[16];
        r46.f3809u = 0;
        n0.n r111 = r44.f6643w;
        if (r111 != null) goto L93;
        g1.h.b(r46, r44);
    L94:
        q0.q r47 = null;
        boolean r112 = true;
        boolean r113 = false;
    L96:
        if (r46.k() == false) goto L113;
        n0.n r114 = (n0.n) r46.m(r46.f3809u - 1);
        if ((r114.f6641u & 1024) == 0) goto L99;
    L100:
        if (r114 == null) goto L96;
        if ((r114.f6640t & 1024) != 0) goto L104;
        r114 = r114.f6643w;
        goto L100
    L104:
        if ((r114 instanceof q0.q) == false) goto L96;
        q0.q r115 = (q0.q) r114;
        if (r47 == null) goto L109;
        r113 = true;
    L109:
        if (((Set) r36.f7340t).contains(r115) == false) goto L111;
        r41.add(r115);
        r112 = false;
    L111:
        r47 = r115;
        goto L96
    L99:
        g1.h.b(r46, r114);
        goto L96
    L113:
        if (r112 == false) goto L85;
        if (r113 == false) goto L116;
        r110 = androidx.compose.ui.focus.a.p(r43);
        goto L121
    L116:
        if (r47 == null) goto L121;
        q0.p r48 = r47.C;
        if (r48 == null) goto L121;
        r110 = r48;
        goto L121
    L93:
        r46.b(r111);
        goto L94
    L123:
        throw new IllegalStateException("Check failed.".toString());
    L121:
        r43.c(r110);
        goto L85
    L124:
        ((Set) r36.f7341u).clear();
        Iterator r49 = ((Set) r36.f7340t).iterator();
    L126:
        if (r49.hasNext() == false) goto L134;
        q0.q r50 = (q0.q) r49.next();
        if (r50.B == false) goto L126;
        q0.p r51 = r50.C;
        r50.o();
        if (v4.d.c(r51, r50.C) == false) goto L133;
        if (r41.contains(r50) == false) goto L126;
    L133:
        androidx.compose.ui.focus.a.x(r50);
        goto L126
    L134:
        ((Set) r36.f7340t).clear();
        r41.clear();
        if (((Set) r36.f7342v).isEmpty() == false) goto L146;
        if (((Set) r36.f7341u).isEmpty() == false) goto L144;
        if (((Set) r36.f7340t).isEmpty() == false) goto L142;
        return;
    L142:
        throw new IllegalStateException("Check failed.".toString());
    L144:
        throw new IllegalStateException("Check failed.".toString());
    L146:
        throw new IllegalStateException("Check failed.".toString());
    L147:
        l0.z r52 = (l0.z) this.f7619t;
        d0.h r53 = r52.f6251f;
        monitor-enter(r53);
    L167:
        th = move-exception;
        throw th;
    L150:
        if (r52.f6248c == true) goto L169;
        r52.f6248c = true;     // Catch: Throwable -> L167
        d0.h r54 = r52.f6251f;     // Catch: Throwable -> L162
        int r55 = r54.f3809u;     // Catch: Throwable -> L162
        if (r55 <= 0) goto L164;
        Object[] r56 = r54.f3807s;     // Catch: Throwable -> L162
        int r57 = 0;
    L155:
        l0.y r58 = (l0.y) r56[r57];     // Catch: Throwable -> L162
        d0.c r59 = r58.f6240g;     // Catch: Throwable -> L162
        int r60 = r59.f3795s;     // Catch: Throwable -> L162
        int r116 = 0;
    L156:
        if (r116 >= r60) goto L158;
        r58.f6234a.invoke(r59.get(r116));     // Catch: Throwable -> L162
        r116 = r116 + 1;     // Catch: Throwable -> L162
        goto L156
    L158:
        r59.clear();     // Catch: Throwable -> L162
        r57 = r57 + 1;
        if (r57 < r55) goto L155;
    L164:
        r52.f6248c = false;     // Catch: Throwable -> L167
        goto L169
    L162:
        th = move-exception;
        r52.f6248c = false;     // Catch: Throwable -> L167
        throw th;     // Catch: Throwable -> L167
    L169:
        monitor-exit(r53);
        if (l0.z.a((l0.z) this.f7619t) == true) goto L147;
        return;
    L175:
        a0.a r61 = (a0.a) this.f7619t;
        r61.f18h.a(Boolean.valueOf(!((Boolean) r61.f18h.getValue()).booleanValue()));
        return;
    L177:
        s.f r62 = (s.f) this.f7619t;
        s.b r63 = r62.f8060w;
    L179:
        if (r63.f8016a.k() == false) goto L191;
        d0.h r64 = r63.f8016a;
        if (r64.j() == true) goto L189;
        r0.d r65 = (r0.d) ((s.c) r64.f3807s[r64.f3809u - 1]).f8029a.invoke();
        if (r65 == null) goto L187;
        if (r0.c.a(r62.i(r65, r62.B), r0.c.f7783b) == false) goto L191;
    L187:
        ((s.c) r64.m(r64.f3809u - 1)).f8030b.resumeWith(y6.l.f10897a);
        goto L179
    L189:
        throw new NoSuchElementException("MutableVector is empty.");
    L191:
        if (r62.A == false) goto L197;
        r0.d r66 = r62.e();
        if (r66 == null) goto L197;
        if (r0.c.a(r62.i(r66, r62.B), r0.c.f7783b) != true) goto L197;
        r62.A = false;
    L197:
        r62.D.f8341d = s.f.d(r62);
    }
}
