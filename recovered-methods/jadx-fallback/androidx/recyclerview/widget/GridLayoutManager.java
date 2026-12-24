package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends androidx.recyclerview.widget.LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public android.view.View[] H;
    public final android.util.SparseIntArray I;
    public final android.util.SparseIntArray J;
    public final j.t3 K;
    public final android.graphics.Rect L;

    public GridLayoutManager(int r2) {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            r0 = 0
            r1.E = r0
            r0 = -1
            r1.F = r0
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            r1.I = r0
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            r1.J = r0
            j.t3 r0 = new j.t3
            r0.<init>()
            r1.K = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.L = r0
            r1.i1(r2)
            return
    }

    public GridLayoutManager(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
            r1 = this;
            r1.<init>(r2, r3, r4, r5)
            r0 = 0
            r1.E = r0
            r0 = -1
            r1.F = r0
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            r1.I = r0
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            r1.J = r0
            j.t3 r0 = new j.t3
            r0.<init>()
            r1.K = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.L = r0
            androidx.recyclerview.widget.q0 r2 = androidx.recyclerview.widget.r0.G(r2, r3, r4, r5)
            int r2 = r2.f1873b
            r1.i1(r2)
            return
    }

    @Override // androidx.recyclerview.widget.r0
    public final int H(androidx.recyclerview.widget.y0 r3, androidx.recyclerview.widget.e1 r4) {
            r2 = this;
            int r0 = r2.f1622p
            if (r0 != 0) goto L7
            int r3 = r2.F
            return r3
        L7:
            int r0 = r4.b()
            r1 = 1
            if (r0 >= r1) goto L10
            r3 = 0
            return r3
        L10:
            int r0 = r4.b()
            int r0 = r0 - r1
            int r3 = r2.e1(r0, r3, r4)
            int r3 = r3 + r1
            return r3
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final android.view.View K0(androidx.recyclerview.widget.y0 r8, androidx.recyclerview.widget.e1 r9, int r10, int r11, int r12) {
            r7 = this;
            r7.D0()
            androidx.recyclerview.widget.b0 r0 = r7.f1624r
            int r0 = r0.f()
            androidx.recyclerview.widget.b0 r1 = r7.f1624r
            int r1 = r1.e()
            if (r11 <= r10) goto L13
            r2 = 1
            goto L14
        L13:
            r2 = -1
        L14:
            r3 = 0
            r4 = r3
        L16:
            if (r10 == r11) goto L54
            android.view.View r5 = r7.u(r10)
            int r6 = androidx.recyclerview.widget.r0.F(r5)
            if (r6 < 0) goto L52
            if (r6 >= r12) goto L52
            int r6 = r7.f1(r6, r8, r9)
            if (r6 == 0) goto L2b
            goto L52
        L2b:
            android.view.ViewGroup$LayoutParams r6 = r5.getLayoutParams()
            androidx.recyclerview.widget.s0 r6 = (androidx.recyclerview.widget.s0) r6
            androidx.recyclerview.widget.h1 r6 = r6.f1905a
            boolean r6 = r6.isRemoved()
            if (r6 == 0) goto L3d
            if (r4 != 0) goto L52
            r4 = r5
            goto L52
        L3d:
            androidx.recyclerview.widget.b0 r6 = r7.f1624r
            int r6 = r6.d(r5)
            if (r6 >= r1) goto L4f
            androidx.recyclerview.widget.b0 r6 = r7.f1624r
            int r6 = r6.b(r5)
            if (r6 >= r0) goto L4e
            goto L4f
        L4e:
            return r5
        L4f:
            if (r3 != 0) goto L52
            r3 = r5
        L52:
            int r10 = r10 + r2
            goto L16
        L54:
            if (r3 == 0) goto L57
            goto L58
        L57:
            r3 = r4
        L58:
            return r3
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final android.view.View P(android.view.View r23, int r24, androidx.recyclerview.widget.y0 r25, androidx.recyclerview.widget.e1 r26) {
            r22 = this;
            r0 = r22
            r1 = r25
            r2 = r26
            androidx.recyclerview.widget.RecyclerView r3 = r0.f1886b
            r4 = 0
            r5 = r23
            if (r3 != 0) goto Lf
        Ld:
            r3 = r4
            goto L1f
        Lf:
            android.view.View r3 = r3.A(r5)
            if (r3 != 0) goto L16
        L15:
            goto Ld
        L16:
            androidx.recyclerview.widget.d r6 = r0.f1885a
            boolean r6 = r6.j(r3)
            if (r6 == 0) goto L1f
            goto L15
        L1f:
            if (r3 != 0) goto L22
            return r4
        L22:
            android.view.ViewGroup$LayoutParams r6 = r3.getLayoutParams()
            androidx.recyclerview.widget.u r6 = (androidx.recyclerview.widget.u) r6
            int r7 = r6.f1922e
            int r6 = r6.f1923f
            int r6 = r6 + r7
            android.view.View r5 = super.P(r23, r24, r25, r26)
            if (r5 != 0) goto L34
            return r4
        L34:
            r5 = r24
            int r5 = r0.C0(r5)
            r9 = 1
            if (r5 != r9) goto L3f
            r5 = 1
            goto L40
        L3f:
            r5 = 0
        L40:
            boolean r10 = r0.f1627u
            r11 = -1
            if (r5 == r10) goto L4d
            int r5 = r22.v()
            int r5 = r5 - r9
            r10 = -1
            r12 = -1
            goto L54
        L4d:
            int r5 = r22.v()
            r10 = r5
            r5 = 0
            r12 = 1
        L54:
            int r13 = r0.f1622p
            if (r13 != r9) goto L60
            boolean r13 = r22.P0()
            if (r13 == 0) goto L60
            r13 = 1
            goto L61
        L60:
            r13 = 0
        L61:
            int r14 = r0.e1(r5, r1, r2)
            r11 = r5
            r16 = r12
            r8 = -1
            r9 = 0
            r12 = 0
            r15 = -1
            r5 = r4
        L6d:
            if (r11 == r10) goto L7b
            r17 = r10
            int r10 = r0.e1(r11, r1, r2)
            android.view.View r1 = r0.u(r11)
            if (r1 != r3) goto L7f
        L7b:
            r21 = r5
            goto L143
        L7f:
            boolean r18 = r1.hasFocusable()
            if (r18 == 0) goto L93
            if (r10 == r14) goto L93
            if (r4 == 0) goto L8a
            goto L7b
        L8a:
            r18 = r3
            r21 = r5
        L8e:
            r19 = r9
            r9 = 1
            goto L133
        L93:
            android.view.ViewGroup$LayoutParams r10 = r1.getLayoutParams()
            androidx.recyclerview.widget.u r10 = (androidx.recyclerview.widget.u) r10
            int r2 = r10.f1922e
            r18 = r3
            int r3 = r10.f1923f
            int r3 = r3 + r2
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto Lab
            if (r2 != r7) goto Lab
            if (r3 != r6) goto Lab
            return r1
        Lab:
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto Lb3
            if (r4 == 0) goto Lbb
        Lb3:
            boolean r19 = r1.hasFocusable()
            if (r19 != 0) goto Lc1
            if (r5 != 0) goto Lc1
        Lbb:
            r21 = r5
        Lbd:
            r19 = r9
            r9 = 1
            goto L10b
        Lc1:
            int r19 = java.lang.Math.max(r2, r7)
            int r20 = java.lang.Math.min(r3, r6)
            r21 = r5
            int r5 = r20 - r19
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto Le0
            if (r5 <= r9) goto Ld6
        Ld5:
            goto Lbd
        Ld6:
            if (r5 != r9) goto L8e
            if (r2 <= r15) goto Ldc
            r5 = 1
            goto Ldd
        Ldc:
            r5 = 0
        Ldd:
            if (r13 != r5) goto L8e
            goto Ld5
        Le0:
            if (r4 != 0) goto L8e
            r19 = r9
            androidx.recyclerview.widget.t1 r9 = r0.f1887c
            boolean r9 = r9.h(r1)
            if (r9 == 0) goto Lf8
            androidx.recyclerview.widget.t1 r9 = r0.f1888d
            boolean r9 = r9.h(r1)
            if (r9 == 0) goto Lf8
            r9 = 1
            r20 = 1
            goto Lfb
        Lf8:
            r9 = 1
            r20 = 0
        Lfb:
            r20 = r20 ^ 1
            if (r20 == 0) goto L133
            if (r5 <= r12) goto L102
            goto L10b
        L102:
            if (r5 != r12) goto L133
            if (r2 <= r8) goto L108
            r5 = 1
            goto L109
        L108:
            r5 = 0
        L109:
            if (r13 != r5) goto L133
        L10b:
            boolean r5 = r1.hasFocusable()
            if (r5 == 0) goto L124
            int r4 = r10.f1922e
            int r3 = java.lang.Math.min(r3, r6)
            int r2 = java.lang.Math.max(r2, r7)
            int r2 = r3 - r2
            r19 = r2
            r15 = r4
            r5 = r21
            r4 = r1
            goto L135
        L124:
            int r5 = r10.f1922e
            int r3 = java.lang.Math.min(r3, r6)
            int r2 = java.lang.Math.max(r2, r7)
            int r12 = r3 - r2
            r8 = r5
            r5 = r1
            goto L135
        L133:
            r5 = r21
        L135:
            int r11 = r11 + r16
            r1 = r25
            r2 = r26
            r10 = r17
            r3 = r18
            r9 = r19
            goto L6d
        L143:
            if (r4 == 0) goto L146
            goto L148
        L146:
            r4 = r21
        L148:
            return r4
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q0(androidx.recyclerview.widget.y0 r19, androidx.recyclerview.widget.e1 r20, androidx.recyclerview.widget.y r21, androidx.recyclerview.widget.x r22) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            androidx.recyclerview.widget.b0 r5 = r0.f1624r
            int r6 = r5.f1702d
            androidx.recyclerview.widget.r0 r5 = r5.f1707a
            switch(r6) {
                case 0: goto L16;
                default: goto L13;
            }
        L13:
            int r5 = r5.f1896l
            goto L18
        L16:
            int r5 = r5.f1897m
        L18:
            r7 = 1
            r8 = 1073741824(0x40000000, float:2.0)
            if (r5 == r8) goto L1f
            r9 = 1
            goto L20
        L1f:
            r9 = 0
        L20:
            int r10 = r18.v()
            if (r10 <= 0) goto L2d
            int[] r10 = r0.G
            int r11 = r0.F
            r10 = r10[r11]
            goto L2e
        L2d:
            r10 = 0
        L2e:
            if (r9 == 0) goto L33
            r18.j1()
        L33:
            int r11 = r3.f1952e
            if (r11 != r7) goto L39
            r11 = 1
            goto L3a
        L39:
            r11 = 0
        L3a:
            int r12 = r0.F
            if (r11 != 0) goto L4b
            int r12 = r3.f1951d
            int r12 = r0.f1(r12, r1, r2)
            int r13 = r3.f1951d
            int r13 = r0.g1(r13, r1, r2)
            int r12 = r12 + r13
        L4b:
            r13 = 0
        L4c:
            int r14 = r0.F
            if (r13 >= r14) goto La5
            int r14 = r3.f1951d
            if (r14 < 0) goto La5
            int r15 = r20.b()
            if (r14 >= r15) goto La5
            if (r12 <= 0) goto La5
            int r14 = r3.f1951d
            int r15 = r0.g1(r14, r1, r2)
            int r8 = r0.F
            if (r15 > r8) goto L7a
            int r12 = r12 - r15
            if (r12 >= 0) goto L6a
            goto La5
        L6a:
            android.view.View r8 = r3.b(r1)
            if (r8 != 0) goto L71
            goto La5
        L71:
            android.view.View[] r14 = r0.H
            r14[r13] = r8
            int r13 = r13 + 1
            r8 = 1073741824(0x40000000, float:2.0)
            goto L4c
        L7a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Item at position "
            r2.<init>(r3)
            r2.append(r14)
            java.lang.String r3 = " requires "
            r2.append(r3)
            r2.append(r15)
            java.lang.String r3 = " spans but GridLayoutManager has only "
            r2.append(r3)
            int r3 = r0.F
            r2.append(r3)
            java.lang.String r3 = " spans."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        La5:
            if (r13 != 0) goto Laa
            r4.f1943b = r7
            return
        Laa:
            if (r11 == 0) goto Lb0
            r14 = r13
            r12 = 0
            r15 = 1
            goto Lb4
        Lb0:
            int r12 = r13 + (-1)
            r14 = -1
            r15 = -1
        Lb4:
            r7 = 0
        Lb5:
            if (r12 == r14) goto Ld2
            android.view.View[] r6 = r0.H
            r6 = r6[r12]
            android.view.ViewGroup$LayoutParams r16 = r6.getLayoutParams()
            r8 = r16
            androidx.recyclerview.widget.u r8 = (androidx.recyclerview.widget.u) r8
            int r6 = androidx.recyclerview.widget.r0.F(r6)
            int r6 = r0.g1(r6, r1, r2)
            r8.f1923f = r6
            r8.f1922e = r7
            int r7 = r7 + r6
            int r12 = r12 + r15
            goto Lb5
        Ld2:
            r1 = 0
            r2 = 0
            r6 = 0
        Ld5:
            if (r2 >= r13) goto L134
            android.view.View[] r7 = r0.H
            r7 = r7[r2]
            java.util.List r8 = r3.f1958k
            if (r8 != 0) goto Led
            if (r11 == 0) goto Le7
            r8 = 0
            r12 = -1
            r0.b(r7, r12, r8)
            goto Lfa
        Le7:
            r8 = 0
            r12 = -1
            r0.b(r7, r8, r8)
            goto Lfa
        Led:
            r8 = 0
            r12 = -1
            if (r11 == 0) goto Lf6
            r14 = 1
            r0.b(r7, r12, r14)
            goto Lfa
        Lf6:
            r14 = 1
            r0.b(r7, r8, r14)
        Lfa:
            androidx.recyclerview.widget.RecyclerView r12 = r0.f1886b
            android.graphics.Rect r14 = r0.L
            if (r12 != 0) goto L104
            r14.set(r8, r8, r8, r8)
            goto L10b
        L104:
            android.graphics.Rect r12 = r12.K(r7)
            r14.set(r12)
        L10b:
            r0.h1(r7, r5, r8)
            androidx.recyclerview.widget.b0 r8 = r0.f1624r
            int r8 = r8.c(r7)
            if (r8 <= r6) goto L117
            r6 = r8
        L117:
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.u r8 = (androidx.recyclerview.widget.u) r8
            androidx.recyclerview.widget.b0 r12 = r0.f1624r
            int r7 = r12.l(r7)
            float r7 = (float) r7
            r12 = 1065353216(0x3f800000, float:1.0)
            float r7 = r7 * r12
            int r8 = r8.f1923f
            float r8 = (float) r8
            float r7 = r7 / r8
            int r8 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r8 <= 0) goto L131
            r1 = r7
        L131:
            int r2 = r2 + 1
            goto Ld5
        L134:
            if (r9 == 0) goto L160
            int r2 = r0.F
            float r2 = (float) r2
            float r1 = r1 * r2
            int r1 = java.lang.Math.round(r1)
            int r1 = java.lang.Math.max(r1, r10)
            r0.b1(r1)
            r6 = 0
            r8 = 0
        L148:
            if (r8 >= r13) goto L160
            android.view.View[] r1 = r0.H
            r1 = r1[r8]
            r2 = 1
            r5 = 1073741824(0x40000000, float:2.0)
            r0.h1(r1, r5, r2)
            androidx.recyclerview.widget.b0 r2 = r0.f1624r
            int r1 = r2.c(r1)
            if (r1 <= r6) goto L15d
            r6 = r1
        L15d:
            int r8 = r8 + 1
            goto L148
        L160:
            r8 = 0
        L161:
            if (r8 >= r13) goto L1d0
            android.view.View[] r1 = r0.H
            r1 = r1[r8]
            androidx.recyclerview.widget.b0 r2 = r0.f1624r
            int r2 = r2.c(r1)
            if (r2 == r6) goto L1ca
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            androidx.recyclerview.widget.u r2 = (androidx.recyclerview.widget.u) r2
            android.graphics.Rect r5 = r2.f1906b
            int r7 = r5.top
            int r9 = r5.bottom
            int r7 = r7 + r9
            int r9 = r2.topMargin
            int r7 = r7 + r9
            int r9 = r2.bottomMargin
            int r7 = r7 + r9
            int r9 = r5.left
            int r5 = r5.right
            int r9 = r9 + r5
            int r5 = r2.leftMargin
            int r9 = r9 + r5
            int r5 = r2.rightMargin
            int r9 = r9 + r5
            int r5 = r2.f1922e
            int r10 = r2.f1923f
            int r5 = r0.d1(r5, r10)
            int r10 = r0.f1622p
            r11 = 1
            if (r10 != r11) goto L1aa
            int r2 = r2.width
            r10 = 0
            r11 = 1073741824(0x40000000, float:2.0)
            int r2 = androidx.recyclerview.widget.r0.w(r10, r5, r11, r9, r2)
            int r5 = r6 - r7
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r11)
            goto L1ba
        L1aa:
            r10 = 0
            r11 = 1073741824(0x40000000, float:2.0)
            int r9 = r6 - r9
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r11)
            int r2 = r2.height
            int r5 = androidx.recyclerview.widget.r0.w(r10, r5, r11, r7, r2)
            r2 = r9
        L1ba:
            android.view.ViewGroup$LayoutParams r7 = r1.getLayoutParams()
            androidx.recyclerview.widget.s0 r7 = (androidx.recyclerview.widget.s0) r7
            boolean r7 = r0.t0(r1, r2, r5, r7)
            if (r7 == 0) goto L1cd
            r1.measure(r2, r5)
            goto L1cd
        L1ca:
            r10 = 0
            r11 = 1073741824(0x40000000, float:2.0)
        L1cd:
            int r8 = r8 + 1
            goto L161
        L1d0:
            r10 = 0
            r4.f1942a = r6
            int r1 = r0.f1622p
            r2 = 1
            if (r1 != r2) goto L1ee
            int r1 = r3.f1953f
            r2 = -1
            int r8 = r3.f1949b
            if (r1 != r2) goto L1e9
            int r1 = r8 - r6
            r2 = 0
            r3 = 0
            r17 = r8
            r8 = r1
            r1 = r17
            goto L201
        L1e9:
            int r1 = r8 + r6
            r2 = 0
            r3 = 0
            goto L201
        L1ee:
            r2 = -1
            int r1 = r3.f1953f
            int r8 = r3.f1949b
            if (r1 != r2) goto L1fc
            int r1 = r8 - r6
            r2 = r1
            r3 = r8
        L1f9:
            r1 = 0
            r8 = 0
            goto L201
        L1fc:
            int r1 = r8 + r6
            r3 = r1
            r2 = r8
            goto L1f9
        L201:
            r6 = 0
        L202:
            if (r6 >= r13) goto L285
            android.view.View[] r5 = r0.H
            r5 = r5[r6]
            android.view.ViewGroup$LayoutParams r7 = r5.getLayoutParams()
            androidx.recyclerview.widget.u r7 = (androidx.recyclerview.widget.u) r7
            int r9 = r0.f1622p
            r10 = 1
            if (r9 != r10) goto L248
            boolean r2 = r18.P0()
            if (r2 == 0) goto L235
            int r2 = r18.C()
            int[] r3 = r0.G
            int r9 = r0.F
            int r10 = r7.f1922e
            int r9 = r9 - r10
            r3 = r3[r9]
            int r2 = r2 + r3
            androidx.recyclerview.widget.b0 r3 = r0.f1624r
            int r3 = r3.l(r5)
            int r3 = r2 - r3
            r17 = r3
            r3 = r2
            r2 = r17
            goto L25f
        L235:
            int r2 = r18.C()
            int[] r3 = r0.G
            int r9 = r7.f1922e
            r3 = r3[r9]
            int r2 = r2 + r3
            androidx.recyclerview.widget.b0 r3 = r0.f1624r
            int r3 = r3.l(r5)
            int r3 = r3 + r2
            goto L25f
        L248:
            int r1 = r18.E()
            int[] r8 = r0.G
            int r9 = r7.f1922e
            r8 = r8[r9]
            int r1 = r1 + r8
            androidx.recyclerview.widget.b0 r8 = r0.f1624r
            int r8 = r8.l(r5)
            int r8 = r8 + r1
            r17 = r8
            r8 = r1
            r1 = r17
        L25f:
            androidx.recyclerview.widget.r0.L(r5, r2, r8, r3, r1)
            androidx.recyclerview.widget.h1 r9 = r7.f1905a
            boolean r9 = r9.isRemoved()
            if (r9 != 0) goto L272
            androidx.recyclerview.widget.h1 r7 = r7.f1905a
            boolean r7 = r7.isUpdated()
            if (r7 == 0) goto L274
        L272:
            r7 = 1
            goto L276
        L274:
            r7 = 1
            goto L278
        L276:
            r4.f1944c = r7
        L278:
            boolean r9 = r4.f1945d
            boolean r5 = r5.hasFocusable()
            r5 = r5 | r9
            r4.f1945d = r5
            int r6 = r6 + 1
            goto L202
        L285:
            android.view.View[] r1 = r0.H
            r2 = 0
            java.util.Arrays.fill(r1, r2)
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void R0(androidx.recyclerview.widget.y0 r5, androidx.recyclerview.widget.e1 r6, androidx.recyclerview.widget.w r7, int r8) {
            r4 = this;
            r4.j1()
            int r0 = r6.b()
            if (r0 <= 0) goto L40
            boolean r0 = r6.f1735g
            if (r0 != 0) goto L40
            r0 = 1
            if (r8 != r0) goto L12
            r8 = 1
            goto L13
        L12:
            r8 = 0
        L13:
            int r1 = r7.f1934b
            int r1 = r4.f1(r1, r5, r6)
            if (r8 == 0) goto L2a
        L1b:
            if (r1 <= 0) goto L40
            int r8 = r7.f1934b
            if (r8 <= 0) goto L40
            int r8 = r8 + (-1)
            r7.f1934b = r8
            int r1 = r4.f1(r8, r5, r6)
            goto L1b
        L2a:
            int r8 = r6.b()
            int r8 = r8 - r0
            int r0 = r7.f1934b
        L31:
            if (r0 >= r8) goto L3e
            int r2 = r0 + 1
            int r3 = r4.f1(r2, r5, r6)
            if (r3 <= r1) goto L3e
            r0 = r2
            r1 = r3
            goto L31
        L3e:
            r7.f1934b = r0
        L40:
            r4.c1()
            return
    }

    @Override // androidx.recyclerview.widget.r0
    public final void S(androidx.recyclerview.widget.y0 r3, androidx.recyclerview.widget.e1 r4, android.view.View r5, s2.k r6) {
            r2 = this;
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            boolean r1 = r0 instanceof androidx.recyclerview.widget.u
            if (r1 != 0) goto Lc
            r2.R(r5, r6)
            return
        Lc:
            androidx.recyclerview.widget.u r0 = (androidx.recyclerview.widget.u) r0
            androidx.recyclerview.widget.h1 r5 = r0.f1905a
            int r5 = r5.getLayoutPosition()
            int r3 = r2.e1(r5, r3, r4)
            int r4 = r2.f1622p
            r5 = 0
            r1 = 1
            if (r4 != 0) goto L2a
            int r4 = r0.f1922e
            int r0 = r0.f1923f
            s2.j r3 = s2.j.a(r4, r0, r3, r1, r5)
        L26:
            r6.k(r3)
            goto L33
        L2a:
            int r4 = r0.f1922e
            int r0 = r0.f1923f
            s2.j r3 = s2.j.a(r3, r1, r4, r0, r5)
            goto L26
        L33:
            return
    }

    @Override // androidx.recyclerview.widget.r0
    public final void T(int r1, int r2) {
            r0 = this;
            j.t3 r1 = r0.K
            r1.d()
            java.lang.Object r1 = r1.f5506d
            android.util.SparseIntArray r1 = (android.util.SparseIntArray) r1
            r1.clear()
            return
    }

    @Override // androidx.recyclerview.widget.r0
    public final void U() {
            r1 = this;
            j.t3 r0 = r1.K
            r0.d()
            java.lang.Object r0 = r0.f5506d
            android.util.SparseIntArray r0 = (android.util.SparseIntArray) r0
            r0.clear()
            return
    }

    @Override // androidx.recyclerview.widget.r0
    public final void V(int r1, int r2) {
            r0 = this;
            j.t3 r1 = r0.K
            r1.d()
            java.lang.Object r1 = r1.f5506d
            android.util.SparseIntArray r1 = (android.util.SparseIntArray) r1
            r1.clear()
            return
    }

    @Override // androidx.recyclerview.widget.r0
    public final void W(int r1, int r2) {
            r0 = this;
            j.t3 r1 = r0.K
            r1.d()
            java.lang.Object r1 = r1.f5506d
            android.util.SparseIntArray r1 = (android.util.SparseIntArray) r1
            r1.clear()
            return
    }

    @Override // androidx.recyclerview.widget.r0
    public final void X(int r1, int r2) {
            r0 = this;
            j.t3 r1 = r0.K
            r1.d()
            java.lang.Object r1 = r1.f5506d
            android.util.SparseIntArray r1 = (android.util.SparseIntArray) r1
            r1.clear()
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void X0(boolean r2) {
            r1 = this;
            if (r2 != 0) goto L7
            r2 = 0
            super.X0(r2)
            return
        L7:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "GridLayoutManager does not support stack from end. Consider using reverse layout"
            r2.<init>(r0)
            throw r2
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final void Y(androidx.recyclerview.widget.y0 r8, androidx.recyclerview.widget.e1 r9) {
            r7 = this;
            boolean r0 = r9.f1735g
            android.util.SparseIntArray r1 = r7.J
            android.util.SparseIntArray r2 = r7.I
            if (r0 == 0) goto L2c
            int r0 = r7.v()
            r3 = 0
        Ld:
            if (r3 >= r0) goto L2c
            android.view.View r4 = r7.u(r3)
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            androidx.recyclerview.widget.u r4 = (androidx.recyclerview.widget.u) r4
            androidx.recyclerview.widget.h1 r5 = r4.f1905a
            int r5 = r5.getLayoutPosition()
            int r6 = r4.f1923f
            r2.put(r5, r6)
            int r4 = r4.f1922e
            r1.put(r5, r4)
            int r3 = r3 + 1
            goto Ld
        L2c:
            super.Y(r8, r9)
            r2.clear()
            r1.clear()
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final void Z(androidx.recyclerview.widget.e1 r1) {
            r0 = this;
            super.Z(r1)
            r1 = 0
            r0.E = r1
            return
    }

    public final void b1(int r8) {
            r7 = this;
            int[] r0 = r7.G
            int r1 = r7.F
            r2 = 1
            if (r0 == 0) goto L12
            int r3 = r0.length
            int r4 = r1 + 1
            if (r3 != r4) goto L12
            int r3 = r0.length
            int r3 = r3 - r2
            r3 = r0[r3]
            if (r3 == r8) goto L16
        L12:
            int r0 = r1 + 1
            int[] r0 = new int[r0]
        L16:
            r3 = 0
            r0[r3] = r3
            int r4 = r8 / r1
            int r8 = r8 % r1
            r5 = 0
        L1d:
            if (r2 > r1) goto L31
            int r3 = r3 + r8
            if (r3 <= 0) goto L2a
            int r6 = r1 - r3
            if (r6 >= r8) goto L2a
            int r6 = r4 + 1
            int r3 = r3 - r1
            goto L2b
        L2a:
            r6 = r4
        L2b:
            int r5 = r5 + r6
            r0[r2] = r5
            int r2 = r2 + 1
            goto L1d
        L31:
            r7.G = r0
            return
    }

    public final void c1() {
            r2 = this;
            android.view.View[] r0 = r2.H
            if (r0 == 0) goto L9
            int r0 = r0.length
            int r1 = r2.F
            if (r0 == r1) goto Lf
        L9:
            int r0 = r2.F
            android.view.View[] r0 = new android.view.View[r0]
            r2.H = r0
        Lf:
            return
    }

    public final int d1(int r4, int r5) {
            r3 = this;
            int r0 = r3.f1622p
            r1 = 1
            if (r0 != r1) goto L19
            boolean r0 = r3.P0()
            if (r0 == 0) goto L19
            int[] r0 = r3.G
            int r1 = r3.F
            int r2 = r1 - r4
            r2 = r0[r2]
            int r1 = r1 - r4
            int r1 = r1 - r5
            r4 = r0[r1]
            int r2 = r2 - r4
            return r2
        L19:
            int[] r0 = r3.G
            int r5 = r5 + r4
            r5 = r0[r5]
            r4 = r0[r4]
            int r5 = r5 - r4
            return r5
    }

    public final int e1(int r2, androidx.recyclerview.widget.y0 r3, androidx.recyclerview.widget.e1 r4) {
            r1 = this;
            boolean r4 = r4.f1735g
            j.t3 r0 = r1.K
            if (r4 != 0) goto Ld
            int r3 = r1.F
            int r2 = r0.a(r2, r3)
            return r2
        Ld:
            int r3 = r3.b(r2)
            r4 = -1
            if (r3 != r4) goto L29
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Cannot find span size for pre layout position. "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "GridLayoutManager"
            android.util.Log.w(r3, r2)
            r2 = 0
            return r2
        L29:
            int r2 = r1.F
            int r2 = r0.a(r3, r2)
            return r2
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean f(androidx.recyclerview.widget.s0 r1) {
            r0 = this;
            boolean r1 = r1 instanceof androidx.recyclerview.widget.u
            return r1
    }

    public final int f1(int r3, androidx.recyclerview.widget.y0 r4, androidx.recyclerview.widget.e1 r5) {
            r2 = this;
            boolean r5 = r5.f1735g
            j.t3 r0 = r2.K
            if (r5 != 0) goto Ld
            int r4 = r2.F
            int r3 = r0.b(r3, r4)
            return r3
        Ld:
            android.util.SparseIntArray r5 = r2.J
            r1 = -1
            int r5 = r5.get(r3, r1)
            if (r5 == r1) goto L17
            return r5
        L17:
            int r4 = r4.b(r3)
            if (r4 != r1) goto L32
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:"
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "GridLayoutManager"
            android.util.Log.w(r4, r3)
            r3 = 0
            return r3
        L32:
            int r3 = r2.F
            int r3 = r0.b(r4, r3)
            return r3
    }

    public final int g1(int r4, androidx.recyclerview.widget.y0 r5, androidx.recyclerview.widget.e1 r6) {
            r3 = this;
            boolean r6 = r6.f1735g
            j.t3 r0 = r3.K
            r1 = 1
            if (r6 != 0) goto Lb
            r0.getClass()
            return r1
        Lb:
            android.util.SparseIntArray r6 = r3.I
            r2 = -1
            int r6 = r6.get(r4, r2)
            if (r6 == r2) goto L15
            return r6
        L15:
            int r5 = r5.b(r4)
            if (r5 != r2) goto L2f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:"
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "GridLayoutManager"
            android.util.Log.w(r5, r4)
            return r1
        L2f:
            r0.getClass()
            return r1
    }

    public final void h1(android.view.View r9, int r10, boolean r11) {
            r8 = this;
            android.view.ViewGroup$LayoutParams r0 = r9.getLayoutParams()
            androidx.recyclerview.widget.u r0 = (androidx.recyclerview.widget.u) r0
            android.graphics.Rect r1 = r0.f1906b
            int r2 = r1.top
            int r3 = r1.bottom
            int r2 = r2 + r3
            int r3 = r0.topMargin
            int r2 = r2 + r3
            int r3 = r0.bottomMargin
            int r2 = r2 + r3
            int r3 = r1.left
            int r1 = r1.right
            int r3 = r3 + r1
            int r1 = r0.leftMargin
            int r3 = r3 + r1
            int r1 = r0.rightMargin
            int r3 = r3 + r1
            int r1 = r0.f1922e
            int r4 = r0.f1923f
            int r1 = r8.d1(r1, r4)
            int r4 = r8.f1622p
            r5 = 0
            r6 = 1
            if (r4 != r6) goto L41
            int r4 = r0.width
            int r10 = androidx.recyclerview.widget.r0.w(r5, r1, r10, r3, r4)
            androidx.recyclerview.widget.b0 r1 = r8.f1624r
            int r1 = r1.g()
            int r3 = r8.f1897m
            int r0 = r0.height
            int r0 = androidx.recyclerview.widget.r0.w(r6, r1, r3, r2, r0)
            goto L58
        L41:
            int r4 = r0.height
            int r10 = androidx.recyclerview.widget.r0.w(r5, r1, r10, r2, r4)
            androidx.recyclerview.widget.b0 r1 = r8.f1624r
            int r1 = r1.g()
            int r2 = r8.f1896l
            int r0 = r0.width
            int r0 = androidx.recyclerview.widget.r0.w(r6, r1, r2, r3, r0)
            r7 = r0
            r0 = r10
            r10 = r7
        L58:
            android.view.ViewGroup$LayoutParams r1 = r9.getLayoutParams()
            androidx.recyclerview.widget.s0 r1 = (androidx.recyclerview.widget.s0) r1
            if (r11 == 0) goto L65
            boolean r11 = r8.t0(r9, r10, r0, r1)
            goto L69
        L65:
            boolean r11 = r8.r0(r9, r10, r0, r1)
        L69:
            if (r11 == 0) goto L6e
            r9.measure(r10, r0)
        L6e:
            return
    }

    public final void i1(int r3) {
            r2 = this;
            int r0 = r2.F
            if (r3 != r0) goto L5
            return
        L5:
            r0 = 1
            r2.E = r0
            if (r3 < r0) goto L15
            r2.F = r3
            j.t3 r3 = r2.K
            r3.d()
            r2.i0()
            return
        L15:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Span count should be at least 1. Provided "
            java.lang.String r3 = a2.a.k(r1, r3)
            r0.<init>(r3)
            throw r0
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int j0(int r1, androidx.recyclerview.widget.y0 r2, androidx.recyclerview.widget.e1 r3) {
            r0 = this;
            r0.j1()
            r0.c1()
            int r1 = super.j0(r1, r2, r3)
            return r1
    }

    public final void j1() {
            r2 = this;
            int r0 = r2.f1622p
            r1 = 1
            if (r0 != r1) goto L12
            int r0 = r2.f1898n
            int r1 = r2.D()
            int r0 = r0 - r1
            int r1 = r2.C()
        L10:
            int r0 = r0 - r1
            goto L1e
        L12:
            int r0 = r2.f1899o
            int r1 = r2.B()
            int r0 = r0 - r1
            int r1 = r2.E()
            goto L10
        L1e:
            r2.b1(r0)
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int k(androidx.recyclerview.widget.e1 r1) {
            r0 = this;
            int r1 = r0.A0(r1)
            return r1
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int l(androidx.recyclerview.widget.e1 r1) {
            r0 = this;
            int r1 = r0.B0(r1)
            return r1
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int l0(int r1, androidx.recyclerview.widget.y0 r2, androidx.recyclerview.widget.e1 r3) {
            r0 = this;
            r0.j1()
            r0.c1()
            int r1 = super.l0(r1, r2, r3)
            return r1
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int n(androidx.recyclerview.widget.e1 r1) {
            r0 = this;
            int r1 = r0.A0(r1)
            return r1
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final int o(androidx.recyclerview.widget.e1 r1) {
            r0 = this;
            int r1 = r0.B0(r1)
            return r1
    }

    @Override // androidx.recyclerview.widget.r0
    public final void o0(android.graphics.Rect r5, int r6, int r7) {
            r4 = this;
            int[] r0 = r4.G
            if (r0 != 0) goto L7
            super.o0(r5, r6, r7)
        L7:
            int r0 = r4.C()
            int r1 = r4.D()
            int r1 = r1 + r0
            int r0 = r4.E()
            int r2 = r4.B()
            int r2 = r2 + r0
            int r0 = r4.f1622p
            r3 = 1
            if (r0 != r3) goto L41
            int r5 = r5.height()
            int r5 = r5 + r2
            androidx.recyclerview.widget.RecyclerView r0 = r4.f1886b
            java.util.WeakHashMap r2 = r2.y0.f7923a
            int r0 = r2.h0.d(r0)
            int r5 = androidx.recyclerview.widget.r0.g(r7, r5, r0)
            int[] r7 = r4.G
            int r0 = r7.length
            int r0 = r0 - r3
            r7 = r7[r0]
            int r7 = r7 + r1
            androidx.recyclerview.widget.RecyclerView r0 = r4.f1886b
            int r0 = r2.h0.e(r0)
            int r6 = androidx.recyclerview.widget.r0.g(r6, r7, r0)
            goto L63
        L41:
            int r5 = r5.width()
            int r5 = r5 + r1
            androidx.recyclerview.widget.RecyclerView r0 = r4.f1886b
            java.util.WeakHashMap r1 = r2.y0.f7923a
            int r0 = r2.h0.e(r0)
            int r6 = androidx.recyclerview.widget.r0.g(r6, r5, r0)
            int[] r5 = r4.G
            int r0 = r5.length
            int r0 = r0 - r3
            r5 = r5[r0]
            int r5 = r5 + r2
            androidx.recyclerview.widget.RecyclerView r0 = r4.f1886b
            int r0 = r2.h0.d(r0)
            int r5 = androidx.recyclerview.widget.r0.g(r7, r5, r0)
        L63:
            androidx.recyclerview.widget.RecyclerView r7 = r4.f1886b
            androidx.recyclerview.widget.RecyclerView.e(r7, r6, r5)
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final androidx.recyclerview.widget.s0 r() {
            r3 = this;
            int r0 = r3.f1622p
            r1 = -1
            r2 = -2
            if (r0 != 0) goto Lc
            androidx.recyclerview.widget.u r0 = new androidx.recyclerview.widget.u
            r0.<init>(r2, r1)
            return r0
        Lc:
            androidx.recyclerview.widget.u r0 = new androidx.recyclerview.widget.u
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.recyclerview.widget.r0
    public final androidx.recyclerview.widget.s0 s(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            androidx.recyclerview.widget.u r0 = new androidx.recyclerview.widget.u
            r0.<init>(r2, r3)
            r2 = -1
            r0.f1922e = r2
            r2 = 0
            r0.f1923f = r2
            return r0
    }

    @Override // androidx.recyclerview.widget.r0
    public final androidx.recyclerview.widget.s0 t(android.view.ViewGroup.LayoutParams r4) {
            r3 = this;
            boolean r0 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            r1 = 0
            r2 = -1
            if (r0 == 0) goto L12
            androidx.recyclerview.widget.u r0 = new androidx.recyclerview.widget.u
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            r0.<init>(r4)
            r0.f1922e = r2
            r0.f1923f = r1
            return r0
        L12:
            androidx.recyclerview.widget.u r0 = new androidx.recyclerview.widget.u
            r0.<init>(r4)
            r0.f1922e = r2
            r0.f1923f = r1
            return r0
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final boolean w0() {
            r1 = this;
            androidx.recyclerview.widget.z r0 = r1.z
            if (r0 != 0) goto La
            boolean r0 = r1.E
            if (r0 != 0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            return r0
    }

    @Override // androidx.recyclerview.widget.r0
    public final int x(androidx.recyclerview.widget.y0 r3, androidx.recyclerview.widget.e1 r4) {
            r2 = this;
            int r0 = r2.f1622p
            r1 = 1
            if (r0 != r1) goto L8
            int r3 = r2.F
            return r3
        L8:
            int r0 = r4.b()
            if (r0 >= r1) goto L10
            r3 = 0
            return r3
        L10:
            int r0 = r4.b()
            int r0 = r0 - r1
            int r3 = r2.e1(r0, r3, r4)
            int r3 = r3 + r1
            return r3
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void y0(androidx.recyclerview.widget.e1 r6, androidx.recyclerview.widget.y r7, androidx.recyclerview.widget.r r8) {
            r5 = this;
            int r0 = r5.F
            r1 = 0
            r2 = 0
        L4:
            int r3 = r5.F
            if (r2 >= r3) goto L30
            int r3 = r7.f1951d
            if (r3 < 0) goto L30
            int r4 = r6.b()
            if (r3 >= r4) goto L30
            if (r0 <= 0) goto L30
            int r3 = r7.f1951d
            int r4 = r7.f1954g
            int r4 = java.lang.Math.max(r1, r4)
            r8.a(r3, r4)
            j.t3 r3 = r5.K
            r3.getClass()
            int r0 = r0 + (-1)
            int r3 = r7.f1951d
            int r4 = r7.f1952e
            int r3 = r3 + r4
            r7.f1951d = r3
            int r2 = r2 + 1
            goto L4
        L30:
            return
    }
}
