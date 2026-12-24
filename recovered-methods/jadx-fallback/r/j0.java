package r;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7618s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7619t;

    public /* synthetic */ j0(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f7618s = r1
            r0.f7619t = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    public final java.lang.Boolean a() {
            r5 = this;
            int r0 = r5.f7618s
            r1 = 0
            r2 = 1
            java.lang.Object r3 = r5.f7619t
            switch(r0) {
                case 0: goto L80;
                case 1: goto L9;
                case 2: goto L52;
                default: goto L9;
            }
        L9:
            q1.p r3 = (q1.p) r3
            int r0 = r3.a()
            int r0 = r0 + (-1)
            c0.m1 r4 = r3.f7405b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.a(r0)
            int r0 = r3.a()
            if (r0 < 0) goto L31
            int r0 = r3.a()
            if (r0 != 0) goto L2c
            q1.q r0 = r3.f7406c
            r0.getClass()
            r1 = 1
        L2c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L31:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AdapterWithRefCount.decrementRefCount called too many times (refCount="
            r0.<init>(r1)
            int r1 = r3.a()
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L52:
            c0.s2 r3 = (c0.s2) r3
            java.lang.Object r0 = r3.getValue()
            s.x1 r0 = (s.x1) r0
            s.r1 r3 = r0.f8313d
            boolean r3 = r3.e()
            if (r3 != 0) goto L7a
            c0.m1 r3 = r0.f8316g
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L7a
            r.b2 r0 = r0.f8315f
            if (r0 == 0) goto L7b
            boolean r0 = r0.d()
            if (r0 == 0) goto L7b
        L7a:
            r1 = 1
        L7b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L80:
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r0 = r3.getParent()
        L86:
            if (r0 == 0) goto L9b
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L9b
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            boolean r3 = r0.shouldDelayChildPressedState()
            if (r3 == 0) goto L96
            r1 = 1
            goto L9b
        L96:
            android.view.ViewParent r0 = r0.getParent()
            goto L86
        L9b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
    }

    public final java.util.List b() {
            r3 = this;
            int r0 = r3.f7618s
            java.lang.Object r1 = r3.f7619t
            switch(r0) {
                case 26: goto L3e;
                default: goto L7;
            }
        L7:
            e8.k r1 = (e8.k) r1
            a8.n r0 = r1.f4263d
            v4.d.j(r0)
            java.util.List r0 = r0.a()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r7.e.y0(r0)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L21:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3d
            java.lang.Object r2 = r0.next()
            java.security.cert.Certificate r2 = (java.security.cert.Certificate) r2
            if (r2 == 0) goto L35
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2
            r1.add(r2)
            goto L21
        L35:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            r0.<init>(r1)
            throw r0
        L3d:
            return r1
        L3e:
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    @Override // i7.a
    public final java.lang.Object invoke() {
            r6 = this;
            y6.l r0 = y6.l.f10897a
            int r1 = r6.f7618s
            r2 = 0
            java.lang.Object r3 = r6.f7619t
            switch(r1) {
                case 0: goto L115;
                case 1: goto L111;
                case 2: goto L10c;
                case 3: goto L108;
                case 4: goto L104;
                case 5: goto L100;
                case 6: goto Lfc;
                case 7: goto Lf8;
                case 8: goto Lf4;
                case 9: goto Le5;
                case 10: goto Ld6;
                case 11: goto Ld2;
                case 12: goto Lce;
                case 13: goto Lca;
                case 14: goto Lc6;
                case 15: goto Lc2;
                case 16: goto Lbe;
                case 17: goto La;
                case 18: goto L5a;
                case 19: goto L50;
                case 20: goto L3a;
                case 21: goto L35;
                case 22: goto L2b;
                case 23: goto L24;
                case 24: goto L15;
                case 25: goto L14;
                case 26: goto Lf;
                default: goto La;
            }
        La:
            java.util.List r0 = r6.b()
            return r0
        Lf:
            java.util.List r0 = r6.b()
            return r0
        L14:
            return r3
        L15:
            k3.a0 r3 = (k3.a0) r3
            r3.getClass()
            k3.b0 r0 = new k3.b0
            k3.o0 r1 = r3.f5936u
            android.content.Context r2 = r3.f5916a
            r0.<init>(r2, r1)
            return r0
        L24:
            androidx.lifecycle.z0 r3 = (androidx.lifecycle.z0) r3
            androidx.lifecycle.q0 r0 = androidx.lifecycle.o0.e(r3)
            return r0
        L2b:
            android.view.inputmethod.BaseInputConnection r0 = new android.view.inputmethod.BaseInputConnection
            q1.c0 r3 = (q1.c0) r3
            android.view.View r1 = r3.f7380a
            r0.<init>(r1, r2)
            return r0
        L35:
            java.lang.Boolean r0 = r6.a()
            return r0
        L3a:
            q1.k r3 = (q1.k) r3
            android.view.View r0 = r3.f7403a
            android.content.Context r0 = r0.getContext()
            java.lang.String r1 = "input_method"
            java.lang.Object r0 = r0.getSystemService(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            v4.d.k(r0, r1)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            return r0
        L50:
            l1.f r0 = new l1.f
            l1.s r3 = (l1.s) r3
            android.text.Layout r1 = r3.f6305d
            r0.<init>(r1)
            return r0
        L5a:
            j6.d r0 = new j6.d
            k1.a r3 = (k1.a) r3
            s1.c r1 = r3.f5754a
            s1.d r1 = r1.f8428g
            java.util.Locale r1 = r1.getTextLocale()
            java.lang.String r4 = "paragraphIntrinsics.textPaint.textLocale"
            v4.d.l(r1, r4)
            l1.s r3 = r3.f5757d
            java.lang.CharSequence r3 = r3.h()
            r0.<init>()
            int r4 = r3.length()
            int r5 = r3.length()
            if (r5 < 0) goto Lb2
            if (r4 < 0) goto La6
            int r5 = r3.length()
            if (r4 > r5) goto La6
            java.text.BreakIterator r1 = java.text.BreakIterator.getWordInstance(r1)
            java.lang.String r5 = "getWordInstance(locale)"
            v4.d.l(r1, r5)
            r5 = -50
            java.lang.Math.max(r2, r5)
            int r2 = r3.length()
            int r5 = r4 + 50
            java.lang.Math.min(r2, r5)
            l1.c r2 = new l1.c
            r2.<init>(r3, r4)
            r1.setText(r2)
            return r0
        La6:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "input end index is outside the CharSequence"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lb2:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "input start index is outside the CharSequence"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lbe:
            r6.m55invoke()
            return r0
        Lc2:
            r6.m55invoke()
            return r0
        Lc6:
            r6.m55invoke()
            return r0
        Lca:
            r6.m55invoke()
            return r0
        Lce:
            r6.m55invoke()
            return r0
        Ld2:
            r6.m55invoke()
            return r0
        Ld6:
            switch(r1) {
                case 9: goto Le0;
                default: goto Ld9;
            }
        Ld9:
            a1.g r3 = (a1.g) r3
            s7.y r0 = r3.i()
            goto Le4
        Le0:
            a1.d r3 = (a1.d) r3
            s7.y r0 = r3.f119b
        Le4:
            return r0
        Le5:
            switch(r1) {
                case 9: goto Lef;
                default: goto Le8;
            }
        Le8:
            a1.g r3 = (a1.g) r3
            s7.y r0 = r3.i()
            goto Lf3
        Lef:
            a1.d r3 = (a1.d) r3
            s7.y r0 = r3.f119b
        Lf3:
            return r0
        Lf4:
            r6.m55invoke()
            return r0
        Lf8:
            r6.m55invoke()
            return r0
        Lfc:
            r6.m55invoke()
            return r0
        L100:
            r6.m55invoke()
            return r0
        L104:
            r6.m55invoke()
            return r0
        L108:
            r6.m55invoke()
            return r0
        L10c:
            java.lang.Boolean r0 = r6.a()
            return r0
        L111:
            r6.m55invoke()
            return r0
        L115:
            java.lang.Boolean r0 = r6.a()
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m55invoke() {
            r15 = this;
            int r0 = r15.f7618s
            r1 = 0
            r2 = 1
            switch(r0) {
                case 1: goto L315;
                case 2: goto L7;
                case 3: goto L2fa;
                case 4: goto L2ad;
                case 5: goto L118;
                case 6: goto L110;
                case 7: goto L104;
                case 8: goto Lf8;
                case 9: goto L7;
                case 10: goto L7;
                case 11: goto Lc5;
                case 12: goto L56;
                case 13: goto L45;
                case 14: goto L39;
                case 15: goto L2f;
                case 16: goto Lf;
                default: goto L7;
            }
        L7:
            java.lang.Object r0 = r15.f7619t
            androidx.compose.ui.platform.n1 r0 = (androidx.compose.ui.platform.n1) r0
            r0.getClass()
            return
        Lf:
            java.lang.Object r0 = r15.f7619t
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.ui.platform.AndroidComposeView) r0
            android.view.MotionEvent r1 = r0.f886w0
            if (r1 == 0) goto L2e
            int r1 = r1.getActionMasked()
            r2 = 7
            if (r1 == r2) goto L23
            r2 = 9
            if (r1 == r2) goto L23
            goto L2e
        L23:
            long r1 = android.os.SystemClock.uptimeMillis()
            r0.f888x0 = r1
            androidx.activity.f r1 = r0.A0
            r0.post(r1)
        L2e:
            return
        L2f:
            java.lang.Object r0 = r15.f7619t
            i7.c r0 = (i7.c) r0
            s0.b0 r1 = g1.c1.R
            r0.invoke(r1)
            return
        L39:
            java.lang.Object r0 = r15.f7619t
            g1.c1 r0 = (g1.c1) r0
            g1.c1 r0 = r0.A
            if (r0 == 0) goto L44
            r0.p0()
        L44:
            return
        L45:
            java.lang.Object r0 = r15.f7619t
            g1.i0 r0 = (g1.i0) r0
            g1.p0 r0 = r0.Q
            g1.o0 r1 = r0.f4573k
            r1.F = r2
            g1.m0 r0 = r0.f4574l
            if (r0 == 0) goto L55
            r0.D = r2
        L55:
            return
        L56:
            java.lang.Object r0 = r15.f7619t
            f1.e r0 = (f1.e) r0
            r0.f4332f = r1
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            d0.h r3 = r0.f4330d
            int r4 = r3.f3809u
            d0.h r5 = r0.f4331e
            if (r4 <= 0) goto L85
            java.lang.Object[] r6 = r3.f3807s
            r7 = 0
        L6c:
            r8 = r6[r7]
            g1.i0 r8 = (g1.i0) r8
            java.lang.Object[] r9 = r5.f3807s
            r9 = r9[r7]
            f1.c r9 = (f1.c) r9
            g1.x0 r8 = r8.P
            n0.n r8 = r8.f4611e
            boolean r10 = r8.B
            if (r10 == 0) goto L81
            f1.e.b(r8, r9, r2)
        L81:
            int r7 = r7 + 1
            if (r7 < r4) goto L6c
        L85:
            r3.g()
            r5.g()
            d0.h r3 = r0.f4328b
            int r4 = r3.f3809u
            d0.h r0 = r0.f4329c
            if (r4 <= 0) goto Laa
            java.lang.Object[] r5 = r3.f3807s
        L95:
            r6 = r5[r1]
            g1.e r6 = (g1.e) r6
            java.lang.Object[] r7 = r0.f3807s
            r7 = r7[r1]
            f1.c r7 = (f1.c) r7
            boolean r8 = r6.B
            if (r8 == 0) goto La6
            f1.e.b(r6, r7, r2)
        La6:
            int r1 = r1 + 1
            if (r1 < r4) goto L95
        Laa:
            r3.g()
            r0.g()
            java.util.Iterator r0 = r2.iterator()
        Lb4:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lc4
            java.lang.Object r1 = r0.next()
            g1.e r1 = (g1.e) r1
            r1.s()
            goto Lb4
        Lc4:
            return
        Lc5:
            java.lang.Object r0 = r15.f7619t
            e1.p0 r0 = (e1.p0) r0
            e1.s r0 = r0.a()
            java.util.LinkedHashMap r3 = r0.f4150e
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        Ld7:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lec
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            e1.o r4 = (e1.o) r4
            r4.f4128d = r2
            goto Ld7
        Lec:
            g1.i0 r0 = r0.f4146a
            g1.p0 r2 = r0.Q
            boolean r2 = r2.f4565c
            if (r2 != 0) goto Lf7
            r0.H(r1)
        Lf7:
            return
        Lf8:
            java.lang.Object r0 = r15.f7619t
            w0.e1 r0 = (w0.e1) r0
            c0.m1 r0 = r0.f9478h
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.a(r1)
            return
        L104:
            java.lang.Object r0 = r15.f7619t
            w0.x r0 = (w0.x) r0
            r0.f9578c = r2
            i7.a r0 = r0.f9580e
            r0.invoke()
            return
        L110:
            java.lang.Object r0 = r15.f7619t
            q0.q r0 = (q0.q) r0
            r0.n()
            return
        L118:
            java.lang.Object r0 = r15.f7619t
            q0.d r0 = (q0.d) r0
            java.lang.Object r3 = r0.f7342v
            java.util.Set r3 = (java.util.Set) r3
            java.util.Iterator r3 = r3.iterator()
        L124:
            boolean r4 = r3.hasNext()
            java.lang.String r5 = "Check failed."
            r6 = 16
            if (r4 == 0) goto L18b
            java.lang.Object r4 = r3.next()
            q0.j r4 = (q0.j) r4
            n0.n r4 = (n0.n) r4
            n0.n r4 = r4.f6639s
            boolean r7 = r4.B
            if (r7 == 0) goto L181
            d0.h r5 = new d0.h
            n0.n[] r6 = new n0.n[r6]
            r5.<init>()
            r5.f3807s = r6
            r5.f3809u = r1
            n0.n r6 = r4.f6643w
            if (r6 != 0) goto L14f
        L14b:
            g1.h.b(r5, r4)
            goto L152
        L14f:
            r5.b(r6)
        L152:
            boolean r4 = r5.k()
            if (r4 == 0) goto L124
            int r4 = r5.f3809u
            int r4 = r4 - r2
            java.lang.Object r4 = r5.m(r4)
            n0.n r4 = (n0.n) r4
            int r6 = r4.f6641u
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 != 0) goto L168
            goto L14b
        L168:
            if (r4 == 0) goto L152
            int r6 = r4.f6640t
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L17e
            boolean r6 = r4 instanceof q0.q
            if (r6 == 0) goto L152
            q0.q r4 = (q0.q) r4
            java.lang.Object r6 = r0.f7340t
            java.util.Set r6 = (java.util.Set) r6
            r6.add(r4)
            goto L152
        L17e:
            n0.n r4 = r4.f6643w
            goto L168
        L181:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r5.toString()
            r0.<init>(r1)
            throw r0
        L18b:
            java.lang.Object r3 = r0.f7342v
            java.util.Set r3 = (java.util.Set) r3
            r3.clear()
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            java.lang.Object r4 = r0.f7341u
            java.util.Set r4 = (java.util.Set) r4
            java.util.Iterator r4 = r4.iterator()
        L19f:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L230
            java.lang.Object r7 = r4.next()
            q0.c r7 = (q0.c) r7
            r8 = r7
            n0.n r8 = (n0.n) r8
            n0.n r8 = r8.f6639s
            boolean r9 = r8.B
            q0.p r10 = q0.p.f7371v
            if (r9 != 0) goto L1b8
            goto L221
        L1b8:
            if (r9 == 0) goto L226
            d0.h r9 = new d0.h
            n0.n[] r11 = new n0.n[r6]
            r9.<init>()
            r9.f3807s = r11
            r9.f3809u = r1
            n0.n r11 = r8.f6643w
            if (r11 != 0) goto L1cd
            g1.h.b(r9, r8)
            goto L1d0
        L1cd:
            r9.b(r11)
        L1d0:
            r8 = 0
            r11 = 1
            r12 = 0
        L1d3:
            boolean r13 = r9.k()
            if (r13 == 0) goto L210
            int r13 = r9.f3809u
            int r13 = r13 - r2
            java.lang.Object r13 = r9.m(r13)
            n0.n r13 = (n0.n) r13
            int r14 = r13.f6641u
            r14 = r14 & 1024(0x400, float:1.435E-42)
            if (r14 != 0) goto L1ec
            g1.h.b(r9, r13)
            goto L1d3
        L1ec:
            if (r13 == 0) goto L1d3
            int r14 = r13.f6640t
            r14 = r14 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L20d
            boolean r14 = r13 instanceof q0.q
            if (r14 == 0) goto L1d3
            q0.q r13 = (q0.q) r13
            if (r8 == 0) goto L1fd
            r12 = 1
        L1fd:
            java.lang.Object r8 = r0.f7340t
            java.util.Set r8 = (java.util.Set) r8
            boolean r8 = r8.contains(r13)
            if (r8 == 0) goto L20b
            r3.add(r13)
            r11 = 0
        L20b:
            r8 = r13
            goto L1d3
        L20d:
            n0.n r13 = r13.f6643w
            goto L1ec
        L210:
            if (r11 == 0) goto L19f
            if (r12 == 0) goto L219
            q0.p r10 = androidx.compose.ui.focus.a.p(r7)
            goto L221
        L219:
            if (r8 == 0) goto L221
            q0.p r8 = r8.C
            if (r8 != 0) goto L220
            goto L221
        L220:
            r10 = r8
        L221:
            r7.c(r10)
            goto L19f
        L226:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r5.toString()
            r0.<init>(r1)
            throw r0
        L230:
            java.lang.Object r1 = r0.f7341u
            java.util.Set r1 = (java.util.Set) r1
            r1.clear()
            java.lang.Object r1 = r0.f7340t
            java.util.Set r1 = (java.util.Set) r1
            java.util.Iterator r1 = r1.iterator()
        L23f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L266
            java.lang.Object r2 = r1.next()
            q0.q r2 = (q0.q) r2
            boolean r4 = r2.B
            if (r4 == 0) goto L23f
            q0.p r4 = r2.C
            r2.o()
            q0.p r6 = r2.C
            boolean r4 = v4.d.c(r4, r6)
            if (r4 == 0) goto L262
            boolean r4 = r3.contains(r2)
            if (r4 == 0) goto L23f
        L262:
            androidx.compose.ui.focus.a.x(r2)
            goto L23f
        L266:
            java.lang.Object r1 = r0.f7340t
            java.util.Set r1 = (java.util.Set) r1
            r1.clear()
            r3.clear()
            java.lang.Object r1 = r0.f7342v
            java.util.Set r1 = (java.util.Set) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L2a3
            java.lang.Object r1 = r0.f7341u
            java.util.Set r1 = (java.util.Set) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L299
            java.lang.Object r0 = r0.f7340t
            java.util.Set r0 = (java.util.Set) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L28f
            return
        L28f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r5.toString()
            r0.<init>(r1)
            throw r0
        L299:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r5.toString()
            r0.<init>(r1)
            throw r0
        L2a3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r5.toString()
            r0.<init>(r1)
            throw r0
        L2ad:
            java.lang.Object r0 = r15.f7619t
            l0.z r0 = (l0.z) r0
            d0.h r3 = r0.f6251f
            monitor-enter(r3)
            boolean r4 = r0.f6248c     // Catch: java.lang.Throwable -> L2ea
            if (r4 != 0) goto L2ec
            r0.f6248c = r2     // Catch: java.lang.Throwable -> L2ea
            d0.h r4 = r0.f6251f     // Catch: java.lang.Throwable -> L2e2
            int r5 = r4.f3809u     // Catch: java.lang.Throwable -> L2e2
            if (r5 <= 0) goto L2e4
            java.lang.Object[] r4 = r4.f3807s     // Catch: java.lang.Throwable -> L2e2
            r6 = 0
        L2c3:
            r7 = r4[r6]     // Catch: java.lang.Throwable -> L2e2
            l0.y r7 = (l0.y) r7     // Catch: java.lang.Throwable -> L2e2
            d0.c r8 = r7.f6240g     // Catch: java.lang.Throwable -> L2e2
            int r9 = r8.f3795s     // Catch: java.lang.Throwable -> L2e2
            r10 = 0
        L2cc:
            if (r10 >= r9) goto L2da
            java.lang.Object r11 = r8.get(r10)     // Catch: java.lang.Throwable -> L2e2
            i7.c r12 = r7.f6234a     // Catch: java.lang.Throwable -> L2e2
            r12.invoke(r11)     // Catch: java.lang.Throwable -> L2e2
            int r10 = r10 + 1
            goto L2cc
        L2da:
            r8.clear()     // Catch: java.lang.Throwable -> L2e2
            int r6 = r6 + 1
            if (r6 < r5) goto L2c3
            goto L2e4
        L2e2:
            r2 = move-exception
            goto L2e7
        L2e4:
            r0.f6248c = r1     // Catch: java.lang.Throwable -> L2ea
            goto L2ec
        L2e7:
            r0.f6248c = r1     // Catch: java.lang.Throwable -> L2ea
            throw r2     // Catch: java.lang.Throwable -> L2ea
        L2ea:
            r0 = move-exception
            goto L2f8
        L2ec:
            monitor-exit(r3)
            java.lang.Object r0 = r15.f7619t
            l0.z r0 = (l0.z) r0
            boolean r0 = l0.z.a(r0)
            if (r0 != 0) goto L2ad
            return
        L2f8:
            monitor-exit(r3)
            throw r0
        L2fa:
            java.lang.Object r0 = r15.f7619t
            a0.a r0 = (a0.a) r0
            c0.m1 r1 = r0.f18h
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r1 = r1 ^ r2
            c0.m1 r0 = r0.f18h
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.a(r1)
            return
        L315:
            java.lang.Object r0 = r15.f7619t
            s.f r0 = (s.f) r0
            s.b r3 = r0.f8060w
        L31b:
            d0.h r4 = r3.f8016a
            boolean r4 = r4.k()
            if (r4 == 0) goto L366
            d0.h r4 = r3.f8016a
            boolean r5 = r4.j()
            if (r5 != 0) goto L35e
            int r5 = r4.f3809u
            int r5 = r5 - r2
            java.lang.Object[] r6 = r4.f3807s
            r5 = r6[r5]
            s.c r5 = (s.c) r5
            i7.a r5 = r5.f8029a
            java.lang.Object r5 = r5.invoke()
            r0.d r5 = (r0.d) r5
            if (r5 != 0) goto L33f
            goto L34d
        L33f:
            long r6 = r0.B
            long r5 = r0.i(r5, r6)
            long r7 = r0.c.f7783b
            boolean r5 = r0.c.a(r5, r7)
            if (r5 == 0) goto L366
        L34d:
            int r5 = r4.f3809u
            int r5 = r5 - r2
            java.lang.Object r4 = r4.m(r5)
            s.c r4 = (s.c) r4
            s7.g r4 = r4.f8030b
            y6.l r5 = y6.l.f10897a
            r4.resumeWith(r5)
            goto L31b
        L35e:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "MutableVector is empty."
            r0.<init>(r1)
            throw r0
        L366:
            boolean r3 = r0.A
            if (r3 == 0) goto L380
            r0.d r3 = r0.e()
            if (r3 == 0) goto L380
            long r4 = r0.B
            long r3 = r0.i(r3, r4)
            long r5 = r0.c.f7783b
            boolean r3 = r0.c.a(r3, r5)
            if (r3 != r2) goto L380
            r0.A = r1
        L380:
            s.y2 r1 = r0.D
            float r0 = s.f.d(r0)
            r1.f8341d = r0
            return
    }
}
