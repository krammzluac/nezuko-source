// [reconstructed] Original obfuscated name: androidx.activity.b
// [reconstructed] Recovered name: recovered.androidx.activity.RunnableMergedBanyakLibrary (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: switch int; `runOnUiThread(new b(17,this))`, `post(new b(18, dialogAdapter))`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.androidx.activity;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.c0;
import androidx.compose.ui.platform.c2;
import androidx.compose.ui.platform.d2;
import androidx.compose.ui.platform.h0;
import androidx.compose.ui.platform.j1;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import com.wardrumstudiorecovered.s.CoroutineGestureSlider2tils.WarMedia;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import k1.y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableMergedBanyakLibrary implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f536s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f537t;

    public /* synthetic */ RunnableMergedBanyakLibrary(int i9, Object obj) {
        this.f536s = i9;
        this.f537t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x026a  */
    /* JADX WARN: Code duplicated, block: B:127:0x028b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0299  */
    /* JADX WARN: Code duplicated, block: B:131:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:132:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:135:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:137:0x02c3 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:143:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:145:0x030d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0313  */
    /* JADX WARN: Code duplicated, block: B:150:0x032c  */
    /* JADX WARN: Code duplicated, block: B:152:0x034a  */
    /* JADX WARN: Code duplicated, block: B:153:0x034f  */
    /* JADX WARN: Code duplicated, block: B:156:0x035e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0363  */
    /* JADX WARN: Code duplicated, block: B:159:0x0366  */
    /* JADX WARN: Code duplicated, block: B:161:0x036b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0377  */
    /* JADX WARN: Code duplicated, block: B:166:0x0394  */
    /* JADX WARN: Code duplicated, block: B:168:0x039c  */
    /* JADX WARN: Code duplicated, block: B:169:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:171:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:173:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:176:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:180:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:183:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:184:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:188:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:195:0x0416  */
    /* JADX WARN: Code duplicated, block: B:198:0x042a A[LOOP:3: B:193:0x0412->B:198:0x042a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:201:0x0440  */
    /* JADX WARN: Code duplicated, block: B:203:0x044e  */
    /* JADX WARN: Code duplicated, block: B:206:0x045b  */
    /* JADX WARN: Code duplicated, block: B:210:0x0467  */
    /* JADX WARN: Code duplicated, block: B:212:0x0473  */
    /* JADX WARN: Code duplicated, block: B:215:0x047f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0482 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x0484  */
    /* JADX WARN: Code duplicated, block: B:223:0x04d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:226:0x04da  */
    /* JADX WARN: Code duplicated, block: B:227:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:228:0x0512  */
    /* JADX WARN: Code duplicated, block: B:230:0x052a  */
    /* JADX WARN: Code duplicated, block: B:232:0x0532  */
    /* JADX WARN: Code duplicated, block: B:237:0x0575  */
    /* JADX WARN: Code duplicated, block: B:240:0x057f  */
    /* JADX WARN: Code duplicated, block: B:242:0x0587  */
    /* JADX WARN: Code duplicated, block: B:245:0x05af  */
    /* JADX WARN: Code duplicated, block: B:248:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:250:0x05da  */
    /* JADX WARN: Code duplicated, block: B:251:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:253:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:255:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:257:0x060a  */
    /* JADX WARN: Code duplicated, block: B:259:0x0615  */
    /* JADX WARN: Code duplicated, block: B:261:0x0620  */
    /* JADX WARN: Code duplicated, block: B:263:0x0626  */
    /* JADX WARN: Code duplicated, block: B:267:0x0630  */
    /* JADX WARN: Code duplicated, block: B:274:0x0656  */
    /* JADX WARN: Code duplicated, block: B:276:0x0660  */
    /* JADX WARN: Code duplicated, block: B:277:0x066f  */
    /* JADX WARN: Code duplicated, block: B:279:0x0677  */
    /* JADX WARN: Code duplicated, block: B:281:0x068e  */
    /* JADX WARN: Code duplicated, block: B:282:0x0692  */
    /* JADX WARN: Code duplicated, block: B:285:0x069a  */
    /* JADX WARN: Code duplicated, block: B:288:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:290:0x06ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:292:0x06b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:296:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:370:0x064c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x0642 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x0411 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x042f A[SYNTHETIC] */
    /* JADX WARN: Not found block with instruction: 0x03f1: MOVE (r3v18 ?? I:??[OBJECT, ARRAY]) A[DONT_GENERATE, REMOVE] (LINE:1010) */
    @Override // java.lang.Runnable
    public final void run() {
        i1.f fVar;
        boolean z;
        i1.q qVar;
        i1.q qVar2;
        i1.q qVar3;
        i1.q qVar4;
        String str;
        c0 c0Var;
        int i9;
        Map map;
        ArrayList arrayList;
        i1.q qVar5;
        boolean zC;
        int i10;
        int i11;
        c2 c2VarK;
        i1.q qVar6;
        i1.a aVar;
        Object objW;
        i1.a aVar2;
        boolean z8;
        List list;
        List list2;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        Object value;
        int i12;
        k1.c cVar;
        String str2;
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequenceI;
        int length;
        int length2;
        int i13;
        int i14;
        int i15;
        i1.k kVar;
        i1.f fVar2;
        i1.q qVar7;
        boolean z9;
        boolean z10;
        char c9;
        AccessibilityEvent accessibilityEventN;
        i1.f fVarG;
        i1.q qVar8;
        i1.f fVarG2;
        i1.q qVar9;
        int i16;
        i1.c cVar2;
        int iX;
        int i17;
        int i18;
        AccessibilityEvent accessibilityEventM;
        List list3;
        String strO;
        List list4;
        String strO2;
        String str3;
        Object obj;
        m6.a aVarH;
        boolean z11 = false;
        i1.k kVar2 = null;
        int i19 = 2;
        int i20 = 1;
        switch (this.f536s) {
            case 0:
                ((m) this.f537t).invalidateMenu();
                return;
            case 1:
                l lVar = (l) this.f537t;
                Runnable runnable = lVar.f553t;
                if (runnable != null) {
                    runnable.run();
                    lVar.f553t = null;
                    return;
                }
                return;
            case 2:
                o.a((o) this.f537t);
                return;
            case 3:
            case 12:
            default:
                ((WarMedia) this.f537t).lambda$ClearSystemNotification$4();
                return;
            case 4:
                ((Toolbar) this.f537t).o();
                return;
            case 5:
                a0.s.setRippleState$lambda$2((a0.s) this.f537t);
                return;
            case 6:
                AndroidComposeView androidComposeView = (AndroidComposeView) this.f537t;
                Class cls = AndroidComposeView.H0;
                recovered.v4.DiDalamnyaXLong.m(androidComposeView, "this$0");
                androidComposeView.C0 = false;
                MotionEvent motionEvent = androidComposeVierecovered.w.RoundedCornerShapeFactory886w0;
                recovered.v4.DiDalamnyaXLong.j(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.".toString());
                }
                androidComposeView.E(motionEvent);
                return;
            case 7:
                kotlin.jvm.functions.Function0 aVar3 = (kotlin.jvm.functions.Function0) this.f537t;
                recovered.v4.DiDalamnyaXLong.m(aVar3, "$tmp0");
                aVar3.invoke();
                return;
            case NezukoMenu.$stable /* 8 */:
                h0 h0Var = (h0) this.f537t;
                int[] iArr = h0.G;
                recovered.v4.DiDalamnyaXLong.m(h0Var, "this$0");
                AndroidComposeView androidComposeView2 = h0Var.f993d;
                androidComposeView2.s(true);
                h0Var.D(androidComposeView2.getSemanticsOwner().a(), h0Var.B);
                Map mapQ = h0Var.q();
                recovered.v4.DiDalamnyaXLong.m(mapQ, "newSemanticsNodes");
                ArrayList arrayList2 = h0Var.E;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                Iterator it = mapQ.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    LinkedHashMap linkedHashMap = h0Var.A;
                    if (!zHasNext) {
                        o.c cVar3 = new o.c();
                        o.c<Integer> cVar4 = h0Var.f1011v;
                        for (Integer num : cVar4) {
                            d2 d2Var = (d2) h0Var.q().get(num);
                            i1.k kVar3 = d2Var != null ? d2Var.f952a : null;
                            if (kVar3 == null || !kVar3.g().b(i1.n.f5198d)) {
                                cVar3.add(num);
                                recovered.v4.DiDalamnyaXLong.l(num, "id");
                                int iIntValue = num.intValue();
                                c0 c0Var2 = (c0) linkedHashMap.get(num);
                                h0Var.B(iIntValue, 32, (c0Var2 == null || (fVar = c0Var2.f929b) == null) ? null : (String) recovered.a6.OkHttpHeadersComposeText.w(fVar, i1.n.f5198d));
                            }
                        }
                        int i21 = cVar3.f6773u;
                        for (int i22 = 0; i22 < i21; i22++) {
                            cVar4.remove(cVar3.f6772t[i22]);
                        }
                        linkedHashMap.clear();
                        for (Map.Entry entry : h0Var.q().entrySet()) {
                            i1.f fVarG3 = ((d2) entry.getValue()).f952a.g();
                            i1.q qVar10 = i1.n.f5198d;
                            if (fVarG3.b(qVar10) && cVar4.add(entry.getKey())) {
                                h0Var.B(((Number) entry.getKey()).intValue(), 16, (String) ((d2) entry.getValue()).f952a.f5185f.d(qVar10));
                            }
                            linkedHashMap.put(entry.getKey(), new c0(((d2) entry.getValue()).f952a, h0Var.q()));
                        }
                        h0Var.B = new c0(androidComposeView2.getSemanticsOwner().a(), h0Var.q());
                        h0Var.C = false;
                        return;
                    }
                    int iIntValue2 = ((Number) it.next()).intValue();
                    c0 c0Var3 = (c0) linkedHashMap.get(Integer.valueOf(iIntValue2));
                    if (c0Var3 != null) {
                        d2 d2Var2 = (d2) mapQ.get(Integer.valueOf(iIntValue2));
                        i1.k kVar4 = d2Var2 != null ? d2Var2.f952a : kVar2;
                        recovered.v4.DiDalamnyaXLong.j(kVar4);
                        i1.f fVar3 = kVar4.f5185f;
                        Iterator it2 = fVar3.iterator();
                        boolean z12 = false;
                        while (true) {
                            boolean zHasNext2 = it2.hasNext();
                            i1.f fVar4 = c0Var3.f929b;
                            if (!zHasNext2) {
                                i1.k kVar5 = kVar4;
                                int i23 = iIntValue2;
                                Map map2 = mapQ;
                                ArrayList arrayList4 = arrayList3;
                                if (!z12) {
                                    Iterator it3 = fVar4.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (!kVar5.g().b((i1.q) ((Map.Entry) it3.next()).getKey())) {
                                                h0.A(h0Var, h0Var.x(i23), 2048, 0, 8);
                                            }
                                        }
                                    }
                                } else if (z12) {
                                    h0.A(h0Var, h0Var.x(i23), 2048, 0, 8);
                                }
                                mapQ = map2;
                                arrayList3 = arrayList4;
                                kVar2 = null;
                            }
                            Map.Entry entry2 = (Map.Entry) it2.next();
                            Object key = entry2.getKey();
                            i1.q qVar11 = i1.n.f5208n;
                            if (recovered.v4.DiDalamnyaXLong.c(key, qVar11) || recovered.v4.DiDalamnyaXLong.c(entry2.getKey(), i1.n.f5209o)) {
                                c2 c2VarK2 = j1.k(iIntValue2, arrayList3);
                                if (c2VarK2 != null) {
                                    z = false;
                                } else {
                                    c2VarK2 = new c2(iIntValue2, arrayList2);
                                    z = true;
                                }
                                arrayList2.add(c2VarK2);
                                if (z) {
                                    qVar = (i1.q) entry2.getKey();
                                    qVar2 = i1.n.f5198d;
                                    if (recovered.v4.DiDalamnyaXLong.c(qVar, qVar2)) {
                                        Object value2 = entry2.getValue();
                                        recovered.v4.DiDalamnyaXLong.k(value2, "null cannot be cast to non-null type kotlin.String");
                                        str3 = (String) value2;
                                        if (fVar4.b(qVar2)) {
                                            h0Var.B(iIntValue2, 8, str3);
                                        }
                                    } else if (!recovered.v4.DiDalamnyaXLong.c(qVar, i1.n.f5196b)) {
                                        h0.A(h0Var, h0Var.x(iIntValue2), 2048, 64, 8);
                                        h0.A(h0Var, h0Var.x(iIntValue2), 2048, 0, 8);
                                    } else {
                                        qVar3 = i1.n.f5215u;
                                        if (recovered.v4.DiDalamnyaXLong.c(qVar, qVar3)) {
                                            cVar2 = (i1.c) recovered.a6.OkHttpHeadersComposeText.w(kVar4.g(), i1.n.f5210p);
                                            if (cVar2 != null) {
                                                i17 = 8;
                                                i18 = 2048;
                                                h0.A(h0Var, h0Var.x(iIntValue2), 2048, 64, 8);
                                                iX = h0Var.x(iIntValue2);
                                                h0.A(h0Var, iX, i18, 0, i17);
                                            } else if (recovered.v4.DiDalamnyaXLong.c(recovered.a6.OkHttpHeadersComposeText.w(kVar4.g(), qVar3), Boolean.TRUE)) {
                                                accessibilityEventM = h0Var.m(h0Var.x(iIntValue2), 4);
                                                i1.k kVar6 = new i1.k(kVar4.f5180a, true);
                                                list3 = (List) recovered.a6.OkHttpHeadersComposeText.w(kVar6.g(), i1.n.f5195a);
                                                if (list3 != null) {
                                                    strO = recovered.q4.KBComposeRuntimeAndroidX.O(list3);
                                                } else {
                                                    strO = null;
                                                }
                                                list4 = (List) recovered.a6.OkHttpHeadersComposeText.w(kVar6.g(), i1.n.f5212r);
                                                if (list4 != null) {
                                                    strO2 = recovered.q4.KBComposeRuntimeAndroidX.O(list4);
                                                } else {
                                                    strO2 = null;
                                                }
                                                if (strO != null) {
                                                    accessibilityEventM.setContentDescription(strO);
                                                }
                                                if (strO2 != null) {
                                                    accessibilityEventM.getText().add(strO2);
                                                }
                                                h0Var.y(accessibilityEventM);
                                            } else {
                                                iX = h0Var.x(iIntValue2);
                                                i17 = 8;
                                                i18 = 2048;
                                                h0.A(h0Var, iX, i18, 0, i17);
                                            }
                                        } else if (recovered.v4.DiDalamnyaXLong.c(qVar, i1.n.f5195a)) {
                                            int iX2 = h0Var.x(iIntValue2);
                                            Object value3 = entry2.getValue();
                                            recovered.v4.DiDalamnyaXLong.k(value3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                            h0Var.z(iX2, 2048, 4, (List) value3);
                                        } else {
                                            qVar4 = i1.n.f5213s;
                                            str = "";
                                            if (recovered.v4.DiDalamnyaXLong.c(qVar, qVar4)) {
                                                if (fVar3.b(i1.e.f5159g)) {
                                                    charSequence = (k1.c) recovered.a6.OkHttpHeadersComposeText.w(fVar4, qVar4);
                                                    if (charSequence == null) {
                                                        charSequence = "";
                                                    }
                                                    charSequence2 = (k1.c) recovered.a6.OkHttpHeadersComposeText.w(fVar3, qVar4);
                                                    if (charSequence2 == null) {
                                                        charSequence2 = "";
                                                    }
                                                    charSequenceI = h0.I(charSequence2);
                                                    length = charSequence.length();
                                                    length2 = charSequence2.length();
                                                    if (length > length2) {
                                                        i13 = length2;
                                                    } else {
                                                        i13 = length;
                                                    }
                                                    map = mapQ;
                                                    i14 = 0;
                                                    while (true) {
                                                        arrayList = arrayList3;
                                                        if (i14 >= i13) {
                                                        }
                                                        i15 = 0;
                                                        while (i15 < i13 - i14) {
                                                            i16 = i13;
                                                            if (charSequence.charAt((length - 1) - i15) != charSequence2.charAt((length2 - 1) - i15)) {
                                                                int i24 = (length - i15) - i14;
                                                                int i25 = (length2 - i15) - i14;
                                                                kVar = c0Var3.f928a;
                                                                fVar2 = kVar.f5185f;
                                                                qVar7 = i1.e.f5159g;
                                                                if (fVar2.b(qVar7)) {
                                                                    fVarG2 = kVar.g();
                                                                    c0Var = c0Var3;
                                                                    qVar9 = i1.n.f5217w;
                                                                    if (fVarG2.b(qVar9)) {
                                                                    }
                                                                    if (kVar.f5185f.b(qVar7)) {
                                                                        fVarG = kVar.g();
                                                                        qVar8 = i1.n.f5217w;
                                                                        if (fVarG.b(qVar8)) {
                                                                            z10 = false;
                                                                        } else {
                                                                            z10 = false;
                                                                        }
                                                                    } else {
                                                                        z10 = false;
                                                                    }
                                                                    if (z9) {
                                                                        c9 = ' ';
                                                                        accessibilityEventN = h0Var.n(h0Var.x(iIntValue2), 0, 0, Integer.valueOf(length2), charSequenceI);
                                                                    } else {
                                                                        c9 = ' ';
                                                                        accessibilityEventN = h0Var.n(h0Var.x(iIntValue2), 0, 0, Integer.valueOf(length2), charSequenceI);
                                                                    }
                                                                    accessibilityEventN.setClassName("android.widget.EditText");
                                                                    h0Var.y(accessibilityEventN);
                                                                    if (z9) {
                                                                        long j5 = ((y) 
                                                                        /*  JADX ERROR: Method code generation error
                                                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x04e2: IGET (r4v50 'j5' long) = 
                                                                              (wrap k1.y:0x04e0: CHECK_CAST (k1.y) (wrap java.lang.Object:0x04dc: INVOKE (r26v0 ?? I:??[OBJECT, ARRAY]), (wrap i1.q:0x04da: SGET  A[WRAPPED] (LINE:1243) i1.n.t i1.q) VIRTUAL call: i1.f.d(i1.q):java.lang.Object A[MD:(i1.q):java.lang.Object (m), WRAPPED] (LINE:1245)))
                                                                             A[DECLARE_VAR] (LINE:1251) k1.y.a long in method: recovered.androidx.activity.RunnableMergedBanyakLibrary.run():void, file: classes.dex
                                                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                                                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                                                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                                                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                                                                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r26v0 ??
                                                                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                                                            */
                                                                        /*
                                                                            Method dump skipped, instruction units count: 2186
                                                                            To view this dump change 'Code comments level' option to 'DEBUG'
                                                                        */
                                                                        throw new UnsupportedOperationException("Method not decompiled: recovered.androidx.activity.RunnableMergedBanyakLibrary.run():void");
                                                                    }
                                                                }
