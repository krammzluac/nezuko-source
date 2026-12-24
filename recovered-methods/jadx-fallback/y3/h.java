package y3;

/* JADX INFO: loaded from: classes.dex */
public final class h extends y3.r {
    public static final java.lang.String[] Q = null;
    public int P;

    static {
            java.lang.String r0 = "android:visibility:visibility"
            java.lang.String r1 = "android:visibility:parent"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            y3.h.Q = r0
            return
    }

    public h(int r2) {
            r1 = this;
            r1.<init>()
            r0 = 3
            r1.P = r0
            r0 = r2 & (-4)
            if (r0 != 0) goto Ld
            r1.P = r2
            return
        Ld:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Only MODE_IN and MODE_OUT flags are allowed"
            r2.<init>(r0)
            throw r2
    }

    public static void I(y3.y r3) {
            android.view.View r0 = r3.f10815b
            int r0 = r0.getVisibility()
            java.util.HashMap r1 = r3.f10814a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = "android:visibility:visibility"
            r1.put(r2, r0)
            android.view.View r3 = r3.f10815b
            android.view.ViewParent r0 = r3.getParent()
            java.lang.String r2 = "android:visibility:parent"
            r1.put(r2, r0)
            r0 = 2
            int[] r0 = new int[r0]
            r3.getLocationOnScreen(r0)
            java.lang.String r3 = "android:visibility:screenLocation"
            r1.put(r3, r0)
            return
    }

    public static y3.i0 K(y3.y r8, y3.y r9) {
            y3.i0 r0 = new y3.i0
            r0.<init>()
            r1 = 0
            r0.f10772a = r1
            r0.f10773b = r1
            r2 = 0
            r3 = -1
            java.lang.String r4 = "android:visibility:parent"
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L2f
            java.util.HashMap r6 = r8.f10814a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L2f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.f10774c = r7
            java.lang.Object r6 = r6.get(r4)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f10776e = r6
            goto L33
        L2f:
            r0.f10774c = r3
            r0.f10776e = r2
        L33:
            if (r9 == 0) goto L52
            java.util.HashMap r6 = r9.f10814a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L52
            java.lang.Object r2 = r6.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.f10775d = r2
            java.lang.Object r2 = r6.get(r4)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
        L4f:
            r0.f10777f = r2
            goto L55
        L52:
            r0.f10775d = r3
            goto L4f
        L55:
            r2 = 1
            if (r8 == 0) goto L7f
            if (r9 == 0) goto L7f
            int r8 = r0.f10774c
            int r9 = r0.f10775d
            if (r8 != r9) goto L67
            android.view.ViewGroup r3 = r0.f10776e
            android.view.ViewGroup r4 = r0.f10777f
            if (r3 != r4) goto L67
            goto L8d
        L67:
            if (r8 == r9) goto L75
            if (r8 != 0) goto L70
        L6b:
            r0.f10773b = r1
        L6d:
            r0.f10772a = r2
            goto L8d
        L70:
            if (r9 != 0) goto L8d
        L72:
            r0.f10773b = r2
            goto L6d
        L75:
            android.view.ViewGroup r8 = r0.f10777f
            if (r8 != 0) goto L7a
            goto L6b
        L7a:
            android.view.ViewGroup r8 = r0.f10776e
            if (r8 != 0) goto L8d
            goto L72
        L7f:
            if (r8 != 0) goto L86
            int r8 = r0.f10775d
            if (r8 != 0) goto L86
            goto L72
        L86:
            if (r9 != 0) goto L8d
            int r8 = r0.f10774c
            if (r8 != 0) goto L8d
            goto L6b
        L8d:
            return r0
    }

    public final android.animation.ObjectAnimator J(android.view.View r3, float r4, float r5) {
            r2 = this;
            int r0 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r0 != 0) goto L6
            r3 = 0
            return r3
        L6:
            y3.c0 r0 = y3.a0.f10744a
            r0.n(r3, r4)
            j.n3 r4 = y3.a0.f10745b
            r0 = 1
            float[] r0 = new float[r0]
            r1 = 0
            r0[r1] = r5
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r3, r4, r0)
            androidx.recyclerview.widget.o r5 = new androidx.recyclerview.widget.o
            r5.<init>(r3)
            r4.addListener(r5)
            y3.g r5 = new y3.g
            r5.<init>(r2, r1, r3)
            r2.a(r5)
            return r4
    }

    @Override // y3.r
    public final void e(y3.y r1) {
            r0 = this;
            I(r1)
            return
    }

    @Override // y3.r
    public final void h(y3.y r3) {
            r2 = this;
            I(r3)
            java.util.HashMap r0 = r3.f10814a
            y3.c0 r1 = y3.a0.f10744a
            android.view.View r3 = r3.f10815b
            float r3 = r1.m(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.String r1 = "android:fade:transitionAlpha"
            r0.put(r1, r3)
            return
    }

    @Override // y3.r
    public final android.animation.Animator l(android.view.ViewGroup r23, y3.y r24, y3.y r25) {
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r25
            y3.i0 r4 = K(r24, r25)
            boolean r5 = r4.f10772a
            if (r5 == 0) goto L6e
            android.view.ViewGroup r5 = r4.f10776e
            if (r5 != 0) goto L18
            android.view.ViewGroup r5 = r4.f10777f
            if (r5 == 0) goto L6e
        L18:
            boolean r5 = r4.f10773b
            java.lang.String r7 = "android:fade:transitionAlpha"
            r8 = 0
            r9 = 1065353216(0x3f800000, float:1.0)
            r10 = 0
            r11 = 1
            if (r5 == 0) goto L66
            int r1 = r0.P
            r1 = r1 & r11
            if (r1 != r11) goto L45
            if (r3 != 0) goto L2b
            goto L45
        L2b:
            android.view.View r1 = r3.f10815b
            if (r2 != 0) goto L47
            android.view.ViewParent r3 = r1.getParent()
            android.view.View r3 = (android.view.View) r3
            y3.y r4 = r0.o(r3, r10)
            y3.y r3 = r0.r(r3, r10)
            y3.i0 r3 = K(r4, r3)
            boolean r3 = r3.f10772a
            if (r3 == 0) goto L47
        L45:
            r6 = 0
            goto L63
        L47:
            if (r2 == 0) goto L58
            java.util.HashMap r2 = r2.f10814a
            java.lang.Object r2 = r2.get(r7)
            java.lang.Float r2 = (java.lang.Float) r2
            if (r2 == 0) goto L58
            float r2 = r2.floatValue()
            goto L59
        L58:
            r2 = 0
        L59:
            int r3 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r3 != 0) goto L5e
            goto L5f
        L5e:
            r8 = r2
        L5f:
            android.animation.ObjectAnimator r6 = r0.J(r1, r8, r9)
        L63:
            r4 = r0
            goto L2ea
        L66:
            int r4 = r4.f10775d
            int r5 = r0.P
            r12 = 2
            r5 = r5 & r12
            if (r5 == r12) goto L71
        L6e:
            r4 = r0
            goto L2e9
        L71:
            if (r2 != 0) goto L74
            goto L6e
        L74:
            if (r3 == 0) goto L79
            android.view.View r3 = r3.f10815b
            goto L7a
        L79:
            r3 = 0
        L7a:
            android.view.View r5 = r2.f10815b
            r13 = 2131296750(0x7f0901ee, float:1.8211425E38)
            java.lang.Object r14 = r5.getTag(r13)
            android.view.View r14 = (android.view.View) r14
            if (r14 == 0) goto L92
            r0 = r2
            r19 = r4
            r18 = r7
            r2 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            r10 = 1
            goto L238
        L92:
            if (r3 == 0) goto La9
            android.view.ViewParent r14 = r3.getParent()
            if (r14 != 0) goto L9b
            goto La9
        L9b:
            r14 = 4
            if (r4 != r14) goto L9f
            goto La1
        L9f:
            if (r5 != r3) goto La5
        La1:
            r14 = r3
            r3 = 0
        La3:
            r15 = 0
            goto Lad
        La5:
            r3 = 0
            r14 = 0
            r15 = 1
            goto Lad
        La9:
            if (r3 == 0) goto La5
            r14 = 0
            goto La3
        Lad:
            if (r15 == 0) goto L22e
            android.view.ViewParent r15 = r5.getParent()
            if (r15 != 0) goto Lc0
            r0 = r2
            r19 = r4
            r18 = r7
            r6 = r14
            r2 = 1065353216(0x3f800000, float:1.0)
            r14 = r5
            goto L238
        Lc0:
            android.view.ViewParent r15 = r5.getParent()
            boolean r15 = r15 instanceof android.view.View
            if (r15 == 0) goto L22e
            android.view.ViewParent r15 = r5.getParent()
            android.view.View r15 = (android.view.View) r15
            y3.y r6 = r0.r(r15, r11)
            y3.y r13 = r0.o(r15, r11)
            y3.i0 r6 = K(r6, r13)
            boolean r6 = r6.f10772a
            if (r6 != 0) goto L217
            boolean r3 = y3.x.f10811a
            android.graphics.Matrix r3 = new android.graphics.Matrix
            r3.<init>()
            int r6 = r15.getScrollX()
            int r6 = -r6
            float r6 = (float) r6
            int r13 = r15.getScrollY()
            int r13 = -r13
            float r13 = (float) r13
            r3.setTranslate(r6, r13)
            y3.c0 r6 = y3.a0.f10744a
            r6.o(r5, r3)
            r6.p(r1, r3)
            android.graphics.RectF r6 = new android.graphics.RectF
            int r13 = r5.getWidth()
            float r13 = (float) r13
            int r15 = r5.getHeight()
            float r15 = (float) r15
            r6.<init>(r8, r8, r13, r15)
            r3.mapRect(r6)
            float r13 = r6.left
            int r13 = java.lang.Math.round(r13)
            float r15 = r6.top
            int r15 = java.lang.Math.round(r15)
            float r8 = r6.right
            int r8 = java.lang.Math.round(r8)
            float r12 = r6.bottom
            int r12 = java.lang.Math.round(r12)
            android.widget.ImageView r10 = new android.widget.ImageView
            android.content.Context r9 = r5.getContext()
            r10.<init>(r9)
            android.widget.ImageView$ScaleType r9 = android.widget.ImageView.ScaleType.CENTER_CROP
            r10.setScaleType(r9)
            boolean r9 = y3.x.f10811a
            if (r9 == 0) goto L142
            boolean r9 = r5.isAttachedToWindow()
            r9 = r9 ^ r11
            boolean r16 = r23.isAttachedToWindow()
            goto L145
        L142:
            r9 = 0
            r16 = 0
        L145:
            boolean r17 = y3.x.f10812b
            if (r17 == 0) goto L174
            if (r9 == 0) goto L174
            if (r16 != 0) goto L156
            r19 = r4
            r18 = r7
            r16 = r14
            r0 = 0
            goto L1f5
        L156:
            android.view.ViewParent r16 = r5.getParent()
            r11 = r16
            android.view.ViewGroup r11 = (android.view.ViewGroup) r11
            int r16 = r11.indexOfChild(r5)
            r18 = r11
            android.view.ViewGroupOverlay r11 = r23.getOverlay()
            r11.add(r5)
            r11 = r18
            r21 = r16
            r16 = r14
            r14 = r21
            goto L178
        L174:
            r16 = r14
            r11 = 0
            r14 = 0
        L178:
            float r18 = r6.width()
            r19 = r4
            int r4 = java.lang.Math.round(r18)
            float r18 = r6.height()
            int r0 = java.lang.Math.round(r18)
            if (r4 <= 0) goto L1e4
            if (r0 <= 0) goto L1e4
            r18 = r7
            int r7 = r4 * r0
            float r7 = (float) r7
            r20 = 1233125376(0x49800000, float:1048576.0)
            float r7 = r20 / r7
            r2 = 1065353216(0x3f800000, float:1.0)
            float r7 = java.lang.Math.min(r2, r7)
            float r4 = (float) r4
            float r4 = r4 * r7
            int r4 = java.lang.Math.round(r4)
            float r0 = (float) r0
            float r0 = r0 * r7
            int r0 = java.lang.Math.round(r0)
            float r2 = r6.left
            float r2 = -r2
            float r6 = r6.top
            float r6 = -r6
            r3.postTranslate(r2, r6)
            r3.postScale(r7, r7)
            boolean r2 = y3.x.f10813c
            if (r2 == 0) goto L1d2
            android.graphics.Picture r2 = new android.graphics.Picture
            r2.<init>()
            android.graphics.Canvas r0 = r2.beginRecording(r4, r0)
            r0.concat(r3)
            r5.draw(r0)
            r2.endRecording()
            android.graphics.Bitmap r0 = androidx.compose.ui.platform.m2.d(r2)
            goto L1e7
        L1d2:
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r4, r0, r2)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r0)
            r2.concat(r3)
            r5.draw(r2)
            goto L1e7
        L1e4:
            r18 = r7
            r0 = 0
        L1e7:
            if (r17 == 0) goto L1f5
            if (r9 == 0) goto L1f5
            android.view.ViewGroupOverlay r2 = r23.getOverlay()
            r2.remove(r5)
            r11.addView(r5, r14)
        L1f5:
            if (r0 == 0) goto L1fa
            r10.setImageBitmap(r0)
        L1fa:
            int r0 = r8 - r13
            r2 = 1073741824(0x40000000, float:2.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r2)
            int r3 = r12 - r15
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
            r10.measure(r0, r2)
            r10.layout(r13, r15, r8, r12)
            r0 = r24
            r14 = r10
        L211:
            r6 = r16
            r2 = 1065353216(0x3f800000, float:1.0)
            r10 = 0
            goto L238
        L217:
            r19 = r4
            r18 = r7
            r16 = r14
            int r0 = r15.getId()
            android.view.ViewParent r2 = r15.getParent()
            if (r2 != 0) goto L234
            r2 = -1
            if (r0 == r2) goto L234
            r1.findViewById(r0)
            goto L234
        L22e:
            r19 = r4
            r18 = r7
            r16 = r14
        L234:
            r0 = r24
            r14 = r3
            goto L211
        L238:
            java.util.HashMap r0 = r0.f10814a
            if (r14 == 0) goto L2a9
            if (r10 != 0) goto L26f
            java.lang.String r3 = "android:visibility:screenLocation"
            java.lang.Object r3 = r0.get(r3)
            int[] r3 = (int[]) r3
            r4 = 0
            r6 = r3[r4]
            r7 = 1
            r3 = r3[r7]
            r8 = 2
            int[] r8 = new int[r8]
            r1.getLocationOnScreen(r8)
            r4 = r8[r4]
            int r6 = r6 - r4
            int r4 = r14.getLeft()
            int r6 = r6 - r4
            r14.offsetLeftAndRight(r6)
            r4 = r8[r7]
            int r3 = r3 - r4
            int r4 = r14.getTop()
            int r3 = r3 - r4
            r14.offsetTopAndBottom(r3)
            android.view.ViewGroupOverlay r3 = r23.getOverlay()
            r3.add(r14)
        L26f:
            y3.c0 r3 = y3.a0.f10744a
            r3.getClass()
            r3 = r18
            java.lang.Object r0 = r0.get(r3)
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 == 0) goto L286
            float r9 = r0.floatValue()
            r0 = 0
        L283:
            r4 = r22
            goto L28a
        L286:
            r0 = 0
            r9 = 1065353216(0x3f800000, float:1.0)
            goto L283
        L28a:
            android.animation.ObjectAnimator r6 = r4.J(r14, r9, r0)
            if (r10 != 0) goto L2ea
            if (r6 != 0) goto L29a
            android.view.ViewGroupOverlay r0 = r23.getOverlay()
            r0.remove(r14)
            goto L2ea
        L29a:
            r0 = 2131296750(0x7f0901ee, float:1.8211425E38)
            r5.setTag(r0, r14)
            y3.g0 r0 = new y3.g0
            r0.<init>(r4, r1, r14, r5)
            r4.a(r0)
            goto L2ea
        L2a9:
            r4 = r22
            r3 = r18
            if (r6 == 0) goto L2e9
            int r1 = r6.getVisibility()
            y3.c0 r5 = y3.a0.f10744a
            r7 = 0
            r5.l(r6, r7)
            r5.getClass()
            java.lang.Object r0 = r0.get(r3)
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 == 0) goto L2ca
            float r9 = r0.floatValue()
            r0 = 0
            goto L2cd
        L2ca:
            r0 = 0
            r9 = 1065353216(0x3f800000, float:1.0)
        L2cd:
            android.animation.ObjectAnimator r0 = r4.J(r6, r9, r0)
            if (r0 == 0) goto L2e4
            y3.h0 r1 = new y3.h0
            r2 = r19
            r1.<init>(r6, r2)
            r0.addListener(r1)
            r0.addPauseListener(r1)
            r4.a(r1)
            goto L2e7
        L2e4:
            r5.l(r6, r1)
        L2e7:
            r6 = r0
            goto L2ea
        L2e9:
            r6 = 0
        L2ea:
            return r6
    }

    @Override // y3.r
    public final /* bridge */ /* synthetic */ java.lang.String[] q() {
            r1 = this;
            java.lang.String[] r0 = y3.h.Q
            return r0
    }

    @Override // y3.r
    public final boolean s(y3.y r5, y3.y r6) {
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L6
            if (r6 != 0) goto L6
            goto L2c
        L6:
            if (r5 == 0) goto L1b
            if (r6 == 0) goto L1b
            java.util.HashMap r1 = r6.f10814a
            java.lang.String r2 = "android:visibility:visibility"
            boolean r1 = r1.containsKey(r2)
            java.util.HashMap r3 = r5.f10814a
            boolean r2 = r3.containsKey(r2)
            if (r1 == r2) goto L1b
            goto L2c
        L1b:
            y3.i0 r5 = K(r5, r6)
            boolean r6 = r5.f10772a
            if (r6 == 0) goto L2c
            int r6 = r5.f10774c
            if (r6 == 0) goto L2b
            int r5 = r5.f10775d
            if (r5 != 0) goto L2c
        L2b:
            r0 = 1
        L2c:
            return r0
    }
}
