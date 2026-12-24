package androidx.compose.ui.platform;

import android.content.ClipDescription;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.nezukosamp.game.R;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f909a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f910b;

    public a0(h0 h0Var) {
        this.f910b = h0Var;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public void addExtraDataToAccessibilityNodeInfo(int i9, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        switch (this.f909a) {
            case 0:
                v4.d.m(accessibilityNodeInfo, "info");
                v4.d.m(str, "extraDataKey");
                ((h0) this.f910b).j(i9, accessibilityNodeInfo, str, bundle);
                break;
            default:
                super.addExtraDataToAccessibilityNodeInfo(i9, accessibilityNodeInfo, str, bundle);
                break;
        }
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i9) {
        s2.i iVar;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i10;
        boolean z;
        String string;
        int i11;
        int iU;
        g1.i0 i0VarL;
        g1.q1 q1VarJ;
        i1.f fVarI;
        ClipDescription primaryClipDescription;
        Resources resources;
        int i12;
        Resources resources2;
        int i13;
        k1.c cVar;
        String str;
        Resources resources3;
        int i14;
        androidx.lifecycle.v vVar;
        androidx.lifecycle.p lifecycle;
        int i15 = this.f909a;
        Object obj = this.f910b;
        switch (i15) {
            case 0:
                h0 h0Var = (h0) obj;
                AndroidComposeView androidComposeView = h0Var.f993d;
                r viewTreeOwners = androidComposeView.getViewTreeOwners();
                if (((viewTreeOwners == null || (vVar = viewTreeOwners.f1068a) == null || (lifecycle = vVar.getLifecycle()) == null) ? null : ((androidx.lifecycle.x) lifecycle).f1608c) != androidx.lifecycle.o.f1573s) {
                    AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                    s2.k kVar = new s2.k(accessibilityNodeInfoObtain);
                    d2 d2Var = (d2) h0Var.q().get(Integer.valueOf(i9));
                    if (d2Var != null) {
                        i1.k kVar2 = d2Var.f952a;
                        if (i9 == -1) {
                            WeakHashMap weakHashMap = r2.y0.f7923a;
                            Object objF = r2.h0.f(androidComposeView);
                            View view = objF instanceof View ? (View) objF : null;
                            kVar.f8468b = -1;
                            accessibilityNodeInfoObtain.setParent(view);
                        } else {
                            if (kVar2.h() == null) {
                                throw new IllegalStateException(a2.a.l("semanticsNode ", i9, " has null parent"));
                            }
                            i1.k kVarH = kVar2.h();
                            v4.d.j(kVarH);
                            int i16 = androidComposeView.getSemanticsOwner().a().f5186g;
                            int i17 = kVarH.f5186g;
                            int i18 = i17 != i16 ? i17 : -1;
                            kVar.f8468b = i18;
                            accessibilityNodeInfoObtain.setParent(androidComposeView, i18);
                        }
                        kVar.f8469c = i9;
                        accessibilityNodeInfoObtain.setSource(androidComposeView, i9);
                        Rect rect = d2Var.f953b;
                        long jR = androidComposeView.r(s7.z.f(rect.left, rect.top));
                        long jR2 = androidComposeView.r(s7.z.f(rect.right, rect.bottom));
                        accessibilityNodeInfoObtain.setBoundsInScreen(new Rect((int) Math.floor(r0.c.c(jR)), (int) Math.floor(r0.c.d(jR)), (int) Math.ceil(r0.c.c(jR2)), (int) Math.ceil(r0.c.d(jR2))));
                        v4.d.m(kVar2, "semanticsNode");
                        boolean z8 = kVar2.f5183d;
                        g1.i0 i0Var = kVar2.f5182c;
                        boolean z9 = !z8 && kVar2.f(false, true).isEmpty() && j1.l(i0Var, t.f1092w) == null;
                        kVar.i("android.view.View");
                        i1.q qVar = i1.n.f5210p;
                        i1.f fVar = kVar2.f5185f;
                        i1.c cVar2 = (i1.c) a6.b.w(fVar, qVar);
                        if (cVar2 != null && (kVar2.f5183d || kVar2.f(false, true).isEmpty())) {
                            int i19 = cVar2.f5149a;
                            if (i1.c.a(i19, 4)) {
                                resources3 = androidComposeView.getContext().getResources();
                                i14 = R.string.tab;
                            } else if (i1.c.a(i19, 2)) {
                                resources3 = androidComposeView.getContext().getResources();
                                i14 = R.string.switch_role;
                            } else {
                                if (i1.c.a(i19, 0)) {
                                    str = "android.widget.Button";
                                } else if (i1.c.a(i19, 1)) {
                                    str = "android.widget.CheckBox";
                                } else if (i1.c.a(i19, 3)) {
                                    str = "android.widget.RadioButton";
                                } else if (i1.c.a(i19, 5)) {
                                    str = "android.widget.ImageView";
                                } else {
                                    str = i1.c.a(i19, 6) ? "android.widget.Spinner" : null;
                                }
                                if (!i1.c.a(i19, 5) || z9 || fVar.f5173t) {
                                    kVar.i(str);
                                }
                            }
                            accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources3.getString(i14));
                        }
                        if (fVar.b(i1.e.f5159g)) {
                            kVar.i("android.widget.EditText");
                        }
                        if (kVar2.g().b(i1.n.f5212r)) {
                            kVar.i("android.widget.TextView");
                        }
                        accessibilityNodeInfoObtain.setPackageName(androidComposeView.getContext().getPackageName());
                        if (Build.VERSION.SDK_INT >= 24) {
                            accessibilityNodeInfoObtain.setImportantForAccessibility(true);
                        }
                        List listF = kVar2.f(false, true);
                        int size = listF.size();
                        int i20 = 0;
                        while (true) {
                            AccessibilityNodeInfo accessibilityNodeInfo2 = kVar.f8467a;
                            if (i20 >= size) {
                                if (h0Var.f1001l == i9) {
                                    accessibilityNodeInfo2.setAccessibilityFocused(true);
                                    iVar = s2.i.f8451g;
                                } else {
                                    accessibilityNodeInfo2.setAccessibilityFocused(false);
                                    iVar = s2.i.f8450f;
                                }
                                kVar.b(iVar);
                                p1.d fontFamilyResolver = androidComposeView.getFontFamilyResolver();
                                k1.c cVar3 = (k1.c) a6.b.w(fVar, i1.n.f5213s);
                                SpannableString spannableString = (SpannableString) h0.I(cVar3 != null ? a6.b.J(cVar3, androidComposeView.getDensity(), fontFamilyResolver) : null);
                                List list = (List) a6.b.w(fVar, i1.n.f5212r);
                                SpannableString spannableString2 = (SpannableString) h0.I((list == null || (cVar = (k1.c) z6.o.F0(list)) == null) ? null : a6.b.J(cVar, androidComposeView.getDensity(), fontFamilyResolver));
                                if (spannableString == null) {
                                    spannableString = spannableString2;
                                }
                                kVar.p(spannableString);
                                i1.q qVar2 = i1.n.f5218x;
                                if (fVar.b(qVar2)) {
                                    accessibilityNodeInfoObtain.setContentInvalid(true);
                                    accessibilityNodeInfo2.setError((CharSequence) a6.b.w(fVar, qVar2));
                                }
                                kVar.o((CharSequence) a6.b.w(fVar, i1.n.f5196b));
                                j1.a aVar = (j1.a) a6.b.w(fVar, i1.n.f5216v);
                                if (aVar != null) {
                                    accessibilityNodeInfo2.setCheckable(true);
                                    int iOrdinal = aVar.ordinal();
                                    if (iOrdinal == 0) {
                                        accessibilityNodeInfo2.setChecked(true);
                                        if (cVar2 != null && i1.c.a(cVar2.f5149a, 2) && kVar.f() == null) {
                                            resources2 = androidComposeView.getContext().getResources();
                                            i13 = R.string.on;
                                            kVar.o(resources2.getString(i13));
                                        }
                                    } else if (iOrdinal == 1) {
                                        accessibilityNodeInfo2.setChecked(false);
                                        if (cVar2 != null && i1.c.a(cVar2.f5149a, 2) && kVar.f() == null) {
                                            resources2 = androidComposeView.getContext().getResources();
                                            i13 = R.string.off;
                                            kVar.o(resources2.getString(i13));
                                        }
                                    } else if (iOrdinal == 2 && kVar.f() == null) {
                                        resources2 = androidComposeView.getContext().getResources();
                                        i13 = R.string.indeterminate;
                                        kVar.o(resources2.getString(i13));
                                    }
                                }
                                Boolean bool = (Boolean) a6.b.w(fVar, i1.n.f5215u);
                                if (bool != null) {
                                    boolean zBooleanValue = bool.booleanValue();
                                    if (cVar2 != null && i1.c.a(cVar2.f5149a, 4)) {
                                        accessibilityNodeInfoObtain.setSelected(zBooleanValue);
                                    } else {
                                        accessibilityNodeInfo2.setCheckable(true);
                                        accessibilityNodeInfo2.setChecked(zBooleanValue);
                                        if (kVar.f() == null) {
                                            if (zBooleanValue) {
                                                resources = androidComposeView.getContext().getResources();
                                                i12 = R.string.selected;
                                            } else {
                                                resources = androidComposeView.getContext().getResources();
                                                i12 = R.string.not_selected;
                                            }
                                            kVar.o(resources.getString(i12));
                                        }
                                    }
                                }
                                if (!fVar.f5173t || kVar2.f(false, true).isEmpty()) {
                                    List list2 = (List) a6.b.w(fVar, i1.n.f5195a);
                                    accessibilityNodeInfo2.setContentDescription(list2 != null ? (String) z6.o.F0(list2) : null);
                                }
                                String str2 = (String) a6.b.w(fVar, i1.n.f5211q);
                                if (str2 != null) {
                                    for (i1.k kVarH2 = kVar2; kVarH2 != null; kVarH2 = kVarH2.h()) {
                                        i1.q qVar3 = i1.o.f5219a;
                                        i1.f fVar2 = kVarH2.f5185f;
                                        if (fVar2.b(qVar3)) {
                                            if (((Boolean) fVar2.d(qVar3)).booleanValue()) {
                                                accessibilityNodeInfoObtain.setViewIdResourceName(str2);
                                            }
                                        }
                                    }
                                }
                                if (((y6.l) a6.b.w(fVar, i1.n.f5202h)) != null) {
                                    if (Build.VERSION.SDK_INT >= 28) {
                                        accessibilityNodeInfo2.setHeading(true);
                                    } else {
                                        kVar.h(2, true);
                                    }
                                }
                                accessibilityNodeInfoObtain.setPassword(kVar2.g().b(i1.n.f5217w));
                                i1.q qVar4 = i1.e.f5159g;
                                accessibilityNodeInfoObtain.setEditable(fVar.b(qVar4));
                                accessibilityNodeInfo2.setEnabled(j1.d(kVar2));
                                i1.q qVar5 = i1.n.f5205k;
                                accessibilityNodeInfo2.setFocusable(fVar.b(qVar5));
                                if (accessibilityNodeInfoObtain.isFocusable()) {
                                    accessibilityNodeInfo2.setFocused(((Boolean) fVar.d(qVar5)).booleanValue());
                                    kVar.a(accessibilityNodeInfoObtain.isFocused() ? 2 : 1);
                                }
                                g1.c1 c1VarB = kVar2.b();
                                accessibilityNodeInfo2.setVisibleToUser((c1VarB == null || !c1VarB.q0()) && !fVar.b(i1.n.f5207m));
                                a2.a.v(a6.b.w(fVar, i1.n.f5204j));
                                accessibilityNodeInfo2.setClickable(false);
                                i1.a aVar2 = (i1.a) a6.b.w(fVar, i1.e.f5154b);
                                if (aVar2 != null) {
                                    boolean zC = v4.d.c(a6.b.w(fVar, i1.n.f5215u), Boolean.TRUE);
                                    accessibilityNodeInfo2.setClickable(!zC);
                                    if (j1.d(kVar2) && !zC) {
                                        kVar.b(new s2.i(16, aVar2.f5143a));
                                    }
                                }
                                accessibilityNodeInfo2.setLongClickable(false);
                                i1.a aVar3 = (i1.a) a6.b.w(fVar, i1.e.f5155c);
                                if (aVar3 != null) {
                                    accessibilityNodeInfo2.setLongClickable(true);
                                    if (j1.d(kVar2)) {
                                        kVar.b(new s2.i(32, aVar3.f5143a));
                                    }
                                }
                                i1.a aVar4 = (i1.a) a6.b.w(fVar, i1.e.f5160h);
                                if (aVar4 != null) {
                                    kVar.b(new s2.i(16384, aVar4.f5143a));
                                }
                                if (j1.d(kVar2)) {
                                    i1.a aVar5 = (i1.a) a6.b.w(fVar, qVar4);
                                    if (aVar5 != null) {
                                        kVar.b(new s2.i(2097152, aVar5.f5143a));
                                    }
                                    i1.a aVar6 = (i1.a) a6.b.w(fVar, i1.e.f5161i);
                                    if (aVar6 != null) {
                                        kVar.b(new s2.i(65536, aVar6.f5143a));
                                    }
                                    i1.a aVar7 = (i1.a) a6.b.w(fVar, i1.e.f5162j);
                                    if (aVar7 != null && accessibilityNodeInfoObtain.isFocused() && (primaryClipDescription = androidComposeView.getClipboardManager().f1039a.getPrimaryClipDescription()) != null && primaryClipDescription.hasMimeType("text/*")) {
                                        kVar.b(new s2.i(32768, aVar7.f5143a));
                                    }
                                }
                                String strR = h0.r(kVar2);
                                if (strR != null && strR.length() != 0) {
                                    accessibilityNodeInfoObtain.setTextSelection(h0Var.p(kVar2), h0Var.o(kVar2));
                                    i1.a aVar8 = (i1.a) a6.b.w(fVar, i1.e.f5158f);
                                    kVar.b(new s2.i(131072, aVar8 != null ? aVar8.f5143a : null));
                                    kVar.a(256);
                                    kVar.a(512);
                                    accessibilityNodeInfo2.setMovementGranularities(11);
                                    List list3 = (List) a6.b.w(fVar, i1.n.f5195a);
                                    if ((list3 == null || list3.isEmpty()) && fVar.b(i1.e.f5153a) && ((!fVar.b(qVar4) || v4.d.c(a6.b.w(fVar, qVar5), Boolean.TRUE)) && ((i0VarL = j1.l(i0Var, t.J)) == null || ((q1VarJ = s4.h.J(i0VarL)) != null && (fVarI = g1.h.i(q1VarJ)) != null && v4.d.c(a6.b.w(fVarI, qVar5), Boolean.TRUE))))) {
                                        accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                                    }
                                }
                                int i21 = Build.VERSION.SDK_INT;
                                if (i21 >= 26) {
                                    ArrayList arrayList = new ArrayList();
                                    CharSequence charSequenceG = kVar.g();
                                    if (charSequenceG != null && charSequenceG.length() != 0 && fVar.b(i1.e.f5153a)) {
                                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                                    }
                                    if (fVar.b(i1.n.f5211q)) {
                                        arrayList.add("androidx.compose.ui.semantics.testTag");
                                    }
                                    if (!arrayList.isEmpty()) {
                                        k.f1024a.a(accessibilityNodeInfoObtain, arrayList);
                                    }
                                }
                                i1.b bVar = (i1.b) a6.b.w(fVar, i1.n.f5197c);
                                if (bVar != null) {
                                    i1.q qVar6 = i1.e.f5157e;
                                    kVar.i(fVar.b(qVar6) ? "android.widget.SeekBar" : "android.widget.ProgressBar");
                                    i1.b bVar2 = i1.b.f5145d;
                                    float f9 = bVar.f5146a;
                                    o7.b bVar3 = bVar.f5147b;
                                    if (bVar != bVar2) {
                                        o7.a aVar9 = (o7.a) bVar3;
                                        kVar.m(androidx.recyclerview.widget.p0.i(Float.valueOf(aVar9.f6867a).floatValue(), Float.valueOf(aVar9.f6868b).floatValue(), f9));
                                        if (kVar.f() == null) {
                                            o7.a aVar10 = (o7.a) bVar3;
                                            float fFloatValue = Float.valueOf(aVar10.f6868b).floatValue();
                                            float f10 = aVar10.f6867a;
                                            float fT = v4.d.t(fFloatValue - Float.valueOf(f10).floatValue() == 0.0f ? 0.0f : (f9 - Float.valueOf(f10).floatValue()) / (Float.valueOf(aVar10.f6868b).floatValue() - Float.valueOf(f10).floatValue()), 0.0f, 1.0f);
                                            if (fT == 0.0f) {
                                                iU = 0;
                                            } else {
                                                if (fT == 1.0f) {
                                                    iU = 100;
                                                } else {
                                                    i11 = 1;
                                                    iU = v4.d.u(i8.d.X(fT * 100), 1, 99);
                                                }
                                                Resources resources4 = androidComposeView.getContext().getResources();
                                                accessibilityNodeInfo = accessibilityNodeInfoObtain;
                                                Object[] objArr = new Object[i11];
                                                objArr[0] = Integer.valueOf(iU);
                                                string = resources4.getString(R.string.template_percent, objArr);
                                                kVar.o(string);
                                            }
                                            i11 = 1;
                                            Resources resources5 = androidComposeView.getContext().getResources();
                                            accessibilityNodeInfo = accessibilityNodeInfoObtain;
                                            Object[] objArr2 = new Object[i11];
                                            objArr2[0] = Integer.valueOf(iU);
                                            string = resources5.getString(R.string.template_percent, objArr2);
                                            kVar.o(string);
                                        } else {
                                            accessibilityNodeInfo = accessibilityNodeInfoObtain;
                                        }
                                    } else {
                                        accessibilityNodeInfo = accessibilityNodeInfoObtain;
                                        if (kVar.f() == null) {
                                            string = androidComposeView.getContext().getResources().getString(R.string.in_progress);
                                            kVar.o(string);
                                        }
                                    }
                                    if (fVar.b(qVar6) && j1.d(kVar2)) {
                                        float fFloatValue2 = Float.valueOf(((o7.a) bVar3).f6868b).floatValue();
                                        float fFloatValue3 = Float.valueOf(((o7.a) bVar3).f6867a).floatValue();
                                        if (fFloatValue2 < fFloatValue3) {
                                            fFloatValue2 = fFloatValue3;
                                        }
                                        if (f9 < fFloatValue2) {
                                            kVar.b(s2.i.f8452h);
                                        }
                                        float fFloatValue4 = Float.valueOf(((o7.a) bVar3).f6867a).floatValue();
                                        float fFloatValue5 = Float.valueOf(((o7.a) bVar3).f6868b).floatValue();
                                        if (fFloatValue4 > fFloatValue5) {
                                            fFloatValue4 = fFloatValue5;
                                        }
                                        if (f9 > fFloatValue4) {
                                            kVar.b(s2.i.f8453i);
                                        }
                                    }
                                } else {
                                    accessibilityNodeInfo = accessibilityNodeInfoObtain;
                                }
                                if (i21 >= 24) {
                                    x.a(kVar, kVar2);
                                }
                                s4.h.e0(kVar, kVar2);
                                s4.h.f0(kVar, kVar2);
                                i1.d dVar = (i1.d) a6.b.w(fVar, i1.n.f5208n);
                                i1.a aVar11 = (i1.a) a6.b.w(fVar, i1.e.f5156d);
                                if (dVar != null && aVar11 != null) {
                                    if (!s4.h.N(kVar2)) {
                                        kVar.i("android.widget.HorizontalScrollView");
                                    }
                                    if (((Number) dVar.f5151b.invoke()).floatValue() > 0.0f) {
                                        kVar.n(true);
                                    }
                                    if (j1.d(kVar2)) {
                                        if (h0.w(dVar)) {
                                            kVar.b(s2.i.f8452h);
                                            kVar.b(!j1.e(kVar2) ? s2.i.f8460p : s2.i.f8458n);
                                        }
                                        if (h0.v(dVar)) {
                                            kVar.b(s2.i.f8453i);
                                            kVar.b(!j1.e(kVar2) ? s2.i.f8458n : s2.i.f8460p);
                                        }
                                    }
                                }
                                i1.d dVar2 = (i1.d) a6.b.w(fVar, i1.n.f5209o);
                                if (dVar2 != null && aVar11 != null) {
                                    if (!s4.h.N(kVar2)) {
                                        kVar.i("android.widget.ScrollView");
                                    }
                                    if (((Number) dVar2.f5151b.invoke()).floatValue() > 0.0f) {
                                        kVar.n(true);
                                    }
                                    if (j1.d(kVar2)) {
                                        if (h0.w(dVar2)) {
                                            kVar.b(s2.i.f8452h);
                                            kVar.b(s2.i.f8459o);
                                        }
                                        if (h0.v(dVar2)) {
                                            kVar.b(s2.i.f8453i);
                                            kVar.b(s2.i.f8457m);
                                        }
                                    }
                                }
                                if (i21 >= 29) {
                                    z.a(kVar, kVar2);
                                }
                                CharSequence charSequence = (CharSequence) a6.b.w(fVar, i1.n.f5198d);
                                if (i21 >= 28) {
                                    accessibilityNodeInfo2.setPaneTitle(charSequence);
                                } else {
                                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                                }
                                if (j1.d(kVar2)) {
                                    i1.a aVar12 = (i1.a) a6.b.w(fVar, i1.e.f5163k);
                                    if (aVar12 != null) {
                                        kVar.b(new s2.i(262144, aVar12.f5143a));
                                    }
                                    i1.a aVar13 = (i1.a) a6.b.w(fVar, i1.e.f5164l);
                                    if (aVar13 != null) {
                                        kVar.b(new s2.i(524288, aVar13.f5143a));
                                    }
                                    i1.a aVar14 = (i1.a) a6.b.w(fVar, i1.e.f5165m);
                                    if (aVar14 != null) {
                                        kVar.b(new s2.i(1048576, aVar14.f5143a));
                                    }
                                    i1.q qVar7 = i1.e.f5167o;
                                    if (fVar.b(qVar7)) {
                                        List list4 = (List) fVar.d(qVar7);
                                        if (list4.size() >= 32) {
                                            throw new IllegalStateException("Can't have more than 32 custom actions for one widget");
                                        }
                                        o.l lVar = new o.l();
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        o.l lVar2 = h0Var.f1003n;
                                        if (lVar2.c(i9)) {
                                            Map map = (Map) lVar2.e(i9, null);
                                            ArrayList arrayListP = z6.k.P(h0.G);
                                            ArrayList arrayList2 = new ArrayList();
                                            if (list4.size() > 0) {
                                                a2.a.v(list4.get(0));
                                                v4.d.j(map);
                                                throw null;
                                            }
                                            if (arrayList2.size() > 0) {
                                                a2.a.v(arrayList2.get(0));
                                                ((Number) arrayListP.get(0)).intValue();
                                                throw null;
                                            }
                                        } else if (list4.size() > 0) {
                                            a2.a.v(list4.get(0));
                                            throw null;
                                        }
                                        h0Var.f1002m.g(i9, lVar);
                                        lVar2.g(i9, linkedHashMap);
                                    }
                                }
                                boolean z10 = (accessibilityNodeInfo2.getContentDescription() == null && kVar.g() == null && kVar.e() == null && kVar.f() == null && !accessibilityNodeInfo2.isCheckable()) ? false : true;
                                if (fVar.f5173t || (z9 && z10)) {
                                    i10 = 28;
                                    z = true;
                                } else {
                                    i10 = 28;
                                    z = false;
                                }
                                if (i21 >= i10) {
                                    accessibilityNodeInfo2.setScreenReaderFocusable(z);
                                } else {
                                    kVar.h(1, z);
                                }
                                HashMap map2 = h0Var.f1012w;
                                if (map2.get(Integer.valueOf(i9)) != null) {
                                    Integer num = (Integer) map2.get(Integer.valueOf(i9));
                                    if (num != null) {
                                        kVar.r(androidComposeView, num.intValue());
                                    }
                                    v4.d.l(accessibilityNodeInfo2, "info.unwrap()");
                                    h0Var.j(i9, accessibilityNodeInfo2, h0Var.f1014y, null);
                                }
                                HashMap map3 = h0Var.f1013x;
                                if (map3.get(Integer.valueOf(i9)) != null) {
                                    Integer num2 = (Integer) map3.get(Integer.valueOf(i9));
                                    if (num2 != null) {
                                        kVar.q(androidComposeView, num2.intValue());
                                    }
                                    v4.d.l(accessibilityNodeInfo2, "info.unwrap()");
                                    h0Var.j(i9, accessibilityNodeInfo2, h0Var.z, null);
                                }
                                return accessibilityNodeInfo;
                            }
                            i1.k kVar3 = (i1.k) listF.get(i20);
                            int i22 = size;
                            if (h0Var.q().containsKey(Integer.valueOf(kVar3.f5186g))) {
                                a2.a.v(androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(kVar3.f5182c));
                                accessibilityNodeInfo2.addChild(androidComposeView, kVar3.f5186g);
                            }
                            i20++;
                            size = i22;
                        }
                    }
                }
                return null;
            default:
                s2.k kVarC = ((androidx.recyclerview.widget.p0) obj).c(i9);
                if (kVarC == null) {
                    return null;
                }
                return kVarC.f8467a;
        }
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i9) {
        switch (this.f909a) {
            case 1:
                ((androidx.recyclerview.widget.p0) this.f910b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i9);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0170  */
    /* JADX WARN: Code duplicated, block: B:102:0x0177  */
    /* JADX WARN: Code duplicated, block: B:105:0x017f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0182  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:120:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:171:0x0295  */
    /* JADX WARN: Code duplicated, block: B:173:0x0299  */
    /* JADX WARN: Code duplicated, block: B:174:0x029b  */
    /* JADX WARN: Code duplicated, block: B:177:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:178:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:181:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:182:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:185:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:186:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:189:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:190:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:193:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:194:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:201:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:208:0x02da  */
    /* JADX WARN: Code duplicated, block: B:211:0x02df  */
    /* JADX WARN: Code duplicated, block: B:213:0x02f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:233:0x0363  */
    /* JADX WARN: Code duplicated, block: B:239:0x0379  */
    /* JADX WARN: Code duplicated, block: B:242:0x037e  */
    /* JADX WARN: Code duplicated, block: B:250:0x0390  */
    /* JADX WARN: Code duplicated, block: B:252:0x0394  */
    /* JADX WARN: Code duplicated, block: B:343:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:346:0x04df  */
    /* JADX WARN: Code duplicated, block: B:348:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:349:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:352:0x0500  */
    /* JADX WARN: Code duplicated, block: B:354:0x050a  */
    /* JADX WARN: Code duplicated, block: B:356:0x050e  */
    /* JADX WARN: Code duplicated, block: B:358:0x0524  */
    /* JADX WARN: Code duplicated, block: B:360:0x0528  */
    /* JADX WARN: Code duplicated, block: B:446:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:473:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0120 A[PHI: r1 r2
      0x0120: PHI (r1v97 i1.k) = (r1v96 i1.k), (r1v87 i1.k) binds: [B:87:0x0139, B:78:0x011e] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r2v55 i1.f) = (r2v54 i1.f), (r2v58 i1.f) binds: [B:87:0x0139, B:78:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:80:0x0129 A[PHI: r1
      0x0129: PHI (r1v88 i1.k) = (r1v87 i1.k), (r1v96 i1.k), (r1v96 i1.k), (r1v87 i1.k) binds: [B:76:0x0118, B:85:0x0133, B:87:0x0139, B:78:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x0140  */
    /* JADX WARN: Code duplicated, block: B:93:0x0154  */
    /* JADX WARN: Code duplicated, block: B:94:0x015b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0167  */
    /* JADX WARN: Code duplicated, block: B:99:0x016d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0129 -> B:81:0x012a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x0139 -> B:79:0x0120). Please report as a decompilation issue!!! */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i9, int i10, Bundle bundle) {
        i1.k kVar;
        int i11;
        int iP;
        int i12;
        g gVar;
        i1.q qVar;
        ArrayList arrayList;
        i7.c cVar;
        Boolean bool;
        k1.x xVar;
        i7.a aVar;
        Object objInvoke;
        int i13;
        int i14;
        i7.a aVar2;
        boolean z;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        i1.b bVar;
        i7.c cVar2;
        float f9;
        long jI;
        i1.a aVar3;
        i1.d dVar;
        y6.a aVar4;
        i1.d dVar2;
        i7.e eVar;
        float fD;
        i7.e eVar2;
        Float fValueOf;
        i7.c cVar3;
        i1.a aVar5;
        g1.c1 c1VarK0;
        long jX;
        g1.c1 c1VarB;
        long jX2;
        g1.c1 c1VarB2;
        long j5;
        i1.d dVar3;
        i1.d dVar4;
        float f10;
        float f11;
        float f12;
        float f13;
        g1.c1 c1Var;
        i1.f fVarG;
        i1.a aVar6;
        List list;
        int i15 = this.f909a;
        Object obj = this.f910b;
        switch (i15) {
            case 0:
                h0 h0Var = (h0) obj;
                d2 d2Var = (d2) h0Var.q().get(Integer.valueOf(i9));
                if (d2Var == null || (kVar = d2Var.f952a) == null) {
                    return false;
                }
                g gVar2 = null;
                gVar2 = null;
                gVar2 = null;
                gVar2 = null;
                gVar2 = null;
                AndroidComposeView androidComposeView = h0Var.f993d;
                if (i10 == 64) {
                    AccessibilityManager accessibilityManager = h0Var.f995f;
                    if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i11 = h0Var.f1001l) == i9) {
                        return false;
                    }
                    if (i11 != Integer.MIN_VALUE) {
                        h0.A(h0Var, i11, 65536, null, 12);
                    }
                    h0Var.f1001l = i9;
                    androidComposeView.invalidate();
                    h0.A(h0Var, i9, 32768, null, 12);
                } else if (i10 != 128) {
                    int i16 = kVar.f5186g;
                    i1.f fVar = kVar.f5185f;
                    if (i10 != 256 && i10 != 512) {
                        if (i10 == 16384) {
                            i1.a aVar7 = (i1.a) a6.b.w(fVar, i1.e.f5160h);
                            if (aVar7 == null || (aVar = (i7.a) aVar7.f5144b) == null) {
                                return false;
                            }
                        } else {
                            if (i10 == 131072) {
                                if (bundle != null) {
                                    i13 = -1;
                                    i14 = bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1);
                                } else {
                                    i13 = -1;
                                    i14 = -1;
                                }
                                boolean zF = h0Var.F(kVar, i14, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", i13) : -1, false);
                                if (zF) {
                                    h0.A(h0Var, h0Var.x(i16), 0, null, 12);
                                }
                                return zF;
                            }
                            if (!j1.d(kVar)) {
                                return false;
                            }
                            if (i10 == 1) {
                                i1.a aVar8 = (i1.a) a6.b.w(fVar, i1.e.f5166n);
                                if (aVar8 == null || (aVar = (i7.a) aVar8.f5144b) == null) {
                                    return false;
                                }
                            } else if (i10 != 2) {
                                float f14 = 0.0f;
                                switch (i10) {
                                    case 16:
                                        i1.a aVar9 = (i1.a) a6.b.w(fVar, i1.e.f5154b);
                                        Boolean bool2 = (aVar9 == null || (aVar2 = (i7.a) aVar9.f5144b) == null) ? null : (Boolean) aVar2.invoke();
                                        h0.A(h0Var, i9, 1, null, 12);
                                        if (bool2 != null) {
                                            return bool2.booleanValue();
                                        }
                                        return false;
                                    case 32:
                                        i1.a aVar10 = (i1.a) a6.b.w(fVar, i1.e.f5155c);
                                        if (aVar10 == null || (aVar = (i7.a) aVar10.f5144b) == null) {
                                            return false;
                                        }
                                        break;
                                    case 4096:
                                    case 8192:
                                        if (i10 == 4096) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (i10 == 8192) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (i10 == 16908345) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        if (i10 == 16908347) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (i10 == 16908344) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        if (i10 == 16908346) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        if (!z9 || z10 || z || z8) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        if (!z11 || z12 || z || z8) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z || z8) {
                                            bVar = (i1.b) a6.b.w(fVar, i1.n.f5197c);
                                            i1.a aVar11 = (i1.a) a6.b.w(fVar, i1.e.f5157e);
                                            if (bVar == null && aVar11 != null) {
                                                o7.a aVar12 = (o7.a) bVar.f5147b;
                                                float fFloatValue = Float.valueOf(aVar12.f6868b).floatValue();
                                                float f15 = aVar12.f6867a;
                                                float fFloatValue2 = Float.valueOf(f15).floatValue();
                                                if (fFloatValue < fFloatValue2) {
                                                    fFloatValue = fFloatValue2;
                                                }
                                                float fFloatValue3 = Float.valueOf(f15).floatValue();
                                                float fFloatValue4 = Float.valueOf(aVar12.f6868b).floatValue();
                                                if (fFloatValue3 > fFloatValue4) {
                                                    fFloatValue3 = fFloatValue4;
                                                }
                                                int i17 = bVar.f5148c;
                                                float f16 = (fFloatValue - fFloatValue3) / (i17 > 0 ? i17 + 1 : 20);
                                                if (z8) {
                                                    f16 = -f16;
                                                }
                                                cVar2 = (i7.c) aVar11.f5144b;
                                                if (cVar2 == null) {
                                                    return false;
                                                }
                                                f9 = bVar.f5146a + f16;
                                                objInvoke = cVar2.invoke(Float.valueOf(f9));
                                            }
                                            return ((Boolean) objInvoke).booleanValue();
                                        }
                                        r0.d dVarD = androidx.compose.ui.layout.a.d(kVar.f5182c.P.f4608b);
                                        jI = s7.z.i(dVarD.c(), dVarD.b());
                                        aVar3 = (i1.a) a6.b.w(fVar, i1.e.f5156d);
                                        if (aVar3 == null) {
                                            return false;
                                        }
                                        dVar = (i1.d) a6.b.w(fVar, i1.n.f5208n);
                                        aVar4 = aVar3.f5144b;
                                        if (dVar != null && z13) {
                                            fD = r0.f.d(jI);
                                            if (z9 || z8) {
                                                fD = -fD;
                                            }
                                            if (dVar.f5152c) {
                                                fD = -fD;
                                            }
                                            if (j1.e(kVar) && (z9 || z10)) {
                                                fD = -fD;
                                            }
                                            if (h0.u(dVar, fD)) {
                                                eVar2 = (i7.e) aVar4;
                                                if (eVar2 != null) {
                                                    return false;
                                                }
                                                fValueOf = Float.valueOf(fD);
                                                objInvoke = eVar2.invoke(fValueOf, Float.valueOf(f14));
                                            }
                                            return ((Boolean) objInvoke).booleanValue();
                                        }
                                        dVar2 = (i1.d) a6.b.w(fVar, i1.n.f5209o);
                                        if (dVar2 == null && z14) {
                                            float fB = r0.f.b(jI);
                                            if (z11 || z8) {
                                                fB = -fB;
                                            }
                                            if (dVar2.f5152c) {
                                                fB = -fB;
                                            }
                                            if (!h0.u(dVar2, fB) || (eVar = (i7.e) aVar4) == null) {
                                                return false;
                                            }
                                            objInvoke = eVar.invoke(Float.valueOf(0.0f), Float.valueOf(fB));
                                            return ((Boolean) objInvoke).booleanValue();
                                        }
                                    case 32768:
                                        i1.a aVar13 = (i1.a) a6.b.w(fVar, i1.e.f5162j);
                                        if (aVar13 == null || (aVar = (i7.a) aVar13.f5144b) == null) {
                                            return false;
                                        }
                                        break;
                                    case 65536:
                                        i1.a aVar14 = (i1.a) a6.b.w(fVar, i1.e.f5161i);
                                        if (aVar14 == null || (aVar = (i7.a) aVar14.f5144b) == null) {
                                            return false;
                                        }
                                        break;
                                    case 262144:
                                        i1.a aVar15 = (i1.a) a6.b.w(fVar, i1.e.f5163k);
                                        if (aVar15 == null || (aVar = (i7.a) aVar15.f5144b) == null) {
                                            return false;
                                        }
                                        break;
                                    case 524288:
                                        i1.a aVar16 = (i1.a) a6.b.w(fVar, i1.e.f5164l);
                                        if (aVar16 == null || (aVar = (i7.a) aVar16.f5144b) == null) {
                                            return false;
                                        }
                                        break;
                                    case 1048576:
                                        i1.a aVar17 = (i1.a) a6.b.w(fVar, i1.e.f5165m);
                                        if (aVar17 == null || (aVar = (i7.a) aVar17.f5144b) == null) {
                                            return false;
                                        }
                                        break;
                                    case 2097152:
                                        String string = bundle != null ? bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                                        i1.a aVar18 = (i1.a) a6.b.w(fVar, i1.e.f5159g);
                                        if (aVar18 == null || (cVar3 = (i7.c) aVar18.f5144b) == null) {
                                            return false;
                                        }
                                        if (string == null) {
                                            string = "";
                                        }
                                        objInvoke = cVar3.invoke(new k1.c(string));
                                        return ((Boolean) objInvoke).booleanValue();
                                    case android.R.id.accessibilityActionShowOnScreen:
                                        i1.k kVarH = kVar.h();
                                        if (kVarH == null || (fVarG = kVarH.g()) == null) {
                                            aVar5 = null;
                                        } else {
                                            aVar5 = (i1.a) a6.b.w(fVarG, i1.e.f5156d);
                                        }
                                        if (kVarH == null && aVar5 == null) {
                                            kVarH = kVarH.h();
                                            if (kVarH == null || (fVarG = kVarH.g()) == null) {
                                                aVar5 = null;
                                            } else {
                                                aVar5 = (i1.a) a6.b.w(fVarG, i1.e.f5156d);
                                            }
                                            if (kVarH == null) {
                                            }
                                            if (kVarH == null) {
                                                return false;
                                            }
                                            g1.i0 i0Var = kVarH.f5182c;
                                            r0.d dVarD2 = androidx.compose.ui.layout.a.d(i0Var.P.f4608b);
                                            c1VarK0 = i0Var.P.f4608b.k0();
                                            if (c1VarK0 != null) {
                                                jX = c1VarK0.x(r0.c.f7783b);
                                            } else {
                                                jX = r0.c.f7783b;
                                            }
                                            r0.d dVarF = dVarD2.f(jX);
                                            c1VarB = kVar.b();
                                            if (c1VarB == null) {
                                                jX2 = r0.c.f7783b;
                                            } else {
                                                if (c1VarB.m()) {
                                                }
                                                if (c1Var != null) {
                                                    jX2 = c1Var.x(r0.c.f7783b);
                                                } else {
                                                    jX2 = r0.c.f7783b;
                                                }
                                            }
                                            c1VarB2 = kVar.b();
                                            if (c1VarB2 != null) {
                                                j5 = c1VarB2.f4110u;
                                            } else {
                                                j5 = 0;
                                            }
                                            r0.d dVarG = q4.a.g(jX2, q4.a.G0(j5));
                                            i1.q qVar2 = i1.n.f5208n;
                                            i1.f fVar2 = kVarH.f5185f;
                                            dVar3 = (i1.d) a6.b.w(fVar2, qVar2);
                                            dVar4 = (i1.d) a6.b.w(fVar2, i1.n.f5209o);
                                            f10 = dVarG.f7789a - dVarF.f7789a;
                                            f11 = dVarG.f7791c - dVarF.f7791c;
                                            if (Math.signum(f10) == Math.signum(f11)) {
                                                f10 = 0.0f;
                                            } else if (Math.abs(f10) >= Math.abs(f11)) {
                                                f10 = f11;
                                            }
                                            if (dVar3 != null) {
                                                f10 = -f10;
                                            }
                                            if (j1.e(kVar)) {
                                                f10 = -f10;
                                            }
                                            f12 = dVarG.f7790b - dVarF.f7790b;
                                            f13 = dVarG.f7792d - dVarF.f7792d;
                                            if (Math.signum(f12) == Math.signum(f13)) {
                                                if (Math.abs(f12) < Math.abs(f13)) {
                                                    f14 = f12;
                                                } else {
                                                    f14 = f13;
                                                }
                                            }
                                            if (dVar4 != null) {
                                                f14 = -f14;
                                            }
                                            return aVar5 == null ? false : false;
                                        }
                                        if (kVarH == null) {
                                            return false;
                                        }
                                        g1.i0 i0Var2 = kVarH.f5182c;
                                        r0.d dVarD3 = androidx.compose.ui.layout.a.d(i0Var2.P.f4608b);
                                        c1VarK0 = i0Var2.P.f4608b.k0();
                                        if (c1VarK0 != null) {
                                            jX = c1VarK0.x(r0.c.f7783b);
                                        } else {
                                            jX = r0.c.f7783b;
                                        }
                                        r0.d dVarF2 = dVarD3.f(jX);
                                        c1VarB = kVar.b();
                                        if (c1VarB == null) {
                                            jX2 = r0.c.f7783b;
                                        } else {
                                            c1Var = c1VarB.m() ? c1VarB : null;
                                            if (c1Var != null) {
                                                jX2 = c1Var.x(r0.c.f7783b);
                                            } else {
                                                jX2 = r0.c.f7783b;
                                            }
                                        }
                                        c1VarB2 = kVar.b();
                                        if (c1VarB2 != null) {
                                            j5 = c1VarB2.f4110u;
                                        } else {
                                            j5 = 0;
                                        }
                                        r0.d dVarG2 = q4.a.g(jX2, q4.a.G0(j5));
                                        i1.q qVar3 = i1.n.f5208n;
                                        i1.f fVar3 = kVarH.f5185f;
                                        dVar3 = (i1.d) a6.b.w(fVar3, qVar3);
                                        dVar4 = (i1.d) a6.b.w(fVar3, i1.n.f5209o);
                                        f10 = dVarG2.f7789a - dVarF2.f7789a;
                                        f11 = dVarG2.f7791c - dVarF2.f7791c;
                                        if (Math.signum(f10) == Math.signum(f11)) {
                                            f10 = 0.0f;
                                        } else if (Math.abs(f10) >= Math.abs(f11)) {
                                            f10 = f11;
                                        }
                                        if (dVar3 != null && dVar3.f5152c) {
                                            f10 = -f10;
                                        }
                                        if (j1.e(kVar)) {
                                            f10 = -f10;
                                        }
                                        f12 = dVarG2.f7790b - dVarF2.f7790b;
                                        f13 = dVarG2.f7792d - dVarF2.f7792d;
                                        if (Math.signum(f12) == Math.signum(f13)) {
                                            if (Math.abs(f12) < Math.abs(f13)) {
                                                f14 = f12;
                                            } else {
                                                f14 = f13;
                                            }
                                        }
                                        if (dVar4 != null && dVar4.f5152c) {
                                            f14 = -f14;
                                        }
                                        if (aVar5 == null && (eVar2 = (i7.e) aVar5.f5144b) != null) {
                                            fValueOf = Float.valueOf(f10);
                                            objInvoke = eVar2.invoke(fValueOf, Float.valueOf(f14));
                                            return ((Boolean) objInvoke).booleanValue();
                                        }
                                    case android.R.id.accessibilityActionSetProgress:
                                        if (bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") || (aVar6 = (i1.a) a6.b.w(fVar, i1.e.f5157e)) == null || (cVar2 = (i7.c) aVar6.f5144b) == null) {
                                            return false;
                                        }
                                        f9 = bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE");
                                        objInvoke = cVar2.invoke(Float.valueOf(f9));
                                        return ((Boolean) objInvoke).booleanValue();
                                    default:
                                        switch (i10) {
                                            case android.R.id.accessibilityActionScrollUp:
                                            case android.R.id.accessibilityActionScrollLeft:
                                            case android.R.id.accessibilityActionScrollDown:
                                            case android.R.id.accessibilityActionScrollRight:
                                                if (i10 == 4096) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                if (i10 == 8192) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                if (i10 == 16908345) {
                                                    z9 = true;
                                                } else {
                                                    z9 = false;
                                                }
                                                if (i10 == 16908347) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                if (i10 == 16908344) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                if (i10 == 16908346) {
                                                    z12 = true;
                                                } else {
                                                    z12 = false;
                                                }
                                                if (z9) {
                                                    z13 = true;
                                                } else {
                                                    z13 = true;
                                                }
                                                if (z11) {
                                                    z14 = true;
                                                } else {
                                                    z14 = true;
                                                }
                                                if (z) {
                                                    bVar = (i1.b) a6.b.w(fVar, i1.n.f5197c);
                                                    i1.a aVar19 = (i1.a) a6.b.w(fVar, i1.e.f5157e);
                                                    if (bVar == null) {
                                                    }
                                                } else {
                                                    bVar = (i1.b) a6.b.w(fVar, i1.n.f5197c);
                                                    i1.a aVar110 = (i1.a) a6.b.w(fVar, i1.e.f5157e);
                                                    if (bVar == null) {
                                                    }
                                                }
                                                r0.d dVarD4 = androidx.compose.ui.layout.a.d(kVar.f5182c.P.f4608b);
                                                jI = s7.z.i(dVarD4.c(), dVarD4.b());
                                                aVar3 = (i1.a) a6.b.w(fVar, i1.e.f5156d);
                                                if (aVar3 == null) {
                                                    return false;
                                                }
                                                dVar = (i1.d) a6.b.w(fVar, i1.n.f5208n);
                                                aVar4 = aVar3.f5144b;
                                                if (dVar != null) {
                                                    fD = r0.f.d(jI);
                                                    if (z9) {
                                                        fD = -fD;
                                                    } else {
                                                        fD = -fD;
                                                    }
                                                    if (dVar.f5152c) {
                                                        fD = -fD;
                                                    }
                                                    if (j1.e(kVar)) {
                                                        fD = -fD;
                                                    }
                                                    if (h0.u(dVar, fD)) {
                                                        eVar2 = (i7.e) aVar4;
                                                        if (eVar2 != null) {
                                                            return false;
                                                        }
                                                        fValueOf = Float.valueOf(fD);
                                                        objInvoke = eVar2.invoke(fValueOf, Float.valueOf(f14));
                                                    }
                                                    return ((Boolean) objInvoke).booleanValue();
                                                }
                                                dVar2 = (i1.d) a6.b.w(fVar, i1.n.f5209o);
                                                return dVar2 == null ? false : false;
                                            default:
                                                switch (i10) {
                                                    case android.R.id.accessibilityActionPageUp:
                                                        i1.a aVar20 = (i1.a) a6.b.w(fVar, i1.e.f5168p);
                                                        if (aVar20 == null || (aVar = (i7.a) aVar20.f5144b) == null) {
                                                            return false;
                                                        }
                                                        break;
                                                    case android.R.id.accessibilityActionPageDown:
                                                        i1.a aVar21 = (i1.a) a6.b.w(fVar, i1.e.f5170r);
                                                        if (aVar21 == null || (aVar = (i7.a) aVar21.f5144b) == null) {
                                                            return false;
                                                        }
                                                        break;
                                                    case android.R.id.accessibilityActionPageLeft:
                                                        i1.a aVar22 = (i1.a) a6.b.w(fVar, i1.e.f5169q);
                                                        if (aVar22 == null || (aVar = (i7.a) aVar22.f5144b) == null) {
                                                            return false;
                                                        }
                                                        break;
                                                    case android.R.id.accessibilityActionPageRight:
                                                        i1.a aVar23 = (i1.a) a6.b.w(fVar, i1.e.f5171s);
                                                        if (aVar23 == null || (aVar = (i7.a) aVar23.f5144b) == null) {
                                                            return false;
                                                        }
                                                        break;
                                                    default:
                                                        o.l lVar = (o.l) h0Var.f1002m.e(i9, null);
                                                        if (lVar == null || ((CharSequence) lVar.e(i10, null)) == null || (list = (List) a6.b.w(fVar, i1.e.f5167o)) == null || list.size() <= 0) {
                                                            return false;
                                                        }
                                                        a2.a.v(list.get(0));
                                                        throw null;
                                                }
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                if (!v4.d.c(a6.b.w(fVar, i1.n.f5205k), Boolean.TRUE)) {
                                    return false;
                                }
                                ((q0.g) androidComposeView.getFocusOwner()).a(false, true);
                            }
                        }
                        objInvoke = aVar.invoke();
                        return ((Boolean) objInvoke).booleanValue();
                    }
                    if (bundle == null) {
                        return false;
                    }
                    int i18 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                    boolean z15 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                    boolean z16 = i10 == 256;
                    Integer num = h0Var.f1005p;
                    if (num == null || i16 != num.intValue()) {
                        h0Var.f1004o = -1;
                        h0Var.f1005p = Integer.valueOf(i16);
                    }
                    String strR = h0.r(kVar);
                    if (strR == null || strR.length() == 0) {
                        return false;
                    }
                    String strR2 = h0.r(kVar);
                    if (strR2 != null && strR2.length() != 0) {
                        if (i18 == 1) {
                            Locale locale = androidComposeView.getContext().getResources().getConfiguration().locale;
                            v4.d.l(locale, "view.context.resources.configuration.locale");
                            if (c.f926d == null) {
                                c cVar4 = new c();
                                BreakIterator characterInstance = BreakIterator.getCharacterInstance(locale);
                                v4.d.l(characterInstance, "getCharacterInstance(locale)");
                                cVar4.f927c = characterInstance;
                                c.f926d = cVar4;
                            }
                            c cVar5 = c.f926d;
                            v4.d.k(cVar5, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
                            cVar5.e(strR2);
                            gVar = cVar5;
                        } else if (i18 == 2) {
                            Locale locale2 = androidComposeView.getContext().getResources().getConfiguration().locale;
                            v4.d.l(locale2, "view.context.resources.configuration.locale");
                            if (h.f991d == null) {
                                h hVar = new h();
                                BreakIterator wordInstance = BreakIterator.getWordInstance(locale2);
                                v4.d.l(wordInstance, "getWordInstance(locale)");
                                hVar.f992c = wordInstance;
                                h.f991d = hVar;
                            }
                            h hVar2 = h.f991d;
                            v4.d.k(hVar2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
                            hVar2.e(strR2);
                            gVar = hVar2;
                        } else if (i18 == 4) {
                            qVar = i1.e.f5153a;
                            if (fVar.b(qVar)) {
                                arrayList = new ArrayList();
                                cVar = (i7.c) ((i1.a) fVar.d(qVar)).f5144b;
                                if (cVar != null) {
                                    bool = (Boolean) cVar.invoke(arrayList);
                                } else {
                                    bool = null;
                                }
                                if (v4.d.c(bool, Boolean.TRUE)) {
                                    xVar = (k1.x) arrayList.get(0);
                                    if (i18 == 4) {
                                        if (d.f943d == null) {
                                            d.f943d = new d();
                                        }
                                        d dVar5 = d.f943d;
                                        v4.d.k(dVar5, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
                                        v4.d.m(xVar, "layoutResult");
                                        dVar5.f916a = strR2;
                                        dVar5.f944c = xVar;
                                        gVar = dVar5;
                                    } else {
                                        if (e.f957e == null) {
                                            e eVar3 = new e();
                                            new Rect();
                                            e.f957e = eVar3;
                                        }
                                        e eVar4 = e.f957e;
                                        v4.d.k(eVar4, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
                                        v4.d.m(xVar, "layoutResult");
                                        eVar4.f916a = strR2;
                                        eVar4.f958c = xVar;
                                        eVar4.f959d = kVar;
                                        gVar = eVar4;
                                    }
                                }
                            }
                        } else if (i18 == 8) {
                            if (f.f966c == null) {
                                f.f966c = new f();
                            }
                            f fVar4 = f.f966c;
                            v4.d.k(fVar4, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator");
                            fVar4.f916a = strR2;
                            gVar = fVar4;
                        } else if (i18 == 16) {
                            qVar = i1.e.f5153a;
                            if (fVar.b(qVar)) {
                                arrayList = new ArrayList();
                                cVar = (i7.c) ((i1.a) fVar.d(qVar)).f5144b;
                                if (cVar != null) {
                                    bool = (Boolean) cVar.invoke(arrayList);
                                } else {
                                    bool = null;
                                }
                                if (v4.d.c(bool, Boolean.TRUE)) {
                                    xVar = (k1.x) arrayList.get(0);
                                    if (i18 == 4) {
                                        if (d.f943d == null) {
                                            d.f943d = new d();
                                        }
                                        d dVar6 = d.f943d;
                                        v4.d.k(dVar6, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
                                        v4.d.m(xVar, "layoutResult");
                                        dVar6.f916a = strR2;
                                        dVar6.f944c = xVar;
                                        gVar = dVar6;
                                    } else {
                                        if (e.f957e == null) {
                                            e eVar5 = new e();
                                            new Rect();
                                            e.f957e = eVar5;
                                        }
                                        e eVar6 = e.f957e;
                                        v4.d.k(eVar6, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
                                        v4.d.m(xVar, "layoutResult");
                                        eVar6.f916a = strR2;
                                        eVar6.f958c = xVar;
                                        eVar6.f959d = kVar;
                                        gVar = eVar6;
                                    }
                                }
                            }
                        }
                        gVar2 = gVar;
                    }
                    if (gVar2 == null) {
                        return false;
                    }
                    int iO = h0Var.o(kVar);
                    if (iO == -1) {
                        iO = z16 ? 0 : strR.length();
                    }
                    int[] iArrA = z16 ? gVar2.a(iO) : gVar2.b(iO);
                    if (iArrA == null) {
                        return false;
                    }
                    int i19 = iArrA[0];
                    int i20 = iArrA[1];
                    if (z15 && !fVar.b(i1.n.f5195a) && fVar.b(i1.n.f5213s)) {
                        iP = h0Var.p(kVar);
                        if (iP == -1) {
                            iP = z16 ? i19 : i20;
                        }
                        i12 = z16 ? i20 : i19;
                    } else {
                        iP = z16 ? i20 : i19;
                        i12 = iP;
                    }
                    h0Var.f1009t = new b0(kVar, z16 ? 256 : 512, i18, i19, i20, SystemClock.uptimeMillis());
                    h0Var.F(kVar, iP, i12, true);
                } else {
                    if (h0Var.f1001l != i9) {
                        return false;
                    }
                    h0Var.f1001l = Integer.MIN_VALUE;
                    androidComposeView.invalidate();
                    h0.A(h0Var, i9, 65536, null, 12);
                }
                return true;
            default:
                return ((androidx.recyclerview.widget.p0) obj).j(i9, i10, bundle);
        }
    }

    public a0(androidx.recyclerview.widget.p0 p0Var) {
        this.f910b = p0Var;
    }
}
