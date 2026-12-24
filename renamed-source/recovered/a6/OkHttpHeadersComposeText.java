// [reconstructed] Original obfuscated name: a6.b
// [reconstructed] Recovered name: recovered.a6.OkHttpHeadersComposeText (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `Cache-Control`, `paragraphInfoList`, `Filled.Tune`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.a6;

import a8.p;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.BackgroundColorSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.widget.EdgeEffect;
import recovered.c0.PathBuilderVector;
import com.nezukosamp.game.BuildConfig;
import com.nezukosamp.game.R;
import j.r;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import k1.a0;
import k1.b0;
import k1.m;
import k1.n;
import k1.o;
import k1.t;
import k1.u;
import k1.v;
import k1.z;
import org.xmlpull.v1.XmlPullParserException;
import p1.k;
import androidx.compose.ui.text.font.FontWeight;
import r.f1;
import s0.c0;
import androidx.compose.ui.graphics.SolidColor;
import v1.q;
import v1.s;
import recovered.w0.VectorStatikKosong;

/* JADX INFO: loaded from: classes.dex */
public abstract class OkHttpHeadersComposeText {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static androidx.compose.ui.graphics.vector.ImageVector f331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static androidx.compose.ui.graphics.vector.ImageVector f332b;

    public static final f1.i A(kotlin.jvm.functions.Function0 aVar) {
        return new f1.i(aVar);
    }

    public static void D(EdgeEffect edgeEffect, float f9) {
        recovered.v4.DiDalamnyaXLong.m(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            r.i.f7600a.c(edgeEffect, f9, 0.0f);
        } else {
            edgeEffect.onPull(f9, 0.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x006a A[EDGE_INSN: B:115:0x006a->B:22:0x006a BREAK  A[LOOP:2: B:16:0x004c->B:20:0x005d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d A[LOOP:2: B:16:0x004c->B:20:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x011a  */
    /* JADX WARN: Code duplicated, block: B:55:0x011e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0126  */
    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code duplicated, block: B:61:0x013a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0143  */
    /* JADX WARN: Code duplicated, block: B:64:0x014a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:67:0x0155  */
    /* JADX WARN: Code duplicated, block: B:69:0x015d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0160  */
    /* JADX WARN: Code duplicated, block: B:72:0x0168  */
    /* JADX WARN: Code duplicated, block: B:73:0x016b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0173  */
    /* JADX WARN: Code duplicated, block: B:76:0x017e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0186  */
    /* JADX WARN: Code duplicated, block: B:79:0x018e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0197  */
    /* JADX WARN: Code duplicated, block: B:82:0x019a  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ad  */
    public static a8.c E(p pVar) {
        int i9;
        int i10;
        int length;
        int length2;
        int i11;
        String string;
        String string2;
        p pVar2 = pVar;
        recovered.v4.DiDalamnyaXLong.m(pVar2, "headers");
        int size = pVaandroidx.compose.foundation.BorderStrokeize();
        int i12 = 0;
        boolean z = true;
        String str = null;
        boolean z8 = false;
        boolean z9 = false;
        int iV = -1;
        int iV2 = -1;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        int iV3 = -1;
        int iV4 = -1;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        while (i12 < size) {
            String strD = pVar2.d(i12);
            String strG = pVar2.g(i12);
            if (r7.i.C0(strD, "Cache-Control")) {
                if (str == null) {
                    str = strG;
                }
                i10 = 0;
                while (i10 < strG.length()) {
                    length = strG.length();
                    length2 = i10;
                    while (true) {
                        if (length2 < length) {
                            i11 = size;
                            length2 = strG.length();
                            break;
                        }
                        i11 = size;
                        if (r7.i.z0("=,;", strG.charAt(length2))) {
                            break;
                        }
                        length2++;
                        size = i11;
                    }
                    String strSubstring = strG.substring(i10, length2);
                    recovered.v4.DiDalamnyaXLong.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    string = r7.i.Z0(strSubstring).toString();
                    if (length2 != strG.length() || strG.charAt(length2) == ',' || strG.charAt(length2) == ';') {
                        i10 = length2 + 1;
                        string2 = null;
                    } else {
                        int length3 = length2 + 1;
                        byte[] bArr = b8.c.f2346a;
                        int length4 = strG.length();
                        while (true) {
                            if (length3 >= length4) {
                                length3 = strG.length();
                                break;
                            }
                            char cCharAt = strG.charAt(length3);
                            int i13 = length4;
                            if (cCharAt != ' ' && cCharAt != '\t') {
                                break;
                            }
                            length3++;
                            length4 = i13;
                        }
                        if (length3 >= strG.length() || strG.charAt(length3) != '\"') {
                            int length5 = strG.length();
                            int length6 = length3;
                            while (true) {
                                if (length6 >= length5) {
                                    length6 = strG.length();
                                    break;
                                }
                                int i14 = length5;
                                if (r7.i.z0(",;", strG.charAt(length6))) {
                                    break;
                                }
                                length6++;
                                length5 = i14;
                            }
                            String strSubstring2 = strG.substring(length3, length6);
                            recovered.v4.DiDalamnyaXLong.l(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            string2 = r7.i.Z0(strSubstring2).toString();
                            i10 = length6;
                        } else {
                            int i15 = length3 + 1;
                            int iG0 = r7.i.G0(strG, '\"', i15, false, 4);
                            string2 = strG.substring(i15, iG0);
                            recovered.v4.DiDalamnyaXLong.l(string2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            i10 = iG0 + 1;
                        }
                    }
                    if (r7.i.C0("no-cache", string)) {
                        z8 = true;
                    } else if (r7.i.C0("no-store", string)) {
                        z9 = true;
                    } else if (r7.i.C0("max-age", string)) {
                        iV = b8.c.v(-1, string2);
                    } else if (r7.i.C0("s-maxage", string)) {
                        iV2 = b8.c.v(-1, string2);
                    } else if (r7.i.C0("private", string)) {
                        z10 = true;
                    } else if (r7.i.C0(BuildConfig.NZ_CHANNEL, string)) {
                        z11 = true;
                    } else if (r7.i.C0("must-revalidate", string)) {
                        z12 = true;
                    } else if (r7.i.C0("max-stale", string)) {
                        iV3 = b8.c.v(Integer.MAX_VALUE, string2);
                    } else if (r7.i.C0("min-fresh", string)) {
                        iV4 = b8.c.v(-1, string2);
                    } else if (r7.i.C0("only-if-cached", string)) {
                        z13 = true;
                    } else if (r7.i.C0("no-transform", string)) {
                        z14 = true;
                    } else if (r7.i.C0("immutable", string)) {
                        z15 = true;
                    }
                    size = i11;
                    str = str;
                }
                i9 = size;
                i12++;
                pVar2 = pVar;
                size = i9;
            } else {
                if (!r7.i.C0(strD, "Pragma")) {
                    i9 = size;
                }
                i12++;
                pVar2 = pVar;
                size = i9;
            }
            z = false;
            i10 = 0;
            while (i10 < strG.length()) {
                length = strG.length();
                length2 = i10;
                while (true) {
                    if (length2 < length) {
                        i11 = size;
                        length2 = strG.length();
                        break;
                    }
                    i11 = size;
                    if (r7.i.z0("=,;", strG.charAt(length2))) {
                        break;
                        break;
                    }
                    length2++;
                    size = i11;
                }
                String strSubstring3 = strG.substring(i10, length2);
                recovered.v4.DiDalamnyaXLong.l(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                string = r7.i.Z0(strSubstring3).toString();
                if (length2 != strG.length()) {
                    i10 = length2 + 1;
                    string2 = null;
                } else {
                    i10 = length2 + 1;
                    string2 = null;
                }
                if (r7.i.C0("no-cache", string)) {
                    z8 = true;
                } else if (r7.i.C0("no-store", string)) {
                    z9 = true;
                } else if (r7.i.C0("max-age", string)) {
                    iV = b8.c.v(-1, string2);
                } else if (r7.i.C0("s-maxage", string)) {
                    iV2 = b8.c.v(-1, string2);
                } else if (r7.i.C0("private", string)) {
                    z10 = true;
                } else if (r7.i.C0(BuildConfig.NZ_CHANNEL, string)) {
                    z11 = true;
                } else if (r7.i.C0("must-revalidate", string)) {
                    z12 = true;
                } else if (r7.i.C0("max-stale", string)) {
                    iV3 = b8.c.v(Integer.MAX_VALUE, string2);
                } else if (r7.i.C0("min-fresh", string)) {
                    iV4 = b8.c.v(-1, string2);
                } else if (r7.i.C0("only-if-cached", string)) {
                    z13 = true;
                } else if (r7.i.C0("no-transform", string)) {
                    z14 = true;
                } else if (r7.i.C0("immutable", string)) {
                    z15 = true;
                }
                size = i11;
                str = str;
            }
            i9 = size;
            i12++;
            pVar2 = pVar;
            size = i9;
        }
        return new a8.c(z8, z9, iV, iV2, z10, z11, z12, iV3, iV4, z13, z14, z15, !z ? null : str);
    }

    public static j2.e F(XmlResourceParser xmlResourceParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (xmlResourceParser.getName().equals("font-family")) {
            TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), g2.a.f4626b);
            String string = typedArrayObtainAttributes.getString(0);
            String string2 = typedArrayObtainAttributes.getString(4);
            String string3 = typedArrayObtainAttributes.getString(5);
            int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
            int integer = typedArrayObtainAttributes.getInteger(2, 1);
            int integer2 = typedArrayObtainAttributes.getInteger(3, 500);
            String string4 = typedArrayObtainAttributes.getString(6);
            typedArrayObtainAttributes.recycle();
            if (string != null && string2 != null && string3 != null) {
                while (xmlResourceParser.next() != 3) {
                    I(xmlResourceParser);
                }
                return new j2.h(new r(string, string2, string3, G(resourceId, resources)), integer, integer2, string4);
            }
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), g2.a.f4627c);
                        int i9 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i10 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                        String string5 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                        int i11 = typedArrayObtainAttributes2.getInt(i10, 0);
                        int i12 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = typedArrayObtainAttributes2.getResourceId(i12, 0);
                        String string6 = typedArrayObtainAttributes2.getString(i12);
                        typedArrayObtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            I(xmlResourceParser);
                        }
                        arrayList.add(new j2.g(i9, i11, resourceId2, string6, string5, z));
                    } else {
                        I(xmlResourceParser);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return new j2.f((j2.g[]) arrayList.toArray(new j2.g[0]));
            }
        } else {
            I(xmlResourceParser);
        }
        return null;
    }

    public static List G(int i9, Resources resources) {
        if (i9 == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i9);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (j2.d.a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i10 = 0; i10 < typedArrayObtainTypedArray.length(); i10++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i10, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i9);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static final z H(z zVar, androidx.compose.ui.unit.LayoutDirection iVar) {
        int i9;
        recovered.v4.DiDalamnyaXLong.m(zVar, "style");
        recovered.v4.DiDalamnyaXLong.m(iVar, "direction");
        int i10 = v.f5872e;
        t tVar = zVar.f5893a;
        recovered.v4.DiDalamnyaXLong.m(tVar, "style");
        v1.p pVarE = tVar.f5852a.e(u.f5867s);
        long j5 = tVar.f5853b;
        if (recovered.s4.ComposeUnitParcelFirebase.S(j5)) {
            j5 = v.f5868a;
        }
        long j9 = j5;
        l lVar = tVar.f5854c;
        if (lVar == null) {
            lVar = l.f7031u;
        }
        l lVar2 = lVar;
        p1.j jVar = tVar.f5855d;
        p1.j jVar2 = new p1.j(jVar != null ? jVar.f7028a : 0);
        k kVar = tVar.f5856e;
        k kVar2 = new k(kVar != null ? kVar.f7029a : 1);
        p1.e eVar = tVar.f5857f;
        if (eVar == null) {
            eVar = p1.e.f7017a;
        }
        p1.e eVar2 = eVar;
        String str = tVar.f5858g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j10 = tVar.f5859h;
        if (recovered.s4.ComposeUnitParcelFirebase.S(j10)) {
            j10 = v.f5869b;
        }
        long j11 = j10;
        v1.a aVar = tVar.f5860i;
        v1.a aVar2 = new v1.a(aVar != null ? aVar.f9092a : 0.0f);
        q qVar = tVar.f5861j;
        if (qVar == null) {
            qVar = q.f9116c;
        }
        q qVar2 = qVar;
        r1.d dVarA = tVar.f5862k;
        if (dVarA == null) {
            dVarA = r1.f.f7812a.a();
        }
        r1.d dVar = dVarA;
        long j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
        long j13 = tVar.f5863l;
        if (j13 == j12) {
            j13 = v.f5870c;
        }
        long j14 = j13;
        v1.l lVar3 = tVar.f5864m;
        if (lVar3 == null) {
            lVar3 = v1.l.f9108b;
        }
        v1.l lVar4 = lVar3;
        c0 c0Var = tVar.f5865n;
        if (c0Var == null) {
            c0Var = c0.f8367d;
        }
        c0 c0Var2 = c0Var;
        u0.e eVar3 = tVar.f5866o;
        if (eVar3 == null) {
            eVar3 = u0.j.f8953b;
        }
        t tVar2 = new t(pVarE, j9, lVar2, jVar2, kVar2, eVar2, str2, j11, aVar2, qVar2, dVar, j14, lVar4, c0Var2, eVar3);
        int i11 = n.f5816b;
        m mVar = zVar.f5894b;
        recovered.v4.DiDalamnyaXLong.m(mVar, "style");
        androidx.compose.ui.text.style.TextAlign kVar3 = new androidx.compose.ui.text.style.TextAlign(mVar.f5812j);
        v1.m mVar2 = mVar.f5804b;
        if (mVar2 != null && v1.m.a(mVar2.f9112a, 3)) {
            int iOrdinal = iVar.ordinal();
            if (iOrdinal == 0) {
                i9 = 4;
            } else {
                if (iOrdinal != 1) {
                    throw new androidx.fragment.app.q();
                }
                i9 = 5;
            }
        } else if (mVar2 == null) {
            int iOrdinal2 = iVar.ordinal();
            if (iOrdinal2 == 0) {
                i9 = 1;
            } else {
                if (iOrdinal2 != 1) {
                    throw new androidx.fragment.app.q();
                }
                i9 = 2;
            }
        } else {
            i9 = mVar2.f9112a;
        }
        v1.m mVar3 = new v1.m(i9);
        long j15 = mVar.f5805c;
        if (recovered.s4.ComposeUnitParcelFirebase.S(j15)) {
            j15 = n.f5815a;
        }
        v1.r rVar = mVar.f5806d;
        if (rVar == null) {
            rVar = v1.r.f9119c;
        }
        v1.r rVar2 = rVar;
        o oVar = mVar.f5807e;
        v1.j jVar3 = mVar.f5808f;
        v1.h hVar = new v1.h(mVar.f5813k);
        v1.d dVar2 = new v1.d(mVar.f5814l);
        v1.t tVar3 = mVar.f5811i;
        if (tVar3 == null) {
            tVar3 = v1.t.f9123c;
        }
        return new z(tVar2, new m(kVar3, mVar3, j15, rVar2, oVar, jVar3, hVar, dVar2, tVar3), zVar.f5895c);
    }

    public static void I(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int i9 = 1;
        while (i9 > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i9++;
            } else if (next == 3) {
                i9--;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [z6.q] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    public static final SpannableString J(k1.c cVar, androidx.compose.ui.unit.Density bVar, p1.d dVar) {
        ?? arrayList;
        int i9;
        recovered.v4.DiDalamnyaXLong.m(bVar, "density");
        recovered.v4.DiDalamnyaXLong.m(dVar, "fontFamilyResolver");
        String str = cVar.f5765s;
        SpannableString spannableString = new SpannableString(str);
        List list = cVar.f5766t;
        if (list != null) {
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                k1.b bVar2 = (k1.b) list.get(i10);
                t tVar = (t) bVar2.f5760a;
                int i11 = bVar2.f5761b;
                int i12 = bVar2.f5762c;
                long jA = tVar.f5852a.a();
                long j5 = tVar.f5853b;
                v1.p cVar2 = tVar.f5852a;
                List list2 = list;
                if (!recovered.s0.AndroidxComposeUiGraphics.c(jA, cVar2.a())) {
                    cVar2 = jA != recovered.s0.AndroidxComposeUiGraphics.f8402g ? new v1.c(jA) : v1.n.f9113a;
                }
                recovered.s4.ComposeUnitParcelFirebase.g0(spannableString, cVar2.a(), i11, i12);
                recovered.s4.ComposeUnitParcelFirebase.h0(spannableString, j5, bVar, i11, i12);
                l lVar = tVar.f5854c;
                p1.j jVar = tVar.f5855d;
                if (lVar != null || jVar != null) {
                    if (lVar == null) {
                        lVar = l.f7031u;
                    }
                    spannableString.setSpan(new StyleSpan(t(lVar, jVar != null ? jVar.f7028a : 0)), i11, i12, 33);
                }
                v1.l lVar2 = tVar.f5864m;
                if (lVar2 != null) {
                    int i13 = lVar2.f9111a;
                    if ((i13 | 1) == i13) {
                        i9 = 33;
                        spannableString.setSpan(new UnderlineSpan(), i11, i12, 33);
                    } else {
                        i9 = 33;
                    }
                    if ((i13 | 2) == i13) {
                        spannableString.setSpan(new StrikethroughSpan(), i11, i12, i9);
                    }
                } else {
                    i9 = 33;
                }
                q qVar = tVar.f5861j;
                if (qVar != null) {
                    spannableString.setSpan(new ScaleXSpan(qVar.f9117a), i11, i12, i9);
                }
                recovered.s4.ComposeUnitParcelFirebase.j0(spannableString, tVar.f5862k, i11, i12);
                long j9 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                long j10 = tVar.f5863l;
                if (j10 != j9) {
                    recovered.s4.ComposeUnitParcelFirebase.k0(spannableString, new BackgroundColorSpan(androidx.compose.ui.graphics.a.l(j10)), i11, i12);
                }
                i10++;
                list = list2;
            }
        }
        int length = str.length();
        ?? arrayList2 = z6.q.f11103s;
        List list3 = cVar.f5768v;
        if (list3 != null) {
            arrayList = new ArrayList(list3.size());
            int size2 = list3.size();
            for (int i14 = 0; i14 < size2; i14++) {
                Object obj = list3.get(i14);
                k1.b bVar3 = (k1.b) obj;
                if ((bVar3.f5760a instanceof a0) && k1.d.b(0, length, bVar3.f5761b, bVar3.f5762c)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = arrayList2;
        }
        int size3 = arrayList.size();
        for (int i15 = 0; i15 < size3; i15++) {
            k1.b bVar4 = (k1.b) arrayList.get(i15);
            a0 a0Var = (a0) bVar4.f5760a;
            recovered.v4.DiDalamnyaXLong.m(a0Var, "<this>");
            if (!(a0Var instanceof k1.c0)) {
                throw new androidx.fragment.app.q();
            }
            TtsSpan ttsSpanBuild = new TtsSpan.VerbatimBuilder(((k1.c0) a0Var).f5769a).build();
            recovered.v4.DiDalamnyaXLong.l(ttsSpanBuild, "builder.build()");
            spannableString.setSpan(ttsSpanBuild, bVar4.f5761b, bVar4.f5762c, 33);
        }
        int length2 = str.length();
        if (list3 != null) {
            arrayList2 = new ArrayList(list3.size());
            int size4 = list3.size();
            for (int i16 = 0; i16 < size4; i16++) {
                Object obj2 = list3.get(i16);
                k1.b bVar5 = (k1.b) obj2;
                if ((bVar5.f5760a instanceof b0) && k1.d.b(0, length2, bVar5.f5761b, bVar5.f5762c)) {
                    arrayList2.add(obj2);
                }
            }
        }
        int size5 = arrayList2.size();
        for (int i17 = 0; i17 < size5; i17++) {
            k1.b bVar6 = (k1.b) arrayList2.get(i17);
            b0 b0Var = (b0) bVar6.f5760a;
            recovered.v4.DiDalamnyaXLong.m(b0Var, "<this>");
            spannableString.setSpan(new URLSpan(b0Var.f5764a), bVar6.f5761b, bVar6.f5762c, 33);
        }
        return spannableString;
    }

    public static final Locale K(r1.c cVar) {
        recovered.v4.DiDalamnyaXLong.m(cVar, "<this>");
        r1.a aVar = cVar.f7809a;
        recovered.v4.DiDalamnyaXLong.k(aVar, "null cannot be cast to non-null type androidx.compose.ui.text.intl.AndroidLocale");
        return aVar.f7805a;
    }

    public static boolean L(int i9, int i10, int i11, int i12) {
        return (i11 == 1 || i11 == 2 || (i11 == 4 && i9 != 2)) || (i12 == 1 || i12 == 2 || (i12 == 4 && i10 != 2));
    }

    public static final long a(int i9, int i10, int i11, int i12) {
        if (i10 < i9) {
            throw new IllegalArgumentException(("maxWidth(" + i10 + ") must be >= than minWidth(" + i9 + ')').toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(("maxHeight(" + i12 + ") must be >= than minHeight(" + i11 + ')').toString());
        }
        if (i9 >= 0 && i11 >= 0) {
            return s.k(i9, i10, i11, i12);
        }
        throw new IllegalArgumentException(("minWidth(" + i9 + ") and minHeight(" + i11 + ") must be >= 0").toString());
    }

    public static /* synthetic */ long OkHttpHeadersComposeText(int i9, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i9 = Integer.MAX_VALUE;
        }
        if ((i11 & 8) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        return a(0, i9, 0, i10);
    }

    public static final long c(int i9, int i10) {
        long j5 = (((long) i10) & 4294967295L) | (((long) i9) << 32);
        int i11 = w1.g.f9610c;
        return j5;
    }

    public static final long d(float f9, float f10) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f10)) & 4294967295L) | (Float.floatToIntBits(f9) << 32);
        int i9 = w1.l.f9621c;
        return jFloatToIntBits;
    }

    public static m8.d e() throws InterruptedException {
        m8.d dVar = m8.d.f6557j;
        recovered.v4.DiDalamnyaXLong.j(dVar);
        m8.d dVar2 = dVar.f6559f;
        long jNanoTime = System.nanoTime();
        if (dVar2 == null) {
            m8.d.clasrecovered.s.TapGestureDetectorKtait(m8.d.f6555h);
            m8.d dVar3 = m8.d.f6557j;
            recovered.v4.DiDalamnyaXLong.j(dVar3);
            if (dVar3.f6559f != null || System.nanoTime() - jNanoTime < m8.d.f6556i) {
                return null;
            }
            return m8.d.f6557j;
        }
        long j5 = dVar2.f6560g - jNanoTime;
        if (j5 > 0) {
            long j9 = j5 / 1000000;
            m8.d.clasrecovered.s.TapGestureDetectorKtait(j9, (int) (j5 - (1000000 * j9)));
            return null;
        }
        m8.d dVar4 = m8.d.f6557j;
        recovered.v4.DiDalamnyaXLong.j(dVar4);
        dVar4.f6559f = dVar2.f6559f;
        dVar2.f6559f = null;
        return dVar2;
    }

    public static boolean f(k2.f[] fVarArr, k2.f[] fVarArr2) {
        if (fVarArr == null || fVarArr2 == null || fVarArr.length != fVarArr2.length) {
            return false;
        }
        for (int i9 = 0; i9 < fVarArr.length; i9++) {
            k2.f fVar = fVarArr[i9];
            char c9 = fVar.f5903a;
            k2.f fVar2 = fVarArr2[i9];
            if (c9 != fVar2.f5903a || fVar.f5904b.length != fVar2.f5904b.length) {
                return false;
            }
        }
        return true;
    }

    public static int g(int i9, int i10, int i11) {
        if (i9 < i10) {
            return i10;
        }
        return i9 > i11 ? i11 : i9;
    }

    public static final long h(long j5, long j9) {
        return recovered.q4.KBComposeRuntimeAndroidX.e(recovered.v4.DiDalamnyaXLong.u((int) (j9 >> 32), androidx.compose.ui.unit.Constraints.h(j5), androidx.compose.ui.unit.Constraints.f(j5)), recovered.v4.DiDalamnyaXLong.u((int) (j9 & 4294967295L), androidx.compose.ui.unit.Constraints.g(j5), androidx.compose.ui.unit.Constraints.e(j5)));
    }

    public static float[] i(float[] fArr, int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i9, length);
        float[] fArr2 = new float[i9];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    public static EdgeEffect j(Context context) {
        recovered.v4.DiDalamnyaXLong.m(context, "context");
        return Build.VERSION.SDK_INT >= 31 ? r.i.f7600a.a(context, null) : new f1(context);
    }

    public static Handler k(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return k.d.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e9) {
            e = e9;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e10) {
            e = e10;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e11) {
            e = e11;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e12) {
            Throwable cause = e12.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final p1.f l(Context context) {
        j6.d dVar = new j6.d();
        context.getApplicationContext();
        return new p1.f(dVar, new p1.a(Build.VERSION.SDK_INT >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3 A[Catch: NumberFormatException -> 0x00b1, TryCatch #0 {NumberFormatException -> 0x00b1, blocks: (B:26:0x005b, B:29:0x006f, B:31:0x0075, B:35:0x0081, B:48:0x009d, B:50:0x00a3, B:56:0x00b8, B:57:0x00bb), top: B:71:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8 A[Catch: NumberFormatException -> 0x00b1, TryCatch #0 {NumberFormatException -> 0x00b1, blocks: (B:26:0x005b, B:29:0x006f, B:31:0x0075, B:35:0x0081, B:48:0x009d, B:50:0x00a3, B:56:0x00b8, B:57:0x00bb), top: B:71:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e2 A[SYNTHETIC] */
    public static k2.f[] m(String str) {
        String strTrim;
        int i9;
        float[] fArrI;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i11 < str.length()) {
            while (i11 < str.length()) {
                char cCharAt = str.charAt(i11);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = standroidx.compose.foundation.BorderStrokeubstring(i12, i11).trim();
                        if (strTrim.length() <= 0) {
                            if (strTrim.charAt(i10) != 'z' || strTrim.charAt(i10) == 'Z') {
                                i9 = 0;
                                fArrI = new float[0];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i13 = 1;
                                    int i14 = 0;
                                    while (i13 < length) {
                                        boolean z = false;
                                        boolean z8 = false;
                                        boolean z9 = false;
                                        boolean z10 = false;
                                        for (int i15 = i13; i15 < strTrim.length(); i15++) {
                                            char cCharAt2 = strTrim.charAt(i15);
                                            if (cCharAt2 == ' ') {
                                                z = false;
                                                z9 = true;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        z = false;
                                                        z9 = true;
                                                        break;
                                                    case '-':
                                                        if (i15 == i13 || z) {
                                                            z = false;
                                                        } else {
                                                            z = false;
                                                            z9 = true;
                                                            z10 = true;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (z8) {
                                                            z = false;
                                                            z9 = true;
                                                            z10 = true;
                                                        } else {
                                                            z = false;
                                                            z8 = true;
                                                        }
                                                        break;
                                                    default:
                                                        z = false;
                                                        break;
                                                }
                                            } else {
                                                z = true;
                                            }
                                            if (z9) {
                                                if (i13 < i15) {
                                                    fArr[i14] = Float.parseFloat(strTrim.substring(i13, i15));
                                                    i14++;
                                                }
                                                if (z10) {
                                                    i13 = i15;
                                                } else {
                                                    i13 = i15 + 1;
                                                }
                                            }
                                        }
                                        if (i13 < i15) {
                                            fArr[i14] = Float.parseFloat(strTrim.substring(i13, i15));
                                            i14++;
                                        }
                                        if (z10) {
                                            i13 = i15;
                                        } else {
                                            i13 = i15 + 1;
                                        }
                                    }
                                    fArrI = i(fArr, i14);
                                    i9 = 0;
                                } catch (NumberFormatException e9) {
                                    throw new RuntimeException(recovered.a2.StringBuilderConstraintLayoutCompose.o("error in parsing \"", strTrim, "\""), e9);
                                }
                            }
                            char cCharAt3 = strTrim.charAt(i9);
                            k2.f fVar = new k2.f();
                            fVar.f5903a = cCharAt3;
                            fVar.f5904b = fArrI;
                            arrayList.add(fVar);
                        }
                        i12 = i11;
                        i10 = 0;
                        i11++;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i11++;
            }
            strTrim = standroidx.compose.foundation.BorderStrokeubstring(i12, i11).trim();
            if (strTrim.length() <= 0) {
                if (strTrim.charAt(i10) != 'z') {
                    i9 = 0;
                    fArrI = new float[0];
                } else {
                    i9 = 0;
                    fArrI = new float[0];
                }
                char cCharAt4 = strTrim.charAt(i9);
                k2.f fVar2 = new k2.f();
                fVar2.f5903a = cCharAt4;
                fVar2.f5904b = fArrI;
                arrayList.add(fVar2);
            }
            i12 = i11;
            i10 = 0;
            i11++;
        }
        if (i11 - i12 == 1 && i12 < str.length()) {
            char cCharAt5 = str.charAt(i12);
            k2.f fVar3 = new k2.f();
            fVar3.f5903a = cCharAt5;
            fVar3.f5904b = new float[0];
            arrayList.add(fVar3);
        }
        return (k2.f[]) arrayList.toArray(new k2.f[arrayList.size()]);
    }

    public static Path n(String str) {
        Path path = new Path();
        k2.f[] fVarArrM = m(str);
        if (fVarArrM == null) {
            return null;
        }
        try {
            k2.f.b(fVarArrM, path);
            return path;
        } catch (RuntimeException e9) {
            throw new RuntimeException("Error in parsing " + str, e9);
        }
    }

    public static k2.f[] o(k2.f[] fVarArr) {
        if (fVarArr == null) {
            return null;
        }
        k2.f[] fVarArr2 = new k2.f[fVarArr.length];
        for (int i9 = 0; i9 < fVarArr.length; i9++) {
            k2.f fVar = fVarArr[i9];
            k2.f fVar2 = new k2.f();
            fVar2.f5903a = fVar.f5903a;
            float[] fArr = fVar.f5904b;
            fVar2.f5904b = i(fArr, fArr.length);
            fVarArr2[i9] = fVar2;
        }
        return fVarArr2;
    }

    public static b2.o p(a2.e eVar, int i9, ArrayList arrayList, b2.o oVar) {
        a2.d dVar;
        int i10;
        int i11 = i9 == 0 ? eVar.f192m0 : eVar.f194n0;
        if (i11 != -1 && (oVar == null || i11 != oVar.f2296b)) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                b2.o oVar2 = (b2.o) arrayList.get(i12);
                if (oVar2.f2296b == i11) {
                    if (oVar != null) {
                        oVar.c(i9, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                    break;
                }
            }
        } else if (i11 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if (eVar instanceof a2.k) {
                a2.k kVar = (a2.k) eVar;
                int i13 = 0;
                while (true) {
                    if (i13 >= kVar.f252q0) {
                        i10 = -1;
                        break;
                    }
                    a2.e eVar2 = kVar.f251p0[i13];
                    if ((i9 == 0 && (i10 = eVar2.f192m0) != -1) || (i9 == 1 && (i10 = eVar2.f194n0) != -1)) {
                        break;
                    }
                    i13++;
                }
                if (i10 != -1) {
                    for (int i14 = 0; i14 < arrayList.size(); i14++) {
                        b2.o oVar3 = (b2.o) arrayList.get(i14);
                        if (oVar3.f2296b == i10) {
                            oVar = oVar3;
                            break;
                        }
                    }
                }
            }
            if (oVar == null) {
                oVar = new b2.o();
                oVar.f2295a = new ArrayList();
                oVar.f2298d = null;
                oVar.f2299e = -1;
                int i15 = b2.o.f2294f;
                b2.o.f2294f = i15 + 1;
                oVar.f2296b = i15;
                oVar.f2297c = i9;
            }
            arrayList.add(oVar);
        }
        ArrayList arrayList2 = oVar.f2295a;
        if (!arrayList2.contains(eVar)) {
            arrayList2.add(eVar);
            if (eVar instanceof a2.i) {
                a2.i iVar = (a2.i) eVar;
                iVar.f248s0.c(iVar.f249t0 == 0 ? 1 : 0, oVar, arrayList);
            }
            int i16 = oVar.f2296b;
            if (i9 == 0) {
                eVar.f192m0 = i16;
                eVar.H.c(i9, oVar, arrayList);
                dVar = eVar.J;
            } else {
                eVar.f194n0 = i16;
                eVar.I.c(i9, oVar, arrayList);
                eVar.L.c(i9, oVar, arrayList);
                dVar = eVar.K;
            }
            dVar.c(i9, oVar, arrayList);
            eVar.O.c(i9, oVar, arrayList);
        }
        return oVar;
    }

    public static final int q(int i9, ArrayList arrayList) {
        byte b9;
        recovered.v4.DiDalamnyaXLong.m(arrayList, "paragraphInfoList");
        int size = arrayList.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            k1.j jVar = (k1.j) arrayList.get(i11);
            if (jVar.f5794b > i9) {
                b9 = 1;
            } else {
                b9 = jVar.f5795c <= i9 ? (byte) -1 : (byte) 0;
            }
            if (b9 < 0) {
                i10 = i11 + 1;
            } else {
                if (b9 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final int r(int i9, ArrayList arrayList) {
        byte b9;
        recovered.v4.DiDalamnyaXLong.m(arrayList, "paragraphInfoList");
        int size = arrayList.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            k1.j jVar = (k1.j) arrayList.get(i11);
            if (jVar.f5796d > i9) {
                b9 = 1;
            } else {
                b9 = jVar.f5797e <= i9 ? (byte) -1 : (byte) 0;
            }
            if (b9 < 0) {
                i10 = i11 + 1;
            } else {
                if (b9 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final int s(ArrayList arrayList, float f9) {
        byte b9;
        recovered.v4.DiDalamnyaXLong.m(arrayList, "paragraphInfoList");
        int size = arrayList.size() - 1;
        int i9 = 0;
        while (i9 <= size) {
            int i10 = (i9 + size) >>> 1;
            k1.j jVar = (k1.j) arrayList.get(i10);
            if (jVar.f5798f > f9) {
                b9 = 1;
            } else {
                b9 = jVar.f5799g <= f9 ? (byte) -1 : (byte) 0;
            }
            if (b9 < 0) {
                i9 = i10 + 1;
            } else {
                if (b9 <= 0) {
                    return i10;
                }
                size = i10 - 1;
            }
        }
        return -(i9 + 1);
    }

    public static final int t(l lVar, int i9) {
        recovered.v4.DiDalamnyaXLong.m(lVar, "fontWeight");
        boolean z = lVar.compareTo(l.f7030t) >= 0;
        boolean zA = p1.j.a(i9, 1);
        if (zA && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return zA ? 2 : 0;
    }

    public static final Rect u(TextPaint textPaint, CharSequence charSequence, int i9, int i10) {
        int i11 = i9;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i11 - 1, i10, MetricAffectingSpan.class) != i10) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i11 < i10) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i11, i10, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i11, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    recovered.v4.DiDalamnyaXLong.l(metricAffectingSpanArr, "spans");
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        l1.h.a(textPaint2, charSequence, i11, iNextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i11, iNextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i11 = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            l1.h.a(textPaint, charSequence, i11, i10, rect3);
        } else {
            textPaint.getTextBounds(charSequence.toString(), i11, i10, rect3);
        }
        return rect3;
    }

    public static float v(EdgeEffect edgeEffect) {
        recovered.v4.DiDalamnyaXLong.m(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            return r.i.f7600a.b(edgeEffect);
        }
        return 0.0f;
    }

    public static final Object w(i1.f fVar, i1.q qVar) {
        recovered.v4.DiDalamnyaXLong.m(fVar, "<this>");
        recovered.v4.DiDalamnyaXLong.m(qVar, "key");
        Object obj = fVar.f5172s.get(qVar);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public static final x2.a x(View view) {
        x2.a aVar = (x2.a) view.getTag(R.iandroidx.appcompat.app.AppCompatActivityooling_container_listener_holder_tag);
        if (aVar != null) {
            return aVar;
        }
        x2.a aVar2 = new x2.a();
        view.setTag(R.iandroidx.appcompat.app.AppCompatActivityooling_container_listener_holder_tag, aVar2);
        return aVar2;
    }

    public static final androidx.compose.ui.graphics.vector.ImageVector y() {
        androidx.compose.ui.graphics.vector.ImageVector eVar = f332b;
        if (eVar != null) {
            return eVar;
        }
        recovered.w0.ImageVectorBuilder dVar = new recovered.w0.ImageVectorBuilder("Filled.Tune");
        int i9 = b1.f9434a;
        g0 g0Var = new g0(recovered.s0.AndroidxComposeUiGraphics.f8397b);
        r1 r1Var = new r1(0);
        r1Var.i(3.0f, 17.0f);
        r1Var.m(2.0f);
        r1Var.f(6.0f);
        r1Var.m(-2.0f);
        r1Var.g(3.0f, 17.0f);
        r1Var.b();
        r1Var.i(3.0f, 5.0f);
        r1Var.m(2.0f);
        r1Var.f(10.0f);
        r1Var.g(13.0f, 5.0f);
        r1Var.g(3.0f, 5.0f);
        r1Var.b();
        r1Var.i(13.0f, 21.0f);
        r1Var.m(-2.0f);
        r1Var.f(8.0f);
        r1Var.m(-2.0f);
        r1Var.f(-8.0f);
        r1Var.m(-2.0f);
        r1Var.f(-2.0f);
        r1Var.m(6.0f);
        r1Var.f(2.0f);
        r1Var.b();
        r1Var.i(7.0f, 9.0f);
        r1Var.m(2.0f);
        r1Var.g(3.0f, 11.0f);
        r1Var.m(2.0f);
        r1Var.f(4.0f);
        r1Var.m(2.0f);
        r1Var.f(2.0f);
        r1Var.g(9.0f, 9.0f);
        r1Var.g(7.0f, 9.0f);
        r1Var.b();
        r1Var.i(21.0f, 13.0f);
        r1Var.m(-2.0f);
        r1Var.g(11.0f, 11.0f);
        r1Var.m(2.0f);
        r1Var.f(10.0f);
        r1Var.b();
        r1Var.i(15.0f, 9.0f);
        r1Var.f(2.0f);
        r1Var.g(17.0f, 7.0f);
        r1Var.f(4.0f);
        r1Var.g(21.0f, 5.0f);
        r1Var.f(-4.0f);
        r1Var.g(17.0f, 3.0f);
        r1Var.f(-2.0f);
        r1Var.m(6.0f);
        r1Var.b();
        recovered.w0.ImageVectorBuilder.a(dVar, r1Var.f2607a, g0Var);
        androidx.compose.ui.graphics.vector.ImageVector eVarB = dVar.b();
        f332b = eVarB;
        return eVarB;
    }

    public static final boolean z(t tVar) {
        recovered.v4.DiDalamnyaXLong.m(tVar, "<this>");
        return (tVar.f5857f == null && tVar.f5855d == null && tVar.f5854c == null) ? false : true;
    }

    public abstract void B(Throwable th);

    public abstract void C(h.h hVar);
}
