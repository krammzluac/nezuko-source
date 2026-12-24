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
    public static final int[] G = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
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

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.platform.v] */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.ui.platform.w] */
    public h0(AndroidComposeView androidComposeView) {
        v4.d.m(androidComposeView, "view");
        this.f993d = androidComposeView;
        this.f994e = Integer.MIN_VALUE;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        v4.d.k(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f995f = accessibilityManager;
        this.f996g = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: androidx.compose.ui.platform.v
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z) {
                h0 h0Var = this.f1128a;
                v4.d.m(h0Var, "this$0");
                h0Var.f998i = z ? h0Var.f995f.getEnabledAccessibilityServiceList(-1) : z6.q.f11103s;
            }
        };
        this.f997h = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: androidx.compose.ui.platform.w
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                h0 h0Var = this.f1132a;
                v4.d.m(h0Var, "this$0");
                h0Var.f998i = h0Var.f995f.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.f998i = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f999j = new Handler(Looper.getMainLooper());
        this.f1000k = new androidx.recyclerview.widget.p0(3, new a0(this));
        this.f1001l = Integer.MIN_VALUE;
        this.f1002m = new o.l();
        this.f1003n = new o.l();
        this.f1004o = -1;
        this.f1006q = new o.c();
        this.f1007r = s7.z.b(-1, null, 6);
        this.f1008s = true;
        z6.r rVar = z6.r.f11104s;
        this.f1010u = rVar;
        this.f1011v = new o.c();
        this.f1012w = new HashMap();
        this.f1013x = new HashMap();
        this.f1014y = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.z = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.A = new LinkedHashMap();
        this.B = new c0(androidComposeView.getSemanticsOwner().a(), rVar);
        androidComposeView.addOnAttachStateChangeListener(new i.f(2, this));
        this.D = new androidx.activity.b(8, this);
        this.E = new ArrayList();
        this.F = new p.d0(16, this);
    }

    public static /* synthetic */ void A(h0 h0Var, int i9, int i10, Integer num, int i11) {
        if ((i11 & 4) != 0) {
            num = null;
        }
        h0Var.z(i9, i10, num, null);
    }

    public static final void H(ArrayList arrayList, LinkedHashMap linkedHashMap, h0 h0Var, boolean z, i1.k kVar) {
        arrayList.add(kVar);
        i1.f fVarG = kVar.g();
        i1.q qVar = i1.n.f5206l;
        boolean zC = v4.d.c((Boolean) a6.b.w(fVarG, qVar), Boolean.FALSE);
        boolean z8 = kVar.f5181b;
        if (!zC && (v4.d.c((Boolean) a6.b.w(kVar.g(), qVar), Boolean.TRUE) || kVar.g().b(i1.n.f5200f) || kVar.g().b(i1.e.f5156d))) {
            linkedHashMap.put(Integer.valueOf(kVar.f5186g), h0Var.G(z6.o.T0(kVar.f(!z8, false)), z));
            return;
        }
        List listF = kVar.f(!z8, false);
        int size = listF.size();
        for (int i9 = 0; i9 < size; i9++) {
            H(arrayList, linkedHashMap, h0Var, z, (i1.k) listF.get(i9));
        }
    }

    public static CharSequence I(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return charSequence;
        }
        int i9 = 100000;
        if (charSequence.length() <= 100000) {
            return charSequence;
        }
        if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
            i9 = 99999;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(0, i9);
        v4.d.k(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return charSequenceSubSequence;
    }

    public static String r(i1.k kVar) {
        k1.c cVar;
        if (kVar == null) {
            return null;
        }
        i1.q qVar = i1.n.f5195a;
        i1.f fVar = kVar.f5185f;
        if (fVar.b(qVar)) {
            return q4.a.O((List) fVar.d(qVar));
        }
        if (fVar.b(i1.e.f5159g)) {
            k1.c cVar2 = (k1.c) a6.b.w(fVar, i1.n.f5213s);
            if (cVar2 != null) {
                return cVar2.f5765s;
            }
            return null;
        }
        List list = (List) a6.b.w(fVar, i1.n.f5212r);
        if (list == null || (cVar = (k1.c) z6.o.F0(list)) == null) {
            return null;
        }
        return cVar.f5765s;
    }

    public static final boolean u(i1.d dVar, float f9) {
        i7.a aVar = dVar.f5150a;
        return (f9 < 0.0f && ((Number) aVar.invoke()).floatValue() > 0.0f) || (f9 > 0.0f && ((Number) aVar.invoke()).floatValue() < ((Number) dVar.f5151b.invoke()).floatValue());
    }

    public static final boolean v(i1.d dVar) {
        i7.a aVar = dVar.f5150a;
        float fFloatValue = ((Number) aVar.invoke()).floatValue();
        boolean z = dVar.f5152c;
        return (fFloatValue > 0.0f && !z) || (((Number) aVar.invoke()).floatValue() < ((Number) dVar.f5151b.invoke()).floatValue() && z);
    }

    public static final boolean w(i1.d dVar) {
        i7.a aVar = dVar.f5150a;
        float fFloatValue = ((Number) aVar.invoke()).floatValue();
        float fFloatValue2 = ((Number) dVar.f5151b.invoke()).floatValue();
        boolean z = dVar.f5152c;
        return (fFloatValue < fFloatValue2 && !z) || (((Number) aVar.invoke()).floatValue() > 0.0f && z);
    }

    public final void B(int i9, int i10, String str) {
        AccessibilityEvent accessibilityEventM = m(x(i9), 32);
        accessibilityEventM.setContentChangeTypes(i10);
        if (str != null) {
            accessibilityEventM.getText().add(str);
        }
        y(accessibilityEventM);
    }

    public final void C(int i9) {
        b0 b0Var = this.f1009t;
        if (b0Var != null) {
            i1.k kVar = b0Var.f918a;
            if (i9 != kVar.f5186g) {
                return;
            }
            if (SystemClock.uptimeMillis() - b0Var.f923f <= 1000) {
                AccessibilityEvent accessibilityEventM = m(x(kVar.f5186g), 131072);
                accessibilityEventM.setFromIndex(b0Var.f921d);
                accessibilityEventM.setToIndex(b0Var.f922e);
                accessibilityEventM.setAction(b0Var.f919b);
                accessibilityEventM.setMovementGranularity(b0Var.f920c);
                accessibilityEventM.getText().add(r(kVar));
                y(accessibilityEventM);
            }
        }
        this.f1009t = null;
    }

    public final void D(i1.k kVar, c0 c0Var) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List listF = kVar.f(false, true);
        int size = listF.size();
        int i9 = 0;
        while (true) {
            g1.i0 i0Var = kVar.f5182c;
            if (i9 >= size) {
                Iterator it = c0Var.f930c.iterator();
                while (it.hasNext()) {
                    if (!linkedHashSet.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                        t(i0Var);
                        return;
                    }
                }
                List listF2 = kVar.f(false, true);
                int size2 = listF2.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    i1.k kVar2 = (i1.k) listF2.get(i10);
                    if (q().containsKey(Integer.valueOf(kVar2.f5186g))) {
                        Object obj = this.A.get(Integer.valueOf(kVar2.f5186g));
                        v4.d.j(obj);
                        D(kVar2, (c0) obj);
                    }
                }
                return;
            }
            i1.k kVar3 = (i1.k) listF.get(i9);
            if (q().containsKey(Integer.valueOf(kVar3.f5186g))) {
                LinkedHashSet linkedHashSet2 = c0Var.f930c;
                int i11 = kVar3.f5186g;
                if (!linkedHashSet2.contains(Integer.valueOf(i11))) {
                    t(i0Var);
                    return;
                }
                linkedHashSet.add(Integer.valueOf(i11));
            }
            i9++;
        }
    }

    public final void E(g1.i0 i0Var, o.c cVar) {
        g1.i0 i0VarL;
        g1.q1 q1VarJ;
        if (i0Var.u() && !this.f993d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(i0Var)) {
            g1.q1 q1VarJ2 = s4.h.J(i0Var);
            if (q1VarJ2 == null) {
                g1.i0 i0VarL2 = j1.l(i0Var, t.G);
                q1VarJ2 = i0VarL2 != null ? s4.h.J(i0VarL2) : null;
                if (q1VarJ2 == null) {
                    return;
                }
            }
            if (!g1.h.i(q1VarJ2).f5173t && (i0VarL = j1.l(i0Var, t.F)) != null && (q1VarJ = s4.h.J(i0VarL)) != null) {
                q1VarJ2 = q1VarJ;
            }
            int i9 = g1.h.q(q1VarJ2).f4515t;
            if (cVar.add(Integer.valueOf(i9))) {
                A(this, x(i9), 2048, 1, 8);
            }
        }
    }

    public final boolean F(i1.k kVar, int i9, int i10, boolean z) {
        String strR;
        i1.q qVar = i1.e.f5158f;
        i1.f fVar = kVar.f5185f;
        if (fVar.b(qVar) && j1.d(kVar)) {
            i7.f fVar2 = (i7.f) ((i1.a) fVar.d(qVar)).f5144b;
            if (fVar2 != null) {
                return ((Boolean) fVar2.invoke(Integer.valueOf(i9), Integer.valueOf(i10), Boolean.valueOf(z))).booleanValue();
            }
            return false;
        }
        if ((i9 == i10 && i10 == this.f1004o) || (strR = r(kVar)) == null) {
            return false;
        }
        if (i9 < 0 || i9 != i10 || i10 > strR.length()) {
            i9 = -1;
        }
        this.f1004o = i9;
        boolean z8 = strR.length() > 0;
        int i11 = kVar.f5186g;
        y(n(x(i11), z8 ? Integer.valueOf(this.f1004o) : null, z8 ? Integer.valueOf(this.f1004o) : null, z8 ? Integer.valueOf(strR.length()) : null, strR));
        C(i11);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00d7 A[LOOP:2: B:13:0x0048->B:24:0x00d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e3 A[SYNTHETIC] */
    public final ArrayList G(ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            H(arrayList3, linkedHashMap, this, z, (i1.k) arrayList.get(i9));
        }
        ArrayList arrayList4 = new ArrayList();
        int iK = v4.d.K(arrayList3);
        if (iK >= 0) {
            int i10 = 0;
            while (true) {
                i1.k kVar = (i1.k) arrayList3.get(i10);
                if (i10 == 0) {
                    arrayList2 = arrayList3;
                    arrayList4.add(new y6.e(kVar.e(), v4.d.V(kVar)));
                    break;
                }
                r0.d dVarE = kVar.e();
                r0.d dVarE2 = kVar.e();
                int iK2 = v4.d.K(arrayList4);
                if (iK2 >= 0) {
                    int i11 = 0;
                    while (true) {
                        r0.d dVar = (r0.d) ((y6.e) arrayList4.get(i11)).f10885s;
                        float f9 = dVar.f7790b;
                        float f10 = dVar.f7792d;
                        if (f9 >= f10) {
                            arrayList2 = arrayList3;
                        } else {
                            float f11 = dVarE.f7790b;
                            arrayList2 = arrayList3;
                            float f12 = dVarE2.f7792d;
                            if (f11 < f12) {
                                if (Math.max(Float.valueOf(f9).floatValue(), Float.valueOf(f11).floatValue()) < Math.min(Float.valueOf(f10).floatValue(), Float.valueOf(f12).floatValue())) {
                                    arrayList4.set(i11, new y6.e(new r0.d(Math.max(dVar.f7789a, 0.0f), Math.max(dVar.f7790b, f11), Math.min(dVar.f7791c, Float.POSITIVE_INFINITY), Math.min(f10, f12)), ((y6.e) arrayList4.get(i11)).f10886t));
                                    ((List) ((y6.e) arrayList4.get(i11)).f10886t).add(kVar);
                                    break;
                                }
                            }
                            if (i11 != iK2) {
                                i11++;
                                arrayList3 = arrayList2;
                                dVarE = dVarE;
                            }
                        }
                        if (i11 != iK2) {
                            i11++;
                            arrayList3 = arrayList2;
                            dVarE = dVarE;
                        }
                    }
                } else {
                    arrayList2 = arrayList3;
                }
                arrayList4.add(new y6.e(kVar.e(), v4.d.V(kVar)));
                break;
                if (i10 == iK) {
                    break;
                }
                i10++;
                arrayList3 = arrayList2;
            }
        }
        z6.l.z0(arrayList4, c6.c(t.H, t.I));
        ArrayList arrayList5 = new ArrayList();
        int size2 = arrayList4.size();
        for (int i12 = 0; i12 < size2; i12++) {
            y6.e eVar = (y6.e) arrayList4.get(i12);
            List list = (List) eVar.f10886t;
            b7.a aVarC = c6.c(t.B, t.C, t.D, t.E);
            if (z) {
                aVarC = c6.c(t.f1093x, t.f1094y, t.z, t.A);
            }
            int i13 = 0;
            z6.l.z0(list, new f0(i13, new e0(aVarC, i13, g1.i0.f4510f0)));
            List list2 = (List) eVar.f10886t;
            int size3 = list2.size();
            for (int i14 = 0; i14 < size3; i14++) {
                i1.k kVar2 = (i1.k) list2.get(i14);
                List list3 = (List) linkedHashMap.get(Integer.valueOf(kVar2.f5186g));
                arrayList5.addAll(list3 != null ? list3 : v4.d.V(kVar2));
            }
        }
        return arrayList5;
    }

    @Override // r2.c
    public final androidx.recyclerview.widget.p0 b(View view) {
        v4.d.m(view, "host");
        return this.f1000k;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0199  */
    public final void j(int i9, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        i1.k kVar;
        String str2;
        float fG;
        float fG2;
        float f9;
        float f10;
        long jX;
        RectF rectF;
        Integer num;
        d2 d2Var = (d2) q().get(Integer.valueOf(i9));
        if (d2Var == null || (kVar = d2Var.f952a) == null) {
            return;
        }
        String strR = r(kVar);
        if (v4.d.c(str, this.f1014y)) {
            num = (Integer) this.f1012w.get(Integer.valueOf(i9));
            if (num == null) {
                return;
            }
        } else {
            if (!v4.d.c(str, this.z)) {
                i1.q qVar = i1.e.f5153a;
                i1.f fVar = kVar.f5185f;
                if (!fVar.b(qVar) || bundle == null || !v4.d.c(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
                    i1.q qVar2 = i1.n.f5211q;
                    if (!fVar.b(qVar2) || bundle == null || !v4.d.c(str, "androidx.compose.ui.semantics.testTag") || (str2 = (String) a6.b.w(fVar, qVar2)) == null) {
                        return;
                    }
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                int i10 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
                int i11 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
                if (i11 > 0 && i10 >= 0) {
                    if (i10 < (strR != null ? strR.length() : Integer.MAX_VALUE)) {
                        ArrayList arrayList = new ArrayList();
                        i7.c cVar = (i7.c) ((i1.a) fVar.d(qVar)).f5144b;
                        boolean z = false;
                        if (v4.d.c(cVar != null ? (Boolean) cVar.invoke(arrayList) : null, Boolean.TRUE)) {
                            k1.x xVar = (k1.x) arrayList.get(0);
                            ArrayList arrayList2 = new ArrayList();
                            int i12 = 0;
                            while (i12 < i11) {
                                int i13 = i10 + i12;
                                if (i13 >= xVar.f5883a.f5873a.f5765s.length()) {
                                    arrayList2.add(z);
                                } else {
                                    k1.g gVar = xVar.f5884b;
                                    k1.i iVar = gVar.f5778a;
                                    if (i13 < 0 || i13 >= iVar.f5788a.f5765s.length()) {
                                        throw new IllegalArgumentException(("offset(" + i13 + ") is out of bounds [0, " + iVar.f5788a.f5765s.length() + ')').toString());
                                    }
                                    ArrayList arrayList3 = gVar.f5785h;
                                    k1.j jVar = (k1.j) arrayList3.get(a6.b.q(i13, arrayList3));
                                    k1.a aVar = jVar.f5793a;
                                    int i14 = jVar.f5794b;
                                    int iU = v4.d.u(i13, i14, jVar.f5795c) - i14;
                                    l1.s sVar = aVar.f5757d;
                                    Layout layout = sVar.f6305d;
                                    int lineForOffset = layout.getLineForOffset(iU);
                                    float fE = sVar.e(lineForOffset);
                                    float fD = sVar.d(lineForOffset);
                                    boolean z8 = layout.getParagraphDirection(lineForOffset) == 1;
                                    boolean zIsRtlCharAt = layout.isRtlCharAt(iU);
                                    if (!z8 || zIsRtlCharAt) {
                                        if (z8 && zIsRtlCharAt) {
                                            f9 = sVar.g(iU, false);
                                            f10 = sVar.g(iU + 1, true);
                                        } else if (zIsRtlCharAt) {
                                            f9 = sVar.f(iU, false);
                                            f10 = sVar.f(iU + 1, true);
                                        } else {
                                            fG = sVar.g(iU, false);
                                            fG2 = sVar.g(iU + 1, true);
                                        }
                                        float f11 = f9;
                                        fG = f10;
                                        fG2 = f11;
                                    } else {
                                        fG = sVar.f(iU, false);
                                        fG2 = sVar.f(iU + 1, true);
                                    }
                                    RectF rectF2 = new RectF(fG, fE, fG2, fD);
                                    float f12 = rectF2.left;
                                    float f13 = rectF2.top;
                                    float f14 = rectF2.right;
                                    float f15 = rectF2.bottom;
                                    long jF = s7.z.f(0.0f, jVar.f5798f);
                                    r0.d dVar = new r0.d(r0.c.c(jF) + f12, r0.c.d(jF) + f13, r0.c.c(jF) + f14, r0.c.d(jF) + f15);
                                    g1.c1 c1VarB = kVar.b();
                                    if (c1VarB == null) {
                                        jX = r0.c.f7783b;
                                    } else {
                                        if (!c1VarB.m()) {
                                            c1VarB = null;
                                        }
                                        if (c1VarB != null) {
                                            jX = c1VarB.x(r0.c.f7783b);
                                        } else {
                                            jX = r0.c.f7783b;
                                        }
                                    }
                                    r0.d dVarF = dVar.f(jX);
                                    r0.d dVarD = kVar.d();
                                    r0.d dVarD2 = (dVarF.f7791c <= dVarD.f7789a || dVarD.f7791c <= dVarF.f7789a || dVarF.f7792d <= dVarD.f7790b || dVarD.f7792d <= dVarF.f7790b) ? null : dVarF.d(dVarD);
                                    if (dVarD2 != null) {
                                        long jF2 = s7.z.f(dVarD2.f7789a, dVarD2.f7790b);
                                        AndroidComposeView androidComposeView = this.f993d;
                                        long jR = androidComposeView.r(jF2);
                                        long jR2 = androidComposeView.r(s7.z.f(dVarD2.f7791c, dVarD2.f7792d));
                                        rectF = new RectF(r0.c.c(jR), r0.c.d(jR), r0.c.c(jR2), r0.c.d(jR2));
                                    } else {
                                        rectF = null;
                                    }
                                    arrayList2.add(rectF);
                                }
                                i12++;
                                z = false;
                            }
                            accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new RectF[0]));
                            return;
                        }
                        return;
                    }
                }
                Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
                return;
            }
            num = (Integer) this.f1013x.get(Integer.valueOf(i9));
            if (num == null) {
                return;
            }
        }
        accessibilityNodeInfo.getExtras().putInt(str, num.intValue());
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #1 {all -> 0x0032, blocks: (B:13:0x002c, B:25:0x005a, B:29:0x006d, B:31:0x0075, B:34:0x0080, B:36:0x0085, B:37:0x0094, B:39:0x009b, B:40:0x00a4, B:20:0x0043), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0080 A[Catch: all -> 0x0032, TRY_ENTER, TryCatch #1 {all -> 0x0032, blocks: (B:13:0x002c, B:25:0x005a, B:29:0x006d, B:31:0x0075, B:34:0x0080, B:36:0x0085, B:37:0x0094, B:39:0x009b, B:40:0x00a4, B:20:0x0043), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0085 A[Catch: all -> 0x0032, LOOP:0: B:35:0x0083->B:36:0x0085, LOOP_END, TryCatch #1 {all -> 0x0032, blocks: (B:13:0x002c, B:25:0x005a, B:29:0x006d, B:31:0x0075, B:34:0x0080, B:36:0x0085, B:37:0x0094, B:39:0x009b, B:40:0x00a4, B:20:0x0043), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009b A[Catch: all -> 0x0032, TryCatch #1 {all -> 0x0032, blocks: (B:13:0x002c, B:25:0x005a, B:29:0x006d, B:31:0x0075, B:34:0x0080, B:36:0x0085, B:37:0x0094, B:39:0x009b, B:40:0x00a4, B:20:0x0043), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00b5 -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(c7.e r12) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.h0.k(c7.e):java.lang.Object");
    }

    public final boolean l(boolean z, int i9, long j5) {
        i1.q qVar;
        i1.d dVar;
        Collection collectionValues = q().values();
        v4.d.m(collectionValues, "currentSemanticsNodes");
        if (r0.c.a(j5, r0.c.f7785d)) {
            return false;
        }
        if (Float.isNaN(r0.c.c(j5)) || Float.isNaN(r0.c.d(j5))) {
            throw new IllegalStateException("Offset argument contained a NaN value.".toString());
        }
        if (z) {
            qVar = i1.n.f5209o;
        } else {
            if (z) {
                throw new androidx.fragment.app.q();
            }
            qVar = i1.n.f5208n;
        }
        Collection<d2> collection = collectionValues;
        if (collection.isEmpty()) {
            return false;
        }
        for (d2 d2Var : collection) {
            Rect rect = d2Var.f953b;
            v4.d.m(rect, "<this>");
            float f9 = rect.left;
            float f10 = rect.top;
            float f11 = rect.right;
            float f12 = rect.bottom;
            if (r0.c.c(j5) >= f9 && r0.c.c(j5) < f11 && r0.c.d(j5) >= f10 && r0.c.d(j5) < f12 && (dVar = (i1.d) a6.b.w(d2Var.f952a.g(), qVar)) != null) {
                boolean z8 = dVar.f5152c;
                int i10 = z8 ? -i9 : i9;
                i7.a aVar = dVar.f5150a;
                if (!(i9 == 0 && z8) && i10 >= 0) {
                    if (((Number) aVar.invoke()).floatValue() < ((Number) dVar.f5151b.invoke()).floatValue()) {
                        return true;
                    }
                } else if (((Number) aVar.invoke()).floatValue() > 0.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final AccessibilityEvent m(int i9, int i10) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
        v4.d.l(accessibilityEventObtain, "obtain(eventType)");
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        AndroidComposeView androidComposeView = this.f993d;
        accessibilityEventObtain.setPackageName(androidComposeView.getContext().getPackageName());
        accessibilityEventObtain.setSource(androidComposeView, i9);
        d2 d2Var = (d2) q().get(Integer.valueOf(i9));
        if (d2Var != null) {
            accessibilityEventObtain.setPassword(d2Var.f952a.g().b(i1.n.f5217w));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent n(int i9, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventM = m(i9, 8192);
        if (num != null) {
            accessibilityEventM.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventM.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventM.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventM.getText().add(charSequence);
        }
        return accessibilityEventM;
    }

    public final int o(i1.k kVar) {
        i1.q qVar = i1.n.f5195a;
        i1.f fVar = kVar.f5185f;
        if (!fVar.b(qVar)) {
            i1.q qVar2 = i1.n.f5214t;
            if (fVar.b(qVar2)) {
                return (int) (4294967295L & ((k1.y) fVar.d(qVar2)).f5891a);
            }
        }
        return this.f1004o;
    }

    public final int p(i1.k kVar) {
        i1.q qVar = i1.n.f5195a;
        i1.f fVar = kVar.f5185f;
        if (!fVar.b(qVar)) {
            i1.q qVar2 = i1.n.f5214t;
            if (fVar.b(qVar2)) {
                return (int) (((k1.y) fVar.d(qVar2)).f5891a >> 32);
            }
        }
        return this.f1004o;
    }

    public final Map q() {
        if (this.f1008s) {
            this.f1008s = false;
            i1.l semanticsOwner = this.f993d.getSemanticsOwner();
            v4.d.m(semanticsOwner, "<this>");
            i1.k kVarA = semanticsOwner.a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            g1.i0 i0Var = kVarA.f5182c;
            if (i0Var.K && i0Var.u()) {
                Region region = new Region();
                r0.d dVarD = kVarA.d();
                region.set(new Rect(i8.d.X(dVarD.f7789a), i8.d.X(dVarD.f7790b), i8.d.X(dVarD.f7791c), i8.d.X(dVarD.f7792d)));
                j1.o(region, kVarA, linkedHashMap, kVarA);
            }
            this.f1010u = linkedHashMap;
            HashMap map = this.f1012w;
            map.clear();
            HashMap map2 = this.f1013x;
            map2.clear();
            d2 d2Var = (d2) q().get(-1);
            i1.k kVar = d2Var != null ? d2Var.f952a : null;
            v4.d.j(kVar);
            int i9 = 1;
            ArrayList arrayListG = G(z6.o.T0(kVar.f(!kVar.f5181b, false)), j1.e(kVar));
            int iK = v4.d.K(arrayListG);
            if (1 <= iK) {
                while (true) {
                    int i10 = ((i1.k) arrayListG.get(i9 - 1)).f5186g;
                    int i11 = ((i1.k) arrayListG.get(i9)).f5186g;
                    map.put(Integer.valueOf(i10), Integer.valueOf(i11));
                    map2.put(Integer.valueOf(i11), Integer.valueOf(i10));
                    if (i9 == iK) {
                        break;
                    }
                    i9++;
                }
            }
        }
        return this.f1010u;
    }

    public final boolean s() {
        if (this.f995f.isEnabled()) {
            List list = this.f998i;
            v4.d.l(list, "enabledServices");
            if (!list.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final void t(g1.i0 i0Var) {
        if (this.f1006q.add(i0Var)) {
            this.f1007r.k(y6.l.f10897a);
        }
    }

    public final int x(int i9) {
        if (i9 == this.f993d.getSemanticsOwner().a().f5186g) {
            return -1;
        }
        return i9;
    }

    public final boolean y(AccessibilityEvent accessibilityEvent) {
        if (!s()) {
            return false;
        }
        View view = this.f993d;
        return view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
    }

    public final boolean z(int i9, int i10, Integer num, List list) {
        if (i9 == Integer.MIN_VALUE || !s()) {
            return false;
        }
        AccessibilityEvent accessibilityEventM = m(i9, i10);
        if (num != null) {
            accessibilityEventM.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventM.setContentDescription(q4.a.O(list));
        }
        return y(accessibilityEventM);
    }
}
