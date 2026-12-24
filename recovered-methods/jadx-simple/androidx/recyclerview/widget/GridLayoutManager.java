package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import j.t3;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final t3 K;
    public final Rect L;

    public GridLayoutManager(int r8) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new t3();
        this.L = new Rect();
        i1(r8);
    }

    @Override // androidx.recyclerview.widget.r0
    public final int H(y0 r8, e1 r9) {
        if (this.f1622p != 0) goto L7;
        return this.F;
    L7:
        if (r9.b() >= 1) goto L11;
        return 0;
    L11:
        return e1(r9.b() - 1, r8, r9) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View K0(y0 r8, e1 r9, int r10, int r11, int r12) {
        D0();
        int r13 = f();
        int r14 = e();
        if (r11 <= r10) goto L5;
        int r15 = 1;
    L6:
        View r16 = null;
        View r17 = null;
    L7:
        if (r10 == r11) goto L27;
        View r18 = u(r10);
        int r19 = r0.F(r18);
        if (r19 < 0) goto L26;
        if (r19 >= r12) goto L26;
        if (f1(r19, r8, r9) != 0) goto L26;
        if (((s0) r18.getLayoutParams()).f1905a.isRemoved() == false) goto L19;
        if (r17 != null) goto L26;
        r17 = r18;
        goto L26
    L19:
        if (d(r18) < r14) goto L21;
    L24:
        if (r16 != null) goto L26;
        r16 = r18;
        goto L26
    L21:
        if (b(r18) < r13) goto L24;
        return r18;
    L26:
        r10 = r10 + r15;
        goto L7
    L27:
        if (r16 == null) goto L30;
        return r16;
    L30:
        return r17;
    L5:
        r15 = -1;
        goto L6
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final View P(View r23, int r24, y0 r25, e1 r26) {
        y0 r8 = r25;
        e1 r9 = r26;
        RecyclerView r10 = this.f1886b;
        View r11 = null;
        if (r10 != null) goto L5;
    L4:
        View r12 = null;
    L11:
        if (r12 != null) goto L13;
        return null;
    L13:
        u r13 = (u) r12.getLayoutParams();
        int r14 = r13.f1922e;
        int r15 = r13.f1923f + r14;
        if (super.P(r23, r24, r25, r26) != null) goto L17;
        return null;
    L17:
        if (C0(r24) != 1) goto L19;
        boolean r16 = true;
    L21:
        if (r16 == this.f1627u) goto L23;
        int r17 = v() - 1;
        int r18 = -1;
        int r19 = -1;
    L25:
        if (this.f1622p == 1) goto L27;
    L29:
        boolean r110 = false;
    L30:
        int r111 = e1(r17, r8, r9);
        int r112 = r17;
        int r113 = r19;
        int r20 = -1;
        int r21 = 0;
        int r114 = 0;
        int r115 = -1;
        View r22 = null;
    L31:
        if (r112 == r18) goto L34;
        int r116 = r18;
        int r117 = e1(r112, r8, r9);
        View r27 = u(r112);
        if (r27 == r12) goto L34;
        if (r27.hasFocusable() == false) goto L42;
        if (r117 == r111) goto L42;
        if (r11 != null) goto L34;
        View r118 = r12;
        View r28 = r22;
    L41:
        int r119 = r21;
    L85:
        r22 = r28;
    L86:
        r112 = r112 + r113;
        r8 = r25;
        r9 = r26;
        r18 = r116;
        r12 = r118;
        r21 = r119;
    L42:
        u r120 = (u) r27.getLayoutParams();
        int r29 = r120.f1922e;
        r118 = r12;
        int r30 = r120.f1923f + r29;
        if (r27.hasFocusable() == false) goto L48;
        if (r29 != r14) goto L48;
        if (r30 != r15) goto L48;
        return r27;
    L48:
        if (r27.hasFocusable() == false) goto L51;
        if (r11 != null) goto L51;
    L53:
        r28 = r22;
    L54:
        r119 = r21;
    L82:
        if (r27.hasFocusable() == false) goto L84;
        int r31 = r120.f1922e;
        r119 = Math.min(r30, r15) - Math.max(r29, r14);
        r115 = r31;
        r22 = r28;
        r11 = r27;
        goto L86
    L84:
        int r32 = r120.f1922e;
        r114 = Math.min(r30, r15) - Math.max(r29, r14);
        r20 = r32;
        r22 = r27;
    L51:
        if (r27.hasFocusable() == true) goto L55;
        if (r22 == null) goto L53;
    L55:
        r28 = r22;
        int r33 = Math.min(r30, r15) - Math.max(r29, r14);
        if (r27.hasFocusable() == false) goto L65;
        if (r33 > r21) goto L54;
        if (r33 != r21) goto L41;
        if (r29 <= r115) goto L62;
        boolean r34 = true;
    L63:
        if (r110 != r34) goto L41;
    L62:
        r34 = false;
        goto L63
    L65:
        if (r11 != null) goto L41;
        r119 = r21;
        if (h(r27) == true) goto L69;
    L71:
        boolean r210 = false;
    L73:
        if ((!r210) == false) goto L85;
        if (r33 > r114) goto L82;
        if (r33 != r114) goto L85;
        if (r29 <= r20) goto L79;
        boolean r35 = true;
    L80:
        if (r110 != r35) goto L85;
    L79:
        r35 = false;
        goto L80
    L69:
        if (h(r27) == false) goto L71;
        r210 = true;
    L34:
        View r211 = r22;
        if (r11 == null) goto L90;
        return r11;
    L90:
        return r211;
    L27:
        if (P0() == false) goto L29;
        r110 = true;
        goto L30
    L23:
        r18 = v();
        r17 = 0;
        r19 = 1;
        goto L25
    L19:
        r16 = false;
        goto L21
    L5:
        r12 = r10.A(r23);
        if (r12 == null) goto L4;
        if (j(r12) == false) goto L11;
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v36 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q0(y0 r19, e1 r20, y r21, x r22) {
        b0 r8 = this.f1624r;
        int r9 = r8.f1702d;
        r0 r10 = r8.f1707a;
        switch(r9) {
            case 0: goto L5;
            default: goto L4;
        };
    L4:
        int r11 = r10.f1896l;
    L7:
        if (r11 == 1073741824) goto L9;
        boolean r12 = true;
    L11:
        if (v() <= 0) goto L13;
        int r13 = this.G[this.F];
    L14:
        if (r12 == false) goto L17;
        j1();
    L17:
        if (r21.f1952e != 1) goto L19;
        boolean r14 = true;
    L20:
        int r15 = this.F;
        if (r14 == true) goto L23;
        r15 = f1(r21.f1951d, r19, r20) + g1(r21.f1951d, r19, r20);
    L23:
        int r16 = 0;
    L25:
        if (r16 >= this.F) goto L42;
        int r17 = r21.f1951d;
        if (r17 < 0) goto L42;
        if (r17 >= r20.b()) goto L42;
        if (r15 <= 0) goto L42;
        int r18 = r21.f1951d;
        int r110 = g1(r18, r19, r20);
        if (r110 > this.F) goto L41;
        r15 = r15 - r110;
        if (r15 < 0) goto L42;
        View r23 = r21.b(r19);
        if (r23 == null) goto L42;
        this.H[r16] = r23;
        r16 = r16 + 1;
        goto L25
    L41:
        throw new IllegalArgumentException("Item at position " + r18 + " requires " + r110 + " spans but GridLayoutManager has only " + this.F + " spans.");
    L42:
        if (r16 != 0) goto L45;
        r22.f1943b = true;
        return;
    L45:
        if (r14 == false) goto L47;
        int r111 = r16;
        int r112 = 0;
        int r113 = 1;
    L48:
        int r24 = 0;
    L49:
        if (r112 == r111) goto L51;
        View r25 = this.H[r112];
        u r26 = (u) r25.getLayoutParams();
        int r27 = g1(r0.F(r25), r19, r20);
        r26.f1923f = r27;
        r26.f1922e = r24;
        r24 = r24 + r27;
        r112 = r112 + r113;
        goto L49
    L51:
        float r28 = 0.0f;
        int r29 = 0;
        int r30 = 0;
    L52:
        if (r29 >= r16) goto L73;
        View r31 = this.H[r29];
        if (r21.f1958k != null) goto L58;
        if (r14 == false) goto L57;
        ?? r32 = 0;
        b(r31, -1, false);
    L62:
        RecyclerView r114 = this.f1886b;
        Rect r115 = this.L;
        if (r114 != null) goto L65;
        r115.set(r32, r32, r32, r32);
    L66:
        h1(r31, r11, r32);
        int r33 = c(r31);
        if (r33 <= r30) goto L69;
        r30 = r33;
    L69:
        float r34 = (l(r31) * 1.0f) / ((u) r31.getLayoutParams()).f1923f;
        if (r34 <= r28) goto L72;
        r28 = r34;
    L72:
        r29 = r29 + 1;
        goto L52
    L65:
        r115.set(r114.K(r31));
        goto L66
    L57:
        r32 = 0;
        b(r31, 0, false);
        goto L62
    L58:
        r32 = 0;
        r32 = 0;
        if (r14 == false) goto L61;
        b(r31, -1, true);
        goto L62
    L61:
        b(r31, 0, true);
        goto L62
    L73:
        if (r12 == false) goto L80;
        b1(Math.max(Math.round(r28 * this.F), r13));
        r30 = 0;
        int r35 = 0;
    L75:
        if (r35 >= r16) goto L80;
        View r36 = this.H[r35];
        h1(r36, 1073741824, true);
        int r37 = c(r36);
        if (r37 <= r30) goto L79;
        r30 = r37;
    L79:
        r35 = r35 + 1;
    L80:
        int r38 = 0;
    L81:
        if (r38 >= r16) goto L93;
        View r39 = this.H[r38];
        if (c(r39) == r30) goto L92;
        u r40 = (u) r39.getLayoutParams();
        Rect r41 = r40.f1906b;
        int r42 = ((r41.top + r41.bottom) + ((ViewGroup.MarginLayoutParams) r40).topMargin) + ((ViewGroup.MarginLayoutParams) r40).bottomMargin;
        int r43 = ((r41.left + r41.right) + ((ViewGroup.MarginLayoutParams) r40).leftMargin) + ((ViewGroup.MarginLayoutParams) r40).rightMargin;
        int r44 = d1(r40.f1922e, r40.f1923f);
        if (this.f1622p != 1) goto L87;
        int r45 = r0.w(false, r44, 1073741824, r43, ((ViewGroup.MarginLayoutParams) r40).width);
        int r46 = View.MeasureSpec.makeMeasureSpec(r30 - r42, 1073741824);
    L89:
        if (t0(r39, r45, r46, (s0) r39.getLayoutParams()) == false) goto L92;
        r39.measure(r45, r46);
        goto L92
    L87:
        int r47 = View.MeasureSpec.makeMeasureSpec(r30 - r43, 1073741824);
        r46 = r0.w(false, r44, 1073741824, r42, ((ViewGroup.MarginLayoutParams) r40).height);
        r45 = r47;
    L92:
        r38 = r38 + 1;
        goto L81
    L93:
        r22.f1942a = r30;
        if (this.f1622p != 1) goto L99;
        int r48 = r21.f1953f;
        int r49 = r21.f1949b;
        if (r48 != (-1)) goto L98;
        int r50 = 0;
        int r51 = 0;
        r49 = r49 - r30;
        int r52 = r49;
    L104:
        int r53 = 0;
    L105:
        if (r53 >= r16) goto L121;
        View r54 = this.H[r53];
        u r55 = (u) r54.getLayoutParams();
        if (this.f1622p == 1) goto L109;
        int r56 = E() + this.G[r55.f1922e];
        r49 = r56;
        r52 = l(r54) + r56;
    L113:
        r0.L(r54, r50, r49, r51, r52);
        if (r55.f1905a.isRemoved() == true) goto L119;
        if (r55.f1905a.isUpdated() == true) goto L119;
    L120:
        r22.f1945d = r54.hasFocusable() | r22.f1945d;
        r53 = r53 + 1;
    L119:
        r22.f1944c = true;
        goto L120
    L109:
        if (P0() == false) goto L111;
        int r57 = C() + this.G[this.F - r55.f1922e];
        r51 = r57;
        r50 = r57 - l(r54);
        goto L113
    L111:
        r50 = C() + this.G[r55.f1922e];
        r51 = l(r54) + r50;
        goto L113
    L121:
        Arrays.fill(this.H, null);
        return;
    L98:
        r52 = r49 + r30;
        r50 = 0;
        r51 = 0;
        goto L104
    L99:
        int r58 = r21.f1953f;
        int r59 = r21.f1949b;
        if (r58 != (-1)) goto L103;
        r50 = r59 - r30;
        r51 = r59;
    L102:
        r52 = 0;
        r49 = 0;
        goto L104
    L103:
        r51 = r59 + r30;
        r50 = r59;
        goto L102
    L47:
        r112 = r16 - 1;
        r111 = -1;
        r113 = -1;
        goto L48
    L19:
        r14 = false;
        goto L20
    L13:
        r13 = 0;
        goto L14
    L9:
        r12 = false;
        goto L11
    L5:
        r11 = r10.f1897m;
        goto L7
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void R0(y0 r8, e1 r9, w r10, int r11) {
        j1();
        if (r9.b() > 0) goto L5;
    L22:
        c1();
        return;
    L5:
        if (r9.f1735g == true) goto L22;
        if (r11 != 1) goto L9;
        boolean r12 = true;
    L10:
        int r13 = f1(r10.f1934b, r8, r9);
        if (r12 == false) goto L16;
    L12:
        if (r13 <= 0) goto L22;
        int r14 = r10.f1934b;
        if (r14 <= 0) goto L22;
        int r15 = r14 - 1;
        r10.f1934b = r15;
        r13 = f1(r15, r8, r9);
        goto L12
    L16:
        int r16 = r9.b() - 1;
        int r17 = r10.f1934b;
    L17:
        if (r17 >= r16) goto L21;
        int r18 = r17 + 1;
        int r19 = f1(r18, r8, r9);
        if (r19 <= r13) goto L21;
        r17 = r18;
        r13 = r19;
    L21:
        r10.f1934b = r17;
        goto L22
    L9:
        r12 = false;
        goto L10
    }

    @Override // androidx.recyclerview.widget.r0
    public final void S(y0 r8, e1 r9, View r10, s2.k r11) {
        ViewGroup.LayoutParams r12 = r10.getLayoutParams();
        if ((r12 instanceof u) == true) goto L6;
        R(r10, r11);
        return;
    L6:
        u r13 = (u) r12;
        int r14 = e1(r13.f1905a.getLayoutPosition(), r8, r9);
        if (this.f1622p != 0) goto L10;
        s2.j r15 = s2.j.a(r13.f1922e, r13.f1923f, r14, 1, false);
    L9:
        r11.k(r15);
        return;
    L10:
        r15 = s2.j.a(r14, 1, r13.f1922e, r13.f1923f, false);
        goto L9
    }

    @Override // androidx.recyclerview.widget.r0
    public final void T(int r8, int r9) {
        t3 r10 = this.K;
        r10.d();
        ((SparseIntArray) r10.f5506d).clear();
    }

    @Override // androidx.recyclerview.widget.r0
    public final void U() {
        t3 r8 = this.K;
        r8.d();
        ((SparseIntArray) r8.f5506d).clear();
    }

    @Override // androidx.recyclerview.widget.r0
    public final void V(int r8, int r9) {
        t3 r10 = this.K;
        r10.d();
        ((SparseIntArray) r10.f5506d).clear();
    }

    @Override // androidx.recyclerview.widget.r0
    public final void W(int r8, int r9) {
        t3 r10 = this.K;
        r10.d();
        ((SparseIntArray) r10.f5506d).clear();
    }

    @Override // androidx.recyclerview.widget.r0
    public final void X(int r8, int r9) {
        t3 r10 = this.K;
        r10.d();
        ((SparseIntArray) r10.f5506d).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void X0(boolean r8) {
        if (r8 == true) goto L6;
        super.X0(false);
        return;
    L6:
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final void Y(y0 r8, e1 r9) {
        boolean r10 = r9.f1735g;
        SparseIntArray r11 = this.J;
        SparseIntArray r12 = this.I;
        if (r10 == false) goto L7;
        int r13 = v();
        int r14 = 0;
    L5:
        if (r14 >= r13) goto L7;
        u r15 = (u) u(r14).getLayoutParams();
        int r16 = r15.f1905a.getLayoutPosition();
        r12.put(r16, r15.f1923f);
        r11.put(r16, r15.f1922e);
        r14 = r14 + 1;
    L7:
        super.Y(r8, r9);
        r12.clear();
        r11.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final void Z(e1 r8) {
        super.Z(r8);
        this.E = false;
    }

    public final void b1(int r8) {
        int[] r9 = this.G;
        int r10 = this.F;
        int r11 = 1;
        if (r9 != null) goto L5;
    L8:
        r9 = new int[r10 + 1];
    L9:
        int r12 = 0;
        r9[0] = 0;
        int r13 = r8 / r10;
        int r14 = r8 % r10;
        int r15 = 0;
    L10:
        if (r11 > r10) goto L18;
        r12 = r12 + r14;
        if (r12 > 0) goto L14;
    L16:
        int r16 = r13;
    L17:
        r15 = r15 + r16;
        r9[r11] = r15;
        r11 = r11 + 1;
        goto L10
    L14:
        if ((r10 - r12) >= r14) goto L16;
        r16 = r13 + 1;
        r12 = r12 - r10;
        goto L17
    L18:
        this.G = r9;
        return;
    L5:
        if (r9.length != (r10 + 1)) goto L8;
        if (r9[r9.length - 1] == r8) goto L9;
        goto L8
    }

    public final void c1() {
        View[] r8 = this.H;
        if (r8 != null) goto L5;
    L6:
        this.H = new View[this.F];
        return;
    L5:
        if (r8.length != this.F) goto L6;
    }

    public final int d1(int r8, int r9) {
        if (this.f1622p == 1) goto L5;
    L8:
        int[] r10 = this.G;
        return r10[r9 + r8] - r10[r8];
    L5:
        if (P0() == false) goto L8;
        int[] r11 = this.G;
        int r12 = this.F;
        return r11[r12 - r8] - r11[(r12 - r8) - r9];
    }

    public final int e1(int r8, y0 r9, e1 r10) {
        boolean r11 = r10.f1735g;
        t3 r12 = this.K;
        if (r11 == false) goto L5;
        int r13 = r9.b(r8);
        if (r13 != (-1)) goto L11;
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + r8);
        return 0;
    L11:
        return r12.a(r13, this.F);
    L5:
        return r12.a(r8, this.F);
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean f(s0 r8) {
        return r8 instanceof u;
    }

    public final int f1(int r8, y0 r9, e1 r10) {
        boolean r11 = r10.f1735g;
        t3 r12 = this.K;
        if (r11 == false) goto L5;
        int r13 = this.J.get(r8, -1);
        if (r13 == (-1)) goto L9;
        return r13;
    L9:
        int r14 = r9.b(r8);
        if (r14 != (-1)) goto L14;
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + r8);
        return 0;
    L14:
        return r12.b(r14, this.F);
    L5:
        return r12.b(r8, this.F);
    }

    public final int g1(int r8, y0 r9, e1 r10) {
        boolean r11 = r10.f1735g;
        t3 r12 = this.K;
        if (r11 == true) goto L6;
        r12.getClass();
        return 1;
    L6:
        int r13 = this.I.get(r8, -1);
        if (r13 == (-1)) goto L10;
        return r13;
    L10:
        if (r9.b(r8) != (-1)) goto L13;
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + r8);
        return 1;
    L13:
        r12.getClass();
        return 1;
    }

    public final void h1(View r9, int r10, boolean r11) {
        u r8 = (u) r9.getLayoutParams();
        Rect r12 = r8.f1906b;
        int r13 = ((r12.top + r12.bottom) + ((ViewGroup.MarginLayoutParams) r8).topMargin) + ((ViewGroup.MarginLayoutParams) r8).bottomMargin;
        int r14 = ((r12.left + r12.right) + ((ViewGroup.MarginLayoutParams) r8).leftMargin) + ((ViewGroup.MarginLayoutParams) r8).rightMargin;
        int r15 = d1(r8.f1922e, r8.f1923f);
        if (this.f1622p != 1) goto L5;
        int r16 = r0.w(false, r15, r10, r14, ((ViewGroup.MarginLayoutParams) r8).width);
        int r17 = r0.w(true, g(), this.f1897m, r13, ((ViewGroup.MarginLayoutParams) r8).height);
    L6:
        s0 r18 = (s0) r9.getLayoutParams();
        if (r11 == false) goto L9;
        boolean r19 = t0(r9, r16, r17, r18);
    L10:
        if (r19 == false) goto L13;
        r9.measure(r16, r17);
        return;
    L13:
        return;
    L9:
        r19 = r0(r9, r16, r17, r18);
        goto L10
    L5:
        int r110 = r0.w(false, r15, r10, r13, ((ViewGroup.MarginLayoutParams) r8).height);
        int r20 = r0.w(true, g(), this.f1896l, r14, ((ViewGroup.MarginLayoutParams) r8).width);
        r17 = r110;
        r16 = r20;
        goto L6
    }

    public final void i1(int r8) {
        if (r8 != this.F) goto L5;
        return;
    L5:
        this.E = true;
        if (r8 < 1) goto L10;
        this.F = r8;
        d();
        i0();
        return;
    L10:
        throw new IllegalArgumentException(a2.a.k("Span count should be at least 1. Provided ", r8));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int j0(int r8, y0 r9, e1 r10) {
        j1();
        c1();
        return super.j0(r8, r9, r10);
    }

    public final void j1() {
        if (this.f1622p != 1) goto L6;
        int r8 = this.f1898n - D();
        int r9 = C();
    L7:
        b1(r8 - r9);
        return;
    L6:
        r8 = this.f1899o - B();
        r9 = E();
        goto L7
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int k(e1 r8) {
        return A0(r8);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int l(e1 r8) {
        return B0(r8);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int l0(int r8, y0 r9, e1 r10) {
        j1();
        c1();
        return super.l0(r8, r9, r10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int n(e1 r8) {
        return A0(r8);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int o(e1 r8) {
        return B0(r8);
    }

    @Override // androidx.recyclerview.widget.r0
    public final void o0(Rect r8, int r9, int r10) {
        if (this.G != null) goto L5;
        super.o0(r8, r9, r10);
    L5:
        int r11 = C();
        int r12 = D() + r11;
        int r13 = E();
        int r14 = B() + r13;
        if (this.f1622p != 1) goto L8;
        int r15 = r8.height() + r14;
        RecyclerView r16 = this.f1886b;
        WeakHashMap r17 = r2.y0.f7923a;
        int r18 = r0.g(r10, r15, r2.h0.d(r16));
        int[] r19 = this.G;
        int r20 = r0.g(r9, r19[r19.length - 1] + r12, r2.h0.e(this.f1886b));
    L9:
        RecyclerView.e(this.f1886b, r20, r18);
        return;
    L8:
        int r21 = r8.width() + r12;
        RecyclerView r22 = this.f1886b;
        WeakHashMap r23 = r2.y0.f7923a;
        r20 = r0.g(r9, r21, r2.h0.e(r22));
        int[] r24 = this.G;
        r18 = r0.g(r10, r24[r24.length - 1] + r14, r2.h0.d(this.f1886b));
        goto L9
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final s0 r() {
        if (this.f1622p != 0) goto L7;
        return new u(-2, -1);
    L7:
        return new u(-1, -2);
    }

    @Override // androidx.recyclerview.widget.r0
    public final s0 s(Context r8, AttributeSet r9) {
        u r10 = new u(r8, r9);
        r10.f1922e = -1;
        r10.f1923f = 0;
        return r10;
    }

    @Override // androidx.recyclerview.widget.r0
    public final s0 t(ViewGroup.LayoutParams r8) {
        if ((r8 instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
        u r9 = new u((ViewGroup.MarginLayoutParams) r8);
        r9.f1922e = -1;
        r9.f1923f = 0;
        return r9;
    L6:
        u r10 = new u(r8);
        r10.f1922e = -1;
        r10.f1923f = 0;
        return r10;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final boolean w0() {
        if (this.z == null) goto L5;
    L7:
        return false;
    L5:
        if (this.E == true) goto L7;
        return true;
    }

    @Override // androidx.recyclerview.widget.r0
    public final int x(y0 r8, e1 r9) {
        if (this.f1622p != 1) goto L7;
        return this.F;
    L7:
        if (r9.b() >= 1) goto L11;
        return 0;
    L11:
        return e1(r9.b() - 1, r8, r9) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void y0(e1 r8, y r9, r r10) {
        int r11 = this.F;
        int r12 = 0;
    L4:
        if (r12 >= this.F) goto L11;
        int r13 = r9.f1951d;
        if (r13 < 0) goto L16;
        if (r13 >= r8.b()) goto L17;
        if (r11 <= 0) goto L18;
        r10.a(r9.f1951d, Math.max(0, r9.f1954g));
        getClass();
        r11 = r11 - 1;
        r9.f1951d += r9.f1952e;
        r12 = r12 + 1;
        goto L4
    L18:
        return;
    L17:
        return;
    L16:
        return;
    }

    public GridLayoutManager(Context r8, AttributeSet r9, int r10, int r11) {
        super(r8, r9, r10, r11);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new t3();
        this.L = new Rect();
        i1(r0.G(r8, r9, r10, r11).f1873b);
    }
}
