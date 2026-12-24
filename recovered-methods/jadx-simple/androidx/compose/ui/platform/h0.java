package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.Layout;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.nezukosamp.game.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends r2.c {
    public static final int[] G = null;
    public final LinkedHashMap A;
    public c0 B;
    public boolean C;
    public final androidx.activity.b D;
    public final ArrayList E;
    public final p.d0 F;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AndroidComposeView f993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AccessibilityManager f995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v f996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f999j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.recyclerview.widget.p0 f1000k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1001l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o.l f1002m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final o.l f1003n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1004o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Integer f1005p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final o.c f1006q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final u7.c f1007r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1008s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b0 f1009t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Map f1010u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final o.c f1011v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final HashMap f1012w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final HashMap f1013x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f1014y;
    public final String z;

    static {
        G = new int[]{R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.platform.v] */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.ui.platform.w] */
    public h0(AndroidComposeView r8) {
        v4.d.m(r8, "view");
        this.f993d = r8;
        this.f994e = Integer.MIN_VALUE;
        Object r9 = r8.getContext().getSystemService("accessibility");
        v4.d.k(r9, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager r10 = (AccessibilityManager) r9;
        this.f995f = r10;
        this.f996g = new v(this);
        this.f997h = new w(this);
        this.f998i = r10.getEnabledAccessibilityServiceList(-1);
        this.f999j = new Handler(Looper.getMainLooper());
        int r11 = 3;
        this.f1000k = new androidx.recyclerview.widget.p0(r11, new a0(this));
        this.f1001l = Integer.MIN_VALUE;
        this.f1002m = new o.l();
        this.f1003n = new o.l();
        this.f1004o = -1;
        this.f1006q = new o.c();
        this.f1007r = s7.z.b(-1, null, 6);
        this.f1008s = true;
        z6.r r12 = z6.r.f11104s;
        this.f1010u = r12;
        this.f1011v = new o.c();
        this.f1012w = new HashMap();
        this.f1013x = new HashMap();
        this.f1014y = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.z = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.A = new LinkedHashMap();
        this.B = new c0(r8.getSemanticsOwner().a(), r12);
        r8.addOnAttachStateChangeListener(new i.f(2, this));
        this.D = new androidx.activity.b(8, this);
        this.E = new ArrayList();
        this.F = new p.d0(16, this);
    }

    public static /* synthetic */ void A(h0 r8, int r9, int r10, Integer r11, int r12) {
        if ((r12 & 4) == 0) goto L5;
        r11 = null;
    L5:
        r8.z(r9, r10, r11, null);
    }

    public static final void H(ArrayList r8, LinkedHashMap r9, h0 r10, boolean r11, i1.k r12) {
        r8.add(r12);
        i1.f r13 = r12.g();
        i1.q r14 = i1.n.f5206l;
        boolean r15 = v4.d.c((Boolean) a6.b.w(r13, r14), Boolean.FALSE);
        int r16 = 0;
        boolean r17 = r12.f5181b;
        if (r15 == false) goto L6;
    L12:
        List r18 = r12.f(!r17, false);
        int r19 = r18.size();
    L13:
        if (r16 >= r19) goto L18;
        H(r8, r9, r10, r11, (i1.k) r18.get(r16));
        r16 = r16 + 1;
        goto L13
    L18:
        return;
    L6:
        if (v4.d.c((Boolean) a6.b.w(r12.g(), r14), Boolean.TRUE) == false) goto L8;
    L15:
        r9.put(Integer.valueOf(r12.f5186g), r10.G(z6.o.T0(r12.f(!r17, false)), r11));
        return;
    L8:
        if (r12.g().b(i1.n.f5200f) == true) goto L15;
        if (r12.g().b(i1.e.f5156d) == false) goto L12;
        goto L12
    }

    public static CharSequence I(CharSequence r8) {
        if (r8 != null) goto L4;
        return r8;
    L4:
        if (r8.length() == 0) goto L17;
        int r9 = 100000;
        if (r8.length() > 100000) goto L10;
        return r8;
    L10:
        if (Character.isHighSurrogate(r8.charAt(99999)) == true) goto L12;
    L14:
        CharSequence r10 = r8.subSequence(0, r9);
        v4.d.k(r10, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return r10;
    L12:
        if (Character.isLowSurrogate(r8.charAt(100000)) == false) goto L14;
        r9 = 99999;
        goto L14
    L17:
        return r8;
    }

    public static String r(i1.k r8) {
        if (r8 != null) goto L5;
        return null;
    L5:
        i1.q r9 = i1.n.f5195a;
        i1.f r10 = r8.f5185f;
        if (r10.b(r9) == false) goto L10;
        return q4.a.O((List) r10.d(r9));
    L10:
        if (r10.b(i1.e.f5159g) == false) goto L15;
        k1.c r11 = (k1.c) a6.b.w(r10, i1.n.f5213s);
        if (r11 != null) goto L14;
        return null;
    L14:
        return r11.f5765s;
    L15:
        List r12 = (List) a6.b.w(r10, i1.n.f5212r);
        if (r12 == null) goto L22;
        k1.c r13 = (k1.c) z6.o.F0(r12);
        if (r13 != null) goto L20;
        return null;
    L20:
        return r13.f5765s;
    L22:
        return null;
    }

    public static final boolean u(i1.d r8, float r9) {
        i7.a r10 = r8.f5150a;
        if (r9 >= 0.0f) goto L7;
        if (((Number) r10.invoke()).floatValue() <= 0.0f) goto L7;
    L10:
        return true;
    L7:
        if (r9 > 0.0f) goto L9;
    L11:
        return false;
    L9:
        if (((Number) r10.invoke()).floatValue() >= ((Number) r8.f5151b.invoke()).floatValue()) goto L11;
        goto L10
    }

    public static final boolean v(i1.d r8) {
        i7.a r9 = r8.f5150a;
        float r10 = ((Number) r9.invoke()).floatValue();
        boolean r11 = r8.f5152c;
        if (r10 <= 0.0f) goto L6;
        if (r11 == true) goto L6;
    L8:
        return true;
    L6:
        if (((Number) r9.invoke()).floatValue() >= ((Number) r8.f5151b.invoke()).floatValue()) goto L9;
        if (r11 == true) goto L8;
    L9:
        return false;
    }

    public static final boolean w(i1.d r8) {
        i7.a r9 = r8.f5150a;
        float r10 = ((Number) r9.invoke()).floatValue();
        float r11 = ((Number) r8.f5151b.invoke()).floatValue();
        boolean r12 = r8.f5152c;
        if (r10 >= r11) goto L6;
        if (r12 == true) goto L6;
    L8:
        return true;
    L6:
        if (((Number) r9.invoke()).floatValue() <= 0.0f) goto L9;
        if (r12 == true) goto L8;
    L9:
        return false;
    }

    public final void B(int r8, int r9, String r10) {
        AccessibilityEvent r11 = m(x(r8), 32);
        r11.setContentChangeTypes(r9);
        if (r10 == null) goto L5;
        r11.getText().add(r10);
    L5:
        y(r11);
    }

    public final void C(int r8) {
        b0 r9 = this.f1009t;
        if (r9 == null) goto L10;
        i1.k r10 = r9.f918a;
        if (r8 == r10.f5186g) goto L8;
        return;
    L8:
        if ((SystemClock.uptimeMillis() - r9.f923f) > 1000) goto L10;
        AccessibilityEvent r11 = m(x(r10.f5186g), 131072);
        r11.setFromIndex(r9.f921d);
        r11.setToIndex(r9.f922e);
        r11.setAction(r9.f919b);
        r11.setMovementGranularity(r9.f920c);
        r11.getText().add(r(r10));
        y(r11);
    L10:
        this.f1009t = null;
    }

    public final void D(i1.k r11, c0 r12) {
        LinkedHashSet r8 = new LinkedHashSet();
        int r9 = 0;
        List r10 = r11.f(false, true);
        int r13 = r10.size();
        int r14 = 0;
    L3:
        g1.i0 r15 = r11.f5182c;
        if (r14 >= r13) goto L13;
        i1.k r16 = (i1.k) r10.get(r14);
        if (q().containsKey(Integer.valueOf(r16.f5186g)) == false) goto L12;
        LinkedHashSet r17 = r12.f930c;
        int r18 = r16.f5186g;
        if (r17.contains(Integer.valueOf(r18)) == false) goto L9;
        r8.add(Integer.valueOf(r18));
        goto L12
    L9:
        t(r15);
        return;
    L12:
        r14 = r14 + 1;
        goto L3
    L13:
        Iterator r19 = r12.f930c.iterator();
    L15:
        if (r19.hasNext() == false) goto L20;
        if (r8.contains(Integer.valueOf(((Number) r19.next()).intValue())) == true) goto L15;
        t(r15);
        return;
    L20:
        List r110 = r11.f(false, true);
        int r111 = r110.size();
    L21:
        if (r9 >= r111) goto L26;
        i1.k r20 = (i1.k) r110.get(r9);
        if (q().containsKey(Integer.valueOf(r20.f5186g)) == false) goto L25;
        Object r21 = this.A.get(Integer.valueOf(r20.f5186g));
        v4.d.j(r21);
        D(r20, (c0) r21);
    L25:
        r9 = r9 + 1;
        goto L21
    }

    public final void E(g1.i0 r8, o.c r9) {
        if (r8.u() == true) goto L6;
        return;
    L6:
        if (this.f993d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(r8) == false) goto L8;
        return;
    L8:
        g1.q1 r10 = s4.h.J(r8);
        if (r10 != null) goto L17;
        g1.i0 r11 = j1.l(r8, t.G);
        if (r11 == null) goto L13;
        r10 = s4.h.J(r11);
    L14:
        if (r10 != null) goto L17;
        return;
    L13:
        r10 = null;
    L17:
        if (g1.h.i(r10).f5173t == true) goto L23;
        g1.i0 r12 = j1.l(r8, t.F);
        if (r12 == null) goto L23;
        g1.q1 r13 = s4.h.J(r12);
        if (r13 == null) goto L23;
        r10 = r13;
    L23:
        int r14 = g1.h.q(r10).f4515t;
        if (r9.add(Integer.valueOf(r14)) == true) goto L26;
        return;
    L26:
        A(this, x(r14), 2048, 1, 8);
    }

    public final boolean F(i1.k r11, int r12, int r13, boolean r14) {
        i1.q r8 = i1.e.f5158f;
        i1.f r9 = r11.f5185f;
        boolean r10 = false;
        if (r9.b(r8) == true) goto L5;
    L10:
        if (r12 == r13) goto L12;
    L14:
        String r15 = r(r11);
        if (r15 != null) goto L17;
        return false;
    L17:
        if (r12 < 0) goto L22;
        if (r12 != r13) goto L22;
        if (r13 > r15.length()) goto L22;
    L23:
        this.f1004o = r12;
        if (r15.length() <= 0) goto L26;
        r10 = true;
    L26:
        int r16 = r11.f5186g;
        int r17 = x(r16);
        Integer r18 = null;
        if (r10 == false) goto L29;
        Integer r19 = Integer.valueOf(this.f1004o);
    L30:
        if (r10 == false) goto L32;
        Integer r20 = Integer.valueOf(this.f1004o);
    L33:
        if (r10 == false) goto L35;
        r18 = Integer.valueOf(r15.length());
    L35:
        y(n(r17, r19, r20, r18, r15));
        C(r16);
        return true;
    L32:
        r20 = null;
        goto L33
    L29:
        r19 = null;
    L22:
        r12 = -1;
        goto L23
    L12:
        if (r13 != this.f1004o) goto L14;
        return false;
    L5:
        if (j1.d(r11) == false) goto L10;
        i7.f r110 = (i7.f) ((i1.a) r9.d(r8)).f5144b;
        if (r110 != null) goto L9;
        return false;
    L9:
        return ((Boolean) r110.invoke(Integer.valueOf(r12), Integer.valueOf(r13), Boolean.valueOf(r14))).booleanValue();
    }

    public final ArrayList G(ArrayList r20, boolean r21) {
        LinkedHashMap r8 = new LinkedHashMap();
        ArrayList r9 = new ArrayList();
        int r10 = r20.size();
        int r11 = 0;
    L3:
        if (r11 >= r10) goto L5;
        H(r9, r8, this, r21, (i1.k) r20.get(r11));
        r11 = r11 + 1;
        goto L3
    L5:
        ArrayList r12 = new ArrayList();
        int r13 = v4.d.K(r9);
        if (r13 < 0) goto L29;
        int r14 = 0;
    L8:
        i1.k r15 = (i1.k) r9.get(r14);
        if (r14 == 0) goto L25;
        r0.d r16 = r15.e();
        r0.d r17 = r15.e();
        int r18 = v4.d.K(r12);
        if (r18 < 0) goto L25;
        int r19 = 0;
    L13:
        r0.d r110 = (r0.d) ((y6.e) r12.get(r19)).f10885s;
        float r111 = r110.f7790b;
        float r22 = r110.f7792d;
        if (r111 < r22) goto L17;
        ArrayList r112 = r9;
    L23:
        if (r19 == r18) goto L26;
        r19 = r19 + 1;
        r9 = r112;
        r16 = r16;
    L26:
        r12.add(new y6.e(r15.e(), v4.d.V(new i1.k[]{r15})));
    L27:
        if (r14 == r13) goto L29;
        r14 = r14 + 1;
        r9 = r112;
        goto L8
    L17:
        float r23 = r16.f7790b;
        r112 = r9;
        float r24 = r17.f7792d;
        if (r23 >= r24) goto L23;
        if (Math.max(Float.valueOf(r111).floatValue(), Float.valueOf(r23).floatValue()) >= Math.min(Float.valueOf(r22).floatValue(), Float.valueOf(r24).floatValue())) goto L23;
        r12.set(r19, new y6.e(new r0.d(Math.max(r110.f7789a, 0.0f), Math.max(r110.f7790b, r23), Math.min(r110.f7791c, Float.POSITIVE_INFINITY), Math.min(r22, r24)), ((y6.e) r12.get(r19)).f10886t));
        ((List) ((y6.e) r12.get(r19)).f10886t).add(r15);
    L25:
        r112 = r9;
    L29:
        z6.l.z0(r12, c6.c(new i7.c[]{t.H, t.I}));
        ArrayList r25 = new ArrayList();
        int r26 = r12.size();
        int r27 = 0;
    L30:
        if (r27 >= r26) goto L42;
        y6.e r28 = (y6.e) r12.get(r27);
        List r29 = (List) r28.f10886t;
        b7.a r113 = c6.c(new i7.c[]{t.B, t.C, t.D, t.E});
        if (r21 == false) goto L34;
        r113 = c6.c(new i7.c[]{t.f1093x, t.f1094y, t.z, t.A});
    L34:
        int r114 = 0;
        z6.l.z0(r29, new f0(r114, new e0(r113, r114, g1.i0.f4510f0)));
        List r30 = (List) r28.f10886t;
        int r31 = r30.size();
        int r32 = 0;
    L35:
        if (r32 >= r31) goto L41;
        i1.k r115 = (i1.k) r30.get(r32);
        List r116 = (List) r8.get(Integer.valueOf(r115.f5186g));
        if (r116 == null) goto L39;
        List r117 = r116;
    L40:
        r25.addAll(r117);
        r32 = r32 + 1;
        goto L35
    L39:
        r117 = v4.d.V(new i1.k[]{r115});
        goto L40
    L41:
        r27 = r27 + 1;
        goto L30
    L42:
        return r25;
    }

    @Override // r2.c
    public final androidx.recyclerview.widget.p0 b(View r8) {
        v4.d.m(r8, "host");
        return this.f1000k;
    }

    public final void j(int r18, AccessibilityNodeInfo r19, String r20, Bundle r21) {
        d2 r8 = (d2) q().get(Integer.valueOf(r18));
        if (r8 == null) goto L108;
        i1.k r9 = r8.f952a;
        if (r9 == null) goto L117;
        String r10 = r(r9);
        if (v4.d.c(r20, this.f1014y) == false) goto L13;
        Integer r11 = (Integer) this.f1012w.get(Integer.valueOf(r18));
        if (r11 == null) goto L109;
    L11:
        r19.getExtras().putInt(r20, r11.intValue());
        return;
    L109:
        return;
    L13:
        if (v4.d.c(r20, this.z) == false) goto L17;
        r11 = (Integer) this.f1013x.get(Integer.valueOf(r18));
        if (r11 != null) goto L11;
        return;
    L17:
        i1.q r12 = i1.e.f5153a;
        i1.f r13 = r9.f5185f;
        if (r13.b(r12) == false) goto L94;
        if (r21 == null) goto L94;
        if (v4.d.c(r20, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY") == false) goto L94;
        int r14 = r21.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int r15 = r21.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (r15 <= 0) goto L92;
        if (r14 < 0) goto L92;
        if (r10 == null) goto L27;
        int r16 = r10.length();
    L28:
        if (r14 >= r16) goto L92;
        ArrayList r17 = new ArrayList();
        i7.c r22 = (i7.c) ((i1.a) r13.d(r12)).f5144b;
        boolean r23 = false;
        if (r22 == null) goto L33;
        Boolean r24 = (Boolean) r22.invoke(r17);
    L35:
        if (v4.d.c(r24, Boolean.TRUE) == false) goto L91;
        k1.x r25 = (k1.x) r17.get(0);
        ArrayList r26 = new ArrayList();
        int r27 = 0;
    L37:
        if (r27 >= r15) goto L90;
        int r110 = r14 + r27;
        if (r110 < r25.f5883a.f5873a.f5765s.length()) goto L41;
        r26.add(r23);
    L87:
        r27 = r27 + 1;
        r23 = false;
        goto L37
    L41:
        k1.g r111 = r25.f5884b;
        k1.i r112 = r111.f5778a;
        if (r110 < 0) goto L89;
        if (r110 >= r112.f5788a.f5765s.length()) goto L89;
        ArrayList r113 = r111.f5785h;
        k1.j r114 = (k1.j) r113.get(a6.b.q(r110, r113));
        k1.a r115 = r114.f5793a;
        int r116 = r114.f5794b;
        int r117 = v4.d.u(r110, r116, r114.f5795c) - r116;
        l1.s r118 = r115.f5757d;
        Layout r119 = r118.f6305d;
        int r120 = r119.getLineForOffset(r117);
        float r121 = r118.e(r120);
        float r28 = r118.d(r120);
        if (r119.getParagraphDirection(r120) != 1) goto L48;
        boolean r122 = true;
    L49:
        boolean r123 = r119.isRtlCharAt(r117);
        if (r122 == false) goto L54;
        if (r123 == true) goto L54;
        float r124 = r118.f(r117, false);
        float r125 = r118.f(r117 + 1, true);
    L62:
        RectF r29 = new RectF(r124, r121, r125, r28);
        float r30 = r29.left;
        float r126 = r29.top;
        float r127 = r29.right;
        float r31 = r29.bottom;
        long r128 = s7.z.f(0.0f, r114.f5798f);
        r0.d r129 = new r0.d(r0.c.c(r128) + r30, r0.c.d(r128) + r126, r0.c.c(r128) + r127, r0.c.d(r128) + r31);
        g1.c1 r32 = r9.b();
        if (r32 != null) goto L65;
    L70:
        long r33 = r0.c.f7783b;
    L71:
        r0.d r34 = r129.f(r33);
        r0.d r35 = r9.d();
        if (r34.f7791c > r35.f7789a) goto L74;
    L82:
        r0.d r36 = null;
    L83:
        if (r36 == null) goto L85;
        long r130 = s7.z.f(r36.f7789a, r36.f7790b);
        AndroidComposeView r37 = this.f993d;
        long r131 = r37.r(r130);
        long r38 = r37.r(s7.z.f(r36.f7791c, r36.f7792d));
        RectF r132 = new RectF(r0.c.c(r131), r0.c.d(r131), r0.c.c(r38), r0.c.d(r38));
    L86:
        r26.add(r132);
        goto L87
    L85:
        r132 = null;
        goto L86
    L74:
        if (r35.f7791c <= r34.f7789a) goto L82;
        if (r34.f7792d <= r35.f7790b) goto L82;
        if (r35.f7792d <= r34.f7790b) goto L82;
        r36 = r34.d(r35);
        goto L83
    L65:
        if (r32.m() == true) goto L68;
        r32 = null;
    L68:
        if (r32 == null) goto L70;
        r33 = r32.x(r0.c.f7783b);
    L54:
        if (r122 == false) goto L59;
        if (r123 == false) goto L59;
        float r133 = r118.g(r117, false);
        float r134 = r118.g(r117 + 1, true);
    L57:
        float r135 = r133;
        r124 = r134;
        r125 = r135;
    L59:
        if (r123 == false) goto L61;
        r133 = r118.f(r117, false);
        r134 = r118.f(r117 + 1, true);
        goto L57
    L61:
        r124 = r118.g(r117, false);
        r125 = r118.g(r117 + 1, true);
        goto L62
    L48:
        r122 = false;
    L89:
        throw new IllegalArgumentException(("offset(" + r110 + ") is out of bounds [0, " + r112.f5788a.f5765s.length() + ')').toString());
    L90:
        r19.getExtras().putParcelableArray(r20, (Parcelable[]) r26.toArray(new RectF[0]));
        return;
    L91:
        return;
    L33:
        r24 = null;
        goto L35
    L27:
        r16 = Integer.MAX_VALUE;
    L92:
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
        return;
    L94:
        i1.q r39 = i1.n.f5211q;
        if (r13.b(r39) == false) goto L113;
        if (r21 != null) goto L98;
        return;
    L98:
        if (v4.d.c(r20, "androidx.compose.ui.semantics.testTag") == false) goto L115;
        String r40 = (String) a6.b.w(r13, r39);
        if (r40 == null) goto L116;
        r19.getExtras().putCharSequence(r20, r40);
        return;
    L116:
        return;
    L115:
        return;
    L113:
        return;
    L117:
        return;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00b5 -> B:14:0x002f). Please report as a decompilation issue!!! */
    public final Object k(c7.e r12) {
        if ((r12 instanceof d0) == false) goto L7;
        d0 r8 = (d0) r12;
        int r9 = r8.f950x;
        if ((r9 & Integer.MIN_VALUE) == 0) goto L7;
        r8.f950x = r9 - Integer.MIN_VALUE;
    L8:
        Object r13 = r8.f948v;
        d7.a r10 = d7.a.f4017s;
        int r11 = r8.f950x;
        if (r11 == 0) goto L22;
        if (r11 == 1) goto L19;
        if (r11 != 2) goto L18;
        u7.b r14 = r8.f947u;
        o.c r15 = r8.f946t;
        h0 r16 = r8.f945s;
        c6.w(r13);     // Catch: Throwable -> L15
    L14:
        o.c r17 = r15;
        u7.b r18 = r14;
    L25:
        r8.f945s = r16;     // Catch: Throwable -> L15
        r8.f946t = r17;     // Catch: Throwable -> L15
        r8.f947u = r18;     // Catch: Throwable -> L15
        r8.f950x = 1;     // Catch: Throwable -> L15
        Object r19 = r18.b(r8);     // Catch: Throwable -> L15
        if (r19 != r10) goto L28;
        return r10;
    L28:
        u7.b r110 = r18;
        r15 = r17;
        r13 = r19;
        r14 = r110;
    L30:
        if (((Boolean) r13).booleanValue() == false) goto L43;
        r14.c();     // Catch: Throwable -> L15
        boolean r111 = r16.s();     // Catch: Throwable -> L15
        o.c r20 = r16.f1006q;
        if (r111 == false) goto L40;
        int r112 = r20.f6773u;     // Catch: Throwable -> L15
        int r21 = 0;
    L35:
        if (r21 >= r112) goto L37;
        Object r22 = r20.f6772t[r21];     // Catch: Throwable -> L15
        v4.d.j(r22);     // Catch: Throwable -> L15
        r16.E((g1.i0) r22, r15);     // Catch: Throwable -> L15
        r21 = r21 + 1;     // Catch: Throwable -> L15
        goto L35
    L37:
        r15.clear();     // Catch: Throwable -> L15
        if (r16.C == true) goto L40;
        r16.C = true;     // Catch: Throwable -> L15
        r16.f999j.post(r16.D);     // Catch: Throwable -> L15
    L40:
        r20.clear();     // Catch: Throwable -> L15
        r8.f945s = r16;     // Catch: Throwable -> L15
        r8.f946t = r15;     // Catch: Throwable -> L15
        r8.f947u = r14;     // Catch: Throwable -> L15
        r8.f950x = 2;     // Catch: Throwable -> L15
        if (s7.z.x(100, r8) != r10) goto L14;
        return r10;
    L43:
        r16.f1006q.clear();
        return y6.l.f10897a;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        r14 = r8.f947u;
        r15 = r8.f946t;
        r16 = r8.f945s;
        c6.w(r13);     // Catch: Throwable -> L15
        goto L30
    L22:
        c6.w(r13);
        r17 = new o.c();     // Catch: Throwable -> L46
        u7.c r23 = this.f1007r;     // Catch: Throwable -> L46
        r23.getClass();     // Catch: Throwable -> L46
        r18 = new u7.b(r23);     // Catch: Throwable -> L46
        r16 = this;
    L46:
        th = th;
        r16 = this;
    L48:
        r16.f1006q.clear();
        throw th;
    L15:
        th = th;
    L7:
        r8 = new d0(this, r12);
        goto L8
    }

    public final boolean l(boolean r10, int r11, long r12) {
        Collection r8 = q().values();
        v4.d.m(r8, "currentSemanticsNodes");
        if (r0.c.a(r12, r0.c.f7785d) == false) goto L5;
        return false;
    L5:
        if (Float.isNaN(r0.c.c(r12)) == true) goto L48;
        if (Float.isNaN(r0.c.d(r12)) == true) goto L48;
        if (r10 != true) goto L11;
        i1.q r13 = i1.n.f5209o;
    L13:
        Collection r9 = r8;
        if (r9.isEmpty() == true) goto L70;
        Iterator r14 = r9.iterator();
    L18:
        if (r14.hasNext() == false) goto L71;
        d2 r15 = (d2) r14.next();
        Rect r16 = r15.f953b;
        v4.d.m(r16, "<this>");
        float r17 = r16.left;
        float r18 = r16.top;
        float r19 = r16.right;
        float r20 = r16.bottom;
        if (r0.c.c(r12) < r17) goto L18;
        if (r0.c.c(r12) >= r19) goto L18;
        if (r0.c.d(r12) < r18) goto L18;
        if (r0.c.d(r12) >= r20) goto L18;
        i1.d r21 = (i1.d) a6.b.w(r15.f952a.g(), r13);
        if (r21 == null) goto L18;
        boolean r22 = r21.f5152c;
        if (r22 == false) goto L33;
        int r23 = -r11;
    L34:
        i7.a r24 = r21.f5150a;
        if (r11 != 0) goto L38;
        if (r22 == false) goto L38;
    L40:
        if (((Number) r24.invoke()).floatValue() <= 0.0f) goto L18;
    L44:
        return true;
    L38:
        if (r23 < 0) goto L40;
        if (((Number) r24.invoke()).floatValue() >= ((Number) r21.f5151b.invoke()).floatValue()) goto L18;
    L33:
        r23 = r11;
        goto L34
    L71:
        return false;
    L70:
        return false;
    L11:
        if (r10 == true) goto L46;
        r13 = i1.n.f5208n;
        goto L13
    L46:
        throw new androidx.fragment.app.q();
    L48:
        throw new IllegalStateException("Offset argument contained a NaN value.".toString());
    }

    public final AccessibilityEvent m(int r8, int r9) {
        AccessibilityEvent r10 = AccessibilityEvent.obtain(r9);
        v4.d.l(r10, "obtain(eventType)");
        r10.setEnabled(true);
        r10.setClassName("android.view.View");
        AndroidComposeView r11 = this.f993d;
        r10.setPackageName(r11.getContext().getPackageName());
        r10.setSource(r11, r8);
        d2 r12 = (d2) q().get(Integer.valueOf(r8));
        if (r12 == null) goto L5;
        r10.setPassword(r12.f952a.g().b(i1.n.f5217w));
    L5:
        return r10;
    }

    public final AccessibilityEvent n(int r8, Integer r9, Integer r10, Integer r11, CharSequence r12) {
        AccessibilityEvent r13 = m(r8, 8192);
        if (r9 == null) goto L5;
        r13.setFromIndex(r9.intValue());
    L5:
        if (r10 == null) goto L7;
        r13.setToIndex(r10.intValue());
    L7:
        if (r11 == null) goto L9;
        r13.setItemCount(r11.intValue());
    L9:
        if (r12 == null) goto L11;
        r13.getText().add(r12);
    L11:
        return r13;
    }

    public final int o(i1.k r8) {
        i1.q r9 = i1.n.f5195a;
        i1.f r10 = r8.f5185f;
        if (r10.b(r9) == true) goto L9;
        i1.q r11 = i1.n.f5214t;
        if (r10.b(r11) == false) goto L9;
        return (int) (4294967295L & ((k1.y) r10.d(r11)).f5891a);
    L9:
        return this.f1004o;
    }

    public final int p(i1.k r8) {
        i1.q r9 = i1.n.f5195a;
        i1.f r10 = r8.f5185f;
        if (r10.b(r9) == true) goto L9;
        i1.q r11 = i1.n.f5214t;
        if (r10.b(r11) == false) goto L9;
        return (int) (((k1.y) r10.d(r11)).f5891a >> 32);
    L9:
        return this.f1004o;
    }

    public final Map q() {
        if (this.f1008s == false) goto L20;
        this.f1008s = false;
        i1.l r8 = this.f993d.getSemanticsOwner();
        v4.d.m(r8, "<this>");
        i1.k r9 = r8.a();
        LinkedHashMap r10 = new LinkedHashMap();
        g1.i0 r11 = r9.f5182c;
        if (r11.K == true) goto L7;
    L10:
        this.f1010u = r10;
        HashMap r12 = this.f1012w;
        r12.clear();
        HashMap r13 = this.f1013x;
        r13.clear();
        d2 r14 = (d2) q().get(-1);
        if (r14 == null) goto L13;
        i1.k r15 = r14.f952a;
    L14:
        v4.d.j(r15);
        int r16 = 1;
        ArrayList r17 = G(z6.o.T0(r15.f(!r15.f5181b, false)), j1.e(r15));
        int r18 = v4.d.K(r17);
        if (1 > r18) goto L20;
    L16:
        int r19 = ((i1.k) r17.get(r16 - 1)).f5186g;
        int r20 = ((i1.k) r17.get(r16)).f5186g;
        r12.put(Integer.valueOf(r19), Integer.valueOf(r20));
        r13.put(Integer.valueOf(r20), Integer.valueOf(r19));
        if (r16 == r18) goto L20;
        r16 = r16 + 1;
        goto L16
    L13:
        r15 = null;
        goto L14
    L7:
        if (r11.u() == false) goto L10;
        Region r21 = new Region();
        r0.d r22 = r9.d();
        r21.set(new Rect(i8.d.X(r22.f7789a), i8.d.X(r22.f7790b), i8.d.X(r22.f7791c), i8.d.X(r22.f7792d)));
        j1.o(r21, r9, r10, r9);
    L20:
        return this.f1010u;
    }

    public final boolean s() {
        if (this.f995f.isEnabled() == false) goto L7;
        List r8 = this.f998i;
        v4.d.l(r8, "enabledServices");
        if ((!r8.isEmpty()) == false) goto L7;
        return true;
    L7:
        return false;
    }

    public final void t(g1.i0 r8) {
        if (add(r8) == false) goto L6;
        y6.l r9 = y6.l.f10897a;
        k(r9);
        return;
    }

    public final int x(int r8) {
        if (r8 != this.f993d.getSemanticsOwner().a().f5186g) goto L6;
        return -1;
    L6:
        return r8;
    }

    public final boolean y(AccessibilityEvent r8) {
        if (s() == true) goto L6;
        return false;
    L6:
        View r9 = this.f993d;
        return r9.getParent().requestSendAccessibilityEvent(r9, r8);
    }

    public final boolean z(int r8, int r9, Integer r10, List r11) {
        if (r8 != Integer.MIN_VALUE) goto L5;
        return false;
    L5:
        if (s() == false) goto L16;
        AccessibilityEvent r12 = m(r8, r9);
        if (r10 == null) goto L10;
        r12.setContentChangeTypes(r10.intValue());
    L10:
        if (r11 == null) goto L13;
        r12.setContentDescription(q4.a.O(r11));
    L13:
        return y(r12);
    L16:
        return false;
    }
}
