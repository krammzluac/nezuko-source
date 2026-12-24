package androidx.activity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements java.lang.Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f536s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f537t;

    public /* synthetic */ b(int r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.f536s = r1
            r0.f537t = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r30 = this;
            r1 = r30
            int r0 = r1.f536s
            r2 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            r12 = 0
            r13 = 2
            r14 = 1
            switch(r0) {
                case 0: goto L854;
                case 1: goto L845;
                case 2: goto L83d;
                case 3: goto Lf;
                case 4: goto L835;
                case 5: goto L82d;
                case 6: goto L802;
                case 7: goto L7f5;
                case 8: goto L1bb;
                case 9: goto L114;
                case 10: goto L100;
                case 11: goto Ld6;
                case 12: goto Lf;
                case 13: goto Lb2;
                case 14: goto Laa;
                case 15: goto L9a;
                case 16: goto L3b;
                case 17: goto L33;
                case 18: goto L2b;
                case 19: goto L1f;
                case 20: goto L17;
                default: goto Lf;
            }
        Lf:
            java.lang.Object r0 = r1.f537t
            com.wardrumstudios.utils.WarMedia r0 = (com.wardrumstudios.utils.WarMedia) r0
            com.wardrumstudios.utils.WarMedia.A(r0)
            return
        L17:
            java.lang.Object r0 = r1.f537t
            com.nvidia.devtech.NvEventQueueActivity r0 = (com.nvidia.devtech.NvEventQueueActivity) r0
            com.nvidia.devtech.NvEventQueueActivity.l(r0)
            return
        L1f:
            java.lang.Object r0 = r1.f537t
            v6.e r0 = (v6.e) r0
            v6.g r2 = r0.f9276y
            int r0 = r0.f9270s
            r2.notifyItemChanged(r0)
            return
        L2b:
            java.lang.Object r0 = r1.f537t
            com.nezukosamp.game.ui.widgets.adapter.DialogAdapter r0 = (com.nezukosamp.game.ui.widgets.adapter.DialogAdapter) r0
            r0.updateSizes()
            return
        L33:
            java.lang.Object r0 = r1.f537t
            com.nezukosamp.game.ui.UI r0 = (com.nezukosamp.game.ui.UI) r0
            com.nezukosamp.game.ui.UI.m(r0)
            return
        L3b:
            java.lang.Object r0 = r1.f537t
            l6.a r0 = (l6.a) r0
            java.lang.Object r3 = l6.a.f6342m
            r0.getClass()
            java.lang.Object r3 = l6.a.f6342m
            monitor-enter(r3)
            a6.g r4 = r0.f6344a     // Catch: java.lang.Throwable -> L80
            r4.a()     // Catch: java.lang.Throwable -> L80
            android.content.Context r4 = r4.f342a     // Catch: java.lang.Throwable -> L80
            g4.b r4 = g4.b.a(r4)     // Catch: java.lang.Throwable -> L80
            com.google.android.gms.internal.measurement.r4 r5 = r0.f6346c     // Catch: java.lang.Throwable -> L91
            m6.a r5 = r5.h()     // Catch: java.lang.Throwable -> L91
            m6.c r6 = m6.c.f6540t     // Catch: java.lang.Throwable -> L91
            m6.c r7 = r5.f6530b     // Catch: java.lang.Throwable -> L91
            if (r7 == r6) goto L62
            m6.c r6 = m6.c.f6539s     // Catch: java.lang.Throwable -> L91
            if (r7 != r6) goto L7a
        L62:
            java.lang.String r6 = r0.f(r5)     // Catch: java.lang.Throwable -> L91
            com.google.android.gms.internal.measurement.r4 r7 = r0.f6346c     // Catch: java.lang.Throwable -> L91
            j.d4 r5 = r5.a()     // Catch: java.lang.Throwable -> L91
            r5.f5324a = r6     // Catch: java.lang.Throwable -> L91
            m6.c r6 = m6.c.f6541u     // Catch: java.lang.Throwable -> L91
            r5.h(r6)     // Catch: java.lang.Throwable -> L91
            m6.a r5 = r5.f()     // Catch: java.lang.Throwable -> L91
            r7.g(r5)     // Catch: java.lang.Throwable -> L91
        L7a:
            if (r4 == 0) goto L82
            r4.A()     // Catch: java.lang.Throwable -> L80
            goto L82
        L80:
            r0 = move-exception
            goto L98
        L82:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L80
            r0.i(r5)
            java.util.concurrent.ThreadPoolExecutor r3 = r0.f6352i
            com.nvidia.devtech.c r4 = new com.nvidia.devtech.c
            r4.<init>(r0, r2, r13)
            r3.execute(r4)
            return
        L91:
            r0 = move-exception
            if (r4 == 0) goto L97
            r4.A()     // Catch: java.lang.Throwable -> L80
        L97:
            throw r0     // Catch: java.lang.Throwable -> L80
        L98:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L80
            throw r0
        L9a:
            java.lang.Object r0 = r1.f537t
            v5.l r0 = (v5.l) r0
            android.widget.AutoCompleteTextView r2 = r0.f9185h
            boolean r2 = r2.isPopupShowing()
            r0.t(r2)
            r0.f9190m = r2
            return
        Laa:
            java.lang.Object r0 = r1.f537t
            v5.e r0 = (v5.e) r0
            r0.t(r14)
            return
        Lb2:
            java.lang.Object r0 = r1.f537t
            c5.d r0 = (c5.d) r0
            r0.f2723c = r2
            f2.a r2 = r0.f2725e
            com.google.android.material.sidesheet.SideSheetBehavior r2 = (com.google.android.material.sidesheet.SideSheetBehavior) r2
            z2.e r3 = r2.f3424i
            if (r3 == 0) goto Lcc
            boolean r3 = r3.f()
            if (r3 == 0) goto Lcc
            int r2 = r0.f2722b
            r0.a(r2)
            goto Ld5
        Lcc:
            int r3 = r2.f3423h
            if (r3 != r13) goto Ld5
            int r0 = r0.f2722b
            r2.r(r0)
        Ld5:
            return
        Ld6:
            java.lang.Object r0 = r1.f537t
            androidx.lifecycle.h0 r0 = (androidx.lifecycle.h0) r0
            androidx.lifecycle.h0 r2 = androidx.lifecycle.h0.A
            java.lang.String r2 = "this$0"
            v4.d.m(r0, r2)
            int r2 = r0.f1552t
            if (r2 != 0) goto Lee
            r0.f1553u = r14
            androidx.lifecycle.x r2 = r0.f1556x
            androidx.lifecycle.n r3 = androidx.lifecycle.n.ON_PAUSE
            r2.e(r3)
        Lee:
            int r2 = r0.f1551s
            if (r2 != 0) goto Lff
            boolean r2 = r0.f1553u
            if (r2 == 0) goto Lff
            androidx.lifecycle.x r2 = r0.f1556x
            androidx.lifecycle.n r3 = androidx.lifecycle.n.ON_STOP
            r2.e(r3)
            r0.f1554v = r14
        Lff:
            return
        L100:
            java.lang.Object r0 = r1.f537t
            android.view.View r0 = (android.view.View) r0
            android.content.Context r3 = r0.getContext()
            java.lang.String r4 = "input_method"
            java.lang.Object r3 = r3.getSystemService(r4)
            android.view.inputmethod.InputMethodManager r3 = (android.view.inputmethod.InputMethodManager) r3
            r3.showSoftInput(r0, r2)
            return
        L114:
            java.lang.Object r0 = r1.f537t
            r3 = r0
            android.app.Activity r3 = (android.app.Activity) r3
            int r0 = h2.g.f4794b
            boolean r0 = r3.isFinishing()
            if (r0 != 0) goto L1ba
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 28
            if (r0 < r4) goto L12e
            java.lang.Class r0 = h2.i.f4801a
            r3.recreate()
            goto L1ba
        L12e:
            java.lang.Class r4 = h2.i.f4801a
            r4 = 27
            r5 = 26
            if (r0 == r5) goto L13b
            if (r0 != r4) goto L139
            goto L13b
        L139:
            r6 = 0
            goto L13c
        L13b:
            r6 = 1
        L13c:
            java.lang.reflect.Method r7 = h2.i.f4806f
            if (r6 == 0) goto L144
            if (r7 != 0) goto L144
            goto L1b7
        L144:
            java.lang.reflect.Method r6 = h2.i.f4805e
            if (r6 != 0) goto L14d
            java.lang.reflect.Method r6 = h2.i.f4804d
            if (r6 != 0) goto L14d
            goto L1b7
        L14d:
            java.lang.reflect.Field r6 = h2.i.f4803c     // Catch: java.lang.Throwable -> L1b7
            java.lang.Object r6 = r6.get(r3)     // Catch: java.lang.Throwable -> L1b7
            if (r6 != 0) goto L156
            goto L1b7
        L156:
            java.lang.reflect.Field r8 = h2.i.f4802b     // Catch: java.lang.Throwable -> L1b7
            java.lang.Object r8 = r8.get(r3)     // Catch: java.lang.Throwable -> L1b7
            if (r8 != 0) goto L15f
            goto L1b7
        L15f:
            android.app.Application r15 = r3.getApplication()     // Catch: java.lang.Throwable -> L1b7
            h2.h r10 = new h2.h     // Catch: java.lang.Throwable -> L1b7
            r10.<init>(r3)     // Catch: java.lang.Throwable -> L1b7
            r15.registerActivityLifecycleCallbacks(r10)     // Catch: java.lang.Throwable -> L1b7
            android.os.Handler r11 = h2.i.f4807g
            j.j r13 = new j.j     // Catch: java.lang.Throwable -> L1b7
            r13.<init>(r10, r6, r14)     // Catch: java.lang.Throwable -> L1b7
            r11.post(r13)     // Catch: java.lang.Throwable -> L1b7
            if (r0 == r5) goto L180
            if (r0 != r4) goto L17a
            goto L180
        L17a:
            r3.recreate()     // Catch: java.lang.Throwable -> L17e
            goto L1a3
        L17e:
            r0 = move-exception
            goto L1ad
        L180:
            r0 = 9
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L17e
            r0[r2] = r6     // Catch: java.lang.Throwable -> L17e
            r0[r14] = r12     // Catch: java.lang.Throwable -> L17e
            r2 = 2
            r0[r2] = r12     // Catch: java.lang.Throwable -> L17e
            r2 = 3
            r0[r2] = r9     // Catch: java.lang.Throwable -> L17e
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L17e
            r4 = 4
            r0[r4] = r2     // Catch: java.lang.Throwable -> L17e
            r4 = 5
            r0[r4] = r12     // Catch: java.lang.Throwable -> L17e
            r4 = 6
            r0[r4] = r12     // Catch: java.lang.Throwable -> L17e
            r4 = 7
            r0[r4] = r2     // Catch: java.lang.Throwable -> L17e
            r4 = 8
            r0[r4] = r2     // Catch: java.lang.Throwable -> L17e
            r7.invoke(r8, r0)     // Catch: java.lang.Throwable -> L17e
        L1a3:
            j.j r0 = new j.j     // Catch: java.lang.Throwable -> L1b7
            r2 = 2
            r0.<init>(r15, r10, r2)     // Catch: java.lang.Throwable -> L1b7
            r11.post(r0)     // Catch: java.lang.Throwable -> L1b7
            goto L1ba
        L1ad:
            j.j r2 = new j.j     // Catch: java.lang.Throwable -> L1b7
            r4 = 2
            r2.<init>(r15, r10, r4)     // Catch: java.lang.Throwable -> L1b7
            r11.post(r2)     // Catch: java.lang.Throwable -> L1b7
            throw r0     // Catch: java.lang.Throwable -> L1b7
        L1b7:
            r3.recreate()
        L1ba:
            return
        L1bb:
            java.lang.Object r0 = r1.f537t
            androidx.compose.ui.platform.h0 r0 = (androidx.compose.ui.platform.h0) r0
            int[] r3 = androidx.compose.ui.platform.h0.G
            java.lang.String r3 = "this$0"
            v4.d.m(r0, r3)
            androidx.compose.ui.platform.AndroidComposeView r10 = r0.f993d
            g1.h1.a(r10)
            i1.l r3 = r10.getSemanticsOwner()
            i1.k r3 = r3.a()
            androidx.compose.ui.platform.c0 r4 = r0.B
            r0.D(r3, r4)
            java.util.Map r11 = r0.q()
            java.lang.String r3 = "newSemanticsNodes"
            v4.d.m(r11, r3)
            java.util.ArrayList r13 = new java.util.ArrayList
            java.util.ArrayList r15 = r0.E
            r13.<init>(r15)
            r15.clear()
            java.util.Set r3 = r11.keySet()
            java.util.Iterator r17 = r3.iterator()
        L1f3:
            boolean r3 = r17.hasNext()
            java.util.LinkedHashMap r4 = r0.A
            if (r3 == 0) goto L700
            java.lang.Object r3 = r17.next()
            java.lang.Number r3 = (java.lang.Number) r3
            int r6 = r3.intValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            java.lang.Object r3 = r4.get(r3)
            r5 = r3
            androidx.compose.ui.platform.c0 r5 = (androidx.compose.ui.platform.c0) r5
            if (r5 != 0) goto L213
            goto L1f3
        L213:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            java.lang.Object r3 = r11.get(r3)
            androidx.compose.ui.platform.d2 r3 = (androidx.compose.ui.platform.d2) r3
            if (r3 == 0) goto L223
            i1.k r3 = r3.f952a
            r4 = r3
            goto L224
        L223:
            r4 = r12
        L224:
            v4.d.j(r4)
            i1.f r3 = r4.f5185f
            java.util.Iterator r18 = r3.iterator()
            r19 = 0
        L22f:
            boolean r20 = r18.hasNext()
            i1.f r7 = r5.f929b
            r12 = 2048(0x800, float:2.87E-42)
            if (r20 == 0) goto L6bb
            java.lang.Object r20 = r18.next()
            java.util.Map$Entry r20 = (java.util.Map.Entry) r20
            java.lang.Object r2 = r20.getKey()
            i1.q r8 = i1.n.f5208n
            boolean r2 = v4.d.c(r2, r8)
            if (r2 != 0) goto L257
            java.lang.Object r2 = r20.getKey()
            i1.q r14 = i1.n.f5209o
            boolean r2 = v4.d.c(r2, r14)
            if (r2 == 0) goto L26a
        L257:
            androidx.compose.ui.platform.c2 r2 = androidx.compose.ui.platform.j1.k(r6, r13)
            if (r2 == 0) goto L25f
            r14 = 0
            goto L265
        L25f:
            androidx.compose.ui.platform.c2 r2 = new androidx.compose.ui.platform.c2
            r2.<init>(r6, r15)
            r14 = 1
        L265:
            r15.add(r2)
            if (r14 != 0) goto L28b
        L26a:
            java.lang.Object r2 = r20.getValue()
            java.lang.Object r14 = r20.getKey()
            i1.q r14 = (i1.q) r14
            java.lang.Object r14 = a6.b.w(r7, r14)
            boolean r2 = v4.d.c(r2, r14)
            if (r2 == 0) goto L28b
        L27e:
            r12 = r4
            r29 = r5
            r1 = r6
            r27 = r11
            r28 = r13
            r11 = r3
        L287:
            r3 = 16
            goto L632
        L28b:
            java.lang.Object r2 = r20.getKey()
            i1.q r2 = (i1.q) r2
            i1.q r14 = i1.n.f5198d
            boolean r23 = v4.d.c(r2, r14)
            if (r23 == 0) goto L2b0
            java.lang.Object r2 = r20.getValue()
            java.lang.String r8 = "null cannot be cast to non-null type kotlin.String"
            v4.d.k(r2, r8)
            java.lang.String r2 = (java.lang.String) r2
            boolean r7 = r7.b(r14)
            if (r7 == 0) goto L27e
            r7 = 8
            r0.B(r6, r7, r2)
            goto L27e
        L2b0:
            i1.q r14 = i1.n.f5196b
            boolean r14 = v4.d.c(r2, r14)
            r23 = 64
            if (r14 == 0) goto L2bb
            goto L2c3
        L2bb:
            i1.q r14 = i1.n.f5216v
            boolean r14 = v4.d.c(r2, r14)
            if (r14 == 0) goto L2d8
        L2c3:
            int r2 = r0.x(r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r23)
            r14 = 8
            androidx.compose.ui.platform.h0.A(r0, r2, r12, r7, r14)
            int r2 = r0.x(r6)
            androidx.compose.ui.platform.h0.A(r0, r2, r12, r9, r14)
            goto L27e
        L2d8:
            r14 = 8
            i1.q r12 = i1.n.f5197c
            boolean r12 = v4.d.c(r2, r12)
            if (r12 == 0) goto L2f7
            int r2 = r0.x(r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r23)
            r8 = 2048(0x800, float:2.87E-42)
            androidx.compose.ui.platform.h0.A(r0, r2, r8, r7, r14)
            int r2 = r0.x(r6)
            androidx.compose.ui.platform.h0.A(r0, r2, r8, r9, r14)
            goto L27e
        L2f7:
            i1.q r12 = i1.n.f5215u
            boolean r14 = v4.d.c(r2, r12)
            if (r14 == 0) goto L394
            i1.f r2 = r4.g()
            i1.q r7 = i1.n.f5210p
            java.lang.Object r2 = a6.b.w(r2, r7)
            i1.c r2 = (i1.c) r2
            if (r2 != 0) goto L313
        L30d:
            r7 = 8
            r8 = 2048(0x800, float:2.87E-42)
            goto L384
        L313:
            int r2 = r2.f5149a
            r7 = 4
            boolean r2 = i1.c.a(r2, r7)
            if (r2 == 0) goto L30d
            i1.f r2 = r4.g()
            java.lang.Object r2 = a6.b.w(r2, r12)
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r2 = v4.d.c(r2, r8)
            if (r2 == 0) goto L377
            int r2 = r0.x(r6)
            android.view.accessibility.AccessibilityEvent r2 = r0.m(r2, r7)
            i1.k r7 = new i1.k
            g1.q1 r8 = r4.f5180a
            r12 = 1
            r7.<init>(r8, r12)
            i1.f r8 = r7.g()
            i1.q r12 = i1.n.f5195a
            java.lang.Object r8 = a6.b.w(r8, r12)
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto L34f
            java.lang.String r8 = q4.a.O(r8)
            goto L350
        L34f:
            r8 = 0
        L350:
            i1.f r7 = r7.g()
            i1.q r12 = i1.n.f5212r
            java.lang.Object r7 = a6.b.w(r7, r12)
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L363
            java.lang.String r7 = q4.a.O(r7)
            goto L364
        L363:
            r7 = 0
        L364:
            if (r8 == 0) goto L369
            r2.setContentDescription(r8)
        L369:
            if (r7 == 0) goto L372
            java.util.List r8 = r2.getText()
            r8.add(r7)
        L372:
            r0.y(r2)
            goto L27e
        L377:
            int r2 = r0.x(r6)
            r7 = 8
            r8 = 2048(0x800, float:2.87E-42)
        L37f:
            androidx.compose.ui.platform.h0.A(r0, r2, r8, r9, r7)
            goto L27e
        L384:
            int r2 = r0.x(r6)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r23)
            androidx.compose.ui.platform.h0.A(r0, r2, r8, r12, r7)
            int r2 = r0.x(r6)
            goto L37f
        L394:
            i1.q r12 = i1.n.f5195a
            boolean r12 = v4.d.c(r2, r12)
            if (r12 == 0) goto L3b7
            int r2 = r0.x(r6)
            r12 = 4
            java.lang.Integer r7 = java.lang.Integer.valueOf(r12)
            java.lang.Object r8 = r20.getValue()
            java.lang.String r14 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"
            v4.d.k(r8, r14)
            java.util.List r8 = (java.util.List) r8
            r14 = 2048(0x800, float:2.87E-42)
            r0.z(r2, r14, r7, r8)
            goto L27e
        L3b7:
            r12 = 4
            i1.q r14 = i1.n.f5213s
            boolean r16 = v4.d.c(r2, r14)
            java.lang.String r23 = ""
            r24 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r16 == 0) goto L512
            i1.q r2 = i1.e.f5159g
            boolean r2 = r3.b(r2)
            if (r2 == 0) goto L4f4
            java.lang.Object r2 = a6.b.w(r7, r14)
            k1.c r2 = (k1.c) r2
            if (r2 == 0) goto L3d8
            goto L3da
        L3d8:
            r2 = r23
        L3da:
            java.lang.Object r7 = a6.b.w(r3, r14)
            k1.c r7 = (k1.c) r7
            if (r7 == 0) goto L3e3
            goto L3e5
        L3e3:
            r7 = r23
        L3e5:
            java.lang.CharSequence r8 = androidx.compose.ui.platform.h0.I(r7)
            int r14 = r2.length()
            int r12 = r7.length()
            r26 = r3
            if (r14 <= r12) goto L3f7
            r3 = r12
            goto L3f8
        L3f7:
            r3 = r14
        L3f8:
            r27 = r11
            r11 = 0
        L3fb:
            r28 = r13
            if (r11 >= r3) goto L411
            char r13 = r2.charAt(r11)
            char r1 = r7.charAt(r11)
            if (r13 == r1) goto L40a
            goto L411
        L40a:
            int r11 = r11 + 1
            r1 = r30
            r13 = r28
            goto L3fb
        L411:
            r1 = 0
        L412:
            int r13 = r3 - r11
            if (r1 >= r13) goto L42f
            int r13 = r14 + (-1)
            int r13 = r13 - r1
            char r13 = r2.charAt(r13)
            int r20 = r12 + (-1)
            r23 = r3
            int r3 = r20 - r1
            char r3 = r7.charAt(r3)
            if (r13 == r3) goto L42a
            goto L42f
        L42a:
            int r1 = r1 + 1
            r3 = r23
            goto L412
        L42f:
            int r14 = r14 - r1
            int r14 = r14 - r11
            int r1 = r12 - r1
            int r1 = r1 - r11
            i1.k r3 = r5.f928a
            i1.f r7 = r3.f5185f
            i1.q r13 = i1.e.f5159g
            boolean r7 = r7.b(r13)
            if (r7 == 0) goto L45b
            i1.f r7 = r3.g()
            r29 = r5
            i1.q r5 = i1.n.f5217w
            boolean r7 = r7.b(r5)
            if (r7 != 0) goto L45d
            i1.f r7 = r4.g()
            boolean r5 = r7.b(r5)
            if (r5 == 0) goto L45d
            r20 = 1
            goto L45f
        L45b:
            r29 = r5
        L45d:
            r20 = 0
        L45f:
            i1.f r5 = r3.f5185f
            boolean r5 = r5.b(r13)
            if (r5 == 0) goto L47f
            i1.f r3 = r3.g()
            i1.q r5 = i1.n.f5217w
            boolean r3 = r3.b(r5)
            if (r3 == 0) goto L47f
            i1.f r3 = r4.g()
            boolean r3 = r3.b(r5)
            if (r3 != 0) goto L47f
            r13 = 1
            goto L480
        L47f:
            r13 = 0
        L480:
            if (r20 != 0) goto L484
            if (r13 == 0) goto L487
        L484:
            r7 = 16
            goto L4ad
        L487:
            int r3 = r0.x(r6)
            r7 = 16
            android.view.accessibility.AccessibilityEvent r3 = r0.m(r3, r7)
            r3.setFromIndex(r11)
            r3.setRemovedCount(r14)
            r3.setAddedCount(r1)
            r3.setBeforeText(r2)
            java.util.List r1 = r3.getText()
            r1.add(r8)
            r12 = r4
            r14 = r6
            r11 = r26
            r1 = 32
            r2 = 16
            goto L4ca
        L4ad:
            int r1 = r0.x(r6)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r12)
            r11 = r26
            r3 = r0
            r12 = r4
            r4 = r1
            r1 = r29
            r5 = r9
            r14 = r6
            r6 = r9
            r1 = 32
            r21 = 16
            r7 = r2
            r2 = 16
            android.view.accessibility.AccessibilityEvent r3 = r3.n(r4, r5, r6, r7, r8)
        L4ca:
            java.lang.String r4 = "android.widget.EditText"
            r3.setClassName(r4)
            r0.y(r3)
            if (r20 != 0) goto L4da
            if (r13 == 0) goto L4d7
            goto L4da
        L4d7:
            r1 = r14
            goto L287
        L4da:
            i1.q r4 = i1.n.f5214t
            java.lang.Object r4 = r11.d(r4)
            k1.y r4 = (k1.y) r4
            long r4 = r4.f5891a
            long r6 = r4 >> r1
            int r7 = (int) r6
            r3.setFromIndex(r7)
            long r4 = r4 & r24
            int r5 = (int) r4
            r3.setToIndex(r5)
            r0.y(r3)
            goto L4d7
        L4f4:
            r12 = r4
            r29 = r5
            r14 = r6
            r27 = r11
            r28 = r13
            r1 = 32
            r2 = 16
            r11 = r3
            int r3 = r0.x(r14)
            r13 = 2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r13)
            r5 = 8
            r6 = 2048(0x800, float:2.87E-42)
            androidx.compose.ui.platform.h0.A(r0, r3, r6, r4, r5)
            goto L4d7
        L512:
            r12 = r4
            r29 = r5
            r5 = r6
            r27 = r11
            r28 = r13
            r1 = 32
            r6 = 16
            r13 = 2
            r11 = r3
            i1.q r3 = i1.n.f5214t
            boolean r4 = v4.d.c(r2, r3)
            int r13 = r12.f5186g
            if (r4 == 0) goto L575
            java.lang.Object r2 = a6.b.w(r11, r14)
            k1.c r2 = (k1.c) r2
            if (r2 == 0) goto L539
            java.lang.String r2 = r2.f5765s
            if (r2 != 0) goto L537
            goto L539
        L537:
            r23 = r2
        L539:
            java.lang.Object r2 = r11.d(r3)
            k1.y r2 = (k1.y) r2
            int r4 = r0.x(r5)
            long r2 = r2.f5891a
            long r7 = r2 >> r1
            int r8 = (int) r7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            long r2 = r2 & r24
            int r3 = (int) r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            int r3 = r23.length()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            java.lang.CharSequence r14 = androidx.compose.ui.platform.h0.I(r23)
            r3 = r0
            r1 = r5
            r5 = r7
            r7 = 16
            r6 = r2
            r2 = 16
            r7 = r8
            r8 = r14
            android.view.accessibility.AccessibilityEvent r3 = r3.n(r4, r5, r6, r7, r8)
            r0.y(r3)
            r0.C(r13)
            goto L287
        L575:
            r1 = r5
            r3 = 16
            boolean r4 = v4.d.c(r2, r8)
            if (r4 == 0) goto L57f
            goto L587
        L57f:
            i1.q r4 = i1.n.f5209o
            boolean r4 = v4.d.c(r2, r4)
            if (r4 == 0) goto L5c1
        L587:
            g1.i0 r2 = r12.f5182c
            r0.t(r2)
            androidx.compose.ui.platform.c2 r2 = androidx.compose.ui.platform.j1.k(r1, r15)
            v4.d.j(r2)
            java.lang.Object r4 = a6.b.w(r11, r8)
            i1.d r4 = (i1.d) r4
            r2.f939w = r4
            i1.q r4 = i1.n.f5209o
            java.lang.Object r4 = a6.b.w(r11, r4)
            i1.d r4 = (i1.d) r4
            r2.f940x = r4
            java.util.List r4 = r2.f936t
            boolean r4 = r4.contains(r2)
            if (r4 != 0) goto L5af
            goto L632
        L5af:
            androidx.compose.ui.platform.AndroidComposeView r4 = r0.f993d
            g1.l1 r4 = r4.getSnapshotObserver()
            androidx.compose.ui.platform.g0 r5 = new androidx.compose.ui.platform.g0
            r5.<init>(r0, r2)
            p.d0 r6 = r0.F
            r4.a(r2, r6, r5)
            goto L632
        L5c1:
            i1.q r4 = i1.n.f5205k
            boolean r4 = v4.d.c(r2, r4)
            if (r4 == 0) goto L5f4
            java.lang.Object r2 = r20.getValue()
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Boolean"
            v4.d.k(r2, r4)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L5e8
            int r2 = r0.x(r13)
            r4 = 8
            android.view.accessibility.AccessibilityEvent r2 = r0.m(r2, r4)
            r0.y(r2)
            goto L5ea
        L5e8:
            r4 = 8
        L5ea:
            int r2 = r0.x(r13)
            r5 = 2048(0x800, float:2.87E-42)
            androidx.compose.ui.platform.h0.A(r0, r2, r5, r9, r4)
            goto L632
        L5f4:
            i1.q r4 = i1.e.f5167o
            boolean r2 = v4.d.c(r2, r4)
            if (r2 == 0) goto L66f
            java.lang.Object r2 = r11.d(r4)
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = a6.b.w(r7, r4)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L656
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            r5.<init>()
            int r6 = r2.size()
            if (r6 > 0) goto L64c
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            int r6 = r4.size()
            if (r6 > 0) goto L642
            boolean r4 = r5.containsAll(r2)
            if (r4 == 0) goto L630
            boolean r2 = r2.containsAll(r5)
            if (r2 != 0) goto L62d
            goto L630
        L62d:
            r19 = 0
            goto L632
        L630:
            r19 = 1
        L632:
            r6 = r1
            r3 = r11
            r4 = r12
            r11 = r27
            r13 = r28
            r5 = r29
            r2 = 0
            r12 = 0
            r14 = 1
        L63e:
            r1 = r30
            goto L22f
        L642:
            r5 = 0
            java.lang.Object r0 = r4.get(r5)
            a2.a.v(r0)
            r0 = 0
            throw r0
        L64c:
            r0 = 0
            r5 = 0
            java.lang.Object r1 = r2.get(r5)
            a2.a.v(r1)
            throw r0
        L656:
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            r4 = 1
            r2 = r2 ^ r4
            if (r2 == 0) goto L632
        L660:
            r6 = r1
            r3 = r11
            r4 = r12
            r11 = r27
            r13 = r28
            r5 = r29
            r2 = 0
            r12 = 0
            r14 = 1
            r19 = 1
            goto L63e
        L66f:
            java.lang.Object r2 = r20.getValue()
            boolean r2 = r2 instanceof i1.a
            if (r2 == 0) goto L6b9
            java.lang.Object r2 = r20.getValue()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"
            v4.d.k(r2, r4)
            i1.a r2 = (i1.a) r2
            java.lang.Object r4 = r20.getKey()
            i1.q r4 = (i1.q) r4
            java.lang.Object r4 = a6.b.w(r7, r4)
            if (r2 != r4) goto L692
        L68e:
            r2 = 1
            r22 = 1
            goto L6b5
        L692:
            boolean r5 = r4 instanceof i1.a
            if (r5 != 0) goto L69a
        L696:
            r2 = 1
            r22 = 0
            goto L6b5
        L69a:
            i1.a r4 = (i1.a) r4
            java.lang.String r5 = r4.f5143a
            java.lang.String r6 = r2.f5143a
            boolean r5 = v4.d.c(r6, r5)
            if (r5 != 0) goto L6a7
            goto L696
        L6a7:
            y6.a r4 = r4.f5144b
            y6.a r2 = r2.f5144b
            if (r2 != 0) goto L6b0
            if (r4 == 0) goto L6b0
            goto L696
        L6b0:
            if (r2 == 0) goto L68e
            if (r4 != 0) goto L68e
            goto L696
        L6b5:
            r19 = r22 ^ 1
            goto L632
        L6b9:
            r2 = 1
            goto L660
        L6bb:
            r12 = r4
            r1 = r6
            r27 = r11
            r28 = r13
            r2 = 1
            if (r19 != 0) goto L6e8
            java.util.Iterator r3 = r7.iterator()
        L6c8:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L6e5
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            i1.f r5 = r12.g()
            java.lang.Object r4 = r4.getKey()
            i1.q r4 = (i1.q) r4
            boolean r4 = r5.b(r4)
            if (r4 != 0) goto L6c8
            goto L6ea
        L6e5:
            r5 = 8
            goto L6f5
        L6e8:
            if (r19 == 0) goto L6e5
        L6ea:
            int r1 = r0.x(r1)
            r3 = 2048(0x800, float:2.87E-42)
            r5 = 8
            androidx.compose.ui.platform.h0.A(r0, r1, r3, r9, r5)
        L6f5:
            r1 = r30
            r11 = r27
            r13 = r28
            r2 = 0
            r12 = 0
            r14 = 1
            goto L1f3
        L700:
            r3 = 16
            o.c r1 = new o.c
            r1.<init>()
            o.c r2 = r0.f1011v
            java.util.Iterator r5 = r2.iterator()
        L70d:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L760
            java.lang.Object r6 = r5.next()
            java.lang.Integer r6 = (java.lang.Integer) r6
            java.util.Map r7 = r0.q()
            java.lang.Object r7 = r7.get(r6)
            androidx.compose.ui.platform.d2 r7 = (androidx.compose.ui.platform.d2) r7
            if (r7 == 0) goto L728
            i1.k r7 = r7.f952a
            goto L729
        L728:
            r7 = 0
        L729:
            if (r7 == 0) goto L737
            i1.f r7 = r7.g()
            i1.q r8 = i1.n.f5198d
            boolean r7 = r7.b(r8)
            if (r7 != 0) goto L70d
        L737:
            r1.add(r6)
            java.lang.String r7 = "id"
            v4.d.l(r6, r7)
            int r7 = r6.intValue()
            java.lang.Object r6 = r4.get(r6)
            androidx.compose.ui.platform.c0 r6 = (androidx.compose.ui.platform.c0) r6
            if (r6 == 0) goto L75a
            i1.f r6 = r6.f929b
            if (r6 == 0) goto L75a
            i1.q r8 = i1.n.f5198d
            java.lang.Object r6 = a6.b.w(r6, r8)
            java.lang.String r6 = (java.lang.String) r6
        L757:
            r8 = 32
            goto L75c
        L75a:
            r6 = 0
            goto L757
        L75c:
            r0.B(r7, r8, r6)
            goto L70d
        L760:
            int r5 = r1.f6773u
            r6 = 0
        L763:
            if (r6 >= r5) goto L76f
            java.lang.Object[] r7 = r1.f6772t
            r7 = r7[r6]
            r2.remove(r7)
            int r6 = r6 + 1
            goto L763
        L76f:
            r4.clear()
            java.util.Map r1 = r0.q()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L77e:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L7de
            java.lang.Object r5 = r1.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getValue()
            androidx.compose.ui.platform.d2 r6 = (androidx.compose.ui.platform.d2) r6
            i1.k r6 = r6.f952a
            i1.f r6 = r6.g()
            i1.q r7 = i1.n.f5198d
            boolean r6 = r6.b(r7)
            if (r6 == 0) goto L7c5
            java.lang.Object r6 = r5.getKey()
            boolean r6 = r2.add(r6)
            if (r6 == 0) goto L7c5
            java.lang.Object r6 = r5.getKey()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.Object r8 = r5.getValue()
            androidx.compose.ui.platform.d2 r8 = (androidx.compose.ui.platform.d2) r8
            i1.k r8 = r8.f952a
            i1.f r8 = r8.f5185f
            java.lang.Object r7 = r8.d(r7)
            java.lang.String r7 = (java.lang.String) r7
            r0.B(r6, r3, r7)
        L7c5:
            java.lang.Object r6 = r5.getKey()
            androidx.compose.ui.platform.c0 r7 = new androidx.compose.ui.platform.c0
            java.lang.Object r5 = r5.getValue()
            androidx.compose.ui.platform.d2 r5 = (androidx.compose.ui.platform.d2) r5
            i1.k r5 = r5.f952a
            java.util.Map r8 = r0.q()
            r7.<init>(r5, r8)
            r4.put(r6, r7)
            goto L77e
        L7de:
            androidx.compose.ui.platform.c0 r1 = new androidx.compose.ui.platform.c0
            i1.l r2 = r10.getSemanticsOwner()
            i1.k r2 = r2.a()
            java.util.Map r3 = r0.q()
            r1.<init>(r2, r3)
            r0.B = r1
            r1 = 0
            r0.C = r1
            return
        L7f5:
            java.lang.Object r0 = r1.f537t
            i7.a r0 = (i7.a) r0
            java.lang.String r2 = "$tmp0"
            v4.d.m(r0, r2)
            r0.invoke()
            return
        L802:
            java.lang.Object r0 = r1.f537t
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.ui.platform.AndroidComposeView) r0
            java.lang.Class r2 = androidx.compose.ui.platform.AndroidComposeView.H0
            java.lang.String r2 = "this$0"
            v4.d.m(r0, r2)
            r2 = 0
            r0.C0 = r2
            android.view.MotionEvent r2 = r0.f886w0
            v4.d.j(r2)
            int r3 = r2.getActionMasked()
            r4 = 10
            if (r3 != r4) goto L821
            r0.E(r2)
            return
        L821:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "The ACTION_HOVER_EXIT event was not cleared."
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L82d:
            java.lang.Object r0 = r1.f537t
            a0.s r0 = (a0.s) r0
            a0.s.a(r0)
            return
        L835:
            java.lang.Object r0 = r1.f537t
            androidx.appcompat.widget.Toolbar r0 = (androidx.appcompat.widget.Toolbar) r0
            r0.o()
            return
        L83d:
            java.lang.Object r0 = r1.f537t
            androidx.activity.o r0 = (androidx.activity.o) r0
            androidx.activity.o.a(r0)
            return
        L845:
            java.lang.Object r0 = r1.f537t
            androidx.activity.l r0 = (androidx.activity.l) r0
            java.lang.Runnable r2 = r0.f553t
            if (r2 == 0) goto L853
            r2.run()
            r2 = 0
            r0.f553t = r2
        L853:
            return
        L854:
            java.lang.Object r0 = r1.f537t
            androidx.activity.m r0 = (androidx.activity.m) r0
            r0.invalidateMenu()
            return
    }
}
